package com.google.android.gms.cast;

import an89d.VVpVRy;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Arrays;
import mo6arccs.AAnYcst;
import mo6arccs.MY3jR;
import org.json.JSONObject;
import pdtz1zs.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaLoadRequestData extends AbstractSafeParcelable {
    public long bBHqyf;
    public final String ca3iT;
    public final String dNE3s;
    public final long[] fdmP9GD;
    public final Boolean gmzPK;
    public final String i2VlO;
    public final MediaInfo njNibPNp;
    public final JSONObject pz7TsV;
    public final MediaQueueData vo5p9AUA;
    public String vskcqLTQ;
    public final double xINpNt2d;
    public final long zYD7SXW6;
    public final String zigsCJW;
    public static final AAnYcst xnFvJEz = new AAnYcst("MediaLoadRequestData");
    public static final Parcelable.Creator<MediaLoadRequestData> CREATOR = new RkdvoZ();

    public MediaLoadRequestData(MediaInfo mediaInfo, MediaQueueData mediaQueueData, Boolean bool, long j10, double d10, long[] jArr, String str, String str2, String str3, String str4, String str5, long j11) {
        this(mediaInfo, mediaQueueData, bool, j10, d10, jArr, MY3jR.eszJ2B0a(str), str2, str3, str4, str5, j11);
    }

    public double aB0u11() {
        return this.xINpNt2d;
    }

    public String egsKh() {
        return this.i2VlO;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaLoadRequestData)) {
            return false;
        }
        MediaLoadRequestData mediaLoadRequestData = (MediaLoadRequestData) obj;
        return VVpVRy.eszJ2B0a(this.pz7TsV, mediaLoadRequestData.pz7TsV) && Lx1jI.eszJ2B0a(this.njNibPNp, mediaLoadRequestData.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, mediaLoadRequestData.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, mediaLoadRequestData.gmzPK) && this.zYD7SXW6 == mediaLoadRequestData.zYD7SXW6 && this.xINpNt2d == mediaLoadRequestData.xINpNt2d && Arrays.equals(this.fdmP9GD, mediaLoadRequestData.fdmP9GD) && Lx1jI.eszJ2B0a(this.dNE3s, mediaLoadRequestData.dNE3s) && Lx1jI.eszJ2B0a(this.i2VlO, mediaLoadRequestData.i2VlO) && Lx1jI.eszJ2B0a(this.zigsCJW, mediaLoadRequestData.zigsCJW) && Lx1jI.eszJ2B0a(this.ca3iT, mediaLoadRequestData.ca3iT) && this.bBHqyf == mediaLoadRequestData.bBHqyf;
    }

    public long fIz14cTt() {
        return this.zYD7SXW6;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, Long.valueOf(this.zYD7SXW6), Double.valueOf(this.xINpNt2d), this.fdmP9GD, String.valueOf(this.pz7TsV), this.dNE3s, this.i2VlO, this.zigsCJW, this.ca3iT, Long.valueOf(this.bBHqyf));
    }

    public long mtvoSHYx() {
        return this.bBHqyf;
    }

    public Boolean q1ORKN() {
        return this.gmzPK;
    }

    public long[] qLLw0g() {
        return this.fdmP9GD;
    }

    public MediaQueueData vY04b() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.pz7TsV;
        this.vskcqLTQ = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, zlPyDfl(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 3, vY04b(), i10, false);
        yp21t1.AAnYcst.zDWsfFRp(parcel, 4, q1ORKN(), false);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 5, fIz14cTt());
        yp21t1.AAnYcst.rjljd6i(parcel, 6, aB0u11());
        yp21t1.AAnYcst.n84TFkA9(parcel, 7, qLLw0g(), false);
        yp21t1.AAnYcst.mK94T(parcel, 8, this.vskcqLTQ, false);
        yp21t1.AAnYcst.mK94T(parcel, 9, yxejkub(), false);
        yp21t1.AAnYcst.mK94T(parcel, 10, egsKh(), false);
        yp21t1.AAnYcst.mK94T(parcel, 11, this.zigsCJW, false);
        yp21t1.AAnYcst.mK94T(parcel, 12, this.ca3iT, false);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 13, mtvoSHYx());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.dNE3s;
    }

    public MediaInfo zlPyDfl() {
        return this.njNibPNp;
    }

    public MediaLoadRequestData(MediaInfo mediaInfo, MediaQueueData mediaQueueData, Boolean bool, long j10, double d10, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j11) {
        this.njNibPNp = mediaInfo;
        this.vo5p9AUA = mediaQueueData;
        this.gmzPK = bool;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = d10;
        this.fdmP9GD = jArr;
        this.pz7TsV = jSONObject;
        this.dNE3s = str;
        this.i2VlO = str2;
        this.zigsCJW = str3;
        this.ca3iT = str4;
        this.bBHqyf = j11;
    }
}
