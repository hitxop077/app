package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QChIE25g extends MY3jR implements O0DWnU {
    public QChIE25g(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.O0DWnU
    public final void sxIF4R1(Bundle bundle, YcaGN ycaGN) {
        Parcel parcelM8rcW6 = m8rcW6();
        ItX6BnZf.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(ycaGN);
        ouycaSm(2, parcelM8rcW6);
    }
}
