package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QeEV5ji extends ZQB7k implements UhFXwfhx {
    public QeEV5ji(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.UhFXwfhx
    public final void pIeOLUO0(String str, String str2, Bundle bundle, long j10) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        parcelM8rcW6.writeString(str2);
        VX4rr.zDWsfFRp(parcelM8rcW6, bundle);
        parcelM8rcW6.writeLong(j10);
        jcL6PiUV(1, parcelM8rcW6);
    }

    @Override // com.google.android.gms.internal.measurement.UhFXwfhx
    public final int zza() {
        Parcel parcelOuycaSm = ouycaSm(2, m8rcW6());
        int i10 = parcelOuycaSm.readInt();
        parcelOuycaSm.recycle();
        return i10;
    }
}
