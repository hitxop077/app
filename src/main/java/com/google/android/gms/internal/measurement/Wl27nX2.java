package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Wl27nX2 extends ZnYtB8l implements MkXy0K3 {
    public Wl27nX2() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.ZnYtB8l
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) VX4rr.eszJ2B0a(parcel, Bundle.CREATOR);
        VX4rr.osx7Pl0E(parcel);
        zPJpxWz(bundle);
        parcel2.writeNoException();
        return true;
    }
}
