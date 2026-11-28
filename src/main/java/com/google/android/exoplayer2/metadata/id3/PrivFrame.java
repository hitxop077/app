package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new MY3jR();
    public final byte[] gmzPK;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public PrivFrame[] newArray(int i10) {
            return new PrivFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }
    }

    public PrivFrame(String str, byte[] bArr) {
        super("PRIV");
        this.vo5p9AUA = str;
        this.gmzPK = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PrivFrame.class == obj.getClass()) {
            PrivFrame privFrame = (PrivFrame) obj;
            if (YcaGN.eLbhX59K(this.vo5p9AUA, privFrame.vo5p9AUA) && Arrays.equals(this.gmzPK, privFrame.gmzPK)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.vo5p9AUA;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.gmzPK);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.njNibPNp;
        String str2 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(": owner=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.vo5p9AUA);
        parcel.writeByteArray(this.gmzPK);
    }

    public PrivFrame(Parcel parcel) {
        super("PRIV");
        this.vo5p9AUA = (String) YcaGN.zPJpxWz(parcel.readString());
        this.gmzPK = (byte[]) YcaGN.zPJpxWz(parcel.createByteArray());
    }
}
