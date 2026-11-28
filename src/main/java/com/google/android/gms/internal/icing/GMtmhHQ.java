package com.google.android.gms.internal.icing;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ extends EY5bX {
    public final /* synthetic */ UvR31Td gmzPK;
    public int njNibPNp = 0;
    public final int vo5p9AUA;

    public GMtmhHQ(UvR31Td uvR31Td) {
        this.gmzPK = uvR31Td;
        this.vo5p9AUA = uvR31Td.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp < this.vo5p9AUA;
    }

    @Override // com.google.android.gms.internal.icing.RNKsLmd
    public final byte zza() {
        int i10 = this.njNibPNp;
        if (i10 >= this.vo5p9AUA) {
            throw new NoSuchElementException();
        }
        this.njNibPNp = i10 + 1;
        return this.gmzPK.zzb(i10);
    }
}
