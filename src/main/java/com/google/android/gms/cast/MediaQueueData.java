package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Collections;
import java.util.List;
import pdtz1zs.GMtmhHQ;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaQueueData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MediaQueueData> CREATOR = new GMtmhHQ();
    public long dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public String njNibPNp;
    public int pz7TsV;
    public String vo5p9AUA;
    public List vskcqLTQ;
    public MediaQueueContainerMetadata xINpNt2d;
    public String zYD7SXW6;

    public MediaQueueData(String str, String str2, int i10, String str3, MediaQueueContainerMetadata mediaQueueContainerMetadata, int i11, List list, int i12, long j10) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = i10;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = mediaQueueContainerMetadata;
        this.fdmP9GD = i11;
        this.vskcqLTQ = list;
        this.pz7TsV = i12;
        this.dNE3s = j10;
    }

    public int aB0u11() {
        return this.fdmP9GD;
    }

    public String egsKh() {
        return this.zYD7SXW6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaQueueData)) {
            return false;
        }
        MediaQueueData mediaQueueData = (MediaQueueData) obj;
        return TextUtils.equals(this.njNibPNp, mediaQueueData.njNibPNp) && TextUtils.equals(this.vo5p9AUA, mediaQueueData.vo5p9AUA) && this.gmzPK == mediaQueueData.gmzPK && TextUtils.equals(this.zYD7SXW6, mediaQueueData.zYD7SXW6) && Lx1jI.eszJ2B0a(this.xINpNt2d, mediaQueueData.xINpNt2d) && this.fdmP9GD == mediaQueueData.fdmP9GD && Lx1jI.eszJ2B0a(this.vskcqLTQ, mediaQueueData.vskcqLTQ) && this.pz7TsV == mediaQueueData.pz7TsV && this.dNE3s == mediaQueueData.dNE3s;
    }

    public String fIz14cTt() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, Integer.valueOf(this.gmzPK), this.zYD7SXW6, this.xINpNt2d, Integer.valueOf(this.fdmP9GD), this.vskcqLTQ, Integer.valueOf(this.pz7TsV), Long.valueOf(this.dNE3s));
    }

    public long mtvoSHYx() {
        return this.dNE3s;
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public MediaQueueContainerMetadata qLLw0g() {
        return this.xINpNt2d;
    }

    public int vY04b() {
        return this.pz7TsV;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 3, q1ORKN(), false);
        AAnYcst.yxejkub(parcel, 4, zlPyDfl());
        AAnYcst.mK94T(parcel, 5, egsKh(), false);
        AAnYcst.c1pvtY(parcel, 6, qLLw0g(), i10, false);
        AAnYcst.yxejkub(parcel, 7, aB0u11());
        AAnYcst.jdF33N(parcel, 8, yxejkub(), false);
        AAnYcst.yxejkub(parcel, 9, vY04b());
        AAnYcst.oyaOvpOs(parcel, 10, mtvoSHYx());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public List yxejkub() {
        List list = this.vskcqLTQ;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public int zlPyDfl() {
        return this.gmzPK;
    }
}
