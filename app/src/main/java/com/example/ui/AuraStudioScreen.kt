package com.example.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FilterListOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.decorations.AuraAvatarFrame
import com.example.decorations.AuraCategory
import com.example.decorations.AuraConfig
import com.example.decorations.AuraPreset
import com.example.decorations.AvatarImageContent
import com.example.decorations.AvatarSource
import com.example.ui.components.CustomizationSheet
import com.example.ui.components.GitHubDocsSheet
import com.example.ui.components.ProfilePreviewCard
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuraStudioScreen(
  viewModel: AuraViewModel = viewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  var showCustomizeSheet by remember { mutableStateOf(false) }
  var showDocsSheet by remember { mutableStateOf(false) }

  val photoPickerLauncher =
    rememberLauncherForActivityResult(
      contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
      if (uri != null) {
        viewModel.setCustomAvatarUri(uri)
      }
    }

  val launchPhotoPicker = {
    photoPickerLauncher.launch(
      PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
    )
  }

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
    contentWindowInsets = WindowInsets.safeDrawing,
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    topBar = {
      TopAppBar(
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground,
          ),
        title = {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.AutoAwesome,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(22.dp),
            )
            Column {
              Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
              )
              Text(
                text = "20 Copyright-Free Profile Auras",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        },
        actions = {
          IconButton(
            onClick = viewModel::cycleBuiltInAvatar,
            modifier =
              Modifier.minimumInteractiveComponentSize().testTag("cycle_avatar_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Face,
              contentDescription = "Switch sample avatar",
            )
          }
          IconButton(
            onClick = { showDocsSheet = true },
            modifier =
              Modifier.minimumInteractiveComponentSize().testTag("topbar_docs_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Code,
              contentDescription = stringResource(R.string.cd_open_github_docs),
            )
          }
        },
      )
    },
  ) { innerPadding ->
    BoxWithConstraints(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
    ) {
      val isExpanded = maxWidth >= 680.dp
      val filtered = uiState.filteredPresets

      if (isExpanded) {
        Row(
          modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // Left Pane: Live Profile Preview Card
          Column(
            modifier =
              Modifier.weight(0.44f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 8.dp),
          ) {
            ProfilePreviewCard(
              preset = uiState.selectedPreset,
              avatarSource = uiState.selectedAvatar,
              presenceStatus = uiState.presenceStatus,
              displayName = uiState.displayName,
              usernameHandle = uiState.usernameHandle,
              bio = uiState.bio,
              config = uiState.config,
              isPlaying = uiState.isPlaying,
              onTogglePlayPause = viewModel::togglePlayPause,
              onRandomize = viewModel::randomizePreset,
              onCyclePresence = viewModel::cyclePresenceStatus,
              onPickPhoto = launchPhotoPicker,
              onOpenCustomize = { showCustomizeSheet = true },
              onOpenCodeSheet = { showDocsSheet = true },
            )
          }

          // Right Pane: Filter + 20-Animation Gallery Grid
          LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 164.dp),
            modifier = Modifier.weight(0.56f).fillMaxHeight(),
            contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
              FilterControlsHeader(
                searchQuery = uiState.searchQuery,
                selectedCategory = uiState.selectedCategory,
                onSearchChange = viewModel::updateSearchQuery,
                onCategorySelect = viewModel::selectCategory,
              )
            }
            if (filtered.isEmpty()) {
              item(span = { GridItemSpan(maxLineSpan) }) {
                EmptyFilterState(
                  onClear = {
                    viewModel.updateSearchQuery("")
                    viewModel.selectCategory(AuraCategory.ALL)
                  }
                )
              }
            } else {
              items(items = filtered, key = { it.id }) { preset ->
                AuraPresetCard(
                  preset = preset,
                  isSelected = preset.id == uiState.selectedPreset.id,
                  avatarSource = uiState.selectedAvatar,
                  config = uiState.config,
                  isPlaying = uiState.isPlaying,
                  onClick = { viewModel.selectPreset(preset) },
                )
              }
            }
          }
        }
      } else {
        // Compact Single-Pane Layout: Hero Preview + Filters + 2-Column Gallery
        LazyVerticalGrid(
          columns = GridCells.Fixed(2),
          modifier = Modifier.fillMaxSize().testTag("aura_gallery_grid"),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          item(span = { GridItemSpan(maxLineSpan) }) {
            ProfilePreviewCard(
              preset = uiState.selectedPreset,
              avatarSource = uiState.selectedAvatar,
              presenceStatus = uiState.presenceStatus,
              displayName = uiState.displayName,
              usernameHandle = uiState.usernameHandle,
              bio = uiState.bio,
              config = uiState.config,
              isPlaying = uiState.isPlaying,
              onTogglePlayPause = viewModel::togglePlayPause,
              onRandomize = viewModel::randomizePreset,
              onCyclePresence = viewModel::cyclePresenceStatus,
              onPickPhoto = launchPhotoPicker,
              onOpenCustomize = { showCustomizeSheet = true },
              onOpenCodeSheet = { showDocsSheet = true },
            )
          }

          item(span = { GridItemSpan(maxLineSpan) }) {
            FilterControlsHeader(
              searchQuery = uiState.searchQuery,
              selectedCategory = uiState.selectedCategory,
              onSearchChange = viewModel::updateSearchQuery,
              onCategorySelect = viewModel::selectCategory,
            )
          }

          if (filtered.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
              EmptyFilterState(
                onClear = {
                  viewModel.updateSearchQuery("")
                  viewModel.selectCategory(AuraCategory.ALL)
                }
              )
            }
          } else {
            items(items = filtered, key = { it.id }) { preset ->
              AuraPresetCard(
                preset = preset,
                isSelected = preset.id == uiState.selectedPreset.id,
                avatarSource = uiState.selectedAvatar,
                config = uiState.config,
                isPlaying = uiState.isPlaying,
                onClick = { viewModel.selectPreset(preset) },
              )
            }
          }
        }
      }
    }
  }

  if (showCustomizeSheet) {
    CustomizationSheet(
      config = uiState.config,
      selectedAvatar = uiState.selectedAvatar,
      presenceStatus = uiState.presenceStatus,
      displayName = uiState.displayName,
      usernameHandle = uiState.usernameHandle,
      bio = uiState.bio,
      onSpeedChange = viewModel::updateSpeed,
      onIntensityChange = viewModel::updateIntensity,
      onThicknessChange = viewModel::updateThickness,
      onAccentChange = viewModel::setAccentOverride,
      onBannerAuraChange = viewModel::setShowBannerAura,
      onSelectBuiltInAvatar = viewModel::selectBuiltInAvatar,
      onPickGalleryPhoto = launchPhotoPicker,
      onSelectPresence = viewModel::setPresenceStatus,
      onUpdateProfileIdentity = viewModel::updateProfileIdentity,
      onReset = viewModel::resetConfig,
      onDismiss = { showCustomizeSheet = false },
    )
  }

  if (showDocsSheet) {
    GitHubDocsSheet(
      preset = uiState.selectedPreset,
      config = uiState.config,
      onCopiedMessage = { msg ->
        scope.launch { snackbarHostState.showSnackbar(msg) }
      },
      onDismiss = { showDocsSheet = false },
    )
  }
}

@Composable
private fun FilterControlsHeader(
  searchQuery: String,
  selectedCategory: AuraCategory,
  onSearchChange: (String) -> Unit,
  onCategorySelect: (AuraCategory) -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    OutlinedTextField(
      value = searchQuery,
      onValueChange = onSearchChange,
      placeholder = { Text("Search 20 profile animations...") },
      leadingIcon = {
        Icon(imageVector = Icons.Filled.Search, contentDescription = null)
      },
      trailingIcon = {
        if (searchQuery.isNotEmpty()) {
          IconButton(
            onClick = { onSearchChange("") },
            modifier = Modifier.testTag("clear_search_button"),
          ) {
            Icon(imageVector = Icons.Filled.Clear, contentDescription = "Clear search")
          }
        }
      },
      singleLine = true,
      shape = RoundedCornerShape(16.dp),
      colors =
        OutlinedTextFieldDefaults.colors(
          focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
          unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
          focusedBorderColor = MaterialTheme.colorScheme.primary,
          unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
        ),
      modifier = Modifier.fillMaxWidth().testTag("search_animations_input"),
    )

    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      items(AuraCategory.entries) { category ->
        FilterChip(
          selected = selectedCategory == category,
          onClick = { onCategorySelect(category) },
          label = { Text(category.label) },
          colors =
            FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
              selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
          modifier =
            Modifier.minimumInteractiveComponentSize()
              .testTag("category_chip_${category.name}"),
        )
      }
    }
  }
}

@Composable
private fun AuraPresetCard(
  preset: AuraPreset,
  isSelected: Boolean,
  avatarSource: AvatarSource,
  config: AuraConfig,
  isPlaying: Boolean,
  onClick: () -> Unit,
) {
  val borderColor by
    animateColorAsState(
      targetValue =
        if (isSelected) (config.accentOverride ?: preset.primaryColor)
        else MaterialTheme.colorScheme.outlineVariant,
      label = "card_border",
    )

  Card(
    onClick = onClick,
    shape = RoundedCornerShape(20.dp),
    colors =
      CardDefaults.cardColors(
        containerColor =
          if (isSelected) MaterialTheme.colorScheme.surfaceContainerHigh
          else MaterialTheme.colorScheme.surfaceContainer,
      ),
    border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
    modifier = Modifier.fillMaxWidth().testTag("preset_card_${preset.id}"),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(12.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "#${preset.id.toString().padStart(2, '0')}",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Surface(
          shape = RoundedCornerShape(50),
          color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
        ) {
          Text(
            text = preset.category.label,
            style = MaterialTheme.typography.labelSmall,
            color = config.accentOverride ?: preset.primaryColor,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
          )
        }
      }

      AuraAvatarFrame(
        preset = preset,
        avatarSize = 62.dp,
        config = config,
        isPlaying = isPlaying,
      ) {
        AvatarImageContent(avatarSource = avatarSource)
      }

      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        Text(
          text = preset.name,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          textAlign = TextAlign.Center,
        )
        Text(
          text = preset.tagline,
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}

@Composable
private fun EmptyFilterState(onClear: () -> Unit) {
  Column(
    modifier = Modifier.fillMaxWidth().padding(vertical = 36.dp, horizontal = 16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Box(contentAlignment = Alignment.Center) {
      Icon(
        imageVector = Icons.Outlined.FilterListOff,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(40.dp),
      )
    }
    Text(
      text = "No matching profile animations",
      style = MaterialTheme.typography.titleMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Text(
      text = "Try clearing your search or selecting All (20).",
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center,
    )
    Spacer(modifier = Modifier.height(4.dp))
    OutlinedButton(onClick = onClear, modifier = Modifier.testTag("clear_filters_button")) {
      Text("Show All 20 Auras")
    }
  }
}
