package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends AAnYcst implements ltl6b3m.RFQ3AA8 {
    public final Object[] njNibPNp;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final int gmzPK = 8;
    public static final JQAVH zYD7SXW6 = new JQAVH(new Object[0]);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH eszJ2B0a() {
            return JQAVH.zYD7SXW6;
        }

        public MY3jR() {
        }
    }

    public JQAVH(Object[] objArr) {
        this.njNibPNp = objArr;
        bb5cu.MY3jR.eszJ2B0a(objArr.length <= 32);
    }

    @Override // java.util.Collection, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd add(Object obj) {
        if (size() >= 32) {
            return new N1vNRFSd(this.njNibPNp, Bv3FS.eLbhX59K(obj), size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.njNibPNp, size() + 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size()] = obj;
        return new JQAVH(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AAnYcst, java.util.Collection, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd addAll(Collection collection) {
        if (size() + collection.size() > 32) {
            ltl6b3m.N1vNRFSd.MY3jR mY3jRBuilder = builder();
            mY3jRBuilder.addAll(collection);
            return mY3jRBuilder.build();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.njNibPNp, size() + collection.size());
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int size = size();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArrCopyOf[size] = it2.next();
            size++;
        }
        return new JQAVH(objArrCopyOf);
    }

    @Override // ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd.MY3jR builder() {
        return new XbU7b(this, null, this.njNibPNp, 0);
    }

    public final Object[] dUI84(int i10) {
        return new Object[i10];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int i10) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        return this.njNibPNp[i10];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.njNibPNp.length;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int indexOf(Object obj) {
        return ArraysKt.indexOf(this.njNibPNp, obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        return ArraysKt.lastIndexOf(this.njNibPNp, obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        bb5cu.LNd998w.aXYSYCVY(i10, size());
        return new RFQ3AA8(this.njNibPNp, i10, size());
    }

    @Override // ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd pRC4y(int i10) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        if (size() == 1) {
            return zYD7SXW6;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.njNibPNp, size() - 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        ArraysKt.copyInto(this.njNibPNp, objArrCopyOf, i10, i10 + 1, size());
        return new JQAVH(objArrCopyOf);
    }

    @Override // kotlin.collections.AbstractList, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd set(int i10, Object obj) {
        bb5cu.LNd998w.eszJ2B0a(i10, size());
        Object[] objArr = this.njNibPNp;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10] = obj;
        return new JQAVH(objArrCopyOf);
    }

    @Override // ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd sxIF4R1(Function1 function1) {
        Object[] objArrCopyOf = this.njNibPNp;
        int size = size();
        int size2 = size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size2; i10++) {
            Object obj = this.njNibPNp[i10];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z10) {
                    Object[] objArr = this.njNibPNp;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
                    z10 = true;
                    size = i10;
                }
            } else if (z10) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        return size == 0 ? zYD7SXW6 : new JQAVH(ArraysKt.copyOfRange(objArrCopyOf, 0, size));
    }

    @Override // java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd add(int i10, Object obj) {
        bb5cu.LNd998w.aXYSYCVY(i10, size());
        if (i10 == size()) {
            return add(obj);
        }
        if (size() < 32) {
            Object[] objArrDUI84 = dUI84(size() + 1);
            ArraysKt.copyInto$default(this.njNibPNp, objArrDUI84, 0, 0, i10, 6, (Object) null);
            ArraysKt.copyInto(this.njNibPNp, objArrDUI84, i10 + 1, i10, size());
            objArrDUI84[i10] = obj;
            return new JQAVH(objArrDUI84);
        }
        Object[] objArr = this.njNibPNp;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        ArraysKt.copyInto(this.njNibPNp, objArrCopyOf, i10 + 1, i10, size() - 1);
        objArrCopyOf[i10] = obj;
        return new N1vNRFSd(objArrCopyOf, Bv3FS.eLbhX59K(this.njNibPNp[31]), size() + 1, 0);
    }
}
