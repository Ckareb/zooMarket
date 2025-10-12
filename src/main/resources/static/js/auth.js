document.addEventListener("DOMContentLoaded", () => {

    // --- Авторизация ---
    const loginForm = document.getElementById("loginForm");
    if (loginForm) {
        loginForm.addEventListener("submit", async (e) => {
            e.preventDefault();

            const login = document.getElementById("login").value.trim();
            const password = document.getElementById("password").value.trim();
            const responseDiv = document.getElementById("response");

            if (!login || !password) {
                responseDiv.textContent = "❗ Заполните логин и пароль";
                responseDiv.style.color = "red";
                return;
            }

            try {
                const res = await fetch("/auth/login", {
                    method: "POST",
                    headers: {
                        "Authorization": "Basic " + btoa(`${login}:${password}`)
                    }
                });

                if (!res.ok) {
                    const msg = await res.text();
                    throw new Error(msg || "Ошибка авторизации");
                }

                const token = await res.text();
                localStorage.setItem("authToken", token); // сохраняем токен
                localStorage.setItem("userLogin", login);

                responseDiv.textContent = "✅ Успешный вход!";
                responseDiv.style.color = "green";

                // Переходим на страницу материалов
                window.location.href = window.location.origin + "/materials.html";

            } catch (err) {
                responseDiv.textContent = "❌ Ошибка входа: " + err.message;
                responseDiv.style.color = "red";
            }
        });
    }

});
