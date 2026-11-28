package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yhxg440f.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GetSignInIntentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = new XbU7b();
    public final int fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final boolean xINpNt2d;
    public final String zYD7SXW6;

    public GetSignInIntentRequest(String str, String str2, String str3, String str4, boolean z10, int i10) {
        VVpVRy.uTIfLNK0(str);
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = z10;
        this.fdmP9GD = i10;
    }

    public boolean egsKh() {
        return this.xINpNt2d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, getSignInIntentRequest.njNibPNp) && Lx1jI.eszJ2B0a(this.zYD7SXW6, getSignInIntentRequest.zYD7SXW6) && Lx1jI.eszJ2B0a(this.vo5p9AUA, getSignInIntentRequest.vo5p9AUA) && Lx1jI.eszJ2B0a(Boolean.valueOf(this.xINpNt2d), Boolean.valueOf(getSignInIntentRequest.xINpNt2d)) && this.fdmP9GD == getSignInIntentRequest.fdmP9GD;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.zYD7SXW6, Boolean.valueOf(this.xINpNt2d), Integer.valueOf(this.fdmP9GD));
    }

    public String q1ORKN() {
        return this.zYD7SXW6;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, yxejkub(), false);
        yp21t1.AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, egsKh());
        yp21t1.AAnYcst.yxejkub(parcel, 6, this.fdmP9GD);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.njNibPNp;
    }
}
