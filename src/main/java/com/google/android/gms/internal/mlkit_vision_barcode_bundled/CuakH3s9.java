package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CuakH3s9 extends IJQvNt {
    public final /* synthetic */ CPitRVD gmzPK;
    public int njNibPNp = 0;
    public final int vo5p9AUA;

    public CuakH3s9(CPitRVD cPitRVD) {
        this.gmzPK = cPitRVD;
        this.vo5p9AUA = cPitRVD.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp < this.vo5p9AUA;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.FtRxP0tp
    public final byte zza() {
        int i10 = this.njNibPNp;
        if (i10 >= this.vo5p9AUA) {
            throw new NoSuchElementException();
        }
        this.njNibPNp = i10 + 1;
        return this.gmzPK.zzb(i10);
    }
}
