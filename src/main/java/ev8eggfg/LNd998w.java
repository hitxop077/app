package ev8eggfg;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.DfHk7;
import androidx.camera.core.impl.OhhnIqrf;
import androidx.camera.video.internal.compat.quirk.MediaCodecDefaultDataSpaceQuirk;
import dyzrs.Db8eU7XV;
import dyzrs.Lx1jI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.io.ConstantsKt;
import nuw20tz.AfGFIA;
import nuw20tz.BcXKTU;
import nuw20tz.Wl27nX2;
import p497q7.SFMiYa;
import uek85m.GU39Hcg;
import wodoxfe.HicDZW;
import zp09c.D4KLUvX;
import zp09c.KpPYc30;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final Map eszJ2B0a;

    static {
        HashMap map = new HashMap();
        eszJ2B0a = map;
        HashMap map2 = new HashMap();
        KpPYc30 kpPYc30 = KpPYc30.eszJ2B0a;
        map2.put(1, kpPYc30);
        KpPYc30 kpPYc31 = KpPYc30.zDWsfFRp;
        map2.put(2, kpPYc31);
        KpPYc30 kpPYc32 = KpPYc30.ivfTYNl;
        map2.put(4096, kpPYc32);
        map2.put(8192, kpPYc32);
        HashMap map3 = new HashMap();
        map3.put(1, kpPYc30);
        map3.put(2, kpPYc31);
        map3.put(4096, kpPYc32);
        map3.put(8192, kpPYc32);
        HashMap map4 = new HashMap();
        map4.put(1, kpPYc30);
        map4.put(4, kpPYc31);
        map4.put(4096, kpPYc32);
        map4.put(Integer.valueOf(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE), kpPYc32);
        map4.put(2, kpPYc30);
        map4.put(8, kpPYc31);
        map4.put(8192, kpPYc32);
        map4.put(Integer.valueOf(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE), kpPYc32);
        HashMap map5 = new HashMap();
        map5.put(256, kpPYc31);
        map5.put(Integer.valueOf(ConstantsKt.MINIMUM_BLOCK_SIZE), KpPYc30.aXYSYCVY);
        map.put("video/hevc", map2);
        map.put("video/av01", map3);
        map.put("video/x-vnd.on2.vp9", map4);
        map.put("video/dolby-vision", map5);
    }

    public static KpPYc30 aXYSYCVY(String str, int i10) {
        KpPYc30 kpPYc30;
        Map map = (Map) eszJ2B0a.get(str);
        if (map != null && (kpPYc30 = (KpPYc30) map.get(Integer.valueOf(i10))) != null) {
            return kpPYc30;
        }
        BcXKTU.q1ORKN("VideoConfigUtil", String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i10)));
        return KpPYc30.eszJ2B0a;
    }

    public static D4KLUvX dUI84(D4KLUvX d4KLUvX, boolean z10) {
        if (d4KLUvX.oZ7qYn() != KpPYc30.eszJ2B0a) {
            return d4KLUvX;
        }
        MediaCodecDefaultDataSpaceQuirk mediaCodecDefaultDataSpaceQuirk = (MediaCodecDefaultDataSpaceQuirk) pfa7axje.RFQ3AA8.aXYSYCVY(MediaCodecDefaultDataSpaceQuirk.class);
        if (!z10 || mediaCodecDefaultDataSpaceQuirk == null) {
            return d4KLUvX;
        }
        return d4KLUvX.uTIfLNK0().ivfTYNl(mediaCodecDefaultDataSpaceQuirk.dUI84()).eszJ2B0a();
    }

    public static AAnYcst eLbhX59K(Db8eU7XV db8eU7XV, Range range) {
        Range range2 = Wl27nX2.rJCQt16;
        int iIntValue = range2.equals(range) ? 30 : ((Integer) range.getUpper()).intValue();
        int iZDWsfFRp = db8eU7XV.zDWsfFRp() != 0 ? db8eU7XV.zDWsfFRp() : iIntValue;
        Locale locale = Locale.ENGLISH;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(iZDWsfFRp);
        boolean zEquals = range2.equals(range);
        Object obj = range;
        if (zEquals) {
            obj = "<UNSPECIFIED>";
        }
        BcXKTU.eszJ2B0a("VideoConfigUtil", String.format(locale, "Resolved capture/encode frame rate %dfps/%dfps, [Expected operating range: %s]", numValueOf, numValueOf2, obj));
        return new AAnYcst(iIntValue, iZDWsfFRp);
    }

    public static String eszJ2B0a(AfGFIA afGFIA) {
        int iAXYSYCVY = afGFIA.aXYSYCVY();
        if (iAXYSYCVY == 1) {
            return "video/avc";
        }
        if (iAXYSYCVY == 3 || iAXYSYCVY == 4 || iAXYSYCVY == 5) {
            return "video/hevc";
        }
        if (iAXYSYCVY == 6) {
            return "video/dolby-vision";
        }
        throw new UnsupportedOperationException("Unsupported dynamic range: " + afGFIA + "\nNo supported default mime type available.");
    }

    public static W7Cnq5 ivfTYNl(Lx1jI lx1jI, AfGFIA afGFIA, GU39Hcg gU39Hcg) {
        OhhnIqrf.RFQ3AA8 rfq3aa8;
        HicDZW.zPJpxWz(afGFIA.ivfTYNl(), "Dynamic range must be a fully specified dynamic range [provided dynamic range: " + afGFIA + "]");
        String strOsx7Pl0E = Lx1jI.osx7Pl0E(lx1jI.eLbhX59K());
        if (gU39Hcg != null) {
            Set setELbhX59K = xaz9o.AAnYcst.eLbhX59K(afGFIA);
            Set setAXYSYCVY = xaz9o.AAnYcst.aXYSYCVY(afGFIA);
            Iterator it2 = gU39Hcg.ivfTYNl().iterator();
            while (true) {
                if (it2.hasNext()) {
                    rfq3aa8 = (OhhnIqrf.RFQ3AA8) it2.next();
                    if (setELbhX59K.contains(Integer.valueOf(rfq3aa8.dUI84())) && setAXYSYCVY.contains(Integer.valueOf(rfq3aa8.aXYSYCVY()))) {
                        String strRjljd6i = rfq3aa8.rjljd6i();
                        if (Objects.equals(strOsx7Pl0E, strRjljd6i)) {
                            BcXKTU.eszJ2B0a("VideoConfigUtil", "MediaSpec video mime matches EncoderProfiles. Using EncoderProfiles to derive VIDEO settings [mime type: " + strOsx7Pl0E + "]");
                        } else if (lx1jI.eLbhX59K() == -1) {
                            BcXKTU.eszJ2B0a("VideoConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using CamcorderProfile to derive VIDEO settings [mime type: " + strOsx7Pl0E + ", dynamic range: " + afGFIA + "]");
                        }
                        strOsx7Pl0E = strRjljd6i;
                    }
                } else {
                    rfq3aa8 = null;
                }
            }
        } else {
            rfq3aa8 = null;
        }
        if (rfq3aa8 == null) {
            if (lx1jI.eLbhX59K() == -1) {
                strOsx7Pl0E = eszJ2B0a(afGFIA);
            }
            if (gU39Hcg == null) {
                BcXKTU.eszJ2B0a("VideoConfigUtil", "No EncoderProfiles present. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strOsx7Pl0E + ", dynamic range: " + afGFIA + "]");
            } else {
                BcXKTU.eszJ2B0a("VideoConfigUtil", "No video EncoderProfile is compatible with requested output format and dynamic range. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strOsx7Pl0E + ", dynamic range: " + afGFIA + "]");
            }
        }
        W7Cnq5.MY3jR mY3jRELbhX59K = W7Cnq5.eLbhX59K(strOsx7Pl0E);
        if (rfq3aa8 != null) {
            mY3jRELbhX59K.eLbhX59K(rfq3aa8);
        }
        return mY3jRELbhX59K.aXYSYCVY();
    }

    public static int osx7Pl0E(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Range range) {
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue() * new Rational(i13, i14).doubleValue() * new Rational(i15, i16).doubleValue() * new Rational(i17, i18).doubleValue());
        String str = BcXKTU.osx7Pl0E("VideoConfigUtil") ? String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(iDoubleValue)) : "";
        if (!Db8eU7XV.eszJ2B0a.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            int iIntValue = num.intValue();
            if (BcXKTU.osx7Pl0E("VideoConfigUtil")) {
                str = str + String.format("\nClamped to range %s -> %dbps", range, num);
            }
            iDoubleValue = iIntValue;
        }
        BcXKTU.eszJ2B0a("VideoConfigUtil", str);
        return iDoubleValue;
    }

    public static D4KLUvX zDWsfFRp(W7Cnq5 w7Cnq5, DfHk7 dfHk7, Db8eU7XV db8eU7XV, Size size, AfGFIA afGFIA, Range range) {
        OhhnIqrf.RFQ3AA8 rfq3aa8ZDWsfFRp = w7Cnq5.zDWsfFRp();
        return (D4KLUvX) (rfq3aa8ZDWsfFRp != null ? new XbU7b(w7Cnq5.eszJ2B0a(), dfHk7, db8eU7XV, size, rfq3aa8ZDWsfFRp, afGFIA, range) : new N1vNRFSd(w7Cnq5.eszJ2B0a(), dfHk7, db8eU7XV, size, afGFIA, range)).get();
    }
}
