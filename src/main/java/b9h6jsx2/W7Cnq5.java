package b9h6jsx2;

import p122e.AfGFIA;
import p122e.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public final IMpOqqn eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[AAnYcst.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[AAnYcst.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[AAnYcst.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[AAnYcst.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[AfGFIA.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[AfGFIA.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[AfGFIA.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[AfGFIA.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[AfGFIA.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public W7Cnq5(IMpOqqn iMpOqqn) {
        this.eszJ2B0a = iMpOqqn;
    }

    public static AfGFIA eLbhX59K(AAnYcst aAnYcst) {
        int i10 = MY3jR.aXYSYCVY[aAnYcst.ordinal()];
        if (i10 == 1) {
            return AfGFIA.TINK;
        }
        if (i10 == 2) {
            return AfGFIA.LEGACY;
        }
        if (i10 == 3) {
            return AfGFIA.RAW;
        }
        if (i10 == 4) {
            return AfGFIA.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    public static W7Cnq5 eszJ2B0a(String str, byte[] bArr, AAnYcst aAnYcst) {
        return new W7Cnq5((IMpOqqn) IMpOqqn.rrOpSI().eImdmIyv(str).mK94T(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(bArr)).c1pvtY(eLbhX59K(aAnYcst)).uYRSwDm());
    }

    public IMpOqqn aXYSYCVY() {
        return this.eszJ2B0a;
    }
}
