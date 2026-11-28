package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Xn3EJLX extends MY3jR implements IInterface {
    public Xn3EJLX(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.text.aidls.ITextRecognizer");
    }

    public final zzvf ahxwvx7(i19vi2zz.AAnYcst aAnYcst, zzuq zzuqVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        DrXCNOo9.aXYSYCVY(parcelM8rcW6, aAnYcst);
        DrXCNOo9.eszJ2B0a(parcelM8rcW6, zzuqVar);
        Parcel parcelOuycaSm = ouycaSm(3, parcelM8rcW6);
        zzvf zzvfVarCreateFromParcel = parcelOuycaSm.readInt() == 0 ? null : zzvf.CREATOR.createFromParcel(parcelOuycaSm);
        parcelOuycaSm.recycle();
        return zzvfVarCreateFromParcel;
    }

    public final void eLbhX59K() {
        jcL6PiUV(1, m8rcW6());
    }

    public final void zDWsfFRp() {
        jcL6PiUV(2, m8rcW6());
    }
}
