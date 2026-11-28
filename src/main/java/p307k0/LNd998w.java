package p307k0;

import com.google.protobuf.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum LNd998w implements RkdvoZ.MY3jR {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);

    public static final int APPLICATION_PROCESS_STATE_UNKNOWN_VALUE = 0;
    public static final int BACKGROUND_VALUE = 2;
    public static final int FOREGROUND_BACKGROUND_VALUE = 3;
    public static final int FOREGROUND_VALUE = 1;
    private static final RkdvoZ.AAnYcst internalValueMap = new RkdvoZ.AAnYcst() { // from class: k0.LNd998w.MY3jR
    };
    private final int value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RkdvoZ.RFQ3AA8 {
        public static final RkdvoZ.RFQ3AA8 eszJ2B0a = new AAnYcst();

        @Override // com.google.protobuf.RkdvoZ.RFQ3AA8
        public boolean eszJ2B0a(int i10) {
            return LNd998w.forNumber(i10) != null;
        }
    }

    LNd998w(int i10) {
        this.value = i10;
    }

    public static LNd998w forNumber(int i10) {
        if (i10 == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i10 == 1) {
            return FOREGROUND;
        }
        if (i10 == 2) {
            return BACKGROUND;
        }
        if (i10 != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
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
    public static LNd998w valueOf(int i10) {
        return forNumber(i10);
    }
}
