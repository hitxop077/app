package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import r6cky.MY3jR;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzo extends zzbz {
    public static final Parcelable.Creator<zzo> CREATOR = new MY3jR();
    public static final HashMap fdmP9GD;
    public ArrayList gmzPK;
    public final Set njNibPNp;
    public final int vo5p9AUA;
    public zzs xINpNt2d;
    public int zYD7SXW6;

    static {
        HashMap map = new HashMap();
        fdmP9GD = map;
        map.put("authenticatorData", FastJsonResponse.Field.yxejkub("authenticatorData", 2, zzu.class));
        map.put("progress", FastJsonResponse.Field.q1ORKN("progress", 4, zzs.class));
    }

    public zzo(Set set, int i10, ArrayList arrayList, int i11, zzs zzsVar) {
        this.njNibPNp = set;
        this.vo5p9AUA = i10;
        this.gmzPK = arrayList;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = zzsVar;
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
        if (iAB0u11 == 4) {
            return this.xINpNt2d;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.aB0u11());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map eszJ2B0a() {
        return fdmP9GD;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        Set set = this.njNibPNp;
        if (set.contains(1)) {
            AAnYcst.yxejkub(parcel, 1, this.vo5p9AUA);
        }
        if (set.contains(2)) {
            AAnYcst.jdF33N(parcel, 2, this.gmzPK, true);
        }
        if (set.contains(3)) {
            AAnYcst.yxejkub(parcel, 3, this.zYD7SXW6);
        }
        if (set.contains(4)) {
            AAnYcst.c1pvtY(parcel, 4, this.xINpNt2d, i10, true);
        }
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean zDWsfFRp(FastJsonResponse.Field field) {
        return this.njNibPNp.contains(Integer.valueOf(field.aB0u11()));
    }
}
