package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class H8UuVVi implements Iterator {
    public int gmzPK = -1;
    public int njNibPNp;
    public int vo5p9AUA;
    public final /* synthetic */ AliKj1I zYD7SXW6;

    public /* synthetic */ H8UuVVi(AliKj1I aliKj1I, XR9Xco xR9Xco) {
        this.zYD7SXW6 = aliKj1I;
        this.njNibPNp = aliKj1I.zzf;
        this.vo5p9AUA = aliKj1I.zze();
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
        Do6pME6L.zDWsfFRp(this.gmzPK >= 0, "no calls to next() since the last call to remove()");
        this.njNibPNp += 32;
        int i10 = this.gmzPK;
        AliKj1I aliKj1I = this.zYD7SXW6;
        aliKj1I.remove(AliKj1I.zzg(aliKj1I, i10));
        this.vo5p9AUA--;
        this.gmzPK = -1;
    }
}
