package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Uax1Qkb extends IJQvNt {
    public final /* synthetic */ LoLNhIF gmzPK;
    public final TYys0Y njNibPNp;
    public FtRxP0tp vo5p9AUA = eszJ2B0a();

    public Uax1Qkb(LoLNhIF loLNhIF) {
        this.gmzPK = loLNhIF;
        this.njNibPNp = new TYys0Y(loLNhIF, null);
    }

    public final FtRxP0tp eszJ2B0a() {
        TYys0Y tYys0Y = this.njNibPNp;
        if (tYys0Y.hasNext()) {
            return tYys0Y.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.vo5p9AUA != null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.FtRxP0tp
    public final byte zza() {
        FtRxP0tp ftRxP0tp = this.vo5p9AUA;
        if (ftRxP0tp == null) {
            throw new NoSuchElementException();
        }
        byte bZza = ftRxP0tp.zza();
        if (!this.vo5p9AUA.hasNext()) {
            this.vo5p9AUA = eszJ2B0a();
        }
        return bZza;
    }
}
