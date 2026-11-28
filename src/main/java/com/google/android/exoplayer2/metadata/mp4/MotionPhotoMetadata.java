package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new MY3jR();
    public final long gmzPK;
    public final long njNibPNp;
    public final long vo5p9AUA;
    public final long xINpNt2d;
    public final long zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i10) {
            return new MotionPhotoMetadata[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }
    }

    public /* synthetic */ MotionPhotoMetadata(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MotionPhotoMetadata.class == obj.getClass()) {
            MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
            if (this.njNibPNp == motionPhotoMetadata.njNibPNp && this.vo5p9AUA == motionPhotoMetadata.vo5p9AUA && this.gmzPK == motionPhotoMetadata.gmzPK && this.zYD7SXW6 == motionPhotoMetadata.zYD7SXW6 && this.xINpNt2d == motionPhotoMetadata.xINpNt2d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + XbU7b.eszJ2B0a(this.njNibPNp)) * 31) + XbU7b.eszJ2B0a(this.vo5p9AUA)) * 31) + XbU7b.eszJ2B0a(this.gmzPK)) * 31) + XbU7b.eszJ2B0a(this.zYD7SXW6)) * 31) + XbU7b.eszJ2B0a(this.xINpNt2d);
    }

    public String toString() {
        long j10 = this.njNibPNp;
        long j11 = this.vo5p9AUA;
        long j12 = this.gmzPK;
        long j13 = this.zYD7SXW6;
        long j14 = this.xINpNt2d;
        StringBuilder sb2 = new StringBuilder(218);
        sb2.append("Motion photo metadata: photoStartPosition=");
        sb2.append(j10);
        sb2.append(", photoSize=");
        sb2.append(j11);
        sb2.append(", photoPresentationTimestampUs=");
        sb2.append(j12);
        sb2.append(", videoStartPosition=");
        sb2.append(j13);
        sb2.append(", videoSize=");
        sb2.append(j14);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.njNibPNp);
        parcel.writeLong(this.vo5p9AUA);
        parcel.writeLong(this.gmzPK);
        parcel.writeLong(this.zYD7SXW6);
        parcel.writeLong(this.xINpNt2d);
    }

    public MotionPhotoMetadata(long j10, long j11, long j12, long j13, long j14) {
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
        this.gmzPK = j12;
        this.zYD7SXW6 = j13;
        this.xINpNt2d = j14;
    }

    public MotionPhotoMetadata(Parcel parcel) {
        this.njNibPNp = parcel.readLong();
        this.vo5p9AUA = parcel.readLong();
        this.gmzPK = parcel.readLong();
        this.zYD7SXW6 = parcel.readLong();
        this.xINpNt2d = parcel.readLong();
    }
}
