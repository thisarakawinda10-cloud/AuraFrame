package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.decorations.AuraAvatarFrame
import com.example.decorations.AuraConfig
import com.example.decorations.AuraPreset
import com.example.decorations.AvatarImageContent
import com.example.decorations.AvatarSource
import com.example.decorations.PresenceStatus
import com.example.decorations.ProfileBannerAura

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfilePreviewCard(
  preset: AuraPreset,
  avatarSource: AvatarSource,
  presenceStatus: PresenceStatus,
  displayName: String,
  usernameHandle: String,
  bio: String,
  config: AuraConfig,
  isPlaying: Boolean,
  onTogglePlayPause: () -> Unit,
  onRandomize: () -> Unit,
  onCyclePresence: () -> Unit,
  onPickPhoto: () -> Unit,
  onOpenCustomize: () -> Unit,
  onOpenCodeSheet: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier.fillMaxWidth().testTag("profile_preview_card"),
    shape = RoundedCornerShape(24.dp),
    colors =
      CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column {
      // Animated Banner Header + Floating Controls
      Box(modifier = Modifier.fillMaxWidth().height(112.dp)) {
        ProfileBannerAura(
          preset = preset,
          config = config,
          isPlaying = isPlaying,
          modifier = Modifier.matchParentSize(),
        )

        // Category + ID pill top-left
        Surface(
          modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
          shape = RoundedCornerShape(50),
          color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.AutoAwesome,
              contentDescription = null,
              tint = config.accentOverride ?: preset.primaryColor,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = "#${preset.id.toString().padStart(2, '0')} • ${preset.category.label}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }

        // Play/Pause + Shuffle top-right
        Row(
          modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          FilledTonalIconButton(
            onClick = onTogglePlayPause,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("play_pause_button"),
          ) {
            Icon(
              imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
              contentDescription = if (isPlaying) "Pause animation" else "Play animation",
            )
          }
          FilledTonalIconButton(
            onClick = onRandomize,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("randomize_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Shuffle,
              contentDescription = stringResource(R.string.cd_randomize),
            )
          }
        }
      }

      // Overlapping Avatar + Identity Row
      Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          AuraAvatarFrame(
            preset = preset,
            avatarSize = 84.dp,
            config = config,
            presenceStatus = presenceStatus,
            statusCutoutColor = MaterialTheme.colorScheme.surfaceContainer,
            isPlaying = isPlaying,
            modifier = Modifier.testTag("hero_avatar_frame"),
          ) {
            AvatarImageContent(avatarSource = avatarSource)
          }

          Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = displayName,
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = usernameHandle,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(2.dp))
            // Presence pill
            Surface(
              shape = RoundedCornerShape(50),
              color = MaterialTheme.colorScheme.surfaceContainerHigh,
              modifier =
                Modifier.clip(RoundedCornerShape(50))
                  .clickable(onClick = onCyclePresence)
                  .testTag("presence_status_pill"),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Box(
                  modifier =
                    Modifier.size(8.dp).clip(CircleShape).background(presenceStatus.dotColor)
                )
                Text(
                  text = presenceStatus.label,
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
          text = bio,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Active Preset Callout Strip
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.72f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text(
                text = preset.name,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = "${String.format(java.util.Locale.US, "%.1f", config.speedMultiplier)}x",
                style = MaterialTheme.typography.labelSmall,
                color = config.accentOverride ?: preset.primaryColor,
              )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = preset.description,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Quick Action Chips
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          AssistChip(
            onClick = onPickPhoto,
            label = { Text("Photo") },
            leadingIcon = {
              Icon(
                imageVector = Icons.Filled.PhotoLibrary,
                contentDescription = stringResource(R.string.cd_pick_photo),
                modifier = Modifier.size(16.dp),
              )
            },
            colors =
              AssistChipDefaults.assistChipColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
              ),
            modifier = Modifier.minimumInteractiveComponentSize().testTag("pick_photo_chip"),
          )
          AssistChip(
            onClick = onOpenCustomize,
            label = { Text("Customize") },
            leadingIcon = {
              Icon(
                imageVector = Icons.Filled.Tune,
                contentDescription = stringResource(R.string.cd_customize_animation),
                modifier = Modifier.size(16.dp),
              )
            },
            colors =
              AssistChipDefaults.assistChipColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
              ),
            modifier = Modifier.minimumInteractiveComponentSize().testTag("customize_chip"),
          )
          AssistChip(
            onClick = onOpenCodeSheet,
            label = { Text("Code & README") },
            leadingIcon = {
              Icon(
                imageVector = Icons.Filled.Code,
                contentDescription = stringResource(R.string.cd_open_github_docs),
                modifier = Modifier.size(16.dp),
              )
            },
            colors =
              AssistChipDefaults.assistChipColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                labelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                leadingIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
              ),
            modifier = Modifier.minimumInteractiveComponentSize().testTag("code_readme_chip"),
          )
        }
      }
    }
  }
}
