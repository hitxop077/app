package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.base.N1vNRFSd;
import java.util.Arrays;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new MY3jR();
    public final int fdmP9GD;
    public final String gmzPK;
    public final int njNibPNp;
    public final byte[] pz7TsV;
    public final String vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i10) {
            return new PictureFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }
    }

    public PictureFrame(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = i12;
        this.fdmP9GD = i13;
        this.vskcqLTQ = i14;
        this.pz7TsV = bArr;
    }

    public static PictureFrame eszJ2B0a(ZKBAd zKBAd) {
        int iUYRSwDm = zKBAd.uYRSwDm();
        String strNyeBEo = zKBAd.nyeBEo(zKBAd.uYRSwDm(), N1vNRFSd.eszJ2B0a);
        String strETQUrp = zKBAd.eTQUrp(zKBAd.uYRSwDm());
        int iUYRSwDm2 = zKBAd.uYRSwDm();
        int iUYRSwDm3 = zKBAd.uYRSwDm();
        int iUYRSwDm4 = zKBAd.uYRSwDm();
        int iUYRSwDm5 = zKBAd.uYRSwDm();
        int iUYRSwDm6 = zKBAd.uYRSwDm();
        byte[] bArr = new byte[iUYRSwDm6];
        zKBAd.zPJpxWz(bArr, 0, iUYRSwDm6);
        return new PictureFrame(iUYRSwDm, strNyeBEo, strETQUrp, iUYRSwDm2, iUYRSwDm3, iUYRSwDm4, iUYRSwDm5, bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PictureFrame.class == obj.getClass()) {
            PictureFrame pictureFrame = (PictureFrame) obj;
            if (this.njNibPNp == pictureFrame.njNibPNp && this.vo5p9AUA.equals(pictureFrame.vo5p9AUA) && this.gmzPK.equals(pictureFrame.gmzPK) && this.zYD7SXW6 == pictureFrame.zYD7SXW6 && this.xINpNt2d == pictureFrame.xINpNt2d && this.fdmP9GD == pictureFrame.fdmP9GD && this.vskcqLTQ == pictureFrame.vskcqLTQ && Arrays.equals(this.pz7TsV, pictureFrame.pz7TsV)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.njNibPNp) * 31) + this.vo5p9AUA.hashCode()) * 31) + this.gmzPK.hashCode()) * 31) + this.zYD7SXW6) * 31) + this.xINpNt2d) * 31) + this.fdmP9GD) * 31) + this.vskcqLTQ) * 31) + Arrays.hashCode(this.pz7TsV);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void nZaGFW(FOuNY.AAnYcst aAnYcst) {
        aAnYcst.egsKh(this.pz7TsV, this.njNibPNp);
    }

    public String toString() {
        String str = this.vo5p9AUA;
        String str2 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(str2).length());
        sb2.append("Picture: mimeType=");
        sb2.append(str);
        sb2.append(", description=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
        parcel.writeInt(this.zYD7SXW6);
        parcel.writeInt(this.xINpNt2d);
        parcel.writeInt(this.fdmP9GD);
        parcel.writeInt(this.vskcqLTQ);
        parcel.writeByteArray(this.pz7TsV);
    }

    public PictureFrame(Parcel parcel) {
        this.njNibPNp = parcel.readInt();
        this.vo5p9AUA = (String) YcaGN.zPJpxWz(parcel.readString());
        this.gmzPK = (String) YcaGN.zPJpxWz(parcel.readString());
        this.zYD7SXW6 = parcel.readInt();
        this.xINpNt2d = parcel.readInt();
        this.fdmP9GD = parcel.readInt();
        this.vskcqLTQ = parcel.readInt();
        this.pz7TsV = (byte[]) YcaGN.zPJpxWz(parcel.createByteArray());
    }
}
