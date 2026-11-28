package p607tr;

import p211gr.AAnYcst;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.Bv3FS;
import p211gr.CWlPQz9u;
import p211gr.Ctz0A;
import p211gr.CuakH3s9;
import p211gr.DrXCNOo9;
import p211gr.ECK8f;
import p211gr.EY5bX;
import p211gr.FjjWA4N;
import p211gr.GU39Hcg;
import p211gr.Gyx10a;
import p211gr.I1KGSb0S;
import p211gr.IMpOqqn;
import p211gr.ItX6BnZf;
import p211gr.IvVqPzQ;
import p211gr.JQAVH;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.LNd998w;
import p211gr.MCUSO;
import p211gr.NUIvmoc;
import p211gr.PGzD6265;
import p211gr.QLaNltKD;
import p211gr.RkdvoZ;
import p211gr.SFMiYa;
import p211gr.UjGBKKw;
import p211gr.VI3TfJlk;
import p211gr.VVpVRy;
import p211gr.VX4rr;
import p211gr.YcaGN;
import p211gr.ZQB7k;
import wt.AXWzg4r;
import xt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static String aXYSYCVY(byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = i10; i12 != i10 + i11; i12++) {
            byte b10 = bArr[i12];
            if (b10 >= 32 && b10 <= 126) {
                stringBuffer.append((char) b10);
            }
        }
        return stringBuffer.toString();
    }

    public static String eLbhX59K(Object obj) {
        return zDWsfFRp(obj, false);
    }

    public static void eszJ2B0a(String str, boolean z10, RkdvoZ rkdvoZ, StringBuffer stringBuffer) {
        StringBuilder sb2;
        String str2;
        StringBuilder sb3;
        int length;
        String str3;
        String str4;
        String str5;
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        if (rkdvoZ instanceof Gyx10a) {
            stringBuffer.append(str);
            stringBuffer.append("NULL");
            stringBuffer.append(strZDWsfFRp);
            return;
        }
        int i10 = 0;
        if (rkdvoZ instanceof AliKj1I) {
            stringBuffer.append(str);
            if (rkdvoZ instanceof ZQB7k) {
                str5 = "BER Sequence";
            } else {
                str5 = rkdvoZ instanceof FjjWA4N ? "DER Sequence" : "Sequence";
            }
            stringBuffer.append(str5);
            stringBuffer.append(strZDWsfFRp);
            AliKj1I aliKj1I = (AliKj1I) rkdvoZ;
            String str6 = str + "    ";
            int size = aliKj1I.size();
            while (i10 < size) {
                eszJ2B0a(str6, z10, aliKj1I.ceTXybVl(i10).toASN1Primitive(), stringBuffer);
                i10++;
            }
            return;
        }
        if (rkdvoZ instanceof ItX6BnZf) {
            stringBuffer.append(str);
            if (rkdvoZ instanceof VX4rr) {
                str4 = "BER Set";
            } else {
                str4 = rkdvoZ instanceof Ctz0A ? "DER Set" : "Set";
            }
            stringBuffer.append(str4);
            stringBuffer.append(strZDWsfFRp);
            ItX6BnZf itX6BnZf = (ItX6BnZf) rkdvoZ;
            String str7 = str + "    ";
            int size2 = itX6BnZf.size();
            while (i10 < size2) {
                eszJ2B0a(str7, z10, itX6BnZf.egsKh(i10).toASN1Primitive(), stringBuffer);
                i10++;
            }
            return;
        }
        if (rkdvoZ instanceof AfGFIA) {
            stringBuffer.append(str);
            if (rkdvoZ instanceof DrXCNOo9) {
                str3 = "BER Tagged ";
            } else {
                str3 = rkdvoZ instanceof MCUSO ? "DER Tagged " : "Tagged ";
            }
            stringBuffer.append(str3);
            AfGFIA afGFIA = (AfGFIA) rkdvoZ;
            stringBuffer.append(QLaNltKD.oZ7qYn(afGFIA));
            if (!afGFIA.dhljW()) {
                stringBuffer.append(" IMPLICIT ");
            }
            stringBuffer.append(strZDWsfFRp);
            eszJ2B0a(str + "    ", z10, afGFIA.myMyVU().toASN1Primitive(), stringBuffer);
            return;
        }
        if (rkdvoZ instanceof Jg4Z0Io9) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) rkdvoZ;
            if (rkdvoZ instanceof ECK8f) {
                sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append("BER Constructed Octet String[");
                length = jg4Z0Io9.egsKh().length;
            } else {
                sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append("DER Octet String[");
                length = jg4Z0Io9.egsKh().length;
            }
            sb3.append(length);
            sb3.append("] ");
            stringBuffer.append(sb3.toString());
            if (z10) {
                stringBuffer.append(ivfTYNl(str, jg4Z0Io9.egsKh()));
                return;
            } else {
                stringBuffer.append(strZDWsfFRp);
                return;
            }
        }
        if (rkdvoZ instanceof JmXmcSi) {
            stringBuffer.append(str + "ObjectIdentifier(" + ((JmXmcSi) rkdvoZ).d3penA() + ")" + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof PGzD6265) {
            stringBuffer.append(str + "RelativeOID(" + ((PGzD6265) rkdvoZ).egsKh() + ")" + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof LNd998w) {
            stringBuffer.append(str + "Boolean(" + ((LNd998w) rkdvoZ).ceTXybVl() + ")" + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof VI3TfJlk) {
            stringBuffer.append(str + "Integer(" + ((VI3TfJlk) rkdvoZ).ceTXybVl() + ")" + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) rkdvoZ;
            byte[] bArrWtGiK9b = aAnYcst.wtGiK9b();
            int padBits = aAnYcst.getPadBits();
            if (aAnYcst instanceof CuakH3s9) {
                sb2 = new StringBuilder();
                sb2.append(str);
                str2 = "DER Bit String[";
            } else if (aAnYcst instanceof IvVqPzQ) {
                sb2 = new StringBuilder();
                sb2.append(str);
                str2 = "DL Bit String[";
            } else {
                sb2 = new StringBuilder();
                sb2.append(str);
                str2 = "BER Bit String[";
            }
            sb2.append(str2);
            sb2.append(bArrWtGiK9b.length);
            sb2.append(", ");
            sb2.append(padBits);
            sb2.append("] ");
            stringBuffer.append(sb2.toString());
            if (z10) {
                stringBuffer.append(ivfTYNl(str, bArrWtGiK9b));
                return;
            } else {
                stringBuffer.append(strZDWsfFRp);
                return;
            }
        }
        if (rkdvoZ instanceof SFMiYa) {
            stringBuffer.append(str + "IA5String(" + ((SFMiYa) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof UjGBKKw) {
            stringBuffer.append(str + "UTF8String(" + ((UjGBKKw) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof NUIvmoc) {
            stringBuffer.append(str + "NumericString(" + ((NUIvmoc) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof IMpOqqn) {
            stringBuffer.append(str + "PrintableString(" + ((IMpOqqn) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof CWlPQz9u) {
            stringBuffer.append(str + "VisibleString(" + ((CWlPQz9u) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof p211gr.MY3jR) {
            stringBuffer.append(str + "BMPString(" + ((p211gr.MY3jR) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof EY5bX) {
            stringBuffer.append(str + "T61String(" + ((EY5bX) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof VVpVRy) {
            stringBuffer.append(str + "GraphicString(" + ((VVpVRy) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof YcaGN) {
            stringBuffer.append(str + "VideotexString(" + ((YcaGN) rkdvoZ).getString() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof I1KGSb0S) {
            stringBuffer.append(str + "UTCTime(" + ((I1KGSb0S) rkdvoZ).egsKh() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof Bv3FS) {
            stringBuffer.append(str + "GeneralizedTime(" + ((Bv3FS) rkdvoZ).sgXstV() + ") " + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof GU39Hcg) {
            stringBuffer.append(str + "DER Enumerated(" + ((GU39Hcg) rkdvoZ).egsKh() + ")" + strZDWsfFRp);
            return;
        }
        if (rkdvoZ instanceof p211gr.AXWzg4r) {
            stringBuffer.append(str + "ObjectDescriptor(" + ((p211gr.AXWzg4r) rkdvoZ).wtGiK9b().getString() + ") " + strZDWsfFRp);
            return;
        }
        if (!(rkdvoZ instanceof JQAVH)) {
            stringBuffer.append(str + rkdvoZ.toString() + strZDWsfFRp);
            return;
        }
        JQAVH jqavh = (JQAVH) rkdvoZ;
        stringBuffer.append(str + "External " + strZDWsfFRp);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append("    ");
        String string = sb4.toString();
        if (jqavh.ceTXybVl() != null) {
            stringBuffer.append(string + "Direct Reference: " + jqavh.ceTXybVl().d3penA() + strZDWsfFRp);
        }
        if (jqavh.ydGaB1bU() != null) {
            stringBuffer.append(string + "Indirect Reference: " + jqavh.ydGaB1bU().toString() + strZDWsfFRp);
        }
        if (jqavh.egsKh() != null) {
            eszJ2B0a(string, z10, jqavh.egsKh(), stringBuffer);
        }
        stringBuffer.append(string + "Encoding: " + jqavh.d3penA() + strZDWsfFRp);
        eszJ2B0a(string, z10, jqavh.myMyVU(), stringBuffer);
    }

    public static String ivfTYNl(String str, byte[] bArr) {
        String strAXYSYCVY;
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = str + "    ";
        stringBuffer.append(strZDWsfFRp);
        for (int i10 = 0; i10 < bArr.length; i10 += 32) {
            int length = bArr.length - i10;
            stringBuffer.append(str2);
            if (length > 32) {
                stringBuffer.append(AXWzg4r.aXYSYCVY(XbU7b.ivfTYNl(bArr, i10, 32)));
                stringBuffer.append("    ");
                strAXYSYCVY = aXYSYCVY(bArr, i10, 32);
            } else {
                stringBuffer.append(AXWzg4r.aXYSYCVY(XbU7b.ivfTYNl(bArr, i10, bArr.length - i10)));
                for (int length2 = bArr.length - i10; length2 != 32; length2++) {
                    stringBuffer.append("  ");
                }
                stringBuffer.append("    ");
                strAXYSYCVY = aXYSYCVY(bArr, i10, bArr.length - i10);
            }
            stringBuffer.append(strAXYSYCVY);
            stringBuffer.append(strZDWsfFRp);
        }
        return stringBuffer.toString();
    }

    public static String zDWsfFRp(Object obj, boolean z10) {
        RkdvoZ aSN1Primitive;
        if (obj instanceof RkdvoZ) {
            aSN1Primitive = (RkdvoZ) obj;
        } else {
            if (!(obj instanceof p211gr.XbU7b)) {
                return "unknown object type " + obj.toString();
            }
            aSN1Primitive = ((p211gr.XbU7b) obj).toASN1Primitive();
        }
        StringBuffer stringBuffer = new StringBuffer();
        eszJ2B0a("", z10, aSN1Primitive, stringBuffer);
        return stringBuffer.toString();
    }
}
