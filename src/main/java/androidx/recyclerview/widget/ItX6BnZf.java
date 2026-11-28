package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface ItX6BnZf {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements ItX6BnZf {
        public SparseArray eszJ2B0a = new SparseArray();
        public int aXYSYCVY = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.ItX6BnZf$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0681MY3jR implements RFQ3AA8 {
            public final O5Z56VT6 eLbhX59K;
            public SparseIntArray eszJ2B0a = new SparseIntArray(1);
            public SparseIntArray aXYSYCVY = new SparseIntArray(1);

            public C0681MY3jR(O5Z56VT6 o5z56vt6) {
                this.eLbhX59K = o5z56vt6;
            }

            @Override // androidx.recyclerview.widget.ItX6BnZf.RFQ3AA8
            public int aXYSYCVY(int i10) {
                int iIndexOfKey = this.aXYSYCVY.indexOfKey(i10);
                if (iIndexOfKey >= 0) {
                    return this.aXYSYCVY.valueAt(iIndexOfKey);
                }
                throw new IllegalStateException("requested global type " + i10 + " does not belong to the adapter:" + this.eLbhX59K.eLbhX59K);
            }

            @Override // androidx.recyclerview.widget.ItX6BnZf.RFQ3AA8
            public int eszJ2B0a(int i10) {
                int iIndexOfKey = this.eszJ2B0a.indexOfKey(i10);
                if (iIndexOfKey > -1) {
                    return this.eszJ2B0a.valueAt(iIndexOfKey);
                }
                int iELbhX59K = MY3jR.this.eLbhX59K(this.eLbhX59K);
                this.eszJ2B0a.put(i10, iELbhX59K);
                this.aXYSYCVY.put(iELbhX59K, i10);
                return iELbhX59K;
            }
        }

        @Override // androidx.recyclerview.widget.ItX6BnZf
        public RFQ3AA8 aXYSYCVY(O5Z56VT6 o5z56vt6) {
            return new C0681MY3jR(o5z56vt6);
        }

        public int eLbhX59K(O5Z56VT6 o5z56vt6) {
            int i10 = this.aXYSYCVY;
            this.aXYSYCVY = i10 + 1;
            this.eszJ2B0a.put(i10, o5z56vt6);
            return i10;
        }

        @Override // androidx.recyclerview.widget.ItX6BnZf
        public O5Z56VT6 eszJ2B0a(int i10) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.eszJ2B0a.get(i10);
            if (o5z56vt6 != null) {
                return o5z56vt6;
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        int aXYSYCVY(int i10);

        int eszJ2B0a(int i10);
    }

    RFQ3AA8 aXYSYCVY(O5Z56VT6 o5z56vt6);

    O5Z56VT6 eszJ2B0a(int i10);

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements ItX6BnZf {
        public SparseArray eszJ2B0a = new SparseArray();

        @Override // androidx.recyclerview.widget.ItX6BnZf
        public RFQ3AA8 aXYSYCVY(O5Z56VT6 o5z56vt6) {
            return new MY3jR(o5z56vt6);
        }

        @Override // androidx.recyclerview.widget.ItX6BnZf
        public O5Z56VT6 eszJ2B0a(int i10) {
            List list = (List) this.eszJ2B0a.get(i10);
            if (list != null && !list.isEmpty()) {
                return (O5Z56VT6) list.get(0);
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i10);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements RFQ3AA8 {
            public final O5Z56VT6 eszJ2B0a;

            public MY3jR(O5Z56VT6 o5z56vt6) {
                this.eszJ2B0a = o5z56vt6;
            }

            @Override // androidx.recyclerview.widget.ItX6BnZf.RFQ3AA8
            public int eszJ2B0a(int i10) {
                List arrayList = (List) AAnYcst.this.eszJ2B0a.get(i10);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    AAnYcst.this.eszJ2B0a.put(i10, arrayList);
                }
                if (!arrayList.contains(this.eszJ2B0a)) {
                    arrayList.add(this.eszJ2B0a);
                }
                return i10;
            }

            @Override // androidx.recyclerview.widget.ItX6BnZf.RFQ3AA8
            public int aXYSYCVY(int i10) {
                return i10;
            }
        }
    }
}
