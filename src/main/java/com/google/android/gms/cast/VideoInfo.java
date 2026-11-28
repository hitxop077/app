package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import mo6arccs.AAnYcst;
import pdtz1zs.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VideoInfo extends AbstractSafeParcelable {
    public int gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public static final AAnYcst zYD7SXW6 = new AAnYcst("VideoInfo");
    public static final Parcelable.Creator<VideoInfo> CREATOR = new UvR31Td();

    public VideoInfo(int i10, int i11, int i12) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoInfo)) {
            return false;
        }
        VideoInfo videoInfo = (VideoInfo) obj;
        return this.vo5p9AUA == videoInfo.getHeight() && this.njNibPNp == videoInfo.getWidth() && this.gmzPK == videoInfo.qLLw0g();
    }

    public int getHeight() {
        return this.vo5p9AUA;
    }

    public int getWidth() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.njNibPNp), Integer.valueOf(this.gmzPK));
    }

    public int qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, getWidth());
        yp21t1.AAnYcst.yxejkub(parcel, 3, getHeight());
        yp21t1.AAnYcst.yxejkub(parcel, 4, qLLw0g());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
