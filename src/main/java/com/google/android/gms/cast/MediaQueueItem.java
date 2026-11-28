package com.google.android.gms.cast;

import an89d.VVpVRy;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import pdtz1zs.ZKBAd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaQueueItem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MediaQueueItem> CREATOR = new ZKBAd();
    public JSONObject dNE3s;
    public double fdmP9GD;
    public boolean gmzPK;
    public final MY3jR i2VlO = new MY3jR();
    public MediaInfo njNibPNp;
    public String pz7TsV;
    public int vo5p9AUA;
    public long[] vskcqLTQ;
    public double xINpNt2d;
    public double zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public MY3jR() {
        }
    }

    public MediaQueueItem(MediaInfo mediaInfo, int i10, boolean z10, double d10, double d11, double d12, long[] jArr, String str) {
        this.zYD7SXW6 = Double.NaN;
        this.njNibPNp = mediaInfo;
        this.vo5p9AUA = i10;
        this.gmzPK = z10;
        this.zYD7SXW6 = d10;
        this.xINpNt2d = d11;
        this.fdmP9GD = d12;
        this.vskcqLTQ = jArr;
        this.pz7TsV = str;
        if (str == null) {
            this.dNE3s = null;
            return;
        }
        try {
            this.dNE3s = new JSONObject(str);
        } catch (JSONException unused) {
            this.dNE3s = null;
            this.pz7TsV = null;
        }
    }

    public double aB0u11() {
        return this.zYD7SXW6;
    }

    public MediaInfo egsKh() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaQueueItem)) {
            return false;
        }
        MediaQueueItem mediaQueueItem = (MediaQueueItem) obj;
        JSONObject jSONObject = this.dNE3s;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = mediaQueueItem.dNE3s;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || VVpVRy.eszJ2B0a(jSONObject, jSONObject2)) && mo6arccs.MY3jR.osx7Pl0E(this.njNibPNp, mediaQueueItem.njNibPNp) && this.vo5p9AUA == mediaQueueItem.vo5p9AUA && this.gmzPK == mediaQueueItem.gmzPK && ((Double.isNaN(this.zYD7SXW6) && Double.isNaN(mediaQueueItem.zYD7SXW6)) || this.zYD7SXW6 == mediaQueueItem.zYD7SXW6) && this.xINpNt2d == mediaQueueItem.xINpNt2d && this.fdmP9GD == mediaQueueItem.fdmP9GD && Arrays.equals(this.vskcqLTQ, mediaQueueItem.vskcqLTQ);
    }

    public double fIz14cTt() {
        return this.xINpNt2d;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, Integer.valueOf(this.vo5p9AUA), Boolean.valueOf(this.gmzPK), Double.valueOf(this.zYD7SXW6), Double.valueOf(this.xINpNt2d), Double.valueOf(this.fdmP9GD), Integer.valueOf(Arrays.hashCode(this.vskcqLTQ)), String.valueOf(this.dNE3s));
    }

    public boolean q1ORKN() {
        return this.gmzPK;
    }

    public long[] qLLw0g() {
        return this.vskcqLTQ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.dNE3s;
        this.pz7TsV = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, egsKh(), i10, false);
        AAnYcst.yxejkub(parcel, 3, yxejkub());
        AAnYcst.eLbhX59K(parcel, 4, q1ORKN());
        AAnYcst.rjljd6i(parcel, 5, aB0u11());
        AAnYcst.rjljd6i(parcel, 6, fIz14cTt());
        AAnYcst.rjljd6i(parcel, 7, zlPyDfl());
        AAnYcst.n84TFkA9(parcel, 8, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 9, this.pz7TsV, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.vo5p9AUA;
    }

    public double zlPyDfl() {
        return this.fdmP9GD;
    }
}
