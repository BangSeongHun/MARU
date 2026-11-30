package com.project.maru

object ProfileAvatar {
    // 성별을 선택하지 않았으면 기본 프로필 아이콘을 사용한다.
    fun image(gender: String?): Int = when (gender) {
        "female", "여성", "여자" -> R.drawable.ic_profile_female
        "male", "남성", "남자" -> R.drawable.ic_profile_male
        else -> R.drawable.ic_person
    }
}
