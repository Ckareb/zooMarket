document.addEventListener("DOMContentLoaded", async () => {
    const token = localStorage.getItem("authToken");
    const responseDiv = document.getElementById("response");
    const form = document.getElementById("resourceForm");
    const formTitle = document.getElementById("formTitle");
    const resourceIdInput = document.getElementById("resourceId");
    const quantityInput = document.getElementById("quantity");

    // --- Проверка авторизации ---
    if (!token) {
        window.location.href = "/login.html";
        return;
    }

    // --- Кнопка возврата ---
    document.getElementById("backButton").addEventListener("click", () => {
        window.location.href = "/materials.html";
    });

    // --- Проверка параметра id в URL (редактирование) ---
    const urlParams = new URLSearchParams(window.location.search);
    const resourceId = urlParams.get("id");

    if (resourceId) {
        formTitle.textContent = "Редактирование ресурса";
        resourceIdInput.value = resourceId;
        quantityInput.style.display = "none"; // скрываем на фронте

        // Загружаем данные ресурса
        try {
            const res = await fetch(`/material/resources/${resourceId}`, {
                headers: { "Authorization": "Bearer " + token }
            });

            if (res.status === 401 || res.status === 403) {
                window.location.href = "/login.html";
                return;
            }

            if (!res.ok) {
                let errText = "Ошибка загрузки ресурса";
                try {
                    const errJson = await res.json();
                    errText = errJson.error || errText;
                } catch {}
                throw new Error(errText);
            }

            const data = await res.json();
            document.getElementById("code").value = data.code ?? '';
            document.getElementById("name").value = data.name ?? '';
            document.getElementById("notes").value = data.notes ?? '';
            document.getElementById("price").value = data.price ?? '';
            quantityInput.value = data.quantity ?? 0; // для отправки на сервер

        } catch (err) {
            responseDiv.textContent = err.message;
            responseDiv.style.color = "red";
        }
    }

    // --- Отправка формы (создание / редактирование) ---
    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        const dto = {
            code: document.getElementById("code").value.trim(),
            name: document.getElementById("name").value.trim(),
            notes: document.getElementById("notes").value.trim(),
            price: parseFloat(document.getElementById("price").value.trim()) || 0,
            quantity: parseInt(quantityInput.value.trim()) || 0
        };

        if (resourceIdInput.value) {
            dto.id = resourceIdInput.value;
        }

        const url = dto.id ? "/material/resources/update" : "/material/resources/create";
        const method = dto.id ? "PUT" : "POST";

        try {
            const res = await fetch(url, {
                method,
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": "Bearer " + token
                },
                body: JSON.stringify(dto)
            });

            if (res.status === 401 || res.status === 403) {
                window.location.href = "/login.html";
                return;
            }

            if (!res.ok) {
                let errText = "Ошибка сохранения ресурса";
                try {
                    const errJson = await res.json();
                    errText = errJson.error || errText;
                } catch {}
                throw new Error(errText);
            }

            const text = await res.text();
            responseDiv.textContent = text;
            responseDiv.style.color = "green";

            setTimeout(() => {
                window.location.href = "/materials.html";
            }, 1000);

        } catch (err) {
            responseDiv.textContent = err.message;
            responseDiv.style.color = "red";
        }
    });
});