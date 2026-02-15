async function login() {
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    const response = await fetch("/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ username, password })
    });

    if (response.ok) {
        const data = await response.json();
        localStorage.setItem("token", data.token);

        const role = parseJwt(data.token).role;

        if (role === "ADMIN") {
            window.location.href = "admin.html";
        } else {
            window.location.href = "user.html";
        }
    } else {
        document.getElementById("message").innerText = "Invalid credentials";
    }
}

function parseJwt(token) {
    const base64Url = token.split('.')[1];
    const base64 = atob(base64Url);
    return JSON.parse(base64);
}

async function callUserApi() {
    const token = localStorage.getItem("token");

    const response = await fetch("/api/user/test", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    const text = await response.text();
    document.getElementById("result").innerText = text;
}

async function callAdminApi() {
    const token = localStorage.getItem("token");

    const response = await fetch("/api/admin/test", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    const text = await response.text();
    document.getElementById("result").innerText = text;
}

function logout() {
    localStorage.removeItem("token");
    window.location.href = "login.html";
}
