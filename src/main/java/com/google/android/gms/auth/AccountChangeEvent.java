package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import p497q7.SFMiYa;
import yerlmh.MY3jR;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AccountChangeEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new MY3jR();
    public final String fdmP9GD;
    public final String gmzPK;
    public final int njNibPNp;
    public final long vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public AccountChangeEvent(int i10, long j10, String str, int i11, int i12, String str2) {
        this.njNibPNp = i10;
        this.vo5p9AUA = j10;
        this.gmzPK = (String) VVpVRy.uTIfLNK0(str);
        this.zYD7SXW6 = i11;
        this.xINpNt2d = i12;
        this.fdmP9GD = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
        return this.njNibPNp == accountChangeEvent.njNibPNp && this.vo5p9AUA == accountChangeEvent.vo5p9AUA && Lx1jI.eszJ2B0a(this.gmzPK, accountChangeEvent.gmzPK) && this.zYD7SXW6 == accountChangeEvent.zYD7SXW6 && this.xINpNt2d == accountChangeEvent.xINpNt2d && Lx1jI.eszJ2B0a(this.fdmP9GD, accountChangeEvent.fdmP9GD);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA), this.gmzPK, Integer.valueOf(this.zYD7SXW6), Integer.valueOf(this.xINpNt2d), this.fdmP9GD);
    }

    public String toString() {
        String str;
        int i10 = this.zYD7SXW6;
        if (i10 == 1) {
            str = SFMiYa.TYPE_DIGITAL_GOLD_ADDED;
        } else if (i10 == 2) {
            str = "REMOVED";
        } else if (i10 != 3) {
            str = i10 != 4 ? "UNKNOWN" : "RENAMED_TO";
        } else {
            str = "RENAMED_FROM";
        }
        return "AccountChangeEvent {accountName = " + this.gmzPK + ", changeType = " + str + ", changeData = " + this.fdmP9GD + ", eventIndex = " + this.xINpNt2d + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        AAnYcst.mK94T(parcel, 6, this.fdmP9GD, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
