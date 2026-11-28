package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Locale;
import uchv3v.N1vNRFSd;
import ugtyy0.XbU7b;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class zzau extends AbstractSafeParcelable {
    public final int fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final int xINpNt2d;
    public final String zYD7SXW6;
    public static final zzau vskcqLTQ = new zzau("com.google.android.gms", Locale.getDefault(), null);
    public static final Parcelable.Creator<zzau> CREATOR = new XbU7b();

    public zzau(String str, String str2, String str3, String str4, int i10, int i11) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = i10;
        this.fdmP9GD = i11;
    }

    public static String qLLw0g(Locale locale) {
        return locale.toLanguageTag();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zzau)) {
            zzau zzauVar = (zzau) obj;
            if (this.xINpNt2d == zzauVar.xINpNt2d && this.fdmP9GD == zzauVar.fdmP9GD && this.vo5p9AUA.equals(zzauVar.vo5p9AUA) && this.njNibPNp.equals(zzauVar.njNibPNp) && Lx1jI.eszJ2B0a(this.gmzPK, zzauVar.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, zzauVar.zYD7SXW6)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, Integer.valueOf(this.xINpNt2d), Integer.valueOf(this.fdmP9GD));
    }

    public final String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("clientPackageName", this.njNibPNp).eszJ2B0a("locale", this.vo5p9AUA).eszJ2B0a("accountName", this.gmzPK).eszJ2B0a("gCoreClientName", this.zYD7SXW6).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.yxejkub(parcel, 6, this.xINpNt2d);
        AAnYcst.yxejkub(parcel, 7, this.fdmP9GD);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zzau(String str, Locale locale, String str2) {
        this(str, qLLw0g(locale), null, null, N1vNRFSd.zDWsfFRp, 0);
    }
}
