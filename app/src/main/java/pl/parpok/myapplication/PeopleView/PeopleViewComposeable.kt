package pl.parpok.myapplication.PeopleView

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun PeopleView(modifier: Modifier = Modifier, viewModel: PeopleViewViewModel = viewModel(factory = AppViewModelProvider.Factory)){

    val uiState = viewModel.uiState.collectAsState()
    val people = viewModel.people.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = modifier) {
        TextField(
            value = uiState.value.personDetails.name ?: "",
            onValueChange = { viewModel.updateUiState(uiState.value.personDetails.copy(name = it)) },
            label = { Text("Name") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                coroutineScope.launch {
                    viewModel.insertPerson()
                }
            },
            enabled = uiState.value.isEntryValid
        ) {
            Text("Add Person")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("All People:")
        people.value.forEach {person ->
            person.name?.let { Text(it) }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PeopleViewPreview(){
    // The preview will not work with a ViewModel that has dependencies.
    // A mock ViewModel would be needed for a complete preview.
    Text("Preview not available for this composable.")
}