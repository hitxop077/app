package com.google.android.gms.internal.time;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class O5Z56VT6 extends PGzD6265 implements AXWzg4r {
    public O5Z56VT6() {
        super("com.google.android.gms.time.trustedtime.internal.IOnRetrieveGlobalStateCallback");
    }

    @Override // com.google.android.gms.internal.time.PGzD6265
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) DrXCNOo9.eszJ2B0a(parcel, Status.CREATOR);
        zzk zzkVar = (zzk) DrXCNOo9.eszJ2B0a(parcel, zzk.CREATOR);
        DrXCNOo9.aXYSYCVY(parcel);
        bbHLTg0(status, zzkVar);
        return true;
    }
}
