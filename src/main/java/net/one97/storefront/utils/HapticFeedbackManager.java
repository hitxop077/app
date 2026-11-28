package net.one97.storefront.utils;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class HapticFeedbackManager {
    private static final String TAG = "HapticFeedbackManager";
    private static final long VIBRATION_DURATION = 200;
    private static HapticFeedbackManager instance;
    private boolean hasVibratedInSession = false;

    private HapticFeedbackManager() {
    }

    public static synchronized HapticFeedbackManager getInstance() {
        try {
            if (instance == null) {
                instance = new HapticFeedbackManager();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    private boolean isHapticFeedbackEnabled(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "haptic_feedback_enabled", 0) == 1;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public void vibrate(Context context) {
        if (context == null || !isHapticFeedbackEnabled(context) || this.hasVibratedInSession) {
            return;
        }
        try {
            int i10 = Build.VERSION.SDK_INT;
            Vibrator defaultVibrator = i10 >= 31 ? com.paytm.android.pd.scanner.ui.AXWzg4r.eszJ2B0a(context.getSystemService("vibrator_manager")).getDefaultVibrator() : (Vibrator) context.getSystemService("vibrator");
            if (defaultVibrator != null && defaultVibrator.hasVibrator()) {
                if (i10 >= 26) {
                    defaultVibrator.vibrate(VibrationEffect.createOneShot(200L, -1));
                } else {
                    defaultVibrator.vibrate(200L);
                }
                this.hasVibratedInSession = true;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
