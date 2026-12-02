package com.jordimundam.approom.afegirCotxe

import android.content.Context
import androidx.lifecycle.ViewModel
import com.jordimundam.approom.Repositori
import com.jordimundam.approom.data.Cotxe

class afegirCotxeViewModel:ViewModel() {

    //funció cridar repositori fegir cotxes
    fun nouCotxe(context: Context, any:Int, combustible:String, marca:String, cavalls:Int) {

        var cotxeVM=Cotxe(any,combustible,marca,cavalls)
        Repositori.inserirCotxe(context,cotxeVM)
    }
}