package com.google.android.gms.internal.identity;

import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AjKBk extends W7Cnq5 implements Wg91SLQ {
    public AjKBk() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.identity.W7Cnq5
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zzl zzlVar = (zzl) AXWzg4r.eszJ2B0a(parcel, zzl.CREATOR);
            AXWzg4r.zDWsfFRp(parcel);
            yiLiUsMh(zzlVar);
        } else {
            if (i10 != 2) {
                return false;
            }
            eLbhX59K();
        }
        return true;
    }
}
