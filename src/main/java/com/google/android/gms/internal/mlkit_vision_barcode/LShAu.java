package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LShAu extends MY3jR implements MBkY20 {
    public LShAu(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.MBkY20
    public final TDJqxgsH qCP0O(i19vi2zz.AAnYcst aAnYcst, zzyd zzydVar) {
        TDJqxgsH tDJqxgsH;
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.aXYSYCVY(parcelM8rcW6, aAnYcst);
        VX4rr.eszJ2B0a(parcelM8rcW6, zzydVar);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        IBinder strongBinder = parcelOuycaSm.readStrongBinder();
        if (strongBinder == null) {
            tDJqxgsH = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            tDJqxgsH = iInterfaceQueryLocalInterface instanceof TDJqxgsH ? (TDJqxgsH) iInterfaceQueryLocalInterface : new TDJqxgsH(strongBinder);
        }
        parcelOuycaSm.recycle();
        return tDJqxgsH;
    }
}
