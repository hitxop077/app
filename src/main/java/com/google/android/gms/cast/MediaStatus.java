package com.google.android.gms.cast;

import an89d.VVpVRy;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mo6arccs.AAnYcst;
import org.json.JSONException;
import org.json.JSONObject;
import pdtz1zs.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaStatus extends AbstractSafeParcelable {
    public int bBHqyf;
    public JSONObject cOkM2;
    public int ca3iT;
    public double dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public MediaQueueData gzG2nSGx;
    public boolean i2VlO;
    public VideoInfo kEFka3;
    public boolean lw3QOa;
    public MediaLiveSeekableRange nhkrxQ;
    public MediaInfo njNibPNp;
    public long pz7TsV;
    public AdBreakStatus qLTwSRg;
    public int sRtu3PUY;
    public long vo5p9AUA;
    public long vskcqLTQ;
    public int xINpNt2d;
    public String xnFvJEz;
    public double zYD7SXW6;
    public long[] zigsCJW;
    public static final AAnYcst c7YX1WU9 = new AAnYcst("MediaStatus");
    public static final Parcelable.Creator<MediaStatus> CREATOR = new Qq2TyU2J();
    public final List ytgMq = new ArrayList();
    public final SparseArray aunfN = new SparseArray();
    public final MY3jR lxTJQA = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public MY3jR() {
        }
    }

    public MediaStatus(MediaInfo mediaInfo, long j10, int i10, double d10, int i11, int i12, long j11, long j12, double d11, boolean z10, long[] jArr, int i13, int i14, String str, int i15, List list, boolean z11, AdBreakStatus adBreakStatus, VideoInfo videoInfo, MediaLiveSeekableRange mediaLiveSeekableRange, MediaQueueData mediaQueueData) {
        this.njNibPNp = mediaInfo;
        this.vo5p9AUA = j10;
        this.gmzPK = i10;
        this.zYD7SXW6 = d10;
        this.xINpNt2d = i11;
        this.fdmP9GD = i12;
        this.vskcqLTQ = j11;
        this.pz7TsV = j12;
        this.dNE3s = d11;
        this.i2VlO = z10;
        this.zigsCJW = jArr;
        this.ca3iT = i13;
        this.bBHqyf = i14;
        this.xnFvJEz = str;
        if (str != null) {
            try {
                this.cOkM2 = new JSONObject(str);
            } catch (JSONException unused) {
                this.cOkM2 = null;
                this.xnFvJEz = null;
            }
        } else {
            this.cOkM2 = null;
        }
        this.sRtu3PUY = i15;
        if (list != null && !list.isEmpty()) {
            l7N8t(list);
        }
        this.lw3QOa = z11;
        this.qLTwSRg = adBreakStatus;
        this.kEFka3 = videoInfo;
        this.nhkrxQ = mediaLiveSeekableRange;
        this.gzG2nSGx = mediaQueueData;
    }

    public MediaLiveSeekableRange aB0u11() {
        return this.nhkrxQ;
    }

    public double b1ka9() {
        return this.dNE3s;
    }

    public int c8t6q() {
        return this.ytgMq.size();
    }

    public int egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaStatus)) {
            return false;
        }
        MediaStatus mediaStatus = (MediaStatus) obj;
        return (this.cOkM2 == null) == (mediaStatus.cOkM2 == null) && this.vo5p9AUA == mediaStatus.vo5p9AUA && this.gmzPK == mediaStatus.gmzPK && this.zYD7SXW6 == mediaStatus.zYD7SXW6 && this.xINpNt2d == mediaStatus.xINpNt2d && this.fdmP9GD == mediaStatus.fdmP9GD && this.vskcqLTQ == mediaStatus.vskcqLTQ && this.dNE3s == mediaStatus.dNE3s && this.i2VlO == mediaStatus.i2VlO && this.ca3iT == mediaStatus.ca3iT && this.bBHqyf == mediaStatus.bBHqyf && this.sRtu3PUY == mediaStatus.sRtu3PUY && Arrays.equals(this.zigsCJW, mediaStatus.zigsCJW) && mo6arccs.MY3jR.osx7Pl0E(Long.valueOf(this.pz7TsV), Long.valueOf(mediaStatus.pz7TsV)) && mo6arccs.MY3jR.osx7Pl0E(this.ytgMq, mediaStatus.ytgMq) && mo6arccs.MY3jR.osx7Pl0E(this.njNibPNp, mediaStatus.njNibPNp) && ((jSONObject = this.cOkM2) == null || (jSONObject2 = mediaStatus.cOkM2) == null || VVpVRy.eszJ2B0a(jSONObject, jSONObject2)) && this.lw3QOa == mediaStatus.sgsBv() && mo6arccs.MY3jR.osx7Pl0E(this.qLTwSRg, mediaStatus.qLTwSRg) && mo6arccs.MY3jR.osx7Pl0E(this.kEFka3, mediaStatus.kEFka3) && mo6arccs.MY3jR.osx7Pl0E(this.nhkrxQ, mediaStatus.nhkrxQ) && Lx1jI.eszJ2B0a(this.gzG2nSGx, mediaStatus.gzG2nSGx);
    }

    public boolean ewis9() {
        return this.i2VlO;
    }

    public int fIz14cTt() {
        return this.fdmP9GD;
    }

    public double hLnhOuCL() {
        return this.zYD7SXW6;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, Long.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK), Double.valueOf(this.zYD7SXW6), Integer.valueOf(this.xINpNt2d), Integer.valueOf(this.fdmP9GD), Long.valueOf(this.vskcqLTQ), Long.valueOf(this.pz7TsV), Double.valueOf(this.dNE3s), Boolean.valueOf(this.i2VlO), Integer.valueOf(Arrays.hashCode(this.zigsCJW)), Integer.valueOf(this.ca3iT), Integer.valueOf(this.bBHqyf), String.valueOf(this.cOkM2), Integer.valueOf(this.sRtu3PUY), this.ytgMq, Boolean.valueOf(this.lw3QOa), this.qLTwSRg, this.kEFka3, this.nhkrxQ, this.gzG2nSGx);
    }

    public int kD6QDVn() {
        return this.xINpNt2d;
    }

    public final void l7N8t(List list) {
        this.ytgMq.clear();
        this.aunfN.clear();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                MediaQueueItem mediaQueueItem = (MediaQueueItem) list.get(i10);
                this.ytgMq.add(mediaQueueItem);
                this.aunfN.put(mediaQueueItem.yxejkub(), Integer.valueOf(i10));
            }
        }
    }

    public int m9CVKvQy() {
        return this.bBHqyf;
    }

    public boolean mVdmkF(long j10) {
        return (j10 & this.pz7TsV) != 0;
    }

    public int mam7B() {
        return this.sRtu3PUY;
    }

    public MediaInfo mtvoSHYx() {
        return this.njNibPNp;
    }

    public AdBreakStatus q1ORKN() {
        return this.qLTwSRg;
    }

    public long[] qLLw0g() {
        return this.zigsCJW;
    }

    public long rJf1uA1G() {
        return this.vskcqLTQ;
    }

    public boolean sgsBv() {
        return this.lw3QOa;
    }

    public MediaQueueData sjlceay() {
        return this.gzG2nSGx;
    }

    public VideoInfo smw6jwGK() {
        return this.kEFka3;
    }

    public int vY04b() {
        return this.ca3iT;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.cOkM2;
        this.xnFvJEz = jSONObject == null ? null : jSONObject.toString();
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, mtvoSHYx(), i10, false);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 3, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 4, egsKh());
        yp21t1.AAnYcst.rjljd6i(parcel, 5, hLnhOuCL());
        yp21t1.AAnYcst.yxejkub(parcel, 6, kD6QDVn());
        yp21t1.AAnYcst.yxejkub(parcel, 7, fIz14cTt());
        yp21t1.AAnYcst.oyaOvpOs(parcel, 8, rJf1uA1G());
        yp21t1.AAnYcst.oyaOvpOs(parcel, 9, this.pz7TsV);
        yp21t1.AAnYcst.rjljd6i(parcel, 10, b1ka9());
        yp21t1.AAnYcst.eLbhX59K(parcel, 11, ewis9());
        yp21t1.AAnYcst.n84TFkA9(parcel, 12, qLLw0g(), false);
        yp21t1.AAnYcst.yxejkub(parcel, 13, vY04b());
        yp21t1.AAnYcst.yxejkub(parcel, 14, m9CVKvQy());
        yp21t1.AAnYcst.mK94T(parcel, 15, this.xnFvJEz, false);
        yp21t1.AAnYcst.yxejkub(parcel, 16, this.sRtu3PUY);
        yp21t1.AAnYcst.jdF33N(parcel, 17, this.ytgMq, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 18, sgsBv());
        yp21t1.AAnYcst.c1pvtY(parcel, 19, q1ORKN(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 20, smw6jwGK(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 21, aB0u11(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 22, sjlceay(), i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public AdBreakClipInfo yxejkub() {
        MediaInfo mediaInfo;
        List<AdBreakClipInfo> listQLLw0g;
        AdBreakStatus adBreakStatus = this.qLTwSRg;
        if (adBreakStatus == null) {
            return null;
        }
        String strQLLw0g = adBreakStatus.qLLw0g();
        if (!TextUtils.isEmpty(strQLLw0g) && (mediaInfo = this.njNibPNp) != null && (listQLLw0g = mediaInfo.qLLw0g()) != null && !listQLLw0g.isEmpty()) {
            for (AdBreakClipInfo adBreakClipInfo : listQLLw0g) {
                if (strQLLw0g.equals(adBreakClipInfo.zlPyDfl())) {
                    return adBreakClipInfo;
                }
            }
        }
        return null;
    }

    public Integer zlPyDfl(int i10) {
        return (Integer) this.aunfN.get(i10);
    }
}
