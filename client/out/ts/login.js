const send = document.querySelector("#send");
const email = document.querySelector("#email");
const password = document.querySelector("#password");
send.addEventListener("click", async () => {
    const emailValue = email.value;
    const passwordValue = password.value;
    try {
        const response = await fetch("http://localhost:8080/api/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: emailValue,
                password: passwordValue
            })
        });
        if (response.ok) {
            const user = await response.json();
            console.log(user);
            console.log(user.type);
            sessionStorage.setItem("userid", user.id.toString());
            if (user.type == "patient") {
                window.location.href = "records.html";
            }
        }
        else {
            const data = await response.json();
            if (data.status === 403) {
                alert("Invalid email or password");
            }
            else {
                alert("An error occurred. Please try again later.");
            }
            console.log(data);
        }
    }
    catch (error) {
        console.error("Error:", error);
        alert("An error occurred. Please try again later.");
    }
});
export {};
//# sourceMappingURL=login.js.map