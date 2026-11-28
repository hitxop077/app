package com.google.android.gms.internal.identity;

import android.os.Parcel;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst extends W7Cnq5 implements RFQ3AA8 {
    public AAnYcst() {
        super("com.google.android.gms.location.internal.ISettingsCallbacks");
    }

    @Override // com.google.android.gms.internal.identity.W7Cnq5
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        LocationSettingsResult locationSettingsResult = (LocationSettingsResult) AXWzg4r.eszJ2B0a(parcel, LocationSettingsResult.CREATOR);
        AXWzg4r.zDWsfFRp(parcel);
        fk0tr(locationSettingsResult);
        return true;
    }
}
