package p122e;

import com.google.crypto.tink.shaded.protobuf.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum JmXmcSi implements IMpOqqn.MY3jR {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    UNRECOGNIZED(-1);

    public static final int SHA1_VALUE = 1;
    public static final int SHA256_VALUE = 3;
    public static final int SHA384_VALUE = 2;
    public static final int SHA512_VALUE = 4;
    public static final int UNKNOWN_HASH_VALUE = 0;
    private static final IMpOqqn.AAnYcst internalValueMap = new IMpOqqn.AAnYcst() { // from class: e.JmXmcSi.MY3jR
    };
    private final int value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IMpOqqn.RFQ3AA8 {
        public static final IMpOqqn.RFQ3AA8 eszJ2B0a = new AAnYcst();

        @Override // com.google.crypto.tink.shaded.protobuf.IMpOqqn.RFQ3AA8
        public boolean eszJ2B0a(int i10) {
            return JmXmcSi.forNumber(i10) != null;
        }
    }

    JmXmcSi(int i10) {
        this.value = i10;
    }

    public static JmXmcSi forNumber(int i10) {
        if (i10 == 0) {
            return UNKNOWN_HASH;
        }
        if (i10 == 1) {
            return SHA1;
        }
        if (i10 == 2) {
            return SHA384;
        }
        if (i10 == 3) {
            return SHA256;
        }
        if (i10 != 4) {
            return null;
        }
        return SHA512;
    }

    public static IMpOqqn.AAnYcst internalGetValueMap() {
        return internalValueMap;
    }

    public static IMpOqqn.RFQ3AA8 internalGetVerifier() {
        return AAnYcst.eszJ2B0a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static JmXmcSi valueOf(int i10) {
        return forNumber(i10);
    }
}
