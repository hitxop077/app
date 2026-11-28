package Gt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum RFQ3AA8 {
    UNSET(0),
    TRUE(1),
    FALSE(2);

    private final int mValue;

    RFQ3AA8(int i10) {
        this.mValue = i10;
    }

    public static RFQ3AA8 fromBoolean(Boolean bool) {
        if (bool == null) {
            return UNSET;
        }
        return bool.booleanValue() ? TRUE : FALSE;
    }

    public int getValue() {
        return this.mValue;
    }
}
