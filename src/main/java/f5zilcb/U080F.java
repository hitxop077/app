package f5zilcb;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F {
    public final String aXYSYCVY;
    public final Resources eszJ2B0a;

    public U080F(Context context) {
        VVpVRy.uTIfLNK0(context);
        Resources resources = context.getResources();
        this.eszJ2B0a = resources;
        this.aXYSYCVY = resources.getResourcePackageName(uchv3v.VVpVRy.common_google_play_services_unknown_issue);
    }

    public String eszJ2B0a(String str) {
        String str2 = this.aXYSYCVY;
        Resources resources = this.eszJ2B0a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
