package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.decorations.AuraCatalog
import com.example.decorations.AuraConfig
import com.example.decorations.AvatarSource
import com.example.decorations.PresenceStatus

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CustomizationSheet(
  config: AuraConfig,
  selectedAvatar: AvatarSource,
  presenceStatus: PresenceStatus,
  displayName: String,
  usernameHandle: String,
  bio: String,
  onSpeedChange: (Float) -> Unit,
  onIntensityChange: (Float) -> Unit,
  onThicknessChange: (Float) -> Unit,
  onAccentChange: (Color?) -> Unit,
  onBannerAuraChange: (Boolean) -> Unit,
  onSelectBuiltInAvatar: (AvatarSource.BuiltIn) -> Unit,
  onPickGalleryPhoto: () -> Unit,
  onSelectPresence: (PresenceStatus) -> Unit,
  onUpdateProfileIdentity: (String, String, String) -> Unit,
  onReset: () -> Unit,
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var nameDraft by remember(displayName) { mutableStateOf(displayName) }
  var handleDraft by remember(usernameHandle) { mutableStateOf(usernameHandle) }
  var bioDraft by remember(bio) { mutableStateOf(bio) }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surface,
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 20.dp)
          .padding(bottom = 24.dp)
          .navigationBarsPadding(),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Customize Aura & Profile",
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
        TextButton(onClick = onReset, modifier = Modifier.testTag("reset_config_button")) {
          Icon(
            imageVector = Icons.Filled.RestartAlt,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.size(4.dp))
          Text("Reset")
        }
      }

      // Animation Motion Sliders
      SliderControlRow(
        label = "Animation Speed",
        valueText = "${String.format(java.util.Locale.US, "%.1f", config.speedMultiplier)}x",
        value = config.speedMultiplier,
        range = 0.4f..2.4f,
        onValueChange = onSpeedChange,
        tag = "speed_slider",
      )
      SliderControlRow(
        label = "Glow & Particle Intensity",
        valueText = "${(config.intensity * 100).toInt()}%",
        value = config.intensity,
        range = 0.5f..1.5f,
        onValueChange = onIntensityChange,
        tag = "intensity_slider",
      )
      SliderControlRow(
        label = "Ring Stroke Weight",
        valueText = "${String.format(java.util.Locale.US, "%.1f", config.ringThicknessMultiplier)}x",
        value = config.ringThicknessMultiplier,
        range = 0.6f..1.6f,
        onValueChange = onThicknessChange,
        tag = "thickness_slider",
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Animated Profile Banner",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Switch(
          checked = config.showBannerAura,
          onCheckedChange = onBannerAuraChange,
          modifier = Modifier.testTag("banner_aura_switch"),
        )
      }

      // Accent Color Override
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
          text = "Primary Color Override",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          AuraCatalog.accentSwatches.forEach { (color, label) ->
            val isSelected = config.accentOverride == color
            Box(
              modifier =
                Modifier.size(42.dp)
                  .clip(CircleShape)
                  .background(
                    color ?: MaterialTheme.colorScheme.surfaceContainerHigh,
                  )
                  .border(
                    width = if (isSelected) 2.5.dp else 1.dp,
                    color =
                      if (isSelected) MaterialTheme.colorScheme.onSurface
                      else MaterialTheme.colorScheme.outline,
                    shape = CircleShape,
                  )
                  .clickable { onAccentChange(color) }
                  .testTag("swatch_$label"),
              contentAlignment = Alignment.Center,
            ) {
              if (color == null) {
                Text(
                  text = "Auto",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              } else if (isSelected) {
                Icon(
                  imageVector = Icons.Filled.Check,
                  contentDescription = "Selected $label",
                  tint = Color.Black,
                  modifier = Modifier.size(18.dp),
                )
              }
            }
          }
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      // Avatar Source Selection
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
          text = "Sample Avatar",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Row(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          AuraCatalog.builtInAvatars.forEach { builtIn ->
            val isSelected = selectedAvatar == builtIn
            Box(
              modifier =
                Modifier.size(56.dp)
                  .clip(CircleShape)
                  .border(
                    width = if (isSelected) 2.5.dp else 1.dp,
                    color =
                      if (isSelected) MaterialTheme.colorScheme.primary
                      else MaterialTheme.colorScheme.outline,
                    shape = CircleShape,
                  )
                  .clickable { onSelectBuiltInAvatar(builtIn) }
                  .testTag("avatar_option_${builtIn.label}"),
            ) {
              Image(
                painter = painterResource(id = builtIn.resId),
                contentDescription = builtIn.label,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize(),
              )
            }
          }
          OutlinedButton(
            onClick = onPickGalleryPhoto,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.testTag("sheet_pick_photo_button"),
          ) {
            Text("Gallery")
          }
        }
      }

      // Presence Status Selector
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
          text = "Presence Status",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          PresenceStatus.entries.forEach { status ->
            FilterChip(
              selected = presenceStatus == status,
              onClick = { onSelectPresence(status) },
              label = { Text(status.label) },
              leadingIcon = {
                Box(
                  modifier =
                    Modifier.size(9.dp).clip(CircleShape).background(status.dotColor)
                )
              },
              modifier = Modifier.testTag("status_chip_${status.name}"),
            )
          }
        }
      }

      // Profile Text Editor
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
          text = "Profile Preview Text",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        OutlinedTextField(
          value = nameDraft,
          onValueChange = {
            nameDraft = it
            onUpdateProfileIdentity(it, handleDraft, bioDraft)
          },
          label = { Text("Display Name") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("display_name_input"),
        )
        OutlinedTextField(
          value = handleDraft,
          onValueChange = {
            handleDraft = it
            onUpdateProfileIdentity(nameDraft, it, bioDraft)
          },
          label = { Text("Username Handle") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("handle_input"),
        )
        OutlinedTextField(
          value = bioDraft,
          onValueChange = {
            bioDraft = it
            onUpdateProfileIdentity(nameDraft, handleDraft, it)
          },
          label = { Text("Profile Bio") },
          maxLines = 2,
          modifier = Modifier.fillMaxWidth().testTag("bio_input"),
        )
      }

      Spacer(modifier = Modifier.height(6.dp))
    }
  }
}

@Composable
private fun SliderControlRow(
  label: String,
  valueText: String,
  value: Float,
  range: ClosedFloatingPointRange<Float>,
  onValueChange: (Float) -> Unit,
  tag: String,
) {
  Column {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = valueText,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.primary,
      )
    }
    Slider(
      value = value,
      onValueChange = onValueChange,
      valueRange = range,
      modifier = Modifier.fillMaxWidth().testTag(tag),
    )
  }
}
