package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new MY3jR();
    public final int[] fdmP9GD;
    public final int gmzPK;
    public final int vo5p9AUA;
    public final int[] xINpNt2d;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int i10) {
            return new MlltFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }
    }

    public MlltFrame(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = i12;
        this.xINpNt2d = iArr;
        this.fdmP9GD = iArr2;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MlltFrame.class == obj.getClass()) {
            MlltFrame mlltFrame = (MlltFrame) obj;
            if (this.vo5p9AUA == mlltFrame.vo5p9AUA && this.gmzPK == mlltFrame.gmzPK && this.zYD7SXW6 == mlltFrame.zYD7SXW6 && Arrays.equals(this.xINpNt2d, mlltFrame.xINpNt2d) && Arrays.equals(this.fdmP9GD, mlltFrame.fdmP9GD)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.vo5p9AUA) * 31) + this.gmzPK) * 31) + this.zYD7SXW6) * 31) + Arrays.hashCode(this.xINpNt2d)) * 31) + Arrays.hashCode(this.fdmP9GD);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.vo5p9AUA);
        parcel.writeInt(this.gmzPK);
        parcel.writeInt(this.zYD7SXW6);
        parcel.writeIntArray(this.xINpNt2d);
        parcel.writeIntArray(this.fdmP9GD);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.vo5p9AUA = parcel.readInt();
        this.gmzPK = parcel.readInt();
        this.zYD7SXW6 = parcel.readInt();
        this.xINpNt2d = (int[]) YcaGN.zPJpxWz(parcel.createIntArray());
        this.fdmP9GD = (int[]) YcaGN.zPJpxWz(parcel.createIntArray());
    }
}
