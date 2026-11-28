package p211gr;

import Ac.RFQ3AA8;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import ku.XbU7b;
import p497q7.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends RkdvoZ {
    public static final UvR31Td vo5p9AUA = new MY3jR(Bv3FS.class, 24);
    public final byte[] njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return Bv3FS.egsKh(bcXKTU.egsKh());
        }
    }

    public Bv3FS(String str) {
        this.njNibPNp = AXWzg4r.dUI84(str);
        try {
            ceTXybVl();
        } catch (ParseException e10) {
            throw new IllegalArgumentException("invalid date string: " + e10.getMessage());
        }
    }

    public static Bv3FS d3penA(AfGFIA afGFIA, boolean z10) {
        return (Bv3FS) vo5p9AUA.ivfTYNl(afGFIA, z10);
    }

    public static Bv3FS egsKh(byte[] bArr) {
        return new Bv3FS(bArr);
    }

    public static Bv3FS myMyVU(Object obj) {
        if (obj == null || (obj instanceof Bv3FS)) {
            return (Bv3FS) obj;
        }
        if (obj instanceof XbU7b) {
            RkdvoZ aSN1Primitive = ((XbU7b) obj).toASN1Primitive();
            if (aSN1Primitive instanceof Bv3FS) {
                return (Bv3FS) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (Bv3FS) vo5p9AUA.aXYSYCVY((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public boolean aNB31q() {
        return sVizei(10) && sVizei(11);
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return new FtRxP0tp(this.njNibPNp);
    }

    public Date ceTXybVl() {
        SimpleDateFormat simpleDateFormatNyeBEo;
        SimpleDateFormat simpleDateFormat;
        String strAXYSYCVY = AXWzg4r.aXYSYCVY(this.njNibPNp);
        if (strAXYSYCVY.endsWith("Z")) {
            if (ydGaB1bU()) {
                simpleDateFormatNyeBEo = new SimpleDateFormat("yyyyMMddHHmmss.SSS'Z'", IGWlX.aXYSYCVY);
            } else if (fIz14cTt()) {
                simpleDateFormatNyeBEo = new SimpleDateFormat("yyyyMMddHHmmss'Z'", IGWlX.aXYSYCVY);
            } else {
                simpleDateFormatNyeBEo = aNB31q() ? new SimpleDateFormat("yyyyMMddHHmm'Z'", IGWlX.aXYSYCVY) : new SimpleDateFormat("yyyyMMddHH'Z'", IGWlX.aXYSYCVY);
            }
            simpleDateFormatNyeBEo.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else if (strAXYSYCVY.indexOf(45) > 0 || strAXYSYCVY.indexOf(43) > 0) {
            strAXYSYCVY = sgXstV();
            simpleDateFormatNyeBEo = nyeBEo();
        } else {
            if (ydGaB1bU()) {
                simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSS");
            } else if (fIz14cTt()) {
                simpleDateFormat = new SimpleDateFormat(SFMiYa.TIME_FORMAT_MSGID);
            } else {
                simpleDateFormat = aNB31q() ? new SimpleDateFormat("yyyyMMddHHmm") : new SimpleDateFormat("yyyyMMddHH");
            }
            simpleDateFormatNyeBEo = simpleDateFormat;
            simpleDateFormatNyeBEo.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        }
        if (ydGaB1bU()) {
            strAXYSYCVY = hOK23P5(strAXYSYCVY);
        }
        return simpleDateFormatNyeBEo.parse(strAXYSYCVY);
    }

    @Override // p211gr.RkdvoZ
    public final boolean dUI84() {
        return false;
    }

    public boolean fIz14cTt() {
        return sVizei(12) && sVizei(13);
    }

    public final String fk0tr(int i10) {
        if (i10 >= 10) {
            return Integer.toString(i10);
        }
        return "0" + i10;
    }

    public final String hOK23P5(String str) {
        String str2;
        StringBuilder sb2;
        char cCharAt;
        String strSubstring = str.substring(14);
        int i10 = 1;
        while (i10 < strSubstring.length() && '0' <= (cCharAt = strSubstring.charAt(i10)) && cCharAt <= '9') {
            i10++;
        }
        int i11 = i10 - 1;
        if (i11 > 3) {
            str2 = strSubstring.substring(0, 4) + strSubstring.substring(i10);
            sb2 = new StringBuilder();
        } else if (i11 == 1) {
            str2 = strSubstring.substring(0, i10) + "00" + strSubstring.substring(i10);
            sb2 = new StringBuilder();
        } else {
            if (i11 != 2) {
                return str;
            }
            str2 = strSubstring.substring(0, i10) + "0" + strSubstring.substring(i10);
            sb2 = new StringBuilder();
        }
        sb2.append(str.substring(0, 14));
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 24, this.njNibPNp);
    }

    public final SimpleDateFormat nyeBEo() {
        SimpleDateFormat simpleDateFormat;
        if (ydGaB1bU()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss.SSSz");
        } else if (fIz14cTt()) {
            simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
        } else {
            simpleDateFormat = aNB31q() ? new SimpleDateFormat("yyyyMMddHHmmz") : new SimpleDateFormat("yyyyMMddHHz");
        }
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat;
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public final boolean sVizei(int i10) {
        byte b10;
        byte[] bArr = this.njNibPNp;
        return bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57;
    }

    public String sgXstV() {
        String strAXYSYCVY = AXWzg4r.aXYSYCVY(this.njNibPNp);
        if (strAXYSYCVY.charAt(strAXYSYCVY.length() - 1) == 'Z') {
            return strAXYSYCVY.substring(0, strAXYSYCVY.length() - 1) + "GMT+00:00";
        }
        int length = strAXYSYCVY.length();
        char cCharAt = strAXYSYCVY.charAt(length - 6);
        if ((cCharAt == '-' || cCharAt == '+') && strAXYSYCVY.indexOf("GMT") == length - 9) {
            return strAXYSYCVY;
        }
        int length2 = strAXYSYCVY.length();
        int i10 = length2 - 5;
        char cCharAt2 = strAXYSYCVY.charAt(i10);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strAXYSYCVY.substring(0, i10));
            sb2.append("GMT");
            int i11 = length2 - 2;
            sb2.append(strAXYSYCVY.substring(i10, i11));
            sb2.append(SFMiYa.COLON);
            sb2.append(strAXYSYCVY.substring(i11));
            return sb2.toString();
        }
        int length3 = strAXYSYCVY.length() - 3;
        char cCharAt3 = strAXYSYCVY.charAt(length3);
        if (cCharAt3 != '-' && cCharAt3 != '+') {
            return strAXYSYCVY + wtGiK9b(strAXYSYCVY);
        }
        return strAXYSYCVY.substring(0, length3) + "GMT" + strAXYSYCVY.substring(length3) + ":00";
    }

    public final String wtGiK9b(String str) {
        String str2;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str2 = RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        } else {
            str2 = XbU7b.ANY_NON_NULL_MARKER;
        }
        int i10 = rawOffset / 3600000;
        int i11 = (rawOffset - (3600000 * i10)) / 60000;
        try {
            if (timeZone.useDaylightTime()) {
                if (ydGaB1bU()) {
                    str = hOK23P5(str);
                }
                if (timeZone.inDaylightTime(nyeBEo().parse(str + "GMT" + str2 + fk0tr(i10) + SFMiYa.COLON + fk0tr(i11)))) {
                    i10 += str2.equals(XbU7b.ANY_NON_NULL_MARKER) ? 1 : -1;
                }
            }
        } catch (ParseException unused) {
        }
        return "GMT" + str2 + fk0tr(i10) + SFMiYa.COLON + fk0tr(i11);
    }

    public boolean ydGaB1bU() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.njNibPNp;
            if (i10 == bArr.length) {
                return false;
            }
            if (bArr[i10] == 46 && i10 == 14) {
                return true;
            }
            i10++;
        }
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof Bv3FS) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((Bv3FS) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public Bv3FS(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'", IGWlX.aXYSYCVY);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.njNibPNp = AXWzg4r.dUI84(simpleDateFormat.format(date));
    }

    public Bv3FS(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.njNibPNp = bArr;
        if (!sVizei(0) || !sVizei(1) || !sVizei(2) || !sVizei(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }
}
