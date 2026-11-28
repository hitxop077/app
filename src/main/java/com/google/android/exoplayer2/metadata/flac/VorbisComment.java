package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.metadata.Metadata;
import p497q7.SFMiYa;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new MY3jR();
    public final String njNibPNp;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int i10) {
            return new VorbisComment[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }
    }

    public VorbisComment(String str, String str2) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.njNibPNp.equals(vorbisComment.njNibPNp) && this.vo5p9AUA.equals(vorbisComment.vo5p9AUA)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.njNibPNp.hashCode()) * 31) + this.vo5p9AUA.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void nZaGFW(FOuNY.AAnYcst aAnYcst) {
        String str = this.njNibPNp;
        str.getClass();
        switch (str) {
            case "ALBUM":
                aAnYcst.sgXstV(this.vo5p9AUA);
                break;
            case "TITLE":
                aAnYcst.cn2fu(this.vo5p9AUA);
                break;
            case "DESCRIPTION":
                aAnYcst.hOK23P5(this.vo5p9AUA);
                break;
            case "ALBUMARTIST":
                aAnYcst.myMyVU(this.vo5p9AUA);
                break;
            case "ARTIST":
                aAnYcst.ydGaB1bU(this.vo5p9AUA);
                break;
        }
    }

    public String toString() {
        String str = this.njNibPNp;
        String str2 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
        sb2.append("VC: ");
        sb2.append(str);
        sb2.append(SFMiYa.EQUAL_TO);
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
    }

    public VorbisComment(Parcel parcel) {
        this.njNibPNp = (String) YcaGN.zPJpxWz(parcel.readString());
        this.vo5p9AUA = (String) YcaGN.zPJpxWz(parcel.readString());
    }
}
