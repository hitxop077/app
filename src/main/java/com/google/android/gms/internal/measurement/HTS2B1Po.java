package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum HTS2B1Po {
    DEBUG(3),
    ERROR(6),
    INFO(4),
    VERBOSE(2),
    WARN(5);

    HTS2B1Po(int i10) {
    }

    public static HTS2B1Po zza(int i10) {
        if (i10 == 2) {
            return VERBOSE;
        }
        if (i10 == 3) {
            return DEBUG;
        }
        if (i10 != 5) {
            return i10 != 6 ? INFO : ERROR;
        }
        return WARN;
    }
}
