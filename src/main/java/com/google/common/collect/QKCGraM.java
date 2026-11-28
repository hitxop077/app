package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QKCGraM extends TYys0Y implements Serializable {
    static final QKCGraM INSTANCE = new QKCGraM();
    private static final long serialVersionUID = 0;

    private QKCGraM() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.TYys0Y
    public <S extends Comparable<?>> TYys0Y reverse() {
        return TYys0Y.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E max(E e10, E e11) {
        return (E) Pjwub.INSTANCE.min(e10, e11);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E min(E e10, E e11) {
        return (E) Pjwub.INSTANCE.max(e10, e11);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E max(E e10, E e11, E e12, E... eArr) {
        return (E) Pjwub.INSTANCE.min(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E min(E e10, E e11, E e12, E... eArr) {
        return (E) Pjwub.INSTANCE.max(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E max(Iterator<E> it2) {
        return (E) Pjwub.INSTANCE.min(it2);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E min(Iterator<E> it2) {
        return (E) Pjwub.INSTANCE.max(it2);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) Pjwub.INSTANCE.min(iterable);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) Pjwub.INSTANCE.max(iterable);
    }
}
