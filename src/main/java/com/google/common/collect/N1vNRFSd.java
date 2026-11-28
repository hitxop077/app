package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd extends GU39Hcg implements Serializable {
    private static final long serialVersionUID = 0;
    transient XHtY1tQ backingMap;
    transient long size;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RFQ3AA8 {
        public AAnYcst() {
            super();
        }

        @Override // com.google.common.collect.N1vNRFSd.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public QwG7ExJ.MY3jR aXYSYCVY(int i10) {
            return N1vNRFSd.this.backingMap.dUI84(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RFQ3AA8 {
        public MY3jR() {
            super();
        }

        @Override // com.google.common.collect.N1vNRFSd.RFQ3AA8
        public Object aXYSYCVY(int i10) {
            return N1vNRFSd.this.backingMap.rjljd6i(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class RFQ3AA8 implements Iterator {
        public int gmzPK;
        public int njNibPNp;
        public int vo5p9AUA = -1;

        public RFQ3AA8() {
            this.njNibPNp = N1vNRFSd.this.backingMap.ivfTYNl();
            this.gmzPK = N1vNRFSd.this.backingMap.zDWsfFRp;
        }

        public abstract Object aXYSYCVY(int i10);

        public final void eszJ2B0a() {
            if (N1vNRFSd.this.backingMap.zDWsfFRp != this.gmzPK) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            eszJ2B0a();
            return this.njNibPNp >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objAXYSYCVY = aXYSYCVY(this.njNibPNp);
            int i10 = this.njNibPNp;
            this.vo5p9AUA = i10;
            this.njNibPNp = N1vNRFSd.this.backingMap.rtsRj(i10);
            return objAXYSYCVY;
        }

        @Override // java.util.Iterator
        public void remove() {
            eszJ2B0a();
            Wg91SLQ.ivfTYNl(this.vo5p9AUA != -1);
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            n1vNRFSd.size -= (long) n1vNRFSd.backingMap.c1pvtY(this.vo5p9AUA);
            this.njNibPNp = N1vNRFSd.this.backingMap.oyaOvpOs(this.njNibPNp, this.vo5p9AUA);
            this.vo5p9AUA = -1;
            this.gmzPK = N1vNRFSd.this.backingMap.zDWsfFRp;
        }
    }

    public N1vNRFSd(int i10) {
        this.backingMap = newBackingMap(i10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iELbhX59K = ZzUok5.eLbhX59K(objectInputStream);
        this.backingMap = newBackingMap(3);
        ZzUok5.aXYSYCVY(this, objectInputStream, iELbhX59K);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ZzUok5.ivfTYNl(this, objectOutputStream);
    }

    @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
    public final int add(Object obj, int i10) {
        if (i10 == 0) {
            return count(obj);
        }
        com.google.common.base.O5Z56VT6.dUI84(i10 > 0, "occurrences cannot be negative: %s", i10);
        int iUTIfLNK0 = this.backingMap.uTIfLNK0(obj);
        if (iUTIfLNK0 == -1) {
            this.backingMap.n84TFkA9(obj, i10);
            this.size += (long) i10;
            return 0;
        }
        int iQLLw0g = this.backingMap.qLLw0g(iUTIfLNK0);
        long j10 = i10;
        long j11 = ((long) iQLLw0g) + j10;
        com.google.common.base.O5Z56VT6.rjljd6i(j11 <= 2147483647L, "too many occurrences: %s", j11);
        this.backingMap.nyeBEo(iUTIfLNK0, (int) j11);
        this.size += j10;
        return iQLLw0g;
    }

    public void addTo(QwG7ExJ qwG7ExJ) {
        com.google.common.base.O5Z56VT6.uYRSwDm(qwG7ExJ);
        int iIvfTYNl = this.backingMap.ivfTYNl();
        while (iIvfTYNl >= 0) {
            qwG7ExJ.add(this.backingMap.rjljd6i(iIvfTYNl), this.backingMap.qLLw0g(iIvfTYNl));
            iIvfTYNl = this.backingMap.rtsRj(iIvfTYNl);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.eszJ2B0a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.QwG7ExJ
    public final int count(Object obj) {
        return this.backingMap.osx7Pl0E(obj);
    }

    @Override // com.google.common.collect.GU39Hcg
    public final int distinctElements() {
        return this.backingMap.wtGiK9b();
    }

    @Override // com.google.common.collect.GU39Hcg
    public final Iterator<Object> elementIterator() {
        return new MY3jR();
    }

    @Override // com.google.common.collect.GU39Hcg
    public final Iterator<QwG7ExJ.MY3jR> entryIterator() {
        return new AAnYcst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<Object> iterator() {
        return JyjRhy.dUI84(this);
    }

    public abstract XHtY1tQ newBackingMap(int i10);

    @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
    public final int remove(Object obj, int i10) {
        if (i10 == 0) {
            return count(obj);
        }
        com.google.common.base.O5Z56VT6.dUI84(i10 > 0, "occurrences cannot be negative: %s", i10);
        int iUTIfLNK0 = this.backingMap.uTIfLNK0(obj);
        if (iUTIfLNK0 == -1) {
            return 0;
        }
        int iQLLw0g = this.backingMap.qLLw0g(iUTIfLNK0);
        if (iQLLw0g > i10) {
            this.backingMap.nyeBEo(iUTIfLNK0, iQLLw0g - i10);
        } else {
            this.backingMap.c1pvtY(iUTIfLNK0);
            i10 = iQLLw0g;
        }
        this.size -= (long) i10;
        return iQLLw0g;
    }

    @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
    public final int setCount(Object obj, int i10) {
        Wg91SLQ.aXYSYCVY(i10, "count");
        XHtY1tQ xHtY1tQ = this.backingMap;
        int iBsO5Vo = i10 == 0 ? xHtY1tQ.bsO5Vo(obj) : xHtY1tQ.n84TFkA9(obj, i10);
        this.size += (long) (i10 - iBsO5Vo);
        return iBsO5Vo;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public final int size() {
        return com.google.common.primitives.LNd998w.rjljd6i(this.size);
    }

    @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
    public final boolean setCount(Object obj, int i10, int i11) {
        Wg91SLQ.aXYSYCVY(i10, "oldCount");
        Wg91SLQ.aXYSYCVY(i11, "newCount");
        int iUTIfLNK0 = this.backingMap.uTIfLNK0(obj);
        if (iUTIfLNK0 == -1) {
            if (i10 != 0) {
                return false;
            }
            if (i11 > 0) {
                this.backingMap.n84TFkA9(obj, i11);
                this.size += (long) i11;
            }
            return true;
        }
        if (this.backingMap.qLLw0g(iUTIfLNK0) != i10) {
            return false;
        }
        if (i11 == 0) {
            this.backingMap.c1pvtY(iUTIfLNK0);
            this.size -= (long) i10;
        } else {
            this.backingMap.nyeBEo(iUTIfLNK0, i11);
            this.size += (long) (i11 - i10);
        }
        return true;
    }
}
