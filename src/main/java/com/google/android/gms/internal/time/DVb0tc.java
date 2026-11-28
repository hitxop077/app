package com.google.android.gms.internal.time;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DVb0tc extends AbstractMap {
    public static final Comparator fdmP9GD = new H2DWl();
    public final Set gmzPK;
    public final Object[] njNibPNp;
    public final int[] vo5p9AUA;
    public String xINpNt2d;
    public Integer zYD7SXW6;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.time.DVb0tc, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.time.DVb0tc] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public DVb0tc(DVb0tc dVb0tc, DVb0tc dVb0tc2) {
        int i10;
        Object objZDWsfFRp;
        Object[] objArr;
        ?? abstractMap = new AbstractMap();
        abstractMap.gmzPK = new BB13E1gA(abstractMap, -1);
        abstractMap.zYD7SXW6 = null;
        abstractMap.xINpNt2d = null;
        int size = dVb0tc.size() + dVb0tc2.size();
        int i11 = dVb0tc.vo5p9AUA[dVb0tc.size()] + dVb0tc2.vo5p9AUA[dVb0tc2.size()];
        int i12 = size + 1;
        Object[] objArr2 = new Object[i11];
        int[] iArr = new int[i12];
        int i13 = 0;
        iArr[0] = size;
        Map.Entry entryRjljd6i = dVb0tc.rjljd6i(0);
        Map.Entry entryRjljd6i2 = dVb0tc2.rjljd6i(0);
        int i14 = 0;
        int i15 = 0;
        int iOZ7qYn = size;
        Map.Entry entryRjljd6i3 = entryRjljd6i;
        int i16 = 0;
        while (true) {
            int i17 = 1;
            if (entryRjljd6i3 == null && entryRjljd6i2 == null) {
                break;
            }
            i16++;
            if (entryRjljd6i3 != null) {
                if (entryRjljd6i2 != null) {
                    int iCompareTo = ((String) entryRjljd6i3.getKey()).compareTo((String) entryRjljd6i2.getKey());
                    if (iCompareTo == 0) {
                        int i18 = i14 + 1;
                        int i19 = i15 + 1;
                        objArr2[i16] = abstractMap.zPJpxWz((String) entryRjljd6i3.getKey(), i16);
                        BB13E1gA bB13E1gA = (BB13E1gA) entryRjljd6i3.getValue();
                        BB13E1gA bB13E1gA2 = (BB13E1gA) entryRjljd6i2.getValue();
                        int i20 = 0;
                        int i21 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            if (i20 >= bB13E1gA.aXYSYCVY() - bB13E1gA.eLbhX59K() && i21 >= bB13E1gA2.aXYSYCVY() - bB13E1gA2.eLbhX59K()) {
                                break;
                            }
                            int iCompare = i20 == bB13E1gA.aXYSYCVY() - bB13E1gA.eLbhX59K() ? i17 : i21 == bB13E1gA2.aXYSYCVY() - bB13E1gA2.eLbhX59K() ? -1 : 0;
                            iCompare = iCompare == 0 ? Kzoay5.aXYSYCVY.compare(bB13E1gA.zDWsfFRp(i20), bB13E1gA2.zDWsfFRp(i21)) : iCompare;
                            if (iCompare < 0) {
                                i10 = i20 + 1;
                                objZDWsfFRp = bB13E1gA.zDWsfFRp(i20);
                            } else {
                                int i22 = i21 + 1;
                                Object objZDWsfFRp2 = bB13E1gA2.zDWsfFRp(i21);
                                i21 = i22;
                                i10 = iCompare == 0 ? i20 + 1 : i20;
                                objZDWsfFRp = objZDWsfFRp2;
                            }
                            objArr2[iOZ7qYn] = objZDWsfFRp;
                            i20 = i10;
                            iOZ7qYn++;
                            i17 = 1;
                            abstractMap = this;
                        }
                        iArr[i16] = iOZ7qYn;
                        entryRjljd6i3 = dVb0tc.rjljd6i(i19);
                        entryRjljd6i2 = dVb0tc2.rjljd6i(i18);
                        i15 = i19;
                        i14 = i18;
                        i13 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i13 = 0;
                        abstractMap = this;
                    }
                }
                i15++;
                iOZ7qYn = oZ7qYn(entryRjljd6i3, i16, iOZ7qYn, objArr2, iArr);
                entryRjljd6i3 = dVb0tc.rjljd6i(i15);
                i13 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryRjljd6i3;
            i14++;
            int iOZ7qYn2 = oZ7qYn(entryRjljd6i2, i16, iOZ7qYn, objArr2, iArr);
            entryRjljd6i2 = dVb0tc2.rjljd6i(i14);
            iOZ7qYn = iOZ7qYn2;
            entryRjljd6i3 = entry;
            i13 = 0;
            abstractMap = this;
        }
        int i23 = iArr[i13];
        int i24 = i23 - i16;
        if (i24 != 0) {
            for (int i25 = i13; i25 <= i16; i25++) {
                iArr[i25] = iArr[i25] - i24;
            }
            int i26 = iArr[i16];
            int i27 = i26 - i16;
            if (qLLw0g(i11, i26)) {
                objArr = new Object[i26];
                System.arraycopy(objArr2, i13, objArr, i13, i16);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i23, objArr, i16, i27);
            objArr2 = objArr;
        }
        abstractMap.njNibPNp = objArr2;
        int i28 = iArr[i13] + 1;
        abstractMap.vo5p9AUA = qLLw0g(i12, i28) ? Arrays.copyOf(iArr, i28) : iArr;
    }

    public static boolean qLLw0g(int i10, int i11) {
        return i10 > 16 && i10 * 9 > i11 * 10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.gmzPK;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = Integer.valueOf(super.hashCode());
        }
        return this.zYD7SXW6.intValue();
    }

    public final int oZ7qYn(Map.Entry entry, int i10, int i11, Object[] objArr, int[] iArr) {
        BB13E1gA bB13E1gA = (BB13E1gA) entry.getValue();
        int iAXYSYCVY = bB13E1gA.aXYSYCVY() - bB13E1gA.eLbhX59K();
        System.arraycopy(bB13E1gA.vo5p9AUA.njNibPNp, bB13E1gA.eLbhX59K(), objArr, i11, iAXYSYCVY);
        objArr[i10] = zPJpxWz((String) entry.getKey(), i10);
        int i12 = i11 + iAXYSYCVY;
        iArr[i10 + 1] = i12;
        return i12;
    }

    public final Map.Entry rjljd6i(int i10) {
        if (i10 < this.vo5p9AUA[0]) {
            return (Map.Entry) this.njNibPNp[i10];
        }
        return null;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = super.toString();
        }
        return this.xINpNt2d;
    }

    public final Map.Entry zPJpxWz(String str, int i10) {
        return new AbstractMap.SimpleImmutableEntry(str, new BB13E1gA(this, i10));
    }

    public DVb0tc(List list) {
        this.gmzPK = new BB13E1gA(this, -1);
        this.zYD7SXW6 = null;
        this.xINpNt2d = null;
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it3 = list.iterator();
            if (!it3.hasNext()) {
                int[] iArr = {0};
                this.njNibPNp = qLLw0g(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.vo5p9AUA = iArr;
                return;
            } else {
                android.support.v4.media.MY3jR.eszJ2B0a(it3.next());
                Sg6cNNJ.eszJ2B0a(null);
                throw null;
            }
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        Sg6cNNJ.eszJ2B0a(null);
        throw null;
    }
}
