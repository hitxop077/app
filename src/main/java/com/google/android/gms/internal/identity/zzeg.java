package com.google.android.gms.internal.identity;

import an89d.AXWzg4r;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;
import f5zilcb.Lx1jI;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class zzeg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzeg> CREATOR = new FsJiNjAN();
    public LocationRequest njNibPNp;

    public zzeg(LocationRequest locationRequest, List list, boolean z10, boolean z11, boolean z12, boolean z13, String str, long j10) {
        WorkSource workSource;
        LocationRequest.MY3jR mY3jR = new LocationRequest.MY3jR(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ClientIdentity clientIdentity = (ClientIdentity) it2.next();
                    AXWzg4r.eszJ2B0a(workSource, clientIdentity.njNibPNp, clientIdentity.vo5p9AUA);
                }
            }
            mY3jR.uYRSwDm(workSource);
        }
        if (z10) {
            mY3jR.eLbhX59K(1);
        }
        if (z11) {
            mY3jR.q1ORKN(2);
        }
        if (z12) {
            mY3jR.uTIfLNK0(true);
        }
        if (z13) {
            mY3jR.qLLw0g(true);
        }
        if (j10 != LongCompanionObject.MAX_VALUE) {
            mY3jR.ivfTYNl(j10);
        }
        this.njNibPNp = mY3jR.eszJ2B0a();
    }

    public static zzeg qLLw0g(String str, LocationRequest locationRequest) {
        return new zzeg(locationRequest, null, false, false, false, false, null, LongCompanionObject.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzeg) {
            return Lx1jI.eszJ2B0a(this.njNibPNp, ((zzeg) obj).njNibPNp);
        }
        return false;
    }

    public final int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public final String toString() {
        return this.njNibPNp.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
