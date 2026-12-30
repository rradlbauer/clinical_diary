import { Configuration } from "./config.js";
import type { User } from "./user_types";

const send = document.querySelector("#send") as HTMLButtonElement;
const email = document.querySelector("#email") as HTMLInputElement;
const password = document.querySelector("#password") as HTMLInputElement;

send.addEventListener("click", async () => {
    const emailValue = email.value;
    const passwordValue = password.value;
    try {
        const response = await fetch(`${Configuration.ServerUrl}/api/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: emailValue,
                password: passwordValue
            }),
            credentials: "include" // Include cookies in the request
        });
        if (response.ok) {
            const user = await response.json() as User;
            console.log(user);
            console.log(user.type);
            sessionStorage.setItem("user", JSON.stringify(user));
            if (user.type === "patient") {
                window.location.href = "records.html";
            }
        } else {
            const data = await response.json();
            if (data.status === 403) {
                alert("Invalid email or password");
            }
            else {
                alert("An error occurred. Please try again later.");
            }
            console.log(data);
        }
    } catch (error) {
        console.error("Error:", error);
        alert("An error occurred. Please try again later.");
    }
});

