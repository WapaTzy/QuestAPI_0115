package com.example.prak10.uicontroller.route

import com.example.prak10.R

object DestinasiEdit: DestinasiNavigasi {
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idSiswa"

    val routeWithArgs = "$route/{$itemIdArg}"
}