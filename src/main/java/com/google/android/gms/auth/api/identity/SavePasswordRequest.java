package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import yhxg440f.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SavePasswordRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new HicDZW();
    public final int gmzPK;
    public final SignInPassword njNibPNp;
    public final String vo5p9AUA;

    public SavePasswordRequest(SignInPassword signInPassword, String str, int i10) {
        this.njNibPNp = (SignInPassword) VVpVRy.uTIfLNK0(signInPassword);
        this.vo5p9AUA = str;
        this.gmzPK = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, savePasswordRequest.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, savePasswordRequest.vo5p9AUA) && this.gmzPK == savePasswordRequest.gmzPK;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public SignInPassword qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, qLLw0g(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
