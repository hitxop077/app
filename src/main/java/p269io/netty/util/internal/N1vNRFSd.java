package p269io.netty.util.internal;

import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends AbstractQueue implements Gyx10a {
    public static final NUIvmoc[] zYD7SXW6 = new NUIvmoc[0];
    public int gmzPK;
    public final Comparator njNibPNp;
    public NUIvmoc[] vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Iterator {
        public int njNibPNp;

        public AAnYcst() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public NUIvmoc next() {
            if (this.njNibPNp >= N1vNRFSd.this.gmzPK) {
                throw new NoSuchElementException();
            }
            NUIvmoc[] nUIvmocArr = N1vNRFSd.this.vo5p9AUA;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            return nUIvmocArr[i10];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < N1vNRFSd.this.gmzPK;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public N1vNRFSd(Comparator comparator, int i10) {
        this.njNibPNp = (Comparator) VVpVRy.eLbhX59K(comparator, "comparator");
        this.vo5p9AUA = i10 != 0 ? new NUIvmoc[i10] : zYD7SXW6;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            NUIvmoc nUIvmoc = this.vo5p9AUA[i10];
            if (nUIvmoc != null) {
                nUIvmoc.rJCQt16(this, -1);
                this.vo5p9AUA[i10] = null;
            }
        }
        this.gmzPK = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return dUI84(nUIvmoc, nUIvmoc.n84TFkA9(this));
    }

    public final boolean dUI84(NUIvmoc nUIvmoc, int i10) {
        return i10 >= 0 && i10 < this.gmzPK && nUIvmoc.equals(this.vo5p9AUA[i10]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.gmzPK == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new AAnYcst();
    }

    public final void ivfTYNl(int i10, NUIvmoc nUIvmoc) {
        while (i10 > 0) {
            int i11 = (i10 - 1) >>> 1;
            NUIvmoc nUIvmoc2 = this.vo5p9AUA[i11];
            if (this.njNibPNp.compare(nUIvmoc, nUIvmoc2) >= 0) {
                break;
            }
            this.vo5p9AUA[i10] = nUIvmoc2;
            nUIvmoc2.rJCQt16(this, i10);
            i10 = i11;
        }
        this.vo5p9AUA[i10] = nUIvmoc;
        nUIvmoc.rJCQt16(this, i10);
    }

    @Override // p269io.netty.util.internal.Gyx10a
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public boolean ajI4U(NUIvmoc nUIvmoc) {
        int iN84TFkA9 = nUIvmoc.n84TFkA9(this);
        if (!dUI84(nUIvmoc, iN84TFkA9)) {
            return false;
        }
        nUIvmoc.rJCQt16(this, -1);
        int i10 = this.gmzPK - 1;
        this.gmzPK = i10;
        if (i10 == 0 || i10 == iN84TFkA9) {
            this.vo5p9AUA[iN84TFkA9] = null;
            return true;
        }
        NUIvmoc[] nUIvmocArr = this.vo5p9AUA;
        NUIvmoc nUIvmoc2 = nUIvmocArr[i10];
        nUIvmocArr[iN84TFkA9] = nUIvmoc2;
        nUIvmocArr[i10] = null;
        if (this.njNibPNp.compare(nUIvmoc, nUIvmoc2) < 0) {
            zDWsfFRp(iN84TFkA9, nUIvmoc2);
        } else {
            ivfTYNl(iN84TFkA9, nUIvmoc2);
        }
        return true;
    }

    @Override // java.util.Queue
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public NUIvmoc peek() {
        if (this.gmzPK == 0) {
            return null;
        }
        return this.vo5p9AUA[0];
    }

    @Override // java.util.Queue
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public boolean offer(NUIvmoc nUIvmoc) {
        if (nUIvmoc.n84TFkA9(this) == -1) {
            int i10 = this.gmzPK;
            NUIvmoc[] nUIvmocArr = this.vo5p9AUA;
            if (i10 >= nUIvmocArr.length) {
                this.vo5p9AUA = (NUIvmoc[]) Arrays.copyOf(nUIvmocArr, nUIvmocArr.length + (nUIvmocArr.length < 64 ? nUIvmocArr.length + 2 : nUIvmocArr.length >>> 1));
            }
            int i11 = this.gmzPK;
            this.gmzPK = i11 + 1;
            ivfTYNl(i11, nUIvmoc);
            return true;
        }
        throw new IllegalArgumentException("e.priorityQueueIndex(): " + nUIvmoc.n84TFkA9(this) + " (expected: -1) + e: " + nUIvmoc);
    }

    @Override // p269io.netty.util.internal.Gyx10a
    public void r5PETn() {
        this.gmzPK = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        try {
            return ajI4U((NUIvmoc) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.gmzPK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return Arrays.copyOf(this.vo5p9AUA, this.gmzPK);
    }

    @Override // java.util.Queue
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public NUIvmoc poll() {
        if (this.gmzPK == 0) {
            return null;
        }
        NUIvmoc nUIvmoc = this.vo5p9AUA[0];
        nUIvmoc.rJCQt16(this, -1);
        NUIvmoc[] nUIvmocArr = this.vo5p9AUA;
        int i10 = this.gmzPK - 1;
        this.gmzPK = i10;
        NUIvmoc nUIvmoc2 = nUIvmocArr[i10];
        nUIvmocArr[i10] = null;
        if (i10 != 0) {
            zDWsfFRp(0, nUIvmoc2);
        }
        return nUIvmoc;
    }

    public final void zDWsfFRp(int i10, NUIvmoc nUIvmoc) {
        int i11 = this.gmzPK >>> 1;
        while (i10 < i11) {
            int i12 = i10 << 1;
            int i13 = i12 + 1;
            NUIvmoc[] nUIvmocArr = this.vo5p9AUA;
            NUIvmoc nUIvmoc2 = nUIvmocArr[i13];
            int i14 = i12 + 2;
            if (i14 >= this.gmzPK || this.njNibPNp.compare(nUIvmoc2, nUIvmocArr[i14]) <= 0) {
                i14 = i13;
            } else {
                nUIvmoc2 = this.vo5p9AUA[i14];
            }
            if (this.njNibPNp.compare(nUIvmoc, nUIvmoc2) <= 0) {
                break;
            }
            this.vo5p9AUA[i10] = nUIvmoc2;
            nUIvmoc2.rJCQt16(this, i10);
            i10 = i14;
        }
        this.vo5p9AUA[i10] = nUIvmoc;
        nUIvmoc.rJCQt16(this, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i10 = this.gmzPK;
        if (length < i10) {
            return Arrays.copyOf(this.vo5p9AUA, i10, objArr.getClass());
        }
        System.arraycopy(this.vo5p9AUA, 0, objArr, 0, i10);
        int length2 = objArr.length;
        int i11 = this.gmzPK;
        if (length2 > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }
}
