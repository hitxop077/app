package com.google.android.gms.internal.icing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.firebase.appindexing.internal.zzc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends MY3jR implements IInterface {
    public AAnYcst(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
    }

    public final void ahxwvx7(LNd998w lNd998w, zzc[] zzcVarArr) {
        Parcel parcelM8rcW6 = m8rcW6();
        Qq2TyU2J.eLbhX59K(parcelM8rcW6, lNd998w);
        parcelM8rcW6.writeTypedArray(zzcVarArr, 0);
        jcL6PiUV(7, parcelM8rcW6);
    }
}
