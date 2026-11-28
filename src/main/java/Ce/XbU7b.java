package Ce;

import X9.JQAVH;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;

    public XbU7b(JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static N1vNRFSd eLbhX59K(Map map) {
        return new N1vNRFSd(map);
    }

    public static XbU7b eszJ2B0a(JQAVH jqavh) {
        return new XbU7b(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd get() {
        return eLbhX59K((Map) this.aXYSYCVY.get());
    }
}
