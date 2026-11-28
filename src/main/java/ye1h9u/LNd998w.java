package ye1h9u;

import android.view.KeyEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final int aXYSYCVY(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? RFQ3AA8.eszJ2B0a.eLbhX59K() : RFQ3AA8.eszJ2B0a.aXYSYCVY();
        }
        return RFQ3AA8.eszJ2B0a.eszJ2B0a();
    }

    public static final int eLbhX59K(KeyEvent keyEvent) {
        return keyEvent.getUnicodeChar();
    }

    public static final long eszJ2B0a(KeyEvent keyEvent) {
        return W7Cnq5.eszJ2B0a(keyEvent.getKeyCode());
    }

    public static final boolean ivfTYNl(KeyEvent keyEvent) {
        return keyEvent.isCtrlPressed();
    }

    public static final boolean osx7Pl0E(KeyEvent keyEvent) {
        return keyEvent.isShiftPressed();
    }

    public static final boolean zDWsfFRp(KeyEvent keyEvent) {
        return keyEvent.isAltPressed();
    }
}
