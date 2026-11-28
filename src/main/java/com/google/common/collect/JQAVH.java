package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH implements AM305 {
    public abstract void add(SUkpKn2 sUkpKn2);

    public void addAll(AM305 am305) {
        addAll(am305.asRanges());
    }

    public void clear() {
        remove(SUkpKn2.all());
    }

    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    @Override // com.google.common.collect.AM305
    public abstract boolean encloses(SUkpKn2 sUkpKn2);

    public boolean enclosesAll(AM305 am305) {
        return enclosesAll(am305.asRanges());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AM305) {
            return asRanges().equals(((AM305) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // com.google.common.collect.AM305
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    public abstract SUkpKn2 rangeContaining(Comparable comparable);

    public abstract void remove(SUkpKn2 sUkpKn2);

    @Override // com.google.common.collect.AM305
    public void removeAll(AM305 am305) {
        removeAll(am305.asRanges());
    }

    public final String toString() {
        return asRanges().toString();
    }

    public void addAll(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            add((SUkpKn2) it2.next());
        }
    }

    public boolean enclosesAll(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            if (!encloses((SUkpKn2) it2.next())) {
                return false;
            }
        }
        return true;
    }

    public void removeAll(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            remove((SUkpKn2) it2.next());
        }
    }
}
