package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Wl27nX2 extends AbstractCollection implements Serializable {
    private static final Object[] EMPTY_ARRAY = new Object[0];
    static final int SPLITERATOR_CHARACTERISTICS = 1296;
    private static final long serialVersionUID = 912559;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static int osx7Pl0E(int i10, int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
            }
            if (i11 <= i10) {
                return i10;
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            return iHighestOneBit < 0 ? IntCompanionObject.MAX_VALUE : iHighestOneBit;
        }

        public AAnYcst aXYSYCVY(Object... objArr) {
            for (Object obj : objArr) {
                eszJ2B0a(obj);
            }
            return this;
        }

        public AAnYcst eLbhX59K(Iterable iterable) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                eszJ2B0a(it2.next());
            }
            return this;
        }

        public abstract AAnYcst eszJ2B0a(Object obj);

        public abstract Wl27nX2 ivfTYNl();

        public AAnYcst zDWsfFRp(Iterator it2) {
            while (it2.hasNext()) {
                eszJ2B0a(it2.next());
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends AAnYcst {
        public int aXYSYCVY;
        public boolean eLbhX59K;
        public Object[] eszJ2B0a;

        public MY3jR(int i10) {
            Wg91SLQ.aXYSYCVY(i10, "initialCapacity");
            this.eszJ2B0a = new Object[i10];
            this.aXYSYCVY = 0;
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        public AAnYcst aXYSYCVY(Object... objArr) {
            oZ7qYn(objArr, objArr.length);
            return this;
        }

        public MY3jR dUI84(Object obj) {
            com.google.common.base.O5Z56VT6.uYRSwDm(obj);
            rjljd6i(1);
            Object[] objArr = this.eszJ2B0a;
            int i10 = this.aXYSYCVY;
            this.aXYSYCVY = i10 + 1;
            objArr[i10] = obj;
            return this;
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        public AAnYcst eLbhX59K(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                rjljd6i(collection.size());
                if (collection instanceof Wl27nX2) {
                    this.aXYSYCVY = ((Wl27nX2) collection).copyIntoArray(this.eszJ2B0a, this.aXYSYCVY);
                    return this;
                }
            }
            super.eLbhX59K(iterable);
            return this;
        }

        public final void oZ7qYn(Object[] objArr, int i10) {
            JmDWKvbs.eLbhX59K(objArr, i10);
            rjljd6i(i10);
            System.arraycopy(objArr, 0, this.eszJ2B0a, this.aXYSYCVY, i10);
            this.aXYSYCVY += i10;
        }

        public final void rjljd6i(int i10) {
            Object[] objArr = this.eszJ2B0a;
            int iOsx7Pl0E = AAnYcst.osx7Pl0E(objArr.length, this.aXYSYCVY + i10);
            if (iOsx7Pl0E > objArr.length || this.eLbhX59K) {
                this.eszJ2B0a = Arrays.copyOf(this.eszJ2B0a, iOsx7Pl0E);
                this.eLbhX59K = false;
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<Object> collection) {
        throw new UnsupportedOperationException();
    }

    public UhFXwfhx asList() {
        return isEmpty() ? UhFXwfhx.of() : UhFXwfhx.asImmutableList(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public abstract boolean contains(Object obj);

    public int copyIntoArray(Object[] objArr, int i10) {
        Acgsei it2 = iterator();
        while (it2.hasNext()) {
            objArr[i10] = it2.next();
            i10++;
        }
        return i10;
    }

    public Object[] internalArray() {
        return null;
    }

    public int internalArrayEnd() {
        throw new UnsupportedOperationException();
    }

    public int internalArrayStart() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract Acgsei iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<Object> spliterator() {
        return Spliterators.spliterator(this, SPLITERATOR_CHARACTERISTICS);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(EMPTY_ARRAY);
    }

    public Object writeReplace() {
        return new UhFXwfhx.LNd998w(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        com.google.common.base.O5Z56VT6.uYRSwDm(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrInternalArray = internalArray();
            if (objArrInternalArray != null) {
                return (T[]) LoLNhIF.eszJ2B0a(objArrInternalArray, internalArrayStart(), internalArrayEnd(), tArr);
            }
            tArr = (T[]) JmDWKvbs.ivfTYNl(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        copyIntoArray(tArr, 0);
        return tArr;
    }
}
