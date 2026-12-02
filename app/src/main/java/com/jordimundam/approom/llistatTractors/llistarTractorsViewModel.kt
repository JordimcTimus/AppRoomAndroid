package com.jordimundam.approom.llistatTractors

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.jordimundam.approom.Repositori
import com.jordimundam.approom.data.Tractor

class llistarTractorsViewModel : ViewModel(){
    private var _llistat_tractors: LiveData<List<Tractor>>?=null
    val llistat_tractors: LiveData<List<Tractor>>?
        get()=_llistat_tractors


    fun llistar_tractors(context: Context) {
        _llistat_tractors = Repositori.obtenirTractor(context)
    }
}