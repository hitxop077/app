package mw1k5sn;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public Object[] aXYSYCVY;
    public int eLbhX59K;
    public int[] eszJ2B0a;

    public RFQ3AA8(int i10) {
        if (i10 == 0) {
            this.eszJ2B0a = MY3jR.eszJ2B0a;
            this.aXYSYCVY = MY3jR.aXYSYCVY;
        } else {
            this.eszJ2B0a = new int[i10];
            this.aXYSYCVY = new Object[i10 << 1];
        }
        this.eLbhX59K = 0;
    }

    public final Object aXYSYCVY(Object obj) {
        int iZDWsfFRp = zDWsfFRp(obj);
        if (iZDWsfFRp >= 0) {
            return this.aXYSYCVY[(iZDWsfFRp << 1) + 1];
        }
        return null;
    }

    public final Object dUI84(int i10) {
        return this.aXYSYCVY[i10 << 1];
    }

    public final int eLbhX59K(Object obj, int i10) {
        int i11 = this.eLbhX59K;
        if (i11 == 0) {
            return -1;
        }
        int iEszJ2B0a = MY3jR.eszJ2B0a(this.eszJ2B0a, i11, i10);
        if (iEszJ2B0a < 0 || Intrinsics.areEqual(obj, this.aXYSYCVY[iEszJ2B0a << 1])) {
            return iEszJ2B0a;
        }
        int i12 = iEszJ2B0a + 1;
        while (i12 < i11 && this.eszJ2B0a[i12] == i10) {
            if (Intrinsics.areEqual(obj, this.aXYSYCVY[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iEszJ2B0a - 1; i13 >= 0 && this.eszJ2B0a[i13] == i10; i13--) {
            if (Intrinsics.areEqual(obj, this.aXYSYCVY[i13 << 1])) {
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
            if (obj instanceof RFQ3AA8) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                int i10 = this.eLbhX59K;
                if (i10 != rfq3aa8.eLbhX59K) {
                    return false;
                }
                for (int i11 = 0; i11 < i10; i11++) {
                    Object objDUI84 = dUI84(i11);
                    Object objRjljd6i = rjljd6i(i11);
                    Object objAXYSYCVY = rfq3aa8.aXYSYCVY(objDUI84);
                    if (objRjljd6i == null) {
                        if (objAXYSYCVY != null || !rfq3aa8.eszJ2B0a(objDUI84)) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(objRjljd6i, objAXYSYCVY)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.eLbhX59K != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.eLbhX59K;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objDUI85 = dUI84(i13);
                Object objRjljd6i2 = rjljd6i(i13);
                Object obj2 = ((Map) obj).get(objDUI85);
                if (objRjljd6i2 == null) {
                    if (obj2 != null || !((Map) obj).containsKey(objDUI85)) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(objRjljd6i2, obj2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final boolean eszJ2B0a(Object obj) {
        return zDWsfFRp(obj) >= 0;
    }

    public int hashCode() {
        int[] iArr = this.eszJ2B0a;
        Object[] objArr = this.aXYSYCVY;
        int i10 = this.eLbhX59K;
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

    public final int ivfTYNl() {
        int i10 = this.eLbhX59K;
        if (i10 == 0) {
            return -1;
        }
        int iEszJ2B0a = MY3jR.eszJ2B0a(this.eszJ2B0a, i10, 0);
        if (iEszJ2B0a < 0 || this.aXYSYCVY[iEszJ2B0a << 1] == null) {
            return iEszJ2B0a;
        }
        int i11 = iEszJ2B0a + 1;
        while (i11 < i10 && this.eszJ2B0a[i11] == 0) {
            if (this.aXYSYCVY[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iEszJ2B0a - 1; i12 >= 0 && this.eszJ2B0a[i12] == 0; i12--) {
            if (this.aXYSYCVY[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final Object oZ7qYn(Object obj, Object obj2) {
        int iHashCode;
        int iELbhX59K;
        int i10 = this.eLbhX59K;
        if (obj == null) {
            iELbhX59K = ivfTYNl();
            iHashCode = 0;
        } else {
            iHashCode = obj.hashCode();
            iELbhX59K = eLbhX59K(obj, iHashCode);
        }
        if (iELbhX59K >= 0) {
            int i11 = (iELbhX59K << 1) + 1;
            Object[] objArr = this.aXYSYCVY;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iELbhX59K;
        int[] iArr = this.eszJ2B0a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.eszJ2B0a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.aXYSYCVY, i13 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.aXYSYCVY = objArrCopyOf;
            if (i10 != this.eLbhX59K) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.eszJ2B0a;
            int i14 = i12 + 1;
            ArraysKt.copyInto(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.aXYSYCVY;
            ArraysKt.copyInto(objArr2, objArr2, i14 << 1, i12 << 1, this.eLbhX59K << 1);
        }
        int i15 = this.eLbhX59K;
        if (i10 == i15) {
            int[] iArr3 = this.eszJ2B0a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.aXYSYCVY;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.eLbhX59K = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K <= 0;
    }

    public final Object rjljd6i(int i10) {
        return this.aXYSYCVY[(i10 << 1) + 1];
    }

    public String toString() {
        if (osx7Pl0E()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.eLbhX59K * 28);
        sb2.append('{');
        int i10 = this.eLbhX59K;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object objDUI84 = dUI84(i11);
            if (objDUI84 != this) {
                sb2.append(objDUI84);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objRjljd6i = rjljd6i(i11);
            if (objRjljd6i != this) {
                sb2.append(objRjljd6i);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final int zDWsfFRp(Object obj) {
        return obj == null ? ivfTYNl() : eLbhX59K(obj, obj.hashCode());
    }

    public /* synthetic */ RFQ3AA8(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
