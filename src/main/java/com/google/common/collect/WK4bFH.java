package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WK4bFH extends TYys0Y implements Serializable {
    private static final long serialVersionUID = 0;
    final TYys0Y forwardOrder;

    public WK4bFH(TYys0Y tYys0Y) {
        this.forwardOrder = (TYys0Y) com.google.common.base.O5Z56VT6.uYRSwDm(tYys0Y);
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.forwardOrder.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof WK4bFH) {
            return this.forwardOrder.equals(((WK4bFH) obj).forwardOrder);
        }
        return false;
    }

    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E max(E e10, E e11) {
        return (E) this.forwardOrder.min(e10, e11);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E min(E e10, E e11) {
        return (E) this.forwardOrder.max(e10, e11);
    }

    @Override // com.google.common.collect.TYys0Y
    public <S> TYys0Y reverse() {
        return this.forwardOrder;
    }

    public String toString() {
        return this.forwardOrder + ".reverse()";
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E max(E e10, E e11, E e12, E... eArr) {
        return (E) this.forwardOrder.min(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E min(E e10, E e11, E e12, E... eArr) {
        return (E) this.forwardOrder.max(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E max(Iterator<E> it2) {
        return (E) this.forwardOrder.min(it2);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E min(Iterator<E> it2) {
        return (E) this.forwardOrder.max(it2);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E max(Iterable<E> iterable) {
        return (E) this.forwardOrder.min(iterable);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> E min(Iterable<E> iterable) {
        return (E) this.forwardOrder.max(iterable);
    }
}
