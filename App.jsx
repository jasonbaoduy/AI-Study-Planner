import React from "react";
import { BrowserRouter as Router, Routes, Route, Link } from "react-router-dom";
import Register from "./pages/Register.jsx";
import Login from "./pages/Login.jsx";
import TasksPage from "./pages/TasksPage.jsx";
import CalendarView from "./pages/CalendarView.jsx";
import StudyPlanner from "./pages/StudyPlanner.jsx";
import Dashboard from "./pages/Dashboard.jsx";
import "./index.css";

function App() {
  return (
    <Router>
      <nav style={styles.navbar}>
        <h2 style={styles.logo}>SmartStudy</h2>
        <div style={styles.links}>
          <Link to="/dashboard" style={styles.link}>Progress</Link>
          <Link to="/tasks" style={styles.link}>Tasks</Link>
          <Link to="/planner" style={styles.link}>AI Study Planner</Link>
          <Link to="/calendar" style={styles.link}>Calendar</Link>
          <Link to="/login" style={styles.link}>Login</Link>
          <Link to="/register" style={styles.link}>Register</Link>
        </div>
      </nav>

      <div style={{ padding: "20px" }}>
        <Routes>
          {/* Default route now goes to Dashboard */}
          <Route path="/" element={<Dashboard />} />
          <Route path="/dashboard" element={<Dashboard />} />
          <Route path="/tasks" element={<TasksPage />} />
          <Route path="/planner" element={<StudyPlanner />} />
          <Route path="/calendar" element={<CalendarView />} />
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
        </Routes>
      </div>
    </Router>
  );
}

const styles = {
  navbar: {
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
    backgroundColor: "#4f46e5",
    padding: "10px 20px",
    color: "white",
  },
  logo: {
    margin: 0,
  },
  links: {
    display: "flex",
    gap: "15px",
  },
  link: {
    color: "white",
    textDecoration: "none",
    fontWeight: "bold",
  },
};

export default App;
