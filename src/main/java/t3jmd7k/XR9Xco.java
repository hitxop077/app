package t3jmd7k;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XR9Xco {
    public static final ArrayList eszJ2B0a = new ArrayList();
    public static final Pattern aXYSYCVY = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public int eszJ2B0a() {
            int i10 = this.aXYSYCVY;
            if (i10 == 2) {
                return 10;
            }
            if (i10 == 5) {
                return 11;
            }
            if (i10 == 29) {
                return 12;
            }
            if (i10 == 42) {
                return 16;
            }
            if (i10 != 22) {
                return i10 != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    public static String aXYSYCVY(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : YcaGN.jwHWK(str)) {
            String strIvfTYNl = ivfTYNl(str2);
            if (strIvfTYNl != null && q1ORKN(strIvfTYNl)) {
                return strIvfTYNl;
            }
        }
        return null;
    }

    public static MY3jR dUI84(String str) {
        Matcher matcher = aXYSYCVY.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new MY3jR(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String eLbhX59K(String str) {
        ArrayList arrayList = eszJ2B0a;
        if (arrayList.size() <= 0) {
            return null;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(arrayList.get(0));
        throw null;
    }

    public static boolean eszJ2B0a(String str, String str2) {
        MY3jR mY3jRDUI84;
        int iEszJ2B0a;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (mY3jRDUI84 = dUI84(str2)) == null || (iEszJ2B0a = mY3jRDUI84.eszJ2B0a()) == 0 || iEszJ2B0a == 16) ? false : true;
            default:
                return false;
        }
    }

    public static String ivfTYNl(String str) {
        MY3jR mY3jRDUI84;
        String strOsx7Pl0E = null;
        if (str == null) {
            return null;
        }
        String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(str.trim());
        if (strIvfTYNl.startsWith("avc1") || strIvfTYNl.startsWith("avc3")) {
            return "video/avc";
        }
        if (strIvfTYNl.startsWith("hev1") || strIvfTYNl.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strIvfTYNl.startsWith("dvav") || strIvfTYNl.startsWith("dva1") || strIvfTYNl.startsWith("dvhe") || strIvfTYNl.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strIvfTYNl.startsWith("av01")) {
            return "video/av01";
        }
        if (strIvfTYNl.startsWith("vp9") || strIvfTYNl.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strIvfTYNl.startsWith("vp8") || strIvfTYNl.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strIvfTYNl.startsWith("mp4a")) {
            if (strIvfTYNl.startsWith("mp4a.") && (mY3jRDUI84 = dUI84(strIvfTYNl)) != null) {
                strOsx7Pl0E = osx7Pl0E(mY3jRDUI84.eszJ2B0a);
            }
            return strOsx7Pl0E == null ? "audio/mp4a-latm" : strOsx7Pl0E;
        }
        if (strIvfTYNl.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strIvfTYNl.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strIvfTYNl.startsWith("ac-3") || strIvfTYNl.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strIvfTYNl.startsWith("ec-3") || strIvfTYNl.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strIvfTYNl.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strIvfTYNl.startsWith("ac-4") || strIvfTYNl.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strIvfTYNl.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (strIvfTYNl.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        if (strIvfTYNl.startsWith("dtsh") || strIvfTYNl.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strIvfTYNl.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strIvfTYNl.startsWith("opus")) {
            return "audio/opus";
        }
        if (strIvfTYNl.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strIvfTYNl.startsWith("flac")) {
            return "audio/flac";
        }
        if (strIvfTYNl.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (strIvfTYNl.startsWith("wvtt")) {
            return "text/vtt";
        }
        if (strIvfTYNl.contains("cea708")) {
            return "application/cea-708";
        }
        return (strIvfTYNl.contains("eia608") || strIvfTYNl.contains("cea608")) ? "application/cea-608" : eLbhX59K(strIvfTYNl);
    }

    public static String mTWLV(String str) {
        str.getClass();
        switch (str) {
            case "audio/x-flac":
                return "audio/flac";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return str;
        }
    }

    public static String oZ7qYn(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static String osx7Pl0E(int i10) {
        if (i10 == 32) {
            return "video/mp4v-es";
        }
        if (i10 == 33) {
            return "video/avc";
        }
        if (i10 == 35) {
            return "video/hevc";
        }
        if (i10 == 64) {
            return "audio/mp4a-latm";
        }
        if (i10 == 163) {
            return "video/wvc1";
        }
        if (i10 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i10 == 165) {
            return "audio/ac3";
        }
        if (i10 == 166) {
            return "audio/eac3";
        }
        switch (i10) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            default:
                switch (i10) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static boolean q1ORKN(String str) {
        return "audio".equals(oZ7qYn(str));
    }

    public static String qLLw0g(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : YcaGN.jwHWK(str)) {
            String strIvfTYNl = ivfTYNl(str2);
            if (strIvfTYNl != null && yxejkub(strIvfTYNl)) {
                return strIvfTYNl;
            }
        }
        return null;
    }

    public static int rjljd6i(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (q1ORKN(str)) {
            return 1;
        }
        if (yxejkub(str)) {
            return 2;
        }
        if (uYRSwDm(str)) {
            return 3;
        }
        if (uTIfLNK0(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return zPJpxWz(str);
    }

    public static boolean uTIfLNK0(String str) {
        return "image".equals(oZ7qYn(str));
    }

    public static boolean uYRSwDm(String str) {
        return "text".equals(oZ7qYn(str)) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean yxejkub(String str) {
        return "video".equals(oZ7qYn(str));
    }

    public static int zDWsfFRp(String str, String str2) {
        MY3jR mY3jRDUI84;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (mY3jRDUI84 = dUI84(str2)) == null) {
                    return 0;
                }
                return mY3jRDUI84.eszJ2B0a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static int zPJpxWz(String str) {
        ArrayList arrayList = eszJ2B0a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(arrayList.get(0));
        throw null;
    }
}
