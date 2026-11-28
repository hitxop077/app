package androidx.collection;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements Collection, Set, KMutableCollection, KMutableSet {
    public int gmzPK;
    public int[] njNibPNp;
    public Object[] vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends JQAVH {
        public MY3jR() {
            super(AAnYcst.this.q1ORKN());
        }

        @Override // androidx.collection.JQAVH
        public void eLbhX59K(int i10) {
            AAnYcst.this.yxejkub(i10);
        }

        @Override // androidx.collection.JQAVH
        public Object eszJ2B0a(int i10) {
            return AAnYcst.this.eImdmIyv(i10);
        }
    }

    public AAnYcst() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i10;
        int iELbhX59K;
        int iQ1ORKN = q1ORKN();
        if (obj == null) {
            iELbhX59K = LNd998w.zDWsfFRp(this);
            i10 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i10 = iHashCode;
            iELbhX59K = LNd998w.eLbhX59K(this, obj, iHashCode);
        }
        if (iELbhX59K >= 0) {
            return false;
        }
        int i11 = ~iELbhX59K;
        if (iQ1ORKN >= dUI84().length) {
            int i12 = 8;
            if (iQ1ORKN >= 8) {
                i12 = (iQ1ORKN >> 1) + iQ1ORKN;
            } else if (iQ1ORKN < 4) {
                i12 = 4;
            }
            int[] iArrDUI84 = dUI84();
            Object[] objArrIvfTYNl = ivfTYNl();
            LNd998w.eszJ2B0a(this, i12);
            if (iQ1ORKN != q1ORKN()) {
                throw new ConcurrentModificationException();
            }
            if (!(dUI84().length == 0)) {
                ArraysKt.copyInto$default(iArrDUI84, dUI84(), 0, 0, iArrDUI84.length, 6, (Object) null);
                ArraysKt.copyInto$default(objArrIvfTYNl, ivfTYNl(), 0, 0, objArrIvfTYNl.length, 6, (Object) null);
            }
        }
        if (i11 < iQ1ORKN) {
            int i13 = i11 + 1;
            ArraysKt.copyInto(dUI84(), dUI84(), i13, i11, iQ1ORKN);
            ArraysKt.copyInto(ivfTYNl(), ivfTYNl(), i13, i11, iQ1ORKN);
        }
        if (iQ1ORKN != q1ORKN() || i11 >= dUI84().length) {
            throw new ConcurrentModificationException();
        }
        dUI84()[i11] = i10;
        ivfTYNl()[i11] = obj;
        c1pvtY(q1ORKN() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        eLbhX59K(q1ORKN() + elements.size());
        Iterator it2 = elements.iterator();
        boolean zAdd = false;
        while (it2.hasNext()) {
            zAdd |= add(it2.next());
        }
        return zAdd;
    }

    public final void c1pvtY(int i10) {
        this.gmzPK = i10;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (q1ORKN() != 0) {
            sMxPLer(z4fg5.MY3jR.eszJ2B0a);
            mTWLV(z4fg5.MY3jR.eLbhX59K);
            c1pvtY(0);
        }
        if (q1ORKN() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it2 = elements.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final int[] dUI84() {
        return this.njNibPNp;
    }

    public final Object eImdmIyv(int i10) {
        return ivfTYNl()[i10];
    }

    public final void eLbhX59K(int i10) {
        int iQ1ORKN = q1ORKN();
        if (dUI84().length < i10) {
            int[] iArrDUI84 = dUI84();
            Object[] objArrIvfTYNl = ivfTYNl();
            LNd998w.eszJ2B0a(this, i10);
            if (q1ORKN() > 0) {
                ArraysKt.copyInto$default(iArrDUI84, dUI84(), 0, 0, q1ORKN(), 6, (Object) null);
                ArraysKt.copyInto$default(objArrIvfTYNl, ivfTYNl(), 0, 0, q1ORKN(), 6, (Object) null);
            }
        }
        if (q1ORKN() != iQ1ORKN) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iQ1ORKN = q1ORKN();
            for (int i10 = 0; i10 < iQ1ORKN; i10++) {
                if (!((Set) obj).contains(eImdmIyv(i10))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrDUI84 = dUI84();
        int iQ1ORKN = q1ORKN();
        int i10 = 0;
        for (int i11 = 0; i11 < iQ1ORKN; i11++) {
            i10 += iArrDUI84[i11];
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        return obj == null ? LNd998w.zDWsfFRp(this) : LNd998w.eLbhX59K(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return q1ORKN() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new MY3jR();
    }

    public final Object[] ivfTYNl() {
        return this.vo5p9AUA;
    }

    public final void mTWLV(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.vo5p9AUA = objArr;
    }

    public final int q1ORKN() {
        return this.gmzPK;
    }

    public int qLLw0g() {
        return this.gmzPK;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        yxejkub(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it2 = elements.iterator();
        boolean zRemove = false;
        while (it2.hasNext()) {
            zRemove |= remove(it2.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        for (int iQ1ORKN = q1ORKN() - 1; -1 < iQ1ORKN; iQ1ORKN--) {
            if (!CollectionsKt.contains(elements, ivfTYNl()[iQ1ORKN])) {
                yxejkub(iQ1ORKN);
                z10 = true;
            }
        }
        return z10;
    }

    public final void sMxPLer(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.njNibPNp = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return qLLw0g();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ArraysKt.copyOfRange(this.vo5p9AUA, 0, this.gmzPK);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(q1ORKN() * 14);
        sb2.append('{');
        int iQ1ORKN = q1ORKN();
        for (int i10 = 0; i10 < iQ1ORKN; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objEImdmIyv = eImdmIyv(i10);
            if (objEImdmIyv != this) {
                sb2.append(objEImdmIyv);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public final Object yxejkub(int i10) {
        int i11;
        Object[] objArr;
        int iQ1ORKN = q1ORKN();
        Object obj = ivfTYNl()[i10];
        if (iQ1ORKN <= 1) {
            clear();
            return obj;
        }
        int i12 = iQ1ORKN - 1;
        if (dUI84().length <= 8 || q1ORKN() >= dUI84().length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                ArraysKt.copyInto(dUI84(), dUI84(), i10, i13, iQ1ORKN);
                ArraysKt.copyInto(ivfTYNl(), ivfTYNl(), i10, i13, iQ1ORKN);
            }
            ivfTYNl()[i12] = null;
        } else {
            int iQ1ORKN2 = q1ORKN() > 8 ? q1ORKN() + (q1ORKN() >> 1) : 8;
            int[] iArrDUI84 = dUI84();
            Object[] objArrIvfTYNl = ivfTYNl();
            LNd998w.eszJ2B0a(this, iQ1ORKN2);
            if (i10 > 0) {
                ArraysKt.copyInto$default(iArrDUI84, dUI84(), 0, 0, i10, 6, (Object) null);
                objArr = objArrIvfTYNl;
                ArraysKt.copyInto$default(objArr, ivfTYNl(), 0, 0, i10, 6, (Object) null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrIvfTYNl;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                ArraysKt.copyInto(iArrDUI84, dUI84(), i11, i14, iQ1ORKN);
                ArraysKt.copyInto(objArr, ivfTYNl(), i11, i14, iQ1ORKN);
            }
        }
        if (iQ1ORKN != q1ORKN()) {
            throw new ConcurrentModificationException();
        }
        c1pvtY(i12);
        return obj;
    }

    public AAnYcst(int i10) {
        this.njNibPNp = z4fg5.MY3jR.eszJ2B0a;
        this.vo5p9AUA = z4fg5.MY3jR.eLbhX59K;
        if (i10 > 0) {
            LNd998w.eszJ2B0a(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        Object[] result = RFQ3AA8.eszJ2B0a(array, this.gmzPK);
        ArraysKt.copyInto(this.vo5p9AUA, result, 0, 0, this.gmzPK);
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }

    public /* synthetic */ AAnYcst(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
