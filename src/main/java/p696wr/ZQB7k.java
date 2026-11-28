package p696wr;

import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import kotlin.UByte;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p184g0.JD.AKXHYEfN;
import p211gr.AliKj1I;
import p211gr.Ctz0A;
import p211gr.FjjWA4N;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.QChIE25g;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p211gr.ZKBAd;
import p486pr.SFMiYa;
import p637ur.RFQ3AA8;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class ZQB7k extends O5Z56VT6 {
    public static final JmXmcSi aunfN;
    public static final JmXmcSi bBHqyf;
    public static final JmXmcSi c7YX1WU9;
    public static final JmXmcSi cOkM2;
    public static final JmXmcSi ca3iT;
    public static final JmXmcSi dNE3s;
    public static final Hashtable dUMDR3;
    public static final JmXmcSi egwiL;
    public static final JmXmcSi gWHlGdCk;
    public static final JmXmcSi gzG2nSGx;
    public static final JmXmcSi hPPIn;
    public static final JmXmcSi i2VlO;
    public static final JmXmcSi iAc5tE;
    public static final JmXmcSi iKLSkMU1;
    public static final Hashtable jG3Kcwxd;
    public static final JmXmcSi jac3rpKK;
    public static final JmXmcSi jjhZYMmG;
    public static final JmXmcSi kEFka3;
    public static final JmXmcSi kTQyJgB;
    public static final JmXmcSi lw3QOa;
    public static final JmXmcSi lxTJQA;
    public static final JmXmcSi mmRtg;
    public static final JmXmcSi nhkrxQ;
    public static final Boolean pLwVUFgf;
    public static boolean pl7gz;
    public static final JmXmcSi pz7TsV;
    public static final Hashtable qIFPdAS;
    public static final JmXmcSi qLTwSRg;
    public static final JmXmcSi qfNLGfG;
    public static final Hashtable rIHX3;
    public static final JmXmcSi rNBr2J6;
    public static final Hashtable rVVCuD;
    public static final JmXmcSi sRtu3PUY;
    public static final JmXmcSi tEbMphw;
    public static final JmXmcSi tsE7SX;
    public static final JmXmcSi unpHX;
    public static final Hashtable utI2b6;
    public static final JmXmcSi vskcqLTQ;
    public static final JmXmcSi vzUOf;
    public static final Boolean x7Pg0Y;
    public static final JmXmcSi xDFeab8G;
    public static final JmXmcSi xnFvJEz;
    public static final JmXmcSi ytgMq;
    public static final JmXmcSi zigsCJW;
    public int fdmP9GD;
    public boolean xINpNt2d;
    public AliKj1I zYD7SXW6;
    public Vector njNibPNp = new Vector();
    public Vector vo5p9AUA = new Vector();
    public Vector gmzPK = new Vector();

    public ZQB7k(AliKj1I aliKj1I) {
        Vector vector;
        this.zYD7SXW6 = aliKj1I;
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            ItX6BnZf itX6BnZfFk0tr = ItX6BnZf.fk0tr(((XbU7b) enumerationD3penA.nextElement()).toASN1Primitive());
            int i10 = 0;
            while (i10 < itX6BnZfFk0tr.size()) {
                AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(itX6BnZfFk0tr.egsKh(i10).toASN1Primitive());
                if (aliKj1IEgsKh.size() != 2) {
                    throw new IllegalArgumentException("badly sized pair");
                }
                this.njNibPNp.addElement(JmXmcSi.sgXstV(aliKj1IEgsKh.ceTXybVl(0)));
                XbU7b xbU7bCeTXybVl = aliKj1IEgsKh.ceTXybVl(1);
                if (!(xbU7bCeTXybVl instanceof ZKBAd) || (xbU7bCeTXybVl instanceof QChIE25g)) {
                    try {
                        this.vo5p9AUA.addElement("#" + ivfTYNl(xt.XbU7b.zDWsfFRp(xbU7bCeTXybVl.toASN1Primitive().eLbhX59K(ASN1Encoding.DER))));
                    } catch (IOException unused) {
                        throw new IllegalArgumentException("cannot encode value");
                    }
                } else {
                    String string = ((ZKBAd) xbU7bCeTXybVl).getString();
                    if (string.length() <= 0 || string.charAt(0) != '#') {
                        vector = this.vo5p9AUA;
                    } else {
                        vector = this.vo5p9AUA;
                        string = "\\" + string;
                    }
                    vector.addElement(string);
                }
                this.gmzPK.addElement(i10 != 0 ? pLwVUFgf : x7Pg0Y);
                i10++;
            }
        }
    }

    public static ZQB7k yxejkub(Object obj) {
        if (obj instanceof ZQB7k) {
            return (ZQB7k) obj;
        }
        if (obj instanceof RFQ3AA8) {
            return new ZQB7k(AliKj1I.egsKh(((RFQ3AA8) obj).toASN1Primitive()));
        }
        if (obj != null) {
            return new ZQB7k(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public final String dUI84(String str) {
        String strOZ7qYn = AXWzg4r.oZ7qYn(str.trim());
        if (strOZ7qYn.length() <= 0 || strOZ7qYn.charAt(0) != '#') {
            return strOZ7qYn;
        }
        XbU7b xbU7bQLLw0g = qLLw0g(strOZ7qYn);
        return xbU7bQLLw0g instanceof ZKBAd ? AXWzg4r.oZ7qYn(((ZKBAd) xbU7bQLLw0g).getString().trim()) : strOZ7qYn;
    }

    @Override // p211gr.O5Z56VT6
    public boolean equals(Object obj) {
        int i10;
        int i11;
        int i12;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ZQB7k) && !(obj instanceof AliKj1I)) {
            return false;
        }
        if (toASN1Primitive().mTWLV(((XbU7b) obj).toASN1Primitive())) {
            return true;
        }
        try {
            ZQB7k zQB7kYxejkub = yxejkub(obj);
            int size = this.njNibPNp.size();
            if (size != zQB7kYxejkub.njNibPNp.size()) {
                return false;
            }
            boolean[] zArr = new boolean[size];
            if (this.njNibPNp.elementAt(0).equals(zQB7kYxejkub.njNibPNp.elementAt(0))) {
                i12 = 1;
                i11 = size;
                i10 = 0;
            } else {
                i10 = size - 1;
                i11 = -1;
                i12 = -1;
            }
            while (i10 != i11) {
                JmXmcSi jmXmcSi = (JmXmcSi) this.njNibPNp.elementAt(i10);
                String str = (String) this.vo5p9AUA.elementAt(i10);
                for (int i13 = 0; i13 < size; i13++) {
                    if (!zArr[i13] && jmXmcSi.mTWLV((JmXmcSi) zQB7kYxejkub.njNibPNp.elementAt(i13)) && q1ORKN(str, (String) zQB7kYxejkub.vo5p9AUA.elementAt(i13))) {
                        zArr[i13] = true;
                        i10 += i12;
                    }
                }
                return false;
            }
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // p211gr.O5Z56VT6
    public int hashCode() {
        if (this.xINpNt2d) {
            return this.fdmP9GD;
        }
        this.xINpNt2d = true;
        for (int i10 = 0; i10 != this.njNibPNp.size(); i10++) {
            String strMTWLV = mTWLV(dUI84((String) this.vo5p9AUA.elementAt(i10)));
            int iHashCode = this.fdmP9GD ^ this.njNibPNp.elementAt(i10).hashCode();
            this.fdmP9GD = iHashCode;
            this.fdmP9GD = strMTWLV.hashCode() ^ iHashCode;
        }
        return this.fdmP9GD;
    }

    public final String ivfTYNl(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & UByte.MAX_VALUE);
        }
        return new String(cArr);
    }

    public final String mTWLV(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char cCharAt = str.charAt(0);
            stringBuffer.append(cCharAt);
            int i10 = 1;
            while (i10 < str.length()) {
                char cCharAt2 = str.charAt(i10);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i10++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public final boolean q1ORKN(String str, String str2) {
        String strDUI84 = dUI84(str);
        String strDUI85 = dUI84(str2);
        return strDUI84.equals(strDUI85) || mTWLV(strDUI84).equals(mTWLV(strDUI85));
    }

    public final RkdvoZ qLLw0g(String str) {
        try {
            return RkdvoZ.sMxPLer(xt.XbU7b.eLbhX59K(str, 1, str.length() - 1));
        } catch (IOException e10) {
            throw new IllegalStateException("unknown encoding in name: " + e10);
        }
    }

    public String sMxPLer(boolean z10, Hashtable hashtable) {
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        StringBuffer stringBuffer2 = null;
        for (int i10 = 0; i10 < this.njNibPNp.size(); i10++) {
            if (((Boolean) this.gmzPK.elementAt(i10)).booleanValue()) {
                stringBuffer2.append('+');
                zDWsfFRp(stringBuffer2, hashtable, (JmXmcSi) this.njNibPNp.elementAt(i10), (String) this.vo5p9AUA.elementAt(i10));
            } else {
                stringBuffer2 = new StringBuffer();
                zDWsfFRp(stringBuffer2, hashtable, (JmXmcSi) this.njNibPNp.elementAt(i10), (String) this.vo5p9AUA.elementAt(i10));
                vector.addElement(stringBuffer2);
            }
        }
        boolean z11 = true;
        if (z10) {
            for (int size = vector.size() - 1; size >= 0; size--) {
                if (z11) {
                    z11 = false;
                } else {
                    stringBuffer.append(',');
                }
                stringBuffer.append(vector.elementAt(size).toString());
            }
        } else {
            for (int i11 = 0; i11 < vector.size(); i11++) {
                if (z11) {
                    z11 = false;
                } else {
                    stringBuffer.append(',');
                }
                stringBuffer.append(vector.elementAt(i11).toString());
            }
        }
        return stringBuffer.toString();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        if (this.zYD7SXW6 == null) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            W7Cnq5 w7Cnq6 = new W7Cnq5();
            if (this.njNibPNp.size() != 0) {
                new W7Cnq5(2).eszJ2B0a((JmXmcSi) this.njNibPNp.elementAt(0));
                throw null;
            }
            w7Cnq5.eszJ2B0a(new Ctz0A(w7Cnq6));
            this.zYD7SXW6 = new FjjWA4N(w7Cnq5);
        }
        return this.zYD7SXW6;
    }

    public String toString() {
        return sMxPLer(pl7gz, dUMDR3);
    }

    public final void zDWsfFRp(StringBuffer stringBuffer, Hashtable hashtable, JmXmcSi jmXmcSi, String str) {
        String strD3penA = (String) hashtable.get(jmXmcSi);
        if (strD3penA == null) {
            strD3penA = jmXmcSi.d3penA();
        }
        stringBuffer.append(strD3penA);
        stringBuffer.append('=');
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
            length += 2;
        }
        while (length < length2 && stringBuffer.charAt(length) == ' ') {
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
        while (true) {
            length2--;
            if (length2 <= length || stringBuffer.charAt(length2) != ' ') {
                break;
            } else {
                stringBuffer.insert(length2, '\\');
            }
        }
        while (length <= length2) {
            char cCharAt = stringBuffer.charAt(length);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        length++;
                        break;
                }
            }
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
    }

    static {
        JmXmcSi jmXmcSi = new JmXmcSi("2.5.4.6");
        vskcqLTQ = jmXmcSi;
        JmXmcSi jmXmcSi2 = new JmXmcSi("2.5.4.10");
        pz7TsV = jmXmcSi2;
        JmXmcSi jmXmcSi3 = new JmXmcSi("2.5.4.11");
        dNE3s = jmXmcSi3;
        JmXmcSi jmXmcSi4 = new JmXmcSi("2.5.4.12");
        i2VlO = jmXmcSi4;
        JmXmcSi jmXmcSi5 = new JmXmcSi("2.5.4.3");
        zigsCJW = jmXmcSi5;
        JmXmcSi jmXmcSi6 = new JmXmcSi("2.5.4.5");
        ca3iT = jmXmcSi6;
        JmXmcSi jmXmcSi7 = new JmXmcSi("2.5.4.9");
        bBHqyf = jmXmcSi7;
        xnFvJEz = jmXmcSi6;
        JmXmcSi jmXmcSi8 = new JmXmcSi("2.5.4.7");
        cOkM2 = jmXmcSi8;
        JmXmcSi jmXmcSi9 = new JmXmcSi("2.5.4.8");
        sRtu3PUY = jmXmcSi9;
        JmXmcSi jmXmcSi10 = new JmXmcSi("2.5.4.4");
        ytgMq = jmXmcSi10;
        JmXmcSi jmXmcSi11 = new JmXmcSi("2.5.4.42");
        lw3QOa = jmXmcSi11;
        JmXmcSi jmXmcSi12 = new JmXmcSi("2.5.4.43");
        qLTwSRg = jmXmcSi12;
        JmXmcSi jmXmcSi13 = new JmXmcSi("2.5.4.44");
        kEFka3 = jmXmcSi13;
        JmXmcSi jmXmcSi14 = new JmXmcSi("2.5.4.45");
        nhkrxQ = jmXmcSi14;
        JmXmcSi jmXmcSi15 = new JmXmcSi("2.5.4.15");
        gzG2nSGx = jmXmcSi15;
        JmXmcSi jmXmcSi16 = new JmXmcSi("2.5.4.17");
        aunfN = jmXmcSi16;
        JmXmcSi jmXmcSi17 = new JmXmcSi("2.5.4.46");
        lxTJQA = jmXmcSi17;
        JmXmcSi jmXmcSi18 = new JmXmcSi("2.5.4.65");
        c7YX1WU9 = jmXmcSi18;
        JmXmcSi jmXmcSi19 = new JmXmcSi("1.3.6.1.5.5.7.9.1");
        unpHX = jmXmcSi19;
        JmXmcSi jmXmcSi20 = new JmXmcSi("1.3.6.1.5.5.7.9.2");
        jac3rpKK = jmXmcSi20;
        JmXmcSi jmXmcSi21 = new JmXmcSi("1.3.6.1.5.5.7.9.3");
        egwiL = jmXmcSi21;
        JmXmcSi jmXmcSi22 = new JmXmcSi("1.3.6.1.5.5.7.9.4");
        hPPIn = jmXmcSi22;
        JmXmcSi jmXmcSi23 = new JmXmcSi("1.3.6.1.5.5.7.9.5");
        tEbMphw = jmXmcSi23;
        JmXmcSi jmXmcSi24 = new JmXmcSi("1.3.36.8.3.14");
        vzUOf = jmXmcSi24;
        JmXmcSi jmXmcSi25 = new JmXmcSi("2.5.4.16");
        tsE7SX = jmXmcSi25;
        rNBr2J6 = new JmXmcSi("2.5.4.54");
        JmXmcSi jmXmcSi26 = AL02fFI.nuVNgEgU;
        gWHlGdCk = jmXmcSi26;
        JmXmcSi jmXmcSi27 = AL02fFI.xh7Miikf;
        mmRtg = jmXmcSi27;
        JmXmcSi jmXmcSi28 = SFMiYa.rE2D9ww;
        iAc5tE = jmXmcSi28;
        JmXmcSi jmXmcSi29 = SFMiYa.oG3PNj;
        jjhZYMmG = jmXmcSi29;
        JmXmcSi jmXmcSi30 = SFMiYa.cSo0B;
        xDFeab8G = jmXmcSi30;
        kTQyJgB = jmXmcSi28;
        JmXmcSi jmXmcSi31 = new JmXmcSi("0.9.2342.19200300.100.1.25");
        qfNLGfG = jmXmcSi31;
        JmXmcSi jmXmcSi32 = new JmXmcSi("0.9.2342.19200300.100.1.1");
        iKLSkMU1 = jmXmcSi32;
        pl7gz = false;
        Hashtable hashtable = new Hashtable();
        dUMDR3 = hashtable;
        Hashtable hashtable2 = new Hashtable();
        utI2b6 = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        qIFPdAS = hashtable3;
        Hashtable hashtable4 = new Hashtable();
        rIHX3 = hashtable4;
        rVVCuD = hashtable;
        jG3Kcwxd = hashtable4;
        pLwVUFgf = new Boolean(true);
        x7Pg0Y = new Boolean(false);
        hashtable.put(jmXmcSi, p497q7.SFMiYa.CREDIT_BANK);
        hashtable.put(jmXmcSi2, "O");
        hashtable.put(jmXmcSi4, "T");
        hashtable.put(jmXmcSi3, "OU");
        hashtable.put(jmXmcSi5, "CN");
        hashtable.put(jmXmcSi8, "L");
        String str = AKXHYEfN.vgVt;
        hashtable.put(jmXmcSi9, str);
        hashtable.put(jmXmcSi6, "SERIALNUMBER");
        hashtable.put(jmXmcSi28, "E");
        hashtable.put(jmXmcSi31, "DC");
        hashtable.put(jmXmcSi32, "UID");
        String str2 = RMYshdd.XUiij;
        hashtable.put(jmXmcSi7, str2);
        hashtable.put(jmXmcSi10, "SURNAME");
        hashtable.put(jmXmcSi11, "GIVENNAME");
        hashtable.put(jmXmcSi12, "INITIALS");
        hashtable.put(jmXmcSi13, "GENERATION");
        hashtable.put(jmXmcSi30, "unstructuredAddress");
        hashtable.put(jmXmcSi29, "unstructuredName");
        hashtable.put(jmXmcSi14, "UniqueIdentifier");
        hashtable.put(jmXmcSi17, "DN");
        hashtable.put(jmXmcSi18, "Pseudonym");
        hashtable.put(jmXmcSi25, lLImZ.vJjgdfnpBkiL);
        hashtable.put(jmXmcSi24, "NameAtBirth");
        hashtable.put(jmXmcSi22, "CountryOfCitizenship");
        hashtable.put(jmXmcSi23, "CountryOfResidence");
        hashtable.put(jmXmcSi21, "Gender");
        hashtable.put(jmXmcSi20, "PlaceOfBirth");
        hashtable.put(jmXmcSi19, "DateOfBirth");
        hashtable.put(jmXmcSi16, "PostalCode");
        hashtable.put(jmXmcSi15, "BusinessCategory");
        hashtable.put(jmXmcSi26, "TelephoneNumber");
        hashtable.put(jmXmcSi27, "Name");
        hashtable2.put(jmXmcSi, p497q7.SFMiYa.CREDIT_BANK);
        hashtable2.put(jmXmcSi2, "O");
        hashtable2.put(jmXmcSi3, "OU");
        hashtable2.put(jmXmcSi5, "CN");
        hashtable2.put(jmXmcSi8, "L");
        hashtable2.put(jmXmcSi9, str);
        hashtable2.put(jmXmcSi7, str2);
        hashtable2.put(jmXmcSi31, "DC");
        hashtable2.put(jmXmcSi32, "UID");
        hashtable3.put(jmXmcSi, p497q7.SFMiYa.CREDIT_BANK);
        hashtable3.put(jmXmcSi2, "O");
        hashtable3.put(jmXmcSi3, "OU");
        hashtable3.put(jmXmcSi5, "CN");
        hashtable3.put(jmXmcSi8, "L");
        hashtable3.put(jmXmcSi9, str);
        hashtable3.put(jmXmcSi7, str2);
        hashtable4.put("c", jmXmcSi);
        hashtable4.put("o", jmXmcSi2);
        hashtable4.put("t", jmXmcSi4);
        hashtable4.put("ou", jmXmcSi3);
        hashtable4.put("cn", jmXmcSi5);
        hashtable4.put("l", jmXmcSi8);
        hashtable4.put("st", jmXmcSi9);
        hashtable4.put("sn", jmXmcSi6);
        hashtable4.put("serialnumber", jmXmcSi6);
        hashtable4.put("street", jmXmcSi7);
        hashtable4.put("emailaddress", jmXmcSi28);
        hashtable4.put("dc", jmXmcSi31);
        hashtable4.put("e", jmXmcSi28);
        hashtable4.put(AddMoneyConstants.KEY_UID, jmXmcSi32);
        hashtable4.put("surname", jmXmcSi10);
        hashtable4.put("givenname", jmXmcSi11);
        hashtable4.put("initials", jmXmcSi12);
        hashtable4.put("generation", jmXmcSi13);
        hashtable4.put("unstructuredaddress", jmXmcSi30);
        hashtable4.put("unstructuredname", jmXmcSi29);
        hashtable4.put("uniqueidentifier", jmXmcSi14);
        hashtable4.put("dn", jmXmcSi17);
        hashtable4.put("pseudonym", jmXmcSi18);
        hashtable4.put("postaladdress", jmXmcSi25);
        hashtable4.put("nameofbirth", jmXmcSi24);
        hashtable4.put("countryofcitizenship", jmXmcSi22);
        hashtable4.put("countryofresidence", jmXmcSi23);
        hashtable4.put("gender", jmXmcSi21);
        hashtable4.put("placeofbirth", jmXmcSi20);
        hashtable4.put("dateofbirth", jmXmcSi19);
        hashtable4.put("postalcode", jmXmcSi16);
        hashtable4.put("businesscategory", jmXmcSi15);
        hashtable4.put("telephonenumber", jmXmcSi26);
        hashtable4.put("name", jmXmcSi27);
    }
}
