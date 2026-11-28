package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public static final int aXYSYCVY = androidx.compose.runtime.collection.AAnYcst.zYD7SXW6;
    public final androidx.compose.runtime.collection.AAnYcst eszJ2B0a = new androidx.compose.runtime.collection.AAnYcst(new MY3jR[16], 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            if (i10 < 0) {
                throw new IllegalArgumentException("negative start index");
            }
            if (i11 < i10) {
                throw new IllegalArgumentException("end index greater than start");
            }
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "Interval(start=" + this.eszJ2B0a + ", end=" + this.aXYSYCVY + ')';
        }
    }

    public final int aXYSYCVY() {
        int iEszJ2B0a = ((MY3jR) this.eszJ2B0a.jAM6dcNA()).eszJ2B0a();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            do {
                MY3jR mY3jR = (MY3jR) objArrOyaOvpOs[i10];
                if (mY3jR.eszJ2B0a() > iEszJ2B0a) {
                    iEszJ2B0a = mY3jR.eszJ2B0a();
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
        return iEszJ2B0a;
    }

    public final int eLbhX59K() {
        int iAXYSYCVY = ((MY3jR) this.eszJ2B0a.jAM6dcNA()).aXYSYCVY();
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            do {
                MY3jR mY3jR = (MY3jR) objArrOyaOvpOs[i10];
                if (mY3jR.aXYSYCVY() < iAXYSYCVY) {
                    iAXYSYCVY = mY3jR.aXYSYCVY();
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
        if (iAXYSYCVY >= 0) {
            return iAXYSYCVY;
        }
        throw new IllegalArgumentException("negative minIndex");
    }

    public final MY3jR eszJ2B0a(int i10, int i11) {
        MY3jR mY3jR = new MY3jR(i10, i11);
        this.eszJ2B0a.eLbhX59K(mY3jR);
        return mY3jR;
    }

    public final void ivfTYNl(MY3jR mY3jR) {
        this.eszJ2B0a.nyeBEo(mY3jR);
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a.eImdmIyv();
    }
}
