package com.visualstudioex3.lunes

import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    var onMessageChange: (String) -> Unit = {}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                var message by remember {
                    mutableStateOf("Pulsa 1, 2, 3, C o ENTER")
                }

                /*
                    Como "by remember" no puede usarse fuera de un metodo @Composable utilizaremos
                    un evento para comunicar los cambios de texto desde el evento "onKeyDown" con
                    la variable local "message":
                */
                onMessageChange = { newMessage ->
                    message = newMessage
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                    /*
                        Los eventos onKeyEvent, onPreviewKeyEvent y demas relacionados con los
                        eventos de teclado solo funcionan si el componente que lo implementa
                        o uno de sus componentes hijos tiene el foco, cosa que en este caso
                        jamas ocurrira con un componente Column, que por diseño no tiene capacidad
                        de recibir foco, asi como ninguno de sus componentes hijos, que ademas estan
                        ocultos, por lo que seria imposible de entrada que pudiera recibir foco.
                    */
//                        .onPreviewKeyEvent() { event ->
//
//                            if (event.type == KeyEventType.KeyDown) {
//
//                                when (event.key) {
//
//                                    Key.F1 -> {
//                                        message = " Pasar lista"
//                                        true
//                                    }
//
//                                    Key.F2 -> {
//                                        message = " Añadir incidencia"
//                                        true
//                                    }
//
//                                    Key.F3 -> {
//                                        message = "Ver calificaciones"
//                                        true
//                                    }
//
//                                    Key.Escape -> {
//                                        message = " Cancelado"
//                                        true
//                                    }
//
//                                    Key.Enter -> {
//                                        message = "Acción confirmada"
//                                        true
//                                    }
//
//                                    else -> false
//                                }
//
//                            } else {
//                                false
//                            }
//                        }
                ) {

                    Text(
                        text = "Panel Ejemplo",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = message,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            }
        }
    }

    // Esta es la forma correcta de implementar los eventos de teclado, en el caso que buscamos
    // cuando se presionen teclas:
    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        var eventHandeld = false

        when (keyCode) {
            // Las teclas funcion no disparan eventos de teclado en Android:
//            KeyEvent.KEYCODE_F1 -> {
//                onMessageChange(" Pasar lista")
//                eventHandeld = true
//            }
//            KeyEvent.KEYCODE_F2 -> {
//                onMessageChange(" Añadir incidencia")
//                eventHandeld = true
//            }
//            KeyEvent.KEYCODE_F3 -> {
//                onMessageChange("Ver calificaciones")
//                eventHandeld = true
//            }

            KeyEvent.KEYCODE_1 -> {
                onMessageChange(" Pasar lista")
                eventHandeld = true
            }

            KeyEvent.KEYCODE_2 -> {
                onMessageChange(" Añadir incidencia")
                eventHandeld = true
            }

            KeyEvent.KEYCODE_3 -> {
                onMessageChange("Ver calificaciones")
                eventHandeld = true
            }

            /*
                La tecla Escape en Android te cambia a la siguiente aplicacion en ejecucion o
                minimiza la actual si no hay ninguna otra aplicacion en segundo plano, y tampoco
                dispara los eventos de teclado:
             */
//            KeyEvent.KEYCODE_ESCAPE -> {
//                onMessageChange(" Cancelado")
//                eventHandeld = true
//            }

            KeyEvent.KEYCODE_C -> {
                onMessageChange(" Cancelado")
                eventHandeld = true
            }

            KeyEvent.KEYCODE_ENTER -> {
                onMessageChange("Acción confirmada")
                eventHandeld = true
            }
        }

        Log.d("ON_KEY_DOWN", event.toString())

        return eventHandeld
    }
}
