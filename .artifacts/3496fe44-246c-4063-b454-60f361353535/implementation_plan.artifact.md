# Fix for UI data display issue

The data is not displayed on the screen because `MainActivity.kt` incorrectly checks the `State` object returned by `collectAsState()` instead of its internal value. Since a `State` object is never an instance of `ApiResult`, the `when` branches are never executed.

## Proposed Changes

### [Component Name] UI Layer

#### [MODIFY] [MainActivity.kt](file:///C:/Users/virus/AndroidStudioProjects/CoolRecipes/app/src/main/java/com/example/coolrecipes/MainActivity.kt)
- Use the `by` delegate for `viewModel.recipes.collectAsState()` to directly access the `ApiResult` value.
- Add the necessary `import androidx.compose.runtime.getValue`.
- Update the `when` expression to use the unwrapped value and take advantage of smart casting.

## Verification Plan

### Manual Verification
- Run the app and verify that the recipe grid is displayed on the screen.
- Verify that the `Loading` and `Error` states (if they occur) are handled (though currently they are empty blocks, fixing the `Success` branch will at least show data when available).
