package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.QChIE25g;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GeofencingRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new QChIE25g();
    public final String gmzPK;
    public final List njNibPNp;
    public final int vo5p9AUA;

    public GeofencingRequest(List list, int i10, String str) {
        this.njNibPNp = list;
        this.vo5p9AUA = i10;
        this.gmzPK = str;
    }

    public int qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.njNibPNp);
        int length = strValueOf.length();
        int i10 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(length + 45 + String.valueOf(i10).length() + 1);
        sb2.append("GeofencingRequest[geofences=");
        sb2.append(strValueOf);
        sb2.append(", initialTrigger=");
        sb2.append(i10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List list = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, list, false);
        AAnYcst.yxejkub(parcel, 2, qLLw0g());
        AAnYcst.mK94T(parcel, 4, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
