package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QLaNltKD extends UvR31Td implements ListIterator {
    public final /* synthetic */ YcaGN zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(YcaGN ycaGN) {
        super(ycaGN);
        this.zYD7SXW6 = ycaGN;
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
    public QLaNltKD(YcaGN ycaGN, int i10) {
        super(ycaGN, ((List) ycaGN.vo5p9AUA).listIterator(i10));
        this.zYD7SXW6 = ycaGN;
    }
}
