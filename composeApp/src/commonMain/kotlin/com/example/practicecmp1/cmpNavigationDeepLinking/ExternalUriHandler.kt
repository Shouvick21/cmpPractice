package com.example.practicecmp1.cmpNavigationDeepLinking

object ExternalUriHandler {
    private var cached: String? = null
    var listner: ((uri: String) -> Unit)? = null
        set(value) {
            field = value
            if (value != null) {
                cached?.let { cachedUri ->
                    value.invoke(cachedUri)
                }
                cached = null
            }
        }

    fun onNewUri(uri : String){
        cached = uri
        listner?.let {
            it.invoke(uri)
            cached = null
        }
    }
}