package com.datastore.app.dataStore

import androidx.lifecycle.ViewModel
import com.datastore.app.secure.SecureStore
import kotlinx.serialization.Serializable


@Serializable
data class ProfileDetails(
    val name : String,
    val age : Int
)
class DataStoreViewModel(
    private val store: SecureStore
) : ViewModel() {

    fun setValue(key : String,value : String){
        store.putString(key,value)
    }
    fun getValue(key : String, defaultValue : String = "default", onSuccess : (String) -> Unit){
       val data =  store.getString(key,defaultValue)
        onSuccess(data)
    }

    fun setJsonObject(key : String){
        val profileDetails = ProfileDetails(
            name = "Shouvick bachhar",
            age = 25
        )
        store.putObject(key = key, value = profileDetails, serializer = ProfileDetails.serializer())
    }
    fun getJsonObject(key : String,  onSuccess : (ProfileDetails) -> Unit){
        val profileDetails = ProfileDetails(
            name = "default name",
            age = 0
        )
        val data =  store.getObject(key = key, defaultValue = profileDetails , serializer = ProfileDetails.serializer())
        println(data)
        onSuccess(data)

    }

    fun clearAll(){
        store.clear()
    }

}