package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import bchhm.AAnYcst;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.MY3jR {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new AAnYcst();
    public final int njNibPNp;
    public final HashMap vo5p9AUA = new HashMap();
    public final SparseArray gmzPK = new SparseArray();

    public StringToIntConverter(int i10, ArrayList arrayList) {
        this.njNibPNp = i10;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            zac zacVar = (zac) arrayList.get(i11);
            qLLw0g(zacVar.vo5p9AUA, zacVar.gmzPK);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.MY3jR
    public final /* bridge */ /* synthetic */ Object dUI84(Object obj) {
        String str = (String) this.gmzPK.get(((Integer) obj).intValue());
        return (str == null && this.vo5p9AUA.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public StringToIntConverter qLLw0g(String str, int i10) {
        this.vo5p9AUA.put(str, Integer.valueOf(i10));
        this.gmzPK.put(i10, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        ArrayList arrayList = new ArrayList();
        for (String str : this.vo5p9AUA.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.vo5p9AUA.get(str)).intValue()));
        }
        yp21t1.AAnYcst.jdF33N(parcel, 2, arrayList, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
