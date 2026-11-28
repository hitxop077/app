package de9omo38;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements AXWzg4r {
    public static final JmXmcSi aXYSYCVY = new JmXmcSi();

    @Override // de9omo38.AXWzg4r
    public androidx.window.layout.Lx1jI aXYSYCVY(Activity activity, Lx1jI densityCompatHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        return new androidx.window.layout.Lx1jI(new androidx.window.core.AAnYcst(AAnYcst.eszJ2B0a.eszJ2B0a().eszJ2B0a(activity)), densityCompatHelper.eszJ2B0a(activity));
    }

    @Override // de9omo38.AXWzg4r
    public androidx.window.layout.Lx1jI eszJ2B0a(Context context, Lx1jI densityCompatHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        float f10 = context.getResources().getDisplayMetrics().density;
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return new androidx.window.layout.Lx1jI(bounds, f10);
    }
}
