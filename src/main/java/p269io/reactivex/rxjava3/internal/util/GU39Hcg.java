package p269io.reactivex.rxjava3.internal.util;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final float eszJ2B0a;
    public Object[] ivfTYNl;
    public int zDWsfFRp;

    public GU39Hcg() {
        this(16, 0.75f);
    }

    public static int eLbhX59K(int i10) {
        int i11 = i10 * (-1640531527);
        return i11 ^ (i11 >>> 16);
    }

    public Object[] aXYSYCVY() {
        return this.ivfTYNl;
    }

    public boolean eszJ2B0a(Object obj) {
        Object obj2;
        Object[] objArr = this.ivfTYNl;
        int i10 = this.aXYSYCVY;
        int iELbhX59K = eLbhX59K(obj.hashCode()) & i10;
        Object obj3 = objArr[iELbhX59K];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return false;
            }
            do {
                iELbhX59K = (iELbhX59K + 1) & i10;
                obj2 = objArr[iELbhX59K];
                if (obj2 == null) {
                }
            } while (!obj2.equals(obj));
            return false;
        }
        objArr[iELbhX59K] = obj;
        int i11 = this.eLbhX59K + 1;
        this.eLbhX59K = i11;
        if (i11 >= this.zDWsfFRp) {
            zDWsfFRp();
        }
        return true;
    }

    public boolean ivfTYNl(Object obj) {
        Object obj2;
        Object[] objArr = this.ivfTYNl;
        int i10 = this.aXYSYCVY;
        int iELbhX59K = eLbhX59K(obj.hashCode()) & i10;
        Object obj3 = objArr[iELbhX59K];
        if (obj3 == null) {
            return false;
        }
        if (obj3.equals(obj)) {
            return osx7Pl0E(iELbhX59K, objArr, i10);
        }
        do {
            iELbhX59K = (iELbhX59K + 1) & i10;
            obj2 = objArr[iELbhX59K];
            if (obj2 == null) {
                return false;
            }
        } while (!obj2.equals(obj));
        return osx7Pl0E(iELbhX59K, objArr, i10);
    }

    public boolean osx7Pl0E(int i10, Object[] objArr, int i11) {
        int i12;
        Object obj;
        this.eLbhX59K--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                obj = objArr[i12];
                if (obj != null) {
                    int iELbhX59K = eLbhX59K(obj.hashCode()) & i11;
                    if (i10 > i12) {
                        if (i10 >= iELbhX59K && iELbhX59K > i12) {
                            break;
                        }
                        i13 = i12 + 1;
                    } else {
                        if (i10 >= iELbhX59K || iELbhX59K > i12) {
                            break;
                        }
                        i13 = i12 + 1;
                    }
                } else {
                    objArr[i10] = null;
                    return true;
                }
            }
            objArr[i10] = obj;
            i10 = i12;
        }
    }

    public void zDWsfFRp() {
        Object obj;
        Object[] objArr = this.ivfTYNl;
        int length = objArr.length;
        int i10 = length << 1;
        int i11 = i10 - 1;
        Object[] objArr2 = new Object[i10];
        int i12 = this.eLbhX59K;
        while (true) {
            int i13 = i12 - 1;
            if (i12 == 0) {
                this.aXYSYCVY = i11;
                this.zDWsfFRp = (int) (i10 * this.eszJ2B0a);
                this.ivfTYNl = objArr2;
                return;
            }
            do {
                length--;
                obj = objArr[length];
            } while (obj == null);
            int iELbhX59K = eLbhX59K(obj.hashCode()) & i11;
            if (objArr2[iELbhX59K] != null) {
                do {
                    iELbhX59K = (iELbhX59K + 1) & i11;
                } while (objArr2[iELbhX59K] != null);
            }
            objArr2[iELbhX59K] = objArr[length];
            i12 = i13;
        }
    }

    public GU39Hcg(int i10, float f10) {
        this.eszJ2B0a = f10;
        int iEszJ2B0a = HicDZW.eszJ2B0a(i10);
        this.aXYSYCVY = iEszJ2B0a - 1;
        this.zDWsfFRp = (int) (f10 * iEszJ2B0a);
        this.ivfTYNl = new Object[iEszJ2B0a];
    }
}
