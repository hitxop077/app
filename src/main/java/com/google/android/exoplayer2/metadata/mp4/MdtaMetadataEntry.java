package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new MY3jR();
    public final int gmzPK;
    public final String njNibPNp;
    public final byte[] vo5p9AUA;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int i10) {
            return new MdtaMetadataEntry[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel, null);
        }
    }

    public /* synthetic */ MdtaMetadataEntry(Parcel parcel, MY3jR mY3jR) {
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
        if (obj != null && MdtaMetadataEntry.class == obj.getClass()) {
            MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
            if (this.njNibPNp.equals(mdtaMetadataEntry.njNibPNp) && Arrays.equals(this.vo5p9AUA, mdtaMetadataEntry.vo5p9AUA) && this.gmzPK == mdtaMetadataEntry.gmzPK && this.zYD7SXW6 == mdtaMetadataEntry.zYD7SXW6) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.njNibPNp.hashCode()) * 31) + Arrays.hashCode(this.vo5p9AUA)) * 31) + this.gmzPK) * 31) + this.zYD7SXW6;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.njNibPNp);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeByteArray(this.vo5p9AUA);
        parcel.writeInt(this.gmzPK);
        parcel.writeInt(this.zYD7SXW6);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i10, int i11) {
        this.njNibPNp = str;
        this.vo5p9AUA = bArr;
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
    }

    public MdtaMetadataEntry(Parcel parcel) {
        this.njNibPNp = (String) YcaGN.zPJpxWz(parcel.readString());
        this.vo5p9AUA = (byte[]) YcaGN.zPJpxWz(parcel.createByteArray());
        this.gmzPK = parcel.readInt();
        this.zYD7SXW6 = parcel.readInt();
    }
}
