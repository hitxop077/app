package p122e;

import com.google.crypto.tink.shaded.protobuf.IMpOqqn;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum AfGFIA implements IMpOqqn.MY3jR {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);

    public static final int CRUNCHY_VALUE = 4;
    public static final int LEGACY_VALUE = 2;
    public static final int RAW_VALUE = 3;
    public static final int TINK_VALUE = 1;
    public static final int UNKNOWN_PREFIX_VALUE = 0;
    private static final IMpOqqn.AAnYcst internalValueMap = new IMpOqqn.AAnYcst() { // from class: e.AfGFIA.MY3jR
    };
    private final int value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IMpOqqn.RFQ3AA8 {
        public static final IMpOqqn.RFQ3AA8 eszJ2B0a = new AAnYcst();

        @Override // com.google.crypto.tink.shaded.protobuf.IMpOqqn.RFQ3AA8
        public boolean eszJ2B0a(int i10) {
            return AfGFIA.forNumber(i10) != null;
        }
    }

    AfGFIA(int i10) {
        this.value = i10;
    }

    public static AfGFIA forNumber(int i10) {
        if (i10 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i10 == 1) {
            return TINK;
        }
        if (i10 == 2) {
            return LEGACY;
        }
        if (i10 == 3) {
            return RAW;
        }
        if (i10 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    public static IMpOqqn.AAnYcst internalGetValueMap() {
        return internalValueMap;
    }

    public static IMpOqqn.RFQ3AA8 internalGetVerifier() {
        return AAnYcst.eszJ2B0a;
    }

    @Deprecated
    public static AfGFIA valueOf(int i10) {
        return forNumber(i10);
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException(LwAUqfUpxBRxY.FbHSJKVgBVT);
    }
}
