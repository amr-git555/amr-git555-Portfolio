package com.example.data

import com.example.model.AchievementItem
import com.example.model.CertificationItem
import com.example.model.EducationItem
import com.example.model.ExperienceItem
import com.example.model.LeadershipItem
import com.example.model.ProfileInfo
import com.example.model.ProjectItem
import com.example.model.ProjectSimulatorType
import com.example.model.SkillCategory

object PortfolioRepository {

    val profile = ProfileInfo(
        fullName = "Alupana Murali Reddy",
        headline = "Electronics & Communication Engineering",
        subheadline = "VLSI Design • RTL Modeling • Embedded Systems",
        location = "Srikakulam, India",
        phone = "+91 6301170237",
        email = "alupanamuralireddy@gmail.com",
        cgpa = "8.87 / 10.0",
        gateCredential = "GATE 2026 Qualified (ECE)",
        summary = "Electronics and Communication Engineering undergraduate with 8.87 CGPA and GATE 2026 qualification. Strong academic foundation in Electronics Engineering, Analog and Digital Electronics, Circuit Theory, VLSI Design, Semiconductor Fundamentals, Microprocessors, and Embedded Systems. Knowledge of Verilog HDL, RTL modeling, integrated circuit design, PCB design, and circuit simulation tools including Cadence Virtuoso, Microwind, KiCad, and MATLAB. Proficient in C, C++, and Python, with knowledge of Data Structures and Algorithms. Completed a research internship at IIT Bhubaneswar focused on basic analog and digital integrated circuit design. Seeking an entry-level Electronics Engineer opportunity to contribute to hardware design, semiconductor technology, embedded systems, and electronic circuit development.",
        profileHandles = listOf("LinkedIn", "LeetCode"),
    )

    val skillCategories = listOf(
        SkillCategory(
            id = "vlsi",
            title = "VLSI & Hardware Design",
            shortLabel = "VLSI / RTL",
            skills = listOf(
                "VLSI Design",
                "Verilog HDL",
                "RTL Modeling",
                "Integrated Circuit Design",
                "Combinational & Sequential Logic",
                "Physical Design Fundamentals",
            ),
        ),
        SkillCategory(
            id = "eda",
            title = "PCB Design & Simulation",
            shortLabel = "EDA / PCB",
            skills = listOf(
                "Cadence Virtuoso",
                "KiCad",
                "Microwind",
                "MATLAB",
            ),
        ),
        SkillCategory(
            id = "embedded",
            title = "Embedded Systems",
            shortLabel = "Embedded",
            skills = listOf(
                "Arduino",
                "8086 Microprocessor",
                "Embedded Systems",
                "Ultrasonic Sensors",
                "Servo Motors",
                "Motor Drivers (L298N)",
            ),
        ),
        SkillCategory(
            id = "electronics",
            title = "Electronics Fundamentals",
            shortLabel = "Electronics",
            skills = listOf(
                "Analog Electronics",
                "Digital Electronics",
                "Network Analysis",
                "Electronic Devices",
                "Semiconductor Fundamentals",
            ),
        ),
        SkillCategory(
            id = "programming",
            title = "Programming Languages",
            shortLabel = "Code",
            skills = listOf("C", "C++", "Python"),
        ),
        SkillCategory(
            id = "core",
            title = "Core Competencies",
            shortLabel = "Core ECE",
            skills = listOf(
                "Data Structures",
                "Digital Signal Processing",
                "Signals & Systems",
                "Control Systems",
            ),
        ),
    )

    val experiences = listOf(
        ExperienceItem(
            organization = "Indian Institute of Technology (IIT) Bhubaneswar",
            role = "Research Intern",
            department = "School of Electrical and Computer Sciences",
            supervisor = "Prof. Vijay Shankar Pasupureddi",
            location = "Bhubaneswar, Odisha",
            duration = "May 2026 – July 2026",
            highlights = listOf(
                "Completed a research internship in the School of Electrical and Computer Sciences under the supervision of Prof. Vijay Shankar Pasupureddi.",
                "Worked on the Design of Basic Analog and Digital Integrated Circuits.",
                "Gained research exposure to fundamental analog and digital integrated circuit design concepts.",
            ),
        ),
    )

    val projects = listOf(
        ProjectItem(
            id = "alu_4bit",
            title = "4-Bit Arithmetic Logic Unit (ALU)",
            year = "2026",
            techStack = listOf("Verilog HDL", "RTL Modeling", "Digital Logic"),
            summary = "Designed and simulated a 4-bit Arithmetic Logic Unit using Verilog HDL to explore processor datapath computation and RTL verification.",
            highlights = listOf(
                "Designed and simulated a 4-bit Arithmetic Logic Unit using Verilog HDL.",
                "Implemented fundamental arithmetic and logical operations to understand digital computation and processor datapath concepts.",
                "Applied digital logic and RTL modeling fundamentals in hardware description and simulation.",
            ),
            simulatorType = ProjectSimulatorType.ALU_4BIT,
        ),
        ProjectItem(
            id = "smart_dustbin",
            title = "Movable Smart Dustbin",
            year = "2024",
            techStack = listOf("Arduino", "Ultrasonic Sensor", "Servo Motor", "L298N"),
            summary = "Built an Arduino-based automated waste management prototype featuring human-presence lid actuation and obstacle-aware motorized movement.",
            highlights = listOf(
                "Developed an Arduino-based automated waste management prototype with obstacle and human-presence detection.",
                "Integrated ultrasonic sensing, servo motor actuation, and L298N motor driver components.",
                "Implemented automated lid operation and movement functionality using embedded hardware components.",
            ),
            simulatorType = ProjectSimulatorType.SMART_DUSTBIN,
        ),
    )

    val education = listOf(
        EducationItem(
            institution = "Vignan's Institute of Information Technology",
            degree = "B.Tech in Electronics and Communication Engineering",
            location = "Visakhapatnam, Andhra Pradesh",
            period = "2023 – Present",
            scoreLabel = "Current CGPA",
            scoreValue = "8.87 / 10.0",
            progressRatio = 0.887f,
        ),
        EducationItem(
            institution = "A.P. Model School and Junior College",
            degree = "Intermediate (MPC)",
            location = "Tamada, Andhra Pradesh",
            period = "2021 – 2023",
            scoreLabel = "Percentage",
            scoreValue = "92.5%",
            progressRatio = 0.925f,
        ),
    )

    val achievements = listOf(
        AchievementItem(
            title = "GATE 2026 Qualified",
            description = "Qualified in Electronics and Communication Engineering (ECE).",
            badge = "NATIONAL",
        ),
        AchievementItem(
            title = "First Place Team Winner — MBA Ignite Ideathon",
            description = "Secured 1st place competing against 40+ participating teams.",
            badge = "1ST PLACE",
        ),
        AchievementItem(
            title = "State-Level Silver Medalist",
            description = "International Olympiad of Mathematics (IOM).",
            badge = "SILVER",
        ),
        AchievementItem(
            title = "Academic Topper — Intermediate",
            description = "Secured highest marks in Intermediate at A.P. Model School with 92.5%.",
            badge = "TOPPER",
        ),
    )

    val leadership = listOf(
        LeadershipItem(
            role = "Treasurer, IEEE Signals and Systems Society",
            organization = "IEEE Signals and Systems Society",
            institution = "Vignan's Institute of IT",
            period = "2024 – Present",
            focus = "Financial Oversight and Executive Coordination",
        ),
    )

    val certifications = listOf(
        CertificationItem(
            title = "Foundation – Physical Design",
            issuer = "Maven Silicon",
            meta = "October 2026",
            category = "VLSI",
        ),
        CertificationItem(
            title = "MSME Skill Development Program (VLSI Design)",
            issuer = "MSME Intensive Workshop",
            meta = "1-Month VLSI Design Flows",
            category = "VLSI",
        ),
        CertificationItem(
            title = "Digital Electronic Circuits",
            issuer = "NPTEL, IIT Kharagpur",
            meta = "Elite • Score: 63%",
            category = "Circuits",
        ),
        CertificationItem(
            title = "VLSI for Beginners",
            issuer = "NIELIT, Calicut",
            meta = "Certified",
            category = "VLSI",
        ),
        CertificationItem(
            title = "Data Structures in C++",
            issuer = "Scaler Topics",
            meta = "Programming",
            category = "Software",
        ),
        CertificationItem(
            title = "Python Essentials 1 & 2",
            issuer = "Cisco Networking Academy",
            meta = "Programming",
            category = "Software",
        ),
        CertificationItem(
            title = "MATLAB Onramp",
            issuer = "MathWorks",
            meta = "Simulation",
            category = "Circuits",
        ),
    )

    fun buildShareSummary(): String = buildString {
        appendLine("${profile.fullName} — Engineering Portfolio")
        appendLine("${profile.headline} (${profile.cgpa} CGPA | ${profile.gateCredential})")
        appendLine("Location: ${profile.location}")
        appendLine("Phone: ${profile.phone}")
        appendLine("Email: ${profile.email}")
        appendLine()
        appendLine("Experience: Research Intern at IIT Bhubaneswar (May–July 2026) — Analog & Digital IC Design")
        appendLine("Projects: 4-Bit Arithmetic Logic Unit (Verilog HDL), Movable Smart Dustbin (Arduino, Ultrasonic, L298N)")
        appendLine("Leadership: Treasurer, IEEE Signals and Systems Society (Vignan's Institute of IT)")
    }
}
