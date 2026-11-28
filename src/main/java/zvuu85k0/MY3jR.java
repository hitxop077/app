package zvuu85k0;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;
import t3jmd7k.ZKBAd;
import zo31g.N1vNRFSd;
import zo31g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends N1vNRFSd {
    @Override // zo31g.N1vNRFSd
    public Metadata aXYSYCVY(RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer) {
        return new Metadata(eLbhX59K(new ZKBAd(byteBuffer.array(), byteBuffer.limit())));
    }

    public EventMessage eLbhX59K(ZKBAd zKBAd) {
        return new EventMessage((String) t3jmd7k.MY3jR.ivfTYNl(zKBAd.c1pvtY()), (String) t3jmd7k.MY3jR.ivfTYNl(zKBAd.c1pvtY()), zKBAd.sMxPLer(), zKBAd.sMxPLer(), Arrays.copyOfRange(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl(), zKBAd.osx7Pl0E()));
    }
}
