package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Locale;
import mo6arccs.MY3jR;
import org.json.JSONException;
import org.json.JSONObject;
import pdtz1zs.HicDZW;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AdBreakClipInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AdBreakClipInfo> CREATOR = new HicDZW();
    public JSONObject bBHqyf;
    public final VastAdsRequest ca3iT;
    public final String dNE3s;
    public final String fdmP9GD;
    public final long gmzPK;
    public final long i2VlO;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public String vskcqLTQ;
    public final String xINpNt2d;
    public final String zYD7SXW6;
    public final String zigsCJW;

    public AdBreakClipInfo(String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, long j11, String str9, VastAdsRequest vastAdsRequest) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = j10;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = str4;
        this.fdmP9GD = str5;
        this.vskcqLTQ = str6;
        this.pz7TsV = str7;
        this.dNE3s = str8;
        this.i2VlO = j11;
        this.zigsCJW = str9;
        this.ca3iT = vastAdsRequest;
        if (TextUtils.isEmpty(str6)) {
            this.bBHqyf = new JSONObject();
            return;
        }
        try {
            this.bBHqyf = new JSONObject(this.vskcqLTQ);
        } catch (JSONException e10) {
            String.format(Locale.ROOT, "Error creating AdBreakClipInfo: %s", e10.getMessage());
            this.vskcqLTQ = null;
            this.bBHqyf = new JSONObject();
        }
    }

    public String aB0u11() {
        return this.dNE3s;
    }

    public long egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdBreakClipInfo)) {
            return false;
        }
        AdBreakClipInfo adBreakClipInfo = (AdBreakClipInfo) obj;
        return MY3jR.osx7Pl0E(this.njNibPNp, adBreakClipInfo.njNibPNp) && MY3jR.osx7Pl0E(this.vo5p9AUA, adBreakClipInfo.vo5p9AUA) && this.gmzPK == adBreakClipInfo.gmzPK && MY3jR.osx7Pl0E(this.zYD7SXW6, adBreakClipInfo.zYD7SXW6) && MY3jR.osx7Pl0E(this.xINpNt2d, adBreakClipInfo.xINpNt2d) && MY3jR.osx7Pl0E(this.fdmP9GD, adBreakClipInfo.fdmP9GD) && MY3jR.osx7Pl0E(this.vskcqLTQ, adBreakClipInfo.vskcqLTQ) && MY3jR.osx7Pl0E(this.pz7TsV, adBreakClipInfo.pz7TsV) && MY3jR.osx7Pl0E(this.dNE3s, adBreakClipInfo.dNE3s) && this.i2VlO == adBreakClipInfo.i2VlO && MY3jR.osx7Pl0E(this.zigsCJW, adBreakClipInfo.zigsCJW) && MY3jR.osx7Pl0E(this.ca3iT, adBreakClipInfo.ca3iT);
    }

    public String fIz14cTt() {
        return this.zigsCJW;
    }

    public VastAdsRequest hLnhOuCL() {
        return this.ca3iT;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, Long.valueOf(this.gmzPK), this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s, Long.valueOf(this.i2VlO), this.zigsCJW, this.ca3iT);
    }

    public long kD6QDVn() {
        return this.i2VlO;
    }

    public String mtvoSHYx() {
        return this.vo5p9AUA;
    }

    public String q1ORKN() {
        return this.pz7TsV;
    }

    public String qLLw0g() {
        return this.fdmP9GD;
    }

    public String vY04b() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, zlPyDfl(), false);
        AAnYcst.mK94T(parcel, 3, mtvoSHYx(), false);
        AAnYcst.oyaOvpOs(parcel, 4, egsKh());
        AAnYcst.mK94T(parcel, 5, yxejkub(), false);
        AAnYcst.mK94T(parcel, 6, vY04b(), false);
        AAnYcst.mK94T(parcel, 7, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 8, this.vskcqLTQ, false);
        AAnYcst.mK94T(parcel, 9, q1ORKN(), false);
        AAnYcst.mK94T(parcel, 10, aB0u11(), false);
        AAnYcst.oyaOvpOs(parcel, 11, kD6QDVn());
        AAnYcst.mK94T(parcel, 12, fIz14cTt(), false);
        AAnYcst.c1pvtY(parcel, 13, hLnhOuCL(), i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.zYD7SXW6;
    }

    public String zlPyDfl() {
        return this.njNibPNp;
    }
}
