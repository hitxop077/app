package b9h6jsx2;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p122e.AfGFIA;
import p122e.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static final byte[] eszJ2B0a = new byte[0];

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AfGFIA.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AfGFIA.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[AfGFIA.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[AfGFIA.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[AfGFIA.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static byte[] eszJ2B0a(AliKj1I.RFQ3AA8 rfq3aa8) throws GeneralSecurityException {
        int i10 = MY3jR.eszJ2B0a[rfq3aa8.m7KrVcu().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return ByteBuffer.allocate(5).put((byte) 0).putInt(rfq3aa8.sVizei()).array();
        }
        if (i10 == 3) {
            return ByteBuffer.allocate(5).put((byte) 1).putInt(rfq3aa8.sVizei()).array();
        }
        if (i10 == 4) {
            return eszJ2B0a;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
