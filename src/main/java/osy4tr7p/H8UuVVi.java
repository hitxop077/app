package osy4tr7p;

import android.util.SparseArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum H8UuVVi {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    private static final SparseArray<H8UuVVi> valueMap;
    private final int value;

    static {
        H8UuVVi h8UuVVi = DEFAULT;
        H8UuVVi h8UuVVi2 = UNMETERED_ONLY;
        H8UuVVi h8UuVVi3 = UNMETERED_OR_DAILY;
        H8UuVVi h8UuVVi4 = FAST_IF_RADIO_AWAKE;
        H8UuVVi h8UuVVi5 = NEVER;
        H8UuVVi h8UuVVi6 = UNRECOGNIZED;
        SparseArray<H8UuVVi> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, h8UuVVi);
        sparseArray.put(1, h8UuVVi2);
        sparseArray.put(2, h8UuVVi3);
        sparseArray.put(3, h8UuVVi4);
        sparseArray.put(4, h8UuVVi5);
        sparseArray.put(-1, h8UuVVi6);
    }

    H8UuVVi(int i10) {
        this.value = i10;
    }

    public static H8UuVVi forNumber(int i10) {
        if (i10 == 0) {
            return DEFAULT;
        }
        if (i10 == 1) {
            return UNMETERED_ONLY;
        }
        if (i10 == 2) {
            return UNMETERED_OR_DAILY;
        }
        if (i10 == 3) {
            return FAST_IF_RADIO_AWAKE;
        }
        if (i10 != 4) {
            return null;
        }
        return NEVER;
    }

    public final int getNumber() {
        return this.value;
    }
}
