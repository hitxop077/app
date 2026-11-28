package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yhxg440f.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SavePasswordResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SavePasswordResult> CREATOR = new JQAVH();
    public final PendingIntent njNibPNp;

    public SavePasswordResult(PendingIntent pendingIntent) {
        this.njNibPNp = (PendingIntent) VVpVRy.uTIfLNK0(pendingIntent);
    }

    public boolean equals(Object obj) {
        if (obj instanceof SavePasswordResult) {
            return Lx1jI.eszJ2B0a(this.njNibPNp, ((SavePasswordResult) obj).njNibPNp);
        }
        return false;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp);
    }

    public PendingIntent qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, qLLw0g(), i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
