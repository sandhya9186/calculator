# Calculator 🧮

A fully functional, real-world calculator built in Java with a graphical user interface using AWT. Features a modern dark theme UI with all basic arithmetic operations.

## ✨ Features

- **Basic Operations**: Addition (+), Subtraction (-), Multiplication (*), Division (/), Modulo (%)
- **Decimal Support**: Enter decimal numbers using the dot (.) button
- **Expression Display**: Shows complete expression with result (e.g., `2+3=5`)
- **Clear Function**: Reset calculator instantly with the C button
- **Dark Theme UI**: Modern dark interface with color-coded buttons
- **Professional Layout**: 16 buttons organized in standard calculator grid
- **Error Handling**: Handles division by zero gracefully

## 🚀 Quick Start

### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/sandhya9186/calculator.git
   cd calculator
   ```

2. **Compile the project**:
   ```bash
   javac MyCalculator.java
   ```

3. **Run the calculator**:
   ```bash
   java MyCalculator
   ```

## 📖 How to Use

1. Click digit buttons (0-9) to enter numbers
2. Click an operator button (+, -, *, /, %) to select operation
3. Enter the second number
4. Click **=** to see the result
5. Click **C** to clear and start a new calculation

### Example Calculations

| Input | Display |
|-------|---------|
| 3 → + → 3 → = | `3+3=6` |
| 10 → - → 4 → = | `10-4=6` |
| 5 → * → 2 → = | `5*2=10` |
| 20 → / → 4 → = | `20/4=5` |
| 10 → % → 3 → = | `10%3=1` |

## 🛠️ Technical Details

- **Language**: Java
- **UI Framework**: AWT (Abstract Window Toolkit)
- **Main Class**: `MyCalculator`
- **Display**: Non-editable TextField showing expressions and results
- **Button Layout**: 
  - Top row: C, %, /, *
  - 3 rows of digit buttons (9-1) with + operator on right
  - Bottom row: 0, ., - operator, and = button

## 📁 Project Structure

```
calculator/
├── MyCalculator.java      (Main source code - 290+ lines)
├── MyCalculator.class     (Compiled bytecode)
├── README.md              (This documentation)
└── .git/                  (Version control)
```

## 💻 System Requirements

- **Operating System**: Windows, macOS, Linux
- **Java Version**: JDK 8 or higher
- **Memory**: Minimal (< 50MB)
- **Disk Space**: ~50KB

## 🎨 UI Color Scheme

| Component | Color |
|-----------|-------|
| Background | Dark Gray (#233234) |
| Display Text | White |
| Display Background | Very Dark (#191C23) |
| Number Buttons | White |
| Operator Buttons | Orange (#FFA500) |
| Clear Button | Coral (#FF8A65) |
| Equals Button | Coral (#FF8A65) |

## 🐛 Known Limitations

- Single-line expression display (no scrolling)
- No parentheses support
- Limited to basic arithmetic operations
- No keyboard input (GUI only)

## 🔄 Future Enhancements

- [ ] Keyboard support for number entry
- [ ] History of calculations
- [ ] Scientific calculator mode
- [ ] Memory functions (M+, M-, MR, MC)
- [ ] Themes customization
- [ ] Undo/Redo functionality

## 📝 License

This project is open source and free to use.

## 👤 Author

**Sandhya** - May 2026

## 🔗 Repository

GitHub: https://github.com/sandhya9186/calculator

---

**Made with ❤️ in Java**
