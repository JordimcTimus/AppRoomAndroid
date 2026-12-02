package com.jordimundam.approom.llistatCotxes

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.jordimundam.approom.data.Cotxe
import com.jordimundam.approom.Repositori



class llistarCotxesViewModel:ViewModel() {

    //HAuria de ser MutableLiveData!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    private var _llistat_cotxes: LiveData<List<Cotxe>>?=null
    val llistat_cotxes: LiveData<List<Cotxe>>?
        get()=_llistat_cotxes


    //funció obtenirCotxes

    fun llistar_cotxes(context: Context) {
        _llistat_cotxes = Repositori.obtenirCotxes(context)
    }


}