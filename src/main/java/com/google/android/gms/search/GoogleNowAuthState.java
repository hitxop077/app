package com.google.android.gms.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import yp21t1.AAnYcst;
import zumdsds.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GoogleNowAuthState extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleNowAuthState> CREATOR = new MY3jR();
    public long gmzPK;
    public String njNibPNp;
    public String vo5p9AUA;

    public GoogleNowAuthState(String str, String str2, long j10) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = j10;
    }

    public String q1ORKN() {
        return this.njNibPNp;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        String str = this.njNibPNp;
        String str2 = this.vo5p9AUA;
        long j10 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 74 + String.valueOf(str2).length());
        sb2.append("mAuthCode = ");
        sb2.append(str);
        sb2.append("\nmAccessToken = ");
        sb2.append(str2);
        sb2.append("\nmNextAllowedTimeMillis = ");
        sb2.append(j10);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, q1ORKN(), false);
        AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        AAnYcst.oyaOvpOs(parcel, 3, yxejkub());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public long yxejkub() {
        return this.gmzPK;
    }
}
