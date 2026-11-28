package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new JnqQe();
    public String bBHqyf;
    public String ca3iT;
    public String dNE3s;
    public String fdmP9GD;
    public String gmzPK;
    public String i2VlO;
    public String njNibPNp;
    public String pz7TsV;
    public String vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public String xnFvJEz;
    public String zYD7SXW6;
    public String zigsCJW;

    public zzm(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = str4;
        this.xINpNt2d = str5;
        this.fdmP9GD = str6;
        this.vskcqLTQ = str7;
        this.pz7TsV = str8;
        this.dNE3s = str9;
        this.i2VlO = str10;
        this.zigsCJW = str11;
        this.ca3iT = str12;
        this.bBHqyf = str13;
        this.xnFvJEz = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.vo5p9AUA, false);
        yp21t1.AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        yp21t1.AAnYcst.mK94T(parcel, 5, this.zYD7SXW6, false);
        yp21t1.AAnYcst.mK94T(parcel, 6, this.xINpNt2d, false);
        yp21t1.AAnYcst.mK94T(parcel, 7, this.fdmP9GD, false);
        yp21t1.AAnYcst.mK94T(parcel, 8, this.vskcqLTQ, false);
        yp21t1.AAnYcst.mK94T(parcel, 9, this.pz7TsV, false);
        yp21t1.AAnYcst.mK94T(parcel, 10, this.dNE3s, false);
        yp21t1.AAnYcst.mK94T(parcel, 11, this.i2VlO, false);
        yp21t1.AAnYcst.mK94T(parcel, 12, this.zigsCJW, false);
        yp21t1.AAnYcst.mK94T(parcel, 13, this.ca3iT, false);
        yp21t1.AAnYcst.mK94T(parcel, 14, this.bBHqyf, false);
        yp21t1.AAnYcst.mK94T(parcel, 15, this.xnFvJEz, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
