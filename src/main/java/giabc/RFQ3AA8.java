package giabc;

import coil3.NUIvmoc;
import coil3.decode.AXWzg4r;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final byte[] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(byte[] bArr, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            return new RFQ3AA8(bArr, sFMiYa);
        }
    }

    public RFQ3AA8(byte[] bArr, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        n1vNRFSd.pGHyP(this.eszJ2B0a);
        return new U080F(AXWzg4r.eLbhX59K(n1vNRFSd, this.aXYSYCVY.dUI84(), null, 4, null), null, coil3.decode.XbU7b.MEMORY);
    }
}
