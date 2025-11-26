package com.team.retrofit.core.utils

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
import okio.Buffer

class LoggingInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val buffer = Buffer()
        request.body?.writeTo(buffer)
        Log.d("apilogger", "${request.method} request to ${request.url}")
        Log.d("apilogger", buffer.readUtf8())
        val starttime = System.currentTimeMillis()
        val response = chain.proceed(request)
        val resStr = response.peekBody(Long.MAX_VALUE)
        Log.d("apilogger", resStr.string().substring(0,1024))
        val duration = System.currentTimeMillis() - starttime
        Log.d("apilogger", "Time took: $duration")
        return response
    }
}