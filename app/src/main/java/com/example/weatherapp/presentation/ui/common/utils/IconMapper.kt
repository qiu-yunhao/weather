package com.example.weatherapp.presentation.ui.common.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.WbCloudy
import androidx.compose.material.icons.rounded.FilterDrama
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.SevereCold
import androidx.compose.material.icons.rounded.Thunderstorm
import androidx.compose.ui.graphics.vector.ImageVector

object IconMapper {
    
    fun getWeatherIcon(iconCode: String): ImageVector {
        return when {
            iconCode.contains("100") -> Icons.Filled.WbSunny // 晴
            iconCode.contains("101") -> Icons.Outlined.WbCloudy // 多云
            iconCode.contains("102") -> Icons.Outlined.WbCloudy // 少云
            iconCode.contains("103") -> Icons.Outlined.WbCloudy // 晴间多云
            iconCode.contains("104") -> Icons.Filled.Cloud // 阴
            iconCode.contains("200") -> Icons.Filled.WaterDrop // 有风
            iconCode.contains("201") -> Icons.Filled.WaterDrop // 平静
            iconCode.contains("202") -> Icons.Filled.WaterDrop // 微风
            iconCode.contains("203") -> Icons.Filled.WaterDrop // 和风
            iconCode.contains("204") -> Icons.Filled.WaterDrop // 清风
            iconCode.contains("205") -> Icons.Filled.WaterDrop // 强风
            iconCode.contains("206") -> Icons.Filled.WaterDrop // 疾风
            iconCode.contains("207") -> Icons.Filled.WaterDrop // 大风
            iconCode.contains("208") -> Icons.Filled.WaterDrop // 烈风
            iconCode.contains("209") -> Icons.Filled.WaterDrop // 风暴
            iconCode.contains("210") -> Icons.Filled.WaterDrop // 狂爆风
            iconCode.contains("211") -> Icons.Filled.WaterDrop // 飓风
            iconCode.contains("212") -> Icons.Filled.WaterDrop // 龙卷风
            iconCode.contains("213") -> Icons.Filled.WaterDrop // 热带风暴
            iconCode.contains("300") -> Icons.Filled.WaterDrop // 阵雨
            iconCode.contains("301") -> Icons.Filled.WaterDrop // 强阵雨
            iconCode.contains("302") -> Icons.Rounded.Thunderstorm // 雷阵雨
            iconCode.contains("303") -> Icons.Rounded.Thunderstorm // 强雷阵雨
            iconCode.contains("304") -> Icons.Rounded.Grain // 冰雹
            iconCode.contains("305") -> Icons.Filled.WaterDrop // 小雨
            iconCode.contains("306") -> Icons.Filled.WaterDrop // 中雨
            iconCode.contains("307") -> Icons.Filled.WaterDrop // 大雨
            iconCode.contains("308") -> Icons.Filled.WaterDrop // 极端降雨
            iconCode.contains("309") -> Icons.Filled.WaterDrop // 毛毛雨/细雨
            iconCode.contains("310") -> Icons.Filled.WaterDrop // 暴雨
            iconCode.contains("311") -> Icons.Filled.WaterDrop // 大暴雨
            iconCode.contains("312") -> Icons.Filled.WaterDrop // 特大暴雨
            iconCode.contains("313") -> Icons.Rounded.Grain // 冻雨
            iconCode.contains("314") -> Icons.Filled.WaterDrop // 小到中雨
            iconCode.contains("315") -> Icons.Filled.WaterDrop // 中到大雨
            iconCode.contains("316") -> Icons.Filled.WaterDrop // 大到暴雨
            iconCode.contains("317") -> Icons.Filled.WaterDrop // 暴雨到大暴雨
            iconCode.contains("318") -> Icons.Filled.WaterDrop // 大暴雨到特大暴雨
            iconCode.contains("399") -> Icons.Filled.WaterDrop // 雨
            iconCode.contains("400") -> Icons.Filled.AcUnit // 小雪
            iconCode.contains("401") -> Icons.Filled.AcUnit // 中雪
            iconCode.contains("402") -> Icons.Filled.AcUnit // 大雪
            iconCode.contains("403") -> Icons.Filled.AcUnit // 暴雪
            iconCode.contains("404") -> Icons.Rounded.Grain // 雨夹雪
            iconCode.contains("405") -> Icons.Rounded.Grain // 雨雪天气
            iconCode.contains("406") -> Icons.Rounded.Grain // 阵雨夹雪
            iconCode.contains("407") -> Icons.Filled.AcUnit // 阵雪
            iconCode.contains("408") -> Icons.Filled.AcUnit // 小到中雪
            iconCode.contains("409") -> Icons.Filled.AcUnit // 中到大雪
            iconCode.contains("410") -> Icons.Filled.AcUnit // 大到暴雪
            iconCode.contains("499") -> Icons.Filled.AcUnit // 雪
            iconCode.contains("500") -> Icons.Rounded.FilterDrama // 薄雾
            iconCode.contains("501") -> Icons.Rounded.FilterDrama // 雾
            iconCode.contains("502") -> Icons.Rounded.FilterDrama // 霾
            iconCode.contains("503") -> Icons.Rounded.FilterDrama // 扬沙
            iconCode.contains("504") -> Icons.Rounded.FilterDrama // 浮尘
            iconCode.contains("507") -> Icons.Rounded.SevereCold // 沙尘暴
            iconCode.contains("508") -> Icons.Rounded.SevereCold // 强沙尘暴
            iconCode.contains("509") -> Icons.Rounded.FilterDrama // 浓雾
            iconCode.contains("510") -> Icons.Rounded.FilterDrama // 强浓雾
            iconCode.contains("511") -> Icons.Rounded.FilterDrama // 中度霾
            iconCode.contains("512") -> Icons.Rounded.FilterDrama // 重度霾
            iconCode.contains("513") -> Icons.Rounded.FilterDrama // 严重霾
            iconCode.contains("514") -> Icons.Rounded.FilterDrama // 大雾
            iconCode.contains("515") -> Icons.Rounded.FilterDrama // 特强浓雾
            iconCode.contains("900") -> Icons.Filled.FlashOn // 热
            iconCode.contains("901") -> Icons.Rounded.SevereCold // 冷
            iconCode.contains("999") -> Icons.Filled.Cloud // 未知
            else -> Icons.Filled.Cloud
        }
    }
    
    fun getWeatherIconTint(iconCode: String): Long {
        return when {
            iconCode.contains("100") -> 0xFFFFB74D // 晴 - 橙色
            iconCode.contains("101") -> 0xFF90A4AE // 多云 - 灰色
            iconCode.contains("102") -> 0xFF90A4AE // 少云 - 灰色
            iconCode.contains("103") -> 0xFF90A4AE // 晴间多云 - 灰色
            iconCode.contains("104") -> 0xFF757575 // 阴 - 深灰
            iconCode.contains("300") -> 0xFF64B5F6 // 雨 - 蓝色
            iconCode.contains("301") -> 0xFF2196F3 // 强阵雨 - 深蓝
            iconCode.contains("302") -> 0xFF7986CB // 雷阵雨 - 靛蓝
            iconCode.contains("303") -> 0xFF5C6BC0 // 强雷阵雨 - 深靛
            iconCode.contains("304") -> 0xFFE3F2FD // 冰雹 - 浅蓝
            iconCode.contains("400") -> 0xFFE3F2FD // 雪 - 浅蓝
            iconCode.contains("401") -> 0xFFBBDEFB // 中雪 - 蓝
            iconCode.contains("402") -> 0xFF90CAF9 // 大雪 - 深蓝
            iconCode.contains("500") -> 0xFFBDBDBD // 雾 - 灰色
            iconCode.contains("501") -> 0xFF9E9E9E // 雾 - 深灰
            iconCode.contains("502") -> 0xFF757575 // 霾 - 更深灰
            else -> 0xFF000000 // 默认黑色
        }.toLong()
    }
}