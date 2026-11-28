package giabc;

import coil3.EY5bX;
import coil3.NUIvmoc;
import coil3.Qq2TyU2J;
import coil3.decode.AXWzg4r;
import coil3.util.GMtmhHQ;
import coil3.util.JmXmcSi;
import kotlin.coroutines.Continuation;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final EY5bX eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            if (GMtmhHQ.uTIfLNK0(eY5bX)) {
                return new Lx1jI(eY5bX, sFMiYa);
            }
            return null;
        }
    }

    public Lx1jI(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        UjGBKKw.MY3jR mY3jR = UjGBKKw.vo5p9AUA;
        String strZDWsfFRp = Qq2TyU2J.zDWsfFRp(this.eszJ2B0a);
        if (strZDWsfFRp == null) {
            throw new IllegalStateException("filePath == null");
        }
        UjGBKKw ujGBKKwIvfTYNl = UjGBKKw.MY3jR.ivfTYNl(mY3jR, strZDWsfFRp, false, 1, null);
        return new U080F(AXWzg4r.zDWsfFRp(ujGBKKwIvfTYNl, this.aXYSYCVY.dUI84(), null, null, null, 28, null), JmXmcSi.eszJ2B0a.eszJ2B0a(coil3.util.JQAVH.zDWsfFRp(ujGBKKwIvfTYNl)), coil3.decode.XbU7b.DISK);
    }
}
