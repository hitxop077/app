package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends MY3jR implements VVpVRy {
    public Lx1jI(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.VVpVRy
    public final JQAVH yeAakhkZ(i19vi2zz.AAnYcst aAnYcst, zzah zzahVar) {
        JQAVH jqavh;
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.aXYSYCVY(parcelM8rcW6, aAnYcst);
        VX4rr.eszJ2B0a(parcelM8rcW6, zzahVar);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        IBinder strongBinder = parcelOuycaSm.readStrongBinder();
        if (strongBinder == null) {
            jqavh = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            jqavh = iInterfaceQueryLocalInterface instanceof JQAVH ? (JQAVH) iInterfaceQueryLocalInterface : new JQAVH(strongBinder);
        }
        parcelOuycaSm.recycle();
        return jqavh;
    }
}
