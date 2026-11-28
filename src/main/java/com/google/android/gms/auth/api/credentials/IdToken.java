package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import y43rtgh.JQAVH;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class IdToken extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<IdToken> CREATOR = new JQAVH();
    public final String njNibPNp;
    public final String vo5p9AUA;

    public IdToken(String str, String str2) {
        VVpVRy.aXYSYCVY(!TextUtils.isEmpty(str), "account type string cannot be null or empty");
        VVpVRy.aXYSYCVY(!TextUtils.isEmpty(str2), "id token string cannot be null or empty");
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdToken)) {
            return false;
        }
        IdToken idToken = (IdToken) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, idToken.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, idToken.vo5p9AUA);
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public String qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 2, q1ORKN(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
