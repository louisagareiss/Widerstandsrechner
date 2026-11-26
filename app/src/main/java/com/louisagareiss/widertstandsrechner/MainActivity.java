package com.louisagareiss.widertstandsrechner;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    /** Drawables der Farbringe, Index = Farbwert (0 = Schwarz ... 9 = Weiß). */
    private static final int[] COLORS = {
            R.drawable.black, R.drawable.brown, R.drawable.red, R.drawable.orange,
            R.drawable.yellow, R.drawable.green, R.drawable.blue, R.drawable.violet,
            R.drawable.grey, R.drawable.white
    };

    /** Ringe in der Reihenfolge 1. Ziffer, 2. Ziffer, 3. Ziffer, Multiplikator. */
    private static final int[] RING_IDS = {
            R.id.ring_digit1, R.id.ring_digit2, R.id.ring_digit3, R.id.ring_multiplier
    };
    private static final int MULTIPLIER_RING = 3;
    private static final String STATE_RINGS = "rings";

    private final ImageButton[] rings = new ImageButton[RING_IDS.length];
    private int[] ringValues = new int[RING_IDS.length];
    private TextView resistanceText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resistanceText = findViewById(R.id.textview_widerstand);
        for (int i = 0; i < RING_IDS.length; i++) {
            rings[i] = findViewById(RING_IDS[i]);
        }
        if (savedInstanceState != null) {
            ringValues = savedInstanceState.getIntArray(STATE_RINGS);
        }
        updateViews();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putIntArray(STATE_RINGS, ringValues);
    }

    /** Gemeinsamer Event Handler aller Ringe (android:onClick im Layout). */
    public void onRingClick(View view) {
        int ring = indexOfRing(view.getId());
        int max = ring == MULTIPLIER_RING ? ResistorCode.MAX_MULTIPLIER : ResistorCode.MAX_DIGIT;
        ringValues[ring] = (ringValues[ring] + 1) % (max + 1);
        updateViews();
    }

    private int indexOfRing(int viewId) {
        for (int i = 0; i < RING_IDS.length; i++) {
            if (RING_IDS[i] == viewId) return i;
        }
        throw new IllegalArgumentException("Unbekannter Ring: " + viewId);
    }

    private void updateViews() {
        for (int i = 0; i < rings.length; i++) {
            rings[i].setImageResource(COLORS[ringValues[i]]);
        }
        long ohms = ResistorCode.ohms(ringValues[0], ringValues[1], ringValues[2],
                ringValues[MULTIPLIER_RING]);
        resistanceText.setText(getString(R.string.current_resistance, ResistorCode.format(ohms)));
    }
}
