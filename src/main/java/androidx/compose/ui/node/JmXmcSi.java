package androidx.compose.ui.node;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements List, KMappedMarker {
    public int zYD7SXW6;
    public Object[] njNibPNp = new Object[16];
    public long[] vo5p9AUA = new long[16];
    public int gmzPK = -1;
    public boolean xINpNt2d = true;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements List, KMappedMarker {
        public final int njNibPNp;
        public final int vo5p9AUA;

        public AAnYcst(int i10, int i11) {
            this.njNibPNp = i10;
            this.vo5p9AUA = i11;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i10, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof androidx.compose.ui.JQAVH.RFQ3AA8) {
                return eLbhX59K((androidx.compose.ui.JQAVH.RFQ3AA8) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!contains((androidx.compose.ui.JQAVH.RFQ3AA8) it2.next())) {
                    return false;
                }
            }
            return true;
        }

        public int dUI84() {
            return this.vo5p9AUA - this.njNibPNp;
        }

        public boolean eLbhX59K(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
            return indexOf(rfq3aa8) != -1;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof androidx.compose.ui.JQAVH.RFQ3AA8) {
                return qLLw0g((androidx.compose.ui.JQAVH.RFQ3AA8) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            JmXmcSi jmXmcSi = JmXmcSi.this;
            int i10 = this.njNibPNp;
            return jmXmcSi.new MY3jR(i10, i10, this.vo5p9AUA);
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public androidx.compose.ui.JQAVH.RFQ3AA8 get(int i10) {
            Object obj = JmXmcSi.this.njNibPNp[i10 + this.njNibPNp];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (androidx.compose.ui.JQAVH.RFQ3AA8) obj;
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof androidx.compose.ui.JQAVH.RFQ3AA8) {
                return q1ORKN((androidx.compose.ui.JQAVH.RFQ3AA8) obj);
            }
            return -1;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            JmXmcSi jmXmcSi = JmXmcSi.this;
            int i10 = this.njNibPNp;
            return jmXmcSi.new MY3jR(i10, i10, this.vo5p9AUA);
        }

        public int q1ORKN(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
            int i10 = this.vo5p9AUA;
            int i11 = this.njNibPNp;
            if (i11 > i10) {
                return -1;
            }
            while (!Intrinsics.areEqual(JmXmcSi.this.njNibPNp[i10], rfq3aa8)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.njNibPNp;
        }

        public int qLLw0g(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
            int i10 = this.njNibPNp;
            int i11 = this.vo5p9AUA;
            if (i10 > i11) {
                return -1;
            }
            while (!Intrinsics.areEqual(JmXmcSi.this.njNibPNp[i10], rfq3aa8)) {
                if (i10 == i11) {
                    return -1;
                }
                i10++;
            }
            return i10 - this.njNibPNp;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object remove(int i10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return dUI84();
        }

        @Override // java.util.List
        public void sort(Comparator comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            JmXmcSi jmXmcSi = JmXmcSi.this;
            int i12 = this.njNibPNp;
            return jmXmcSi.new AAnYcst(i10 + i12, i12 + i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            JmXmcSi jmXmcSi = JmXmcSi.this;
            int i11 = this.njNibPNp;
            return jmXmcSi.new MY3jR(i10 + i11, i11, this.vo5p9AUA);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return CollectionToArray.toArray(this, objArr);
        }
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean c1pvtY() {
        return this.xINpNt2d;
    }

    public final boolean ceTXybVl(float f10, boolean z10) {
        if (this.gmzPK == CollectionsKt.getLastIndex(this)) {
            return true;
        }
        return Gyx10a.eszJ2B0a(mTWLV(), Jg4Z0Io9.eszJ2B0a(f10, z10)) > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.gmzPK = -1;
        myMyVU();
        this.xINpNt2d = true;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof androidx.compose.ui.JQAVH.RFQ3AA8) {
            return q1ORKN((androidx.compose.ui.JQAVH.RFQ3AA8) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains((androidx.compose.ui.JQAVH.RFQ3AA8) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public int d3penA(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        for (int lastIndex = CollectionsKt.getLastIndex(this); -1 < lastIndex; lastIndex--) {
            if (Intrinsics.areEqual(this.njNibPNp[lastIndex], rfq3aa8)) {
                return lastIndex;
            }
        }
        return -1;
    }

    public int eImdmIyv() {
        return this.zYD7SXW6;
    }

    public final void eLbhX59K() {
        this.gmzPK = size() - 1;
    }

    public int egsKh(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (lastIndex < 0) {
            return -1;
        }
        int i10 = 0;
        while (!Intrinsics.areEqual(this.njNibPNp[i10], rfq3aa8)) {
            if (i10 == lastIndex) {
                return -1;
            }
            i10++;
        }
        return i10;
    }

    public final void fk0tr(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, float f10, boolean z10, Function0 function0) {
        int i10 = this.gmzPK;
        this.gmzPK = i10 + 1;
        yxejkub();
        Object[] objArr = this.njNibPNp;
        int i11 = this.gmzPK;
        objArr[i11] = rfq3aa8;
        this.vo5p9AUA[i11] = Jg4Z0Io9.eszJ2B0a(f10, z10);
        myMyVU();
        function0.invoke();
        this.gmzPK = i10;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof androidx.compose.ui.JQAVH.RFQ3AA8) {
            return egsKh((androidx.compose.ui.JQAVH.RFQ3AA8) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new MY3jR(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof androidx.compose.ui.JQAVH.RFQ3AA8) {
            return d3penA((androidx.compose.ui.JQAVH.RFQ3AA8) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new MY3jR(this, 0, 0, 0, 7, null);
    }

    public final long mTWLV() {
        long jEszJ2B0a = Jg4Z0Io9.eszJ2B0a(Float.POSITIVE_INFINITY, false);
        int i10 = this.gmzPK + 1;
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (i10 <= lastIndex) {
            while (true) {
                long jAXYSYCVY = Gyx10a.aXYSYCVY(this.vo5p9AUA[i10]);
                if (Gyx10a.eszJ2B0a(jAXYSYCVY, jEszJ2B0a) < 0) {
                    jEszJ2B0a = jAXYSYCVY;
                }
                if ((Gyx10a.eLbhX59K(jEszJ2B0a) < 0.0f && Gyx10a.zDWsfFRp(jEszJ2B0a)) || i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return jEszJ2B0a;
    }

    public final void myMyVU() {
        int i10 = this.gmzPK + 1;
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (i10 <= lastIndex) {
            while (true) {
                this.njNibPNp[i10] = null;
                if (i10 == lastIndex) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.zYD7SXW6 = this.gmzPK + 1;
    }

    public final boolean nyeBEo() {
        long jMTWLV = mTWLV();
        return Gyx10a.eLbhX59K(jMTWLV) < 0.0f && Gyx10a.zDWsfFRp(jMTWLV);
    }

    public boolean q1ORKN(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        return indexOf(rfq3aa8) != -1;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public androidx.compose.ui.JQAVH.RFQ3AA8 get(int i10) {
        Object obj = this.njNibPNp[i10];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (androidx.compose.ui.JQAVH.RFQ3AA8) obj;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void sgXstV(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, float f10, boolean z10, Function0 function0) {
        if (this.gmzPK == CollectionsKt.getLastIndex(this)) {
            fk0tr(rfq3aa8, f10, z10, function0);
            if (this.gmzPK + 1 == CollectionsKt.getLastIndex(this)) {
                myMyVU();
                return;
            }
            return;
        }
        long jMTWLV = mTWLV();
        int i10 = this.gmzPK;
        this.gmzPK = CollectionsKt.getLastIndex(this);
        fk0tr(rfq3aa8, f10, z10, function0);
        if (this.gmzPK + 1 < CollectionsKt.getLastIndex(this) && Gyx10a.eszJ2B0a(jMTWLV, mTWLV()) > 0) {
            int i11 = this.gmzPK + 1;
            int i12 = i10 + 1;
            Object[] objArr = this.njNibPNp;
            ArraysKt.copyInto(objArr, objArr, i12, i11, size());
            long[] jArr = this.vo5p9AUA;
            ArraysKt.copyInto(jArr, jArr, i12, i11, size());
            this.gmzPK = ((size() + i10) - this.gmzPK) - 1;
        }
        myMyVU();
        this.gmzPK = i10;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return eImdmIyv();
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        return new AAnYcst(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public final void wtGiK9b(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, boolean z10, Function0 function0) {
        fk0tr(rfq3aa8, -1.0f, z10, function0);
        DrXCNOo9 drXCNOo9XaBTL6e = rfq3aa8.xaBTL6e();
        if (drXCNOo9XaBTL6e == null || drXCNOo9XaBTL6e.aVvcBYIN()) {
            return;
        }
        this.xINpNt2d = false;
    }

    public final void yxejkub() {
        int i10 = this.gmzPK;
        Object[] objArr = this.njNibPNp;
        if (i10 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.njNibPNp = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.vo5p9AUA, length);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.vo5p9AUA = jArrCopyOf;
        }
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        return new MY3jR(this, i10, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return CollectionToArray.toArray(this, objArr);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements ListIterator, KMappedMarker {
        public final int gmzPK;
        public int njNibPNp;
        public final int vo5p9AUA;

        public MY3jR(int i10, int i11, int i12) {
            this.njNibPNp = i10;
            this.vo5p9AUA = i11;
            this.gmzPK = i12;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public androidx.compose.ui.JQAVH.RFQ3AA8 previous() {
            Object[] objArr = JmXmcSi.this.njNibPNp;
            int i10 = this.njNibPNp - 1;
            this.njNibPNp = i10;
            Object obj = objArr[i10];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (androidx.compose.ui.JQAVH.RFQ3AA8) obj;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public androidx.compose.ui.JQAVH.RFQ3AA8 next() {
            Object[] objArr = JmXmcSi.this.njNibPNp;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            Object obj = objArr[i10];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (androidx.compose.ui.JQAVH.RFQ3AA8) obj;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < this.gmzPK;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.njNibPNp > this.vo5p9AUA;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.njNibPNp - this.vo5p9AUA;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.njNibPNp - this.vo5p9AUA) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ MY3jR(JmXmcSi jmXmcSi, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? jmXmcSi.size() : i12);
        }
    }
}
