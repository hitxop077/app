package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p497q7.SFMiYa;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new MY3jR();
    public final String fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final Uri vo5p9AUA;
    public final byte[] vskcqLTQ;
    public final byte[] xINpNt2d;
    public final List zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public DownloadRequest[] newArray(int i10) {
            return new DownloadRequest[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }
    }

    public DownloadRequest(Parcel parcel) {
        this.njNibPNp = (String) YcaGN.zPJpxWz(parcel.readString());
        this.vo5p9AUA = Uri.parse((String) YcaGN.zPJpxWz(parcel.readString()));
        this.gmzPK = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.zYD7SXW6 = Collections.unmodifiableList(arrayList);
        this.xINpNt2d = parcel.createByteArray();
        this.fdmP9GD = parcel.readString();
        this.vskcqLTQ = (byte[]) YcaGN.zPJpxWz(parcel.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.njNibPNp.equals(downloadRequest.njNibPNp) && this.vo5p9AUA.equals(downloadRequest.vo5p9AUA) && YcaGN.eLbhX59K(this.gmzPK, downloadRequest.gmzPK) && this.zYD7SXW6.equals(downloadRequest.zYD7SXW6) && Arrays.equals(this.xINpNt2d, downloadRequest.xINpNt2d) && YcaGN.eLbhX59K(this.fdmP9GD, downloadRequest.fdmP9GD) && Arrays.equals(this.vskcqLTQ, downloadRequest.vskcqLTQ);
    }

    public final int hashCode() {
        int iHashCode = ((this.njNibPNp.hashCode() * 961) + this.vo5p9AUA.hashCode()) * 31;
        String str = this.gmzPK;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.zYD7SXW6.hashCode()) * 31) + Arrays.hashCode(this.xINpNt2d)) * 31;
        String str2 = this.fdmP9GD;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.vskcqLTQ);
    }

    public String toString() {
        String str = this.gmzPK;
        String str2 = this.njNibPNp;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(SFMiYa.COLON);
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA.toString());
        parcel.writeString(this.gmzPK);
        parcel.writeInt(this.zYD7SXW6.size());
        for (int i11 = 0; i11 < this.zYD7SXW6.size(); i11++) {
            parcel.writeParcelable((Parcelable) this.zYD7SXW6.get(i11), 0);
        }
        parcel.writeByteArray(this.xINpNt2d);
        parcel.writeString(this.fdmP9GD);
        parcel.writeByteArray(this.vskcqLTQ);
    }
}
