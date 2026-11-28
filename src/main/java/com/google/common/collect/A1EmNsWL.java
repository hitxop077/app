package com.google.common.collect;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class A1EmNsWL extends N1vNRFSd {
    public A1EmNsWL(int i10) {
        super(i10);
    }

    public static <E> A1EmNsWL create() {
        return create(3);
    }

    @Override // com.google.common.collect.GU39Hcg, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.GU39Hcg, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.N1vNRFSd
    public XHtY1tQ newBackingMap(int i10) {
        return new ZwLPSrZ(i10);
    }

    public static <E> A1EmNsWL create(int i10) {
        return new A1EmNsWL(i10);
    }

    public static <E> A1EmNsWL create(Iterable<? extends E> iterable) {
        A1EmNsWL a1EmNsWLCreate = create(JyjRhy.osx7Pl0E(iterable));
        JnxaAci.eszJ2B0a(a1EmNsWLCreate, iterable);
        return a1EmNsWLCreate;
    }
}
