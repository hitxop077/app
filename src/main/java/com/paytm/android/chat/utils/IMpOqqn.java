package com.paytm.android.chat.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class IMpOqqn {
    public static void aXYSYCVY(Context context, String str, ImageView imageView, Boolean bool) {
        eLbhX59K(context, str, imageView, bool);
    }

    public static void eLbhX59K(Context context, String str, ImageView imageView, Boolean bool) {
        if (context == null) {
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        try {
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def);
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = Lx1jI.aXYSYCVY(context, false, bool.booleanValue()).pIeOLUO0(str);
            if (drawableOsx7Pl0E != null) {
                c1237MY3jRPIeOLUO0.aB0u11(drawableOsx7Pl0E).zPJpxWz(drawableOsx7Pl0E);
            }
            c1237MY3jRPIeOLUO0.oZ7qYn().ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).oFBLnx7(imageView);
        } catch (Exception unused) {
        }
    }

    public static void eszJ2B0a(Context context, String str, ImageView imageView) {
        eLbhX59K(context, str, imageView, Boolean.FALSE);
    }

    public static void zDWsfFRp(Context context, String str, ImageView imageView, Drawable drawable) {
        if (context == null) {
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = Lx1jI.eszJ2B0a(context, false).pIeOLUO0(str);
            if (drawable != null) {
                c1237MY3jRPIeOLUO0.aB0u11(drawable);
            }
            c1237MY3jRPIeOLUO0.pv6OM(300, 300).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(imageView);
        } catch (Exception unused) {
        }
    }
}
