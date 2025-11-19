package com.example.dreamcycle.presentation.compenent.charts

import android.content.Context
import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.example.dreamcycle.domain.model.WeeklySleepData
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet

@Composable
fun SleepDurationChart(
    weeklyData: List<WeeklySleepData>,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->
            BarChart(context).apply {
                setupSleepChart()
                setData(createSleepData(weeklyData))
                animateY(1000)
            }
        },
        modifier = modifier
    )
}

@Composable
fun BarChart(x0: Context) {
    TODO("Not yet implemented")
}

@Composable
fun SleepQualityChart(
    weeklyData: List<WeeklySleepData>,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->
            LineChart(context).apply {
                setupQualityChart()
                setData(createQualityData(weeklyData))
                animateX(1000)
            }
        },
        modifier = modifier
    )
}

private fun BarChart.setupSleepChart() {
    description.isEnabled = false
    setDrawGridBackground(false)
    setTouchEnabled(true)
    isDragEnabled = true

    xAxis.position = XAxis.XAxisPosition.BOTTOM
    axisLeft.setDrawGridLines(true)
    axisRight.isEnabled = false
    legend.isEnabled = false
}

private fun LineChart.setupQualityChart() {
    description.isEnabled = false
    setDrawGridBackground(false)
    setTouchEnabled(true)

    xAxis.position = XAxis.XAxisPosition.BOTTOM
    axisLeft.setDrawGridLines(true)
    axisRight.isEnabled = false
    legend.isEnabled = false
}

private fun createSleepData(weeklyData: List<WeeklySleepData>): BarData {
    val entries = weeklyData.mapIndexed { index, data ->
        BarEntry(index.toFloat(), (data.duration / 60f))
    }

    val dataSet = BarDataSet(entries, "Durée de sommeil").apply {
        color = Color.parseColor("#4A90E2")
        valueTextSize = 12f
    }

    return BarData(dataSet)
}

private fun createQualityData(weeklyData: List<WeeklySleepData>): LineData {
    val entries = weeklyData.mapIndexed { index, data ->
        LineEntry(index.toFloat(), data.quality)
    }

    val dataSet = LineDataSet(entries, "Qualité").apply {
        color = Color.parseColor("#7ED321")
        valueTextSize = 12f
    }

    return LineData(dataSet)
}