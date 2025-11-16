package com.example.palette

import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.transition.TransitionInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.palette.graphics.Palette

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_IMAGE_ID = "image_id"
    }

    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    override fun onCreate(savedInstanceState: Bundle?) {
        //Habilitamos transiciones
        window.requestFeature(android.view.Window.FEATURE_CONTENT_TRANSITIONS)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Aplicamos transiciones
        window.enterTransition = TransitionInflater.from(this)
            .inflateTransition(R.transition.fade)
        window.sharedElementEnterTransition = TransitionInflater.from(this)
            .inflateTransition(R.transition.change_image_transform)



        val toolbar: Toolbar = findViewById(R.id.appbar)
        setSupportActionBar(toolbar)

        // 1. Obtener el ID de la imagen que nos mandó MainActivity
        val imageId = intent.getIntExtra(EXTRA_IMAGE_ID, 0)
        if (imageId == 0) {
            finish() // Si no hay imagen, cerramos la actividad.
            return
        }

        // 2. Vincular las vistas del layout
        val imageView: ImageView = findViewById(R.id.image_header)
        val textLightVibrant: TextView = findViewById(R.id.text_light_vibrant)
        val textMuted: TextView = findViewById(R.id.text_muted)
        val textDarkMuted: TextView = findViewById(R.id.text_dark_muted)
        val textLightMuted: TextView = findViewById(R.id.text_light_muted)

        // 3. Colocar la imagen y extraer la paleta
        imageView.setImageResource(imageId)
        val bitmap: Bitmap = (imageView.drawable as BitmapDrawable).bitmap

        // 4. Generar la paleta de forma asíncrona para no bloquear la app
        Palette.from(bitmap).generate { palette ->
            // El código aquí dentro se ejecuta cuando la paleta está lista.
            // 'palette' puede ser nulo, por eso usamos 'let' para seguridad.
            palette?.let { p ->
                val defaultColor = ContextCompat.getColor(this, android.R.color.black)

                // 5. Aplicar los colores según las instrucciones
                // Color para la ToolBar
                val vibrantColor = p.getVibrantColor(defaultColor)
                supportActionBar?.setBackgroundDrawable(ColorDrawable(vibrantColor))

                // Color para la StatusBar
                val darkVibrantColor = p.getDarkVibrantColor(defaultColor)
                window.statusBarColor = darkVibrantColor

                // Colores para los TextViews
                textLightVibrant.setBackgroundColor(p.getLightVibrantColor(defaultColor))
                textMuted.setBackgroundColor(p.getMutedColor(defaultColor))
                textDarkMuted.setBackgroundColor(p.getDarkMutedColor(defaultColor))
                textLightMuted.setBackgroundColor(p.getLightMutedColor(defaultColor))
            }
        }
    }
}
