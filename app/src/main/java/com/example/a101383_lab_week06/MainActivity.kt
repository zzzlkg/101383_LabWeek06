package com.example.a101383_lab_week06

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.a101383_lab_week06.model.CatModel
import com.example.a101383_lab_week06.model.CatBreed
import com.example.a101383_lab_week06.model.Gender

class MainActivity : AppCompatActivity() {

    private val recyclerView: RecyclerView by lazy {
        findViewById(R.id.recycler_view)
    }

    private val catAdapter by lazy {
        CatAdapter(layoutInflater, GlideImageLoader(this), object:
            CatAdapter.OnClickListener {
            //When this is triggered, the pop up dialog will be shown
            override fun onItemClick(cat: CatModel) = showSelectionDialog(cat)
        })

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        recyclerView.adapter = catAdapter
        recyclerView.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL, false)
        catAdapter.setData(
            listOf(
                CatModel(
                    Gender.Male,
                    CatBreed.BalineseJavanese,
                    "Fred",
                    "Silent and deadly",
                    "https://cdn2.thecatapi.com/images/7dj.jpg"
                ),
                CatModel(
                    Gender.Female,
                    CatBreed.ExoticShorthair,
                    "Wilma",
                    "Cuddly assassin",
                    "https://cdn2.thecatapi.com/images/egv.jpg"
                ),
                CatModel(
                    Gender.Unknown,
                    CatBreed.AmericanCurl,
                    "Curious George",
                    "Award winning investigator",
                    "https://cdn2.thecatapi.com/images/bar.jpg"
                ),
                CatModel(
                    Gender.Male,
                    CatBreed.Abyssinian,
                    "Simba",
                    "King of the couch",
                    "https://cdn2.thecatapi.com/images/0XYvRd7oD.jpg"
                ),
                CatModel(
                    Gender.Female,
                    CatBreed.Bengal,
                    "Nala",
                    "Loves to play with yarn",
                    "https://cdn2.thecatapi.com/images/O3btzLlsO.jpg"
                ),
                CatModel(
                    Gender.Male,
                    CatBreed.Chartreux,
                    "Tom",
                    "Always chasing Jerry",
                    "https://cdn2.thecatapi.com/images/j6oFGLpRG.jpg"
                ),
                CatModel(
                    Gender.Female,
                    CatBreed.Donskoy,
                    "Sphinx",
                    "Not actually a sphinx",
                    "https://cdn2.thecatapi.com/images/3KG5k8VHN.jpg"
                ),
                CatModel(
                    Gender.Male,
                    CatBreed.Havana,
                    "Brownie",
                    "Sweet as a brownie",
                    "https://cdn2.thecatapi.com/images/T4Y4nOO4a.jpg"
                ),
                CatModel(
                    Gender.Female,
                    CatBreed.JapaneseBobtail,
                    "Yuki",
                    "Loves to watch anime",
                    "https://cdn2.thecatapi.com/images/-Zfz5z2jB.jpg"
                ),
                CatModel(
                    Gender.Male,
                    CatBreed.Korat,
                    "Blue",
                    "He's blue",
                    "https://cdn2.thecatapi.com/images/Dbw3I_j4n.jpg"
                )
            )
        )


                        ///
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun showSelectionDialog(cat: CatModel) {
        AlertDialog.Builder(this)
//Set the title for the dialog
            .setTitle("Cat Selected")
//Set the message for the dialog
            .setMessage("You have selected cat ${cat.name}")
//Set if the OK button should be enabled
            .setPositiveButton("OK") { _, _ -> }.show()
    }
}