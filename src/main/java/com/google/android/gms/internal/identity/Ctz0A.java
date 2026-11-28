package com.google.android.gms.internal.identity;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Ctz0A extends W7Cnq5 implements OhhnIqrf {
    public Ctz0A() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // com.google.android.gms.internal.identity.W7Cnq5
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) AXWzg4r.eszJ2B0a(parcel, Status.CREATOR);
        Location location = (Location) AXWzg4r.eszJ2B0a(parcel, Location.CREATOR);
        AXWzg4r.zDWsfFRp(parcel);
        jQ1un5PA(status, location);
        return true;
    }
}
