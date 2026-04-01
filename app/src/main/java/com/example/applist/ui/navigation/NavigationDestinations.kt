package com.example.applist.ui.navigation

const val APP_LIST_ROUTE = "app_list"
const val APP_DETAILS_ROUTE = "app_details/{appId}"

fun appDetailsRoute(appId: String): String = "app_details/$appId"