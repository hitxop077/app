package p307k0;

import com.google.protobuf.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum Bv3FS implements RkdvoZ.MY3jR {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final RkdvoZ.AAnYcst internalValueMap = new RkdvoZ.AAnYcst() { // from class: k0.Bv3FS.MY3jR
    };
    private final int value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RkdvoZ.RFQ3AA8 {
        public static final RkdvoZ.RFQ3AA8 eszJ2B0a = new AAnYcst();

        @Override // com.google.protobuf.RkdvoZ.RFQ3AA8
        public boolean eszJ2B0a(int i10) {
            return Bv3FS.forNumber(i10) != null;
        }
    }

    Bv3FS(int i10) {
        this.value = i10;
    }

    public static Bv3FS forNumber(int i10) {
        if (i10 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i10 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static RkdvoZ.AAnYcst internalGetValueMap() {
        return internalValueMap;
    }

    public static RkdvoZ.RFQ3AA8 internalGetVerifier() {
        return AAnYcst.eszJ2B0a;
    }

    @Override // com.google.protobuf.RkdvoZ.MY3jR
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static Bv3FS valueOf(int i10) {
        return forNumber(i10);
    }
}
