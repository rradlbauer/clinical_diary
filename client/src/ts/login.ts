import { Configuration } from "./config.js";
import type { User } from "./user_types";

const send = document.querySelector("#send") as HTMLButtonElement;
const email = document.querySelector("#email") as HTMLInputElement;
const password = document.querySelector("#password") as HTMLInputElement;

send.addEventListener("click", async () => {
    const emailValue = email.value;
    const passwordValue = password.value;
    try {
        const response = await fetch(`${Configuration.ServerUrl}/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: `username=${encodeURIComponent(emailValue)}&password=${encodeURIComponent(passwordValue)}`,
            credentials: "include"
        });
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        try {
            const user = await response.json() as User;
            console.log(user);
            console.log(user.type);
            sessionStorage.setItem("user", JSON.stringify(user));
            if (user.type === "patient") {
                window.location.href = "records.html";
            }
        } catch (error) {
            alert("invalid email or password.");
        }

    } catch (error) {
        console.error("Error:", error);
        alert("An error occurred. Please try again later.");
    }
});

