package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p497q7.SFMiYa;
import r6cky.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = new RFQ3AA8();
    public static final HashMap vskcqLTQ;
    public String fdmP9GD;
    public zzw gmzPK;
    public final Set njNibPNp;
    public final int vo5p9AUA;
    public String xINpNt2d;
    public String zYD7SXW6;

    static {
        HashMap map = new HashMap();
        vskcqLTQ = map;
        map.put("authenticatorInfo", FastJsonResponse.Field.q1ORKN("authenticatorInfo", 2, zzw.class));
        map.put("signature", FastJsonResponse.Field.fIz14cTt("signature", 3));
        map.put(SFMiYa.KEY_PACKAGE, FastJsonResponse.Field.fIz14cTt(SFMiYa.KEY_PACKAGE, 4));
    }

    public zzu(Set set, int i10, zzw zzwVar, String str, String str2, String str3) {
        this.njNibPNp = set;
        this.vo5p9AUA = i10;
        this.gmzPK = zzwVar;
        this.zYD7SXW6 = str;
        this.xINpNt2d = str2;
        this.fdmP9GD = str3;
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
            return this.zYD7SXW6;
        }
        if (iAB0u11 == 4) {
            return this.xINpNt2d;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.aB0u11());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map eszJ2B0a() {
        return vskcqLTQ;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        Set set = this.njNibPNp;
        if (set.contains(1)) {
            AAnYcst.yxejkub(parcel, 1, this.vo5p9AUA);
        }
        if (set.contains(2)) {
            AAnYcst.c1pvtY(parcel, 2, this.gmzPK, i10, true);
        }
        if (set.contains(3)) {
            AAnYcst.mK94T(parcel, 3, this.zYD7SXW6, true);
        }
        if (set.contains(4)) {
            AAnYcst.mK94T(parcel, 4, this.xINpNt2d, true);
        }
        if (set.contains(5)) {
            AAnYcst.mK94T(parcel, 5, this.fdmP9GD, true);
        }
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean zDWsfFRp(FastJsonResponse.Field field) {
        return this.njNibPNp.contains(Integer.valueOf(field.aB0u11()));
    }
}
