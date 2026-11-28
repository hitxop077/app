package ohz1s7;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import p497q7.SFMiYa;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {
    public static final Map eLbhX59K;
    public static final Map zDWsfFRp;
    public static final Pattern eszJ2B0a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    public static final Pattern aXYSYCVY = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static final Comparator eLbhX59K = new Comparator() { // from class: ohz1s7.W7Cnq5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((XbU7b.AAnYcst) obj).eszJ2B0a.aXYSYCVY, ((XbU7b.AAnYcst) obj2).eszJ2B0a.aXYSYCVY);
            }
        };
        public final int aXYSYCVY;
        public final RFQ3AA8 eszJ2B0a;

        public AAnYcst(RFQ3AA8 rfq3aa8, int i10) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparable {
        public final int njNibPNp;
        public final ohz1s7.LNd998w vo5p9AUA;

        public LNd998w(int i10, ohz1s7.LNd998w lNd998w) {
            this.njNibPNp = i10;
            this.vo5p9AUA = lNd998w;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(LNd998w lNd998w) {
            return Integer.compare(this.njNibPNp, lNd998w.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public CharSequence eLbhX59K;
        public long eszJ2B0a = 0;
        public long aXYSYCVY = 0;
        public int zDWsfFRp = 2;
        public float ivfTYNl = -3.4028235E38f;
        public int osx7Pl0E = 1;
        public int dUI84 = 0;
        public float oZ7qYn = -3.4028235E38f;
        public int rjljd6i = Integer.MIN_VALUE;
        public float zPJpxWz = 1.0f;
        public int qLLw0g = Integer.MIN_VALUE;

        public static float aXYSYCVY(float f10, int i10) {
            if (f10 != -3.4028235E38f && i10 == 0 && (f10 < 0.0f || f10 > 1.0f)) {
                return 1.0f;
            }
            if (f10 != -3.4028235E38f) {
                return f10;
            }
            return i10 == 0 ? 1.0f : -3.4028235E38f;
        }

        public static Layout.Alignment eLbhX59K(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            StringBuilder sb2 = new StringBuilder(34);
                            sb2.append("Unknown textAlignment: ");
                            sb2.append(i10);
                            O5Z56VT6.rjljd6i("WebvttCueParser", sb2.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        public static float ivfTYNl(int i10) {
            if (i10 != 4) {
                return i10 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        public static int osx7Pl0E(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 3) {
                return 2;
            }
            if (i10 != 4) {
                return i10 != 5 ? 1 : 2;
            }
            return 0;
        }

        public static float zDWsfFRp(int i10, float f10) {
            if (i10 == 0) {
                return 1.0f - f10;
            }
            if (i10 == 1) {
                return f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
            }
            if (i10 == 2) {
                return f10;
            }
            throw new IllegalStateException(String.valueOf(i10));
        }

        public ce98vs.AAnYcst.C0786AAnYcst dUI84() {
            float fIvfTYNl = this.oZ7qYn;
            if (fIvfTYNl == -3.4028235E38f) {
                fIvfTYNl = ivfTYNl(this.zDWsfFRp);
            }
            int iOsx7Pl0E = this.rjljd6i;
            if (iOsx7Pl0E == Integer.MIN_VALUE) {
                iOsx7Pl0E = osx7Pl0E(this.zDWsfFRp);
            }
            ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcstJAM6dcNA = new ce98vs.AAnYcst.C0786AAnYcst().mTWLV(eLbhX59K(this.zDWsfFRp)).oZ7qYn(aXYSYCVY(this.ivfTYNl, this.osx7Pl0E), this.osx7Pl0E).rjljd6i(this.dUI84).qLLw0g(fIvfTYNl).q1ORKN(iOsx7Pl0E).uYRSwDm(Math.min(this.zPJpxWz, zDWsfFRp(iOsx7Pl0E, fIvfTYNl))).jAM6dcNA(this.qLLw0g);
            CharSequence charSequence = this.eLbhX59K;
            if (charSequence != null) {
                c0786AAnYcstJAM6dcNA.yxejkub(charSequence);
            }
            return c0786AAnYcstJAM6dcNA;
        }

        public ohz1s7.N1vNRFSd eszJ2B0a() {
            return new ohz1s7.N1vNRFSd(dUI84().eszJ2B0a(), this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final Set zDWsfFRp;

        public RFQ3AA8(String str, int i10, String str2, Set set) {
            this.aXYSYCVY = i10;
            this.eszJ2B0a = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = set;
        }

        public static RFQ3AA8 aXYSYCVY() {
            return new RFQ3AA8("", 0, "", Collections.EMPTY_SET);
        }

        public static RFQ3AA8 eszJ2B0a(String str, int i10) {
            String str2;
            String strTrim = str.trim();
            t3jmd7k.MY3jR.eszJ2B0a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrOG3PNj = YcaGN.oG3PNj(strTrim, "\\.");
            String str3 = strArrOG3PNj[0];
            HashSet hashSet = new HashSet();
            for (int i11 = 1; i11 < strArrOG3PNj.length; i11++) {
                hashSet.add(strArrOG3PNj[i11]);
            }
            return new RFQ3AA8(str3, i10, str2, hashSet);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put(SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED, Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        eLbhX59K = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        zDWsfFRp = Collections.unmodifiableMap(map2);
    }

    public static void aXYSYCVY(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append(Typography.greater);
                break;
            case "lt":
                spannableStringBuilder.append(Typography.less);
                break;
            case "amp":
                spannableStringBuilder.append(Typography.amp);
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                StringBuilder sb2 = new StringBuilder(str.length() + 33);
                sb2.append("ignoring unsupported entity: '&");
                sb2.append(str);
                sb2.append(";'");
                O5Z56VT6.rjljd6i("WebvttCueParser", sb2.toString());
                break;
        }
    }

    public static int bsO5Vo(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                O5Z56VT6.rjljd6i("WebvttCueParser", str.length() != 0 ? "Invalid alignment value: ".concat(str) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    public static int dUI84(int i10, int i11, int i12) {
        if (i10 != -1) {
            return i10;
        }
        if (i11 != -1) {
            return i11;
        }
        if (i12 != -1) {
            return i12;
        }
        throw new IllegalArgumentException();
    }

    public static void eLbhX59K(SpannableStringBuilder spannableStringBuilder, String str, RFQ3AA8 rfq3aa8, List list, List list2) {
        int iRjljd6i = rjljd6i(list2, str, rfq3aa8);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, AAnYcst.eLbhX59K);
        int i10 = rfq3aa8.aXYSYCVY;
        int length = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if ("rt".equals(((AAnYcst) arrayList.get(i11)).eszJ2B0a.eszJ2B0a)) {
                AAnYcst aAnYcst = (AAnYcst) arrayList.get(i11);
                int iDUI84 = dUI84(rjljd6i(list2, str, aAnYcst.eszJ2B0a), iRjljd6i, 1);
                int i12 = aAnYcst.eszJ2B0a.aXYSYCVY - length;
                int i13 = aAnYcst.aXYSYCVY - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i12, i13);
                spannableStringBuilder.delete(i12, i13);
                spannableStringBuilder.setSpan(new u3cm2auv.RFQ3AA8(charSequenceSubSequence.toString(), iDUI84), i10, i12, 33);
                length += charSequenceSubSequence.length();
                i10 = i12;
            }
        }
    }

    public static void eszJ2B0a(SpannableStringBuilder spannableStringBuilder, Set set, int i10, int i11) {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Map map = eLbhX59K;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i10, i11, 33);
            } else {
                Map map2 = zDWsfFRp;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i10, i11, 33);
                }
            }
        }
    }

    public static void ivfTYNl(SpannableStringBuilder spannableStringBuilder, ohz1s7.LNd998w lNd998w, int i10, int i11) {
        if (lNd998w == null) {
            return;
        }
        if (lNd998w.rjljd6i() != -1) {
            u3cm2auv.LNd998w.eszJ2B0a(spannableStringBuilder, new StyleSpan(lNd998w.rjljd6i()), i10, i11, 33);
        }
        if (lNd998w.q1ORKN()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (lNd998w.uTIfLNK0()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (lNd998w.qLLw0g()) {
            u3cm2auv.LNd998w.eszJ2B0a(spannableStringBuilder, new ForegroundColorSpan(lNd998w.eLbhX59K()), i10, i11, 33);
        }
        if (lNd998w.zPJpxWz()) {
            u3cm2auv.LNd998w.eszJ2B0a(spannableStringBuilder, new BackgroundColorSpan(lNd998w.eszJ2B0a()), i10, i11, 33);
        }
        if (lNd998w.zDWsfFRp() != null) {
            u3cm2auv.LNd998w.eszJ2B0a(spannableStringBuilder, new TypefaceSpan(lNd998w.zDWsfFRp()), i10, i11, 33);
        }
        int iOsx7Pl0E = lNd998w.osx7Pl0E();
        if (iOsx7Pl0E == 1) {
            u3cm2auv.LNd998w.eszJ2B0a(spannableStringBuilder, new AbsoluteSizeSpan((int) lNd998w.ivfTYNl(), true), i10, i11, 33);
        } else if (iOsx7Pl0E == 2) {
            u3cm2auv.LNd998w.eszJ2B0a(spannableStringBuilder, new RelativeSizeSpan(lNd998w.ivfTYNl()), i10, i11, 33);
        } else if (iOsx7Pl0E == 3) {
            u3cm2auv.LNd998w.eszJ2B0a(spannableStringBuilder, new RelativeSizeSpan(lNd998w.ivfTYNl() / 100.0f), i10, i11, 33);
        }
        if (lNd998w.aXYSYCVY()) {
            spannableStringBuilder.setSpan(new u3cm2auv.MY3jR(), i10, i11, 33);
        }
    }

    public static int jAM6dcNA(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                O5Z56VT6.rjljd6i("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    public static void mTWLV(String str, N1vNRFSd n1vNRFSd) {
        Matcher matcher = aXYSYCVY.matcher(str);
        while (matcher.find()) {
            String str2 = (String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1));
            String str3 = (String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    rtsRj(str3, n1vNRFSd);
                } else if ("align".equals(str2)) {
                    n1vNRFSd.zDWsfFRp = bsO5Vo(str3);
                } else if ("position".equals(str2)) {
                    n84TFkA9(str3, n1vNRFSd);
                } else if ("size".equals(str2)) {
                    n1vNRFSd.zPJpxWz = HicDZW.aXYSYCVY(str3);
                } else if ("vertical".equals(str2)) {
                    n1vNRFSd.qLLw0g = sMxPLer(str3);
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb2.append("Unknown cue setting ");
                    sb2.append(str2);
                    sb2.append(SFMiYa.COLON);
                    sb2.append(str3);
                    O5Z56VT6.rjljd6i("WebvttCueParser", sb2.toString());
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                O5Z56VT6.rjljd6i("WebvttCueParser", strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    public static void n84TFkA9(String str, N1vNRFSd n1vNRFSd) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            n1vNRFSd.rjljd6i = oyaOvpOs(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        n1vNRFSd.oZ7qYn = HicDZW.aXYSYCVY(str);
    }

    public static List oZ7qYn(List list, String str, RFQ3AA8 rfq3aa8) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            ohz1s7.LNd998w lNd998w = (ohz1s7.LNd998w) list.get(i10);
            int iOZ7qYn = lNd998w.oZ7qYn(str, rfq3aa8.eszJ2B0a, rfq3aa8.zDWsfFRp, rfq3aa8.eLbhX59K);
            if (iOZ7qYn > 0) {
                arrayList.add(new LNd998w(iOZ7qYn, lNd998w));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int osx7Pl0E(String str, int i10) {
        int iIndexOf = str.indexOf(62, i10);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    public static int oyaOvpOs(String str) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1842484672:
                if (str.equals("line-left")) {
                    b10 = 0;
                }
                break;
            case -1364013995:
                if (str.equals(gVZkz.UPcpAvSVcE)) {
                    b10 = 1;
                }
                break;
            case -1276788989:
                if (str.equals("line-right")) {
                    b10 = 2;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    b10 = 3;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    b10 = 4;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    b10 = 5;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 5:
                return 0;
            case 1:
            case 3:
                return 1;
            case 2:
            case 4:
                return 2;
            default:
                O5Z56VT6.rjljd6i("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    public static ce98vs.AAnYcst q1ORKN(CharSequence charSequence) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.eLbhX59K = charSequence;
        return n1vNRFSd.dUI84().eszJ2B0a();
    }

    public static boolean qLLw0g(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    public static SpannedString rJCQt16(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < str2.length()) {
            char cCharAt = str2.charAt(i10);
            if (cCharAt == '&') {
                i10++;
                int iIndexOf = str2.indexOf(59, i10);
                int iIndexOf2 = str2.indexOf(32, i10);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    aXYSYCVY(str2.substring(i10, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i10 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i10++;
            } else {
                int iOsx7Pl0E = i10 + 1;
                if (iOsx7Pl0E < str2.length()) {
                    boolean z10 = str2.charAt(iOsx7Pl0E) == '/';
                    iOsx7Pl0E = osx7Pl0E(str2, iOsx7Pl0E);
                    int i11 = iOsx7Pl0E - 2;
                    boolean z11 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z10 ? 2 : 1);
                    if (!z11) {
                        i11 = iOsx7Pl0E - 1;
                    }
                    String strSubstring = str2.substring(i12, i11);
                    if (!strSubstring.trim().isEmpty()) {
                        String strZPJpxWz = zPJpxWz(strSubstring);
                        if (qLLw0g(strZPJpxWz)) {
                            if (z10) {
                                while (!arrayDeque.isEmpty()) {
                                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) arrayDeque.pop();
                                    zDWsfFRp(str, rfq3aa8, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new AAnYcst(rfq3aa8, spannableStringBuilder.length()));
                                    }
                                    if (rfq3aa8.eszJ2B0a.equals(strZPJpxWz)) {
                                        break;
                                    }
                                }
                            } else if (!z11) {
                                arrayDeque.push(RFQ3AA8.eszJ2B0a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i10 = iOsx7Pl0E;
            }
        }
        while (!arrayDeque.isEmpty()) {
            zDWsfFRp(str, (RFQ3AA8) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        zDWsfFRp(str, RFQ3AA8.aXYSYCVY(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static int rjljd6i(List list, String str, RFQ3AA8 rfq3aa8) {
        List listOZ7qYn = oZ7qYn(list, str, rfq3aa8);
        for (int i10 = 0; i10 < listOZ7qYn.size(); i10++) {
            ohz1s7.LNd998w lNd998w = ((LNd998w) listOZ7qYn.get(i10)).vo5p9AUA;
            if (lNd998w.dUI84() != -1) {
                return lNd998w.dUI84();
            }
        }
        return -1;
    }

    public static void rtsRj(String str, N1vNRFSd n1vNRFSd) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            n1vNRFSd.dUI84 = jAM6dcNA(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE)) {
            n1vNRFSd.ivfTYNl = HicDZW.aXYSYCVY(str);
            n1vNRFSd.osx7Pl0E = 0;
        } else {
            n1vNRFSd.ivfTYNl = Integer.parseInt(str);
            n1vNRFSd.osx7Pl0E = 1;
        }
    }

    public static int sMxPLer(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        O5Z56VT6.rjljd6i("WebvttCueParser", str.length() != 0 ? "Invalid 'vertical' value: ".concat(str) : new String("Invalid 'vertical' value: "));
        return Integer.MIN_VALUE;
    }

    public static ohz1s7.N1vNRFSd uTIfLNK0(String str, Matcher matcher, ZKBAd zKBAd, List list) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        try {
            n1vNRFSd.eszJ2B0a = HicDZW.eLbhX59K((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1)));
            n1vNRFSd.aXYSYCVY = HicDZW.eLbhX59K((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2)));
            mTWLV((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(3)), n1vNRFSd);
            StringBuilder sb2 = new StringBuilder();
            String strMTWLV = zKBAd.mTWLV();
            while (!TextUtils.isEmpty(strMTWLV)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strMTWLV.trim());
                strMTWLV = zKBAd.mTWLV();
            }
            n1vNRFSd.eLbhX59K = rJCQt16(str, sb2.toString(), list);
            return n1vNRFSd.eszJ2B0a();
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(matcher.group());
            O5Z56VT6.rjljd6i("WebvttCueParser", strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    public static ohz1s7.N1vNRFSd uYRSwDm(ZKBAd zKBAd, List list) {
        String strMTWLV = zKBAd.mTWLV();
        if (strMTWLV == null) {
            return null;
        }
        Pattern pattern = eszJ2B0a;
        Matcher matcher = pattern.matcher(strMTWLV);
        if (matcher.matches()) {
            return uTIfLNK0(null, matcher, zKBAd, list);
        }
        String strMTWLV2 = zKBAd.mTWLV();
        if (strMTWLV2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strMTWLV2);
        if (matcher2.matches()) {
            return uTIfLNK0(strMTWLV.trim(), matcher2, zKBAd, list);
        }
        return null;
    }

    public static ce98vs.AAnYcst.C0786AAnYcst yxejkub(String str) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        mTWLV(str, n1vNRFSd);
        return n1vNRFSd.dUI84();
    }

    public static void zDWsfFRp(String str, RFQ3AA8 rfq3aa8, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i10 = rfq3aa8.aXYSYCVY;
        int length = spannableStringBuilder.length();
        String str2 = rfq3aa8.eszJ2B0a;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i10, length, 33);
                break;
            case "c":
                eszJ2B0a(spannableStringBuilder, rfq3aa8.zDWsfFRp, i10, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
                break;
            case "ruby":
                eLbhX59K(spannableStringBuilder, str, rfq3aa8, list, list2);
                break;
            default:
                return;
        }
        List listOZ7qYn = oZ7qYn(list2, str, rfq3aa8);
        for (int i11 = 0; i11 < listOZ7qYn.size(); i11++) {
            ivfTYNl(spannableStringBuilder, ((LNd998w) listOZ7qYn.get(i11)).vo5p9AUA, i10, length);
        }
    }

    public static String zPJpxWz(String str) {
        String strTrim = str.trim();
        t3jmd7k.MY3jR.eszJ2B0a(!strTrim.isEmpty());
        return YcaGN.gGesuy64(strTrim, "[ \\.]")[0];
    }
}
