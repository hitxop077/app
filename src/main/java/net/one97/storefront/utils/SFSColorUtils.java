package net.one97.storefront.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFSColorUtils {
    private SFSColorUtils() {
    }

    public static int getParsedColor(String str, Context context) {
        return getParsedColor(str, context, R.color.sf_white);
    }

    public static int getParsedColor(String str, Context context, int i10) {
        if (str != null) {
            try {
                try {
                    if (str.length() > 0) {
                        return Color.parseColor(str);
                    }
                } catch (Resources.NotFoundException unused) {
                    return context.getResources().getColor(R.color.sf_white);
                }
            } catch (Exception unused2) {
                return context.getResources().getColor(i10);
            }
        }
        return context.getResources().getColor(i10);
    }

    public static int getParsedColor(String str, Context context, int i10, boolean z10) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return Color.parseColor(str);
                }
            } catch (Exception unused) {
                if (z10) {
                    return i10;
                }
                try {
                    return context.getResources().getColor(i10);
                } catch (Resources.NotFoundException unused2) {
                    return context.getResources().getColor(R.color.sf_white);
                }
            }
        }
        return z10 ? i10 : context.getResources().getColor(i10);
    }
}
