package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.List;
import yerlmh.LNd998w;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new LNd998w();
    public final List fdmP9GD;
    public final Long gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;

    public TokenData(int i10, String str, Long l10, boolean z10, boolean z11, List list, String str2) {
        this.njNibPNp = i10;
        this.vo5p9AUA = VVpVRy.dUI84(str);
        this.gmzPK = l10;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = z11;
        this.fdmP9GD = list;
        this.vskcqLTQ = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.vo5p9AUA, tokenData.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, tokenData.gmzPK) && this.zYD7SXW6 == tokenData.zYD7SXW6 && this.xINpNt2d == tokenData.xINpNt2d && Lx1jI.eszJ2B0a(this.fdmP9GD, tokenData.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, tokenData.vskcqLTQ);
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.vo5p9AUA, this.gmzPK, Boolean.valueOf(this.zYD7SXW6), Boolean.valueOf(this.xINpNt2d), this.fdmP9GD, this.vskcqLTQ);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.bsO5Vo(parcel, 3, this.gmzPK, false);
        AAnYcst.eLbhX59K(parcel, 4, this.zYD7SXW6);
        AAnYcst.eLbhX59K(parcel, 5, this.xINpNt2d);
        AAnYcst.nyeBEo(parcel, 6, this.fdmP9GD, false);
        AAnYcst.mK94T(parcel, 7, this.vskcqLTQ, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
