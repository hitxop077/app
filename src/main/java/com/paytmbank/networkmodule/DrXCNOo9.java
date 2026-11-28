package com.paytmbank.networkmodule;

import java.util.LinkedList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class DrXCNOo9 extends LinkedList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1886a = 10;

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public final boolean add(Object obj) {
        boolean zAdd = super.add(obj);
        while (zAdd && size() > this.f1886a) {
            remove();
        }
        return zAdd;
    }
}
