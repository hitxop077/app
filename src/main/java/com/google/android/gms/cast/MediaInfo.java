package com.google.android.gms.cast;

import an89d.VVpVRy;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pdtz1zs.H8UuVVi;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaInfo extends AbstractSafeParcelable implements ReflectedParcelable {
    public long bBHqyf;
    public String cOkM2;
    public VastAdsRequest ca3iT;
    public List dNE3s;
    public List fdmP9GD;
    public String gmzPK;
    public List i2VlO;
    public JSONObject lw3QOa;
    public String njNibPNp;
    public String pz7TsV;
    public final MY3jR qLTwSRg = new MY3jR();
    public String sRtu3PUY;
    public int vo5p9AUA;
    public TextTrackStyle vskcqLTQ;
    public long xINpNt2d;
    public String xnFvJEz;
    public String ytgMq;
    public MediaMetadata zYD7SXW6;
    public String zigsCJW;
    public static final long kEFka3 = mo6arccs.MY3jR.aXYSYCVY(-1);
    public static final Parcelable.Creator<MediaInfo> CREATOR = new H8UuVVi();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public MY3jR() {
        }
    }

    public MediaInfo(String str, int i10, String str2, MediaMetadata mediaMetadata, long j10, List list, TextTrackStyle textTrackStyle, String str3, List list2, List list3, String str4, VastAdsRequest vastAdsRequest, long j11, String str5, String str6, String str7, String str8) {
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = str2;
        this.zYD7SXW6 = mediaMetadata;
        this.xINpNt2d = j10;
        this.fdmP9GD = list;
        this.vskcqLTQ = textTrackStyle;
        this.pz7TsV = str3;
        if (str3 != null) {
            try {
                this.lw3QOa = new JSONObject(str3);
            } catch (JSONException unused) {
                this.lw3QOa = null;
                this.pz7TsV = null;
            }
        } else {
            this.lw3QOa = null;
        }
        this.dNE3s = list2;
        this.i2VlO = list3;
        this.zigsCJW = str4;
        this.ca3iT = vastAdsRequest;
        this.bBHqyf = j11;
        this.xnFvJEz = str5;
        this.cOkM2 = str6;
        this.sRtu3PUY = str7;
        this.ytgMq = str8;
    }

    public String aB0u11() {
        return this.sRtu3PUY;
    }

    public TextTrackStyle c8t6q() {
        return this.vskcqLTQ;
    }

    public String egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaInfo)) {
            return false;
        }
        MediaInfo mediaInfo = (MediaInfo) obj;
        JSONObject jSONObject = this.lw3QOa;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = mediaInfo.lw3QOa;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || VVpVRy.eszJ2B0a(jSONObject, jSONObject2)) && mo6arccs.MY3jR.osx7Pl0E(this.njNibPNp, mediaInfo.njNibPNp) && this.vo5p9AUA == mediaInfo.vo5p9AUA && mo6arccs.MY3jR.osx7Pl0E(this.gmzPK, mediaInfo.gmzPK) && mo6arccs.MY3jR.osx7Pl0E(this.zYD7SXW6, mediaInfo.zYD7SXW6) && this.xINpNt2d == mediaInfo.xINpNt2d && mo6arccs.MY3jR.osx7Pl0E(this.fdmP9GD, mediaInfo.fdmP9GD) && mo6arccs.MY3jR.osx7Pl0E(this.vskcqLTQ, mediaInfo.vskcqLTQ) && mo6arccs.MY3jR.osx7Pl0E(this.dNE3s, mediaInfo.dNE3s) && mo6arccs.MY3jR.osx7Pl0E(this.i2VlO, mediaInfo.i2VlO) && mo6arccs.MY3jR.osx7Pl0E(this.zigsCJW, mediaInfo.zigsCJW) && mo6arccs.MY3jR.osx7Pl0E(this.ca3iT, mediaInfo.ca3iT) && this.bBHqyf == mediaInfo.bBHqyf && mo6arccs.MY3jR.osx7Pl0E(this.xnFvJEz, mediaInfo.xnFvJEz) && mo6arccs.MY3jR.osx7Pl0E(this.cOkM2, mediaInfo.cOkM2) && mo6arccs.MY3jR.osx7Pl0E(this.sRtu3PUY, mediaInfo.sRtu3PUY) && mo6arccs.MY3jR.osx7Pl0E(this.ytgMq, mediaInfo.ytgMq);
    }

    public String fIz14cTt() {
        return this.cOkM2;
    }

    public MediaMetadata hLnhOuCL() {
        return this.zYD7SXW6;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, Integer.valueOf(this.vo5p9AUA), this.gmzPK, this.zYD7SXW6, Long.valueOf(this.xINpNt2d), String.valueOf(this.lw3QOa), this.fdmP9GD, this.vskcqLTQ, this.dNE3s, this.i2VlO, this.zigsCJW, this.ca3iT, Long.valueOf(this.bBHqyf), this.xnFvJEz, this.sRtu3PUY, this.ytgMq);
    }

    public long kD6QDVn() {
        return this.bBHqyf;
    }

    public long m9CVKvQy() {
        return this.xINpNt2d;
    }

    public VastAdsRequest mam7B() {
        return this.ca3iT;
    }

    public List mtvoSHYx() {
        return this.fdmP9GD;
    }

    public List q1ORKN() {
        List list = this.dNE3s;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public List qLLw0g() {
        List list = this.i2VlO;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public int sjlceay() {
        return this.vo5p9AUA;
    }

    public String vY04b() {
        return this.ytgMq;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.lw3QOa;
        this.pz7TsV = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, yxejkub(), false);
        AAnYcst.yxejkub(parcel, 3, sjlceay());
        AAnYcst.mK94T(parcel, 4, egsKh(), false);
        AAnYcst.c1pvtY(parcel, 5, hLnhOuCL(), i10, false);
        AAnYcst.oyaOvpOs(parcel, 6, m9CVKvQy());
        AAnYcst.jdF33N(parcel, 7, mtvoSHYx(), false);
        AAnYcst.c1pvtY(parcel, 8, c8t6q(), i10, false);
        AAnYcst.mK94T(parcel, 9, this.pz7TsV, false);
        AAnYcst.jdF33N(parcel, 10, q1ORKN(), false);
        AAnYcst.jdF33N(parcel, 11, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 12, zlPyDfl(), false);
        AAnYcst.c1pvtY(parcel, 13, mam7B(), i10, false);
        AAnYcst.oyaOvpOs(parcel, 14, kD6QDVn());
        AAnYcst.mK94T(parcel, 15, this.xnFvJEz, false);
        AAnYcst.mK94T(parcel, 16, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 17, aB0u11(), false);
        AAnYcst.mK94T(parcel, 18, vY04b(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.njNibPNp;
    }

    public String zlPyDfl() {
        return this.zigsCJW;
    }
}
