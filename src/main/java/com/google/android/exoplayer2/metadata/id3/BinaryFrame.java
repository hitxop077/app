package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new MY3jR();
    public final byte[] vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public BinaryFrame[] newArray(int i10) {
            return new BinaryFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }
    }

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.vo5p9AUA = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BinaryFrame.class == obj.getClass()) {
            BinaryFrame binaryFrame = (BinaryFrame) obj;
            if (this.njNibPNp.equals(binaryFrame.njNibPNp) && Arrays.equals(this.vo5p9AUA, binaryFrame.vo5p9AUA)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.njNibPNp.hashCode()) * 31) + Arrays.hashCode(this.vo5p9AUA);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeByteArray(this.vo5p9AUA);
    }

    public BinaryFrame(Parcel parcel) {
        super((String) YcaGN.zPJpxWz(parcel.readString()));
        this.vo5p9AUA = (byte[]) YcaGN.zPJpxWz(parcel.createByteArray());
    }
}
