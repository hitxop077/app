package com.paytm.network.utils;

import java.util.LinkedList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SizeLimitedList<E> extends LinkedList<E> {
    private int limit;

    public SizeLimitedList(int i10) {
        this.limit = i10;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public boolean add(E e10) {
        boolean zAdd = super.add(e10);
        while (zAdd && size() > this.limit) {
            super.remove();
        }
        return zAdd;
    }
}
