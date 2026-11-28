package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new MY3jR();
    public final long fdmP9GD;
    public final int gmzPK;
    public final String vo5p9AUA;
    public final Id3Frame[] vskcqLTQ;
    public final long xINpNt2d;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int i10) {
            return new ChapterFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }
    }

    public ChapterFrame(String str, int i10, int i11, long j10, long j11, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.vo5p9AUA = str;
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = j10;
        this.fdmP9GD = j11;
        this.vskcqLTQ = id3FrameArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterFrame.class == obj.getClass()) {
            ChapterFrame chapterFrame = (ChapterFrame) obj;
            if (this.gmzPK == chapterFrame.gmzPK && this.zYD7SXW6 == chapterFrame.zYD7SXW6 && this.xINpNt2d == chapterFrame.xINpNt2d && this.fdmP9GD == chapterFrame.fdmP9GD && YcaGN.eLbhX59K(this.vo5p9AUA, chapterFrame.vo5p9AUA) && Arrays.equals(this.vskcqLTQ, chapterFrame.vskcqLTQ)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((((((527 + this.gmzPK) * 31) + this.zYD7SXW6) * 31) + ((int) this.xINpNt2d)) * 31) + ((int) this.fdmP9GD)) * 31;
        String str = this.vo5p9AUA;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.vo5p9AUA);
        parcel.writeInt(this.gmzPK);
        parcel.writeInt(this.zYD7SXW6);
        parcel.writeLong(this.xINpNt2d);
        parcel.writeLong(this.fdmP9GD);
        parcel.writeInt(this.vskcqLTQ.length);
        for (Id3Frame id3Frame : this.vskcqLTQ) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.vo5p9AUA = (String) YcaGN.zPJpxWz(parcel.readString());
        this.gmzPK = parcel.readInt();
        this.zYD7SXW6 = parcel.readInt();
        this.xINpNt2d = parcel.readLong();
        this.fdmP9GD = parcel.readLong();
        int i10 = parcel.readInt();
        this.vskcqLTQ = new Id3Frame[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.vskcqLTQ[i11] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
