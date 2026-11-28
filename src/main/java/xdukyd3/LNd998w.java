package xdukyd3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public enum LNd998w {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    LNd998w(long j10) {
        this.mValue = j10;
    }

    public static LNd998w fromValue(long j10) {
        LNd998w[] lNd998wArrValues = values();
        for (int i10 = 0; i10 < lNd998wArrValues.length; i10++) {
            if (lNd998wArrValues[i10].getValue() == j10) {
                return lNd998wArrValues[i10];
            }
        }
        throw new IllegalArgumentException("Unsupported FileSection Type " + j10);
    }

    public long getValue() {
        return this.mValue;
    }
}
