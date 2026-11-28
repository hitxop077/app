package zo31g;

import com.google.android.exoplayer2.metadata.Metadata;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd implements MY3jR {
    public abstract Metadata aXYSYCVY(RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer);

    @Override // zo31g.MY3jR
    public final Metadata eszJ2B0a(RFQ3AA8 rfq3aa8) {
        ByteBuffer byteBuffer = (ByteBuffer) t3jmd7k.MY3jR.ivfTYNl(rfq3aa8.gmzPK);
        t3jmd7k.MY3jR.eszJ2B0a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (rfq3aa8.uYRSwDm()) {
            return null;
        }
        return aXYSYCVY(rfq3aa8, byteBuffer);
    }
}
