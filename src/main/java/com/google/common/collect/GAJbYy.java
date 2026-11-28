package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GAJbYy extends Wl27nX2 implements Set {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;
    private static final long serialVersionUID = 912559;
    private transient UhFXwfhx asList;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class AAnYcst implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public AAnYcst(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return GAJbYy.copyOf(this.elements);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class MY3jR extends Wl27nX2.MY3jR {
        public int ivfTYNl;
        public Object[] zDWsfFRp;

        public MY3jR() {
            super(4);
        }

        public MY3jR mTWLV(MY3jR mY3jR) {
            if (this.zDWsfFRp == null) {
                oZ7qYn(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
                return this;
            }
            for (int i10 = 0; i10 < mY3jR.aXYSYCVY; i10++) {
                Object obj = mY3jR.eszJ2B0a[i10];
                Objects.requireNonNull(obj);
                eszJ2B0a(obj);
            }
            return this;
        }

        public MY3jR q1ORKN(Iterable iterable) {
            com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
            if (this.zDWsfFRp == null) {
                super.eLbhX59K(iterable);
                return this;
            }
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                eszJ2B0a(it2.next());
            }
            return this;
        }

        public MY3jR qLLw0g(Object... objArr) {
            if (this.zDWsfFRp == null) {
                super.aXYSYCVY(objArr);
                return this;
            }
            for (Object obj : objArr) {
                eszJ2B0a(obj);
            }
            return this;
        }

        public MY3jR uTIfLNK0(Iterator it2) {
            com.google.common.base.O5Z56VT6.uYRSwDm(it2);
            while (it2.hasNext()) {
                eszJ2B0a(it2.next());
            }
            return this;
        }

        public final void uYRSwDm(Object obj) {
            Objects.requireNonNull(this.zDWsfFRp);
            int length = this.zDWsfFRp.length - 1;
            int iHashCode = obj.hashCode();
            int iAXYSYCVY = B7jyquGm.aXYSYCVY(iHashCode);
            while (true) {
                int i10 = iAXYSYCVY & length;
                Object[] objArr = this.zDWsfFRp;
                Object obj2 = objArr[i10];
                if (obj2 == null) {
                    objArr[i10] = obj;
                    this.ivfTYNl += iHashCode;
                    super.dUI84(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iAXYSYCVY = i10 + 1;
                }
            }
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public GAJbYy ivfTYNl() {
            GAJbYy gAJbYyConstruct;
            int i10 = this.aXYSYCVY;
            if (i10 == 0) {
                return GAJbYy.of();
            }
            if (i10 == 1) {
                Object obj = this.eszJ2B0a[0];
                Objects.requireNonNull(obj);
                return GAJbYy.of(obj);
            }
            if (this.zDWsfFRp == null || GAJbYy.chooseTableSize(i10) != this.zDWsfFRp.length) {
                gAJbYyConstruct = GAJbYy.construct(this.aXYSYCVY, this.eszJ2B0a);
                this.aXYSYCVY = gAJbYyConstruct.size();
            } else {
                Object[] objArrCopyOf = GAJbYy.shouldTrim(this.aXYSYCVY, this.eszJ2B0a.length) ? Arrays.copyOf(this.eszJ2B0a, this.aXYSYCVY) : this.eszJ2B0a;
                int i11 = this.ivfTYNl;
                Object[] objArr = this.zDWsfFRp;
                gAJbYyConstruct = new FjpcyPCD(objArrCopyOf, i11, objArr, objArr.length - 1, this.aXYSYCVY);
            }
            this.eLbhX59K = true;
            this.zDWsfFRp = null;
            return gAJbYyConstruct;
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public MY3jR eszJ2B0a(Object obj) {
            com.google.common.base.O5Z56VT6.uYRSwDm(obj);
            if (this.zDWsfFRp != null && GAJbYy.chooseTableSize(this.aXYSYCVY) <= this.zDWsfFRp.length) {
                uYRSwDm(obj);
                return this;
            }
            this.zDWsfFRp = null;
            super.dUI84(obj);
            return this;
        }

        public MY3jR(int i10, boolean z10) {
            super(i10);
            if (z10) {
                this.zDWsfFRp = new Object[GAJbYy.chooseTableSize(i10)];
            }
        }
    }

    public static <E> MY3jR builder() {
        return new MY3jR();
    }

    public static <E> MY3jR builderWithExpectedSize(int i10) {
        Wg91SLQ.aXYSYCVY(i10, "expectedSize");
        return new MY3jR(i10, true);
    }

    public static int chooseTableSize(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= CUTOFF) {
            com.google.common.base.O5Z56VT6.ivfTYNl(iMax < MAX_TABLE_SIZE, "collection too large");
            return MAX_TABLE_SIZE;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * DESIRED_LOAD_FACTOR < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> GAJbYy construct(int i10, Object... objArr) {
        if (i10 == 0) {
            return of();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iChooseTableSize = chooseTableSize(i10);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i11 = iChooseTableSize - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objEszJ2B0a = JmDWKvbs.eszJ2B0a(objArr[i14], i14);
            int iHashCode = objEszJ2B0a.hashCode();
            int iAXYSYCVY = B7jyquGm.aXYSYCVY(iHashCode);
            while (true) {
                int i15 = iAXYSYCVY & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objEszJ2B0a;
                    objArr2[i15] = objEszJ2B0a;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objEszJ2B0a)) {
                    break;
                }
                iAXYSYCVY++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new IWl30kg(obj3);
        }
        if (chooseTableSize(i13) < iChooseTableSize / 2) {
            return construct(i13, objArr);
        }
        if (shouldTrim(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new FjpcyPCD(objArr, i12, objArr2, i11, i13);
    }

    public static <E> GAJbYy copyOf(Collection<? extends E> collection) {
        if ((collection instanceof GAJbYy) && !(collection instanceof SortedSet)) {
            GAJbYy gAJbYy = (GAJbYy) collection;
            if (!gAJbYy.isPartialView()) {
                return gAJbYy;
            }
        }
        Object[] array = collection.toArray();
        return construct(array.length, array);
    }

    public static <E> GAJbYy of() {
        return FjpcyPCD.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    public static <E> Collector<E, ?, GAJbYy> toImmutableSet() {
        return AjKBk.mK94T();
    }

    @Override // com.google.common.collect.Wl27nX2
    public UhFXwfhx asList() {
        UhFXwfhx uhFXwfhx = this.asList;
        if (uhFXwfhx != null) {
            return uhFXwfhx;
        }
        UhFXwfhx uhFXwfhxCreateAsList = createAsList();
        this.asList = uhFXwfhxCreateAsList;
        return uhFXwfhxCreateAsList;
    }

    public UhFXwfhx createAsList() {
        return UhFXwfhx.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof GAJbYy) && isHashCodeFast() && ((GAJbYy) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return NrgHOGN.eszJ2B0a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return NrgHOGN.zDWsfFRp(this);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract Acgsei iterator();

    @Override // com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new AAnYcst(toArray());
    }

    public static <E> GAJbYy of(E e10) {
        return new IWl30kg(e10);
    }

    public static <E> GAJbYy of(E e10, E e11) {
        return construct(2, e10, e11);
    }

    public static <E> GAJbYy of(E e10, E e11, E e12) {
        return construct(3, e10, e11, e12);
    }

    public static <E> GAJbYy of(E e10, E e11, E e12, E e13) {
        return construct(4, e10, e11, e12, e13);
    }

    public static <E> GAJbYy copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> GAJbYy of(E e10, E e11, E e12, E e13, E e14) {
        return construct(5, e10, e11, e12, e13, e14);
    }

    @SafeVarargs
    public static <E> GAJbYy of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        com.google.common.base.O5Z56VT6.ivfTYNl(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return construct(length, objArr);
    }

    public static <E> GAJbYy copyOf(Iterator<? extends E> it2) {
        if (!it2.hasNext()) {
            return of();
        }
        E next = it2.next();
        if (!it2.hasNext()) {
            return of((Object) next);
        }
        return new MY3jR().eszJ2B0a(next).uTIfLNK0(it2).ivfTYNl();
    }

    public static <E> GAJbYy copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return construct(eArr.length, (Object[]) eArr.clone());
        }
        return of((Object) eArr[0]);
    }
}
