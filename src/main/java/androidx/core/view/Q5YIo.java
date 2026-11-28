package androidx.core.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q5YIo {
    public static Method eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static boolean aXYSYCVY(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }

        public static int eszJ2B0a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static float aXYSYCVY(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }

        public static float eszJ2B0a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public static int aXYSYCVY(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i10, i11, i12);
        }

        public static int eszJ2B0a(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i10, i11, i12);
        }
    }

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                eszJ2B0a = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);
            } catch (Exception unused) {
            }
        }
    }

    public static float aXYSYCVY(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = eszJ2B0a) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, null)).intValue();
            } catch (Exception unused) {
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    public static int dUI84(ViewConfiguration viewConfiguration) {
        return Build.VERSION.SDK_INT >= 28 ? AAnYcst.eszJ2B0a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
    }

    public static int eLbhX59K(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    public static int eszJ2B0a(Resources resources, int i10, wodoxfe.JQAVH jqavh, int i11) {
        int dimensionPixelSize;
        if (i10 != -1) {
            return (i10 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i10)) < 0) ? i11 : dimensionPixelSize;
        }
        return ((Integer) jqavh.get()).intValue();
    }

    public static int ivfTYNl(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return eLbhX59K(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static int oZ7qYn(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return RFQ3AA8.eszJ2B0a(viewConfiguration, i10, i11, i12);
        }
        if (!q1ORKN(i10, i11, i12)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iZDWsfFRp = zDWsfFRp(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return eszJ2B0a(resources, iZDWsfFRp, new wodoxfe.JQAVH() { // from class: androidx.core.view.Db8eU7XV
            @Override // wodoxfe.JQAVH
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    public static float osx7Pl0E(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? MY3jR.eszJ2B0a(viewConfiguration) : aXYSYCVY(viewConfiguration, context);
    }

    public static boolean q1ORKN(int i10, int i11, int i12) {
        InputDevice device = InputDevice.getDevice(i10);
        return (device == null || device.getMotionRange(i11, i12) == null) ? false : true;
    }

    public static float qLLw0g(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? MY3jR.aXYSYCVY(viewConfiguration) : aXYSYCVY(viewConfiguration, context);
    }

    public static int rjljd6i(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return RFQ3AA8.aXYSYCVY(viewConfiguration, i10, i11, i12);
        }
        if (!q1ORKN(i10, i11, i12)) {
            return IntCompanionObject.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iIvfTYNl = ivfTYNl(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return eszJ2B0a(resources, iIvfTYNl, new wodoxfe.JQAVH() { // from class: androidx.core.view.TPlO3
            @Override // wodoxfe.JQAVH
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, IntCompanionObject.MAX_VALUE);
    }

    public static boolean uTIfLNK0(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AAnYcst.aXYSYCVY(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iELbhX59K = eLbhX59K(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iELbhX59K != 0 && resources.getBoolean(iELbhX59K);
    }

    public static int zDWsfFRp(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return eLbhX59K(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static int zPJpxWz(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledPagingTouchSlop();
    }
}
