package com.rekoj134.epoxyseminar

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.rekoj134.epoxyseminar.databinding.ActivityMainBinding
import com.rekoj134.epoxyseminar.databinding.EpoxyItemImageBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val testList by lazy {
        listOf(
            "https://www.meowbox.com/cdn/shop/articles/Screen_Shot_2024-03-15_at_10.53.41_AM.png?v=1710525250",
            "https://peeekaboo.in/cdn/shop/files/HuHCatmeme.jpg?v=1728374390&width=1946",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT1_Sl6tn4nMk1Zd40wSL98Phd4Hbu8ZbkeMdn3_MXzqsurVyau53OX9-EQqydKvOde0OA&usqp=CAU",
            "https://i.ytimg.com/vi/qPTd10946jo/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLBDtvEWUezFBk8-jf9F9kkAcD_MoQ",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRmjh7pSug4dra3Ztkr5EHqSi4QL9-PiDXtzQ&s",
            "https://i.pinimg.com/736x/70/90/f2/7090f2c633fa7ab7c7439bb33c053d1d.jpg",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQlh7q4p7pKj_S27ML2Nly7SZs42ECbGEA1jw&s",
            "https://images.steamusercontent.com/ugc/1654473538255844161/0EB3C8C0C310576DB910968D1F7C280FB3007D0B/?imw=512&&ima=fit&impolicy=Letterbox&imcolor=%23000000&letterbox=false",
            "https://content.imageresizer.com/images/memes/Creepy-Cat-meme-8.jpg"
        )
    }
    private var selectedUrl = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        setupSimpleEpoxy()
        setupComplexEpoxy()
    }

    private fun setupComplexEpoxy() {
        binding.rvEpoxy.setControllerAndBuildModels(ComplexEpoxyController())
    }

    private fun setupSimpleEpoxy() {
        binding.rvEpoxy.withModels {
            testList.forEachIndexed { index, url ->
                itemImage {
                    id(url)
                    imgUrl(url)
                    title("Cat $index")
                    isSelected(selectedUrl == url)
                    onBind { model, view, position ->
                        (view.dataBinding as EpoxyItemImageBinding).tvTitle.isSelected = true
                    }
                    onClick { view ->
                        selectedUrl = url
                        binding.rvEpoxy.requestModelBuild()
                    }
                }
            }
        }
    }
}