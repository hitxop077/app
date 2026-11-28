package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static final long eszJ2B0a = ViewConfiguration.getTapTimeout();

    public static final boolean aXYSYCVY(KeyEvent keyEvent) {
        return ye1h9u.RFQ3AA8.ivfTYNl(ye1h9u.LNd998w.aXYSYCVY(keyEvent), ye1h9u.RFQ3AA8.eszJ2B0a.aXYSYCVY()) && zDWsfFRp(keyEvent);
    }

    public static final boolean eLbhX59K(androidx.compose.ui.node.JQAVH jqavh) {
        return ivfTYNl(androidx.compose.ui.node.Bv3FS.eszJ2B0a(jqavh));
    }

    public static final long eszJ2B0a() {
        return eszJ2B0a;
    }

    public static final boolean ivfTYNl(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    public static final boolean osx7Pl0E(KeyEvent keyEvent) {
        return ye1h9u.RFQ3AA8.ivfTYNl(ye1h9u.LNd998w.aXYSYCVY(keyEvent), ye1h9u.RFQ3AA8.eszJ2B0a.eszJ2B0a()) && zDWsfFRp(keyEvent);
    }

    public static final boolean zDWsfFRp(KeyEvent keyEvent) {
        int iAXYSYCVY = ye1h9u.W7Cnq5.aXYSYCVY(ye1h9u.LNd998w.eszJ2B0a(keyEvent));
        return iAXYSYCVY == 23 || iAXYSYCVY == 66 || iAXYSYCVY == 160;
    }
}
