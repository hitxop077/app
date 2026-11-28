package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new MY3jR();
    public final String gmzPK;
    public final String vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public InternalFrame[] newArray(int i10) {
            return new InternalFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && InternalFrame.class == obj.getClass()) {
            InternalFrame internalFrame = (InternalFrame) obj;
            if (YcaGN.eLbhX59K(this.gmzPK, internalFrame.gmzPK) && YcaGN.eLbhX59K(this.vo5p9AUA, internalFrame.vo5p9AUA) && YcaGN.eLbhX59K(this.zYD7SXW6, internalFrame.zYD7SXW6)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.vo5p9AUA;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.gmzPK;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.zYD7SXW6;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.njNibPNp;
        String str2 = this.vo5p9AUA;
        String str3 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": domain=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.zYD7SXW6);
    }

    public InternalFrame(Parcel parcel) {
        super("----");
        this.vo5p9AUA = (String) YcaGN.zPJpxWz(parcel.readString());
        this.gmzPK = (String) YcaGN.zPJpxWz(parcel.readString());
        this.zYD7SXW6 = (String) YcaGN.zPJpxWz(parcel.readString());
    }
}
