package net.one97.paytm.postpaymentsdk.util;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.WindowInsetsController;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class IMpOqqn {
    public static final IMpOqqn eszJ2B0a = new IMpOqqn();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PGzD6265.values().length];
            try {
                iArr[PGzD6265.SuccessAnimation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PGzD6265.ProcessingStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PGzD6265.PrimaryCard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Jg4Z0Io9.values().length];
            try {
                iArr2[Jg4Z0Io9.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Jg4Z0Io9.V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Jg4Z0Io9.Revamp.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static final void dUI84(Activity activity, boolean z10) {
        eszJ2B0a.oZ7qYn(activity, z10);
    }

    public static final void ivfTYNl(Activity activity, int i10, boolean z10) {
        O5Z56VT6.eszJ2B0a.ygu2r(activity, i10, Build.VERSION.SDK_INT);
        eszJ2B0a.oZ7qYn(activity, z10);
    }

    public static /* synthetic */ void zDWsfFRp(IMpOqqn iMpOqqn, Activity activity, PGzD6265 pGzD6265, Context context, Jg4Z0Io9 jg4Z0Io9, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            jg4Z0Io9 = null;
        }
        iMpOqqn.eLbhX59K(activity, pGzD6265, context, jg4Z0Io9);
    }

    public final void eLbhX59K(final Activity activity, PGzD6265 style, Context context, Jg4Z0Io9 jg4Z0Io9) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(context, "context");
        if (activity == null) {
            return;
        }
        final int iZPJpxWz = zPJpxWz(style, context, jg4Z0Io9, activity);
        final boolean zQ1ORKN = q1ORKN(style, context);
        activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.util.LksRT6
            @Override // java.lang.Runnable
            public final void run() {
                IMpOqqn.ivfTYNl(activity, iZPJpxWz, zQ1ORKN);
            }
        });
    }

    public final void oZ7qYn(Activity activity, boolean z10) {
        if (Build.VERSION.SDK_INT < 30) {
            int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
            activity.getWindow().getDecorView().setSystemUiVisibility(z10 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        } else {
            WindowInsetsController insetsController = activity.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(z10 ? 8 : 0, 8);
            }
        }
    }

    public final void osx7Pl0E(final Activity activity, final boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.util.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                IMpOqqn.dUI84(activity, z10);
            }
        });
    }

    public final boolean q1ORKN(PGzD6265 style, Context context) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = MY3jR.eszJ2B0a[style.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2 || i10 == 3) {
            return uTIfLNK0(qLLw0g(context));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int qLLw0g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p205gl.O5Z56VT6.eszJ2B0a.dUI84(context);
    }

    public final int rjljd6i(Context context, Jg4Z0Io9 variant) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(variant, "variant");
        int i10 = MY3jR.aXYSYCVY[variant.ordinal()];
        if (i10 == 1) {
            return p205gl.O5Z56VT6.eszJ2B0a.yiLiUsMh(context);
        }
        if (i10 == 2) {
            return p205gl.O5Z56VT6.eszJ2B0a.uTIfLNK0(context);
        }
        if (i10 == 3) {
            return p205gl.O5Z56VT6.eszJ2B0a.hOK23P5(context);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean uTIfLNK0(int i10) {
        return xg1i86h.LNd998w.osx7Pl0E(i10) < 0.5d;
    }

    public final int zPJpxWz(PGzD6265 style, Context context, Jg4Z0Io9 jg4Z0Io9, Activity activity) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = MY3jR.eszJ2B0a[style.ordinal()];
        if (i10 == 1) {
            if (activity != null) {
                context = activity;
            }
            return fc6oya3h.RFQ3AA8.eLbhX59K(context, Sk.AAnYcst.success_lottie_full_screen_bg_color);
        }
        if (i10 == 2) {
            return p205gl.O5Z56VT6.eszJ2B0a.hOK23P5(context);
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (jg4Z0Io9 == null) {
            jg4Z0Io9 = Jg4Z0Io9.V1;
        }
        return rjljd6i(context, jg4Z0Io9);
    }
}
