package de9omo38;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.view.Display;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco implements AXWzg4r {
    public static final XR9Xco aXYSYCVY = new XR9Xco();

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
        Context contextEszJ2B0a = JQAVH.eszJ2B0a.eszJ2B0a(context);
        if (contextEszJ2B0a instanceof Activity) {
            return aXYSYCVY((Activity) contextEszJ2B0a, densityCompatHelper);
        }
        if (!(contextEszJ2B0a instanceof InputMethodService)) {
            throw new IllegalArgumentException(context + " is not a UiContext");
        }
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "getDefaultDisplay(...)");
        Point pointEszJ2B0a = o5z56vt6.eszJ2B0a(defaultDisplay);
        return new androidx.window.layout.Lx1jI(new Rect(0, 0, pointEszJ2B0a.x, pointEszJ2B0a.y), densityCompatHelper.eszJ2B0a(context));
    }
}
