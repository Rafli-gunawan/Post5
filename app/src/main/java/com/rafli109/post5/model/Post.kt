package com.rafli109.post5.model

import android.os.Parcelable
import com.rafli109.post5.R
import kotlinx.parcelize.Parcelize

@Parcelize
data class Post(
    val username: String,
    val caption: String,
    val imageUri: String?,
    val profileResId: Int = R.drawable.ic_person
) : Parcelable