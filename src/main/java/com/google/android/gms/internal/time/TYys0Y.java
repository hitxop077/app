package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TYys0Y implements Iterator {
    public int gmzPK;
    public final MkXy0K3 njNibPNp;
    public int vo5p9AUA;
    public final /* synthetic */ EmRtIy zYD7SXW6;

    public /* synthetic */ TYys0Y(EmRtIy emRtIy, MkXy0K3 mkXy0K3, int i10, SUkpKn2 sUkpKn2) {
        this.zYD7SXW6 = emRtIy;
        this.njNibPNp = mkXy0K3;
        int i11 = i10 & 31;
        this.vo5p9AUA = i11;
        this.gmzPK = i10 >>> (i11 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.vo5p9AUA >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objIvfTYNl = this.njNibPNp.ivfTYNl(this.zYD7SXW6.zPJpxWz(this.vo5p9AUA));
        int i10 = this.gmzPK;
        if (i10 == 0) {
            this.vo5p9AUA = -1;
            return objIvfTYNl;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i10) + 1;
        this.gmzPK >>>= iNumberOfTrailingZeros;
        this.vo5p9AUA += iNumberOfTrailingZeros;
        return objIvfTYNl;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
