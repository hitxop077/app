package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class NUIvmoc {
    public static PGzD6265 eLbhX59K;
    public static final int eszJ2B0a = Color.argb(230, 255, 255, 255);
    public static final int aXYSYCVY = Color.argb(128, 27, 27, 27);

    public static final void aXYSYCVY(ComponentActivity componentActivity, UjGBKKw statusBarStyle, UjGBKKw navigationBarStyle) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        Function1 function1AXYSYCVY = statusBarStyle.aXYSYCVY();
        Resources resources = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) function1AXYSYCVY.invoke(resources)).booleanValue();
        Function1 function1AXYSYCVY2 = navigationBarStyle.aXYSYCVY();
        Resources resources2 = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) function1AXYSYCVY2.invoke(resources2)).booleanValue();
        PGzD6265 aXWzg4r = eLbhX59K;
        if (aXWzg4r == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                aXWzg4r = new RkdvoZ();
            } else if (i10 >= 29) {
                aXWzg4r = new LksRT6();
            } else if (i10 >= 28) {
                aXWzg4r = new Jg4Z0Io9();
            } else {
                aXWzg4r = i10 >= 26 ? new AXWzg4r() : new O5Z56VT6();
            }
        }
        PGzD6265 pGzD6265 = aXWzg4r;
        Window window = componentActivity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        pGzD6265.aXYSYCVY(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window2, "window");
        pGzD6265.eszJ2B0a(window2);
    }

    public static /* synthetic */ void eLbhX59K(ComponentActivity componentActivity, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ujGBKKw = UjGBKKw.MY3jR.aXYSYCVY(UjGBKKw.ivfTYNl, 0, 0, null, 4, null);
        }
        if ((i10 & 2) != 0) {
            ujGBKKw2 = UjGBKKw.MY3jR.aXYSYCVY(UjGBKKw.ivfTYNl, eszJ2B0a, aXYSYCVY, null, 4, null);
        }
        aXYSYCVY(componentActivity, ujGBKKw, ujGBKKw2);
    }

    public static final void eszJ2B0a(ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        eLbhX59K(componentActivity, null, null, 3, null);
    }
}
