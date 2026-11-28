async function loadBusPass() {

    try {

        const response = await fetch(
            "http://localhost:8080/api/buspasses"
        );

        const passes = await response.json();

        if (passes.length === 0) {
            document.getElementById("message").innerText =
                "No bus pass found.";
            return;
        }

        // Get the latest bus pass
        const pass = passes[passes.length - 1];

        document.getElementById("studentId").innerText =
            pass.studentId;

        document.getElementById("studentName").innerText =
            pass.studentName;

        document.getElementById("busNumber").innerText =
            pass.busNumber;

        document.getElementById("routeName").innerText =
            pass.routeName;

        document.getElementById("passNumber").innerText =
            pass.passNumber;

        document.getElementById("validFrom").innerText =
            pass.validFrom;

        document.getElementById("validUntil").innerText =
            pass.validUntil;

        document.getElementById("passStatus").innerText =
            pass.passStatus;

        // Display the real QR code
        document.getElementById("qrCode").src =
            "data:image/png;base64," + pass.qrCode;

        document.getElementById("message").innerText =
            "Bus pass loaded successfully!";

    } catch (error) {

        console.error(error);

        document.getElementById("message").innerText =
            "Unable to connect to the server.";
    }
}