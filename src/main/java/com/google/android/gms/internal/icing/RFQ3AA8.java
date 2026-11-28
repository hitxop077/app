package com.google.android.gms.internal.icing;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 extends JQAVH implements LNd998w {
    public RFQ3AA8() {
        super("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearchCallbacks");
    }

    @Override // com.google.android.gms.internal.icing.JQAVH
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            uTIfLNK0((Status) Qq2TyU2J.eszJ2B0a(parcel, Status.CREATOR));
        } else if (i10 == 2) {
        } else {
            if (i10 != 4) {
                return false;
            }
        }
        return true;
    }
}
