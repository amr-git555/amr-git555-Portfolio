package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AluOperation
import com.example.ui.AluLabState
import com.example.ui.SmartDustbinLabState
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AluInteractiveSimulator(
    aluLab: AluLabState,
    onToggleBitA: (Int) -> Unit,
    onToggleBitB: (Int) -> Unit,
    onSelectOp: (AluOperation) -> Unit,
    modifier: Modifier = Modifier,
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    GlassBentoCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("alu_simulator_card"),
        accentBorder = primary.copy(alpha = 0.45f),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        text = "LIVE RTL SANDBOX",
                        style = MaterialTheme.typography.labelSmall,
                        color = primary,
                    )
                    Text(
                        text = "4-Bit ALU Datapath",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                ) {
                    Text(
                        text = "OP ${aluLab.operation.opcode}",
                        style = MaterialTheme.typography.labelMedium,
                        color = primary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(116.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh, RoundedCornerShape(16.dp))
                    .padding(12.dp),
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val centerX = w * 0.5f

                    drawLine(primary, Offset(w * 0.14f, h * 0.28f), Offset(centerX - 34.dp.toPx(), h * 0.28f), strokeWidth = 2.5.dp.toPx())
                    drawLine(secondary, Offset(w * 0.14f, h * 0.72f), Offset(centerX - 34.dp.toPx(), h * 0.72f), strokeWidth = 2.5.dp.toPx())
                    drawLine(tertiary, Offset(centerX + 34.dp.toPx(), h * 0.5f), Offset(w * 0.86f, h * 0.5f), strokeWidth = 3.5.dp.toPx())

                    val aluPath = Path().apply {
                        moveTo(centerX - 34.dp.toPx(), h * 0.12f)
                        lineTo(centerX + 34.dp.toPx(), h * 0.28f)
                        lineTo(centerX + 34.dp.toPx(), h * 0.72f)
                        lineTo(centerX - 34.dp.toPx(), h * 0.88f)
                        lineTo(centerX - 34.dp.toPx(), h * 0.60f)
                        lineTo(centerX - 20.dp.toPx(), h * 0.50f)
                        lineTo(centerX - 34.dp.toPx(), h * 0.40f)
                        close()
                    }
                    drawPath(aluPath, color = primary.copy(alpha = 0.15f))
                    drawPath(aluPath, color = primary, style = Stroke(width = 2.dp.toPx()))
                }

                Column(
                    modifier = Modifier.align(Alignment.CenterStart),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    Text(
                        text = "A=${aluLab.inputA} (${aluLab.inputA.toString(2).padStart(4, '0')})",
                        style = MaterialTheme.typography.labelSmall,
                        color = primary,
                    )
                    Text(
                        text = "B=${aluLab.inputB} (${aluLab.inputB.toString(2).padStart(4, '0')})",
                        style = MaterialTheme.typography.labelSmall,
                        color = secondary,
                    )
                }

                Text(
                    text = aluLab.operation.label,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.align(Alignment.Center),
                )

                Column(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    horizontalAlignment = Alignment.End,
                ) {
                    Text(
                        text = "Y = ${aluLab.result4Bit}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = tertiary,
                    )
                    Text(
                        text = "4'b${aluLab.result4Bit.toString(2).padStart(4, '0')}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }

            BitRegisterRow(
                label = "Input A",
                value = aluLab.inputA,
                accentColor = primary,
                tagPrefix = "alu_a",
                onToggleBit = onToggleBitA,
            )
            BitRegisterRow(
                label = "Input B",
                value = aluLab.inputB,
                accentColor = secondary,
                tagPrefix = "alu_b",
                onToggleBit = onToggleBitB,
            )

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Opcode",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    AluOperation.entries.forEach { op ->
                        FilterChip(
                            selected = aluLab.operation == op,
                            onClick = { onSelectOp(op) },
                            label = { Text(op.label) },
                            modifier = Modifier.testTag("alu_op_${op.name.lowercase()}"),
                            shape = CircleShape,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = primary,
                            ),
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                FlagBadge("CARRY / BORROW", aluLab.carryFlag, Modifier.weight(1f))
                FlagBadge("ZERO FLAG", aluLab.zeroFlag, Modifier.weight(1f))
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "always @(*) case(op)\n  3'b${aluLab.operation.opcode}: {carry, Y} = ${aluLab.operation.verilogExpr};\nendcase // Y = 4'b${aluLab.result4Bit.toString(2).padStart(4, '0')} (${aluLab.result4Bit})",
                    style = MaterialTheme.typography.labelSmall,
                    color = primary,
                    modifier = Modifier.padding(14.dp),
                )
            }
        }
    }
}

@Composable
private fun BitRegisterRow(
    label: String,
    value: Int,
    accentColor: Color,
    tagPrefix: String,
    onToggleBit: (Int) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "DEC $value • 0x${value.toString(16).uppercase()}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (bit in 3 downTo 0) {
                val isHigh = ((value shr bit) and 1) == 1
                Surface(
                    onClick = { onToggleBit(bit) },
                    modifier = Modifier.testTag("${tagPrefix}_bit_$bit"),
                    shape = RoundedCornerShape(12.dp),
                    color = if (isHigh) accentColor else MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(1.dp, accentColor.copy(alpha = if (isHigh) 0.9f else 0.35f)),
                ) {
                    Box(
                        modifier = Modifier.size(48.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = if (isHigh) "1" else "0",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (isHigh) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FlagBadge(
    name: String,
    active: Boolean,
    modifier: Modifier = Modifier,
) {
    val activeColor = MaterialTheme.colorScheme.primary
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = if (active) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, if (active) activeColor.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = if (active) "1" else "0",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = if (active) activeColor else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
fun SmartDustbinInteractiveSimulator(
    lab: SmartDustbinLabState,
    onDistanceChange: (Float) -> Unit,
    onToggleObstacle: () -> Unit,
    onToggleDrive: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    val infiniteTransition = rememberInfiniteTransition(label = "radar_wave")
    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "wave_phase",
    )

    GlassBentoCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("dustbin_simulator_card"),
        accentBorder = primary.copy(alpha = 0.45f),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        text = "EMBEDDED SANDBOX",
                        style = MaterialTheme.typography.labelSmall,
                        color = primary,
                    )
                    Text(
                        text = "Ultrasonic + Servo + L298N",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = if (lab.lidOpen) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                ) {
                    Text(
                        text = "SERVO ${lab.servoAngleDeg}°",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (lab.lidOpen) primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh, RoundedCornerShape(16.dp))
                    .padding(12.dp),
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val binLeft = size.width * 0.14f
                    val binTop = size.height * 0.42f
                    val binWidth = 72.dp.toPx()
                    val binHeight = 58.dp.toPx()

                    drawRoundRect(
                        color = secondary.copy(alpha = 0.18f),
                        topLeft = Offset(binLeft, binTop),
                        size = Size(binWidth, binHeight),
                        cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx()),
                    )
                    drawRoundRect(
                        color = secondary,
                        topLeft = Offset(binLeft, binTop),
                        size = Size(binWidth, binHeight),
                        cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx()),
                        style = Stroke(width = 2.dp.toPx()),
                    )

                    drawCircle(tertiary, radius = 6.5.dp.toPx(), center = Offset(binLeft + 15.dp.toPx(), binTop + binHeight + 6.dp.toPx()))
                    drawCircle(tertiary, radius = 6.5.dp.toPx(), center = Offset(binLeft + binWidth - 15.dp.toPx(), binTop + binHeight + 6.dp.toPx()))

                    val pivot = Offset(binLeft, binTop - 2.dp.toPx())
                    rotate(degrees = -lab.servoAngleDeg.toFloat(), pivot = pivot) {
                        drawLine(
                            color = primary,
                            start = pivot,
                            end = Offset(binLeft + binWidth, binTop - 2.dp.toPx()),
                            strokeWidth = 5.dp.toPx(),
                        )
                    }

                    // Live animated ultrasonic ping arcs
                    val sensorOrigin = Offset(binLeft + binWidth + 6.dp.toPx(), binTop + binHeight * 0.45f)
                    for (i in 0..2) {
                        val t = (wavePhase + i * 0.33f) % 1f
                        val r = (10f + t * 44f).dp.toPx()
                        val alpha = (1f - t) * if (lab.lidOpen) 0.9f else 0.45f
                        drawArc(
                            color = primary.copy(alpha = alpha),
                            startAngle = -38f,
                            sweepAngle = 76f,
                            useCenter = false,
                            topLeft = Offset(sensorOrigin.x - r, sensorOrigin.y - r),
                            size = Size(r * 2f, r * 2f),
                            style = Stroke(width = 2.2.dp.toPx()),
                        )
                    }
                }

                Column(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = if (lab.lidOpen) "LID OPEN (90°)" else "LID CLOSED (0°)",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (lab.lidOpen) primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = "Ping ${lab.humanDistanceCm.roundToInt()} cm",
                        style = MaterialTheme.typography.labelSmall,
                        color = secondary,
                    )
                    Text(
                        text = lab.motorMode,
                        style = MaterialTheme.typography.labelSmall,
                        color = tertiary,
                    )
                }
            }

            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "Ultrasonic Target Distance",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "${lab.humanDistanceCm.roundToInt()} cm (<= 35 cm triggers)",
                        style = MaterialTheme.typography.labelSmall,
                        color = primary,
                    )
                }
                Slider(
                    value = lab.humanDistanceCm,
                    onValueChange = onDistanceChange,
                    valueRange = 5f..150f,
                    modifier = Modifier.testTag("dustbin_distance_slider"),
                    colors = SliderDefaults.colors(
                        thumbColor = primary,
                        activeTrackColor = primary,
                    ),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Chassis Drive (L298N)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Auto-holds when lid opens",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = lab.driveEnabled,
                    onCheckedChange = { onToggleDrive() },
                    modifier = Modifier.testTag("dustbin_drive_switch"),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Front Obstacle Sensor",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Differential steer avoidance",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = lab.obstacleAhead,
                    onCheckedChange = { onToggleObstacle() },
                    modifier = Modifier.testTag("dustbin_obstacle_switch"),
                )
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "L298N: ${lab.l298nPins}\nServo PWM: ${if (lab.lidOpen) "2000us (90°)" else "1000us (0°)"}",
                    style = MaterialTheme.typography.labelSmall,
                    color = primary,
                    modifier = Modifier.padding(14.dp),
                )
            }
        }
    }
}
