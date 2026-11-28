package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W5mV2ako extends I6nB5EO {
    public final /* synthetic */ QYn9P gmzPK;
    public int njNibPNp = 0;
    public final int vo5p9AUA;

    public W5mV2ako(QYn9P qYn9P) {
        this.gmzPK = qYn9P;
        this.vo5p9AUA = qYn9P.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp < this.vo5p9AUA;
    }

    @Override // com.google.android.gms.internal.measurement.AX5tPR
    public final byte zza() {
        int i10 = this.njNibPNp;
        if (i10 >= this.vo5p9AUA) {
            throw new NoSuchElementException();
        }
        this.njNibPNp = i10 + 1;
        return this.gmzPK.zzb(i10);
    }
}
