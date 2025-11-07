package com.example.paraktikumpapb
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.paraktikumpapb.model.Note
import com.example.paraktikumpapb.navigation.NavGraph
import com.example.paraktikumpapb.ui.viewModel.QuoteViewModel
import com.example.paraktikumpapb.ui.screens.QuoteScreen
import com.example.paraktikumpapb.ui.viewModel.LocationState
import com.example.paraktikumpapb.ui.viewModel.LocationViewModel
import com.example.paraktikumpapb.ui.viewModel.NoteViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import android.Manifest
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import com.google.android.gms.location.LocationServices
import kotlin.getValue
import com.example.paraktikumpapb.DAO.TaskDatabase
import com.example.paraktikumpapb.repository.TaskRepository
import com.example.paraktikumpapb.ui.screens.Task.TaskScreen
import com.example.paraktikumpapb.ui.theme.ParaktikumPAPBTheme
import com.example.paraktikumpapb.ui.viewModel.TaskViewModelFactory
import com.example.paraktikumpapb.ui.viewModel.TaskViewModel


class MainActivity : ComponentActivity() {
    private val database by lazy { TaskDatabase.getDatabase(application) }
    private val repository by lazy { TaskRepository(database.taskDao()) }
    private val viewModelFactory by lazy { TaskViewModelFactory(repository) }
    private val viewModel: TaskViewModel by viewModels { viewModelFactory }
//    val noteViewModel: NoteViewModel by viewModels() Modul Firebase (4)
//private val viewModel: QuoteViewModel by viewModels() Modul Kotlin Coroutine (5)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
    enableEdgeToEdge()
        setContent {
            ParaktikumPAPBTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
// Ambil data Flow dan konversi menjadi Compose State
                    val tasks = viewModel.allTasks.collectAsState(initial = emptyList()).value
                    TaskScreen(
                        tasks = tasks,
                        onAddTask = { title -> viewModel.addNewTask(title) },
                        onUpdateTask = { task, completed ->
                            viewModel.updateTaskStatus(task, completed)
                        },
                        onDeleteTask = { task -> viewModel.deleteTask(task) },
                        onEditTitle = { task, newTitle -> viewModel.updateTaskTitle(task, newTitle)}
                    )
                }
            }


//            LocationApp(fusedLocationClient) Modul Location (8)

//            val navController = rememberNavController() Modul (6)
//            NavGraph(navController = navController)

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
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationApp(
    fusedLocationClient: FusedLocationProviderClient,
    viewModel: LocationViewModel = viewModel()
) {
    val context = LocalContext.current
// 1. Inisialisasi Launcher untuk Izin Lokasi
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
// Izin diberikan, panggil fungsi fetch di ViewModel
            viewModel.startLocationFetch(fusedLocationClient)
        } else {
// PERBAIKAN: Panggil fungsi mutator di ViewModel
            viewModel.updateLocationStateToError("Izin lokasi diperlukan untuk melanjutkan.")
        }
    }
// 2. Panggil Izin saat Composable pertama kali muncul
    LaunchedEffect(Unit) {
        val permission = Manifest.permission.ACCESS_FINE_LOCATION
        when {
// Jika izin sudah diberikan sebelumnya
            ContextCompat.checkSelfPermission(context, permission) ==
                    PackageManager.PERMISSION_GRANTED -> {
                viewModel.startLocationFetch(fusedLocationClient)
            }
// Jika izin belum diberikan, minta izin
            else -> {
                locationPermissionLauncher.launch(permission)
            }
        }
    }
// 3. UI Berdasarkan State
    val state = viewModel.locationState.value
    Scaffold(
        topBar = { TopAppBar(title = { Text("Lokasi Saya (Compose)") }) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            when (state) {
                is LocationState.Idle -> Text("Menunggu izin...")
                is LocationState.Loading ->
                    CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                is LocationState.Success -> {
                    Text("✅ Lokasi Ditemukan!", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Latitude: ${state.location.latitude}")
                    Text("Longitude: ${state.location.longitude}")
                    Spacer(Modifier.height(16.dp))
// Lokasi Alamat (Akan diisi di Pertemuan 2)
                    Text("Alamat:", fontWeight = FontWeight.SemiBold)

                    Text(viewModel.addressResult.value)
                }
                is LocationState.Error -> {
                    Text("❌ Gagal: ${state.message}", color = Color.Red)
                }
            }
// Tombol untuk memuat ulang lokasi (atau meminta izin lagi jika ditolak)
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = {
                    locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION) },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Refresh / Minta Ulang Izin Lokasi")
            }
        }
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