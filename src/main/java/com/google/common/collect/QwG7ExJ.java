package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface QwG7ExJ extends Collection {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        int getCount();

        Object getElement();
    }

    int add(Object obj, int i10);

    @Override // java.util.Collection, com.google.common.collect.QwG7ExJ
    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection collection);

    int count(Object obj);

    Set elementSet();

    Set entrySet();

    int remove(Object obj, int i10);

    @Override // java.util.Collection, com.google.common.collect.QwG7ExJ
    boolean remove(Object obj);

    int setCount(Object obj, int i10);

    boolean setCount(Object obj, int i10, int i11);

    @Override // java.util.Collection, com.google.common.collect.QwG7ExJ
    int size();
}
