package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS extends LNd998w implements XyHtCm {
    private static final long serialVersionUID = 7431625294878419160L;

    public Bv3FS(Map<Object, Collection<Object>> map) {
        super(map);
    }

    @Override // com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public Map<Object, Collection<Object>> asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.LNd998w
    public abstract Set<Object> createCollection();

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
        return Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.common.collect.LNd998w
    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return new LNd998w.SFMiYa(obj, (Set) collection);
    }

    @Override // com.google.common.collect.LNd998w
    public Set<Object> createUnmodifiableEmptyCollection() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.collect.LNd998w, com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public Set<Map.Entry<Object, Object>> entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.LNd998w, com.google.common.collect.Ncz6mJ
    public Set<Object> get(Object obj) {
        return (Set) super.get(obj);
    }

    @Override // com.google.common.collect.LNd998w
    public Set<Object> removeAll(Object obj) {
        return (Set) super.removeAll(obj);
    }

    @Override // com.google.common.collect.LNd998w
    public Set<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        return (Set) super.replaceValues(obj, iterable);
    }
}
