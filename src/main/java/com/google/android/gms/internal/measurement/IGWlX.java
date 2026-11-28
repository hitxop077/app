package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IGWlX extends ZQB7k implements MkXy0K3 {
    public IGWlX(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.MkXy0K3
    public final void zPJpxWz(Bundle bundle) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.zDWsfFRp(parcelM8rcW6, bundle);
        jcL6PiUV(1, parcelM8rcW6);
    }
}
