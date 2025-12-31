let currentInput = "0";
let previousInput = "";
let selectedOperator = null;

const currentDisplay = document.getElementById("current-op");
const prevDisplay = document.getElementById("prev-op");

function updateDisplay() {
    currentDisplay.innerText = currentInput;
    prevDisplay.innerText = previousInput;
}

function appendNumber(num) {
    if (currentInput === "0" && num !== ".") currentInput = num;
    else currentInput += num;
    updateDisplay();
}

function setOperator(op) {
    selectedOperator = op;
    previousInput = currentInput;
    currentInput = "0";
    updateDisplay();
}

function clearScreen() {
    currentInput = "0";
    previousInput = "";
    selectedOperator = null;
    updateDisplay();
}

function deleteLast() {
    currentInput = currentInput.slice(0, -1) || "0";
    updateDisplay();
}

function calculate() {
    if (!selectedOperator || previousInput === "") return;

    fetch(`/api/${selectedOperator}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            a: Number(previousInput),
            b: Number(currentInput)
        })
    })
    .then(res => res.json())
    .then(data => {
        currentInput = data.result.toString();
        previousInput = "";
        selectedOperator = null;
        updateDisplay();
    })
    .catch(() => {
        currentInput = "Error";
        updateDisplay();
    });
}
