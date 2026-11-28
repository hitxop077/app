package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TPlO3 extends ZQB7k implements B7egvu {
    @Override // com.google.android.gms.internal.measurement.B7egvu
    public final Bundle zPJpxWz(Bundle bundle) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.zDWsfFRp(parcelM8rcW6, bundle);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        Bundle bundle2 = (Bundle) VX4rr.eszJ2B0a(parcelOuycaSm, Bundle.CREATOR);
        parcelOuycaSm.recycle();
        return bundle2;
    }

    public TPlO3(IBinder iBinder) {
        super(iBinder, qYkcJkCHDCbfS.DeNbLL);
    }
}
