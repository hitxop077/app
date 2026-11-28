package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KpeuU extends MY3jR implements IRrwwG {
    public KpeuU(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.IRrwwG
    public final Xn3EJLX iqeJCB(i19vi2zz.AAnYcst aAnYcst, zzvh zzvhVar) {
        Xn3EJLX xn3EJLX;
        Parcel parcelM8rcW6 = m8rcW6();
        DrXCNOo9.aXYSYCVY(parcelM8rcW6, aAnYcst);
        DrXCNOo9.eszJ2B0a(parcelM8rcW6, zzvhVar);
        Parcel parcelOuycaSm = ouycaSm(2, parcelM8rcW6);
        IBinder strongBinder = parcelOuycaSm.readStrongBinder();
        if (strongBinder == null) {
            xn3EJLX = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            xn3EJLX = iInterfaceQueryLocalInterface instanceof Xn3EJLX ? (Xn3EJLX) iInterfaceQueryLocalInterface : new Xn3EJLX(strongBinder);
        }
        parcelOuycaSm.recycle();
        return xn3EJLX;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.IRrwwG
    public final Xn3EJLX vZ7b2(i19vi2zz.AAnYcst aAnYcst) {
        Xn3EJLX xn3EJLX;
        Parcel parcelM8rcW6 = m8rcW6();
        DrXCNOo9.aXYSYCVY(parcelM8rcW6, aAnYcst);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        IBinder strongBinder = parcelOuycaSm.readStrongBinder();
        if (strongBinder == null) {
            xn3EJLX = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            xn3EJLX = iInterfaceQueryLocalInterface instanceof Xn3EJLX ? (Xn3EJLX) iInterfaceQueryLocalInterface : new Xn3EJLX(strongBinder);
        }
        parcelOuycaSm.recycle();
        return xn3EJLX;
    }
}
