package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Collections;
import java.util.List;
import pdtz1zs.ItX6BnZf;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaQueueContainerMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MediaQueueContainerMetadata> CREATOR = new ItX6BnZf();
    public List gmzPK;
    public int njNibPNp;
    public String vo5p9AUA;
    public double xINpNt2d;
    public List zYD7SXW6;

    public MediaQueueContainerMetadata(int i10, String str, List list, List list2, double d10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = list;
        this.zYD7SXW6 = list2;
        this.xINpNt2d = d10;
    }

    public List egsKh() {
        List list = this.gmzPK;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaQueueContainerMetadata)) {
            return false;
        }
        MediaQueueContainerMetadata mediaQueueContainerMetadata = (MediaQueueContainerMetadata) obj;
        return this.njNibPNp == mediaQueueContainerMetadata.njNibPNp && TextUtils.equals(this.vo5p9AUA, mediaQueueContainerMetadata.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, mediaQueueContainerMetadata.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, mediaQueueContainerMetadata.zYD7SXW6) && this.xINpNt2d == mediaQueueContainerMetadata.xINpNt2d;
    }

    public String fIz14cTt() {
        return this.vo5p9AUA;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, Double.valueOf(this.xINpNt2d));
    }

    public List q1ORKN() {
        List list = this.zYD7SXW6;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public double qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 2, yxejkub());
        AAnYcst.mK94T(parcel, 3, fIz14cTt(), false);
        AAnYcst.jdF33N(parcel, 4, egsKh(), false);
        AAnYcst.jdF33N(parcel, 5, q1ORKN(), false);
        AAnYcst.rjljd6i(parcel, 6, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.njNibPNp;
    }
}
