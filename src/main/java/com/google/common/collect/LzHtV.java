package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LzHtV extends TYys0Y implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<Object> comparator;

    public LzHtV(Comparator<Object> comparator) {
        this.comparator = (Comparator) com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.comparator.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LzHtV) {
            return this.comparator.equals(((LzHtV) obj).comparator);
        }
        return false;
    }

    public int hashCode() {
        return this.comparator.hashCode();
    }

    public String toString() {
        return this.comparator.toString();
    }
}
