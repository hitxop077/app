package com.google.android.gms.internal.icing;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final zzs fdmP9GD;
    public final int gmzPK;
    public final String njNibPNp;
    public final zzs vo5p9AUA;
    public final byte[] zYD7SXW6;
    public static final int xINpNt2d = Integer.parseInt("-1");
    public static final Parcelable.Creator<zzk> CREATOR = new PxxW8Q1();

    static {
        SvaBAkIt svaBAkIt = new SvaBAkIt("SsbContext");
        svaBAkIt.aXYSYCVY(true);
        svaBAkIt.eszJ2B0a("blob");
        fdmP9GD = svaBAkIt.eLbhX59K();
    }

    public zzk(String str, zzs zzsVar, int i10, byte[] bArr) {
        String string;
        int i11 = xINpNt2d;
        boolean z10 = true;
        if (i10 != i11 && KeEzd6Yp.eszJ2B0a(i10) == null) {
            z10 = false;
        }
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("Invalid section type ");
        sb2.append(i10);
        f5zilcb.VVpVRy.aXYSYCVY(z10, sb2.toString());
        this.njNibPNp = str;
        this.vo5p9AUA = zzsVar;
        this.gmzPK = i10;
        this.zYD7SXW6 = bArr;
        if (i10 == i11 || KeEzd6Yp.eszJ2B0a(i10) != null) {
            string = (str == null || bArr == null) ? null : "Both content and blobContent set";
        } else {
            StringBuilder sb3 = new StringBuilder(32);
            sb3.append("Invalid section type ");
            sb3.append(i10);
            string = sb3.toString();
        }
        if (string != null) {
            throw new IllegalArgumentException(string);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, this.njNibPNp, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.yxejkub(parcel, 4, this.gmzPK);
        yp21t1.AAnYcst.dUI84(parcel, 5, this.zYD7SXW6, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
