package Sm;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GU39Hcg {
    public static final boolean aXYSYCVY(Context context, String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return context != null && fc6oya3h.RFQ3AA8.eszJ2B0a(context, permission) == 0;
    }

    public static final boolean eszJ2B0a(Context context) {
        if (context == null) {
            return false;
        }
        return aXYSYCVY(context, "android.permission.CAMERA");
    }
}
