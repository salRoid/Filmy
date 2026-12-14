package tech.salroid.filmy.ui.common

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import tech.salroid.filmy.R

/**
 * Turns TMDB's `known_for_department` (e.g. "Acting", "Directing") into a
 * localized role label ("Actor", "Director"). Unknown departments fall back
 * to the raw value so nothing disappears if TMDB adds a new one.
 */
@Composable
fun personRoleLabel(department: String): String =
    departmentRoleRes(department)?.let { stringResource(it) } ?: department

@StringRes
private fun departmentRoleRes(department: String): Int? = when (department.trim().lowercase()) {
    "acting" -> R.string.person_role_acting
    "directing" -> R.string.person_role_directing
    "writing" -> R.string.person_role_writing
    "production" -> R.string.person_role_production
    "editing" -> R.string.person_role_editing
    "camera" -> R.string.person_role_camera
    "sound" -> R.string.person_role_sound
    "art" -> R.string.person_role_art
    "costume & make-up" -> R.string.person_role_costume_makeup
    "visual effects" -> R.string.person_role_visual_effects
    "lighting" -> R.string.person_role_lighting
    "crew" -> R.string.person_role_crew
    "creator" -> R.string.person_role_creator
    else -> null
}
