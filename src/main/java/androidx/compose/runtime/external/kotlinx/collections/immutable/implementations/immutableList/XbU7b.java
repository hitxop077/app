package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.CpUzy;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends AbstractMutableList implements ltl6b3m.N1vNRFSd.MY3jR {
    public Object[] fdmP9GD;
    public Object[] gmzPK;
    public ltl6b3m.N1vNRFSd njNibPNp;
    public int pz7TsV;
    public Object[] vo5p9AUA;
    public Object[] vskcqLTQ;
    public bb5cu.N1vNRFSd xINpNt2d = new bb5cu.N1vNRFSd();
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Collection<Object> $elements;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Collection<Object> collection) {
            super(1);
            this.$elements = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(this.$elements.contains(obj));
        }
    }

    public XbU7b(ltl6b3m.N1vNRFSd n1vNRFSd, Object[] objArr, Object[] objArr2, int i10) {
        this.njNibPNp = n1vNRFSd;
        this.vo5p9AUA = objArr;
        this.gmzPK = objArr2;
        this.zYD7SXW6 = i10;
        this.fdmP9GD = this.vo5p9AUA;
        this.vskcqLTQ = this.gmzPK;
        this.pz7TsV = this.njNibPNp.size();
    }

    private final Object[] akPTh9t(Object[] objArr, int i10, int i11, LNd998w lNd998w) {
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iEszJ2B0a];
            Object[] objArrCopyInto = ArraysKt.copyInto(objArr, wtGiK9b(objArr), iEszJ2B0a, iEszJ2B0a + 1, 32);
            objArrCopyInto[31] = lNd998w.eszJ2B0a();
            lNd998w.aXYSYCVY(obj);
            return objArrCopyInto;
        }
        int iEszJ2B0a2 = objArr[31] == null ? Bv3FS.eszJ2B0a(pXVfQS() - 1, i10) : 31;
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        int i12 = i10 - 5;
        int i13 = iEszJ2B0a + 1;
        if (i13 <= iEszJ2B0a2) {
            while (true) {
                Object obj2 = objArrWtGiK9b[iEszJ2B0a2];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrWtGiK9b[iEszJ2B0a2] = akPTh9t((Object[]) obj2, i12, 0, lNd998w);
                if (iEszJ2B0a2 == i13) {
                    break;
                }
                iEszJ2B0a2--;
            }
        }
        Object obj3 = objArrWtGiK9b[iEszJ2B0a];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrWtGiK9b[iEszJ2B0a] = akPTh9t((Object[]) obj3, i12, i11, lNd998w);
        return objArrWtGiK9b;
    }

    private final Object[] eLbhX59K(int i10) {
        if (pXVfQS() <= i10) {
            return this.vskcqLTQ;
        }
        Object[] objArr = this.fdmP9GD;
        Intrinsics.checkNotNull(objArr);
        for (int i11 = this.zYD7SXW6; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[Bv3FS.eszJ2B0a(i10, i11)];
            Intrinsics.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] myMyVU(Object[] objArr, int i10, int i11, LNd998w lNd998w) {
        Object[] objArrMyMyVU;
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11 - 1, i10);
        if (i10 == 5) {
            lNd998w.aXYSYCVY(objArr[iEszJ2B0a]);
            objArrMyMyVU = null;
        } else {
            Object obj = objArr[iEszJ2B0a];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrMyMyVU = myMyVU((Object[]) obj, i10 - 5, i11, lNd998w);
        }
        if (objArrMyMyVU == null && iEszJ2B0a == 0) {
            return null;
        }
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        objArrWtGiK9b[iEszJ2B0a] = objArrMyMyVU;
        return objArrWtGiK9b;
    }

    private final int pXVfQS() {
        if (size() <= 32) {
            return 0;
        }
        return Bv3FS.zDWsfFRp(size());
    }

    private final Object[] sMxPLer(Object[] objArr, int i10, int i11, Object obj, LNd998w lNd998w) {
        Object obj2;
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11, i10);
        if (i10 == 0) {
            lNd998w.aXYSYCVY(objArr[31]);
            Object[] objArrCopyInto = ArraysKt.copyInto(objArr, wtGiK9b(objArr), iEszJ2B0a + 1, iEszJ2B0a, 31);
            objArrCopyInto[iEszJ2B0a] = obj;
            return objArrCopyInto;
        }
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrWtGiK9b[iEszJ2B0a];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrWtGiK9b[iEszJ2B0a] = sMxPLer((Object[]) obj3, i12, i11, obj, lNd998w);
        while (true) {
            iEszJ2B0a++;
            if (iEszJ2B0a >= 32 || (obj2 = objArrWtGiK9b[iEszJ2B0a]) == null) {
                break;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrWtGiK9b[iEszJ2B0a] = sMxPLer((Object[]) obj2, i12, 0, lNd998w.eszJ2B0a(), lNd998w);
        }
        return objArrWtGiK9b;
    }

    public final Object[] aNB31q(Object[] objArr, int i10, Object[][] objArr2) {
        Iterator it2 = ArrayIteratorKt.iterator(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.zYD7SXW6;
        Object[] objArrYdGaB1bU = i11 < (1 << i12) ? ydGaB1bU(objArr, i10, i12, it2) : wtGiK9b(objArr);
        while (it2.hasNext()) {
            this.zYD7SXW6 += 5;
            objArrYdGaB1bU = ceTXybVl(objArrYdGaB1bU);
            int i13 = this.zYD7SXW6;
            ydGaB1bU(objArrYdGaB1bU, 1 << i13, i13, it2);
        }
        return objArrYdGaB1bU;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iGbFHS2 = gbFHS2();
        if (iGbFHS2 < 32) {
            Object[] objArrWtGiK9b = wtGiK9b(this.vskcqLTQ);
            objArrWtGiK9b[iGbFHS2] = obj;
            this.vskcqLTQ = objArrWtGiK9b;
            this.pz7TsV = size() + 1;
        } else {
            fIz14cTt(this.fdmP9GD, this.vskcqLTQ, ceTXybVl(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iGbFHS2 = gbFHS2();
        Iterator it2 = collection.iterator();
        if (32 - iGbFHS2 >= collection.size()) {
            this.vskcqLTQ = ivfTYNl(wtGiK9b(this.vskcqLTQ), iGbFHS2, it2);
            this.pz7TsV = size() + collection.size();
        } else {
            int size = ((collection.size() + iGbFHS2) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = ivfTYNl(wtGiK9b(this.vskcqLTQ), iGbFHS2, it2);
            for (int i10 = 1; i10 < size; i10++) {
                objArr[i10] = ivfTYNl(egsKh(), 0, it2);
            }
            this.fdmP9GD = aNB31q(this.fdmP9GD, pXVfQS(), objArr);
            this.vskcqLTQ = ivfTYNl(egsKh(), 0, it2);
            this.pz7TsV = size() + collection.size();
        }
        return true;
    }

    public final Object[] baBvqf(Object[] objArr, int i10, int i11, Object obj, LNd998w lNd998w) {
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i11, i10);
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        if (i10 != 0) {
            Object obj2 = objArrWtGiK9b[iEszJ2B0a];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrWtGiK9b[iEszJ2B0a] = baBvqf((Object[]) obj2, i10 - 5, i11, obj, lNd998w);
            return objArrWtGiK9b;
        }
        if (objArrWtGiK9b != objArr) {
            ((AbstractList) this).modCount++;
        }
        lNd998w.aXYSYCVY(objArrWtGiK9b[iEszJ2B0a]);
        objArrWtGiK9b[iEszJ2B0a] = obj;
        return objArrWtGiK9b;
    }

    @Override // ltl6b3m.N1vNRFSd.MY3jR
    public ltl6b3m.N1vNRFSd build() {
        ltl6b3m.N1vNRFSd n1vNRFSd;
        if (this.fdmP9GD == this.vo5p9AUA && this.vskcqLTQ == this.gmzPK) {
            n1vNRFSd = this.njNibPNp;
        } else {
            this.xINpNt2d = new bb5cu.N1vNRFSd();
            Object[] objArr = this.fdmP9GD;
            this.vo5p9AUA = objArr;
            Object[] objArr2 = this.vskcqLTQ;
            this.gmzPK = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.fdmP9GD;
                Intrinsics.checkNotNull(objArr3);
                n1vNRFSd = new N1vNRFSd(objArr3, this.vskcqLTQ, size(), this.zYD7SXW6);
            } else if (objArr2.length == 0) {
                n1vNRFSd = Bv3FS.aXYSYCVY();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.vskcqLTQ, size());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                n1vNRFSd = new JQAVH(objArrCopyOf);
            }
        }
        this.njNibPNp = n1vNRFSd;
        return n1vNRFSd;
    }

    public final boolean bzHsCEa(Function1 function1) {
        Object[] objArrYdGaB1bU;
        int iGbFHS2 = gbFHS2();
        LNd998w lNd998w = new LNd998w(null);
        if (this.fdmP9GD == null) {
            return kOOHmYh(function1, iGbFHS2, lNd998w) != iGbFHS2;
        }
        ListIterator listIteratorNyeBEo = nyeBEo(0);
        int iYiLiUsMh = 32;
        while (iYiLiUsMh == 32 && listIteratorNyeBEo.hasNext()) {
            iYiLiUsMh = yiLiUsMh(function1, (Object[]) listIteratorNyeBEo.next(), 32, lNd998w);
        }
        if (iYiLiUsMh == 32) {
            bb5cu.MY3jR.eszJ2B0a(!listIteratorNyeBEo.hasNext());
            int iKOOHmYh = kOOHmYh(function1, iGbFHS2, lNd998w);
            if (iKOOHmYh == 0) {
                sgXstV(this.fdmP9GD, size(), this.zYD7SXW6);
            }
            return iKOOHmYh != iGbFHS2;
        }
        int iPreviousIndex = listIteratorNyeBEo.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iHOK23P5 = iYiLiUsMh;
        while (listIteratorNyeBEo.hasNext()) {
            iHOK23P5 = hOK23P5(function1, (Object[]) listIteratorNyeBEo.next(), 32, iHOK23P5, lNd998w, arrayList2, arrayList);
        }
        int iHOK23P6 = hOK23P5(function1, this.vskcqLTQ, iGbFHS2, iHOK23P5, lNd998w, arrayList2, arrayList);
        Object objEszJ2B0a = lNd998w.eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objEszJ2B0a;
        ArraysKt.fill(objArr, (Object) null, iHOK23P6, 32);
        if (arrayList.isEmpty()) {
            objArrYdGaB1bU = this.fdmP9GD;
            Intrinsics.checkNotNull(objArrYdGaB1bU);
        } else {
            objArrYdGaB1bU = ydGaB1bU(this.fdmP9GD, iPreviousIndex, this.zYD7SXW6, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.fdmP9GD = dhljW(objArrYdGaB1bU, size);
        this.vskcqLTQ = objArr;
        this.pz7TsV = size + iHOK23P6;
        return true;
    }

    public final void c1pvtY(Object[] objArr, int i10, Object obj) {
        int iGbFHS2 = gbFHS2();
        Object[] objArrWtGiK9b = wtGiK9b(this.vskcqLTQ);
        if (iGbFHS2 < 32) {
            ArraysKt.copyInto(this.vskcqLTQ, objArrWtGiK9b, i10 + 1, i10, iGbFHS2);
            objArrWtGiK9b[i10] = obj;
            this.fdmP9GD = objArr;
            this.vskcqLTQ = objArrWtGiK9b;
            this.pz7TsV = size() + 1;
            return;
        }
        Object[] objArr2 = this.vskcqLTQ;
        Object obj2 = objArr2[31];
        ArraysKt.copyInto(objArr2, objArrWtGiK9b, i10 + 1, i10, 31);
        objArrWtGiK9b[i10] = obj;
        fIz14cTt(objArr, objArrWtGiK9b, ceTXybVl(obj2));
    }

    public final Object[] ceTXybVl(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.xINpNt2d;
        return objArr;
    }

    public final Object[] d3penA(Object[] objArr, int i10, int i11) {
        if (!(i11 >= 0)) {
            CpUzy.eszJ2B0a("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i10, i11);
        Object obj = objArr[iEszJ2B0a];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objD3penA = d3penA((Object[]) obj, i10, i11 - 5);
        if (iEszJ2B0a < 31) {
            int i12 = iEszJ2B0a + 1;
            if (objArr[i12] != null) {
                if (eImdmIyv(objArr)) {
                    ArraysKt.fill(objArr, (Object) null, i12, 32);
                }
                objArr = ArraysKt.copyInto(objArr, egsKh(), 0, 0, i12);
            }
        }
        if (objD3penA == objArr[iEszJ2B0a]) {
            return objArr;
        }
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        objArrWtGiK9b[iEszJ2B0a] = objD3penA;
        return objArrWtGiK9b;
    }

    public final int dUI84() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] dhljW(Object[] objArr, int i10) {
        if (!((i10 & 31) == 0)) {
            CpUzy.eszJ2B0a("invalid size");
        }
        if (i10 == 0) {
            this.zYD7SXW6 = 0;
            return null;
        }
        int i11 = i10 - 1;
        while (true) {
            int i12 = this.zYD7SXW6;
            if ((i11 >> i12) != 0) {
                return d3penA(objArr, i11, i12);
            }
            this.zYD7SXW6 = i12 - 5;
            Object[] objArr2 = objArr[0];
            Intrinsics.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
    }

    public final boolean eImdmIyv(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.xINpNt2d;
    }

    public final Object[] egsKh() {
        Object[] objArr = new Object[33];
        objArr[32] = this.xINpNt2d;
        return objArr;
    }

    public final void fIz14cTt(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.zYD7SXW6;
        if (size > (1 << i10)) {
            this.fdmP9GD = sVizei(ceTXybVl(objArr), objArr2, this.zYD7SXW6 + 5);
            this.vskcqLTQ = objArr3;
            this.zYD7SXW6 += 5;
            this.pz7TsV = size() + 1;
            return;
        }
        if (objArr == null) {
            this.fdmP9GD = objArr2;
            this.vskcqLTQ = objArr3;
            this.pz7TsV = size() + 1;
        } else {
            this.fdmP9GD = sVizei(objArr, objArr2, i10);
            this.vskcqLTQ = objArr3;
            this.pz7TsV = size() + 1;
        }
    }

    public final Object[] fk0tr(Object[] objArr, int i10) {
        return eImdmIyv(objArr) ? ArraysKt.copyInto(objArr, objArr, i10, 0, 32 - i10) : ArraysKt.copyInto(objArr, egsKh(), i10, 0, 32 - i10);
    }

    public final int gbFHS2() {
        return supclA(size());
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        return eLbhX59K(i10)[i10 & 31];
    }

    @Override // kotlin.collections.AbstractMutableList
    public int getSize() {
        return this.pz7TsV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hOK23P5(Function1 function1, Object[] objArr, int i10, int i11, LNd998w lNd998w, List list, List list2) {
        if (eImdmIyv(objArr)) {
            list.add(objArr);
        }
        Object objEszJ2B0a = lNd998w.eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objEszJ2B0a;
        Object[] objArrEgsKh = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                if (i11 == 32) {
                    objArrEgsKh = !list.isEmpty() ? (Object[]) list.remove(list.size() - 1) : egsKh();
                    i11 = 0;
                }
                objArrEgsKh[i11] = obj;
                i11++;
            }
        }
        lNd998w.aXYSYCVY(objArrEgsKh);
        if (objArr2 != lNd998w.eszJ2B0a()) {
            list2.add(objArr2);
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    public final Object[] ivfTYNl(Object[] objArr, int i10, Iterator it2) {
        while (i10 < 32 && it2.hasNext()) {
            objArr[i10] = it2.next();
            i10++;
        }
        return objArr;
    }

    public final int kOOHmYh(Function1 function1, int i10, LNd998w lNd998w) {
        int iYiLiUsMh = yiLiUsMh(function1, this.vskcqLTQ, i10, lNd998w);
        if (iYiLiUsMh == i10) {
            bb5cu.MY3jR.eszJ2B0a(lNd998w.eszJ2B0a() == this.vskcqLTQ);
            return i10;
        }
        Object objEszJ2B0a = lNd998w.eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objEszJ2B0a;
        ArraysKt.fill(objArr, (Object) null, iYiLiUsMh, i10);
        this.vskcqLTQ = objArr;
        this.pz7TsV = size() - (i10 - iYiLiUsMh);
        return iYiLiUsMh;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    public final void mTWLV(Collection collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        Object[] objArr3;
        if (this.fdmP9GD == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        Object[] objArrZlPyDfl = zlPyDfl(i13, i11, objArr, i12, objArr2);
        int iPXVfQS = i12 - (((pXVfQS() >> 5) - 1) - i13);
        if (iPXVfQS < i12) {
            Object[] objArr4 = objArr[iPXVfQS];
            Intrinsics.checkNotNull(objArr4);
            objArr3 = objArr4;
        } else {
            objArr3 = objArr2;
        }
        oFBLnx7(collection, i10, objArrZlPyDfl, 32, objArr, iPXVfQS, objArr3);
    }

    public final ListIterator nyeBEo(int i10) {
        Object[] objArr = this.fdmP9GD;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iPXVfQS = pXVfQS() >> 5;
        bb5cu.LNd998w.aXYSYCVY(i10, iPXVfQS);
        int i11 = this.zYD7SXW6;
        return i11 == 0 ? new HicDZW(objArr, i10) : new Lx1jI(objArr, i10, iPXVfQS, i11 / 5);
    }

    public final void oFBLnx7(Collection collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrEgsKh;
        if (!(i12 >= 1)) {
            CpUzy.eszJ2B0a("requires at least one nullBuffer");
        }
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        objArr2[0] = objArrWtGiK9b;
        int i13 = i10 & 31;
        int size = ((i10 + collection.size()) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            ArraysKt.copyInto(objArrWtGiK9b, objArr3, size + 1, i13, i11);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrEgsKh = objArrWtGiK9b;
            } else {
                objArrEgsKh = egsKh();
                i12--;
                objArr2[i12] = objArrEgsKh;
            }
            int i16 = i11 - i15;
            ArraysKt.copyInto(objArrWtGiK9b, objArr3, 0, i16, i11);
            ArraysKt.copyInto(objArrWtGiK9b, objArrEgsKh, size + 1, i13, i16);
            objArr3 = objArrEgsKh;
        }
        Iterator it2 = collection.iterator();
        ivfTYNl(objArrWtGiK9b, i13, it2);
        for (int i17 = 1; i17 < i12; i17++) {
            objArr2[i17] = ivfTYNl(egsKh(), 0, it2);
        }
        ivfTYNl(objArr3, 0, it2);
    }

    public final Object oqgjooY(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        bb5cu.MY3jR.eszJ2B0a(i12 < size);
        if (size == 1) {
            Object obj = this.vskcqLTQ[0];
            sgXstV(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.vskcqLTQ;
        Object obj2 = objArr2[i12];
        Object[] objArrCopyInto = ArraysKt.copyInto(objArr2, wtGiK9b(objArr2), i12, i12 + 1, size);
        objArrCopyInto[size - 1] = null;
        this.fdmP9GD = objArr;
        this.vskcqLTQ = objArrCopyInto;
        this.pz7TsV = (i10 + size) - 1;
        this.zYD7SXW6 = i11;
        return obj2;
    }

    public final int q1ORKN() {
        return this.zYD7SXW6;
    }

    public final Object[] qLLw0g() {
        return this.fdmP9GD;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        return wZvYQ(new MY3jR(collection));
    }

    @Override // kotlin.collections.AbstractMutableList
    public Object removeAt(int i10) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        ((AbstractList) this).modCount++;
        int iPXVfQS = pXVfQS();
        if (i10 >= iPXVfQS) {
            return oqgjooY(this.fdmP9GD, iPXVfQS, this.zYD7SXW6, i10 - iPXVfQS);
        }
        LNd998w lNd998w = new LNd998w(this.vskcqLTQ[0]);
        Object[] objArr = this.fdmP9GD;
        Intrinsics.checkNotNull(objArr);
        oqgjooY(akPTh9t(objArr, this.zYD7SXW6, i10, lNd998w), iPXVfQS, this.zYD7SXW6, 0);
        return lNd998w.eszJ2B0a();
    }

    public final Object[] sVizei(Object[] objArr, Object[] objArr2, int i10) {
        int iEszJ2B0a = Bv3FS.eszJ2B0a(size() - 1, i10);
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        if (i10 == 5) {
            objArrWtGiK9b[iEszJ2B0a] = objArr2;
            return objArrWtGiK9b;
        }
        objArrWtGiK9b[iEszJ2B0a] = sVizei((Object[]) objArrWtGiK9b[iEszJ2B0a], objArr2, i10 - 5);
        return objArrWtGiK9b;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        if (pXVfQS() > i10) {
            LNd998w lNd998w = new LNd998w(null);
            Object[] objArr = this.fdmP9GD;
            Intrinsics.checkNotNull(objArr);
            this.fdmP9GD = baBvqf(objArr, this.zYD7SXW6, i10, obj, lNd998w);
            return lNd998w.eszJ2B0a();
        }
        Object[] objArrWtGiK9b = wtGiK9b(this.vskcqLTQ);
        if (objArrWtGiK9b != this.vskcqLTQ) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        Object obj2 = objArrWtGiK9b[i11];
        objArrWtGiK9b[i11] = obj;
        this.vskcqLTQ = objArrWtGiK9b;
        return obj2;
    }

    public final void sgXstV(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.fdmP9GD = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.vskcqLTQ = objArr;
            this.pz7TsV = i10;
            this.zYD7SXW6 = i11;
            return;
        }
        LNd998w lNd998w = new LNd998w(null);
        Intrinsics.checkNotNull(objArr);
        Object[] objArrMyMyVU = myMyVU(objArr, i11, i10, lNd998w);
        Intrinsics.checkNotNull(objArrMyMyVU);
        Object objEszJ2B0a = lNd998w.eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.vskcqLTQ = (Object[]) objEszJ2B0a;
        this.pz7TsV = i10;
        if (objArrMyMyVU[1] == null) {
            this.fdmP9GD = (Object[]) objArrMyMyVU[0];
            this.zYD7SXW6 = i11 - 5;
        } else {
            this.fdmP9GD = objArrMyMyVU;
            this.zYD7SXW6 = i11;
        }
    }

    public final int supclA(int i10) {
        return i10 <= 32 ? i10 : i10 - Bv3FS.zDWsfFRp(i10);
    }

    public final boolean wZvYQ(Function1 function1) {
        boolean zBzHsCEa = bzHsCEa(function1);
        if (zBzHsCEa) {
            ((AbstractList) this).modCount++;
        }
        return zBzHsCEa;
    }

    public final Object[] wtGiK9b(Object[] objArr) {
        if (objArr == null) {
            return egsKh();
        }
        return eImdmIyv(objArr) ? objArr : ArraysKt.copyInto$default(objArr, egsKh(), 0, 0, RangesKt.coerceAtMost(objArr.length, 32), 6, (Object) null);
    }

    public final Object[] ydGaB1bU(Object[] objArr, int i10, int i11, Iterator it2) {
        if (!it2.hasNext()) {
            CpUzy.eszJ2B0a("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            CpUzy.eszJ2B0a("negative shift");
        }
        if (i11 == 0) {
            return (Object[]) it2.next();
        }
        Object[] objArrWtGiK9b = wtGiK9b(objArr);
        int iEszJ2B0a = Bv3FS.eszJ2B0a(i10, i11);
        int i12 = i11 - 5;
        objArrWtGiK9b[iEszJ2B0a] = ydGaB1bU((Object[]) objArrWtGiK9b[iEszJ2B0a], i10, i12, it2);
        while (true) {
            iEszJ2B0a++;
            if (iEszJ2B0a >= 32 || !it2.hasNext()) {
                break;
            }
            objArrWtGiK9b[iEszJ2B0a] = ydGaB1bU((Object[]) objArrWtGiK9b[iEszJ2B0a], 0, i12, it2);
        }
        return objArrWtGiK9b;
    }

    public final int yiLiUsMh(Function1 function1, Object[] objArr, int i10, LNd998w lNd998w) {
        Object[] objArrWtGiK9b = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z10) {
                    objArrWtGiK9b = wtGiK9b(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrWtGiK9b[i11] = obj;
                i11++;
            }
        }
        lNd998w.aXYSYCVY(objArrWtGiK9b);
        return i11;
    }

    public final Object[] yxejkub() {
        return this.vskcqLTQ;
    }

    public final Object[] zlPyDfl(int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.fdmP9GD == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator listIteratorNyeBEo = nyeBEo(pXVfQS() >> 5);
        while (listIteratorNyeBEo.previousIndex() != i10) {
            Object[] objArr3 = (Object[]) listIteratorNyeBEo.previous();
            ArraysKt.copyInto(objArr3, objArr2, 0, 32 - i11, 32);
            objArr2 = fk0tr(objArr3, i11);
            i12--;
            objArr[i12] = objArr2;
        }
        return (Object[]) listIteratorNyeBEo.previous();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        bb5cu.LNd998w.aXYSYCVY(i10, size());
        return new GU39Hcg(this, i10);
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        bb5cu.LNd998w.aXYSYCVY(i10, size());
        if (i10 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iPXVfQS = pXVfQS();
        if (i10 >= iPXVfQS) {
            c1pvtY(this.fdmP9GD, i10 - iPXVfQS, obj);
            return;
        }
        LNd998w lNd998w = new LNd998w(null);
        Object[] objArr = this.fdmP9GD;
        Intrinsics.checkNotNull(objArr);
        c1pvtY(sMxPLer(objArr, this.zYD7SXW6, i10, obj, lNd998w), 0, lNd998w.eszJ2B0a());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        XbU7b xbU7b;
        Collection collection2;
        Object[] objArrCopyInto;
        Object[][] objArr;
        bb5cu.LNd998w.aXYSYCVY(i10, size());
        if (i10 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = (((size() - i11) + collection.size()) - 1) / 32;
        if (size == 0) {
            bb5cu.MY3jR.eszJ2B0a(i10 >= pXVfQS());
            int i12 = i10 & 31;
            int size2 = ((i10 + collection.size()) - 1) & 31;
            Object[] objArr2 = this.vskcqLTQ;
            Object[] objArrCopyInto2 = ArraysKt.copyInto(objArr2, wtGiK9b(objArr2), size2 + 1, i12, gbFHS2());
            ivfTYNl(objArrCopyInto2, i12, collection.iterator());
            this.vskcqLTQ = objArrCopyInto2;
            this.pz7TsV = size() + collection.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iGbFHS2 = gbFHS2();
        int iSupclA = supclA(size() + collection.size());
        if (i10 >= pXVfQS()) {
            objArrCopyInto = egsKh();
            objArr = objArr3;
            xbU7b = this;
            collection2 = collection;
            xbU7b.oFBLnx7(collection2, i10, this.vskcqLTQ, iGbFHS2, objArr, size, objArrCopyInto);
        } else {
            xbU7b = this;
            collection2 = collection;
            if (iSupclA > iGbFHS2) {
                int i13 = iSupclA - iGbFHS2;
                Object[] objArrFk0tr = fk0tr(xbU7b.vskcqLTQ, i13);
                xbU7b.mTWLV(collection2, i10, i13, objArr3, size, objArrFk0tr);
                objArr = objArr3;
                objArrCopyInto = objArrFk0tr;
            } else {
                int i14 = iGbFHS2 - iSupclA;
                objArrCopyInto = ArraysKt.copyInto(xbU7b.vskcqLTQ, egsKh(), 0, i14, iGbFHS2);
                int i15 = 32 - i14;
                Object[] objArrFk0tr2 = fk0tr(xbU7b.vskcqLTQ, i15);
                int i16 = size - 1;
                objArr3[i16] = objArrFk0tr2;
                xbU7b.mTWLV(collection2, i10, i15, objArr3, i16, objArrFk0tr2);
                collection2 = collection2;
                objArr = objArr3;
                xbU7b = xbU7b;
            }
        }
        xbU7b.fdmP9GD = aNB31q(xbU7b.fdmP9GD, i11, objArr);
        xbU7b.vskcqLTQ = objArrCopyInto;
        xbU7b.pz7TsV = size() + collection2.size();
        return true;
    }
}
