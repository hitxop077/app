package giabc;

import coil3.NUIvmoc;
import coil3.decode.AXWzg4r;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final ByteBuffer eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(ByteBuffer byteBuffer, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            return new LNd998w(byteBuffer, sFMiYa);
        }
    }

    public LNd998w(ByteBuffer byteBuffer, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = byteBuffer;
        this.aXYSYCVY = sFMiYa;
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        return new U080F(AXWzg4r.eszJ2B0a(ZKBAd.eLbhX59K(N1vNRFSd.eszJ2B0a(this.eszJ2B0a)), this.aXYSYCVY.dUI84(), new coil3.decode.LNd998w(this.eszJ2B0a)), null, coil3.decode.XbU7b.MEMORY);
    }
}
