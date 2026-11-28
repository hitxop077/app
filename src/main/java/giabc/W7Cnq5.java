package giabc;

import coil3.EY5bX;
import coil3.NUIvmoc;
import coil3.decode.AXWzg4r;
import kotlin.coroutines.Continuation;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements JQAVH {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final aa9a0.SFMiYa aXYSYCVY;
    public final EY5bX eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            if (Intrinsics.areEqual(eY5bX.eLbhX59K(), "data")) {
                return new W7Cnq5(eY5bX, sFMiYa);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public W7Cnq5(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.eszJ2B0a.toString(), ";base64,", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalStateException(("invalid data uri: " + this.eszJ2B0a).toString());
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) this.eszJ2B0a.toString(), ':', 0, false, 6, (Object) null);
        if (iIndexOf$default2 == -1) {
            throw new IllegalStateException(("invalid data uri: " + this.eszJ2B0a).toString());
        }
        String strSubstring = this.eszJ2B0a.toString().substring(iIndexOf$default2 + 1, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bArrDecode$default = Base64.decode$default(Base64.INSTANCE, this.eszJ2B0a.toString(), iIndexOf$default + 8, 0, 4, (Object) null);
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        n1vNRFSd.pGHyP(bArrDecode$default);
        return new U080F(AXWzg4r.eLbhX59K(n1vNRFSd, this.aXYSYCVY.dUI84(), null, 4, null), strSubstring, coil3.decode.XbU7b.MEMORY);
    }
}
