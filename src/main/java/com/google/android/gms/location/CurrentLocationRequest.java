package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.internal.identity.ZQB7k;
import f5zilcb.Lx1jI;
import g2e9ul.AXWzg4r;
import g2e9ul.EY5bX;
import g2e9ul.H8UuVVi;
import g2e9ul.UvR31Td;
import kotlin.jvm.internal.LongCompanionObject;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CurrentLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = new EY5bX();
    public final int fdmP9GD;
    public final int gmzPK;
    public final long njNibPNp;
    public final ClientIdentity pz7TsV;
    public final int vo5p9AUA;
    public final WorkSource vskcqLTQ;
    public final boolean xINpNt2d;
    public final long zYD7SXW6;

    public CurrentLocationRequest(long j10, int i10, int i11, long j11, boolean z10, int i12, WorkSource workSource, ClientIdentity clientIdentity) {
        this.njNibPNp = j10;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = j11;
        this.xINpNt2d = z10;
        this.fdmP9GD = i12;
        this.vskcqLTQ = workSource;
        this.pz7TsV = clientIdentity;
    }

    public int egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CurrentLocationRequest)) {
            return false;
        }
        CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) obj;
        return this.njNibPNp == currentLocationRequest.njNibPNp && this.vo5p9AUA == currentLocationRequest.vo5p9AUA && this.gmzPK == currentLocationRequest.gmzPK && this.zYD7SXW6 == currentLocationRequest.zYD7SXW6 && this.xINpNt2d == currentLocationRequest.xINpNt2d && this.fdmP9GD == currentLocationRequest.fdmP9GD && Lx1jI.eszJ2B0a(this.vskcqLTQ, currentLocationRequest.vskcqLTQ) && Lx1jI.eszJ2B0a(this.pz7TsV, currentLocationRequest.pz7TsV);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK), Long.valueOf(this.zYD7SXW6));
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public long qLLw0g() {
        return this.zYD7SXW6;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CurrentLocationRequest[");
        sb2.append(AXWzg4r.aXYSYCVY(this.gmzPK));
        if (this.njNibPNp != LongCompanionObject.MAX_VALUE) {
            sb2.append(", maxAge=");
            ZQB7k.eLbhX59K(this.njNibPNp, sb2);
        }
        if (this.zYD7SXW6 != LongCompanionObject.MAX_VALUE) {
            sb2.append(", duration=");
            sb2.append(this.zYD7SXW6);
            sb2.append("ms");
        }
        if (this.vo5p9AUA != 0) {
            sb2.append(", ");
            sb2.append(UvR31Td.aXYSYCVY(this.vo5p9AUA));
        }
        if (this.xINpNt2d) {
            sb2.append(", bypass");
        }
        if (this.fdmP9GD != 0) {
            sb2.append(", ");
            sb2.append(H8UuVVi.aXYSYCVY(this.fdmP9GD));
        }
        if (!an89d.AXWzg4r.zDWsfFRp(this.vskcqLTQ)) {
            sb2.append(", workSource=");
            sb2.append(this.vskcqLTQ);
        }
        if (this.pz7TsV != null) {
            sb2.append(", impersonation=");
            sb2.append(this.pz7TsV);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.oyaOvpOs(parcel, 1, yxejkub());
        AAnYcst.yxejkub(parcel, 2, q1ORKN());
        AAnYcst.yxejkub(parcel, 3, egsKh());
        AAnYcst.oyaOvpOs(parcel, 4, qLLw0g());
        AAnYcst.eLbhX59K(parcel, 5, this.xINpNt2d);
        AAnYcst.c1pvtY(parcel, 6, this.vskcqLTQ, i10, false);
        AAnYcst.yxejkub(parcel, 7, this.fdmP9GD);
        AAnYcst.c1pvtY(parcel, 9, this.pz7TsV, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public long yxejkub() {
        return this.njNibPNp;
    }
}
