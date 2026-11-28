package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Pjwub extends TYys0Y implements Serializable {
    static final Pjwub INSTANCE = new Pjwub();
    private static final long serialVersionUID = 0;
    private transient TYys0Y nullsFirst;
    private transient TYys0Y nullsLast;

    private Pjwub() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.TYys0Y
    public <S extends Comparable<?>> TYys0Y nullsFirst() {
        TYys0Y tYys0Y = this.nullsFirst;
        if (tYys0Y != null) {
            return tYys0Y;
        }
        TYys0Y tYys0YNullsFirst = super.nullsFirst();
        this.nullsFirst = tYys0YNullsFirst;
        return tYys0YNullsFirst;
    }

    @Override // com.google.common.collect.TYys0Y
    public <S extends Comparable<?>> TYys0Y nullsLast() {
        TYys0Y tYys0Y = this.nullsLast;
        if (tYys0Y != null) {
            return tYys0Y;
        }
        TYys0Y tYys0YNullsLast = super.nullsLast();
        this.nullsLast = tYys0YNullsLast;
        return tYys0YNullsLast;
    }

    @Override // com.google.common.collect.TYys0Y
    public <S extends Comparable<?>> TYys0Y reverse() {
        return QKCGraM.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable);
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable2);
        return comparable.compareTo(comparable2);
    }
}
