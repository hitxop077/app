package com.google.android.gms.cast;

import an89d.VVpVRy;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.MY3jR;
import org.json.JSONException;
import org.json.JSONObject;
import pdtz1zs.UjGBKKw;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TextTrackStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TextTrackStyle> CREATOR = new UjGBKKw();
    public JSONObject bBHqyf;
    public String ca3iT;
    public String dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public int i2VlO;
    public float njNibPNp;
    public int pz7TsV;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;
    public int zigsCJW;

    public TextTrackStyle(float f10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, String str, int i17, int i18, String str2) {
        this.njNibPNp = f10;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = i12;
        this.xINpNt2d = i13;
        this.fdmP9GD = i14;
        this.vskcqLTQ = i15;
        this.pz7TsV = i16;
        this.dNE3s = str;
        this.i2VlO = i17;
        this.zigsCJW = i18;
        this.ca3iT = str2;
        if (str2 == null) {
            this.bBHqyf = null;
            return;
        }
        try {
            this.bBHqyf = new JSONObject(str2);
        } catch (JSONException unused) {
            this.bBHqyf = null;
            this.ca3iT = null;
        }
    }

    public int aB0u11() {
        return this.zigsCJW;
    }

    public String egsKh() {
        return this.dNE3s;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextTrackStyle)) {
            return false;
        }
        TextTrackStyle textTrackStyle = (TextTrackStyle) obj;
        JSONObject jSONObject = this.bBHqyf;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = textTrackStyle.bBHqyf;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || VVpVRy.eszJ2B0a(jSONObject, jSONObject2)) && this.njNibPNp == textTrackStyle.njNibPNp && this.vo5p9AUA == textTrackStyle.vo5p9AUA && this.gmzPK == textTrackStyle.gmzPK && this.zYD7SXW6 == textTrackStyle.zYD7SXW6 && this.xINpNt2d == textTrackStyle.xINpNt2d && this.fdmP9GD == textTrackStyle.fdmP9GD && this.vskcqLTQ == textTrackStyle.vskcqLTQ && this.pz7TsV == textTrackStyle.pz7TsV && MY3jR.osx7Pl0E(this.dNE3s, textTrackStyle.dNE3s) && this.i2VlO == textTrackStyle.i2VlO && this.zigsCJW == textTrackStyle.zigsCJW;
    }

    public int fIz14cTt() {
        return this.i2VlO;
    }

    public int hLnhOuCL() {
        return this.pz7TsV;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Float.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK), Integer.valueOf(this.zYD7SXW6), Integer.valueOf(this.xINpNt2d), Integer.valueOf(this.fdmP9GD), Integer.valueOf(this.vskcqLTQ), Integer.valueOf(this.pz7TsV), this.dNE3s, Integer.valueOf(this.i2VlO), Integer.valueOf(this.zigsCJW), String.valueOf(this.bBHqyf));
    }

    public int kD6QDVn() {
        return this.fdmP9GD;
    }

    public int mtvoSHYx() {
        return this.vskcqLTQ;
    }

    public int q1ORKN() {
        return this.xINpNt2d;
    }

    public int qLLw0g() {
        return this.gmzPK;
    }

    public int vY04b() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.bBHqyf;
        this.ca3iT = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.qLLw0g(parcel, 2, zlPyDfl());
        AAnYcst.yxejkub(parcel, 3, vY04b());
        AAnYcst.yxejkub(parcel, 4, qLLw0g());
        AAnYcst.yxejkub(parcel, 5, yxejkub());
        AAnYcst.yxejkub(parcel, 6, q1ORKN());
        AAnYcst.yxejkub(parcel, 7, kD6QDVn());
        AAnYcst.yxejkub(parcel, 8, mtvoSHYx());
        AAnYcst.yxejkub(parcel, 9, hLnhOuCL());
        AAnYcst.mK94T(parcel, 10, egsKh(), false);
        AAnYcst.yxejkub(parcel, 11, fIz14cTt());
        AAnYcst.yxejkub(parcel, 12, aB0u11());
        AAnYcst.mK94T(parcel, 13, this.ca3iT, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.zYD7SXW6;
    }

    public float zlPyDfl() {
        return this.njNibPNp;
    }
}
