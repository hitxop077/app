package de9omo38;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 implements AXWzg4r {
    public static final Jg4Z0Io9 aXYSYCVY = new Jg4Z0Io9();

    @Override // de9omo38.AXWzg4r
    public androidx.window.layout.Lx1jI aXYSYCVY(Activity activity, Lx1jI densityCompatHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        return JmXmcSi.aXYSYCVY.aXYSYCVY(activity, densityCompatHelper);
    }

    @Override // de9omo38.AXWzg4r
    public androidx.window.layout.Lx1jI eszJ2B0a(Context context, Lx1jI densityCompatHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return new androidx.window.layout.Lx1jI(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }
}
