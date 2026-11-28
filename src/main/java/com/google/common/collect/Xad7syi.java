package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Xad7syi extends SvaBAkIt {
    private final QeEV5ji map;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Serializable {
        private static final long serialVersionUID = 0;
        final QeEV5ji map;

        public MY3jR(QeEV5ji qeEV5ji) {
            this.map = qeEV5ji;
        }

        public Object readResolve() {
            return this.map.keySet();
        }
    }

    public Xad7syi(QeEV5ji qeEV5ji) {
        this.map = qeEV5ji;
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.SvaBAkIt
    public Object get(int i10) {
        return ((Map.Entry) this.map.entrySet().asList().get(i10)).getKey();
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.map.size();
    }

    @Override // com.google.common.collect.SvaBAkIt, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new MY3jR(this.map);
    }

    @Override // com.google.common.collect.SvaBAkIt, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return this.map.keyIterator();
    }
}
