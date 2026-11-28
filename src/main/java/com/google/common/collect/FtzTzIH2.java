package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FtzTzIH2 extends IvVqPzQ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Serializable {
        private static final long serialVersionUID = 0;
        private final IGmZk domain;

        private Object readResolve() {
            return new FtzTzIH2(this.domain);
        }

        private AAnYcst(IGmZk iGmZk) {
            this.domain = iGmZk;
        }
    }

    public FtzTzIH2(IGmZk iGmZk) {
        super(iGmZk);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public UhFXwfhx asList() {
        return UhFXwfhx.of();
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return false;
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp createDescendingSet() {
        return KeEzd6Yp.emptySet(TYys0Y.natural().reverse());
    }

    @Override // com.google.common.collect.GAJbYy, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj instanceof Set) {
            return ((Set) obj).isEmpty();
        }
        return false;
    }

    @Override // com.google.common.collect.GAJbYy, java.util.Collection, java.util.Set
    public int hashCode() {
        return 0;
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public int indexOf(Object obj) {
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.common.collect.GAJbYy
    public boolean isHashCodeFast() {
        return true;
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.IvVqPzQ
    public SUkpKn2 range() {
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 0;
    }

    @Override // com.google.common.collect.IvVqPzQ, java.util.AbstractCollection
    public String toString() {
        return p497q7.SFMiYa.SMS_CONSENT_LIST_V2;
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new AAnYcst(this.domain);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Acgsei descendingIterator() {
        return DfHk7.dUI84();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.SortedSet
    public Comparable first() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return DfHk7.dUI84();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.SortedSet
    public Comparable last() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.IvVqPzQ
    public SUkpKn2 range(U080F u080f, U080F u080f2) {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.IvVqPzQ
    public IvVqPzQ intersection(IvVqPzQ ivVqPzQ) {
        return this;
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp
    public IvVqPzQ headSetImpl(Comparable comparable, boolean z10) {
        return this;
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp
    public IvVqPzQ tailSetImpl(Comparable comparable, boolean z10) {
        return this;
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp
    public IvVqPzQ subSetImpl(Comparable comparable, boolean z10, Comparable comparable2, boolean z11) {
        return this;
    }
}
