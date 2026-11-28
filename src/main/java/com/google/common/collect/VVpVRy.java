package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends TYys0Y implements Serializable {
    static final VVpVRy INSTANCE = new VVpVRy();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return 0;
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> UhFXwfhx immutableSortedCopy(Iterable<E> iterable) {
        return UhFXwfhx.copyOf(iterable);
    }

    @Override // com.google.common.collect.TYys0Y
    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return XVd5q.rjljd6i(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }

    @Override // com.google.common.collect.TYys0Y
    public <S> TYys0Y reverse() {
        return this;
    }
}
