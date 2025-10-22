# RN LMS Assessment - QuizAppCLI

A React Native CLI project for a mini-assessment. This application features a quiz module that loads multiple-choice questions from a local JSON file.

## Features

- **Quiz Module:** Loads multiple-choice questions from a local JSON file.
- **Dynamic Categories:** Select quizzes from various topics like HTML, CSS, JavaScript, etc.
- **Progress Tracking:** Shows quiz progress (e.g., "Question X of Y").
- **Final Score:** Displays a final score and a detailed summary upon quiz completion.
- **Navigation:** Uses React Navigation (native stack) for screen transitions.
- **Network Detection:** Includes a native module to check for internet connectivity.

---

## 🧩 Technologies Used

- **React Native (CLI)**
- **TypeScript**
- **React Navigation** (Native Stack)
- **Context API** for State Management
- **FlatList** for efficient list rendering
- **StyleSheet API** for styling
- **Custom Native Module** for network status detection

---

## ⚙️ Setup Instructions

Follow these steps to run the app locally:

### 1. Clone the repository:

```bash
git clone https://github.com/tanvirfaysal11/QuizAppCLI.git
cd QuizAppCLI
```

---

### 2. Install dependencies:

```bash
npm install
```

---

### 3. Run the Application

First, start the Metro bundler in a terminal:
```bash
npx react-native start
```

Then, in a **separate terminal**, run the command for your desired platform:

**For Android:**
```bash
npx react-native run-android
```

**For iOS:**
```bash
npx react-native run-ios
```

