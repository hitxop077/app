package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.O5Z56VT6;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new MY3jR();
    public final String gmzPK;
    public final SchemeData[] njNibPNp;
    public int vo5p9AUA;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i10) {
            return new DrmInitData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new MY3jR();
        public final String gmzPK;
        public int njNibPNp;
        public final UUID vo5p9AUA;
        public final byte[] xINpNt2d;
        public final String zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i10) {
                return new SchemeData[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean aXYSYCVY(UUID uuid) {
            return O5Z56VT6.eszJ2B0a.equals(this.vo5p9AUA) || uuid.equals(this.vo5p9AUA);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return YcaGN.eLbhX59K(this.gmzPK, schemeData.gmzPK) && YcaGN.eLbhX59K(this.zYD7SXW6, schemeData.zYD7SXW6) && YcaGN.eLbhX59K(this.vo5p9AUA, schemeData.vo5p9AUA) && Arrays.equals(this.xINpNt2d, schemeData.xINpNt2d);
        }

        public SchemeData eszJ2B0a(byte[] bArr) {
            return new SchemeData(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, bArr);
        }

        public int hashCode() {
            if (this.njNibPNp == 0) {
                int iHashCode = this.vo5p9AUA.hashCode() * 31;
                String str = this.gmzPK;
                this.njNibPNp = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.zYD7SXW6.hashCode()) * 31) + Arrays.hashCode(this.xINpNt2d);
            }
            return this.njNibPNp;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.vo5p9AUA.getMostSignificantBits());
            parcel.writeLong(this.vo5p9AUA.getLeastSignificantBits());
            parcel.writeString(this.gmzPK);
            parcel.writeString(this.zYD7SXW6);
            parcel.writeByteArray(this.xINpNt2d);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.vo5p9AUA = (UUID) t3jmd7k.MY3jR.ivfTYNl(uuid);
            this.gmzPK = str;
            this.zYD7SXW6 = (String) t3jmd7k.MY3jR.ivfTYNl(str2);
            this.xINpNt2d = bArr;
        }

        public SchemeData(Parcel parcel) {
            this.vo5p9AUA = new UUID(parcel.readLong(), parcel.readLong());
            this.gmzPK = parcel.readString();
            this.zYD7SXW6 = (String) YcaGN.zPJpxWz(parcel.readString());
            this.xINpNt2d = parcel.createByteArray();
        }
    }

    public DrmInitData(List list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData aXYSYCVY(String str) {
        return YcaGN.eLbhX59K(this.gmzPK, str) ? this : new DrmInitData(str, false, this.njNibPNp);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SchemeData eLbhX59K(int i10) {
        return this.njNibPNp[i10];
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (YcaGN.eLbhX59K(this.gmzPK, drmInitData.gmzPK) && Arrays.equals(this.njNibPNp, drmInitData.njNibPNp)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = O5Z56VT6.eszJ2B0a;
        if (uuid.equals(schemeData.vo5p9AUA)) {
            return uuid.equals(schemeData2.vo5p9AUA) ? 0 : 1;
        }
        return schemeData.vo5p9AUA.compareTo(schemeData2.vo5p9AUA);
    }

    public int hashCode() {
        if (this.vo5p9AUA == 0) {
            String str = this.gmzPK;
            this.vo5p9AUA = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.njNibPNp);
        }
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.gmzPK);
        parcel.writeTypedArray(this.njNibPNp, 0);
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this(null, schemeDataArr);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(String str, boolean z10, SchemeData... schemeDataArr) {
        this.gmzPK = str;
        schemeDataArr = z10 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.njNibPNp = schemeDataArr;
        this.zYD7SXW6 = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(Parcel parcel) {
        this.gmzPK = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) YcaGN.zPJpxWz((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.njNibPNp = schemeDataArr;
        this.zYD7SXW6 = schemeDataArr.length;
    }
}
