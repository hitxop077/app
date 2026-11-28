package p564sf;

import C6.AAnYcst;
import Je.XbU7b;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements Cf.MY3jR {
    public static final int aXYSYCVY = AAnYcst.eLbhX59K;
    public final AAnYcst eszJ2B0a;

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = XbU7b.eszJ2B0a.eszJ2B0a(context);
    }

    @Override // Cf.MY3jR
    public String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.bsO5Vo(key, str, false);
    }

    @Override // Cf.MY3jR
    public void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a.wtGiK9b(key, value, false);
    }
}
