package com.google.android.gms.internal.mlkit_vision_text_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum LuK8f implements HUwff {
    TYPE_UNKNOWN(0),
    LATIN(1),
    LATIN_AND_CHINESE(2),
    LATIN_AND_DEVANAGARI(3),
    LATIN_AND_JAPANESE(4),
    LATIN_AND_KOREAN(5),
    CREDIT_CARD(6),
    DOCUMENT(7),
    PIXEL_AI(8);

    private final int zzk;

    LuK8f(int i10) {
        this.zzk = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.HUwff
    public final int zza() {
        return this.zzk;
    }
}
