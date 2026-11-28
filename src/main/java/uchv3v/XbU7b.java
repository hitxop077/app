package uchv3v;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public static final int eszJ2B0a = JQAVH.eszJ2B0a;
    public static final XbU7b aXYSYCVY = new XbU7b();

    public static XbU7b oZ7qYn() {
        return aXYSYCVY;
    }

    public int aXYSYCVY(Context context) {
        return JQAVH.eLbhX59K(context);
    }

    public String dUI84(int i10) {
        return JQAVH.zDWsfFRp(i10);
    }

    public Intent eLbhX59K(int i10) {
        return zDWsfFRp(null, i10, null);
    }

    public void eszJ2B0a(Context context) {
        JQAVH.eszJ2B0a(context);
    }

    public PendingIntent ivfTYNl(Context context, int i10, int i11) {
        return osx7Pl0E(context, i10, i11, null);
    }

    public PendingIntent osx7Pl0E(Context context, int i10, int i11, String str) {
        Intent intentZDWsfFRp = zDWsfFRp(context, i10, str);
        if (intentZDWsfFRp == null) {
            return null;
        }
        return ypmo8tp.LksRT6.aXYSYCVY(context, i11, intentZDWsfFRp, 134217728, false);
    }

    public boolean q1ORKN(Context context, String str) {
        return JQAVH.uTIfLNK0(context, str);
    }

    public boolean qLLw0g(Context context, int i10) {
        return JQAVH.rjljd6i(context, i10);
    }

    public int rjljd6i(Context context) {
        return zPJpxWz(context, eszJ2B0a);
    }

    public boolean uTIfLNK0(int i10) {
        return JQAVH.qLLw0g(i10);
    }

    public void uYRSwDm(Context context, int i10) {
        JQAVH.aXYSYCVY(context, i10);
    }

    public Intent zDWsfFRp(Context context, int i10, String str) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts(p497q7.SFMiYa.KEY_PACKAGE, "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && an89d.JQAVH.zDWsfFRp(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("gcore_");
        sb2.append(eszJ2B0a);
        sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        if (context != null) {
            try {
                sb2.append(d3ujkzn.LNd998w.eszJ2B0a(context).ivfTYNl(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage(SFConstants.COM_ANDROID_VENDING);
        intent3.addFlags(524288);
        return intent3;
    }

    public int zPJpxWz(Context context, int i10) {
        int iOZ7qYn = JQAVH.oZ7qYn(context, i10);
        if (JQAVH.rjljd6i(context, iOZ7qYn)) {
            return 18;
        }
        return iOZ7qYn;
    }
}
