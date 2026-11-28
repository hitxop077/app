package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends MY3jR implements IInterface {
    public JQAVH(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void aXYSYCVY() {
        jcL6PiUV(3, m8rcW6());
    }

    public final zzu[] ahxwvx7(i19vi2zz.AAnYcst aAnYcst, zzan zzanVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.aXYSYCVY(parcelM8rcW6, aAnYcst);
        VX4rr.eszJ2B0a(parcelM8rcW6, zzanVar);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        zzu[] zzuVarArr = (zzu[]) parcelOuycaSm.createTypedArray(zzu.CREATOR);
        parcelOuycaSm.recycle();
        return zzuVarArr;
    }

    public final zzu[] mnnFu(i19vi2zz.AAnYcst aAnYcst, zzan zzanVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        VX4rr.aXYSYCVY(parcelM8rcW6, aAnYcst);
        VX4rr.eszJ2B0a(parcelM8rcW6, zzanVar);
        Parcel parcelOuycaSm = ouycaSm(2, parcelM8rcW6);
        zzu[] zzuVarArr = (zzu[]) parcelOuycaSm.createTypedArray(zzu.CREATOR);
        parcelOuycaSm.recycle();
        return zzuVarArr;
    }
}
