package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IGWlX extends UhFXwfhx {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Serializable {
        private static final long serialVersionUID = 0;
        final Wl27nX2 collection;

        public MY3jR(Wl27nX2 wl27nX2) {
            this.collection = wl27nX2;
        }

        public Object readResolve() {
            return this.collection.asList();
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return delegateCollection().contains(obj);
    }

    public abstract Wl27nX2 delegateCollection();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return delegateCollection().isEmpty();
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return delegateCollection().isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return delegateCollection().size();
    }

    @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new MY3jR(delegateCollection());
    }
}
