package androidx.collection;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AL02fFI implements Cloneable {
    public /* synthetic */ Object[] gmzPK;
    public /* synthetic */ boolean njNibPNp;
    public /* synthetic */ int[] vo5p9AUA;
    public /* synthetic */ int zYD7SXW6;

    public AL02fFI() {
        this(0, 1, null);
    }

    public void aXYSYCVY() {
        int i10 = this.zYD7SXW6;
        Object[] objArr = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.zYD7SXW6 = 0;
        this.njNibPNp = false;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AL02fFI clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        AL02fFI aL02fFI = (AL02fFI) objClone;
        aL02fFI.vo5p9AUA = (int[]) this.vo5p9AUA.clone();
        aL02fFI.gmzPK = (Object[]) this.gmzPK.clone();
        return aL02fFI;
    }

    public void eszJ2B0a(int i10, Object obj) {
        int i11 = this.zYD7SXW6;
        if (i11 != 0 && i10 <= this.vo5p9AUA[i11 - 1]) {
            uYRSwDm(i10, obj);
            return;
        }
        if (this.njNibPNp && i11 >= this.vo5p9AUA.length) {
            VX4rr.zDWsfFRp(this);
        }
        int i12 = this.zYD7SXW6;
        if (i12 >= this.vo5p9AUA.length) {
            int iIvfTYNl = z4fg5.MY3jR.ivfTYNl(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.vo5p9AUA, iIvfTYNl);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.vo5p9AUA = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.gmzPK, iIvfTYNl);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.gmzPK = objArrCopyOf;
        }
        this.vo5p9AUA[i12] = i10;
        this.gmzPK[i12] = obj;
        this.zYD7SXW6 = i12 + 1;
    }

    public Object ivfTYNl(int i10) {
        return VX4rr.eLbhX59K(this, i10);
    }

    public int jAM6dcNA() {
        if (this.njNibPNp) {
            VX4rr.zDWsfFRp(this);
        }
        return this.zYD7SXW6;
    }

    public void mTWLV(int i10) {
        if (this.gmzPK[i10] != VX4rr.eszJ2B0a) {
            this.gmzPK[i10] = VX4rr.eszJ2B0a;
            this.njNibPNp = true;
        }
    }

    public int oZ7qYn(int i10) {
        if (this.njNibPNp) {
            VX4rr.zDWsfFRp(this);
        }
        return z4fg5.MY3jR.eszJ2B0a(this.vo5p9AUA, this.zYD7SXW6, i10);
    }

    public final boolean osx7Pl0E() {
        return zPJpxWz();
    }

    public Object rJCQt16(int i10, Object obj) {
        int iOZ7qYn = oZ7qYn(i10);
        if (iOZ7qYn < 0) {
            return null;
        }
        Object[] objArr = this.gmzPK;
        Object obj2 = objArr[iOZ7qYn];
        objArr[iOZ7qYn] = obj;
        return obj2;
    }

    public int rjljd6i(Object obj) {
        if (this.njNibPNp) {
            VX4rr.zDWsfFRp(this);
        }
        int i10 = this.zYD7SXW6;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.gmzPK[i11] == obj) {
                return i11;
            }
        }
        return -1;
    }

    public Object rtsRj(int i10) {
        if (this.njNibPNp) {
            VX4rr.zDWsfFRp(this);
        }
        return this.gmzPK[i10];
    }

    public String toString() {
        if (jAM6dcNA() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.zYD7SXW6 * 28);
        sb2.append('{');
        int i10 = this.zYD7SXW6;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(uTIfLNK0(i11));
            sb2.append('=');
            Object objRtsRj = rtsRj(i11);
            if (objRtsRj != this) {
                sb2.append(objRtsRj);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    public int uTIfLNK0(int i10) {
        if (this.njNibPNp) {
            VX4rr.zDWsfFRp(this);
        }
        return this.vo5p9AUA[i10];
    }

    public void uYRSwDm(int i10, Object obj) {
        int iEszJ2B0a = z4fg5.MY3jR.eszJ2B0a(this.vo5p9AUA, this.zYD7SXW6, i10);
        if (iEszJ2B0a >= 0) {
            this.gmzPK[iEszJ2B0a] = obj;
            return;
        }
        int i11 = ~iEszJ2B0a;
        if (i11 < this.zYD7SXW6 && this.gmzPK[i11] == VX4rr.eszJ2B0a) {
            this.vo5p9AUA[i11] = i10;
            this.gmzPK[i11] = obj;
            return;
        }
        if (this.njNibPNp && this.zYD7SXW6 >= this.vo5p9AUA.length) {
            VX4rr.zDWsfFRp(this);
            i11 = ~z4fg5.MY3jR.eszJ2B0a(this.vo5p9AUA, this.zYD7SXW6, i10);
        }
        int i12 = this.zYD7SXW6;
        if (i12 >= this.vo5p9AUA.length) {
            int iIvfTYNl = z4fg5.MY3jR.ivfTYNl(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.vo5p9AUA, iIvfTYNl);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.vo5p9AUA = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.gmzPK, iIvfTYNl);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.gmzPK = objArrCopyOf;
        }
        int i13 = this.zYD7SXW6;
        if (i13 - i11 != 0) {
            int[] iArr = this.vo5p9AUA;
            int i14 = i11 + 1;
            ArraysKt.copyInto(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.gmzPK;
            ArraysKt.copyInto(objArr, objArr, i14, i11, this.zYD7SXW6);
        }
        this.vo5p9AUA[i11] = i10;
        this.gmzPK[i11] = obj;
        this.zYD7SXW6++;
    }

    public boolean zDWsfFRp(int i10) {
        return oZ7qYn(i10) >= 0;
    }

    public boolean zPJpxWz() {
        return jAM6dcNA() == 0;
    }

    public AL02fFI(int i10) {
        if (i10 == 0) {
            this.vo5p9AUA = z4fg5.MY3jR.eszJ2B0a;
            this.gmzPK = z4fg5.MY3jR.eLbhX59K;
        } else {
            int iIvfTYNl = z4fg5.MY3jR.ivfTYNl(i10);
            this.vo5p9AUA = new int[iIvfTYNl];
            this.gmzPK = new Object[iIvfTYNl];
        }
    }

    public /* synthetic */ AL02fFI(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
