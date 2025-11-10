package com.example.kit;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

public class MoodActivity extends AppCompatActivity {

    private TextView tvTitle;
    private ImageView imgFrasco;
    private ImageButton[] heartButtons = new ImageButton[10];

    // Frases para cada mood (10 cada uno)
    private static final String[] FRASES_ALEGRE = {
            "Me pone feliz saber que estás bien, ya que si tu estas bien, yo tambien lo estoy",
            "Cada vez que veo tu risa me encanta mirarla, porque es la mejor sonrisa que eh visto",
            "Cuando estás alegre, mi mundo se ilumina",
            "Prometo celebrar contigo en persona todo lo que hoy celebramos por pantalla",
            "Aunque estemos lejos, sigues siendo la parte favorita de mi dia",
            "Imagino tu sonrisa y automáticamente sonrío yo tambien",
            "Eres mi notificación favorita de todos los dias y la unica",
            "Gracias por seguir aqui, apesar de que aveces no soy tan buena",
            "Tu felicidad tambien es mi felicidad, asi que sigue siendo re feliz",
            "te amo, que me importa siempre que este feliz a pesar de todo"
    };

    private static final String[] FRASES_TRISTE = {
            "Se que estas pasando por algo feo, pero trata de mejorar en lo que te puso triste y se que mejoraras",
            "Ojalá pudiera abrazarte ahora mismo, para que sepas que nunca estas solo amorcito",
            "No tienes que estar bien todo el tiempo, tus emociones son muy importantes para mi asi que puedes desahogarte conmigo",
            "Siempre puedes llamarme o escribir aunque no sepas qué decir, igual quiero acompañarte en todo momento",
            "No te sientas mal, porque sabes que yo siempre te amare y nunca te dejara solo",
            "Llora si lo necesitas, pero hazlo conmigo",
            "Esto que sientes no es para siempre, y yo planeo acompañarte cada vez que te pongas triste",
            "Aunque no pueda secar tus lágrimas, puedo hablarte y tratar de que te tranquilices",
            "Me importas más de lo que imaginas, incluso en tus días más grises.",
            "Aunque no te vea, te siento. Aunque no te toque, te pienso juas juas"
    };

    private static final String[] FRASES_ENOJADO = {
            "Está bien estar enojado, amor. No tienes que fingir que todo está bien ",
            "Si el mundo te tiene harto, aquí tienes a alguien de tu lado",
            "Puedes hablarme todo lo que tu quieras para que tengas calma con todo el enojo que tengas",
            "Prefiero que me cuentes tu enojo a que te lo guardes solo",
            "No hace falta resolver todo hoy, a veces solo toca estar de mal humor",
            "Aunque estés molesto, sigues siendo mi persona favorita",
            "Respira profundo, toma agua y luego, si quieres, hablamos de todo",
            "No voy a dejar de quererte por un día difícil",
            "Te imagino frunciendo el ceño y solo quiero darte un beso en la frente",
            "Incluso enojado, siempre te llegare a elegir a ti nomas"
    };

    private static final String[] FRASES_CANSADO = {
            "Amor, sé que estás cansado. Ojalá pudiera estar ahí para abrazarte fuerte",
            "El día fue pesado, pero estoy orgullosa de ti",
            "No tienes que ser productivo todo el tiempo, también mereces descansar",
            "Si hoy solo quieres descansar y no hablar mucho, igual estoy contigo",
            "Tu cuerpo y tu mente necesitan pausa, y está bien darse ese permiso",
            "Piensa en esto como un abrazo que te dice: ‘ya hiciste suficiente por hoy’",
            "Un día podré cuidarte en persona cuando llegues cansado",
            "Ojalá pudiera llevarte algo rico y ver una peli contigo hasta que te duermas",
            "Aunque estés agotado, sigues siendo lo mejor de mi día",
            "Cierra los ojos un momento y piensa en una vida larga y juntos"
    };

    private static final String[] FRASES_CUPONES = {
            "Cupón: 1 mandar a la mrd a alguien (xd)",
            "Cupón: 1 cosa que me pidas hacer por vos",
            "Cupón: 1 carta larga por chat contándote todo lo que siento por ti",
            "Cupón: 1 audio mío diciendote algo que vos siempre quisiste escuchar",
            "Cupón: 1 día lleno de mensajes cursis enviados por mí cada cierto rato",
            "Cupón: 1 playlist de canciones que me recuerdan a ti",
            "Cupón: 1 conversación profunda sin prisa, solo tú y yo",
            "Cupón: 1 mini cita a distancia organizada por mí",
            "Cupón: 1 lista de al menos 10 razones por las que te amo",
            "Cupón: 1 foto de cualquier parte de mi cuerpo"
    };

    // Los 10 drawables de corazones
    private final int[] HEART_DRAWABLES = {
            R.drawable.corazonamarillo,
            R.drawable.corazonazul,
            R.drawable.corazonazul2,
            R.drawable.corazonceleste,
            R.drawable.corazonmorado,
            R.drawable.corazonnaranja,
            R.drawable.corazonrojo,
            R.drawable.corazonrosa,
            R.drawable.corazonrosa2,
            R.drawable.corazonverde
    };

    // Diferente orden de corazones por mood (índices del array HEART_DRAWABLES)
    private final int[] ORDEN_ALEGRE  = {0, 5, 6, 9, 1, 3, 8, 2, 7, 4};
    private final int[] ORDEN_TRISTE  = {3, 1, 4, 2, 9, 8, 5, 0, 7, 6};
    private final int[] ORDEN_ENOJADO = {6, 5, 0, 7, 2, 8, 1, 3, 9, 4};
    private final int[] ORDEN_CANSADO = {9, 3, 4, 8, 1, 7, 2, 0, 5, 6};
    private final int[] ORDEN_CUPONES = {7, 2, 0, 8, 5, 4, 3, 1, 9, 6};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mood);

        tvTitle = findViewById(R.id.tvMoodTitle);
        imgFrasco = findViewById(R.id.imgFrasco);

        // Referencias a los 10 corazones
        heartButtons[0] = findViewById(R.id.btnHeart1);
        heartButtons[1] = findViewById(R.id.btnHeart2);
        heartButtons[2] = findViewById(R.id.btnHeart3);
        heartButtons[3] = findViewById(R.id.btnHeart4);
        heartButtons[4] = findViewById(R.id.btnHeart5);
        heartButtons[5] = findViewById(R.id.btnHeart6);
        heartButtons[6] = findViewById(R.id.btnHeart7);
        heartButtons[7] = findViewById(R.id.btnHeart8);
        heartButtons[8] = findViewById(R.id.btnHeart9);
        heartButtons[9] = findViewById(R.id.btnHeart10);

        String mood = getIntent().getStringExtra(MainActivity.EXTRA_MOOD);
        if (mood == null) mood = "alegre";

        String[] frasesActual;
        int[] ordenActual;

        switch (mood) {
            case "triste":
                tvTitle.setText("Para cuando estés triste");
                frasesActual = FRASES_TRISTE;
                ordenActual = ORDEN_TRISTE;
                break;
            case "enojado":
                tvTitle.setText("Para cuando estés enojado");
                frasesActual = FRASES_ENOJADO;
                ordenActual = ORDEN_ENOJADO;
                break;
            case "cansado":
                tvTitle.setText("Para cuando estés cansado");
                frasesActual = FRASES_CANSADO;
                ordenActual = ORDEN_CANSADO;
                break;
            case "cupones":
                tvTitle.setText("Cupones de amor a distancia");
                frasesActual = FRASES_CUPONES;
                ordenActual = ORDEN_CUPONES;
                break;
            case "alegre":
            default:
                tvTitle.setText("Para cuando estés alegre");
                frasesActual = FRASES_ALEGRE;
                ordenActual = ORDEN_ALEGRE;
                break;
        }

        // Asignar imágenes de corazones según el orden del frasco
        for (int i = 0; i < heartButtons.length; i++) {
            int indexDrawable = ordenActual[i];
            heartButtons[i].setImageResource(HEART_DRAWABLES[indexDrawable]);

            final int fraseIndex = i; // índice de frase
            heartButtons[i].setOnClickListener(v -> mostrarFrase(frasesActual[fraseIndex]));
        }
    }

    private void mostrarFrase(String frase) {
        new AlertDialog.Builder(this)
                .setMessage(frase)
                .setPositiveButton("Cerrar", null)
                .show();
    }
}

