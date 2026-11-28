package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J extends MY3jR implements RNKsLmd {
    public Qq2TyU2J(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.RNKsLmd
    public final void dSqtT(Bundle bundle, BgOcqi bgOcqi) {
        Parcel parcelM8rcW6 = m8rcW6();
        ItX6BnZf.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(bgOcqi);
        ouycaSm(6, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.RNKsLmd
    public final void rCZ0V(Bundle bundle, UjGBKKw ujGBKKw) {
        Parcel parcelM8rcW6 = m8rcW6();
        ItX6BnZf.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(ujGBKKw);
        ouycaSm(2, parcelM8rcW6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.RNKsLmd
    public final void sgCXktTD(Bundle bundle, UjGBKKw ujGBKKw) {
        Parcel parcelM8rcW6 = m8rcW6();
        ItX6BnZf.eLbhX59K(parcelM8rcW6, bundle);
        parcelM8rcW6.writeStrongBinder(ujGBKKw);
        ouycaSm(3, parcelM8rcW6);
    }
}
