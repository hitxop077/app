package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Rect eszJ2B0a(WindowManager windowManager) {
            return windowManager.getCurrentWindowMetrics().getBounds();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Rect eszJ2B0a(WindowManager windowManager) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Rect rect = new Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    public static Rect eszJ2B0a(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return Build.VERSION.SDK_INT >= 30 ? AAnYcst.eszJ2B0a(windowManager) : MY3jR.eszJ2B0a(windowManager);
    }
}
