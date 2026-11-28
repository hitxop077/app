package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.List;
import java.util.Map;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new MY3jR();
    public final int fdmP9GD;
    public final String gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public final boolean xINpNt2d;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int i10) {
            return new IcyHeaders[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }
    }

    public IcyHeaders(int i10, String str, String str2, String str3, boolean z10, int i11) {
        t3jmd7k.MY3jR.eszJ2B0a(i11 == -1 || i11 > 0);
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = z10;
        this.fdmP9GD = i11;
    }

    public static IcyHeaders eszJ2B0a(Map map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        boolean zEquals;
        int i11;
        List list = (List) map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str3 = (String) list.get(0);
            try {
                i11 = Integer.parseInt(str3) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        String strValueOf = String.valueOf(str3);
                        O5Z56VT6.rjljd6i("IcyHeaders", strValueOf.length() != 0 ? "Invalid bitrate: ".concat(strValueOf) : new String("Invalid bitrate: "));
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        String strValueOf2 = String.valueOf(str3);
                        O5Z56VT6.rjljd6i("IcyHeaders", strValueOf2.length() != 0 ? "Invalid bitrate header: ".concat(strValueOf2) : new String("Invalid bitrate header: "));
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = (String) list2.get(0);
            z10 = true;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str = (String) list3.get(0);
            z10 = true;
        } else {
            str = str4;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str2 = (String) list4.get(0);
            z10 = true;
        } else {
            str2 = str4;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        String strValueOf3 = String.valueOf(str5);
                        O5Z56VT6.rjljd6i("IcyHeaders", strValueOf3.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf3) : new String("Invalid metadata interval: "));
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        String strValueOf4 = String.valueOf(str5);
                        O5Z56VT6.rjljd6i("IcyHeaders", strValueOf4.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf4) : new String("Invalid metadata interval: "));
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        return z10 ? new IcyHeaders(i10, str4, str, str2, zEquals, i12) : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && IcyHeaders.class == obj.getClass()) {
            IcyHeaders icyHeaders = (IcyHeaders) obj;
            if (this.njNibPNp == icyHeaders.njNibPNp && YcaGN.eLbhX59K(this.vo5p9AUA, icyHeaders.vo5p9AUA) && YcaGN.eLbhX59K(this.gmzPK, icyHeaders.gmzPK) && YcaGN.eLbhX59K(this.zYD7SXW6, icyHeaders.zYD7SXW6) && this.xINpNt2d == icyHeaders.xINpNt2d && this.fdmP9GD == icyHeaders.fdmP9GD) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.njNibPNp) * 31;
        String str = this.vo5p9AUA;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.gmzPK;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.zYD7SXW6;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.xINpNt2d ? 1 : 0)) * 31) + this.fdmP9GD;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void nZaGFW(FOuNY.AAnYcst aAnYcst) {
        String str = this.gmzPK;
        if (str != null) {
            aAnYcst.gbFHS2(str);
        }
        String str2 = this.vo5p9AUA;
        if (str2 != null) {
            aAnYcst.kOOHmYh(str2);
        }
    }

    public String toString() {
        String str = this.gmzPK;
        String str2 = this.vo5p9AUA;
        int i10 = this.njNibPNp;
        int i11 = this.fdmP9GD;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 80 + String.valueOf(str2).length());
        sb2.append("IcyHeaders: name=\"");
        sb2.append(str);
        sb2.append("\", genre=\"");
        sb2.append(str2);
        sb2.append("\", bitrate=");
        sb2.append(i10);
        sb2.append(", metadataInterval=");
        sb2.append(i11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
        parcel.writeString(this.zYD7SXW6);
        YcaGN.pwNLHN6(parcel, this.xINpNt2d);
        parcel.writeInt(this.fdmP9GD);
    }

    public IcyHeaders(Parcel parcel) {
        this.njNibPNp = parcel.readInt();
        this.vo5p9AUA = parcel.readString();
        this.gmzPK = parcel.readString();
        this.zYD7SXW6 = parcel.readString();
        this.xINpNt2d = YcaGN.pv6OM(parcel);
        this.fdmP9GD = parcel.readInt();
    }
}
