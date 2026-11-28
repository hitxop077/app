package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import r6cky.LNd998w;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = new LNd998w();
    public static final HashMap pz7TsV;
    public PendingIntent fdmP9GD;
    public String gmzPK;
    public final Set njNibPNp;
    public final int vo5p9AUA;
    public DeviceMetaData vskcqLTQ;
    public byte[] xINpNt2d;
    public int zYD7SXW6;

    static {
        HashMap map = new HashMap();
        pz7TsV = map;
        map.put(CJRConstants.PASS_ACCT_TYPE, FastJsonResponse.Field.fIz14cTt(CJRConstants.PASS_ACCT_TYPE, 2));
        map.put("status", FastJsonResponse.Field.egsKh("status", 3));
        map.put("transferBytes", FastJsonResponse.Field.qLLw0g("transferBytes", 4));
    }

    public zzw(Set set, int i10, String str, int i11, byte[] bArr, PendingIntent pendingIntent, DeviceMetaData deviceMetaData) {
        this.njNibPNp = set;
        this.vo5p9AUA = i10;
        this.gmzPK = str;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = bArr;
        this.fdmP9GD = pendingIntent;
        this.vskcqLTQ = deviceMetaData;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Object aXYSYCVY(FastJsonResponse.Field field) {
        int iAB0u11 = field.aB0u11();
        if (iAB0u11 == 1) {
            return Integer.valueOf(this.vo5p9AUA);
        }
        if (iAB0u11 == 2) {
            return this.gmzPK;
        }
        if (iAB0u11 == 3) {
            return Integer.valueOf(this.zYD7SXW6);
        }
        if (iAB0u11 == 4) {
            return this.xINpNt2d;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.aB0u11());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map eszJ2B0a() {
        return pz7TsV;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        Set set = this.njNibPNp;
        if (set.contains(1)) {
            AAnYcst.yxejkub(parcel, 1, this.vo5p9AUA);
        }
        if (set.contains(2)) {
            AAnYcst.mK94T(parcel, 2, this.gmzPK, true);
        }
        if (set.contains(3)) {
            AAnYcst.yxejkub(parcel, 3, this.zYD7SXW6);
        }
        if (set.contains(4)) {
            AAnYcst.dUI84(parcel, 4, this.xINpNt2d, true);
        }
        if (set.contains(5)) {
            AAnYcst.c1pvtY(parcel, 5, this.fdmP9GD, i10, true);
        }
        if (set.contains(6)) {
            AAnYcst.c1pvtY(parcel, 6, this.vskcqLTQ, i10, true);
        }
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean zDWsfFRp(FastJsonResponse.Field field) {
        return this.njNibPNp.contains(Integer.valueOf(field.aB0u11()));
    }
}
