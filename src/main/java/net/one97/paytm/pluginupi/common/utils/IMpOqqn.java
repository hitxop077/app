package net.one97.paytm.pluginupi.common.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class IMpOqqn {
    public static Lc.XbU7b aXYSYCVY;
    public static boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onDialogDismissed();
    }

    public static /* synthetic */ void dUI84(View view) {
        Lc.XbU7b xbU7b = aXYSYCVY;
        if (xbU7b != null) {
            xbU7b.cancel();
        }
        eszJ2B0a = false;
    }

    public static /* synthetic */ void eLbhX59K(Lc.XbU7b xbU7b, MY3jR mY3jR, View view) {
        xbU7b.cancel();
        eszJ2B0a = false;
        if (mY3jR != null) {
            mY3jR.onDialogDismissed();
        }
    }

    public static /* synthetic */ void eszJ2B0a(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.cancel();
        eszJ2B0a = false;
    }

    public static WindowManager.LayoutParams oZ7qYn(Dialog dialog) {
        WindowManager.LayoutParams layoutParams = null;
        try {
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            try {
                layoutParams2.copyFrom(dialog.getWindow().getAttributes());
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                return layoutParams2;
            } catch (Exception e10) {
                e = e10;
                layoutParams = layoutParams2;
                ZKBAd.zDWsfFRp(e);
                return layoutParams;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static /* synthetic */ void osx7Pl0E(MY3jR mY3jR, DialogInterface dialogInterface) {
        if (mY3jR != null) {
            mY3jR.onDialogDismissed();
        }
        Lc.XbU7b xbU7b = aXYSYCVY;
        if (xbU7b != null) {
            xbU7b.cancel();
        }
        eszJ2B0a = false;
    }

    public static void q1ORKN(Context context, String str, String str2, boolean z10, boolean z11) {
        if (!(context instanceof Activity) || eszJ2B0a || context == null) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing()) {
            return;
        }
        final Lc.XbU7b xbU7b = new Lc.XbU7b(context);
        xbU7b.zDWsfFRp(z11);
        xbU7b.setTitle(str);
        xbU7b.eLbhX59K(str2);
        xbU7b.setCancelable(z10);
        xbU7b.setOwnerActivity(activity);
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(xbU7b);
        xbU7b.aXYSYCVY(-3, context.getString(p363lp.GU39Hcg.f3856ok), new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.common.utils.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IMpOqqn.zDWsfFRp(xbU7b, view);
            }
        });
        xbU7b.show();
        if (layoutParamsOZ7qYn != null && xbU7b.getWindow() != null) {
            xbU7b.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
        xbU7b.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.pluginupi.common.utils.JmXmcSi
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                IMpOqqn.eszJ2B0a = false;
            }
        });
    }

    public static void qLLw0g(Context context, String str, String str2, boolean z10, String str3, final MY3jR mY3jR) {
        if ((context instanceof Activity) && context != null) {
            Activity activity = (Activity) context;
            if (activity.isFinishing()) {
                return;
            }
            Lc.XbU7b xbU7b = aXYSYCVY;
            if (xbU7b != null && xbU7b.isShowing()) {
                try {
                    aXYSYCVY.dismiss();
                } catch (Exception unused) {
                } finally {
                    aXYSYCVY = null;
                }
            }
            Lc.XbU7b xbU7b2 = new Lc.XbU7b(context);
            aXYSYCVY = xbU7b2;
            xbU7b2.setTitle(str);
            aXYSYCVY.eLbhX59K(str2);
            aXYSYCVY.setCancelable(z10);
            aXYSYCVY.setOwnerActivity(activity);
            WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(aXYSYCVY);
            aXYSYCVY.aXYSYCVY(-3, str3, new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.common.utils.Jg4Z0Io9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IMpOqqn.dUI84(view);
                }
            });
            if (context != null && !activity.isFinishing()) {
                aXYSYCVY.show();
            }
            aXYSYCVY.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.pluginupi.common.utils.XR9Xco
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    IMpOqqn.osx7Pl0E(mY3jR, dialogInterface);
                }
            });
            if (layoutParamsOZ7qYn != null) {
                aXYSYCVY.getWindow().setAttributes(layoutParamsOZ7qYn);
            }
        }
    }

    public static void rjljd6i(Context context, String str, String str2) {
        zPJpxWz(context, str, str2, false);
    }

    public static void uTIfLNK0(Context context, String str, final MY3jR mY3jR) {
        if ((context instanceof Activity) && context != null) {
            Activity activity = (Activity) context;
            if (activity.isFinishing()) {
                return;
            }
            final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(context);
            jmXmcSi.setTitle(p497q7.SFMiYa.UTILITY_HIDE_TITLE);
            jmXmcSi.zDWsfFRp(str);
            jmXmcSi.ivfTYNl(18);
            jmXmcSi.setOwnerActivity(activity);
            WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(jmXmcSi);
            jmXmcSi.eLbhX59K(-3, context.getString(p363lp.GU39Hcg.ok_text), new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.common.utils.LksRT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    IMpOqqn.eszJ2B0a(jmXmcSi, view);
                }
            });
            jmXmcSi.show();
            jmXmcSi.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.pluginupi.common.utils.RkdvoZ
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    mY3jR.onDialogDismissed();
                }
            });
            if (layoutParamsOZ7qYn != null) {
                jmXmcSi.getWindow().setAttributes(layoutParamsOZ7qYn);
            }
        }
    }

    public static void uYRSwDm(Context context, String str, String str2, final MY3jR mY3jR) {
        if (eszJ2B0a || context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        final Lc.XbU7b xbU7b = new Lc.XbU7b(context);
        if (str != null) {
            xbU7b.setTitle(str);
        }
        if (str2 != null) {
            xbU7b.eLbhX59K(str2);
        }
        xbU7b.setCancelable(false);
        WindowManager.LayoutParams layoutParamsOZ7qYn = oZ7qYn(xbU7b);
        xbU7b.aXYSYCVY(-3, context.getString(p363lp.GU39Hcg.f3856ok), new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.common.utils.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IMpOqqn.eLbhX59K(xbU7b, mY3jR, view);
            }
        });
        xbU7b.show();
        if (layoutParamsOZ7qYn != null) {
            xbU7b.getWindow().setAttributes(layoutParamsOZ7qYn);
        }
        eszJ2B0a = true;
    }

    public static /* synthetic */ void zDWsfFRp(Lc.XbU7b xbU7b, View view) {
        xbU7b.cancel();
        eszJ2B0a = false;
    }

    public static void zPJpxWz(Context context, String str, String str2, boolean z10) {
        q1ORKN(context, str, str2, z10, false);
    }
}
