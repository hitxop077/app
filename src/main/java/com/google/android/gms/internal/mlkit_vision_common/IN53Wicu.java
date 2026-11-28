package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum IN53Wicu implements GU39Hcg {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);

    private final int zzh;

    IN53Wicu(int i10) {
        this.zzh = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.GU39Hcg
    public final int zza() {
        return this.zzh;
    }
}
