package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class S104V extends GAJbYy {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Serializable {
        private static final long serialVersionUID = 0;
        final QeEV5ji map;

        public MY3jR(QeEV5ji qeEV5ji) {
            this.map = qeEV5ji;
        }

        public Object readResolve() {
            return this.map.entrySet();
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = map().get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.GAJbYy, java.util.Collection, java.util.Set
    public int hashCode() {
        return map().hashCode();
    }

    @Override // com.google.common.collect.GAJbYy
    public boolean isHashCodeFast() {
        return map().isHashCodeFast();
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return map().isPartialView();
    }

    public abstract QeEV5ji map();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return map().size();
    }

    @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new MY3jR(map());
    }
}
