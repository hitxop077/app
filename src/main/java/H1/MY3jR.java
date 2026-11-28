package H1;

import android.app.UiModeManager;
import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static UiModeManager eszJ2B0a;

    public static void aXYSYCVY(Context context) {
        if (context != null) {
            eszJ2B0a = (UiModeManager) context.getSystemService("uimode");
        }
    }

    public static C1.W7Cnq5 eszJ2B0a() {
        UiModeManager uiModeManager = eszJ2B0a;
        if (uiModeManager == null) {
            return C1.W7Cnq5.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        if (currentModeType != 1) {
            return currentModeType != 4 ? C1.W7Cnq5.OTHER : C1.W7Cnq5.CTV;
        }
        return C1.W7Cnq5.MOBILE;
    }
}
