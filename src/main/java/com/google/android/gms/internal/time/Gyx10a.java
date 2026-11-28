package com.google.android.gms.internal.time;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Gyx10a extends PGzD6265 implements NUIvmoc {
    public Gyx10a() {
        super("com.google.android.gms.time.trustedtime.internal.IOnLatestTimeSignalCallback");
    }

    @Override // com.google.android.gms.internal.time.PGzD6265
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) DrXCNOo9.eszJ2B0a(parcel, Status.CREATOR);
        zzq zzqVar = (zzq) DrXCNOo9.eszJ2B0a(parcel, zzq.CREATOR);
        DrXCNOo9.aXYSYCVY(parcel);
        jAMNa31d(status, zzqVar);
        return true;
    }
}
