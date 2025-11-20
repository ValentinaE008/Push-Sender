package ru.netology.pusher

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.Message
import com.google.firebase.messaging.Notification
import java.io.FileInputStream

fun main() {
    val options = FirebaseOptions.builder()
        .setCredentials(GoogleCredentials.fromStream(FileInputStream("fcm.json")))
        .build()

    FirebaseApp.initializeApp(options)

    val userName = "Boris"
    val postId = 3
    val fullPostText = "28 февраля стартует бесплатный курс «Искусственный интеллект: создайте свою первую нейросеть..."
    val previewText = fullPostText.take(100) + "..."

    val token =
        "ftioKQyOQsCpfxeK1Woczc:APA91bGlapUxYOwNgbIMu6NOfmxLJZEnarTB2JbuZEc8GT7AuP7DbFHCR923LDjFuWSNdF57nEu62kzKJv71_7FoJW-JuoON1XHb6v8EoPi9SzyEsyUAB68"
    val message = Message.builder()
        .setNotification(
            Notification.builder()
                .setTitle("$userName опубликовал новый пост:")
                .setBody(previewText)
                .build()
        )
        .putData("action", "NEW_POST")
        .putData("content", """{
            "userId": 4,
            "userName": "$userName",
            "postId": $postId,
            "postText": "$fullPostText"
        }""".trimIndent())
        .setToken(token)
        .build()

    val messageId = FirebaseMessaging.getInstance().send(message)
    println("Пост отправлен, ID: $messageId")
}
