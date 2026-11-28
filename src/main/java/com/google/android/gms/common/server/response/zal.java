package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new q202qs6s.AAnYcst();
    public final ArrayList gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;

    public zal(int i10, String str, ArrayList arrayList) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.jdF33N(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zal(String str, Map map) {
        ArrayList arrayList;
        this.njNibPNp = 1;
        this.vo5p9AUA = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, (FastJsonResponse.Field) map.get(str2)));
            }
        }
        this.gmzPK = arrayList;
    }
}
