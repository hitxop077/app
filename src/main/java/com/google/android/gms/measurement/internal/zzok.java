package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import bcbyb2.PIpdEzP;
import bcbyb2.YHkH3a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzok extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzok> CREATOR = new YHkH3a();
    public final String fdmP9GD;
    public final long gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public final Double vskcqLTQ;
    public final String xINpNt2d;
    public final Long zYD7SXW6;

    public zzok(PIpdEzP pIpdEzP) {
        this(pIpdEzP.eLbhX59K, pIpdEzP.zDWsfFRp, pIpdEzP.ivfTYNl, pIpdEzP.aXYSYCVY);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.oyaOvpOs(parcel, 3, this.gmzPK);
        AAnYcst.bsO5Vo(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.uTIfLNK0(parcel, 5, null, false);
        AAnYcst.mK94T(parcel, 6, this.xINpNt2d, false);
        AAnYcst.mK94T(parcel, 7, this.fdmP9GD, false);
        AAnYcst.zPJpxWz(parcel, 8, this.vskcqLTQ, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final Object zza() {
        Long l10 = this.zYD7SXW6;
        if (l10 != null) {
            return l10;
        }
        Double d10 = this.vskcqLTQ;
        if (d10 != null) {
            return d10;
        }
        String str = this.xINpNt2d;
        if (str != null) {
            return str;
        }
        return null;
    }

    public zzok(String str, long j10, Object obj, String str2) {
        VVpVRy.dUI84(str);
        this.njNibPNp = 2;
        this.vo5p9AUA = str;
        this.gmzPK = j10;
        this.fdmP9GD = str2;
        if (obj == null) {
            this.zYD7SXW6 = null;
            this.vskcqLTQ = null;
            this.xINpNt2d = null;
            return;
        }
        if (obj instanceof Long) {
            this.zYD7SXW6 = (Long) obj;
            this.vskcqLTQ = null;
            this.xINpNt2d = null;
        } else if (obj instanceof String) {
            this.zYD7SXW6 = null;
            this.vskcqLTQ = null;
            this.xINpNt2d = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.zYD7SXW6 = null;
            this.vskcqLTQ = (Double) obj;
            this.xINpNt2d = null;
        }
    }

    public zzok(int i10, String str, long j10, Long l10, Float f10, String str2, String str3, Double d10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = j10;
        this.zYD7SXW6 = l10;
        if (i10 == 1) {
            this.vskcqLTQ = f10 != null ? Double.valueOf(f10.doubleValue()) : null;
        } else {
            this.vskcqLTQ = d10;
        }
        this.xINpNt2d = str2;
        this.fdmP9GD = str3;
    }
}
