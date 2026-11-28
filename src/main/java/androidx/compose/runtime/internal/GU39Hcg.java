package androidx.compose.runtime.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public final long[] aXYSYCVY;
    public final Object[] eLbhX59K;
    public final int eszJ2B0a;

    public GU39Hcg(int i10, long[] jArr, Object[] objArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = jArr;
        this.eLbhX59K = objArr;
    }

    public final Object aXYSYCVY(long j10) {
        int iEszJ2B0a = eszJ2B0a(j10);
        if (iEszJ2B0a >= 0) {
            return this.eLbhX59K[iEszJ2B0a];
        }
        return null;
    }

    public final GU39Hcg eLbhX59K(long j10, Object obj) {
        int i10 = this.eszJ2B0a;
        int i11 = 0;
        int i12 = 0;
        for (Object obj2 : this.eLbhX59K) {
            if (obj2 != null) {
                i12++;
            }
        }
        int i13 = i12 + 1;
        long[] jArr = new long[i13];
        Object[] objArr = new Object[i13];
        if (i13 > 1) {
            int i14 = 0;
            while (i11 < i13 && i14 < i10) {
                long j11 = this.aXYSYCVY[i14];
                Object obj3 = this.eLbhX59K[i14];
                if (j11 > j10) {
                    jArr[i11] = j10;
                    objArr[i11] = obj;
                    i11++;
                    break;
                }
                if (obj3 != null) {
                    jArr[i11] = j11;
                    objArr[i11] = obj3;
                    i11++;
                }
                i14++;
            }
            if (i14 == i10) {
                jArr[i12] = j10;
                objArr[i12] = obj;
            } else {
                while (i11 < i13) {
                    long j12 = this.aXYSYCVY[i14];
                    Object obj4 = this.eLbhX59K[i14];
                    if (obj4 != null) {
                        jArr[i11] = j12;
                        objArr[i11] = obj4;
                        i11++;
                    }
                    i14++;
                }
            }
        } else {
            jArr[0] = j10;
            objArr[0] = obj;
        }
        return new GU39Hcg(i13, jArr, objArr);
    }

    public final int eszJ2B0a(long j10) {
        int i10 = this.eszJ2B0a - 1;
        if (i10 != -1) {
            int i11 = 0;
            if (i10 != 0) {
                while (i11 <= i10) {
                    int i12 = (i11 + i10) >>> 1;
                    long j11 = this.aXYSYCVY[i12] - j10;
                    if (j11 < 0) {
                        i11 = i12 + 1;
                    } else {
                        if (j11 <= 0) {
                            return i12;
                        }
                        i10 = i12 - 1;
                    }
                }
                return -(i11 + 1);
            }
            long j12 = this.aXYSYCVY[0];
            if (j12 == j10) {
                return 0;
            }
            if (j12 > j10) {
                return -2;
            }
        }
        return -1;
    }

    public final boolean zDWsfFRp(long j10, Object obj) {
        int iEszJ2B0a = eszJ2B0a(j10);
        if (iEszJ2B0a < 0) {
            return false;
        }
        this.eLbhX59K[iEszJ2B0a] = obj;
        return true;
    }
}
