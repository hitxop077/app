package osy4tr7p;

import android.util.SparseArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum AAnYcst {
        NOT_SET(0),
        EVENT_OVERRIDE(5);

        private static final SparseArray<AAnYcst> valueMap;
        private final int value;

        static {
            AAnYcst aAnYcst = NOT_SET;
            AAnYcst aAnYcst2 = EVENT_OVERRIDE;
            SparseArray<AAnYcst> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, aAnYcst);
            sparseArray.put(5, aAnYcst2);
        }

        AAnYcst(int i10) {
            this.value = i10;
        }

        public static AAnYcst forNumber(int i10) {
            return valueMap.get(i10);
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(O5Z56VT6 o5z56vt6);

        public abstract MY3jR eLbhX59K(AAnYcst aAnYcst);

        public abstract VI3TfJlk eszJ2B0a();
    }

    public static MY3jR eszJ2B0a() {
        return new XbU7b.AAnYcst();
    }

    public abstract O5Z56VT6 aXYSYCVY();

    public abstract AAnYcst eLbhX59K();
}
