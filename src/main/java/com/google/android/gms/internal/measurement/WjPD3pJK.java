package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WjPD3pJK implements Iterator {
    public final /* synthetic */ LY3N1znH gmzPK;
    public int njNibPNp;
    public Iterator vo5p9AUA;

    public final Iterator eszJ2B0a() {
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = this.gmzPK.fdmP9GD.entrySet().iterator();
        }
        return this.vo5p9AUA;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.njNibPNp;
        return (i10 > 0 && i10 <= this.gmzPK.vo5p9AUA) || eszJ2B0a().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (eszJ2B0a().hasNext()) {
            return (Map.Entry) eszJ2B0a().next();
        }
        Object[] objArr = this.gmzPK.njNibPNp;
        int i10 = this.njNibPNp - 1;
        this.njNibPNp = i10;
        return (P79vkN) objArr[i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public WjPD3pJK(LY3N1znH lY3N1znH) {
        this.gmzPK = lY3N1znH;
        this.njNibPNp = lY3N1znH.vo5p9AUA;
    }
}
