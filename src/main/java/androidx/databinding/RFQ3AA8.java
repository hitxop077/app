package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements Cloneable {
    public long[] gmzPK;
    public List njNibPNp = new ArrayList();
    public long vo5p9AUA = 0;
    public final MY3jR xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract void eszJ2B0a(Object obj, Object obj2, int i10, Object obj3);
    }

    public RFQ3AA8(MY3jR mY3jR) {
        this.xINpNt2d = mY3jR;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public synchronized RFQ3AA8 clone() {
        RFQ3AA8 rfq3aa8;
        CloneNotSupportedException e10;
        try {
            rfq3aa8 = (RFQ3AA8) super.clone();
            try {
                rfq3aa8.vo5p9AUA = 0L;
                rfq3aa8.gmzPK = null;
                rfq3aa8.zYD7SXW6 = 0;
                rfq3aa8.njNibPNp = new ArrayList();
                int size = this.njNibPNp.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (!eLbhX59K(i10)) {
                        rfq3aa8.njNibPNp.add(this.njNibPNp.get(i10));
                    }
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
            }
        } catch (CloneNotSupportedException e12) {
            rfq3aa8 = null;
            e10 = e12;
        }
        return rfq3aa8;
    }

    public final boolean eLbhX59K(int i10) {
        int i11;
        if (i10 < 64) {
            return ((1 << i10) & this.vo5p9AUA) != 0;
        }
        long[] jArr = this.gmzPK;
        if (jArr != null && (i11 = (i10 / 64) - 1) < jArr.length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    public synchronized void eszJ2B0a(Object obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.njNibPNp.lastIndexOf(obj);
            if (iLastIndexOf < 0 || eLbhX59K(iLastIndexOf)) {
                this.njNibPNp.add(obj);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void ivfTYNl(Object obj, int i10, Object obj2, int i11, int i12, long j10) {
        long j11 = 1;
        while (i11 < i12) {
            if ((j10 & j11) == 0) {
                this.xINpNt2d.eszJ2B0a(this.njNibPNp.get(i11), obj, i10, obj2);
            }
            j11 <<= 1;
            i11++;
        }
    }

    public final void oZ7qYn(Object obj, int i10, Object obj2) {
        int size = this.njNibPNp.size();
        long[] jArr = this.gmzPK;
        int length = jArr == null ? -1 : jArr.length - 1;
        rjljd6i(obj, i10, obj2, length);
        ivfTYNl(obj, i10, obj2, (length + 2) * 64, size, 0L);
    }

    public final void osx7Pl0E(Object obj, int i10, Object obj2) {
        ivfTYNl(obj, i10, obj2, 0, Math.min(64, this.njNibPNp.size()), this.vo5p9AUA);
    }

    public final void rjljd6i(Object obj, int i10, Object obj2, int i11) {
        if (i11 < 0) {
            osx7Pl0E(obj, i10, obj2);
            return;
        }
        long j10 = this.gmzPK[i11];
        int i12 = (i11 + 1) * 64;
        int iMin = Math.min(this.njNibPNp.size(), i12 + 64);
        rjljd6i(obj, i10, obj2, i11 - 1);
        ivfTYNl(obj, i10, obj2, i12, iMin, j10);
    }

    public final void uTIfLNK0(int i10, long j10) {
        long j11 = Long.MIN_VALUE;
        for (int i11 = i10 + 63; i11 >= i10; i11--) {
            if ((j10 & j11) != 0) {
                this.njNibPNp.remove(i11);
            }
            j11 >>>= 1;
        }
    }

    public final void uYRSwDm(int i10) {
        if (i10 < 64) {
            this.vo5p9AUA = (1 << i10) | this.vo5p9AUA;
            return;
        }
        int i11 = (i10 / 64) - 1;
        long[] jArr = this.gmzPK;
        if (jArr == null) {
            this.gmzPK = new long[this.njNibPNp.size() / 64];
        } else if (jArr.length <= i11) {
            long[] jArr2 = new long[this.njNibPNp.size() / 64];
            long[] jArr3 = this.gmzPK;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.gmzPK = jArr2;
        }
        long j10 = 1 << (i10 % 64);
        long[] jArr4 = this.gmzPK;
        jArr4[i11] = j10 | jArr4[i11];
    }

    public synchronized void zDWsfFRp(Object obj, int i10, Object obj2) {
        try {
            this.zYD7SXW6++;
            oZ7qYn(obj, i10, obj2);
            int i11 = this.zYD7SXW6 - 1;
            this.zYD7SXW6 = i11;
            if (i11 == 0) {
                long[] jArr = this.gmzPK;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j10 = this.gmzPK[length];
                        if (j10 != 0) {
                            uTIfLNK0((length + 1) * 64, j10);
                            this.gmzPK[length] = 0;
                        }
                    }
                }
                long j11 = this.vo5p9AUA;
                if (j11 != 0) {
                    uTIfLNK0(0, j11);
                    this.vo5p9AUA = 0L;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void zPJpxWz(Object obj) {
        try {
            if (this.zYD7SXW6 == 0) {
                this.njNibPNp.remove(obj);
            } else {
                int iLastIndexOf = this.njNibPNp.lastIndexOf(obj);
                if (iLastIndexOf >= 0) {
                    uYRSwDm(iLastIndexOf);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
