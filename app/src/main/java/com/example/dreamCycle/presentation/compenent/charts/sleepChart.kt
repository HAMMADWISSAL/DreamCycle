package com.example.dreamcycle.presentation.compenent.charts

import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.dreamcycle.domain.model.WeeklySleepData
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.Entry // <-- CORRECT IMPORT
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.ValueFormatter
import androidx.core.graphics.toColorInt

@Composable
fun SleepDurationChart(
    weeklyData: List<WeeklySleepData>,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->
            // This now correctly refers to the library's BarChart class
            BarChart(context).apply {
                setupSleepChart(weeklyData.map { it.dayOfWeek })
                data = createSleepData(weeklyData)
                invalidate() // Use invalidate() to refresh the chart
                animateY(1000)
            }
        },
        update = { chart -> // Use the update block to handle recomposition
            chart.data = createSleepData(weeklyData)
            chart.invalidate()
        },
        modifier = modifier
    )
}

// The conflicting Composable function has been removed.

@Composable
fun SleepQualityChart(
    weeklyData: List<WeeklySleepData>,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->
            LineChart(context).apply {
                setupQualityChart(weeklyData.map { it.dayOfWeek })
                data = createQualityData(weeklyData)
                invalidate()
                animateX(1000)
            }
        },
        update = { chart ->
            chart.data = createQualityData(weeklyData)
            chart.invalidate()
        },
        modifier = modifier
    )
}

private fun BarChart.setupSleepChart(days: List<String>) {
    description.isEnabled = false
    setDrawGridBackground(false)
    setTouchEnabled(true)
    isDragEnabled = true

    // X-Axis setup
    xAxis.position = XAxis.XAxisPosition.BOTTOM
    xAxis.setDrawGridLines(false)
    xAxis.granularity = 1f
    xAxis.valueFormatter = object : ValueFormatter() {
        override fun getFormattedValue(value: Float): String {
            return days.getOrNull(value.toInt()) ?: ""
        }
    }

    // Y-Axis setup
    axisLeft.setDrawGridLines(true)
    axisLeft.axisMinimum = 0f // Start Y-axis at 0
    axisRight.isEnabled = false
    legend.isEnabled = false
}

private fun LineChart.setupQualityChart(days: List<String>) {
    description.isEnabled = false
    setDrawGridBackground(false)
    setTouchEnabled(true)

    // X-Axis setup
    xAxis.position = XAxis.XAxisPosition.BOTTOM
    xAxis.setDrawGridLines(false)
    xAxis.granularity = 1f
    xAxis.valueFormatter = object : ValueFormatter() {
        override fun getFormattedValue(value: Float): String {
            return days.getOrNull(value.toInt()) ?: ""
        }
    }

    // Y-Axis setup
    axisLeft.setDrawGridLines(true)
    axisLeft.axisMinimum = 0f
    axisLeft.axisMaximum = 5f // Assuming quality is 0-5
    axisRight.isEnabled = false
    legend.isEnabled = false
}

private fun createSleepData(weeklyData: List<WeeklySleepData>): BarData {
    val entries = weeklyData.mapIndexed { index, data ->
        // Assuming duration is in minutes, convert to hours
        BarEntry(index.toFloat(), data.duration / 60f)
    }

    val dataSet = BarDataSet(entries, "Durée de sommeil").apply {
        color = Color.parseColor("#4A90E2")
        valueTextColor = Color.BLACK
        valueTextSize = 10f
    }

    return BarData(dataSet)
}

private fun createQualityData(weeklyData: List<WeeklySleepData>): LineData {
    val entries = weeklyData.mapIndexed { index, data ->
        // CORRECTED: Use Entry instead of LineEntry
        Entry(index.toFloat(), data.quality.toFloat())
    }

    val dataSet = LineDataSet(entries, "Qualité").apply {
        color = Color.parseColor("#7ED321")
        valueTextColor = Color.BLACK
        valueTextSize = 10f
        setCircleColor("#7ED321".toColorInt())
        circleRadius = 4f
        lineWidth = 2f
    }

    return LineData(dataSet)
}
