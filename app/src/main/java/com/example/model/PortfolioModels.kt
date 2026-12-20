package com.example.model

import androidx.compose.runtime.Immutable

@Immutable
data class ProfileInfo(
    val fullName: String,
    val headline: String,
    val subheadline: String,
    val location: String,
    val phone: String,
    val email: String,
    val cgpa: String,
    val gateCredential: String,
    val summary: String,
    val profileHandles: List<String>,
)

@Immutable
data class SkillCategory(
    val id: String,
    val title: String,
    val shortLabel: String,
    val skills: List<String>,
)

@Immutable
data class ExperienceItem(
    val organization: String,
    val role: String,
    val department: String,
    val supervisor: String,
    val location: String,
    val duration: String,
    val highlights: List<String>,
)

enum class ProjectSimulatorType {
    ALU_4BIT,
    SMART_DUSTBIN,
}

@Immutable
data class ProjectItem(
    val id: String,
    val title: String,
    val year: String,
    val techStack: List<String>,
    val summary: String,
    val highlights: List<String>,
    val simulatorType: ProjectSimulatorType,
)

@Immutable
data class EducationItem(
    val institution: String,
    val degree: String,
    val location: String,
    val period: String,
    val scoreLabel: String,
    val scoreValue: String,
    val progressRatio: Float,
)

@Immutable
data class AchievementItem(
    val title: String,
    val description: String,
    val badge: String,
)

@Immutable
data class LeadershipItem(
    val role: String,
    val organization: String,
    val institution: String,
    val period: String,
    val focus: String,
)

@Immutable
data class CertificationItem(
    val title: String,
    val issuer: String,
    val meta: String,
    val category: String,
)

enum class AluOperation(
    val opcode: String,
    val label: String,
    val verilogExpr: String,
) {
    ADD("000", "ADD", "A + B"),
    SUB("001", "SUB", "A - B"),
    AND("010", "AND", "A & B"),
    OR("011", "OR", "A | B"),
    XOR("100", "XOR", "A ^ B"),
    NOT_A("101", "NOT A", "~A"),
    SHL_A("110", "SHL A", "A << 1"),
    CMP("111", "A > B", "(A > B) ? 4'd1 : 4'd0"),
}
