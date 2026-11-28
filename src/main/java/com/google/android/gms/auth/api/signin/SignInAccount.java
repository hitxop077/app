package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import sfw1o.Lx1jI;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new Lx1jI();
    public final String gmzPK;
    public final String njNibPNp;
    public final GoogleSignInAccount vo5p9AUA;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.vo5p9AUA = googleSignInAccount;
        this.njNibPNp = VVpVRy.oZ7qYn(str, "8.3 and 8.4 SDKs require non-null email");
        this.gmzPK = VVpVRy.oZ7qYn(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 4, this.njNibPNp, false);
        AAnYcst.c1pvtY(parcel, 7, this.vo5p9AUA, i10, false);
        AAnYcst.mK94T(parcel, 8, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
