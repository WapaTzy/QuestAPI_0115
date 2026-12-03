
package com.example.prak10.viewmodel

import android.annotation.SuppressLint
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prak10.modeldata.DataSiswa
import com.example.prak10.repositori.RepositoryDataSiswa
import com.example.prak10.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException
import retrofit2.Response

sealed interface StatusUIDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val idSiswa: Int =
        checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUIDetail: StatusUIDetail by
    mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getStatusSiswa()
    }

    fun getStatusSiswa() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading

            statusUIDetail = try {
                StatusUIDetail.Success(
                    satuSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                )
            } catch (e: IOException) {
                StatusUIDetail.Error
            } catch (e: HttpException) {
                StatusUIDetail.Error
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    suspend fun hapusSatuSiswa(): Boolean {
        return try {
            val resp: Response<Void> =
                repositoryDataSiswa.hapusSatuSiswa(idSiswa)

            if (resp.isSuccessful) {
                println("Sukses Hapus Data : ${resp.message()}")
                true
            } else {
                println("Gagal Hapus Data : ${resp.errorBody()?.string()}")
                false
            }
        } catch (e: IOException) {
            println("Gagal Hapus Data : ${e.message}")
            false
        } catch (e: HttpException) {
            println("Gagal Hapus Data : ${e.message}")
            false
        }
    }
}
