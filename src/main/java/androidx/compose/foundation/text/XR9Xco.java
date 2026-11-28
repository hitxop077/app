package androidx.compose.foundation.text;

import android.view.KeyEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static final JmXmcSi eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JmXmcSi {
        @Override // androidx.compose.foundation.text.JmXmcSi
        public O5Z56VT6 eszJ2B0a(KeyEvent keyEvent) {
            O5Z56VT6 o5z56vt6 = null;
            if (ye1h9u.LNd998w.osx7Pl0E(keyEvent) && ye1h9u.LNd998w.zDWsfFRp(keyEvent)) {
                long jEszJ2B0a = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.rjljd6i())) {
                    o5z56vt6 = O5Z56VT6.SELECT_LINE_LEFT;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.zPJpxWz())) {
                    o5z56vt6 = O5Z56VT6.SELECT_LINE_RIGHT;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.qLLw0g())) {
                    o5z56vt6 = O5Z56VT6.SELECT_HOME;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a, zKBAd.oZ7qYn())) {
                    o5z56vt6 = O5Z56VT6.SELECT_END;
                }
            } else if (ye1h9u.LNd998w.zDWsfFRp(keyEvent)) {
                long jEszJ2B0a2 = ye1h9u.LNd998w.eszJ2B0a(keyEvent);
                ZKBAd zKBAd2 = ZKBAd.eszJ2B0a;
                if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.rjljd6i())) {
                    o5z56vt6 = O5Z56VT6.LINE_LEFT;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.zPJpxWz())) {
                    o5z56vt6 = O5Z56VT6.LINE_RIGHT;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.qLLw0g())) {
                    o5z56vt6 = O5Z56VT6.HOME;
                } else if (ye1h9u.MY3jR.mTWLV(jEszJ2B0a2, zKBAd2.oZ7qYn())) {
                    o5z56vt6 = O5Z56VT6.END;
                }
            }
            return o5z56vt6 == null ? Jg4Z0Io9.aXYSYCVY().eszJ2B0a(keyEvent) : o5z56vt6;
        }
    }

    public static final JmXmcSi eszJ2B0a() {
        return eszJ2B0a;
    }
}
