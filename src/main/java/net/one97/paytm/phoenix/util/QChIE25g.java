package net.one97.paytm.phoenix.util;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Window;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class QChIE25g {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static String zDWsfFRp = "";
    public static String ivfTYNl = "";
    public static String osx7Pl0E = "";
    public static String dUI84 = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return QChIE25g.dUI84;
        }

        public final void dUI84(Si.NUIvmoc listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Si.VI3TfJlk.eszJ2B0a.ivfTYNl(listener);
            LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
            if (mY3jREszJ2B0a != null) {
                mY3jREszJ2B0a.zDWsfFRp();
            }
        }

        public final String eLbhX59K() {
            return QChIE25g.osx7Pl0E;
        }

        public final String eszJ2B0a() {
            return QChIE25g.ivfTYNl;
        }

        public final boolean ivfTYNl() {
            return QChIE25g.eLbhX59K;
        }

        public final void oZ7qYn(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            QChIE25g.ivfTYNl = str;
        }

        public final boolean osx7Pl0E() {
            return QChIE25g.aXYSYCVY;
        }

        public final void q1ORKN(boolean z10) {
            QChIE25g.aXYSYCVY = z10;
        }

        public final void qLLw0g(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            QChIE25g.osx7Pl0E = str;
        }

        public final void rjljd6i(boolean z10) {
            QChIE25g.eLbhX59K = z10;
        }

        public final void uTIfLNK0(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            QChIE25g.zDWsfFRp = str;
        }

        public final void uYRSwDm(Dialog dialog) {
            Window window;
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            if (Build.VERSION.SDK_INT < 27 || (window = dialog.getWindow()) == null) {
                return;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(-1);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
            layerDrawable.setLayerInsetTop(1, displayMetrics.heightPixels);
            window.setBackgroundDrawable(layerDrawable);
        }

        public final String zDWsfFRp() {
            return QChIE25g.zDWsfFRp;
        }

        public final void zPJpxWz(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            QChIE25g.dUI84 = str;
        }

        public MY3jR() {
        }
    }
}
