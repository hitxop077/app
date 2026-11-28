package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.view.ZIAa4n;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static int aXYSYCVY(Context context, boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return xg1i86h.LNd998w.mTWLV(rhrh7l5.MY3jR.aXYSYCVY(context, R.attr.navigationBarColor, p497q7.SFMiYa.QR_KEY_BLACK), 128);
        }
        if (z10) {
            return 0;
        }
        return rhrh7l5.MY3jR.aXYSYCVY(context, R.attr.navigationBarColor, p497q7.SFMiYa.QR_KEY_BLACK);
    }

    public static int eLbhX59K(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return rhrh7l5.MY3jR.aXYSYCVY(context, R.attr.statusBarColor, p497q7.SFMiYa.QR_KEY_BLACK);
    }

    public static void eszJ2B0a(Window window, boolean z10, Integer num, Integer num2) {
        boolean z11 = num == null || num.intValue() == 0;
        boolean z12 = num2 == null || num2.intValue() == 0;
        if (z11 || z12) {
            int iAXYSYCVY = rhrh7l5.MY3jR.aXYSYCVY(window.getContext(), R.attr.colorBackground, p497q7.SFMiYa.QR_KEY_BLACK);
            if (z11) {
                num = Integer.valueOf(iAXYSYCVY);
            }
            if (z12) {
                num2 = Integer.valueOf(iAXYSYCVY);
            }
        }
        ZIAa4n.eLbhX59K(window, !z10);
        int iELbhX59K = eLbhX59K(window.getContext(), z10);
        int iAXYSYCVY2 = aXYSYCVY(window.getContext(), z10);
        window.setStatusBarColor(iELbhX59K);
        window.setNavigationBarColor(iAXYSYCVY2);
        osx7Pl0E(window, zDWsfFRp(iELbhX59K, rhrh7l5.MY3jR.oZ7qYn(num.intValue())));
        ivfTYNl(window, zDWsfFRp(iAXYSYCVY2, rhrh7l5.MY3jR.oZ7qYn(num2.intValue())));
    }

    public static void ivfTYNl(Window window, boolean z10) {
        ZIAa4n.aXYSYCVY(window, window.getDecorView()).zDWsfFRp(z10);
    }

    public static void osx7Pl0E(Window window, boolean z10) {
        ZIAa4n.aXYSYCVY(window, window.getDecorView()).ivfTYNl(z10);
    }

    public static boolean zDWsfFRp(int i10, boolean z10) {
        if (rhrh7l5.MY3jR.oZ7qYn(i10)) {
            return true;
        }
        return i10 == 0 && z10;
    }
}
