package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class TDJqxgsH extends MY3jR implements IInterface {
    public TDJqxgsH(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final List ahxwvx7(i19vi2zz.AAnYcst aAnYcst, zzyu zzyuVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.aXYSYCVY(parcelM8rcW6, aAnYcst);
        VX4rr.eszJ2B0a(parcelM8rcW6, zzyuVar);
        Parcel parcelOuycaSm = ouycaSm(3, parcelM8rcW6);
        ArrayList arrayListCreateTypedArrayList = parcelOuycaSm.createTypedArrayList(zzyb.CREATOR);
        parcelOuycaSm.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void eLbhX59K() {
        jcL6PiUV(1, m8rcW6());
    }

    public final void zDWsfFRp() {
        jcL6PiUV(2, m8rcW6());
    }
}
