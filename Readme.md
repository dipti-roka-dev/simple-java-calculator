# 🧮 Simple Java Calculator

=====================================
Welcome to Simple Calculator
Operations: +  -  *  /
======================

A simple and robust command-line calculator built in Java.
It performs basic arithmetic operations with proper input validation and user-friendly interaction.

---

## 📌 Features

* ✅ Supports operations: `+`, `-`, `*`, `/`
* ✅ Accepts integer and decimal numbers
* ✅ Handles invalid number input gracefully
* ✅ Prevents division by zero
* ✅ Validates operator input
* ✅ Loop for multiple calculations
* ✅ Clean and formatted output

---

## 🛠️ Technologies Used

* Java (JDK 8 or higher)
* `Scanner` for user input

---

## ▶️ How to Run

### 1. Compile the program

```bash
javac Calculator.java
```

### 2. Run the program

```bash
java org.example.Calculator
```

---

## 💻 Example Usage

```
Enter first number: 1
Enter operation (+, -, *, /): +
Enter second number: 5
1.00 + 5.00 = 6.00

Do you want to perform another calculation? (yes/no): y
```

---

## ⚠️ Input Validation

The program ensures:

* Only valid numbers are accepted
* Only supported operations are allowed
* Invalid inputs do not crash the program

Example:

```
Enter first number: a
Invalid input! Please enter a valid number:
```

---

## 📁 Project Structure

```
.
├── src/
│   └── org/example/Calculator.java
├── README.md
└── .gitignore
```

---

## 🚀 Future Improvements

- Add more operations (power `^`, modulus `%`)
- Add calculation history
- Build a GUI version (JavaFX or Swing)
- Add unit tests
- **Integrate AI features** for smarter input handling and suggestions (e.g., natural language input, predictive operation suggestions)

---

## 👨‍💻 Author

Dipti

---

## 📄 License

This project is open-source and free to use.
