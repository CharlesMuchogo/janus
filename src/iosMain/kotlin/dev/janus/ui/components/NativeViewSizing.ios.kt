package dev.janus.ui.components

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import platform.CoreGraphics.CGSizeMake
import platform.UIKit.UILayoutPriorityFittingSizeLevel
import platform.UIKit.UILayoutPriorityRequired
import platform.UIKit.UIViewController

private const val UNBOUNDED_HEIGHT = 10_000.0

@OptIn(ExperimentalForeignApi::class)
internal fun UIViewController.fittingHeight(width: Dp): Dp? {
    if (width.value <= 0f) return null
    view.setNeedsLayout()
    view.layoutIfNeeded()
    val height =
        view
            .systemLayoutSizeFittingSize(
                targetSize = CGSizeMake(width.value.toDouble(), UNBOUNDED_HEIGHT),
                withHorizontalFittingPriority = UILayoutPriorityRequired,
                verticalFittingPriority = UILayoutPriorityFittingSizeLevel,
            ).useContents { height }
    return if (height > 0.0 && height < UNBOUNDED_HEIGHT) height.dp else null
}
