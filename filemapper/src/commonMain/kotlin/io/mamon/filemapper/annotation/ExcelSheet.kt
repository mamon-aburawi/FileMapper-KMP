@file:OptIn(ExperimentalSerializationApi::class)

package io.mamon.filemapper.annotation

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialInfo

/**
 * Maps a Kotlin data class to a specific sheet name in an Excel file.
 *
 * @param name The name of the sheet (e.g., "Employees", "Sheet2").
 */
@SerialInfo
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class ExcelSheet(val name: String)
