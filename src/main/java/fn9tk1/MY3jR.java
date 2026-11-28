package fn9tk1;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import ce98vs.W7Cnq5;
import ce98vs.XbU7b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p497q7.SFMiYa;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends XbU7b {
    public static final Pattern oyaOvpOs = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public float jAM6dcNA;
    public final AAnYcst mTWLV;
    public Map rJCQt16;
    public float rtsRj;
    public final boolean yxejkub;

    public MY3jR(List list) {
        super("SsaDecoder");
        this.jAM6dcNA = -3.4028235E38f;
        this.rtsRj = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.yxejkub = false;
            this.mTWLV = null;
            return;
        }
        this.yxejkub = true;
        String strETQUrp = YcaGN.eTQUrp((byte[]) list.get(0));
        t3jmd7k.MY3jR.eszJ2B0a(strETQUrp.startsWith("Format:"));
        this.mTWLV = (AAnYcst) t3jmd7k.MY3jR.ivfTYNl(AAnYcst.eszJ2B0a(strETQUrp));
        z3luKc(new ZKBAd((byte[]) list.get(1)));
    }

    public static Map ceTXybVl(ZKBAd zKBAd) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RFQ3AA8.MY3jR mY3jREszJ2B0a = null;
        while (true) {
            String strMTWLV = zKBAd.mTWLV();
            if (strMTWLV == null || (zKBAd.eszJ2B0a() != 0 && zKBAd.oZ7qYn() == 91)) {
                break;
            }
            if (strMTWLV.startsWith("Format:")) {
                mY3jREszJ2B0a = RFQ3AA8.MY3jR.eszJ2B0a(strMTWLV);
            } else if (strMTWLV.startsWith("Style:")) {
                if (mY3jREszJ2B0a == null) {
                    O5Z56VT6.rjljd6i("SsaDecoder", strMTWLV.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(strMTWLV) : new String("Skipping 'Style:' line before 'Format:' line: "));
                } else {
                    RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.aXYSYCVY(strMTWLV, mY3jREszJ2B0a);
                    if (rfq3aa8AXYSYCVY != null) {
                        linkedHashMap.put(rfq3aa8AXYSYCVY.eszJ2B0a, rfq3aa8AXYSYCVY);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static long d3penA(String str) {
        Matcher matcher = oyaOvpOs.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) YcaGN.zPJpxWz(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) YcaGN.zPJpxWz(matcher.group(2))) * 60000000) + (Long.parseLong((String) YcaGN.zPJpxWz(matcher.group(3))) * 1000000) + (Long.parseLong((String) YcaGN.zPJpxWz(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    public static int f4bPf(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(i10);
                O5Z56VT6.rjljd6i("SsaDecoder", sb2.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    public static ce98vs.AAnYcst jdF33N(String str, RFQ3AA8 rfq3aa8, RFQ3AA8.AAnYcst aAnYcst, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcstYxejkub = new ce98vs.AAnYcst.C0786AAnYcst().yxejkub(spannableString);
        if (rfq3aa8 != null) {
            if (rfq3aa8.eLbhX59K != null) {
                spannableString.setSpan(new ForegroundColorSpan(rfq3aa8.eLbhX59K.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = rfq3aa8.zDWsfFRp;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                c0786AAnYcstYxejkub.rJCQt16(f12 / f11, 1);
            }
            boolean z10 = rfq3aa8.ivfTYNl;
            if (z10 && rfq3aa8.osx7Pl0E) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (rfq3aa8.osx7Pl0E) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (rfq3aa8.dUI84) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (rfq3aa8.oZ7qYn) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i10 = aAnYcst.eszJ2B0a;
        if (i10 == -1) {
            i10 = rfq3aa8 != null ? rfq3aa8.aXYSYCVY : -1;
        }
        c0786AAnYcstYxejkub.mTWLV(sgXstV(i10)).q1ORKN(myMyVU(i10)).rjljd6i(f4bPf(i10));
        PointF pointF = aAnYcst.aXYSYCVY;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            c0786AAnYcstYxejkub.qLLw0g(wtGiK9b(c0786AAnYcstYxejkub.zDWsfFRp()));
            c0786AAnYcstYxejkub.oZ7qYn(wtGiK9b(c0786AAnYcstYxejkub.eLbhX59K()), 0);
        } else {
            c0786AAnYcstYxejkub.qLLw0g(pointF.x / f10);
            c0786AAnYcstYxejkub.oZ7qYn(aAnYcst.aXYSYCVY.y / f11, 0);
        }
        return c0786AAnYcstYxejkub.eszJ2B0a();
    }

    public static int myMyVU(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(i10);
                O5Z56VT6.rjljd6i("SsaDecoder", sb2.toString());
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    public static int nyeBEo(long j10, List list, List list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i10 - 1)));
        return i10;
    }

    public static Layout.Alignment sgXstV(int i10) {
        switch (i10) {
            case -1:
                return null;
            case 0:
            default:
                StringBuilder sb2 = new StringBuilder(30);
                sb2.append("Unknown alignment: ");
                sb2.append(i10);
                O5Z56VT6.rjljd6i("SsaDecoder", sb2.toString());
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    public static float wtGiK9b(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    public final void egsKh(ZKBAd zKBAd) {
        while (true) {
            String strMTWLV = zKBAd.mTWLV();
            if (strMTWLV == null) {
                return;
            }
            if (zKBAd.eszJ2B0a() != 0 && zKBAd.oZ7qYn() == 91) {
                return;
            }
            String[] strArrSplit = strMTWLV.split(SFMiYa.COLON);
            if (strArrSplit.length == 2) {
                String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(strArrSplit[0].trim());
                strIvfTYNl.getClass();
                if (strIvfTYNl.equals("playresx")) {
                    this.jAM6dcNA = Float.parseFloat(strArrSplit[1].trim());
                } else if (strIvfTYNl.equals("playresy")) {
                    try {
                        this.rtsRj = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    public final void fk0tr(ZKBAd zKBAd, List list, List list2) {
        AAnYcst aAnYcstEszJ2B0a = this.yxejkub ? this.mTWLV : null;
        while (true) {
            String strMTWLV = zKBAd.mTWLV();
            if (strMTWLV == null) {
                return;
            }
            if (strMTWLV.startsWith("Format:")) {
                aAnYcstEszJ2B0a = AAnYcst.eszJ2B0a(strMTWLV);
            } else if (strMTWLV.startsWith("Dialogue:")) {
                if (aAnYcstEszJ2B0a == null) {
                    O5Z56VT6.rjljd6i("SsaDecoder", strMTWLV.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strMTWLV) : new String("Skipping dialogue line before complete format: "));
                } else {
                    gA0EO(strMTWLV, aAnYcstEszJ2B0a, list, list2);
                }
            }
        }
    }

    public final void gA0EO(String str, AAnYcst aAnYcst, List list, List list2) {
        int i10;
        t3jmd7k.MY3jR.eszJ2B0a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", aAnYcst.ivfTYNl);
        if (strArrSplit.length != aAnYcst.ivfTYNl) {
            O5Z56VT6.rjljd6i("SsaDecoder", str.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(str) : new String("Skipping dialogue line with fewer columns than format: "));
            return;
        }
        long jD3penA = d3penA(strArrSplit[aAnYcst.eszJ2B0a]);
        if (jD3penA == -9223372036854775807L) {
            O5Z56VT6.rjljd6i("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        long jD3penA2 = d3penA(strArrSplit[aAnYcst.aXYSYCVY]);
        if (jD3penA2 == -9223372036854775807L) {
            O5Z56VT6.rjljd6i("SsaDecoder", str.length() != 0 ? "Skipping invalid timing: ".concat(str) : new String("Skipping invalid timing: "));
            return;
        }
        Map map = this.rJCQt16;
        RFQ3AA8 rfq3aa8 = (map == null || (i10 = aAnYcst.eLbhX59K) == -1) ? null : (RFQ3AA8) map.get(strArrSplit[i10].trim());
        String str2 = strArrSplit[aAnYcst.zDWsfFRp];
        ce98vs.AAnYcst aAnYcstJdF33N = jdF33N(RFQ3AA8.AAnYcst.zDWsfFRp(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), rfq3aa8, RFQ3AA8.AAnYcst.aXYSYCVY(str2), this.jAM6dcNA, this.rtsRj);
        int iNyeBEo = nyeBEo(jD3penA2, list2, list);
        for (int iNyeBEo2 = nyeBEo(jD3penA, list2, list); iNyeBEo2 < iNyeBEo; iNyeBEo2++) {
            ((List) list.get(iNyeBEo2)).add(aAnYcstJdF33N);
        }
    }

    @Override // ce98vs.XbU7b
    public W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ZKBAd zKBAd = new ZKBAd(bArr, i10);
        if (!this.yxejkub) {
            z3luKc(zKBAd);
        }
        fk0tr(zKBAd, arrayList, arrayList2);
        return new LNd998w(arrayList, arrayList2);
    }

    public final void z3luKc(ZKBAd zKBAd) {
        while (true) {
            String strMTWLV = zKBAd.mTWLV();
            if (strMTWLV == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strMTWLV)) {
                egsKh(zKBAd);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strMTWLV)) {
                this.rJCQt16 = ceTXybVl(zKBAd);
            } else if ("[V4 Styles]".equalsIgnoreCase(strMTWLV)) {
                O5Z56VT6.osx7Pl0E("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strMTWLV)) {
                return;
            }
        }
    }
}
