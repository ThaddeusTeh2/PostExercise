package com.team.retrofit.core.utils

import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val newRequest = request.newBuilder()
            .header("Authorization", "Bearer YOUR_TOKEN_HERE")
            .build()
        return chain.proceed(request = newRequest)
    }

}