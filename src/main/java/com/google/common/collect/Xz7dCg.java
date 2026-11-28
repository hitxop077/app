package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Xz7dCg extends TYys0Y implements Serializable {
    static final Xz7dCg INSTANCE = new Xz7dCg();
    private static final long serialVersionUID = 0;

    private Xz7dCg() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.TYys0Y, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return obj.toString().compareTo(obj2.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
