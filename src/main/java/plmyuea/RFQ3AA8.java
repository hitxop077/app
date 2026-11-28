package plmyuea;

import android.text.Layout;
import app.rive.runtime.kotlin.fonts.Fonts;
import ce98vs.HicDZW;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p497q7.SFMiYa;
import t3jmd7k.CWlPQz9u;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends ce98vs.XbU7b {
    public final XmlPullParserFactory yxejkub;
    public static final Pattern mTWLV = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern rJCQt16 = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern jAM6dcNA = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern rtsRj = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern oyaOvpOs = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern n84TFkA9 = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern bsO5Vo = Pattern.compile("^(\\d+) (\\d+)$");
    public static final AAnYcst sMxPLer = new AAnYcst(30.0f, 1, 1);
    public static final MY3jR c1pvtY = new MY3jR(32, 15);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final float eszJ2B0a;

        public AAnYcst(float f10, int i10, int i11) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }
    }

    /* JADX INFO: renamed from: plmyuea.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2194RFQ3AA8 {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public C2194RFQ3AA8(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }
    }

    public RFQ3AA8() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.yxejkub = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    public static long aNB31q(String str, AAnYcst aAnYcst) throws HicDZW {
        double d10;
        double d11;
        byte b10 = 4;
        Matcher matcher = mTWLV.matcher(str);
        if (matcher.matches()) {
            double d12 = (Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1))) * 3600) + (Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2))) * 60) + Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d13 = d12 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d14 = d13 + (strGroup2 != null ? Long.parseLong(strGroup2) / aAnYcst.eszJ2B0a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d14 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aAnYcst.aXYSYCVY)) / ((double) aAnYcst.eszJ2B0a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = rJCQt16.matcher(str);
        if (!matcher2.matches()) {
            String strValueOf = String.valueOf(str);
            throw new HicDZW(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
        }
        double d15 = Double.parseDouble((String) t3jmd7k.MY3jR.ivfTYNl(matcher2.group(1)));
        String str2 = (String) t3jmd7k.MY3jR.ivfTYNl(matcher2.group(2));
        str2.getClass();
        switch (str2.hashCode()) {
            case 102:
                b10 = !str2.equals("f") ? (byte) -1 : (byte) 0;
                break;
            case 104:
                b10 = !str2.equals("h") ? (byte) -1 : (byte) 1;
                break;
            case 109:
                b10 = !str2.equals(SFMiYa.CHANNELS_MERCHANT_TYPE) ? (byte) -1 : (byte) 2;
                break;
            case 116:
                b10 = !str2.equals("t") ? (byte) -1 : (byte) 3;
                break;
            case 3494:
                if (!str2.equals("ms")) {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                d10 = aAnYcst.eszJ2B0a;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 1:
                d11 = 3600.0d;
                break;
            case 2:
                d11 = 60.0d;
                break;
            case 3:
                d10 = aAnYcst.eLbhX59K;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            case 4:
                d10 = 1000.0d;
                d15 /= d10;
                return (long) (d15 * 1000000.0d);
            default:
                return (long) (d15 * 1000000.0d);
        }
        d15 *= d11;
        return (long) (d15 * 1000000.0d);
    }

    public static void ceTXybVl(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strEszJ2B0a;
        do {
            xmlPullParser.next();
            if (CWlPQz9u.ivfTYNl(xmlPullParser, "image") && (strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, "id")) != null) {
                map.put(strEszJ2B0a, xmlPullParser.nextText());
            }
        } while (!CWlPQz9u.eLbhX59K(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0035  */
    public static LNd998w d3penA(XmlPullParser xmlPullParser, LNd998w lNd998w, Map map, AAnYcst aAnYcst) throws HicDZW {
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        W7Cnq5 w7Cnq5SgXstV = sgXstV(xmlPullParser, null);
        long j10 = -9223372036854775807L;
        long jANB31q = -9223372036854775807L;
        long jANB31q2 = -9223372036854775807L;
        long jANB31q3 = -9223372036854775807L;
        String str = "";
        int i10 = 0;
        String strSubstring = null;
        while (i10 < attributeCount) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            long j11 = j10;
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i10++;
                    j10 = j11;
                    break;
                case "dur":
                    jANB31q3 = aNB31q(attributeValue, aAnYcst);
                    break;
                case "end":
                    jANB31q2 = aNB31q(attributeValue, aAnYcst);
                    break;
                case "begin":
                    jANB31q = aNB31q(attributeValue, aAnYcst);
                    break;
                case "style":
                    String[] strArrYdGaB1bU = ydGaB1bU(attributeValue);
                    if (strArrYdGaB1bU.length > 0) {
                        strArr = strArrYdGaB1bU;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i10++;
            j10 = j11;
        }
        long j12 = j10;
        if (lNd998w != null) {
            long j13 = lNd998w.zDWsfFRp;
            if (j13 != j12) {
                if (jANB31q != j12) {
                    jANB31q += j13;
                }
                if (jANB31q2 != j12) {
                    jANB31q2 += j13;
                }
            }
        }
        long j14 = jANB31q;
        if (jANB31q2 == j12) {
            if (jANB31q3 != j12) {
                jANB31q2 = j14 + jANB31q3;
            } else if (lNd998w != null) {
                long j15 = lNd998w.ivfTYNl;
                if (j15 != j12) {
                    jANB31q2 = j15;
                }
            }
        }
        return LNd998w.eLbhX59K(xmlPullParser.getName(), j14, jANB31q2, w7Cnq5SgXstV, strArr, str, strSubstring, lNd998w);
    }

    public static Map egsKh(XmlPullParser xmlPullParser, Map map, MY3jR mY3jR, C2194RFQ3AA8 c2194rfq3aa8, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (CWlPQz9u.ivfTYNl(xmlPullParser, "style")) {
                String strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, "style");
                W7Cnq5 w7Cnq5SgXstV = sgXstV(xmlPullParser, new W7Cnq5());
                if (strEszJ2B0a != null) {
                    for (String str : ydGaB1bU(strEszJ2B0a)) {
                        w7Cnq5SgXstV.eszJ2B0a((W7Cnq5) map.get(str));
                    }
                }
                String strDUI84 = w7Cnq5SgXstV.dUI84();
                if (strDUI84 != null) {
                    map.put(strDUI84, w7Cnq5SgXstV);
                }
            } else if (CWlPQz9u.ivfTYNl(xmlPullParser, "region")) {
                N1vNRFSd n1vNRFSdF4bPf = f4bPf(xmlPullParser, mY3jR, c2194rfq3aa8);
                if (n1vNRFSdF4bPf != null) {
                    map2.put(n1vNRFSdF4bPf.eszJ2B0a, n1vNRFSdF4bPf);
                }
            } else if (CWlPQz9u.ivfTYNl(xmlPullParser, "metadata")) {
                ceTXybVl(xmlPullParser, map3);
            }
        } while (!CWlPQz9u.eLbhX59K(xmlPullParser, ScanNPayPaymentsConstants.HEAD));
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0171  */
    /* JADX WARN: Code duplicated, block: B:83:0x01be  */
    public static N1vNRFSd f4bPf(XmlPullParser xmlPullParser, MY3jR mY3jR, C2194RFQ3AA8 c2194rfq3aa8) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i10;
        int i11;
        byte b10 = 0;
        int i12 = 1;
        String strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, "id");
        if (strEszJ2B0a == null) {
            return null;
        }
        String strEszJ2B0a2 = CWlPQz9u.eszJ2B0a(xmlPullParser, "origin");
        if (strEszJ2B0a2 == null) {
            O5Z56VT6.rjljd6i("TtmlDecoder", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = oyaOvpOs;
        Matcher matcher = pattern.matcher(strEszJ2B0a2);
        Pattern pattern2 = n84TFkA9;
        Matcher matcher2 = pattern2.matcher(strEszJ2B0a2);
        if (matcher.matches()) {
            try {
                f10 = Float.parseFloat((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1))) / 100.0f;
                f11 = Float.parseFloat((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2))) / 100.0f;
            } catch (NumberFormatException unused) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with malformed origin: ".concat(strEszJ2B0a2) : new String("Ignoring region with malformed origin: "));
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with unsupported origin: ".concat(strEszJ2B0a2) : new String("Ignoring region with unsupported origin: "));
                return null;
            }
            if (c2194rfq3aa8 == null) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strEszJ2B0a2) : new String("Ignoring region with missing tts:extent: "));
                return null;
            }
            try {
                int i13 = Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher2.group(1)));
                int i14 = Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher2.group(2)));
                float f14 = i13 / c2194rfq3aa8.eszJ2B0a;
                float f15 = i14 / c2194rfq3aa8.aXYSYCVY;
                f10 = f14;
                f11 = f15;
            } catch (NumberFormatException unused2) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with malformed origin: ".concat(strEszJ2B0a2) : new String("Ignoring region with malformed origin: "));
                return null;
            }
        }
        String strEszJ2B0a3 = CWlPQz9u.eszJ2B0a(xmlPullParser, "extent");
        if (strEszJ2B0a3 == null) {
            O5Z56VT6.rjljd6i("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strEszJ2B0a3);
        Matcher matcher4 = pattern2.matcher(strEszJ2B0a3);
        if (matcher3.matches()) {
            try {
                f12 = Float.parseFloat((String) t3jmd7k.MY3jR.ivfTYNl(matcher3.group(1))) / 100.0f;
                f13 = Float.parseFloat((String) t3jmd7k.MY3jR.ivfTYNl(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with malformed extent: ".concat(strEszJ2B0a2) : new String("Ignoring region with malformed extent: "));
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with unsupported extent: ".concat(strEszJ2B0a2) : new String("Ignoring region with unsupported extent: "));
                return null;
            }
            if (c2194rfq3aa8 == null) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strEszJ2B0a2) : new String("Ignoring region with missing tts:extent: "));
                return null;
            }
            try {
                int i15 = Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher4.group(1)));
                int i16 = Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher4.group(2)));
                float f16 = i15 / c2194rfq3aa8.eszJ2B0a;
                f13 = i16 / c2194rfq3aa8.aXYSYCVY;
                f12 = f16;
            } catch (NumberFormatException unused4) {
                O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a2.length() != 0 ? "Ignoring region with malformed extent: ".concat(strEszJ2B0a2) : new String("Ignoring region with malformed extent: "));
                return null;
            }
        }
        float f17 = f13;
        String strEszJ2B0a4 = CWlPQz9u.eszJ2B0a(xmlPullParser, "displayAlign");
        if (strEszJ2B0a4 != null) {
            String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(strEszJ2B0a4);
            strIvfTYNl.getClass();
            if (strIvfTYNl.equals(SFConstants.CENTER)) {
                f11 += f17 / 2.0f;
                i10 = 1;
            } else if (strIvfTYNl.equals("after")) {
                f11 += f17;
                i10 = 2;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        float f18 = f11;
        float f19 = 1.0f / mY3jR.aXYSYCVY;
        String strEszJ2B0a5 = CWlPQz9u.eszJ2B0a(xmlPullParser, "writingMode");
        if (strEszJ2B0a5 != null) {
            String strIvfTYNl2 = com.google.common.base.RFQ3AA8.ivfTYNl(strEszJ2B0a5);
            strIvfTYNl2.getClass();
            switch (strIvfTYNl2.hashCode()) {
                case 3694:
                    if (!strIvfTYNl2.equals("tb")) {
                        b10 = -1;
                    }
                    break;
                case 3553396:
                    b10 = !strIvfTYNl2.equals("tblr") ? (byte) -1 : (byte) 1;
                    break;
                case 3553576:
                    b10 = !strIvfTYNl2.equals("tbrl") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    i11 = 2;
                    break;
                default:
                    i12 = Integer.MIN_VALUE;
                case 2:
                    i11 = i12;
                    break;
            }
        } else {
            i12 = Integer.MIN_VALUE;
            i11 = i12;
        }
        return new N1vNRFSd(strEszJ2B0a, f10, f18, 0, i10, f12, f17, 1, f19, i11);
    }

    public static C2194RFQ3AA8 fIz14cTt(XmlPullParser xmlPullParser) {
        String strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, "extent");
        if (strEszJ2B0a == null) {
            return null;
        }
        Matcher matcher = n84TFkA9.matcher(strEszJ2B0a);
        if (!matcher.matches()) {
            O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strEszJ2B0a) : new String("Ignoring non-pixel tts extent: "));
            return null;
        }
        try {
            return new C2194RFQ3AA8(Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1))), Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2))));
        } catch (NumberFormatException unused) {
            O5Z56VT6.rjljd6i("TtmlDecoder", strEszJ2B0a.length() != 0 ? "Ignoring malformed tts extent: ".concat(strEszJ2B0a) : new String("Ignoring malformed tts extent: "));
            return null;
        }
    }

    public static void fk0tr(String str, W7Cnq5 w7Cnq5) throws HicDZW {
        Matcher matcher;
        String[] strArrOG3PNj = YcaGN.oG3PNj(str, "\\s+");
        if (strArrOG3PNj.length == 1) {
            matcher = jAM6dcNA.matcher(str);
        } else {
            if (strArrOG3PNj.length != 2) {
                int length = strArrOG3PNj.length;
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Invalid number of entries for fontSize: ");
                sb2.append(length);
                sb2.append(".");
                throw new HicDZW(sb2.toString());
            }
            matcher = jAM6dcNA.matcher(strArrOG3PNj[1]);
            O5Z56VT6.rjljd6i("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 36);
            sb3.append("Invalid expression for fontSize: '");
            sb3.append(str);
            sb3.append("'.");
            throw new HicDZW(sb3.toString());
        }
        String str2 = (String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                w7Cnq5.mK94T(3);
                break;
            case "em":
                w7Cnq5.mK94T(2);
                break;
            case "px":
                w7Cnq5.mK94T(1);
                break;
            default:
                StringBuilder sb4 = new StringBuilder(str2.length() + 30);
                sb4.append("Invalid unit for fontSize: '");
                sb4.append(str2);
                sb4.append("'.");
                throw new HicDZW(sb4.toString());
        }
        w7Cnq5.eImdmIyv(Float.parseFloat((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1))));
    }

    public static MY3jR gA0EO(XmlPullParser xmlPullParser, MY3jR mY3jR) throws HicDZW {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return mY3jR;
        }
        Matcher matcher = bsO5Vo.matcher(attributeValue);
        if (!matcher.matches()) {
            O5Z56VT6.rjljd6i("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return mY3jR;
        }
        try {
            int i10 = Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1)));
            int i11 = Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2)));
            if (i10 != 0 && i11 != 0) {
                return new MY3jR(i10, i11);
            }
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Invalid cell resolution ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append(i11);
            throw new HicDZW(sb2.toString());
        } catch (NumberFormatException unused) {
            O5Z56VT6.rjljd6i("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return mY3jR;
        }
    }

    public static Layout.Alignment jdF33N(String str) {
        String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(str);
        strIvfTYNl.getClass();
        switch (strIvfTYNl) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    public static float myMyVU(String str) {
        Matcher matcher = rtsRj.matcher(str);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(str);
            O5Z56VT6.rjljd6i("TtmlDecoder", strValueOf.length() != 0 ? "Invalid value for shear: ".concat(strValueOf) : new String("Invalid value for shear: "));
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1)))));
        } catch (NumberFormatException e10) {
            String strValueOf2 = String.valueOf(str);
            O5Z56VT6.zPJpxWz("TtmlDecoder", strValueOf2.length() != 0 ? "Failed to parse shear: ".concat(strValueOf2) : new String("Failed to parse shear: "), e10);
            return Float.MAX_VALUE;
        }
    }

    public static W7Cnq5 nyeBEo(W7Cnq5 w7Cnq5) {
        return w7Cnq5 == null ? new W7Cnq5() : w7Cnq5;
    }

    public static W7Cnq5 sgXstV(XmlPullParser xmlPullParser, W7Cnq5 w7Cnq5) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    w7Cnq5 = nyeBEo(w7Cnq5).nyeBEo(Fonts.Font.STYLE_ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    w7Cnq5 = nyeBEo(w7Cnq5).c1pvtY(attributeValue);
                    break;
                case "textAlign":
                    w7Cnq5 = nyeBEo(w7Cnq5).egsKh(jdF33N(attributeValue));
                    break;
                case "textDecoration":
                    String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(attributeValue);
                    strIvfTYNl.getClass();
                    switch (strIvfTYNl) {
                        case "nounderline":
                            w7Cnq5 = nyeBEo(w7Cnq5).f4bPf(false);
                            break;
                        case "underline":
                            w7Cnq5 = nyeBEo(w7Cnq5).f4bPf(true);
                            break;
                        case "nolinethrough":
                            w7Cnq5 = nyeBEo(w7Cnq5).wtGiK9b(false);
                            break;
                        case "linethrough":
                            w7Cnq5 = nyeBEo(w7Cnq5).wtGiK9b(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    w7Cnq5 = nyeBEo(w7Cnq5).bsO5Vo("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        w7Cnq5 = nyeBEo(w7Cnq5).eTQUrp(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strIvfTYNl2 = com.google.common.base.RFQ3AA8.ivfTYNl(attributeValue);
                    strIvfTYNl2.getClass();
                    switch (strIvfTYNl2) {
                        case "baseContainer":
                        case "base":
                            w7Cnq5 = nyeBEo(w7Cnq5).fk0tr(2);
                            break;
                        case "container":
                            w7Cnq5 = nyeBEo(w7Cnq5).fk0tr(1);
                            break;
                        case "delimiter":
                            w7Cnq5 = nyeBEo(w7Cnq5).fk0tr(4);
                            break;
                        case "textContainer":
                        case "text":
                            w7Cnq5 = nyeBEo(w7Cnq5).fk0tr(3);
                            break;
                    }
                    break;
                case "color":
                    w7Cnq5 = nyeBEo(w7Cnq5);
                    try {
                        w7Cnq5.sMxPLer(t3jmd7k.XbU7b.eLbhX59K(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        String strValueOf = String.valueOf(attributeValue);
                        O5Z56VT6.rjljd6i("TtmlDecoder", strValueOf.length() != 0 ? "Failed parsing color value: ".concat(strValueOf) : new String("Failed parsing color value: "));
                        break;
                    }
                    break;
                case "shear":
                    w7Cnq5 = nyeBEo(w7Cnq5).z3luKc(myMyVU(attributeValue));
                    break;
                case "textCombine":
                    String strIvfTYNl3 = com.google.common.base.RFQ3AA8.ivfTYNl(attributeValue);
                    strIvfTYNl3.getClass();
                    if (!strIvfTYNl3.equals("all")) {
                        if (strIvfTYNl3.equals("none")) {
                            w7Cnq5 = nyeBEo(w7Cnq5).ceTXybVl(false);
                        }
                        break;
                    } else {
                        w7Cnq5 = nyeBEo(w7Cnq5).ceTXybVl(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        w7Cnq5 = nyeBEo(w7Cnq5);
                        fk0tr(attributeValue, w7Cnq5);
                        break;
                    } catch (HicDZW unused2) {
                        String strValueOf2 = String.valueOf(attributeValue);
                        O5Z56VT6.rjljd6i("TtmlDecoder", strValueOf2.length() != 0 ? "Failed parsing fontSize value: ".concat(strValueOf2) : new String("Failed parsing fontSize value: "));
                        break;
                    }
                    break;
                case "textEmphasis":
                    w7Cnq5 = nyeBEo(w7Cnq5).d3penA(plmyuea.AAnYcst.eszJ2B0a(attributeValue));
                    break;
                case "rubyPosition":
                    String strIvfTYNl4 = com.google.common.base.RFQ3AA8.ivfTYNl(attributeValue);
                    strIvfTYNl4.getClass();
                    if (!strIvfTYNl4.equals("before")) {
                        if (strIvfTYNl4.equals("after")) {
                            w7Cnq5 = nyeBEo(w7Cnq5).gA0EO(2);
                        }
                        break;
                    } else {
                        w7Cnq5 = nyeBEo(w7Cnq5).gA0EO(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    w7Cnq5 = nyeBEo(w7Cnq5);
                    try {
                        w7Cnq5.n84TFkA9(t3jmd7k.XbU7b.eLbhX59K(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        String strValueOf3 = String.valueOf(attributeValue);
                        O5Z56VT6.rjljd6i("TtmlDecoder", strValueOf3.length() != 0 ? "Failed parsing background value: ".concat(strValueOf3) : new String("Failed parsing background value: "));
                        break;
                    }
                    break;
                case "multiRowAlign":
                    w7Cnq5 = nyeBEo(w7Cnq5).jdF33N(jdF33N(attributeValue));
                    break;
            }
        }
        return w7Cnq5;
    }

    public static boolean wtGiK9b(String str) {
        return str.equals("tt") || str.equals(ScanNPayPaymentsConstants.HEAD) || str.equals(ScanNPayPaymentsConstants.BODY) || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static String[] ydGaB1bU(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : YcaGN.oG3PNj(strTrim, "\\s+");
    }

    public static AAnYcst z3luKc(XmlPullParser xmlPullParser) throws HicDZW {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrOG3PNj = YcaGN.oG3PNj(attributeValue2, " ");
            if (strArrOG3PNj.length != 2) {
                throw new HicDZW("frameRateMultiplier doesn't have 2 parts");
            }
            f10 = Integer.parseInt(strArrOG3PNj[0]) / Integer.parseInt(strArrOG3PNj[1]);
        } else {
            f10 = 1.0f;
        }
        AAnYcst aAnYcst = sMxPLer;
        int i11 = aAnYcst.aXYSYCVY;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = aAnYcst.eLbhX59K;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new AAnYcst(i10 * f10, i11, i12);
    }

    @Override // ce98vs.XbU7b
    public ce98vs.W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10) throws HicDZW {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.yxejkub.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new N1vNRFSd(""));
            int i11 = 0;
            C2194RFQ3AA8 c2194rfq3aa8FIz14cTt = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i10), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            AAnYcst aAnYcstZ3luKc = sMxPLer;
            MY3jR mY3jRGA0EO = c1pvtY;
            GU39Hcg gU39Hcg = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                LNd998w lNd998w = (LNd998w) arrayDeque.peek();
                if (i11 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aAnYcstZ3luKc = z3luKc(xmlPullParserNewPullParser);
                            mY3jRGA0EO = gA0EO(xmlPullParserNewPullParser, c1pvtY);
                            c2194rfq3aa8FIz14cTt = fIz14cTt(xmlPullParserNewPullParser);
                        }
                        AAnYcst aAnYcst = aAnYcstZ3luKc;
                        C2194RFQ3AA8 c2194rfq3aa8 = c2194rfq3aa8FIz14cTt;
                        MY3jR mY3jR = mY3jRGA0EO;
                        if (wtGiK9b(name)) {
                            if (ScanNPayPaymentsConstants.HEAD.equals(name)) {
                                egsKh(xmlPullParserNewPullParser, map, mY3jR, c2194rfq3aa8, map2, map3);
                            } else {
                                try {
                                    LNd998w lNd998wD3penA = d3penA(xmlPullParserNewPullParser, lNd998w, map2, aAnYcst);
                                    arrayDeque.push(lNd998wD3penA);
                                    if (lNd998w != null) {
                                        lNd998w.eszJ2B0a(lNd998wD3penA);
                                    }
                                } catch (HicDZW e10) {
                                    O5Z56VT6.zPJpxWz("TtmlDecoder", "Suppressing parser error", e10);
                                    i11++;
                                }
                            }
                            mY3jRGA0EO = mY3jR;
                            c2194rfq3aa8FIz14cTt = c2194rfq3aa8;
                            aAnYcstZ3luKc = aAnYcst;
                        } else {
                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                            O5Z56VT6.osx7Pl0E("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                        }
                        i11++;
                        mY3jRGA0EO = mY3jR;
                        c2194rfq3aa8FIz14cTt = c2194rfq3aa8;
                        aAnYcstZ3luKc = aAnYcst;
                    } else if (eventType == 4) {
                        ((LNd998w) t3jmd7k.MY3jR.ivfTYNl(lNd998w)).eszJ2B0a(LNd998w.zDWsfFRp(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            gU39Hcg = new GU39Hcg((LNd998w) t3jmd7k.MY3jR.ivfTYNl((LNd998w) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (gU39Hcg != null) {
                return gU39Hcg;
            }
            throw new HicDZW("No TTML subtitles found");
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new HicDZW("Unable to decode source", e12);
        }
    }
}
