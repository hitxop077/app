package de9omo38;

import android.app.Activity;
import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AXWzg4r {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final AXWzg4r eszJ2B0a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                return Jg4Z0Io9.aXYSYCVY;
            }
            return i10 >= 30 ? JmXmcSi.aXYSYCVY : XR9Xco.aXYSYCVY;
        }
    }

    androidx.window.layout.Lx1jI aXYSYCVY(Activity activity, Lx1jI lx1jI);

    androidx.window.layout.Lx1jI eszJ2B0a(Context context, Lx1jI lx1jI);
}
