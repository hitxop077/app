package giabc;

import coil3.EY5bX;
import coil3.NUIvmoc;
import coil3.decode.AXWzg4r;
import coil3.util.JmXmcSi;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p090cr.UjGBKKw;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final EY5bX eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        private final boolean eLbhX59K(EY5bX eY5bX) {
            return Intrinsics.areEqual(eY5bX.eLbhX59K(), "jar:file");
        }

        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            if (eLbhX59K(eY5bX)) {
                return new VVpVRy(eY5bX, sFMiYa);
            }
            return null;
        }
    }

    public VVpVRy(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        String strAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        if (strAXYSYCVY == null) {
            strAXYSYCVY = "";
        }
        String str = strAXYSYCVY;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '!', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalStateException(("Invalid jar:file URI: " + this.eszJ2B0a).toString());
        }
        UjGBKKw.MY3jR mY3jR = UjGBKKw.vo5p9AUA;
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        UjGBKKw ujGBKKwIvfTYNl = UjGBKKw.MY3jR.ivfTYNl(mY3jR, strSubstring, false, 1, null);
        String strSubstring2 = str.substring(iIndexOf$default + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        UjGBKKw ujGBKKwIvfTYNl2 = UjGBKKw.MY3jR.ivfTYNl(mY3jR, strSubstring2, false, 1, null);
        return new U080F(AXWzg4r.zDWsfFRp(ujGBKKwIvfTYNl2, ZKBAd.zDWsfFRp(this.aXYSYCVY.dUI84(), ujGBKKwIvfTYNl), null, null, null, 28, null), JmXmcSi.eszJ2B0a.eszJ2B0a(coil3.util.JQAVH.zDWsfFRp(ujGBKKwIvfTYNl2)), coil3.decode.XbU7b.DISK);
    }
}
