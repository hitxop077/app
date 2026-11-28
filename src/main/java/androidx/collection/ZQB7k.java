package androidx.collection;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZQB7k {
    public int gmzPK;
    public int[] njNibPNp;
    public Object[] vo5p9AUA;

    public ZQB7k() {
        this(0, 1, null);
    }

    public void clear() {
        if (this.gmzPK > 0) {
            this.njNibPNp = z4fg5.MY3jR.eszJ2B0a;
            this.vo5p9AUA = z4fg5.MY3jR.eLbhX59K;
            this.gmzPK = 0;
        }
        if (this.gmzPK > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return oZ7qYn(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return eszJ2B0a(obj) >= 0;
    }

    public final int dUI84(Object obj, int i10) {
        int i11 = this.gmzPK;
        if (i11 == 0) {
            return -1;
        }
        int iEszJ2B0a = z4fg5.MY3jR.eszJ2B0a(this.njNibPNp, i11, i10);
        if (iEszJ2B0a < 0 || Intrinsics.areEqual(obj, this.vo5p9AUA[iEszJ2B0a << 1])) {
            return iEszJ2B0a;
        }
        int i12 = iEszJ2B0a + 1;
        while (i12 < i11 && this.njNibPNp[i12] == i10) {
            if (Intrinsics.areEqual(obj, this.vo5p9AUA[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iEszJ2B0a - 1; i13 >= 0 && this.njNibPNp[i13] == i10; i13--) {
            if (Intrinsics.areEqual(obj, this.vo5p9AUA[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof ZQB7k) {
                if (size() != ((ZQB7k) obj).size()) {
                    return false;
                }
                ZQB7k zQB7k = (ZQB7k) obj;
                int i10 = this.gmzPK;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object objZPJpxWz = zPJpxWz(i11);
                    Object objUYRSwDm = uYRSwDm(i11);
                    Object obj2 = zQB7k.get(objZPJpxWz);
                    if (objUYRSwDm == null) {
                        if (obj2 != null || !zQB7k.containsKey(objZPJpxWz)) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(objUYRSwDm, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.gmzPK;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objZPJpxWz2 = zPJpxWz(i13);
                Object objUYRSwDm2 = uYRSwDm(i13);
                Object obj3 = ((Map) obj).get(objZPJpxWz2);
                if (objUYRSwDm2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objZPJpxWz2)) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(objUYRSwDm2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int eszJ2B0a(Object obj) {
        int i10 = this.gmzPK * 2;
        Object[] objArr = this.vo5p9AUA;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (Intrinsics.areEqual(obj, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public Object get(Object obj) {
        int iOZ7qYn = oZ7qYn(obj);
        if (iOZ7qYn >= 0) {
            return this.vo5p9AUA[(iOZ7qYn << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iOZ7qYn = oZ7qYn(obj);
        return iOZ7qYn >= 0 ? this.vo5p9AUA[(iOZ7qYn << 1) + 1] : obj2;
    }

    public int hashCode() {
        int[] iArr = this.njNibPNp;
        Object[] objArr = this.vo5p9AUA;
        int i10 = this.gmzPK;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.gmzPK <= 0;
    }

    public int oZ7qYn(Object obj) {
        return obj == null ? rjljd6i() : dUI84(obj, obj.hashCode());
    }

    public void osx7Pl0E(int i10) {
        int i11 = this.gmzPK;
        int[] iArr = this.njNibPNp;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.njNibPNp = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.vo5p9AUA, i10 * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.vo5p9AUA = objArrCopyOf;
        }
        if (this.gmzPK != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public Object put(Object obj, Object obj2) {
        int i10 = this.gmzPK;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iDUI84 = obj != null ? dUI84(obj, iHashCode) : rjljd6i();
        if (iDUI84 >= 0) {
            int i11 = (iDUI84 << 1) + 1;
            Object[] objArr = this.vo5p9AUA;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iDUI84;
        int[] iArr = this.njNibPNp;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.njNibPNp = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.vo5p9AUA, i13 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.vo5p9AUA = objArrCopyOf;
            if (i10 != this.gmzPK) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.njNibPNp;
            int i14 = i12 + 1;
            ArraysKt.copyInto(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.vo5p9AUA;
            ArraysKt.copyInto(objArr2, objArr2, i14 << 1, i12 << 1, this.gmzPK << 1);
        }
        int i15 = this.gmzPK;
        if (i10 == i15) {
            int[] iArr3 = this.njNibPNp;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.vo5p9AUA;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.gmzPK = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object q1ORKN(int i10) {
        if (!(i10 >= 0 && i10 < this.gmzPK)) {
            z4fg5.LNd998w.eszJ2B0a("Expected index to be within 0..size()-1, but was " + i10);
        }
        Object[] objArr = this.vo5p9AUA;
        int i11 = i10 << 1;
        Object obj = objArr[i11 + 1];
        int i12 = this.gmzPK;
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i13 = i12 - 1;
        int[] iArr = this.njNibPNp;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                ArraysKt.copyInto(iArr, iArr, i10, i14, i12);
                Object[] objArr2 = this.vo5p9AUA;
                ArraysKt.copyInto(objArr2, objArr2, i11, i14 << 1, i12 << 1);
            }
            Object[] objArr3 = this.vo5p9AUA;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.njNibPNp = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.vo5p9AUA, i16 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.vo5p9AUA = objArrCopyOf;
            if (i12 != this.gmzPK) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                ArraysKt.copyInto(iArr, this.njNibPNp, 0, 0, i10);
                ArraysKt.copyInto(objArr, this.vo5p9AUA, 0, 0, i11);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                ArraysKt.copyInto(iArr, this.njNibPNp, i10, i17, i12);
                ArraysKt.copyInto(objArr, this.vo5p9AUA, i11, i17 << 1, i12 << 1);
            }
        }
        if (i12 != this.gmzPK) {
            throw new ConcurrentModificationException();
        }
        this.gmzPK = i13;
        return obj;
    }

    public void qLLw0g(ZQB7k map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i10 = map.gmzPK;
        osx7Pl0E(this.gmzPK + i10);
        if (this.gmzPK != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(map.zPJpxWz(i11), map.uYRSwDm(i11));
            }
        } else if (i10 > 0) {
            ArraysKt.copyInto(map.njNibPNp, this.njNibPNp, 0, 0, i10);
            ArraysKt.copyInto(map.vo5p9AUA, this.vo5p9AUA, 0, 0, i10 << 1);
            this.gmzPK = i10;
        }
    }

    public Object remove(Object obj) {
        int iOZ7qYn = oZ7qYn(obj);
        if (iOZ7qYn >= 0) {
            return q1ORKN(iOZ7qYn);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iOZ7qYn = oZ7qYn(obj);
        if (iOZ7qYn >= 0) {
            return uTIfLNK0(iOZ7qYn, obj2);
        }
        return null;
    }

    public final int rjljd6i() {
        int i10 = this.gmzPK;
        if (i10 == 0) {
            return -1;
        }
        int iEszJ2B0a = z4fg5.MY3jR.eszJ2B0a(this.njNibPNp, i10, 0);
        if (iEszJ2B0a < 0 || this.vo5p9AUA[iEszJ2B0a << 1] == null) {
            return iEszJ2B0a;
        }
        int i11 = iEszJ2B0a + 1;
        while (i11 < i10 && this.njNibPNp[i11] == 0) {
            if (this.vo5p9AUA[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iEszJ2B0a - 1; i12 >= 0 && this.njNibPNp[i12] == 0; i12--) {
            if (this.vo5p9AUA[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public int size() {
        return this.gmzPK;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.gmzPK * 28);
        sb2.append('{');
        int i10 = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object objZPJpxWz = zPJpxWz(i11);
            if (objZPJpxWz != sb2) {
                sb2.append(objZPJpxWz);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objUYRSwDm = uYRSwDm(i11);
            if (objUYRSwDm != sb2) {
                sb2.append(objUYRSwDm);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public Object uTIfLNK0(int i10, Object obj) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.gmzPK) {
            z10 = true;
        }
        if (!z10) {
            z4fg5.LNd998w.eszJ2B0a("Expected index to be within 0..size()-1, but was " + i10);
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.vo5p9AUA;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public Object uYRSwDm(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.gmzPK) {
            z10 = true;
        }
        if (!z10) {
            z4fg5.LNd998w.eszJ2B0a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return this.vo5p9AUA[(i10 << 1) + 1];
    }

    public Object zPJpxWz(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.gmzPK) {
            z10 = true;
        }
        if (!z10) {
            z4fg5.LNd998w.eszJ2B0a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return this.vo5p9AUA[i10 << 1];
    }

    public ZQB7k(int i10) {
        this.njNibPNp = i10 == 0 ? z4fg5.MY3jR.eszJ2B0a : new int[i10];
        this.vo5p9AUA = i10 == 0 ? z4fg5.MY3jR.eLbhX59K : new Object[i10 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iOZ7qYn = oZ7qYn(obj);
        if (iOZ7qYn < 0 || !Intrinsics.areEqual(obj2, uYRSwDm(iOZ7qYn))) {
            return false;
        }
        q1ORKN(iOZ7qYn);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iOZ7qYn = oZ7qYn(obj);
        if (iOZ7qYn < 0 || !Intrinsics.areEqual(obj2, uYRSwDm(iOZ7qYn))) {
            return false;
        }
        uTIfLNK0(iOZ7qYn, obj3);
        return true;
    }

    public /* synthetic */ ZQB7k(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public ZQB7k(ZQB7k zQB7k) {
        this(0, 1, null);
        if (zQB7k != null) {
            qLLw0g(zQB7k);
        }
    }
}
