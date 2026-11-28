package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.AAnYcst;
import pdtz1zs.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaLiveSeekableRange extends AbstractSafeParcelable {
    public final boolean gmzPK;
    public final long njNibPNp;
    public final long vo5p9AUA;
    public final boolean zYD7SXW6;
    public static final AAnYcst xINpNt2d = new AAnYcst("MediaLiveSeekableRange");
    public static final Parcelable.Creator<MediaLiveSeekableRange> CREATOR = new LksRT6();

    public MediaLiveSeekableRange(long j10, long j11, boolean z10, boolean z11) {
        this.njNibPNp = Math.max(j10, 0L);
        this.vo5p9AUA = Math.max(j11, 0L);
        this.gmzPK = z10;
        this.zYD7SXW6 = z11;
    }

    public boolean egsKh() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaLiveSeekableRange)) {
            return false;
        }
        MediaLiveSeekableRange mediaLiveSeekableRange = (MediaLiveSeekableRange) obj;
        return this.njNibPNp == mediaLiveSeekableRange.njNibPNp && this.vo5p9AUA == mediaLiveSeekableRange.vo5p9AUA && this.gmzPK == mediaLiveSeekableRange.gmzPK && this.zYD7SXW6 == mediaLiveSeekableRange.zYD7SXW6;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Long.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA), Boolean.valueOf(this.gmzPK), Boolean.valueOf(this.zYD7SXW6));
    }

    public long q1ORKN() {
        return this.njNibPNp;
    }

    public long qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 2, q1ORKN());
        yp21t1.AAnYcst.oyaOvpOs(parcel, 3, qLLw0g());
        yp21t1.AAnYcst.eLbhX59K(parcel, 4, egsKh());
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, yxejkub());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public boolean yxejkub() {
        return this.zYD7SXW6;
    }
}
