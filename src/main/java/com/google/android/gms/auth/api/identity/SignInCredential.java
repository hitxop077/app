package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import f5zilcb.VVpVRy;
import yhxg440f.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SignInCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInCredential> CREATOR = new Lx1jI();
    public final PublicKeyCredential dNE3s;
    public final String fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final Uri xINpNt2d;
    public final String zYD7SXW6;

    public SignInCredential(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, PublicKeyCredential publicKeyCredential) {
        this.njNibPNp = VVpVRy.dUI84(str);
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = uri;
        this.fdmP9GD = str5;
        this.vskcqLTQ = str6;
        this.pz7TsV = str7;
        this.dNE3s = publicKeyCredential;
    }

    public String aB0u11() {
        return this.pz7TsV;
    }

    public String egsKh() {
        return this.vskcqLTQ;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return f5zilcb.Lx1jI.eszJ2B0a(this.njNibPNp, signInCredential.njNibPNp) && f5zilcb.Lx1jI.eszJ2B0a(this.vo5p9AUA, signInCredential.vo5p9AUA) && f5zilcb.Lx1jI.eszJ2B0a(this.gmzPK, signInCredential.gmzPK) && f5zilcb.Lx1jI.eszJ2B0a(this.zYD7SXW6, signInCredential.zYD7SXW6) && f5zilcb.Lx1jI.eszJ2B0a(this.xINpNt2d, signInCredential.xINpNt2d) && f5zilcb.Lx1jI.eszJ2B0a(this.fdmP9GD, signInCredential.fdmP9GD) && f5zilcb.Lx1jI.eszJ2B0a(this.vskcqLTQ, signInCredential.vskcqLTQ) && f5zilcb.Lx1jI.eszJ2B0a(this.pz7TsV, signInCredential.pz7TsV) && f5zilcb.Lx1jI.eszJ2B0a(this.dNE3s, signInCredential.dNE3s);
    }

    public String fIz14cTt() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s);
    }

    public PublicKeyCredential mtvoSHYx() {
        return this.dNE3s;
    }

    public String q1ORKN() {
        return this.zYD7SXW6;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    public Uri vY04b() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, fIz14cTt(), false);
        yp21t1.AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        yp21t1.AAnYcst.mK94T(parcel, 3, yxejkub(), false);
        yp21t1.AAnYcst.mK94T(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 5, vY04b(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 6, zlPyDfl(), false);
        yp21t1.AAnYcst.mK94T(parcel, 7, egsKh(), false);
        yp21t1.AAnYcst.mK94T(parcel, 8, aB0u11(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 9, mtvoSHYx(), i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.gmzPK;
    }

    public String zlPyDfl() {
        return this.fdmP9GD;
    }
}
