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

                window.location.href = window.location.origin + "/materials.html";

            } catch (err) {
                responseDiv.textContent = "❌ Ошибка входа: " + err.message;
                responseDiv.style.color = "red";
            }
        });
    }

    // --- Регистрация ---
    const registrationForm = document.getElementById("registrationForm");
    if (registrationForm) {
        registrationForm.addEventListener("submit", async (e) => {
            e.preventDefault();

            const login = document.getElementById("regLogin").value.trim();
            const password = document.getElementById("regPassword").value.trim();
            const email = document.getElementById("regEmail").value.trim();
            const phone = document.getElementById("regPhone").value.trim();
            const notes = document.getElementById("regNotes").value.trim();
            const responseDiv = document.getElementById("response");

            if (!login || !password || !email) {
                responseDiv.textContent = "❗ Логин, пароль и почта обязательны";
                responseDiv.style.color = "red";
                return;
            }

            try {
                const res = await fetch("/auth/registration", {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        login: login,
                        password: password,
                        email: email,
                        phone: phone,
                        notes: notes
                    })
                });

                if (!res.ok) {
                    const msg = await res.text();
                    throw new Error(msg || "Ошибка регистрации");
                }

                responseDiv.textContent = "✅ Регистрация успешна! Можете войти.";
                responseDiv.style.color = "green";
                registrationForm.reset();

            } catch (err) {
                responseDiv.textContent = "❌ Ошибка регистрации: " + err.message;
                responseDiv.style.color = "red";
            }
        });
    }

});
