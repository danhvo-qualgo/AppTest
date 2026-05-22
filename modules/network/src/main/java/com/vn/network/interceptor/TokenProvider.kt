package com.vn.network.interceptor

interface TokenProvider {
    fun getToken(): String?
}
