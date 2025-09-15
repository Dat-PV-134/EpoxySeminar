package com.rekoj134.epoxyseminar

import android.content.Context
import android.view.Gravity
import android.widget.Toast
import androidx.recyclerview.widget.SnapHelper
import com.airbnb.epoxy.Carousel
import com.airbnb.epoxy.DataBindingEpoxyModel
import com.airbnb.epoxy.EpoxyController
import com.github.rubensousa.gravitysnaphelper.GravitySnapHelper
import com.rekoj134.epoxyseminar.epoxy.extension.carousel

class ComplexEpoxyController : EpoxyController() {
    private val testList1 by lazy {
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

    private val testList2 by lazy {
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

    override fun buildModels() {
        Carousel.setDefaultGlobalSnapHelperFactory(object : Carousel.SnapHelperFactory() {
            override fun buildSnapHelper(context: Context?): SnapHelper {
                return GravitySnapHelper(Gravity.CENTER)
            }
        })

        itemTitle {
            id("title_1")
            title("Title 1")
            spanSizeOverride { totalSpanCount, position, itemCount ->
                totalSpanCount
            }
            onClickSeeAll { view ->
                Toast.makeText(view.context, "See All", Toast.LENGTH_SHORT).show()
            }
        }

        val listModel_ = ArrayList<DataBindingEpoxyModel>()
        carousel {
            id("list_1_container")
            numViewsToShowOnScreen(2.8f)
            this@ComplexEpoxyController.testList1.forEach {
                listModel_.add(ItemImageBindingModel_()
                    .id("list_1_" + it)
                    .isSelected(this@ComplexEpoxyController.selectedUrl == it)
                    .imgUrl(it)
                    .onClick { _ ->
                        this@ComplexEpoxyController.selectedUrl = it
                        this@ComplexEpoxyController.requestModelBuild()
                    })
            }
            models(listModel_)
            spanSizeOverride { totalSpanCount, position, itemCount ->
                totalSpanCount
            }
        }

        itemTitle {
            id("title_1")
            title("Title 2")
            spanSizeOverride { totalSpanCount, position, itemCount ->
                totalSpanCount
            }
            onClickSeeAll { view ->
                Toast.makeText(view.context, "See All", Toast.LENGTH_SHORT).show()
            }
        }

        testList2.forEachIndexed { index, url ->
            itemImage {
                id("list_2" + url)
                imgUrl(url)
                title("Cat $index")
                isSelected(this@ComplexEpoxyController.selectedUrl == url)
                onClick { view ->
                    this@ComplexEpoxyController.selectedUrl = url
                    this@ComplexEpoxyController.requestModelBuild()
                }
            }
        }
    }
}