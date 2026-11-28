package irvr1b;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.impl.IMpOqqn;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import hby71.NwCF.cGjUweLtXwkulA;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public static final JQAVH[] dUI84;
    public static final String[] eLbhX59K = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, "IFD"};
    public static final JQAVH[] ivfTYNl;
    public static final JQAVH[] oZ7qYn;
    public static final JQAVH[] osx7Pl0E;
    public static final String qLLw0g;
    public static final JQAVH[][] rjljd6i;
    public static final JQAVH[] zDWsfFRp;
    public static final HashSet zPJpxWz;
    public final ByteOrder aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final ByteOrder aXYSYCVY;
        public final List eszJ2B0a = Collections.list(new C1459AAnYcst());
        public static final Pattern eLbhX59K = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final Pattern zDWsfFRp = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final Pattern ivfTYNl = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        public static final List osx7Pl0E = Collections.list(new MY3jR());

        /* JADX INFO: renamed from: irvr1b.GU39Hcg$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1459AAnYcst implements Enumeration {
            public int eszJ2B0a = 0;

            public C1459AAnYcst() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Map nextElement() {
                this.eszJ2B0a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.eszJ2B0a < GU39Hcg.rjljd6i.length;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Enumeration {
            public int eszJ2B0a = 0;

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public HashMap nextElement() {
                HashMap map = new HashMap();
                for (JQAVH jqavh : GU39Hcg.rjljd6i[this.eszJ2B0a]) {
                    map.put(jqavh.aXYSYCVY, jqavh);
                }
                this.eszJ2B0a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.eszJ2B0a < GU39Hcg.rjljd6i.length;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements Enumeration {
            public final Enumeration eszJ2B0a;

            public RFQ3AA8() {
                this.eszJ2B0a = Collections.enumeration(AAnYcst.this.eszJ2B0a);
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Map nextElement() {
                return new HashMap((Map) this.eszJ2B0a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.eszJ2B0a.hasMoreElements();
            }
        }

        public AAnYcst(ByteOrder byteOrder) {
            this.aXYSYCVY = byteOrder;
        }

        public static Pair aXYSYCVY(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair pairAXYSYCVY = aXYSYCVY(strArrSplit[0]);
                if (((Integer) pairAXYSYCVY.first).intValue() == 2) {
                    return pairAXYSYCVY;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair pairAXYSYCVY2 = aXYSYCVY(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairAXYSYCVY2.first).equals(pairAXYSYCVY.first) || ((Integer) pairAXYSYCVY2.second).equals(pairAXYSYCVY.first)) ? ((Integer) pairAXYSYCVY.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairAXYSYCVY.second).intValue() == -1 || !(((Integer) pairAXYSYCVY2.first).equals(pairAXYSYCVY.second) || ((Integer) pairAXYSYCVY2.second).equals(pairAXYSYCVY.second))) ? -1 : ((Integer) pairAXYSYCVY.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairAXYSYCVY = new Pair(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairAXYSYCVY = new Pair(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairAXYSYCVY;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        if (j10 < 0 || j10 > 65535) {
                            return j10 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                        }
                        return new Pair(3, 4);
                    } catch (NumberFormatException unused) {
                        Double.parseDouble(str);
                        return new Pair(12, -1);
                    }
                } catch (NumberFormatException unused2) {
                    return new Pair(2, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= 2147483647L && j12 <= 2147483647L) {
                            return new Pair(10, 5);
                        }
                        return new Pair(5, -1);
                    }
                    return new Pair(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair(2, -1);
        }

        public AAnYcst dUI84(IMpOqqn iMpOqqn) {
            int i10;
            if (iMpOqqn == IMpOqqn.UNKNOWN) {
                return this;
            }
            int i11 = MY3jR.eszJ2B0a[iMpOqqn.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else {
                if (i11 != 3) {
                    BcXKTU.q1ORKN("ExifData", "Unknown flash state: " + iMpOqqn);
                    return this;
                }
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                eLbhX59K("LightSource", String.valueOf(4));
            }
            return eLbhX59K("Flash", String.valueOf(i10));
        }

        public AAnYcst eLbhX59K(String str, String str2) {
            ivfTYNl(str, str2, this.eszJ2B0a);
            return this;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Switch 'out' block B:44:0x0146 for B:65:0x0195 already processed. Defaulting to fallback option. */
        public final void ivfTYNl(String str, String str2, List list) {
            int i10;
            int i11;
            AAnYcst aAnYcst = this;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = zDWsfFRp.matcher(strReplaceAll).find();
                boolean zFind2 = ivfTYNl.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    BcXKTU.q1ORKN("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, p497q7.SFMiYa.COLON);
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            String str4 = str3;
            int i12 = 2;
            int i13 = 1;
            if (strReplaceAll != null && GU39Hcg.zPJpxWz.contains(str4)) {
                if (str4.equals("GPSTimeStamp")) {
                    Matcher matcher = eLbhX59K.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        BcXKTU.q1ORKN("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                        return;
                    }
                    strReplaceAll = Integer.parseInt((String) wodoxfe.HicDZW.dUI84(matcher.group(1))) + "/1," + Integer.parseInt((String) wodoxfe.HicDZW.dUI84(matcher.group(2))) + "/1," + Integer.parseInt((String) wodoxfe.HicDZW.dUI84(matcher.group(3))) + "/1";
                } else {
                    try {
                        strReplaceAll = new VVpVRy(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e10) {
                        BcXKTU.uTIfLNK0("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll, e10);
                        return;
                    }
                }
            }
            int i14 = 0;
            while (i14 < GU39Hcg.rjljd6i.length) {
                JQAVH jqavh = (JQAVH) ((HashMap) osx7Pl0E.get(i14)).get(str4);
                if (jqavh == null) {
                    i10 = i13;
                } else {
                    if (strReplaceAll != null) {
                        Pair pairAXYSYCVY = aXYSYCVY(strReplaceAll);
                        int i15 = -1;
                        if (jqavh.eLbhX59K == ((Integer) pairAXYSYCVY.first).intValue() || jqavh.eLbhX59K == ((Integer) pairAXYSYCVY.second).intValue()) {
                            i11 = jqavh.eLbhX59K;
                        } else {
                            int i16 = jqavh.zDWsfFRp;
                            if (i16 == -1 || !(i16 == ((Integer) pairAXYSYCVY.first).intValue() || jqavh.zDWsfFRp == ((Integer) pairAXYSYCVY.second).intValue())) {
                                i11 = jqavh.eLbhX59K;
                                if (i11 == i13 || i11 == 7 || i11 == i12) {
                                }
                            } else {
                                i11 = jqavh.zDWsfFRp;
                            }
                        }
                        String str5 = "/";
                        switch (i11) {
                            case 1:
                                i10 = i13;
                                ((Map) list.get(i14)).put(str4, W7Cnq5.eszJ2B0a(strReplaceAll));
                                continue;
                            case 2:
                            case 7:
                                i10 = i13;
                                ((Map) list.get(i14)).put(str4, W7Cnq5.ivfTYNl(strReplaceAll));
                                continue;
                            case 3:
                                i10 = i13;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                                    iArr[i17] = Integer.parseInt(strArrSplit[i17]);
                                }
                                ((Map) list.get(i14)).put(str4, W7Cnq5.rjljd6i(iArr, aAnYcst.aXYSYCVY));
                                continue;
                            case 4:
                                i10 = i13;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i18 = 0; i18 < strArrSplit2.length; i18++) {
                                    jArr[i18] = Long.parseLong(strArrSplit2[i18]);
                                }
                                ((Map) list.get(i14)).put(str4, W7Cnq5.dUI84(jArr, aAnYcst.aXYSYCVY));
                                continue;
                            case 5:
                                i10 = i13;
                                int i19 = -1;
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                VVpVRy[] vVpVRyArr = new VVpVRy[strArrSplit3.length];
                                int i20 = 0;
                                while (i20 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i20].split("/", i19);
                                    vVpVRyArr[i20] = new VVpVRy((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i10]));
                                    i20++;
                                    i19 = -1;
                                }
                                aAnYcst = this;
                                ((Map) list.get(i14)).put(str4, W7Cnq5.oZ7qYn(vVpVRyArr, aAnYcst.aXYSYCVY));
                                continue;
                            case 9:
                                i10 = i13;
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i21 = 0; i21 < strArrSplit5.length; i21++) {
                                    iArr2[i21] = Integer.parseInt(strArrSplit5[i21]);
                                }
                                ((Map) list.get(i14)).put(str4, W7Cnq5.eLbhX59K(iArr2, aAnYcst.aXYSYCVY));
                                continue;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                VVpVRy[] vVpVRyArr2 = new VVpVRy[strArrSplit6.length];
                                int i22 = 0;
                                while (i22 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i22].split(str5, i15);
                                    int i23 = i13;
                                    vVpVRyArr2[i22] = new VVpVRy((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i23]));
                                    i22++;
                                    i13 = i23;
                                    str5 = str5;
                                    i15 = -1;
                                }
                                i10 = i13;
                                ((Map) list.get(i14)).put(str4, W7Cnq5.zDWsfFRp(vVpVRyArr2, aAnYcst.aXYSYCVY));
                                continue;
                            case 12:
                                String[] strArrSplit8 = strReplaceAll.split(",", -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i24 = 0; i24 < strArrSplit8.length; i24++) {
                                    dArr[i24] = Double.parseDouble(strArrSplit8[i24]);
                                }
                                ((Map) list.get(i14)).put(str4, W7Cnq5.aXYSYCVY(dArr, aAnYcst.aXYSYCVY));
                                break;
                        }
                    } else {
                        ((Map) list.get(i14)).remove(str4);
                    }
                    i10 = i13;
                }
                i14++;
                i13 = i10;
                i12 = 2;
            }
        }

        public AAnYcst oZ7qYn(float f10) {
            return eLbhX59K("FocalLength", new VVpVRy((long) (f10 * 1000.0f), 1000L).toString());
        }

        public AAnYcst osx7Pl0E(long j10) {
            return eLbhX59K(cGjUweLtXwkulA.ahgBM, String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)));
        }

        public AAnYcst q1ORKN(float f10) {
            return eLbhX59K("FNumber", String.valueOf(f10));
        }

        public AAnYcst qLLw0g(int i10) {
            return eLbhX59K("SensitivityType", String.valueOf(3)).eLbhX59K("PhotographicSensitivity", String.valueOf(Math.min(65535, i10)));
        }

        public AAnYcst rjljd6i(int i10) {
            return eLbhX59K("ImageLength", String.valueOf(i10));
        }

        public AAnYcst uTIfLNK0(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                BcXKTU.q1ORKN("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return eLbhX59K("Orientation", String.valueOf(i11));
        }

        public AAnYcst uYRSwDm(RFQ3AA8 rfq3aa8) {
            String strValueOf;
            int iOrdinal = rfq3aa8.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            return eLbhX59K("WhiteBalance", strValueOf);
        }

        public final void zDWsfFRp(String str, String str2, List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Map) it2.next()).containsKey(str)) {
                    return;
                }
            }
            ivfTYNl(str, str2, list);
        }

        public AAnYcst zPJpxWz(int i10) {
            return eLbhX59K("ImageWidth", String.valueOf(i10));
        }

        public GU39Hcg eszJ2B0a() {
            ArrayList list = Collections.list(new RFQ3AA8());
            if (!((Map) list.get(1)).isEmpty()) {
                zDWsfFRp("ExposureProgram", String.valueOf(0), list);
                zDWsfFRp("ExifVersion", "0230", list);
                zDWsfFRp(YXAkFhvmrjl.BetrqGUcgPp, GU39Hcg.qLLw0g, list);
                zDWsfFRp("MeteringMode", String.valueOf(0), list);
                zDWsfFRp("LightSource", String.valueOf(0), list);
                zDWsfFRp("FlashpixVersion", "0100", list);
                zDWsfFRp("FocalPlaneResolutionUnit", String.valueOf(2), list);
                zDWsfFRp("FileSource", String.valueOf(3), list);
                zDWsfFRp("SceneType", String.valueOf(1), list);
                zDWsfFRp("CustomRendered", String.valueOf(0), list);
                zDWsfFRp("SceneCaptureType", String.valueOf(0), list);
                zDWsfFRp("Contrast", String.valueOf(0), list);
                zDWsfFRp("Saturation", String.valueOf(0), list);
                zDWsfFRp("Sharpness", String.valueOf(0), list);
            }
            if (!((Map) list.get(2)).isEmpty()) {
                zDWsfFRp("GPSVersionID", "2300", list);
                zDWsfFRp("GPSSpeedRef", "K", list);
                zDWsfFRp("GPSTrackRef", "T", list);
                zDWsfFRp("GPSImgDirectionRef", "T", list);
                zDWsfFRp("GPSDestBearingRef", "T", list);
                zDWsfFRp("GPSDestDistanceRef", "K", list);
            }
            return new GU39Hcg(this.aXYSYCVY, list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[IMpOqqn.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[IMpOqqn.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[IMpOqqn.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[IMpOqqn.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        AUTO,
        MANUAL
    }

    public GU39Hcg(ByteOrder byteOrder, List list) {
        wodoxfe.HicDZW.zPJpxWz(list.size() == rjljd6i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.aXYSYCVY = byteOrder;
        this.eszJ2B0a = list;
    }

    public static AAnYcst aXYSYCVY() {
        return new AAnYcst(ByteOrder.BIG_ENDIAN).eLbhX59K("Orientation", String.valueOf(1)).eLbhX59K("XResolution", "72/1").eLbhX59K("YResolution", "72/1").eLbhX59K("ResolutionUnit", String.valueOf(2)).eLbhX59K("YCbCrPositioning", String.valueOf(1)).eLbhX59K("Make", Build.MANUFACTURER).eLbhX59K("Model", Build.MODEL);
    }

    public static GU39Hcg eLbhX59K(androidx.camera.core.LNd998w lNd998w, int i10) {
        AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
        if (lNd998w.nCkWf() != null) {
            lNd998w.nCkWf().zDWsfFRp(aAnYcstAXYSYCVY);
        }
        aAnYcstAXYSYCVY.uTIfLNK0(i10);
        return aAnYcstAXYSYCVY.zPJpxWz(lNd998w.getWidth()).rjljd6i(lNd998w.getHeight()).eszJ2B0a();
    }

    public ByteOrder ivfTYNl() {
        return this.aXYSYCVY;
    }

    public Map zDWsfFRp(int i10) {
        wodoxfe.HicDZW.eLbhX59K(i10, 0, rjljd6i.length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return (Map) this.eszJ2B0a.get(i10);
    }

    static {
        JQAVH jqavh = new JQAVH("ImageWidth", 256, 3, 4);
        JQAVH jqavh2 = new JQAVH("ImageLength", 257, 3, 4);
        JQAVH jqavh3 = new JQAVH("Make", 271, 2);
        JQAVH jqavh4 = new JQAVH("Model", 272, 2);
        JQAVH jqavh5 = new JQAVH("Orientation", 274, 3);
        JQAVH jqavh6 = new JQAVH("XResolution", 282, 5);
        JQAVH jqavh7 = new JQAVH("YResolution", p497q7.SFMiYa.FINISH_ACTIVITY, 5);
        JQAVH jqavh8 = new JQAVH("ResolutionUnit", 296, 3);
        JQAVH jqavh9 = new JQAVH("Software", 305, 2);
        JQAVH jqavh10 = new JQAVH("DateTime", 306, 2);
        JQAVH jqavh11 = new JQAVH("YCbCrPositioning", 531, 3);
        JQAVH jqavh12 = new JQAVH("SubIFDPointer", 330, 4);
        JQAVH jqavh13 = new JQAVH("ExifIFDPointer", 34665, 4);
        String str = DxFIWmn.qPL;
        JQAVH[] jqavhArr = {jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7, jqavh8, jqavh9, jqavh10, jqavh11, jqavh12, jqavh13, new JQAVH(str, 34853, 4)};
        zDWsfFRp = jqavhArr;
        JQAVH[] jqavhArr2 = {new JQAVH("ExposureTime", 33434, 5), new JQAVH("FNumber", 33437, 5), new JQAVH("ExposureProgram", 34850, 3), new JQAVH("PhotographicSensitivity", 34855, 3), new JQAVH("SensitivityType", 34864, 3), new JQAVH("ExifVersion", 36864, 2), new JQAVH("DateTimeOriginal", 36867, 2), new JQAVH("DateTimeDigitized", 36868, 2), new JQAVH("ComponentsConfiguration", 37121, 7), new JQAVH("ShutterSpeedValue", 37377, 10), new JQAVH("ApertureValue", 37378, 5), new JQAVH("BrightnessValue", 37379, 10), new JQAVH("ExposureBiasValue", 37380, 10), new JQAVH("MaxApertureValue", 37381, 5), new JQAVH("MeteringMode", 37383, 3), new JQAVH("LightSource", 37384, 3), new JQAVH("Flash", 37385, 3), new JQAVH("FocalLength", 37386, 5), new JQAVH("SubSecTime", 37520, 2), new JQAVH("SubSecTimeOriginal", 37521, 2), new JQAVH("SubSecTimeDigitized", 37522, 2), new JQAVH("FlashpixVersion", 40960, 7), new JQAVH("ColorSpace", 40961, 3), new JQAVH("PixelXDimension", 40962, 3, 4), new JQAVH("PixelYDimension", 40963, 3, 4), new JQAVH("InteroperabilityIFDPointer", 40965, 4), new JQAVH("FocalPlaneResolutionUnit", 41488, 3), new JQAVH("SensingMethod", 41495, 3), new JQAVH("FileSource", 41728, 7), new JQAVH("SceneType", 41729, 7), new JQAVH("CustomRendered", 41985, 3), new JQAVH("ExposureMode", 41986, 3), new JQAVH("WhiteBalance", 41987, 3), new JQAVH("SceneCaptureType", 41990, 3), new JQAVH("Contrast", 41992, 3), new JQAVH("Saturation", 41993, 3), new JQAVH("Sharpness", 41994, 3)};
        ivfTYNl = jqavhArr2;
        JQAVH[] jqavhArr3 = {new JQAVH("GPSVersionID", 0, 1), new JQAVH("GPSLatitudeRef", 1, 2), new JQAVH("GPSLatitude", 2, 5, 10), new JQAVH("GPSLongitudeRef", 3, 2), new JQAVH("GPSLongitude", 4, 5, 10), new JQAVH("GPSAltitudeRef", 5, 1), new JQAVH("GPSAltitude", 6, 5), new JQAVH("GPSTimeStamp", 7, 5), new JQAVH("GPSSpeedRef", 12, 2), new JQAVH("GPSTrackRef", 14, 2), new JQAVH("GPSImgDirectionRef", 16, 2), new JQAVH("GPSDestBearingRef", 23, 2), new JQAVH("GPSDestDistanceRef", 25, 2)};
        osx7Pl0E = jqavhArr3;
        dUI84 = new JQAVH[]{new JQAVH("SubIFDPointer", 330, 4), new JQAVH("ExifIFDPointer", 34665, 4), new JQAVH(str, 34853, 4), new JQAVH("InteroperabilityIFDPointer", 40965, 4)};
        JQAVH[] jqavhArr4 = {new JQAVH("InteroperabilityIndex", 1, 2)};
        oZ7qYn = jqavhArr4;
        rjljd6i = new JQAVH[][]{jqavhArr, jqavhArr2, jqavhArr3, jqavhArr4};
        zPJpxWz = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
        qLLw0g = new String(new byte[]{1, 2, 3, 0}, StandardCharsets.UTF_8);
    }
}
