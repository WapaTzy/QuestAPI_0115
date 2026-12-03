
package com.example.prak10.uicontroller.route

import com.example.prak10.R

object DestinasiDetail : DestinasiNavigasi {

    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa

    const val itemIdArg = "idSiswa"

    val routeWithArgs = "$route/{$itemIdArg}"
}
