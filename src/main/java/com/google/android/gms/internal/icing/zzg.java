package com.google.android.gms.internal.icing;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzg> CREATOR = new LV4CzgpJ();
    public final boolean gmzPK;
    public final zzk[] njNibPNp;
    public final String vo5p9AUA;
    public final Account zYD7SXW6;

    public zzg(zzk[] zzkVarArr, String str, boolean z10, Account account) {
        this.njNibPNp = zzkVarArr;
        this.vo5p9AUA = str;
        this.gmzPK = z10;
        this.zYD7SXW6 = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzg) {
            zzg zzgVar = (zzg) obj;
            if (f5zilcb.Lx1jI.eszJ2B0a(this.vo5p9AUA, zzgVar.vo5p9AUA) && f5zilcb.Lx1jI.eszJ2B0a(Boolean.valueOf(this.gmzPK), Boolean.valueOf(zzgVar.gmzPK)) && f5zilcb.Lx1jI.eszJ2B0a(this.zYD7SXW6, zzgVar.zYD7SXW6) && Arrays.equals(this.njNibPNp, zzgVar.njNibPNp)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(this.vo5p9AUA, Boolean.valueOf(this.gmzPK), this.zYD7SXW6, Integer.valueOf(Arrays.hashCode(this.njNibPNp)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.wtGiK9b(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.c1pvtY(parcel, 4, this.zYD7SXW6, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
