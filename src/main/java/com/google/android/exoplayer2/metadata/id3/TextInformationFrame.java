package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.FOuNY;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.utils.SFConstants;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new MY3jR();
    public final String gmzPK;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int i10) {
            return new TextInformationFrame[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }
    }

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
    }

    public static List eszJ2B0a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TextInformationFrame.class == obj.getClass()) {
            TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
            if (YcaGN.eLbhX59K(this.njNibPNp, textInformationFrame.njNibPNp) && YcaGN.eLbhX59K(this.vo5p9AUA, textInformationFrame.vo5p9AUA) && YcaGN.eLbhX59K(this.gmzPK, textInformationFrame.gmzPK)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.njNibPNp.hashCode()) * 31;
        String str = this.vo5p9AUA;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.gmzPK;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void nZaGFW(FOuNY.AAnYcst aAnYcst) {
        String str = this.njNibPNp;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = 11;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 12;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 13;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 14;
                }
                break;
            case 2571565:
                if (str.equals(SFConstants.TEXT_FORMAT)) {
                    b10 = 15;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 16;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 17;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 18;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 19;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 20;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 21;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    aAnYcst.sgXstV(this.gmzPK);
                    break;
                case 1:
                case 11:
                    aAnYcst.m7KrVcu(this.gmzPK);
                    break;
                case 2:
                case 12:
                    aAnYcst.dhljW(Integer.valueOf(Integer.parseInt(this.gmzPK.substring(2, 4)))).htsFy(Integer.valueOf(Integer.parseInt(this.gmzPK.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    aAnYcst.ydGaB1bU(this.gmzPK);
                    break;
                case 4:
                case 18:
                    aAnYcst.myMyVU(this.gmzPK);
                    break;
                case 5:
                case 19:
                    aAnYcst.rrOpSI(this.gmzPK);
                    break;
                case 6:
                case 20:
                    String[] strArrOG3PNj = YcaGN.oG3PNj(this.gmzPK, "/");
                    aAnYcst.ajI4U(Integer.valueOf(Integer.parseInt(strArrOG3PNj[0]))).e13FQ6(strArrOG3PNj.length > 1 ? Integer.valueOf(Integer.parseInt(strArrOG3PNj[1])) : null);
                    break;
                case 7:
                case 16:
                    aAnYcst.cn2fu(this.gmzPK);
                    break;
                case 8:
                case 15:
                    aAnYcst.iQPti(this.gmzPK);
                    break;
                case 9:
                case 21:
                    aAnYcst.pXVfQS(Integer.valueOf(Integer.parseInt(this.gmzPK)));
                    break;
                case 13:
                    List listEszJ2B0a = eszJ2B0a(this.gmzPK);
                    int size = listEszJ2B0a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                aAnYcst.htsFy((Integer) listEszJ2B0a.get(2));
                            }
                        }
                        aAnYcst.dhljW((Integer) listEszJ2B0a.get(1));
                    }
                    aAnYcst.pXVfQS((Integer) listEszJ2B0a.get(0));
                    break;
                case 14:
                    List listEszJ2B0a2 = eszJ2B0a(this.gmzPK);
                    int size2 = listEszJ2B0a2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                aAnYcst.baBvqf((Integer) listEszJ2B0a2.get(2));
                            }
                        }
                        aAnYcst.zlPyDfl((Integer) listEszJ2B0a2.get(1));
                    }
                    aAnYcst.oFBLnx7((Integer) listEszJ2B0a2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        String str = this.njNibPNp;
        String str2 = this.vo5p9AUA;
        String str3 = this.gmzPK;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append(": description=");
        sb2.append(str2);
        sb2.append(": value=");
        sb2.append(str3);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
    }

    public TextInformationFrame(Parcel parcel) {
        super((String) YcaGN.zPJpxWz(parcel.readString()));
        this.vo5p9AUA = parcel.readString();
        this.gmzPK = (String) YcaGN.zPJpxWz(parcel.readString());
    }
}
