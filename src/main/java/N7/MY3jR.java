package N7;

import android.content.Context;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean eszJ2B0a(Context context, String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (context == null) {
            return true;
        }
        for (String str : permissions) {
            if (RFQ3AA8.eszJ2B0a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }
}
