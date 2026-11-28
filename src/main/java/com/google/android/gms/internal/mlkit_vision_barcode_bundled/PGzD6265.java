package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class PGzD6265 extends U080F implements AliKj1I {
    public PGzD6265() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    public static AliKj1I asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return iInterfaceQueryLocalInterface instanceof AliKj1I ? (AliKj1I) iInterfaceQueryLocalInterface : new IMpOqqn(iBinder);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.U080F
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcel.readStrongBinder());
        zzba zzbaVar = (zzba) RNKsLmd.eszJ2B0a(parcel, zzba.CREATOR);
        RNKsLmd.aXYSYCVY(parcel);
        RkdvoZ rkdvoZNewBarcodeScanner = newBarcodeScanner(aAnYcstOuycaSm, zzbaVar);
        parcel2.writeNoException();
        if (rkdvoZNewBarcodeScanner == null) {
            parcel2.writeStrongBinder(null);
        } else {
            parcel2.writeStrongBinder(rkdvoZNewBarcodeScanner.asBinder());
        }
        return true;
    }
}
