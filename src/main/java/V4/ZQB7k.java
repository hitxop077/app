package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZQB7k implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "KsuUnameSpoof";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        String str = "";
        ujGBKKw.getClass();
        String string = StringsKt.trim((CharSequence) UjGBKKw.rjljd6i("/proc/version")).toString();
        if (string.length() == 0) {
            return Boxing.boxBoolean(false);
        }
        Intrinsics.checkNotNullParameter("os.version", "key");
        try {
            String property = System.getProperty("os.version");
            if (property != null) {
                str = property;
            }
        } catch (Throwable unused) {
        }
        String string2 = StringsKt.trim((CharSequence) str).toString();
        if (string2.length() == 0) {
            return Boxing.boxBoolean(false);
        }
        if (StringsKt.contains((CharSequence) string, (CharSequence) string2, true)) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("KsuUnameSpoof", "version_mismatch", "/proc/version");
        return Boxing.boxBoolean(true);
    }
}
