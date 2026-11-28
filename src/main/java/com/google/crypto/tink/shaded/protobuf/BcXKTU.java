package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BcXKTU extends AbstractList implements GMtmhHQ, RandomAccess {
    public final GMtmhHQ njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Iterator {
        public Iterator njNibPNp;

        public AAnYcst() {
            this.njNibPNp = BcXKTU.this.njNibPNp.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.njNibPNp.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ListIterator {
        public ListIterator njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public MY3jR(int i10) {
            this.vo5p9AUA = i10;
            this.njNibPNp = BcXKTU.this.njNibPNp.listIterator(i10);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.njNibPNp.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.njNibPNp.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.njNibPNp.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.njNibPNp.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.njNibPNp.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    public BcXKTU(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public void fDw2PHn(HicDZW hicDZW) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new AAnYcst();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public Object jAM6dcNA(int i10) {
        return this.njNibPNp.jAM6dcNA(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new MY3jR(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.njNibPNp.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public List uYRSwDm() {
        return this.njNibPNp.uYRSwDm();
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i10) {
        return (String) this.njNibPNp.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public GMtmhHQ mK94T() {
        return this;
    }
}
