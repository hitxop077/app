package p122e;

import com.google.crypto.tink.shaded.protobuf.AL02fFI;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import com.google.crypto.tink.shaded.protobuf.LksRT6;
import com.google.crypto.tink.shaded.protobuf.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends LksRT6 implements YcaGN {
    private static final VVpVRy DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    private static volatile AL02fFI PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private int version_;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends LksRT6.MY3jR implements YcaGN {
        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }

        public AAnYcst c1pvtY(int i10) {
            jAM6dcNA();
            ((VVpVRy) this.vo5p9AUA).fIz14cTt(i10);
            return this;
        }

        public AAnYcst() {
            super(VVpVRy.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LksRT6.LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[LksRT6.LNd998w.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[LksRT6.LNd998w.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        VVpVRy vVpVRy = new VVpVRy();
        DEFAULT_INSTANCE = vVpVRy;
        LksRT6.ceTXybVl(VVpVRy.class, vVpVRy);
    }

    public static VVpVRy aNB31q(HicDZW hicDZW, Gyx10a gyx10a) {
        return (VVpVRy) LksRT6.jdF33N(DEFAULT_INSTANCE, hicDZW, gyx10a);
    }

    public static AAnYcst ydGaB1bU() {
        return (AAnYcst) DEFAULT_INSTANCE.mTWLV();
    }

    public final void fIz14cTt(int i10) {
        this.keySize_ = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LksRT6
    public final Object rtsRj(LksRT6.LNd998w lNd998w, Object obj, Object obj2) {
        AL02fFI aAnYcst;
        MY3jR mY3jR = null;
        switch (MY3jR.eszJ2B0a[lNd998w.ordinal()]) {
            case 1:
                return new VVpVRy();
            case 2:
                return new AAnYcst(mY3jR);
            case 3:
                return LksRT6.wtGiK9b(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"keySize_", "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                AL02fFI aL02fFI = PARSER;
                if (aL02fFI != null) {
                    return aL02fFI;
                }
                synchronized (VVpVRy.class) {
                    try {
                        aAnYcst = PARSER;
                        if (aAnYcst == null) {
                            aAnYcst = new LksRT6.AAnYcst(DEFAULT_INSTANCE);
                            PARSER = aAnYcst;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return aAnYcst;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public int sgXstV() {
        return this.keySize_;
    }
}
