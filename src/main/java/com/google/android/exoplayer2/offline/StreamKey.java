package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new MY3jR();
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i10) {
            return new StreamKey[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }
    }

    public StreamKey(Parcel parcel) {
        this.njNibPNp = parcel.readInt();
        this.vo5p9AUA = parcel.readInt();
        int i10 = parcel.readInt();
        this.gmzPK = i10;
        this.zYD7SXW6 = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.njNibPNp == streamKey.njNibPNp && this.vo5p9AUA == streamKey.vo5p9AUA && this.gmzPK == streamKey.gmzPK) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i10 = this.njNibPNp - streamKey.njNibPNp;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.vo5p9AUA - streamKey.vo5p9AUA;
        return i11 == 0 ? this.gmzPK - streamKey.gmzPK : i11;
    }

    public int hashCode() {
        return (((this.njNibPNp * 31) + this.vo5p9AUA) * 31) + this.gmzPK;
    }

    public String toString() {
        int i10 = this.njNibPNp;
        int i11 = this.vo5p9AUA;
        int i12 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append(i10);
        sb2.append(".");
        sb2.append(i11);
        sb2.append(".");
        sb2.append(i12);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp);
        parcel.writeInt(this.vo5p9AUA);
        parcel.writeInt(this.gmzPK);
    }
}
