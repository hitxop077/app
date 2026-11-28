package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new MY3jR();
    public final Id3Frame[] fdmP9GD;
    public final boolean gmzPK;
    public final String vo5p9AUA;
    public final String[] xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int i10) {
            return new ChapterTocFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }
    }

    public ChapterTocFrame(String str, boolean z10, boolean z11, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.vo5p9AUA = str;
        this.gmzPK = z10;
        this.zYD7SXW6 = z11;
        this.xINpNt2d = strArr;
        this.fdmP9GD = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterTocFrame.class == obj.getClass()) {
            ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
            if (this.gmzPK == chapterTocFrame.gmzPK && this.zYD7SXW6 == chapterTocFrame.zYD7SXW6 && YcaGN.eLbhX59K(this.vo5p9AUA, chapterTocFrame.vo5p9AUA) && Arrays.equals(this.xINpNt2d, chapterTocFrame.xINpNt2d) && Arrays.equals(this.fdmP9GD, chapterTocFrame.fdmP9GD)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((527 + (this.gmzPK ? 1 : 0)) * 31) + (this.zYD7SXW6 ? 1 : 0)) * 31;
        String str = this.vo5p9AUA;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.vo5p9AUA);
        parcel.writeByte(this.gmzPK ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.zYD7SXW6 ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.xINpNt2d);
        parcel.writeInt(this.fdmP9GD.length);
        for (Id3Frame id3Frame : this.fdmP9GD) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.vo5p9AUA = (String) YcaGN.zPJpxWz(parcel.readString());
        this.gmzPK = parcel.readByte() != 0;
        this.zYD7SXW6 = parcel.readByte() != 0;
        this.xINpNt2d = (String[]) YcaGN.zPJpxWz(parcel.createStringArray());
        int i10 = parcel.readInt();
        this.fdmP9GD = new Id3Frame[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.fdmP9GD[i11] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
