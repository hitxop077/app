package p269io.netty.util.internal.logging;

import ku.N1vNRFSd;
import ku.RFQ3AA8;
import org.slf4j.helpers.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SFMiYa extends N1vNRFSd {
    public static final N1vNRFSd aXYSYCVY = new SFMiYa();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final N1vNRFSd eszJ2B0a = new SFMiYa(true);
    }

    public SFMiYa() {
    }

    public static LNd998w qLLw0g(RFQ3AA8 rfq3aa8) {
        return new VVpVRy(rfq3aa8);
    }

    public static N1vNRFSd zPJpxWz() {
        return MY3jR.eszJ2B0a;
    }

    @Override // p269io.netty.util.internal.logging.N1vNRFSd
    public LNd998w ivfTYNl(String str) {
        return qLLw0g(N1vNRFSd.q1ORKN(str));
    }

    public SFMiYa(boolean z10) {
        if (N1vNRFSd.zPJpxWz() instanceof W7Cnq5) {
            throw new NoClassDefFoundError("NOPLoggerFactory not supported");
        }
    }
}
