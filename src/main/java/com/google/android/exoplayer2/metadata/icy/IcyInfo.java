package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new MY3jR();
    public final String gmzPK;
    public final byte[] njNibPNp;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int i10) {
            return new IcyInfo[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.njNibPNp = bArr;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.njNibPNp, ((IcyInfo) obj).njNibPNp);
    }

    public int hashCode() {
        return Arrays.hashCode(this.njNibPNp);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void nZaGFW(FOuNY.AAnYcst aAnYcst) {
        String str = this.vo5p9AUA;
        if (str != null) {
            aAnYcst.cn2fu(str);
        }
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.vo5p9AUA, this.gmzPK, Integer.valueOf(this.njNibPNp.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByteArray(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
    }

    public IcyInfo(Parcel parcel) {
        this.njNibPNp = (byte[]) t3jmd7k.MY3jR.ivfTYNl(parcel.createByteArray());
        this.vo5p9AUA = parcel.readString();
        this.gmzPK = parcel.readString();
    }
}
