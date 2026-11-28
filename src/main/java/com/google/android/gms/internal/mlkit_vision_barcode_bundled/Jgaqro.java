package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jgaqro implements Iterator {
    public Iterator gmzPK;
    public int njNibPNp = -1;
    public boolean vo5p9AUA;
    public final /* synthetic */ WK4bFH zYD7SXW6;

    public /* synthetic */ Jgaqro(WK4bFH wK4bFH, PEHS84h pEHS84h) {
        this.zYD7SXW6 = wK4bFH;
    }

    public final Iterator eszJ2B0a() {
        if (this.gmzPK == null) {
            this.gmzPK = this.zYD7SXW6.gmzPK.entrySet().iterator();
        }
        return this.gmzPK;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.njNibPNp + 1;
        WK4bFH wK4bFH = this.zYD7SXW6;
        if (i10 >= wK4bFH.vo5p9AUA) {
            return !wK4bFH.gmzPK.isEmpty() && eszJ2B0a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.vo5p9AUA = true;
        int i10 = this.njNibPNp + 1;
        this.njNibPNp = i10;
        WK4bFH wK4bFH = this.zYD7SXW6;
        return i10 < wK4bFH.vo5p9AUA ? (Mxizm49z) wK4bFH.njNibPNp[i10] : (Map.Entry) eszJ2B0a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.vo5p9AUA) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.vo5p9AUA = false;
        this.zYD7SXW6.oyaOvpOs();
        int i10 = this.njNibPNp;
        WK4bFH wK4bFH = this.zYD7SXW6;
        if (i10 >= wK4bFH.vo5p9AUA) {
            eszJ2B0a().remove();
        } else {
            this.njNibPNp = i10 - 1;
            wK4bFH.jAM6dcNA(i10);
        }
    }
}
