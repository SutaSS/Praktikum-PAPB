package com.example.paraktikumpapb
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.paraktikumpapb.model.Note
import com.example.paraktikumpapb.navigation.NavGraph
import com.example.paraktikumpapb.ui.viewModel.QuoteViewModel
import com.example.paraktikumpapb.ui.screens.QuoteScreen
import com.example.paraktikumpapb.ui.viewModel.NoteViewModel
import kotlin.getValue


class MainActivity : ComponentActivity() {
//    val noteViewModel: NoteViewModel by viewModels() Modul Firebase (4)
//private val viewModel: QuoteViewModel by viewModels() Modul Kotlin Coroutine (5)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavGraph(navController = navController)
//            QuoteScreen(viewModel)
//            NoteScreen(noteViewModel) Modul Firebase
//            ParaktikumPAPBTheme{
//                var isFollowed by remember { mutableStateOf(false) }
//                val context = LocalContext.current
//                var count by remember { mutableStateOf(0) }
//                var clickCount by remember { mutableStateOf(0) }
//                val boxColor = when {
//                    clickCount == 0 -> Color.Gray
//                    clickCount % 2 == 1 -> Color.Red
//                    else -> Color.Green
//                }
//                PraktikumPertemuan3(
//                    isFollowed = isFollowed,
//                    context = context,
//                    count = count,
//                    onClickFollow = {isFollowed =! isFollowed
//                                        if (isFollowed) {
//                                            Toast.makeText(context, "Followed", Toast.LENGTH_SHORT).show()
//                                        } else {
//                                            Toast.makeText(context, "Unfollowed", Toast.LENGTH_SHORT).show()
//                                        }
//                                    },
//                    onClickPlus = {count++},
//                    onClickMinus = {count--},
//                    onClickCount = {clickCount++},
//                    clickCount = clickCount,
//                    boxColor = boxColor
//                    )
//            }
        }
//        noteViewModel.fetchNotes() Modul Firebase
    }
}

//Bab 4 Firebas
@Composable
fun NoteScreen(noteViewModel: NoteViewModel) {
    val notes by noteViewModel.notes.observeAsState(emptyList())
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var editingNote by remember { mutableStateOf<Note?>(null) }

    Column(
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp, top = 36.dp, bottom = 16.dp)
    ) {
        Text(
            text = "Catatan Orang Sigma",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it},
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = content,
            onValueChange = { content = it},
            label = { Text("Isi Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (title.isNotBlank() && content.isNotBlank()) {
                    if (editingNote == null) {
                        noteViewModel.addNote(Note(title = title, content = content))
                    } else {
                        noteViewModel.updateNote(
                            editingNote!!.id!!,
                             Note(title = title, content = content))
                        editingNote = null
                    }
                    title = ""
                    content = ""
                }
            }
        ){
            Text(text = if (editingNote == null) "Tambah" else "Ubah")
        }


        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Daftar Catatan",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))

        notes.forEach { note ->
            Card(modifier = Modifier.fillMaxWidth().padding(4.dp)) {
                Row(modifier = Modifier.padding(16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = note.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = note.content, style = MaterialTheme.typography.bodyMedium)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Row (
                        modifier = Modifier.padding(8.dp)
                        ) {
                            Button(onClick = {
                                noteViewModel.delete(note.id!!)
                                }
                            ) {
                                Text(text = "Hapus")
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                            Button(onClick = {
                                editingNote = note
                                title = note.title
                                content = note.content
                                }
                            ) {
                                Text(text = "Ubah")
                            }
                    }
                }

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun ProfilePage(){
    var isFollowed by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column (
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            modifier = Modifier.fillMaxWidth(0.5f).background(Color.Magenta).padding(24.dp),
            contentScale = ContentScale.Fit,
            painter = painterResource(R.drawable.logo),
            contentDescription = "foto profil"
        )
        Spacer(
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "Andika Saktidana Hernadi"
        )
        Spacer(
            modifier = Modifier.padding(4.dp)
        )
        Text(
            text = "235150207111029"
        )
        Spacer(
            modifier = Modifier.padding(4.dp)
        )
        Text(
            text = if (!isFollowed) "Belom di follow" else "Mantap sudah difollow"
        )
        Spacer(
            modifier = Modifier.padding(4.dp)
        )
        Button(
            onClick = {
                isFollowed = !isFollowed
                if (isFollowed) {
                    Toast.makeText(context, "Followed", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Unfollowed", Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            Text(
                text = if (isFollowed) "Unfollow" else "Follow"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
//    val dummyViewModel = NoteViewModel()
//    NoteScreen(dummyViewModel)
}