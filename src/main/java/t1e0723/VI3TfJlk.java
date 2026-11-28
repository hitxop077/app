package t1e0723;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.auth.api.credentials.HintRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VI3TfJlk {
    public static PendingIntent eszJ2B0a(Context context, s0nd2hm0.MY3jR.C2228MY3jR c2228MY3jR, HintRequest hintRequest, String str) {
        f5zilcb.VVpVRy.uYRSwDm(context, "context must not be null");
        f5zilcb.VVpVRy.uYRSwDm(hintRequest, "request must not be null");
        Intent intentPutExtra = new Intent("com.google.android.gms.auth.api.credentials.PICKER").setPackage("com.google.android.gms").putExtra("claimedCallingPackage", (String) null).putExtra("logSessionId", TextUtils.isEmpty(str) ? Bv3FS.eszJ2B0a() : (String) f5zilcb.VVpVRy.uTIfLNK0(str));
        yp21t1.RFQ3AA8.zDWsfFRp(hintRequest, intentPutExtra, "com.google.android.gms.credentials.HintRequest");
        return PendingIntent.getActivity(context, 2000, intentPutExtra, VVpVRy.eszJ2B0a | 134217728);
    }
}
