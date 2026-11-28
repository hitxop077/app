package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.CpUzy;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends AAnYcst implements ltl6b3m.N1vNRFSd {
    public final int gmzPK;
    public final Object[] njNibPNp;
    public final Object[] vo5p9AUA;
    public final int zYD7SXW6;

    public N1vNRFSd(Object[] objArr, Object[] objArr2, int i10, int i11) {
        this.njNibPNp = objArr;
        this.vo5p9AUA = objArr2;
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        if (!(size() > 32)) {
            CpUzy.eszJ2B0a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        bb5cu.MY3jR.eszJ2B0a(size() - Bv3FS.zDWsfFRp(size()) <= RangesKt.coerceAtMost(objArr2.length, 32));
    }

    @Override // java.util.Collection, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd add(Object obj) {
        int size = size() - wtGiK9b();
        if (size >= 32) {
            return sMxPLer(this.njNibPNp, this.vo5p9AUA, Bv3FS.eLbhX59K(obj));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.vo5p9AUA, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size] = obj;
        return new N1vNRFSd(this.njNibPNp, objArrCopyOf, size() + 1, this.zYD7SXW6);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public final Object[] c1pvtY(Object[] objArr, int i10, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iEszJ2B0a = Bv3FS.eszJ2B0a(size() - 1, i10);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            if (objArrCopyOf == null) {
                objArrCopyOf = new Object[32];
            }
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i10 == 5) {
            objArrCopyOf[iEszJ2B0a] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iEszJ2B0a] = c1pvtY((Object[]) objArrCopyOf[iEszJ2B0a], i10 - 5, objArr2);
        return objArrCopyOf;
    }

    @Override // ltl6b3m.N1vNRFSd
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public XbU7b builder() {
        return new XbU7b(this, this.njNibPNp, this.vo5p9AUA, this.zYD7SXW6);
    }

    public final Object[] eImdmIyv(Object[] objArr, int i10, int i11, LNd998w lNd998w) {
        Object[] objArrCopyOf;
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11, i10);
        if (i10 == 0) {
            if (iEszJ2B0a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt.copyInto(objArr, objArrCopyOf, iEszJ2B0a, iEszJ2B0a + 1, 32);
            objArrCopyOf[31] = lNd998w.eszJ2B0a();
            lNd998w.aXYSYCVY(objArr[iEszJ2B0a]);
            return objArrCopyOf;
        }
        int iEszJ2B0a2 = objArr[31] == null ? Bv3FS.eszJ2B0a(wtGiK9b() - 1, i10) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i12 = i10 - 5;
        int i13 = iEszJ2B0a + 1;
        if (i13 <= iEszJ2B0a2) {
            while (true) {
                Object obj = objArrCopyOf2[iEszJ2B0a2];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iEszJ2B0a2] = eImdmIyv((Object[]) obj, i12, 0, lNd998w);
                if (iEszJ2B0a2 == i13) {
                    break;
                }
                iEszJ2B0a2--;
            }
        }
        Object obj2 = objArrCopyOf2[iEszJ2B0a];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iEszJ2B0a] = eImdmIyv((Object[]) obj2, i12, i11, lNd998w);
        return objArrCopyOf2;
    }

    public final Object[] fk0tr(Object[] objArr, int i10, int i11, Object obj) {
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11, i10);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (i10 == 0) {
            objArrCopyOf[iEszJ2B0a] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iEszJ2B0a];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iEszJ2B0a] = fk0tr((Object[]) obj2, i10 - 5, i11, obj);
        return objArrCopyOf;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int i10) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        return ivfTYNl(i10)[i10 & 31];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.gmzPK;
    }

    public final Object[] ivfTYNl(int i10) {
        if (wtGiK9b() <= i10) {
            return this.vo5p9AUA;
        }
        Object[] objArr = this.njNibPNp;
        for (int i11 = this.zYD7SXW6; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[Bv3FS.eszJ2B0a(i10, i11)];
            Intrinsics.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        bb5cu.LNd998w.aXYSYCVY(i10, size());
        return new W7Cnq5(this.njNibPNp, this.vo5p9AUA, i10, size(), (this.zYD7SXW6 / 5) + 1);
    }

    public final ltl6b3m.N1vNRFSd mTWLV(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                Intrinsics.checkNotNullExpressionValue(objArr, "copyOf(this, newSize)");
            }
            return new JQAVH(objArr);
        }
        LNd998w lNd998w = new LNd998w(null);
        Object[] objArrYxejkub = yxejkub(objArr, i11, i10 - 1, lNd998w);
        Intrinsics.checkNotNull(objArrYxejkub);
        Object objEszJ2B0a = lNd998w.eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objEszJ2B0a;
        if (objArrYxejkub[1] != null) {
            return new N1vNRFSd(objArrYxejkub, objArr2, i10, i11);
        }
        Object obj = objArrYxejkub[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new N1vNRFSd((Object[]) obj, objArr2, i10, i11 - 5);
    }

    public final ltl6b3m.N1vNRFSd nyeBEo(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        bb5cu.MY3jR.eszJ2B0a(i12 < size);
        if (size == 1) {
            return mTWLV(objArr, i10, i11);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.vo5p9AUA, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int i13 = size - 1;
        if (i12 < i13) {
            ArraysKt.copyInto(this.vo5p9AUA, objArrCopyOf, i12, i12 + 1, size);
        }
        objArrCopyOf[i13] = null;
        return new N1vNRFSd(objArr, objArrCopyOf, (i10 + size) - 1, i11);
    }

    @Override // ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd pRC4y(int i10) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        int iWtGiK9b = wtGiK9b();
        return i10 >= iWtGiK9b ? nyeBEo(this.njNibPNp, iWtGiK9b, this.zYD7SXW6, i10 - iWtGiK9b) : nyeBEo(eImdmIyv(this.njNibPNp, this.zYD7SXW6, i10, new LNd998w(this.vo5p9AUA[0])), iWtGiK9b, this.zYD7SXW6, 0);
    }

    public final N1vNRFSd q1ORKN(Object[] objArr, int i10, Object obj) {
        int size = size() - wtGiK9b();
        Object[] objArrCopyOf = Arrays.copyOf(this.vo5p9AUA, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (size < 32) {
            ArraysKt.copyInto(this.vo5p9AUA, objArrCopyOf, i10 + 1, i10, size);
            objArrCopyOf[i10] = obj;
            return new N1vNRFSd(objArr, objArrCopyOf, size() + 1, this.zYD7SXW6);
        }
        Object[] objArr2 = this.vo5p9AUA;
        Object obj2 = objArr2[31];
        ArraysKt.copyInto(objArr2, objArrCopyOf, i10 + 1, i10, size - 1);
        objArrCopyOf[i10] = obj;
        return sMxPLer(objArr, objArrCopyOf, Bv3FS.eLbhX59K(obj2));
    }

    public final Object[] qLLw0g(Object[] objArr, int i10, int i11, Object obj, LNd998w lNd998w) {
        Object[] objArrCopyOf;
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11, i10);
        if (i10 == 0) {
            if (iEszJ2B0a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt.copyInto(objArr, objArrCopyOf, iEszJ2B0a + 1, iEszJ2B0a, 31);
            lNd998w.aXYSYCVY(objArr[31]);
            objArrCopyOf[iEszJ2B0a] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i12 = i10 - 5;
        Object obj2 = objArr[iEszJ2B0a];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iEszJ2B0a] = qLLw0g((Object[]) obj2, i12, i11, obj, lNd998w);
        while (true) {
            iEszJ2B0a++;
            if (iEszJ2B0a >= 32 || objArrCopyOf2[iEszJ2B0a] == null) {
                break;
            }
            Object obj3 = objArr[iEszJ2B0a];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iEszJ2B0a] = qLLw0g((Object[]) obj3, i12, 0, lNd998w.eszJ2B0a(), lNd998w);
        }
        return objArrCopyOf2;
    }

    public final N1vNRFSd sMxPLer(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.zYD7SXW6;
        if (size <= (1 << i10)) {
            return new N1vNRFSd(c1pvtY(objArr, i10, objArr2), objArr3, size() + 1, this.zYD7SXW6);
        }
        Object[] objArrELbhX59K = Bv3FS.eLbhX59K(objArr);
        int i11 = this.zYD7SXW6 + 5;
        return new N1vNRFSd(c1pvtY(objArrELbhX59K, i11, objArr2), objArr3, size() + 1, i11);
    }

    @Override // kotlin.collections.AbstractList, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd set(int i10, Object obj) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        if (wtGiK9b() > i10) {
            return new N1vNRFSd(fk0tr(this.njNibPNp, this.zYD7SXW6, i10, obj), this.vo5p9AUA, size(), this.zYD7SXW6);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.vo5p9AUA, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i10 & 31] = obj;
        return new N1vNRFSd(this.njNibPNp, objArrCopyOf, size(), this.zYD7SXW6);
    }

    @Override // ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd sxIF4R1(Function1 function1) {
        XbU7b xbU7bBuilder = builder();
        xbU7bBuilder.wZvYQ(function1);
        return xbU7bBuilder.build();
    }

    public final int wtGiK9b() {
        return Bv3FS.zDWsfFRp(size());
    }

    public final Object[] yxejkub(Object[] objArr, int i10, int i11, LNd998w lNd998w) {
        Object[] objArrYxejkub;
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11, i10);
        if (i10 == 5) {
            lNd998w.aXYSYCVY(objArr[iEszJ2B0a]);
            objArrYxejkub = null;
        } else {
            Object obj = objArr[iEszJ2B0a];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrYxejkub = yxejkub((Object[]) obj, i10 - 5, i11, lNd998w);
        }
        if (objArrYxejkub == null && iEszJ2B0a == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iEszJ2B0a] = objArrYxejkub;
        return objArrCopyOf;
    }

    @Override // java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd add(int i10, Object obj) {
        bb5cu.LNd998w.aXYSYCVY(i10, size());
        if (i10 == size()) {
            return add(obj);
        }
        int iWtGiK9b = wtGiK9b();
        if (i10 >= iWtGiK9b) {
            return q1ORKN(this.njNibPNp, i10 - iWtGiK9b, obj);
        }
        LNd998w lNd998w = new LNd998w(null);
        return q1ORKN(qLLw0g(this.njNibPNp, this.zYD7SXW6, i10, obj, lNd998w), 0, lNd998w.eszJ2B0a());
    }
}
