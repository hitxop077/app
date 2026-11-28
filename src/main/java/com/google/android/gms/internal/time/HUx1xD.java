package com.google.android.gms.internal.time;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HUx1xD extends XVd5q {
    public Object[] eszJ2B0a = new Object[8];
    public int aXYSYCVY = 0;

    @Override // com.google.android.gms.internal.time.XVd5q
    public final MkXy0K3 aXYSYCVY(int i10) {
        if (i10 < this.aXYSYCVY) {
            return (MkXy0K3) this.eszJ2B0a[i10 + i10];
        }
        throw new IndexOutOfBoundsException();
    }

    public final void dUI84(MkXy0K3 mkXy0K3) {
        int i10;
        int iOZ7qYn = oZ7qYn(mkXy0K3);
        if (iOZ7qYn >= 0) {
            int i11 = iOZ7qYn + iOZ7qYn;
            int i12 = i11 + 2;
            while (true) {
                i10 = this.aXYSYCVY;
                if (i12 >= i10 + i10) {
                    break;
                }
                Object obj = this.eszJ2B0a[i12];
                if (!obj.equals(mkXy0K3)) {
                    Object[] objArr = this.eszJ2B0a;
                    objArr[i11] = obj;
                    objArr[i11 + 1] = objArr[i12 + 1];
                    i11 += 2;
                }
                i12 += 2;
            }
            this.aXYSYCVY = i10 - ((i12 - i11) >> 1);
            while (i11 < i12) {
                this.eszJ2B0a[i11] = null;
                i11++;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.XVd5q
    public final Object eLbhX59K(MkXy0K3 mkXy0K3) {
        int iOZ7qYn = oZ7qYn(mkXy0K3);
        if (iOZ7qYn != -1) {
            return mkXy0K3.ivfTYNl(this.eszJ2B0a[iOZ7qYn + iOZ7qYn + 1]);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.time.XVd5q
    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int oZ7qYn(MkXy0K3 mkXy0K3) {
        for (int i10 = 0; i10 < this.aXYSYCVY; i10++) {
            if (this.eszJ2B0a[i10 + i10].equals(mkXy0K3)) {
                return i10;
            }
        }
        return -1;
    }

    public final void osx7Pl0E(MkXy0K3 mkXy0K3, Object obj) {
        int iOZ7qYn;
        if (!mkXy0K3.rjljd6i() && (iOZ7qYn = oZ7qYn(mkXy0K3)) != -1) {
            C5n1dZn.eszJ2B0a(obj, "metadata value");
            this.eszJ2B0a[iOZ7qYn + iOZ7qYn + 1] = obj;
            return;
        }
        int i10 = this.aXYSYCVY + 1;
        Object[] objArr = this.eszJ2B0a;
        int length = objArr.length;
        if (i10 + i10 > length) {
            this.eszJ2B0a = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.eszJ2B0a;
        int i11 = this.aXYSYCVY;
        C5n1dZn.eszJ2B0a(mkXy0K3, "metadata key");
        objArr2[i11 + i11] = mkXy0K3;
        Object[] objArr3 = this.eszJ2B0a;
        int i12 = this.aXYSYCVY;
        C5n1dZn.eszJ2B0a(obj, "metadata value");
        objArr3[i12 + i12 + 1] = obj;
        this.aXYSYCVY++;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata{");
        for (int i10 = 0; i10 < this.aXYSYCVY; i10++) {
            sb2.append(" '");
            sb2.append(aXYSYCVY(i10));
            sb2.append("': ");
            sb2.append(zDWsfFRp(i10));
        }
        sb2.append(" }");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.time.XVd5q
    public final Object zDWsfFRp(int i10) {
        if (i10 < this.aXYSYCVY) {
            return this.eszJ2B0a[i10 + i10 + 1];
        }
        throw new IndexOutOfBoundsException();
    }
}
