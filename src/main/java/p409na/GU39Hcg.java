package p409na;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p680wa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {
    public static final W7Cnq5 aXYSYCVY(W7Cnq5 w7Cnq5, Charset charset) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return w7Cnq5.oZ7qYn("charset", MY3jR.dUI84(charset));
    }

    public static final Charset eszJ2B0a(VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(vVpVRy, "<this>");
        String strELbhX59K = vVpVRy.eLbhX59K("charset");
        if (strELbhX59K == null) {
            return null;
        }
        try {
            return MY3jR.ivfTYNl(Charsets.INSTANCE, strELbhX59K);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
