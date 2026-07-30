package com.acchao.interviewtemplate.data

import retrofit2.http.GET

/**
 * Example Retrofit service. Wired up in
 * [com.acchao.interviewtemplate.di.NetworkModule] to show how a real endpoint
 * would be injected. [DefaultMainRepository] returns sample data instead of
 * calling this, so the template runs offline and stays unit-testable — swap in
 * `api.getItems()` when you have a real endpoint.
 */
interface ItemApi {
    @GET("items")
    suspend fun getItems(): List<Item>
}
