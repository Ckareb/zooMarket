document.addEventListener("DOMContentLoaded", () => {
    const tableContainer = document.getElementById("resourcesTable");
    const responseDiv = document.getElementById("response");

    // --- Навигация ---
    document.getElementById("goLogin").addEventListener("click", () => window.location.href = "/login.html");
    document.getElementById("goRegister").addEventListener("click", () => window.location.href = "/register.html");

    // --- Проверка возможности изменения ---
    async function canChangeResource(id) {
        try {
            const res = await fetchWithAuth(`/material/resources/can-change/${id}`);
            if (!res) return false;
            if (res.status === 401 || res.status === 403) {
                window.location.href = "/login.html";
                return false;
            }
            if (!res.ok) throw new Error("Ошибка проверки ресурса");
            return await res.json(); // true / false
        } catch {
            responseDiv.textContent = "Ошибка проверки возможности изменения ресурса";
            responseDiv.style.color = "red";
            return false;
        }
    }

    // --- Загрузка всех ресурсов ---
    async function loadResources() {
        try {
            const res = await fetchWithAuth("/material/resources/all");
            if (!res) return;
            const data = await res.json();
            const resources = data.content || [];

            if (resources.length === 0) {
                tableContainer.innerHTML = "<p>Нет данных</p>";
                return;
            }

            let html = `<table>
                            <thead>
                                <tr>
                                    <th><input type="checkbox" id="selectAll"></th>
                                    <th>Код</th>
                                    <th>Название</th>
                                    <th>Описание</th>
                                    <th>Цена</th>
                                    <th>Количество</th>
                                </tr>
                            </thead>
                            <tbody>`;

            resources.forEach(r => {
                html += `<tr>
                            <td><input type="checkbox" class="row-checkbox" data-id="${r.id}"></td>
                            <td>${r.code ?? ''}</td>
                            <td>${r.name ?? ''}</td>
                            <td>${r.notes ?? ''}</td>
                            <td>${r.price ?? ''}</td>
                            <td>${r.quantity ?? ''}</td>
                         </tr>`;
            });

            html += "</tbody></table>";
            tableContainer.innerHTML = html;

            document.getElementById("selectAll").addEventListener("change", (e) => {
                document.querySelectorAll(".row-checkbox").forEach(cb => cb.checked = e.target.checked);
            });

        } catch {
            responseDiv.textContent = "Ошибка загрузки данных";
            responseDiv.style.color = "red";
        }
    }

    function getSelectedIds() {
        return Array.from(document.querySelectorAll(".row-checkbox:checked")).map(cb => cb.dataset.id);
    }

    // --- Создание ресурса ---
    document.getElementById("createResource").addEventListener("click", () => {
        window.location.href = "/material-edit.html";
    });

    // --- Изменение ресурса ---
    document.getElementById("editSelected").addEventListener("click", async () => {
        const ids = getSelectedIds();
        if (ids.length !== 1) {
            alert("Выберите ровно один ресурс для изменения");
            return;
        }

        const id = ids[0];
        const canChange = await canChangeResource(id);
        if (!canChange) {
            responseDiv.textContent = "Невозможно изменить данный ресурс: на него создана заявка на получение";
            responseDiv.style.color = "red";
            return;
        }

        window.location.href = `/material-edit.html?id=${id}`;
    });

    // --- Удаление ресурса ---
    document.getElementById("deleteSelected").addEventListener("click", async () => {
        const ids = getSelectedIds();
        if (ids.length === 0) return;

        for (let id of ids) {
            const canChange = await canChangeResource(id);
            if (!canChange) {
                responseDiv.textContent = `Невозможно удалить данный ресурс: на него создана заявка на получение`;
                responseDiv.style.color = "red";
                return;
            }
        }

        if (!confirm(`Удалить выбранные ресурсы: ${ids.join(", ")}?`)) return;

        for (let id of ids) {
            try {
                const res = await fetchWithAuth(`/material/resources/delete/${id}`, { method: "DELETE" });
                if (!res || !res.ok) {
                    const errText = await res.text();
                    throw new Error(errText || "Ошибка удаления ресурса");
                }
            } catch (e) {
                responseDiv.textContent = e.message.includes("error") ? e.message : `Ошибка удаления ресурса с ID ${id}`;
                responseDiv.style.color = "red";
                return;
            }
        }

        responseDiv.textContent = "Удаление выполнено";
        responseDiv.style.color = "green";
        loadResources();
    });

    // --- Изменение количества ---
    document.getElementById("updateQuantity").addEventListener("click", async () => {
        const ids = getSelectedIds();
        if (ids.length === 0) {
            alert("Выберите хотя бы один ресурс для изменения количества");
            return;
        }

        const newQuantity = prompt("Введите новое количество для выбранных ресурсов:");
        if (newQuantity === null || isNaN(newQuantity)) return;

        let finalMessage = "";  // будем собирать ответы эндпоинта

        for (let id of ids) {
            try {
                const res = await fetchWithAuth(`/material/resources/update-quantity/${id}`, {
                    method: "PUT",
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify(Number(newQuantity))
                });

                if (!res) continue;

                const message = await res.text();  // <-- читаем ответ сервера
                finalMessage += `${message}\n`;

            } catch {
                finalMessage += `ошибка изменения количества\n`;
            }
        }

        responseDiv.textContent = finalMessage.trim();
        responseDiv.style.color = "green";

        loadResources();
    });


    // --- Первичная загрузка ---
    loadResources();
});