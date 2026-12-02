package com.jordimundam.approom.afegirTractors

import android.content.Context
import androidx.lifecycle.ViewModel
import com.jordimundam.approom.Repositori
import com.jordimundam.approom.data.Tractor

class afegirTractorViewModel : ViewModel(){

    fun nouTractor(context: Context, any:Int, combustible:String, marca:String, cavalls:Int) {

        var tractorVM= Tractor(any,combustible,marca,cavalls)
        Repositori.inserirTractor(context,tractorVM)
    }
}