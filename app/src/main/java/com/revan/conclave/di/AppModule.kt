package com.revan.conclave.di

import com.revan.conclave.navigation.Navigator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.socket.client.IO
import io.socket.client.Socket
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    @Singleton
    fun provideNavigator () : Navigator {
        return Navigator()
    }

    @Provides
    @Singleton
    fun provideWebSocketClient(): Socket {
        val options = IO.Options.builder()
            .setTransports(arrayOf("websocket"))
            .setUpgrade(true)
            .setRememberUpgrade(true)
            .setForceNew(true)
            .setReconnection(true)
            .setAuth(null)
            .build()

        return IO.socket("http://172.20.11.81:3000", options)
    }

}