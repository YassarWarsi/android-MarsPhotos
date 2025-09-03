package com.example.marsphotos.network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://android-kotlin-fun-mars-server.appspot.com"

/*
private val retrofit = Retrofit.Builder()
    .addConverterFactory(ScalarsConverterFactory.create())
    .baseUrl(BASE_URL)
    .build() //Call build() to create the Retrofit object.
*/

private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()//Call build() to create the Retrofit object.

//Interface that defines how Retrofit talks to the web server using HTTP requests.
interface MarsApiService {
    @GET("photos")
    suspend fun getPhotos(): List<MarsPhoto>   //When the getPhotos() method is invoked, Retrofit appends the endpoint photos to the base URL—which you defined in the Retrofit builder—used to start the request.
}

object MarsApi {
    val retrofitService: MarsApiService by lazy {
        retrofit.create(MarsApiService::class.java)  /*retrofit.create() needs a Java Class object to generate an implementation of the interface.
                                                        MarsApiService::class → gets the Kotlin class reference
                                                        MarsApiService::class.java → converts it to a Java class that Retrofit can use.*/
    }
}