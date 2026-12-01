package com.example.ui

import android.net.Uri
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.decorations.AuraCatalog
import com.example.decorations.AuraCategory
import com.example.decorations.AuraConfig
import com.example.decorations.AuraPreset
import com.example.decorations.AvatarSource
import com.example.decorations.PresenceStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AuraUiState(
  val allPresets: List<AuraPreset> = AuraCatalog.presets,
  val selectedCategory: AuraCategory = AuraCategory.ALL,
  val selectedPreset: AuraPreset = AuraCatalog.presets.first(),
  val selectedAvatar: AvatarSource = AuraCatalog.builtInAvatars.first(),
  val presenceStatus: PresenceStatus = PresenceStatus.ONLINE,
  val displayName: String = "NovaKitsune",
  val usernameHandle: String = "@novakitsune.dev",
  val bio: String = "Open-source Jetpack Compose creator • 100% original procedural frames",
  val config: AuraConfig = AuraConfig(),
  val isPlaying: Boolean = true,
  val searchQuery: String = "",
) {
  val filteredPresets: List<AuraPreset>
    get() =
      allPresets.filter { preset ->
        val matchesCategory =
          selectedCategory == AuraCategory.ALL || preset.category == selectedCategory
        val query = searchQuery.trim()
        val matchesQuery =
          query.isEmpty() ||
            preset.name.contains(query, ignoreCase = true) ||
            preset.tagline.contains(query, ignoreCase = true) ||
            preset.category.label.contains(query, ignoreCase = true)
        matchesCategory && matchesQuery
      }
}

class AuraViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(AuraUiState())
  val uiState: StateFlow<AuraUiState> = _uiState.asStateFlow()

  fun selectPreset(preset: AuraPreset) {
    _uiState.update { it.copy(selectedPreset = preset) }
  }

  fun selectCategory(category: AuraCategory) {
    _uiState.update { it.copy(selectedCategory = category) }
  }

  fun updateSearchQuery(query: String) {
    _uiState.update { it.copy(searchQuery = query) }
  }

  fun cycleBuiltInAvatar() {
    val avatars = AuraCatalog.builtInAvatars
    _uiState.update { state ->
      val currentIdx = avatars.indexOf(state.selectedAvatar)
      val next = avatars[(currentIdx + 1) % avatars.size]
      state.copy(selectedAvatar = next)
    }
  }

  fun selectBuiltInAvatar(avatar: AvatarSource.BuiltIn) {
    _uiState.update { it.copy(selectedAvatar = avatar) }
  }

  fun setCustomAvatarUri(uri: Uri) {
    _uiState.update { it.copy(selectedAvatar = AvatarSource.CustomUri(uri)) }
  }

  fun cyclePresenceStatus() {
    val values = PresenceStatus.entries
    _uiState.update { state ->
      val next = values[(state.presenceStatus.ordinal + 1) % values.size]
      state.copy(presenceStatus = next)
    }
  }

  fun setPresenceStatus(status: PresenceStatus) {
    _uiState.update { it.copy(presenceStatus = status) }
  }

  fun togglePlayPause() {
    _uiState.update { it.copy(isPlaying = !it.isPlaying) }
  }

  fun randomizePreset() {
    _uiState.update { state ->
      val candidates = state.allPresets.filter { it.id != state.selectedPreset.id }
      val next = candidates.randomOrNull() ?: state.selectedPreset
      state.copy(selectedPreset = next)
    }
  }

  fun updateSpeed(speed: Float) {
    _uiState.update { it.copy(config = it.config.copy(speedMultiplier = speed)) }
  }

  fun updateIntensity(intensity: Float) {
    _uiState.update { it.copy(config = it.config.copy(intensity = intensity)) }
  }

  fun updateThickness(thickness: Float) {
    _uiState.update { it.copy(config = it.config.copy(ringThicknessMultiplier = thickness)) }
  }

  fun setAccentOverride(color: Color?) {
    _uiState.update { it.copy(config = it.config.copy(accentOverride = color)) }
  }

  fun setShowBannerAura(show: Boolean) {
    _uiState.update { it.copy(config = it.config.copy(showBannerAura = show)) }
  }

  fun updateProfileIdentity(displayName: String, handle: String, bio: String) {
    _uiState.update {
      it.copy(
        displayName = displayName.ifBlank { "NovaKitsune" },
        usernameHandle = handle.ifBlank { "@novakitsune.dev" },
        bio = bio,
      )
    }
  }

  fun resetConfig() {
    _uiState.update { it.copy(config = AuraConfig()) }
  }
}
