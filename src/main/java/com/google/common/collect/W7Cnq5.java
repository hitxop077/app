package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 implements Ncz6mJ {
    private transient Map<Object, Collection<Object>> asMap;
    private transient Collection<Map.Entry<Object, Object>> entries;
    private transient Set<Object> keySet;
    private transient QwG7ExJ keys;
    private transient Collection<Object> values;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends MY3jR implements Set {
        public AAnYcst() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return NrgHOGN.eszJ2B0a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return NrgHOGN.zDWsfFRp(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Kb9URZ.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // com.google.common.collect.Kb9URZ.RFQ3AA8
        public Ncz6mJ aXYSYCVY() {
            return W7Cnq5.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return W7Cnq5.this.entryIterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AbstractCollection {
        public RFQ3AA8() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            W7Cnq5.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return W7Cnq5.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return W7Cnq5.this.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return W7Cnq5.this.size();
        }
    }

    @Override // com.google.common.collect.Ncz6mJ
    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.asMap;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.Ncz6mJ
    public boolean containsEntry(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean containsValue(Object obj) {
        Iterator<Collection<Object>> it2 = asMap().values().iterator();
        while (it2.hasNext()) {
            if (it2.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map createAsMap();

    public abstract Collection createEntries();

    public abstract Set createKeySet();

    public abstract QwG7ExJ createKeys();

    public abstract Collection createValues();

    @Override // com.google.common.collect.Ncz6mJ
    public Collection entries() {
        Collection<Map.Entry<Object, Object>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public abstract Iterator entryIterator();

    public boolean equals(Object obj) {
        return Kb9URZ.eszJ2B0a(this, obj);
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.Ncz6mJ
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.Ncz6mJ
    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.keySet = setCreateKeySet;
        return setCreateKeySet;
    }

    public QwG7ExJ keys() {
        QwG7ExJ qwG7ExJ = this.keys;
        if (qwG7ExJ != null) {
            return qwG7ExJ;
        }
        QwG7ExJ qwG7ExJCreateKeys = createKeys();
        this.keys = qwG7ExJCreateKeys;
        return qwG7ExJCreateKeys;
    }

    @Override // com.google.common.collect.Ncz6mJ
    public abstract boolean put(Object obj, Object obj2);

    public boolean putAll(Object obj, Iterable<Object> iterable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it2 = iterable.iterator();
        return it2.hasNext() && DfHk7.eszJ2B0a(get(obj), it2);
    }

    @Override // com.google.common.collect.Ncz6mJ
    public boolean remove(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    public abstract Iterator valueIterator();

    @Override // com.google.common.collect.Ncz6mJ
    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    @Override // com.google.common.collect.Ncz6mJ
    public boolean putAll(Ncz6mJ ncz6mJ) {
        boolean zPut = false;
        for (Map.Entry entry : ncz6mJ.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }
}
