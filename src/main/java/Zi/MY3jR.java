package Zi;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public Bundle eszJ2B0a;

    public MY3jR(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.eszJ2B0a = bundle;
    }

    public final boolean aXYSYCVY(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.getBoolean(key);
    }

    public final Integer dUI84(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.eszJ2B0a.containsKey(key)) {
            return Integer.valueOf(this.eszJ2B0a.getInt(key));
        }
        return null;
    }

    public final boolean eLbhX59K(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.containsKey(key) ? this.eszJ2B0a.getBoolean(key) : z10;
    }

    public final boolean eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.containsKey(key);
    }

    public final Bundle ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String oZ7qYn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.getString(key, null);
    }

    public final int osx7Pl0E(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.getInt(key, i10);
    }

    public final String rjljd6i(String key, String fallBack) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fallBack, "fallBack");
        String string = this.eszJ2B0a.getString(key, fallBack);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final Bundle zDWsfFRp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.getBundle(key);
    }

    public void zPJpxWz(Bundle newBundle) {
        Intrinsics.checkNotNullParameter(newBundle, "newBundle");
        this.eszJ2B0a.putAll(newBundle);
    }
}
