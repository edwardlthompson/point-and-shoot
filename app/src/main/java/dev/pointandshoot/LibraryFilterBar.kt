@file:Suppress("FunctionNaming")

package dev.pointandshoot

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * IMP-23 filter chips for the Library desk. Stateless: the caller owns the spec,
 * the format facet and the saved list, and gets a callback for each change.
 */
@Composable
fun LibraryFilterBar(
    spec: GalleryFilterSpec,
    facet: GalleryFilterFacets.Facet,
    saved: List<GalleryFilterFacets.Saved>,
    shownCount: Int,
    totalCount: Int,
    onSpec: (GalleryFilterSpec) -> Unit,
    onFacet: (GalleryFilterFacets.Facet) -> Unit,
    onApplySaved: (GalleryFilterFacets.Saved) -> Unit,
    onRemoveSaved: (GalleryFilterFacets.Saved) -> Unit,
    onSave: () -> Unit,
    onClear: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
        Text(
            "Showing $shownCount of $totalCount · ${GalleryFilterFacets.label(spec, facet)}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.75f),
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        ) {
            FilterChip(
                selected = spec.minRating >= 3,
                onClick = { onSpec(spec.copy(minRating = if (spec.minRating >= 3) 0 else 3)) },
                label = { Text("3+ stars") },
            )
            FilterChip(
                selected = spec.minRating == 5,
                onClick = { onSpec(spec.copy(minRating = if (spec.minRating == 5) 0 else 5)) },
                label = { Text("5 stars") },
            )
            FilterChip(
                selected = spec.heroOnly,
                onClick = { onSpec(spec.copy(heroOnly = !spec.heroOnly)) },
                label = { Text("Hero") },
            )
            FilterChip(
                selected = !spec.includeRejected,
                onClick = { onSpec(spec.copy(includeRejected = !spec.includeRejected)) },
                label = { Text("Hide rejected") },
            )
            GalleryFilterFacets.Facet.entries.filter { it != GalleryFilterFacets.Facet.Any }.forEach { item ->
                FilterChip(
                    selected = facet == item,
                    onClick = { onFacet(if (facet == item) GalleryFilterFacets.Facet.Any else item) },
                    label = { Text(item.label) },
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = onSave) { Text("Save search") }
            OutlinedButton(onClick = onClear) { Text("Clear") }
        }
        if (saved.isNotEmpty()) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            ) {
                saved.forEach { search ->
                    FilterChip(
                        selected = false,
                        onClick = { onApplySaved(search) },
                        label = { Text(search.name) },
                        trailingIcon = {
                            Text(
                                "×",
                                modifier = Modifier.padding(start = 4.dp).clickable { onRemoveSaved(search) },
                            )
                        },
                    )
                }
            }
        }
    }
}
