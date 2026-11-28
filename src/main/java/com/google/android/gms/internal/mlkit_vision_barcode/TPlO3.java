package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class TPlO3 implements Iterator {
    public int gmzPK = -1;
    public int njNibPNp;
    public int vo5p9AUA;
    public final /* synthetic */ D4KLUvX zYD7SXW6;

    public /* synthetic */ TPlO3(D4KLUvX d4KLUvX, Db8eU7XV db8eU7XV) {
        this.zYD7SXW6 = d4KLUvX;
        this.njNibPNp = d4KLUvX.zzf;
        this.vo5p9AUA = d4KLUvX.zze();
    }

    public final void aXYSYCVY() {
        if (this.zYD7SXW6.zzf != this.njNibPNp) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object eszJ2B0a(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.vo5p9AUA >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        aXYSYCVY();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.vo5p9AUA;
        this.gmzPK = i10;
        Object objEszJ2B0a = eszJ2B0a(i10);
        this.vo5p9AUA = this.zYD7SXW6.zzf(this.vo5p9AUA);
        return objEszJ2B0a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        aXYSYCVY();
        LksRT6.osx7Pl0E(this.gmzPK >= 0, "no calls to next() since the last call to remove()");
        this.njNibPNp += 32;
        int i10 = this.gmzPK;
        D4KLUvX d4KLUvX = this.zYD7SXW6;
        d4KLUvX.remove(D4KLUvX.zzg(d4KLUvX, i10));
        this.vo5p9AUA--;
        this.gmzPK = -1;
    }
}
