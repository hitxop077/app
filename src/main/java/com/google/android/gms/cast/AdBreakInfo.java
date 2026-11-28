package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import mo6arccs.MY3jR;
import pdtz1zs.AXWzg4r;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AdBreakInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AdBreakInfo> CREATOR = new AXWzg4r();
    public final boolean fdmP9GD;
    public final long gmzPK;
    public final long njNibPNp;
    public final String vo5p9AUA;
    public final boolean vskcqLTQ;
    public final String[] xINpNt2d;
    public final boolean zYD7SXW6;

    public AdBreakInfo(long j10, String str, long j11, boolean z10, String[] strArr, boolean z11, boolean z12) {
        this.njNibPNp = j10;
        this.vo5p9AUA = str;
        this.gmzPK = j11;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = strArr;
        this.fdmP9GD = z11;
        this.vskcqLTQ = z12;
    }

    public boolean aB0u11() {
        return this.zYD7SXW6;
    }

    public long egsKh() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdBreakInfo)) {
            return false;
        }
        AdBreakInfo adBreakInfo = (AdBreakInfo) obj;
        return MY3jR.osx7Pl0E(this.vo5p9AUA, adBreakInfo.vo5p9AUA) && this.njNibPNp == adBreakInfo.njNibPNp && this.gmzPK == adBreakInfo.gmzPK && this.zYD7SXW6 == adBreakInfo.zYD7SXW6 && Arrays.equals(this.xINpNt2d, adBreakInfo.xINpNt2d) && this.fdmP9GD == adBreakInfo.fdmP9GD && this.vskcqLTQ == adBreakInfo.vskcqLTQ;
    }

    public boolean fIz14cTt() {
        return this.fdmP9GD;
    }

    public int hashCode() {
        return this.vo5p9AUA.hashCode();
    }

    public long q1ORKN() {
        return this.gmzPK;
    }

    public String[] qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.oyaOvpOs(parcel, 2, egsKh());
        AAnYcst.mK94T(parcel, 3, yxejkub(), false);
        AAnYcst.oyaOvpOs(parcel, 4, q1ORKN());
        AAnYcst.eLbhX59K(parcel, 5, aB0u11());
        AAnYcst.eTQUrp(parcel, 6, qLLw0g(), false);
        AAnYcst.eLbhX59K(parcel, 7, fIz14cTt());
        AAnYcst.eLbhX59K(parcel, 8, zlPyDfl());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.vo5p9AUA;
    }

    public boolean zlPyDfl() {
        return this.vskcqLTQ;
    }
}
