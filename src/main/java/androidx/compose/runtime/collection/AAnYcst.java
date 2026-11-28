package androidx.compose.runtime.collection;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements RandomAccess {
    public static final int zYD7SXW6 = 8;
    public int gmzPK;
    public Object[] njNibPNp;
    public List vo5p9AUA;

    /* JADX INFO: renamed from: androidx.compose.runtime.collection.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0496AAnYcst implements List, KMutableList {
        public int gmzPK;
        public final List njNibPNp;
        public final int vo5p9AUA;

        public C0496AAnYcst(List list, int i10, int i11) {
            this.njNibPNp = list;
            this.vo5p9AUA = i10;
            this.gmzPK = i11;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            List list = this.njNibPNp;
            int i10 = this.gmzPK;
            this.gmzPK = i10 + 1;
            list.add(i10, obj);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            this.njNibPNp.addAll(i10 + this.vo5p9AUA, collection);
            this.gmzPK += collection.size();
            return collection.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i10 = this.gmzPK - 1;
            int i11 = this.vo5p9AUA;
            if (i11 <= i10) {
                while (true) {
                    this.njNibPNp.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.gmzPK = this.vo5p9AUA;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i10 = this.gmzPK;
            for (int i11 = this.vo5p9AUA; i11 < i10; i11++) {
                if (Intrinsics.areEqual(this.njNibPNp.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!contains(it2.next())) {
                    return false;
                }
            }
            return true;
        }

        public int eLbhX59K() {
            return this.gmzPK - this.vo5p9AUA;
        }

        @Override // java.util.List
        public Object get(int i10) {
            androidx.compose.runtime.collection.RFQ3AA8.eLbhX59K(this, i10);
            return this.njNibPNp.get(i10 + this.vo5p9AUA);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i10 = this.gmzPK;
            for (int i11 = this.vo5p9AUA; i11 < i10; i11++) {
                if (Intrinsics.areEqual(this.njNibPNp.get(i11), obj)) {
                    return i11 - this.vo5p9AUA;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.gmzPK == this.vo5p9AUA;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new RFQ3AA8(this, 0);
        }

        public Object ivfTYNl(int i10) {
            androidx.compose.runtime.collection.RFQ3AA8.eLbhX59K(this, i10);
            Object objRemove = this.njNibPNp.remove(i10 + this.vo5p9AUA);
            this.gmzPK--;
            return objRemove;
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i10 = this.gmzPK - 1;
            int i11 = this.vo5p9AUA;
            if (i11 > i10) {
                return -1;
            }
            while (!Intrinsics.areEqual(this.njNibPNp.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.vo5p9AUA;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new RFQ3AA8(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return ivfTYNl(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            int i10 = this.gmzPK;
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                remove(it2.next());
            }
            return i10 != this.gmzPK;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            int i10 = this.gmzPK;
            int i11 = i10 - 1;
            int i12 = this.vo5p9AUA;
            if (i12 <= i11) {
                while (true) {
                    if (!collection.contains(this.njNibPNp.get(i11))) {
                        this.njNibPNp.remove(i11);
                        this.gmzPK--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.gmzPK;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            androidx.compose.runtime.collection.RFQ3AA8.eLbhX59K(this, i10);
            return this.njNibPNp.set(i10 + this.vo5p9AUA, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return eLbhX59K();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            androidx.compose.runtime.collection.RFQ3AA8.zDWsfFRp(this, i10, i11);
            return new C0496AAnYcst(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.njNibPNp.add(i10 + this.vo5p9AUA, obj);
            this.gmzPK++;
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new RFQ3AA8(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i10 = this.gmzPK;
            for (int i11 = this.vo5p9AUA; i11 < i10; i11++) {
                if (Intrinsics.areEqual(this.njNibPNp.get(i11), obj)) {
                    this.njNibPNp.remove(i11);
                    this.gmzPK--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return CollectionToArray.toArray(this, objArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            this.njNibPNp.addAll(this.gmzPK, collection);
            this.gmzPK += collection.size();
            return collection.size() > 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements List, KMutableList {
        public final AAnYcst njNibPNp;

        public MY3jR(AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            return this.njNibPNp.eLbhX59K(obj);
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            return this.njNibPNp.ivfTYNl(i10, collection);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.njNibPNp.q1ORKN();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.njNibPNp.uYRSwDm(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            return this.njNibPNp.yxejkub(collection);
        }

        public int eLbhX59K() {
            return this.njNibPNp.bsO5Vo();
        }

        @Override // java.util.List
        public Object get(int i10) {
            androidx.compose.runtime.collection.RFQ3AA8.eLbhX59K(this, i10);
            return this.njNibPNp.oyaOvpOs()[i10];
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.njNibPNp.sMxPLer(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.njNibPNp.c1pvtY();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new RFQ3AA8(this, 0);
        }

        public Object ivfTYNl(int i10) {
            androidx.compose.runtime.collection.RFQ3AA8.eLbhX59K(this, i10);
            return this.njNibPNp.jdF33N(i10);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.njNibPNp.eTQUrp(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new RFQ3AA8(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return ivfTYNl(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            return this.njNibPNp.wtGiK9b(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            return this.njNibPNp.fk0tr(collection);
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            androidx.compose.runtime.collection.RFQ3AA8.eLbhX59K(this, i10);
            return this.njNibPNp.z3luKc(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return eLbhX59K();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            androidx.compose.runtime.collection.RFQ3AA8.zDWsfFRp(this, i10, i11);
            return new C0496AAnYcst(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.njNibPNp.aXYSYCVY(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            return this.njNibPNp.oZ7qYn(collection);
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new RFQ3AA8(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.njNibPNp.nyeBEo(obj);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return CollectionToArray.toArray(this, objArr);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ListIterator, KMutableListIterator {
        public final List njNibPNp;
        public int vo5p9AUA;

        public RFQ3AA8(List list, int i10) {
            this.njNibPNp = list;
            this.vo5p9AUA = i10;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.njNibPNp.add(this.vo5p9AUA, obj);
            this.vo5p9AUA++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA < this.njNibPNp.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.vo5p9AUA > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            List list = this.njNibPNp;
            int i10 = this.vo5p9AUA;
            this.vo5p9AUA = i10 + 1;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.vo5p9AUA;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.vo5p9AUA - 1;
            this.vo5p9AUA = i10;
            return this.njNibPNp.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.vo5p9AUA - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i10 = this.vo5p9AUA - 1;
            this.vo5p9AUA = i10;
            this.njNibPNp.remove(i10);
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.njNibPNp.set(this.vo5p9AUA, obj);
        }
    }

    public AAnYcst(Object[] objArr, int i10) {
        this.njNibPNp = objArr;
        this.gmzPK = i10;
    }

    public final void aXYSYCVY(int i10, Object obj) {
        mTWLV(this.gmzPK + 1);
        Object[] objArr = this.njNibPNp;
        int i11 = this.gmzPK;
        if (i10 != i11) {
            ArraysKt.copyInto(objArr, objArr, i10 + 1, i10, i11);
        }
        objArr[i10] = obj;
        this.gmzPK++;
    }

    public final int bsO5Vo() {
        return this.gmzPK;
    }

    public final boolean c1pvtY() {
        return this.gmzPK == 0;
    }

    public final void ceTXybVl(Comparator comparator) {
        ArraysKt.sortWith(this.njNibPNp, comparator, 0, this.gmzPK);
    }

    public final boolean dUI84(int i10, List list) {
        if (list.isEmpty()) {
            return false;
        }
        mTWLV(this.gmzPK + list.size());
        Object[] objArr = this.njNibPNp;
        if (i10 != this.gmzPK) {
            ArraysKt.copyInto(objArr, objArr, list.size() + i10, i10, this.gmzPK);
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = list.get(i11);
        }
        this.gmzPK += list.size();
        return true;
    }

    public final boolean eImdmIyv() {
        return this.gmzPK != 0;
    }

    public final boolean eLbhX59K(Object obj) {
        mTWLV(this.gmzPK + 1);
        Object[] objArr = this.njNibPNp;
        int i10 = this.gmzPK;
        objArr[i10] = obj;
        this.gmzPK = i10 + 1;
        return true;
    }

    public final int eTQUrp(Object obj) {
        int i10 = this.gmzPK;
        if (i10 <= 0) {
            return -1;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.njNibPNp;
        while (!Intrinsics.areEqual(obj, objArr[i11])) {
            i11--;
            if (i11 < 0) {
                return -1;
            }
        }
        return i11;
    }

    public final void egsKh(int i10) {
        this.gmzPK = i10;
    }

    public final boolean fk0tr(Collection collection) {
        int i10 = this.gmzPK;
        for (int iBsO5Vo = bsO5Vo() - 1; -1 < iBsO5Vo; iBsO5Vo--) {
            if (!collection.contains(oyaOvpOs()[iBsO5Vo])) {
                jdF33N(iBsO5Vo);
            }
        }
        return i10 != this.gmzPK;
    }

    public final void gA0EO(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.gmzPK;
            if (i11 < i12) {
                Object[] objArr = this.njNibPNp;
                ArraysKt.copyInto(objArr, objArr, i10, i11, i12);
            }
            int i13 = this.gmzPK - (i11 - i10);
            int iBsO5Vo = bsO5Vo() - 1;
            if (i13 <= iBsO5Vo) {
                int i14 = i13;
                while (true) {
                    this.njNibPNp[i14] = null;
                    if (i14 == iBsO5Vo) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.gmzPK = i13;
        }
    }

    public final boolean ivfTYNl(int i10, Collection collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        mTWLV(this.gmzPK + collection.size());
        Object[] objArr = this.njNibPNp;
        if (i10 != this.gmzPK) {
            ArraysKt.copyInto(objArr, objArr, collection.size() + i10, i10, this.gmzPK);
        }
        for (Object obj : collection) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            objArr[i11 + i10] = obj;
            i11 = i12;
        }
        this.gmzPK += collection.size();
        return true;
    }

    public final Object jAM6dcNA() {
        if (c1pvtY()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return oyaOvpOs()[0];
    }

    public final Object jdF33N(int i10) {
        Object[] objArr = this.njNibPNp;
        Object obj = objArr[i10];
        if (i10 != bsO5Vo() - 1) {
            ArraysKt.copyInto(objArr, objArr, i10, i10 + 1, this.gmzPK);
        }
        int i11 = this.gmzPK - 1;
        this.gmzPK = i11;
        objArr[i11] = null;
        return obj;
    }

    public final Object mK94T() {
        if (c1pvtY()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return oyaOvpOs()[bsO5Vo() - 1];
    }

    public final void mTWLV(int i10) {
        Object[] objArr = this.njNibPNp;
        if (objArr.length < i10) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i10, objArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.njNibPNp = objArrCopyOf;
        }
    }

    public final boolean nyeBEo(Object obj) {
        int iSMxPLer = sMxPLer(obj);
        if (iSMxPLer < 0) {
            return false;
        }
        jdF33N(iSMxPLer);
        return true;
    }

    public final boolean oZ7qYn(Collection collection) {
        return ivfTYNl(this.gmzPK, collection);
    }

    public final Object[] oyaOvpOs() {
        return this.njNibPNp;
    }

    public final void q1ORKN() {
        Object[] objArr = this.njNibPNp;
        int iBsO5Vo = bsO5Vo();
        while (true) {
            iBsO5Vo--;
            if (-1 >= iBsO5Vo) {
                this.gmzPK = 0;
                return;
            }
            objArr[iBsO5Vo] = null;
        }
    }

    public final List qLLw0g() {
        List list = this.vo5p9AUA;
        if (list != null) {
            return list;
        }
        MY3jR mY3jR = new MY3jR(this);
        this.vo5p9AUA = mY3jR;
        return mY3jR;
    }

    public final int sMxPLer(Object obj) {
        int i10 = this.gmzPK;
        if (i10 <= 0) {
            return -1;
        }
        Object[] objArr = this.njNibPNp;
        int i11 = 0;
        while (!Intrinsics.areEqual(obj, objArr[i11])) {
            i11++;
            if (i11 >= i10) {
                return -1;
            }
        }
        return i11;
    }

    public final boolean uYRSwDm(Object obj) {
        int iBsO5Vo = bsO5Vo() - 1;
        if (iBsO5Vo >= 0) {
            for (int i10 = 0; !Intrinsics.areEqual(oyaOvpOs()[i10], obj); i10++) {
                if (i10 != iBsO5Vo) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean wtGiK9b(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i10 = this.gmzPK;
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            nyeBEo(it2.next());
        }
        return i10 != this.gmzPK;
    }

    public final boolean yxejkub(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!uYRSwDm(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object z3luKc(int i10, Object obj) {
        Object[] objArr = this.njNibPNp;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final boolean zDWsfFRp(int i10, AAnYcst aAnYcst) {
        if (aAnYcst.c1pvtY()) {
            return false;
        }
        mTWLV(this.gmzPK + aAnYcst.gmzPK);
        Object[] objArr = this.njNibPNp;
        int i11 = this.gmzPK;
        if (i10 != i11) {
            ArraysKt.copyInto(objArr, objArr, aAnYcst.gmzPK + i10, i10, i11);
        }
        ArraysKt.copyInto(aAnYcst.njNibPNp, objArr, i10, 0, aAnYcst.gmzPK);
        this.gmzPK += aAnYcst.gmzPK;
        return true;
    }
}
