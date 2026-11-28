package p709xa;

import java.nio.charset.Charset;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p591tb.Gyx10a;
import p591tb.O5Z56VT6;
import p680wa.AAnYcst;
import p680wa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static /* synthetic */ String aXYSYCVY(Gyx10a gyx10a, Charset charset, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        if ((i11 & 2) != 0) {
            i10 = IntCompanionObject.MAX_VALUE;
        }
        return eszJ2B0a(gyx10a, charset, i10);
    }

    public static final byte[] eLbhX59K(String str, Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return Intrinsics.areEqual(charset, Charsets.UTF_8) ? StringsKt.encodeToByteArray$default(str, 0, 0, true, 3, null) : MY3jR.eLbhX59K(charset.newEncoder(), str, 0, str.length());
    }

    public static final String eszJ2B0a(Gyx10a gyx10a, Charset charset, int i10) {
        Intrinsics.checkNotNullParameter(gyx10a, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            return i10 == Integer.MAX_VALUE ? O5Z56VT6.eLbhX59K(gyx10a) : O5Z56VT6.zDWsfFRp(gyx10a, Math.min(gyx10a.zDWsfFRp().rjljd6i(), i10));
        }
        return AAnYcst.eszJ2B0a(charset.newDecoder(), gyx10a, i10);
    }

    public static /* synthetic */ byte[] zDWsfFRp(String str, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return eLbhX59K(str, charset);
    }
}
