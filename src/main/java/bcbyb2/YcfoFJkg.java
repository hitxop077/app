package bcbyb2;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class YcfoFJkg {
    public final String aXYSYCVY;
    public final Resources eszJ2B0a;

    public YcfoFJkg(Context context, String str) {
        f5zilcb.VVpVRy.uTIfLNK0(context);
        this.eszJ2B0a = context.getResources();
        if (TextUtils.isEmpty(str)) {
            this.aXYSYCVY = eszJ2B0a(context);
        } else {
            this.aXYSYCVY = str;
        }
    }

    public static String eszJ2B0a(Context context) {
        try {
            return context.getResources().getResourcePackageName(uchv3v.VVpVRy.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public final String aXYSYCVY(String str) {
        int identifier = this.eszJ2B0a.getIdentifier(str, "string", this.aXYSYCVY);
        if (identifier == 0) {
            return null;
        }
        try {
            return this.eszJ2B0a.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}
