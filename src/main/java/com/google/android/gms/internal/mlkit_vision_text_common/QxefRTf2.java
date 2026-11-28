package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QxefRTf2 extends MY3jR implements ER8B1J {
    public QxefRTf2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.ER8B1J
    public final MF0hzK lLajV96G(i19vi2zz.AAnYcst aAnYcst, zzp zzpVar) {
        MF0hzK mF0hzK;
        Parcel parcelM8rcW6 = m8rcW6();
        DrXCNOo9.aXYSYCVY(parcelM8rcW6, aAnYcst);
        DrXCNOo9.eszJ2B0a(parcelM8rcW6, zzpVar);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        IBinder strongBinder = parcelOuycaSm.readStrongBinder();
        if (strongBinder == null) {
            mF0hzK = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            mF0hzK = iInterfaceQueryLocalInterface instanceof MF0hzK ? (MF0hzK) iInterfaceQueryLocalInterface : new MF0hzK(strongBinder);
        }
        parcelOuycaSm.recycle();
        return mF0hzK;
    }
}
