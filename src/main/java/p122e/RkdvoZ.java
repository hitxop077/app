package p122e;

import com.google.crypto.tink.shaded.protobuf.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum RkdvoZ implements IMpOqqn.MY3jR {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    private static final IMpOqqn.AAnYcst internalValueMap = new IMpOqqn.AAnYcst() { // from class: e.RkdvoZ.MY3jR
    };
    private final int value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements IMpOqqn.RFQ3AA8 {
        public static final IMpOqqn.RFQ3AA8 eszJ2B0a = new AAnYcst();

        @Override // com.google.crypto.tink.shaded.protobuf.IMpOqqn.RFQ3AA8
        public boolean eszJ2B0a(int i10) {
            return RkdvoZ.forNumber(i10) != null;
        }
    }

    RkdvoZ(int i10) {
        this.value = i10;
    }

    public static RkdvoZ forNumber(int i10) {
        if (i10 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i10 == 1) {
            return ENABLED;
        }
        if (i10 == 2) {
            return DISABLED;
        }
        if (i10 != 3) {
            return null;
        }
        return DESTROYED;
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
    public static RkdvoZ valueOf(int i10) {
        return forNumber(i10);
    }
}
