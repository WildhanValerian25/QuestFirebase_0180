package com.example.praktikum14firebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.praktikum14firebase.modeldata.DetailSiswa
import com.example.praktikum14firebase.modeldata.UIStateSiswa
import com.example.praktikum14firebase.modeldata.toDataSiswa
import com.example.praktikum14firebase.repositori.RepositorySiswa
import kotlinx.coroutines.CancellationException

class EntryViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var sedangMenyimpan by mutableStateOf(false)
        private set

    var gagalMenyimpan by mutableStateOf(false)
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    /* Fungsi untuk menyimpan data, mengembalikan true jika berhasil */
    suspend fun addSiswa(): Boolean {
        if (!validasiInput() || sedangMenyimpan) return false
        sedangMenyimpan = true
        gagalMenyimpan = false
        return try {
            repositorySiswa.postDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            gagalMenyimpan = true
            false
        } finally {
            sedangMenyimpan = false
        }
    }
}
