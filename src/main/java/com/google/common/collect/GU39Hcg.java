package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg extends AbstractCollection implements QwG7ExJ {
    private transient Set<Object> elementSet;
    private transient Set<QwG7ExJ.MY3jR> entrySet;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends JyjRhy.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // com.google.common.collect.JyjRhy.RFQ3AA8
        public QwG7ExJ aXYSYCVY() {
            return GU39Hcg.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return GU39Hcg.this.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return GU39Hcg.this.distinctElements();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JyjRhy.AAnYcst {
        public MY3jR() {
        }

        @Override // com.google.common.collect.JyjRhy.AAnYcst
        public QwG7ExJ aXYSYCVY() {
            return GU39Hcg.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return GU39Hcg.this.elementIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<Object> collection) {
        return JyjRhy.eLbhX59K(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new MY3jR();
    }

    public Set<QwG7ExJ.MY3jR> createEntrySet() {
        return new AAnYcst();
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

    public Set<Object> elementSet() {
        Set<Object> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    public abstract Iterator entryIterator();

    public Set<QwG7ExJ.MY3jR> entrySet() {
        Set<QwG7ExJ.MY3jR> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<QwG7ExJ.MY3jR> setCreateEntrySet = createEntrySet();
        this.entrySet = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return JyjRhy.zDWsfFRp(this, obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // com.google.common.collect.QwG7ExJ
    public abstract int remove(Object obj, int i10);

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public final boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return JyjRhy.oZ7qYn(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return JyjRhy.rjljd6i(this, collection);
    }

    @Override // com.google.common.collect.QwG7ExJ
    public int setCount(Object obj, int i10) {
        return JyjRhy.zPJpxWz(this, obj, i10);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.QwG7ExJ
    public int add(Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.QwG7ExJ
    public boolean setCount(Object obj, int i10, int i11) {
        return JyjRhy.qLLw0g(this, obj, i10, i11);
    }
}
