package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class F2eIDhA8 extends FOuNY implements Set {
    @Override // com.google.common.collect.FOuNY, com.google.common.collect.XaeRKn
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return NrgHOGN.eszJ2B0a(this, obj);
    }

    public int standardHashCode() {
        return NrgHOGN.zDWsfFRp(this);
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        return NrgHOGN.rjljd6i(this, (Collection) com.google.common.base.O5Z56VT6.uYRSwDm(collection));
    }
}
