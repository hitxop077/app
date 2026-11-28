package androidx.mediarouter.app;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ProgressBar;
import o27dfwyf.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final int eszJ2B0a = o27dfwyf.RFQ3AA8.mr_dynamic_dialog_icon_light;

    public static Context aXYSYCVY(Context context, int i10, boolean z10) {
        if (i10 == 0) {
            i10 = mTWLV(context, !z10 ? phbrmr.MY3jR.dialogTheme : phbrmr.MY3jR.alertDialogTheme);
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        return mTWLV(contextThemeWrapper, o27dfwyf.MY3jR.mediaRouteTheme) != 0 ? new ContextThemeWrapper(contextThemeWrapper, q1ORKN(contextThemeWrapper)) : contextThemeWrapper;
    }

    public static void bsO5Vo(Context context, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        int iELbhX59K;
        int iELbhX59K2;
        if (jAM6dcNA(context)) {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, o27dfwyf.RFQ3AA8.mr_cast_progressbar_progress_and_thumb_light);
            iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context, o27dfwyf.RFQ3AA8.mr_cast_progressbar_background_light);
        } else {
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, o27dfwyf.RFQ3AA8.mr_cast_progressbar_progress_and_thumb_dark);
            iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context, o27dfwyf.RFQ3AA8.mr_cast_progressbar_background_dark);
        }
        mediaRouteVolumeSlider.aXYSYCVY(iELbhX59K, iELbhX59K2);
    }

    public static Drawable dUI84(Context context) {
        return rjljd6i(context, o27dfwyf.MY3jR.mediaRouteDefaultIconDrawable);
    }

    public static int eLbhX59K(Context context) {
        int iMTWLV = mTWLV(context, o27dfwyf.MY3jR.mediaRouteTheme);
        return iMTWLV == 0 ? q1ORKN(context) : iMTWLV;
    }

    public static Context eszJ2B0a(Context context) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, q1ORKN(context));
        int iMTWLV = mTWLV(contextThemeWrapper, o27dfwyf.MY3jR.mediaRouteTheme);
        return iMTWLV != 0 ? new ContextThemeWrapper(contextThemeWrapper, iMTWLV) : contextThemeWrapper;
    }

    public static Drawable ivfTYNl(Context context) {
        return zPJpxWz(context, o27dfwyf.N1vNRFSd.mr_cast_checkbox);
    }

    public static boolean jAM6dcNA(Context context) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(phbrmr.MY3jR.isLightTheme, typedValue, true) && typedValue.data != 0;
    }

    public static int mTWLV(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }

    public static void n84TFkA9(Context context, View view, View view2, boolean z10) {
        int iYxejkub = yxejkub(context, 0, phbrmr.MY3jR.colorPrimary);
        int iYxejkub2 = yxejkub(context, 0, phbrmr.MY3jR.colorPrimaryDark);
        if (z10 && osx7Pl0E(context, 0) == -570425344) {
            iYxejkub2 = iYxejkub;
            iYxejkub = -1;
        }
        view.setBackgroundColor(iYxejkub);
        view2.setBackgroundColor(iYxejkub2);
        view.setTag(Integer.valueOf(iYxejkub));
        view2.setTag(Integer.valueOf(iYxejkub2));
    }

    public static float oZ7qYn(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true)) {
            return typedValue.getFloat();
        }
        return 0.5f;
    }

    public static int osx7Pl0E(Context context, int i10) {
        return xg1i86h.LNd998w.ivfTYNl(-1, yxejkub(context, i10, phbrmr.MY3jR.colorPrimary)) >= 3.0d ? -1 : -570425344;
    }

    public static void oyaOvpOs(Context context, ProgressBar progressBar) {
        if (progressBar.isIndeterminate()) {
            progressBar.getIndeterminateDrawable().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(context, jAM6dcNA(context) ? o27dfwyf.RFQ3AA8.mr_cast_progressbar_progress_and_thumb_light : o27dfwyf.RFQ3AA8.mr_cast_progressbar_progress_and_thumb_dark), PorterDuff.Mode.SRC_IN);
        }
    }

    public static int q1ORKN(Context context) {
        if (jAM6dcNA(context)) {
            return osx7Pl0E(context, 0) == -570425344 ? Lx1jI.Theme_MediaRouter_Light : Lx1jI.Theme_MediaRouter_Light_DarkControlPanel;
        }
        return osx7Pl0E(context, 0) == -570425344 ? Lx1jI.Theme_MediaRouter_LightControlPanel : Lx1jI.Theme_MediaRouter;
    }

    public static Drawable qLLw0g(Context context) {
        return zPJpxWz(context, o27dfwyf.N1vNRFSd.mr_cast_mute_button);
    }

    public static Drawable rJCQt16(Context context) {
        return rjljd6i(context, o27dfwyf.MY3jR.mediaRouteTvIconDrawable);
    }

    public static Drawable rjljd6i(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i10});
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(typedArrayObtainStyledAttributes.getDrawable(0));
        if (jAM6dcNA(context)) {
            kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, fc6oya3h.RFQ3AA8.eLbhX59K(context, eszJ2B0a));
        }
        typedArrayObtainStyledAttributes.recycle();
        return drawableJAM6dcNA;
    }

    public static void rtsRj(Context context, Dialog dialog) {
        dialog.getWindow().getDecorView().setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, jAM6dcNA(context) ? o27dfwyf.RFQ3AA8.mr_dynamic_dialog_background_light : o27dfwyf.RFQ3AA8.mr_dynamic_dialog_background_dark));
    }

    public static void sMxPLer(Context context, MediaRouteVolumeSlider mediaRouteVolumeSlider, View view) {
        int iOsx7Pl0E = osx7Pl0E(context, 0);
        if (Color.alpha(iOsx7Pl0E) != 255) {
            iOsx7Pl0E = xg1i86h.LNd998w.qLLw0g(iOsx7Pl0E, ((Integer) view.getTag()).intValue());
        }
        mediaRouteVolumeSlider.eszJ2B0a(iOsx7Pl0E);
    }

    public static Drawable uTIfLNK0(Context context) {
        return rjljd6i(context, o27dfwyf.MY3jR.mediaRouteSpeakerIconDrawable);
    }

    public static Drawable uYRSwDm(Context context) {
        return rjljd6i(context, o27dfwyf.MY3jR.mediaRouteSpeakerGroupIconDrawable);
    }

    public static int yxejkub(Context context, int i10, int i11) {
        if (i10 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i11});
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (color != 0) {
                return color;
            }
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i11, typedValue, true);
        return typedValue.resourceId != 0 ? context.getResources().getColor(typedValue.resourceId) : typedValue.data;
    }

    public static int zDWsfFRp(Context context) {
        int iYxejkub = yxejkub(context, 0, phbrmr.MY3jR.colorPrimary);
        return xg1i86h.LNd998w.ivfTYNl(iYxejkub, yxejkub(context, 0, R.attr.colorBackground)) < 3.0d ? yxejkub(context, 0, phbrmr.MY3jR.colorAccent) : iYxejkub;
    }

    public static Drawable zPJpxWz(Context context, int i10) {
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10));
        if (jAM6dcNA(context)) {
            kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, fc6oya3h.RFQ3AA8.eLbhX59K(context, eszJ2B0a));
        }
        return drawableJAM6dcNA;
    }
}
