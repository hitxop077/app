package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new q202qs6s.MY3jR();
    public final String gmzPK;
    public final int njNibPNp;
    public final HashMap vo5p9AUA;

    public zan(int i10, ArrayList arrayList, String str) {
        this.njNibPNp = i10;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            zal zalVar = (zal) arrayList.get(i11);
            String str2 = zalVar.vo5p9AUA;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) VVpVRy.uTIfLNK0(zalVar.gmzPK)).size();
            for (int i12 = 0; i12 < size2; i12++) {
                zam zamVar = (zam) zalVar.gmzPK.get(i12);
                map2.put(zamVar.vo5p9AUA, zamVar.gmzPK);
            }
            map.put(str2, map2);
        }
        this.vo5p9AUA = map;
        this.gmzPK = (String) VVpVRy.uTIfLNK0(str);
        yxejkub();
    }

    public final Map q1ORKN(String str) {
        return (Map) this.vo5p9AUA.get(str);
    }

    public final String qLLw0g() {
        return this.gmzPK;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (String str : this.vo5p9AUA.keySet()) {
            sb2.append(str);
            sb2.append(":\n");
            Map map = (Map) this.vo5p9AUA.get(str);
            for (String str2 : map.keySet()) {
                sb2.append("  ");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(map.get(str2));
            }
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        ArrayList arrayList = new ArrayList();
        for (String str : this.vo5p9AUA.keySet()) {
            arrayList.add(new zal(str, (Map) this.vo5p9AUA.get(str)));
        }
        yp21t1.AAnYcst.jdF33N(parcel, 2, arrayList, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final void yxejkub() {
        Iterator it2 = this.vo5p9AUA.keySet().iterator();
        while (it2.hasNext()) {
            Map map = (Map) this.vo5p9AUA.get((String) it2.next());
            Iterator it3 = map.keySet().iterator();
            while (it3.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it3.next())).sjlceay(this);
            }
        }
    }
}
