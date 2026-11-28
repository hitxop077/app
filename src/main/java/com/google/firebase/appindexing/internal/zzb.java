package com.google.firebase.appindexing.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p459p.RkdvoZ;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new RkdvoZ();
    public final boolean fdmP9GD;
    public final String gmzPK;
    public int njNibPNp;
    public final boolean vo5p9AUA;
    public final byte[] xINpNt2d;
    public final String zYD7SXW6;

    public zzb(int i10, boolean z10, String str, String str2, byte[] bArr, boolean z11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
        this.gmzPK = str;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = bArr;
        this.fdmP9GD = z11;
    }

    public final void qLLw0g(int i10) {
        this.njNibPNp = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MetadataImpl { { eventStatus: '");
        sb2.append(this.njNibPNp);
        sb2.append("' } { uploadable: '");
        sb2.append(this.vo5p9AUA);
        sb2.append("' } ");
        if (this.gmzPK != null) {
            sb2.append("{ completionToken: '");
            sb2.append(this.gmzPK);
            sb2.append("' } ");
        }
        if (this.zYD7SXW6 != null) {
            sb2.append("{ accountName: '");
            sb2.append(this.zYD7SXW6);
            sb2.append("' } ");
        }
        if (this.xINpNt2d != null) {
            sb2.append("{ ssbContext: [ ");
            for (byte b10 : this.xINpNt2d) {
                sb2.append("0x");
                sb2.append(Integer.toHexString(b10));
                sb2.append(" ");
            }
            sb2.append("] } ");
        }
        sb2.append("{ contextOnly: '");
        sb2.append(this.fdmP9GD);
        sb2.append("' } }");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.eLbhX59K(parcel, 2, this.vo5p9AUA);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.dUI84(parcel, 5, this.xINpNt2d, false);
        AAnYcst.eLbhX59K(parcel, 6, this.fdmP9GD);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zzb(boolean z10, String str, String str2, byte[] bArr, boolean z11) {
        this.njNibPNp = 0;
        this.vo5p9AUA = z10;
        this.gmzPK = null;
        this.zYD7SXW6 = null;
        this.xINpNt2d = null;
        this.fdmP9GD = false;
    }
}
