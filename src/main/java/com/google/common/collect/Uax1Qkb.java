package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Uax1Qkb extends TYys0Y implements Serializable {
    private static final long serialVersionUID = 0;
    final TYys0Y ordering;

    public Uax1Qkb(TYys0Y tYys0Y) {
        this.ordering = tYys0Y;
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return this.ordering.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Uax1Qkb) {
            return this.ordering.equals(((Uax1Qkb) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ 957692532;
    }

    @Override // com.google.common.collect.TYys0Y
    public <S> TYys0Y nullsLast() {
        return this.ordering.nullsLast();
    }

    @Override // com.google.common.collect.TYys0Y
    public <S> TYys0Y reverse() {
        return this.ordering.reverse().nullsLast();
    }

    public String toString() {
        return this.ordering + ".nullsFirst()";
    }

    @Override // com.google.common.collect.TYys0Y
    public <S> TYys0Y nullsFirst() {
        return this;
    }
}
