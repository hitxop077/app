package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import org.json.JSONObject;
import pdtz1zs.XR9Xco;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaError extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaError> CREATOR = new XR9Xco();
    public final JSONObject fdmP9GD;
    public final Integer gmzPK;
    public String njNibPNp;
    public long vo5p9AUA;
    public String xINpNt2d;
    public final String zYD7SXW6;

    public MediaError(String str, long j10, Integer num, String str2, JSONObject jSONObject) {
        this.njNibPNp = str;
        this.vo5p9AUA = j10;
        this.gmzPK = num;
        this.zYD7SXW6 = str2;
        this.fdmP9GD = jSONObject;
    }

    public String egsKh() {
        return this.njNibPNp;
    }

    public String q1ORKN() {
        return this.zYD7SXW6;
    }

    public Integer qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.fdmP9GD;
        this.xINpNt2d = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, egsKh(), false);
        AAnYcst.oyaOvpOs(parcel, 3, yxejkub());
        AAnYcst.jAM6dcNA(parcel, 4, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 5, q1ORKN(), false);
        AAnYcst.mK94T(parcel, 6, this.xINpNt2d, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public long yxejkub() {
        return this.vo5p9AUA;
    }
}
