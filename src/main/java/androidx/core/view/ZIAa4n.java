package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZIAa4n {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static void eszJ2B0a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static void eszJ2B0a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static void eszJ2B0a(Window window, boolean z10) {
            window.setDecorFitsSystemWindows(z10);
        }
    }

    public static PxxW8Q1 aXYSYCVY(Window window, View view) {
        return new PxxW8Q1(window, view);
    }

    public static void eLbhX59K(Window window, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            RFQ3AA8.eszJ2B0a(window, z10);
        } else if (i10 >= 30) {
            AAnYcst.eszJ2B0a(window, z10);
        } else {
            MY3jR.eszJ2B0a(window, z10);
        }
    }

    public static void eszJ2B0a(Window window) {
        Objects.requireNonNull(window);
        window.getDecorView();
        eLbhX59K(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int i11 = i10 >= 30 ? 3 : 1;
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes.layoutInDisplayCutoutMode != i11) {
                attributes.layoutInDisplayCutoutMode = i11;
                window.setAttributes(attributes);
            }
        }
        if (i10 >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
    }
}
