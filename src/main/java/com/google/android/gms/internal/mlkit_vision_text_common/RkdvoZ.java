package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ extends SFMiYa {
    public final /* synthetic */ AliKj1I gmzPK;
    public final Object njNibPNp;
    public int vo5p9AUA;

    public RkdvoZ(AliKj1I aliKj1I, int i10) {
        this.gmzPK = aliKj1I;
        this.njNibPNp = AliKj1I.zzg(aliKj1I, i10);
        this.vo5p9AUA = i10;
    }

    public final void eszJ2B0a() {
        int i10 = this.vo5p9AUA;
        if (i10 == -1 || i10 >= this.gmzPK.size() || !HNT2T7wl.eszJ2B0a(this.njNibPNp, AliKj1I.zzg(this.gmzPK, this.vo5p9AUA))) {
            this.vo5p9AUA = this.gmzPK.zzw(this.njNibPNp);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.SFMiYa, java.util.Map.Entry
    public final Object getKey() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.SFMiYa, java.util.Map.Entry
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
        return AliKj1I.zzj(this.gmzPK, i10);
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
        AliKj1I aliKj1I = this.gmzPK;
        Object objZzj = AliKj1I.zzj(aliKj1I, i10);
        AliKj1I.zzn(aliKj1I, this.vo5p9AUA, obj);
        return objZzj;
    }
}
