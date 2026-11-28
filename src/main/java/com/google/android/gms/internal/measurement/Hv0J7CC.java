package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Hv0J7CC implements Iterator {
    public Iterator gmzPK;
    public int njNibPNp;
    public boolean vo5p9AUA;
    public final /* synthetic */ LY3N1znH zYD7SXW6;

    public final Iterator eszJ2B0a() {
        if (this.gmzPK == null) {
            this.gmzPK = this.zYD7SXW6.gmzPK.entrySet().iterator();
        }
        return this.gmzPK;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp + 1 < this.zYD7SXW6.vo5p9AUA || (!this.zYD7SXW6.gmzPK.isEmpty() && eszJ2B0a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.vo5p9AUA = true;
        int i10 = this.njNibPNp + 1;
        this.njNibPNp = i10;
        return i10 < this.zYD7SXW6.vo5p9AUA ? (P79vkN) this.zYD7SXW6.njNibPNp[this.njNibPNp] : (Map.Entry) eszJ2B0a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.vo5p9AUA) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.vo5p9AUA = false;
        this.zYD7SXW6.bsO5Vo();
        if (this.njNibPNp >= this.zYD7SXW6.vo5p9AUA) {
            eszJ2B0a().remove();
            return;
        }
        LY3N1znH lY3N1znH = this.zYD7SXW6;
        int i10 = this.njNibPNp;
        this.njNibPNp = i10 - 1;
        lY3N1znH.q1ORKN(i10);
    }

    public Hv0J7CC(LY3N1znH lY3N1znH) {
        this.zYD7SXW6 = lY3N1znH;
        this.njNibPNp = -1;
    }
}
