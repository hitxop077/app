package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import p346l8.IjfY.LwAUqfUpxBRxY;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EventMessage implements Metadata.Entry {
    public int fdmP9GD;
    public final long gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final byte[] xINpNt2d;
    public final long zYD7SXW6;
    public static final LzHtV vskcqLTQ = new LzHtV.AAnYcst().pXVfQS("application/id3").gA0EO();
    public static final LzHtV pz7TsV = new LzHtV.AAnYcst().pXVfQS("application/x-scte35").gA0EO();
    public static final Parcelable.Creator<EventMessage> CREATOR = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i10) {
            return new EventMessage[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }
    }

    public EventMessage(String str, String str2, long j10, long j11, byte[] bArr) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = j10;
        this.zYD7SXW6 = j11;
        this.xINpNt2d = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EventMessage.class == obj.getClass()) {
            EventMessage eventMessage = (EventMessage) obj;
            if (this.gmzPK == eventMessage.gmzPK && this.zYD7SXW6 == eventMessage.zYD7SXW6 && YcaGN.eLbhX59K(this.njNibPNp, eventMessage.njNibPNp) && YcaGN.eLbhX59K(this.vo5p9AUA, eventMessage.vo5p9AUA) && Arrays.equals(this.xINpNt2d, eventMessage.xINpNt2d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.fdmP9GD == 0) {
            String str = this.njNibPNp;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.vo5p9AUA;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.gmzPK;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.zYD7SXW6;
            this.fdmP9GD = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.xINpNt2d);
        }
        return this.fdmP9GD;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public LzHtV jAMNa31d() {
        String str = this.njNibPNp;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return pz7TsV;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return vskcqLTQ;
            default:
                return null;
        }
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public byte[] k3b39g5() {
        if (jAMNa31d() != null) {
            return this.xINpNt2d;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeLong(this.gmzPK);
        parcel.writeLong(this.zYD7SXW6);
        parcel.writeByteArray(this.xINpNt2d);
    }

    public String toString() {
        String str = this.njNibPNp;
        long j10 = this.zYD7SXW6;
        long j11 = this.gmzPK;
        String str2 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(str2).length());
        sb2.append("EMSG: scheme=");
        sb2.append(str);
        sb2.append(", id=");
        sb2.append(j10);
        sb2.append(", durationMs=");
        sb2.append(j11);
        sb2.append(LwAUqfUpxBRxY.rUMsqSkHjQbbnjd);
        sb2.append(str2);
        return sb2.toString();
    }

    public EventMessage(Parcel parcel) {
        this.njNibPNp = (String) YcaGN.zPJpxWz(parcel.readString());
        this.vo5p9AUA = (String) YcaGN.zPJpxWz(parcel.readString());
        this.gmzPK = parcel.readLong();
        this.zYD7SXW6 = parcel.readLong();
        this.xINpNt2d = (byte[]) YcaGN.zPJpxWz(parcel.createByteArray());
    }
}
