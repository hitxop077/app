package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum HczC1qz implements AM305 {
    TYPE_UNKNOWN(0),
    TYPE_CONTACT_INFO(1),
    TYPE_EMAIL(2),
    TYPE_ISBN(3),
    TYPE_PHONE(4),
    TYPE_PRODUCT(5),
    TYPE_SMS(6),
    TYPE_TEXT(7),
    TYPE_URL(8),
    TYPE_WIFI(9),
    TYPE_GEO(10),
    TYPE_CALENDAR_EVENT(11),
    TYPE_DRIVER_LICENSE(12);

    private final int zzo;

    HczC1qz(int i10) {
        this.zzo = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.AM305
    public final int zza() {
        return this.zzo;
    }
}
