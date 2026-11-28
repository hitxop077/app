package Uc;

import Kc.Lx1jI;
import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.activity.ComponentActivity;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Uc.MY3jR.values().length];
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_ULTRA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_PRO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_PRO_LIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_TRANSLUCENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_ULTRA_TRANSLUCENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_ACTION_BAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_ULTRA_ACTION_BAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_V3.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_DARK_V3.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_TRANSLUCENT_V3.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_DARK_TRANSLUCENT_V3.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final int aXYSYCVY(boolean z10) {
        return z10 ? Lx1jI.Theme_Paytm_Ultra_NoActionBar : Lx1jI.Theme_Paytm_Light_NoActionBar;
    }

    public static final void dUI84(ComponentActivity componentActivity, boolean z10) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        oZ7qYn(componentActivity, z10 ? Uc.MY3jR.PAYTM_ULTRA_ACTION_BAR : Uc.MY3jR.PAYTM_LIGHT_ACTION_BAR);
    }

    public static final ContextThemeWrapper eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextThemeWrapper(context, osx7Pl0E(context) ? Lx1jI.Theme_Paytm_Ultra_NoActionBar : Lx1jI.Theme_Paytm_Light_NoActionBar);
    }

    public static final int eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return osx7Pl0E(context) ? Lx1jI.Theme_Paytm_Dark_AlertDialog : Lx1jI.Theme_Paytm_Light_AlertDialog;
    }

    public static final ContextThemeWrapper ivfTYNl(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextThemeWrapper(context, z10 ? Lx1jI.Theme_Paytm_Ultra_NoActionBar : Lx1jI.Theme_Paytm_Light_NoActionBar);
    }

    public static final void oZ7qYn(ComponentActivity componentActivity, Uc.MY3jR theme) {
        int i10;
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(theme, "theme");
        switch (MY3jR.eszJ2B0a[theme.ordinal()]) {
            case 1:
                i10 = Lx1jI.Theme_Paytm_Light_NoActionBar;
                break;
            case 2:
                i10 = Lx1jI.Theme_Paytm_Ultra_NoActionBar;
                break;
            case 3:
                i10 = Lx1jI.Theme_Paytm_Pro_NoActionBar;
                break;
            case 4:
                i10 = Lx1jI.Theme_Paytm_Pro_Light_NoActionBar;
                break;
            case 5:
                i10 = Lx1jI.Theme_Paytm_Light_Translucent;
                break;
            case 6:
                i10 = Lx1jI.Theme_Paytm_Ultra_Translucent;
                break;
            case 7:
                i10 = Lx1jI.Theme_Paytm_Light_ActionBar;
                break;
            case 8:
                i10 = Lx1jI.Theme_Paytm_Ultra_ActionBar;
                break;
            case 9:
                i10 = Lx1jI.Theme_Paytm_Light_NoActionBar_v3;
                break;
            case 10:
                i10 = Lx1jI.Theme_Paytm_Dark_NoActionBar_v3;
                break;
            case 11:
                i10 = Lx1jI.Theme_Paytm_Light_Translucent_v3;
                break;
            case 12:
                i10 = Lx1jI.Theme_Paytm_Dark_Translucent_v3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        componentActivity.setTheme(i10);
    }

    public static final boolean osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return context.getTheme().obtainStyledAttributes(new int[]{Kc.AAnYcst.isDarkTheme}).getBoolean(0, false);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void q1ORKN(ComponentActivity componentActivity, boolean z10, boolean z11) {
        Uc.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        if (z10) {
            mY3jR = z11 ? Uc.MY3jR.PAYTM_DARK_TRANSLUCENT_V3 : Uc.MY3jR.PAYTM_DARK_V3;
        } else {
            mY3jR = z11 ? Uc.MY3jR.PAYTM_LIGHT_TRANSLUCENT_V3 : Uc.MY3jR.PAYTM_LIGHT_V3;
        }
        oZ7qYn(componentActivity, mY3jR);
    }

    public static final void qLLw0g(ComponentActivity componentActivity, boolean z10) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        oZ7qYn(componentActivity, z10 ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3);
    }

    public static final void rjljd6i(ComponentActivity componentActivity, boolean z10) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        oZ7qYn(componentActivity, z10 ? Uc.MY3jR.PAYTM_ULTRA : Uc.MY3jR.PAYTM_LIGHT);
    }

    public static final ContextThemeWrapper zDWsfFRp(Context context, Uc.MY3jR paytmTheme) {
        int i10;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(paytmTheme, "paytmTheme");
        switch (MY3jR.eszJ2B0a[paytmTheme.ordinal()]) {
            case 1:
                i10 = Lx1jI.Theme_Paytm_Light_NoActionBar;
                break;
            case 2:
                i10 = Lx1jI.Theme_Paytm_Ultra_NoActionBar;
                break;
            case 3:
                i10 = Lx1jI.Theme_Paytm_Pro_NoActionBar;
                break;
            case 4:
                i10 = Lx1jI.Theme_Paytm_Pro_Light_NoActionBar;
                break;
            case 5:
                i10 = Lx1jI.Theme_Paytm_Light_Translucent;
                break;
            case 6:
                i10 = Lx1jI.Theme_Paytm_Ultra_Translucent;
                break;
            case 7:
                i10 = Lx1jI.Theme_Paytm_Light_ActionBar;
                break;
            case 8:
                i10 = Lx1jI.Theme_Paytm_Ultra_ActionBar;
                break;
            case 9:
                i10 = Lx1jI.Theme_Paytm_Light_NoActionBar_v3;
                break;
            case 10:
                i10 = Lx1jI.Theme_Paytm_Dark_NoActionBar_v3;
                break;
            case 11:
                i10 = Lx1jI.Theme_Paytm_Light_Translucent_v3;
                break;
            case 12:
                i10 = Lx1jI.Theme_Paytm_Dark_Translucent_v3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new ContextThemeWrapper(context, i10);
    }

    public static final void zPJpxWz(ComponentActivity componentActivity, boolean z10, boolean z11) {
        Uc.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        if (z10) {
            mY3jR = z11 ? Uc.MY3jR.PAYTM_ULTRA_TRANSLUCENT : Uc.MY3jR.PAYTM_ULTRA;
        } else {
            mY3jR = z11 ? Uc.MY3jR.PAYTM_LIGHT_TRANSLUCENT : Uc.MY3jR.PAYTM_LIGHT;
        }
        oZ7qYn(componentActivity, mY3jR);
    }
}
