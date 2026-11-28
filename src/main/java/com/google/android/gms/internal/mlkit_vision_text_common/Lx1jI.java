package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends HicDZW implements ListIterator {
    public final /* synthetic */ Bv3FS zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Bv3FS bv3FS) {
        super(bv3FS);
        this.zYD7SXW6 = bv3FS;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        boolean zIsEmpty = this.zYD7SXW6.isEmpty();
        eszJ2B0a();
        ((ListIterator) this.njNibPNp).add(obj);
        this.zYD7SXW6.fdmP9GD.zzb++;
        if (zIsEmpty) {
            this.zYD7SXW6.aXYSYCVY();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        eszJ2B0a();
        return ((ListIterator) this.njNibPNp).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        eszJ2B0a();
        return ((ListIterator) this.njNibPNp).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        eszJ2B0a();
        return ((ListIterator) this.njNibPNp).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        eszJ2B0a();
        return ((ListIterator) this.njNibPNp).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        eszJ2B0a();
        ((ListIterator) this.njNibPNp).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Bv3FS bv3FS, int i10) {
        super(bv3FS, ((List) bv3FS.vo5p9AUA).listIterator(i10));
        this.zYD7SXW6 = bv3FS;
    }
}
