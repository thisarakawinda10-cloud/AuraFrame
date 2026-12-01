package com.example

import com.example.decorations.AuraCatalog
import com.example.decorations.AuraCategory
import com.example.decorations.AuraStyle
import com.example.ui.AuraViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AuraCatalogTest {
  @Test
  fun catalogContainsTwentyUniquePresets() {
    val presets = AuraCatalog.presets
    assertEquals(20, presets.size)
    assertEquals(20, presets.map { it.id }.distinct().size)
    assertEquals(20, presets.map { it.style }.distinct().size)
    assertEquals(AuraStyle.entries.size, presets.size)
  }

  @Test
  fun viewModelFiltersByCategoryAndSearch() {
    val vm = AuraViewModel()
    assertEquals(20, vm.uiState.value.filteredPresets.size)

    vm.selectCategory(AuraCategory.COSMIC)
    assertTrue(vm.uiState.value.filteredPresets.all { it.category == AuraCategory.COSMIC })
    assertTrue(vm.uiState.value.filteredPresets.isNotEmpty())

    vm.selectCategory(AuraCategory.ALL)
    vm.updateSearchQuery("Sakura")
    assertEquals(1, vm.uiState.value.filteredPresets.size)
    assertEquals(AuraStyle.SAKURA_DRIFT, vm.uiState.value.filteredPresets.first().style)
  }
}
