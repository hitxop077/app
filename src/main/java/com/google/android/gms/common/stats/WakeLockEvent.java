package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import e6fh2.RFQ3AA8;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new RFQ3AA8();
    public final float bBHqyf;
    public final boolean cOkM2;
    public final String ca3iT;
    public final String dNE3s;
    public final String fdmP9GD;
    public final int gmzPK;
    public final long i2VlO;
    public final int njNibPNp;
    public final List pz7TsV;
    public final long vo5p9AUA;
    public final int vskcqLTQ;
    public final String xINpNt2d;
    public final long xnFvJEz;
    public final String zYD7SXW6;
    public final int zigsCJW;

    public WakeLockEvent(int i10, long j10, int i11, String str, int i12, List list, String str2, long j11, int i13, String str3, String str4, float f10, long j12, String str5, boolean z10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = j10;
        this.gmzPK = i11;
        this.zYD7SXW6 = str;
        this.xINpNt2d = str3;
        this.fdmP9GD = str5;
        this.vskcqLTQ = i12;
        this.pz7TsV = list;
        this.dNE3s = str2;
        this.i2VlO = j11;
        this.zigsCJW = i13;
        this.ca3iT = str4;
        this.bBHqyf = f10;
        this.xnFvJEz = j12;
        this.cOkM2 = z10;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int q1ORKN() {
        return this.gmzPK;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.oyaOvpOs(parcel, 2, this.vo5p9AUA);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.yxejkub(parcel, 5, this.vskcqLTQ);
        AAnYcst.nyeBEo(parcel, 6, this.pz7TsV, false);
        AAnYcst.oyaOvpOs(parcel, 8, this.i2VlO);
        AAnYcst.mK94T(parcel, 10, this.xINpNt2d, false);
        AAnYcst.yxejkub(parcel, 11, this.gmzPK);
        AAnYcst.mK94T(parcel, 12, this.dNE3s, false);
        AAnYcst.mK94T(parcel, 13, this.ca3iT, false);
        AAnYcst.yxejkub(parcel, 14, this.zigsCJW);
        AAnYcst.qLLw0g(parcel, 15, this.bBHqyf);
        AAnYcst.oyaOvpOs(parcel, 16, this.xnFvJEz);
        AAnYcst.mK94T(parcel, 17, this.fdmP9GD, false);
        AAnYcst.eLbhX59K(parcel, 18, this.cOkM2);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String yxejkub() {
        List list = this.pz7TsV;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i10 = this.zigsCJW;
        String str = this.xINpNt2d;
        String str2 = this.ca3iT;
        float f10 = this.bBHqyf;
        String str3 = this.fdmP9GD;
        int i11 = this.vskcqLTQ;
        String str4 = this.zYD7SXW6;
        boolean z10 = this.cOkM2;
        int length = String.valueOf(str4).length() + 2 + String.valueOf(i11).length() + 1 + String.valueOf(strJoin).length() + 1 + String.valueOf(i10).length();
        if (str == null) {
            str = "";
        }
        int length2 = length + 1 + str.length() + 1;
        if (str2 == null) {
            str2 = "";
        }
        int length3 = length2 + str2.length() + 1 + String.valueOf(f10).length() + 1;
        String str5 = str3 != null ? str3 : "";
        StringBuilder sb2 = new StringBuilder(length3 + str5.length() + 1 + String.valueOf(z10).length());
        sb2.append("\t");
        sb2.append(str4);
        sb2.append("\t");
        sb2.append(i11);
        sb2.append("\t");
        sb2.append(strJoin);
        sb2.append("\t");
        sb2.append(i10);
        sb2.append("\t");
        sb2.append(str);
        sb2.append("\t");
        sb2.append(str2);
        sb2.append("\t");
        sb2.append(f10);
        sb2.append("\t");
        sb2.append(str5);
        sb2.append("\t");
        sb2.append(z10);
        return sb2.toString();
    }
}
