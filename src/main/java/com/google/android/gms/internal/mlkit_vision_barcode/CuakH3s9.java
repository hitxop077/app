package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CuakH3s9 extends BgOcqi {
    public final /* synthetic */ D4KLUvX gmzPK;
    public final Object njNibPNp;
    public int vo5p9AUA;

    public CuakH3s9(D4KLUvX d4KLUvX, int i10) {
        this.gmzPK = d4KLUvX;
        this.njNibPNp = D4KLUvX.zzg(d4KLUvX, i10);
        this.vo5p9AUA = i10;
    }

    public final void eszJ2B0a() {
        int i10 = this.vo5p9AUA;
        if (i10 == -1 || i10 >= this.gmzPK.size() || !XR9Xco.eszJ2B0a(this.njNibPNp, D4KLUvX.zzg(this.gmzPK, this.vo5p9AUA))) {
            this.vo5p9AUA = this.gmzPK.zzw(this.njNibPNp);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.BgOcqi, java.util.Map.Entry
    public final Object getKey() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.BgOcqi, java.util.Map.Entry
    public final Object getValue() {
        Map mapZzl = this.gmzPK.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.njNibPNp);
        }
        eszJ2B0a();
        int i10 = this.vo5p9AUA;
        if (i10 == -1) {
            return null;
        }
        return D4KLUvX.zzj(this.gmzPK, i10);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapZzl = this.gmzPK.zzl();
        if (mapZzl != null) {
            return mapZzl.put(this.njNibPNp, obj);
        }
        eszJ2B0a();
        int i10 = this.vo5p9AUA;
        if (i10 == -1) {
            this.gmzPK.put(this.njNibPNp, obj);
            return null;
        }
        D4KLUvX d4KLUvX = this.gmzPK;
        Object objZzj = D4KLUvX.zzj(d4KLUvX, i10);
        D4KLUvX.zzn(d4KLUvX, this.vo5p9AUA, obj);
        return objZzj;
    }
}
