package com.jetpackcomposefullcourse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jetpackcomposefullcourse.alert_dialogs.DialogWithImage
import com.jetpackcomposefullcourse.bottomsheet.PartialBottomSheet
import com.jetpackcomposefullcourse.cards.ElevatedCardExample
import com.jetpackcomposefullcourse.checkbox.CheckboxExample
import com.jetpackcomposefullcourse.core_components.ElevatedButtonSample
import com.jetpackcomposefullcourse.core_components.FilledButtonSample
import com.jetpackcomposefullcourse.core_components.FilledTonalButton
import com.jetpackcomposefullcourse.core_components.ImageSample
import com.jetpackcomposefullcourse.core_components.OutlinedButtonSample
import com.jetpackcomposefullcourse.floating_button.ExtendedFloatingButtonExample
import com.jetpackcomposefullcourse.inputChips.InputChipExample
import com.jetpackcomposefullcourse.layout_composables.ColumnExample
import com.jetpackcomposefullcourse.layout_composables.ConstraintLayoutExample
import com.jetpackcomposefullcourse.menu.DropDownMenuExample
import com.jetpackcomposefullcourse.navigationdrawer.NavigationDrawerExample
import com.jetpackcomposefullcourse.progressindicator.CircularIndicatorExample
import com.jetpackcomposefullcourse.pulltorefresh.PullToRefreshScreen
import com.jetpackcomposefullcourse.ui.theme.JetpackComposeFullCourseTheme
import com.scaffold.ScaffoldExample

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeFullCourseTheme {
//                Greeting()
//                AccessStringResource()
//                SimpleOutlineTextField()
//                TextFieldWihPassword()
//                PartialSelectableText()
//                AnnotatedStringWithListenerSample()
//                FilledButtonSample()
//                FilledTonalButton()
//                OutlinedButtonSample()
//                ElevatedButtonSample()
//                ImageSample()
//                ColumnExample()
//                ConstraintLayoutExample()
//                PartialBottomSheet()
//                ElevatedCardExample()
//                CheckboxExample()
//                InputChipExample()
//                DialogWithImage()
//                ExtendedFloatingButtonExample()
//                DropDownMenuExample()
//                ScaffoldExample()
//                NavigationDrawerExample()
//                CircularIndicatorExample()
                PullToRefreshScreen()
            }
        }
    }
}