package com.example.pertemuan11.viewmodel

import com.example.pertemuan11.modeldata.DataSiswa

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<DataSiswa>) : StatusUiSiswa
    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}