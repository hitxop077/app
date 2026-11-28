package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 extends LNd998w implements AWBQ0Hz {
    private static final long serialVersionUID = 6588350623831699109L;

    public RFQ3AA8(Map<Object, Collection<Object>> map) {
        super(map);
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public Map<Object, Collection<Object>> asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.LNd998w
    public abstract List<Object> createCollection();

    @Override // com.google.common.collect.W7Cnq5
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.LNd998w, com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.LNd998w
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.LNd998w
    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.common.collect.LNd998w
    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return wrapList(obj, (List) collection, null);
    }

    @Override // com.google.common.collect.LNd998w
    public List<Object> createUnmodifiableEmptyCollection() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.LNd998w, com.google.common.collect.Ncz6mJ
    public List<Object> get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // com.google.common.collect.LNd998w
    public List<Object> removeAll(Object obj) {
        return (List) super.removeAll(obj);
    }

    @Override // com.google.common.collect.LNd998w
    public List<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        return (List) super.replaceValues(obj, iterable);
    }
}
