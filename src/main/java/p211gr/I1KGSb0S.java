package p211gr;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import p497q7.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class I1KGSb0S extends RkdvoZ {
    public static final UvR31Td vo5p9AUA = new MY3jR(I1KGSb0S.class, 23);
    public final byte[] njNibPNp;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return I1KGSb0S.nyeBEo(bcXKTU.egsKh());
        }
    }

    public I1KGSb0S(byte[] bArr) {
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.njNibPNp = bArr;
        if (!ceTXybVl(0) || !ceTXybVl(1)) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    private boolean ceTXybVl(int i10) {
        byte b10;
        byte[] bArr = this.njNibPNp;
        return bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57;
    }

    public static I1KGSb0S nyeBEo(byte[] bArr) {
        return new I1KGSb0S(bArr);
    }

    @Override // p211gr.RkdvoZ
    public final boolean dUI84() {
        return false;
    }

    public String egsKh() {
        StringBuilder sb2;
        String strSubstring;
        String strAXYSYCVY = AXWzg4r.aXYSYCVY(this.njNibPNp);
        if (strAXYSYCVY.indexOf(45) >= 0 || strAXYSYCVY.indexOf(43) >= 0) {
            int iIndexOf = strAXYSYCVY.indexOf(45);
            if (iIndexOf < 0) {
                iIndexOf = strAXYSYCVY.indexOf(43);
            }
            if (iIndexOf == strAXYSYCVY.length() - 3) {
                strAXYSYCVY = strAXYSYCVY + "00";
            }
            if (iIndexOf == 10) {
                sb2 = new StringBuilder();
                sb2.append(strAXYSYCVY.substring(0, 10));
                sb2.append("00GMT");
                sb2.append(strAXYSYCVY.substring(10, 13));
                sb2.append(SFMiYa.COLON);
                strSubstring = strAXYSYCVY.substring(13, 15);
            } else {
                sb2 = new StringBuilder();
                sb2.append(strAXYSYCVY.substring(0, 12));
                sb2.append("GMT");
                sb2.append(strAXYSYCVY.substring(12, 15));
                sb2.append(SFMiYa.COLON);
                strSubstring = strAXYSYCVY.substring(15, 17);
            }
        } else if (strAXYSYCVY.length() == 11) {
            sb2 = new StringBuilder();
            sb2.append(strAXYSYCVY.substring(0, 10));
            strSubstring = "00GMT+00:00";
        } else {
            sb2 = new StringBuilder();
            sb2.append(strAXYSYCVY.substring(0, 12));
            strSubstring = "GMT+00:00";
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public String fk0tr() {
        StringBuilder sb2;
        String str;
        String strEgsKh = egsKh();
        if (strEgsKh.charAt(0) < '5') {
            sb2 = new StringBuilder();
            str = SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL;
        } else {
            sb2 = new StringBuilder();
            str = "19";
        }
        sb2.append(str);
        sb2.append(strEgsKh);
        return sb2.toString();
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 23, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public String toString() {
        return AXWzg4r.aXYSYCVY(this.njNibPNp);
    }

    public Date wtGiK9b() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz", IGWlX.aXYSYCVY);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat.parse(fk0tr());
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof I1KGSb0S) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((I1KGSb0S) rkdvoZ).njNibPNp);
        }
        return false;
    }
}
