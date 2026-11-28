package coil.fetch;

import coil.decode.Gyx10a;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements HicDZW {
    public final azd8af.Lx1jI aXYSYCVY;
    public final ByteBuffer eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW.MY3jR {
        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(ByteBuffer byteBuffer, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            return new RFQ3AA8(byteBuffer, lx1jI);
        }
    }

    public RFQ3AA8(ByteBuffer byteBuffer, azd8af.Lx1jI lx1jI) {
        this.eszJ2B0a = byteBuffer;
        this.aXYSYCVY = lx1jI;
    }

    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        try {
            p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
            n1vNRFSd.write(this.eszJ2B0a);
            return new VVpVRy(Gyx10a.eszJ2B0a(n1vNRFSd, this.aXYSYCVY.dUI84()), null, coil.decode.XbU7b.MEMORY);
        } finally {
            this.eszJ2B0a.position(0);
        }
    }
}
