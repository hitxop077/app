package com.google.common.primitives;

import com.google.common.base.O5Z56VT6;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w extends N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final int[] array;
        final int end;
        final int start;

        public MY3jR(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && LNd998w.dUI84(this.array, ((Integer) obj).intValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return super.equals(obj);
            }
            MY3jR mY3jR = (MY3jR) obj;
            int size = size();
            if (mY3jR.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (this.array[this.start + i10] != mY3jR.array[mY3jR.start + i10]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iOsx7Pl0E = 1;
            for (int i10 = this.start; i10 < this.end; i10++) {
                iOsx7Pl0E = (iOsx7Pl0E * 31) + LNd998w.osx7Pl0E(this.array[i10]);
            }
            return iOsx7Pl0E;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iDUI84;
            if (!(obj instanceof Integer) || (iDUI84 = LNd998w.dUI84(this.array, ((Integer) obj).intValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iDUI84 - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iOZ7qYn;
            if (!(obj instanceof Integer) || (iOZ7qYn = LNd998w.oZ7qYn(this.array, ((Integer) obj).intValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iOZ7qYn - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i10, int i11) {
            O5Z56VT6.jAM6dcNA(i10, i11, size());
            if (i10 == i11) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.array;
            int i12 = this.start;
            return new MY3jR(iArr, i10 + i12, i12 + i11);
        }

        public int[] toIntArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
            sb2.append('[');
            sb2.append(this.array[this.start]);
            int i10 = this.start;
            while (true) {
                i10++;
                if (i10 >= this.end) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append(this.array[i10]);
            }
        }

        public MY3jR(int[] iArr, int i10, int i11) {
            this.array = iArr;
            this.start = i10;
            this.end = i11;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i10) {
            O5Z56VT6.q1ORKN(i10, size());
            return Integer.valueOf(this.array[this.start + i10]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer set(int i10, Integer num) {
            O5Z56VT6.q1ORKN(i10, size());
            int[] iArr = this.array;
            int i11 = this.start;
            int i12 = iArr[i11 + i10];
            iArr[i11 + i10] = ((Integer) O5Z56VT6.uYRSwDm(num)).intValue();
            return Integer.valueOf(i12);
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.List
        public Spliterator.OfInt spliterator() {
            return Spliterators.spliterator(this.array, this.start, this.end, 0);
        }
    }

    public static int dUI84(int[] iArr, int i10, int i11, int i12) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static List eLbhX59K(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new MY3jR(iArr);
    }

    public static int ivfTYNl(int i10, int i11, int i12) {
        O5Z56VT6.oZ7qYn(i11 <= i12, "min (%s) must be less than or equal to max (%s)", i11, i12);
        return Math.min(Math.max(i10, i11), i12);
    }

    public static int oZ7qYn(int[] iArr, int i10, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (iArr[i13] == i10) {
                return i13;
            }
        }
        return -1;
    }

    public static int rjljd6i(long j10) {
        if (j10 > 2147483647L) {
            return IntCompanionObject.MAX_VALUE;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    public static int zDWsfFRp(long j10) {
        int i10 = (int) j10;
        O5Z56VT6.rjljd6i(((long) i10) == j10, "Out of range: %s", j10);
        return i10;
    }

    public static int[] zPJpxWz(Collection collection) {
        if (collection instanceof MY3jR) {
            return ((MY3jR) collection).toIntArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = ((Number) O5Z56VT6.uYRSwDm(array[i10])).intValue();
        }
        return iArr;
    }

    public static int osx7Pl0E(int i10) {
        return i10;
    }
}
