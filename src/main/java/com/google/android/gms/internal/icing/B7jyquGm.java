package com.google.android.gms.internal.icing;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B7jyquGm extends AbstractList implements RandomAccess, IJQvNt {
    public final IJQvNt njNibPNp;

    public B7jyquGm(IJQvNt iJQvNt) {
        this.njNibPNp = iJQvNt;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((CuakH3s9) this.njNibPNp).get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new MkXy0K3(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new CadWAic(this, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.njNibPNp.size();
    }

    @Override // com.google.android.gms.internal.icing.IJQvNt
    public final List zzh() {
        return this.njNibPNp.zzh();
    }

    @Override // com.google.android.gms.internal.icing.IJQvNt
    public final IJQvNt oZ7qYn() {
        return this;
    }
}
