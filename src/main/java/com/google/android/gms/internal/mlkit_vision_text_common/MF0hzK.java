package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MF0hzK extends MY3jR implements IInterface {
    public MF0hzK(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
    }

    public final void aXYSYCVY() {
        jcL6PiUV(2, m8rcW6());
    }

    public final zzl[] ahxwvx7(i19vi2zz.AAnYcst aAnYcst, zzd zzdVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        DrXCNOo9.aXYSYCVY(parcelM8rcW6, aAnYcst);
        DrXCNOo9.eszJ2B0a(parcelM8rcW6, zzdVar);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        zzl[] zzlVarArr = (zzl[]) parcelOuycaSm.createTypedArray(zzl.CREATOR);
        parcelOuycaSm.recycle();
        return zzlVarArr;
    }
}
