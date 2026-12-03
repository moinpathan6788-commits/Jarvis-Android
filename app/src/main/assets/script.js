
function updateClock() {
    const now = new Date();

    const time = now.toLocaleTimeString("en-IN", {
        timeZone: "Asia/Kolkata",
        hour12: false,
        hour: "2-digit",
        minute: "2-digit",
        second: "2-digit"
    });

    const date = now.toLocaleDateString("en-IN", {
        timeZone: "Asia/Kolkata",
        weekday: "long",
        day: "2-digit",
        month: "long",
        year: "numeric"
    });

    document.getElementById("clock").textContent = time;
    document.getElementById("date").textContent =
        date.toUpperCase();
}

// Start JARVIS clock
updateClock();
setInterval(updateClock, 1000);

console.log("J.A.R.V.I.S SYSTEM ONLINE");
console.log("INDIA TIMEZONE ACTIVE");

