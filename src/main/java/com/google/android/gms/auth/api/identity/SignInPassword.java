package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import yhxg440f.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SignInPassword extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInPassword> CREATOR = new VVpVRy();
    public final String njNibPNp;
    public final String vo5p9AUA;

    public SignInPassword(String str, String str2) {
        this.njNibPNp = f5zilcb.VVpVRy.oZ7qYn(((String) f5zilcb.VVpVRy.uYRSwDm(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.vo5p9AUA = f5zilcb.VVpVRy.dUI84(str2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, signInPassword.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, signInPassword.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public String qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, qLLw0g(), false);
        yp21t1.AAnYcst.mK94T(parcel, 2, q1ORKN(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
