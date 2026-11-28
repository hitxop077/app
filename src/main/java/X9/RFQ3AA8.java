package X9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public JQAVH aXYSYCVY;

    public static void aXYSYCVY(RFQ3AA8 rfq3aa8, JQAVH jqavh) {
        HicDZW.aXYSYCVY(jqavh);
        if (rfq3aa8.aXYSYCVY != null) {
            throw new IllegalStateException();
        }
        rfq3aa8.aXYSYCVY = jqavh;
    }

    public static void eszJ2B0a(JQAVH jqavh, JQAVH jqavh2) {
        aXYSYCVY((RFQ3AA8) jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    public Object get() {
        JQAVH jqavh = this.aXYSYCVY;
        if (jqavh != null) {
            return jqavh.get();
        }
        throw new IllegalStateException();
    }
}
