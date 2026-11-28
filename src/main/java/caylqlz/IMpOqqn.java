package caylqlz;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.LzHtV;
import com.google.common.collect.UhFXwfhx;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IMpOqqn {
    public static final Pattern eszJ2B0a = Pattern.compile("^\\D?(\\d+)$");
    public static final HashMap aXYSYCVY = new HashMap();
    public static int eLbhX59K = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public AAnYcst(String str, boolean z10, boolean z11) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == AAnYcst.class) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (TextUtils.equals(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eLbhX59K == aAnYcst.eLbhX59K) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.eszJ2B0a.hashCode() + 31) * 31) + (this.aXYSYCVY ? 1231 : 1237)) * 31) + (this.eLbhX59K ? 1231 : 1237);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        MediaCodecInfo aXYSYCVY(int i10);

        boolean eLbhX59K(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean eszJ2B0a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean ivfTYNl();

        int zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements LNd998w {
        public N1vNRFSd() {
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public MediaCodecInfo aXYSYCVY(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public boolean eLbhX59K(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public boolean eszJ2B0a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public boolean ivfTYNl() {
            return false;
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public int zDWsfFRp() {
            return MediaCodecList.getCodecCount();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends Exception {
        private RFQ3AA8(Throwable th2) {
            super("Failed to query underlying media codecs", th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        int eszJ2B0a(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements LNd998w {
        public MediaCodecInfo[] aXYSYCVY;
        public final int eszJ2B0a;

        public XbU7b(boolean z10, boolean z11) {
            this.eszJ2B0a = (z10 || z11) ? 1 : 0;
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public MediaCodecInfo aXYSYCVY(int i10) {
            osx7Pl0E();
            return this.aXYSYCVY[i10];
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public boolean eLbhX59K(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public boolean eszJ2B0a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public boolean ivfTYNl() {
            return true;
        }

        public final void osx7Pl0E() {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new MediaCodecList(this.eszJ2B0a).getCodecInfos();
            }
        }

        @Override // caylqlz.IMpOqqn.LNd998w
        public int zDWsfFRp() {
            osx7Pl0E();
            return this.aXYSYCVY.length;
        }
    }

    public static /* synthetic */ int aXYSYCVY(SFMiYa sFMiYa) {
        String str = sFMiYa.eszJ2B0a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (YcaGN.eszJ2B0a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    public static SFMiYa bsO5Vo() {
        return jAM6dcNA("audio/raw", false, false);
    }

    public static Pair c1pvtY(String str, String[] strArr) {
        if (strArr.length < 4) {
            String strValueOf = String.valueOf(str);
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        int i10 = 1;
        Matcher matcher = eszJ2B0a.matcher(strArr[1]);
        if (!matcher.matches()) {
            String strValueOf2 = String.valueOf(str);
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed HEVC codec string: "));
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                String strValueOf3 = String.valueOf(strGroup);
                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf3) : new String("Unknown HEVC profile string: "));
                return null;
            }
            i10 = 2;
        }
        String str2 = strArr[3];
        Integer numMK94T = mK94T(str2);
        if (numMK94T != null) {
            return new Pair(Integer.valueOf(i10), numMK94T);
        }
        String strValueOf4 = String.valueOf(str2);
        t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf4) : new String("Unknown HEVC level string: "));
        return null;
    }

    public static boolean ceTXybVl(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    public static int d3penA() {
        if (eLbhX59K == -1) {
            int iMax = 0;
            SFMiYa sFMiYaJAM6dcNA = jAM6dcNA("video/avc", false, false);
            if (sFMiYaJAM6dcNA != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrDUI84 = sFMiYaJAM6dcNA.dUI84();
                int length = codecProfileLevelArrDUI84.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(oZ7qYn(codecProfileLevelArrDUI84[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, YcaGN.eszJ2B0a >= 21 ? 345600 : 172800);
            }
            eLbhX59K = iMax;
        }
        return eLbhX59K;
    }

    public static int dUI84(int i10) {
        switch (i10) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i10) {
                            case 30:
                                return 256;
                            case 31:
                                return ConstantsKt.MINIMUM_BLOCK_SIZE;
                            case 32:
                                return RedirectTrail.MAX_SERIALIZED_LEN;
                            default:
                                switch (i10) {
                                    case 40:
                                        return EmiUtil.EMI_PLAN_REQUEST_CODE;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
                                            case 50:
                                                return p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                                            case 51:
                                                return p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    public static Pair eImdmIyv(String str, String[] strArr) {
        if (strArr.length < 3) {
            String strValueOf = String.valueOf(str);
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iYdGaB1bU = ydGaB1bU(i10);
            if (iYdGaB1bU == -1) {
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown VP9 profile: ");
                sb2.append(i10);
                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb2.toString());
                return null;
            }
            int iSgXstV = sgXstV(i11);
            if (iSgXstV != -1) {
                return new Pair(Integer.valueOf(iYdGaB1bU), Integer.valueOf(iSgXstV));
            }
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Unknown VP9 level: ");
            sb3.append(i11);
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb3.toString());
            return null;
        } catch (NumberFormatException unused) {
            String strValueOf2 = String.valueOf(str);
            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf2) : new String("Ignoring malformed VP9 codec string: "));
            return null;
        }
    }

    public static /* synthetic */ int eLbhX59K(SFMiYa sFMiYa) {
        return sFMiYa.eszJ2B0a.startsWith("OMX.google") ? 1 : 0;
    }

    public static boolean eTQUrp(MediaCodecInfo mediaCodecInfo) {
        return YcaGN.eszJ2B0a >= 29 && nyeBEo(mediaCodecInfo);
    }

    public static boolean egsKh(MediaCodecInfo mediaCodecInfo) {
        if (YcaGN.eszJ2B0a >= 29) {
            return ceTXybVl(mediaCodecInfo);
        }
        String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(mediaCodecInfo.getName());
        return (strIvfTYNl.startsWith("omx.google.") || strIvfTYNl.startsWith("c2.android.") || strIvfTYNl.startsWith("c2.google.")) ? false : true;
    }

    public static /* synthetic */ int eszJ2B0a(W7Cnq5 w7Cnq5, Object obj, Object obj2) {
        return w7Cnq5.eszJ2B0a(obj2) - w7Cnq5.eszJ2B0a(obj);
    }

    public static int f4bPf(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    public static boolean fk0tr(MediaCodecInfo mediaCodecInfo, String str) {
        if (YcaGN.eszJ2B0a >= 29) {
            return z3luKc(mediaCodecInfo);
        }
        if (t3jmd7k.XR9Xco.q1ORKN(str)) {
            return true;
        }
        String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(mediaCodecInfo.getName());
        if (strIvfTYNl.startsWith("arc.")) {
            return false;
        }
        return strIvfTYNl.startsWith("omx.google.") || strIvfTYNl.startsWith("omx.ffmpeg.") || (strIvfTYNl.startsWith("omx.sec.") && strIvfTYNl.contains(".sw.")) || strIvfTYNl.equals("omx.qcom.video.decoder.hevcswvdec") || strIvfTYNl.startsWith("c2.android.") || strIvfTYNl.startsWith("c2.google.") || !(strIvfTYNl.startsWith("omx.") || strIvfTYNl.startsWith("c2."));
    }

    public static boolean gA0EO(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static void ivfTYNl(String str, List list) {
        if ("audio/raw".equals(str)) {
            if (YcaGN.eszJ2B0a < 26 && YcaGN.aXYSYCVY.equals("R9") && list.size() == 1 && ((SFMiYa) list.get(0)).eszJ2B0a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(SFMiYa.nyeBEo("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            myMyVU(list, new W7Cnq5() { // from class: caylqlz.XR9Xco
                @Override // caylqlz.IMpOqqn.W7Cnq5
                public final int eszJ2B0a(Object obj) {
                    return IMpOqqn.aXYSYCVY((SFMiYa) obj);
                }
            });
        }
        int i10 = YcaGN.eszJ2B0a;
        if (i10 < 21 && list.size() > 1) {
            String str2 = ((SFMiYa) list.get(0)).eszJ2B0a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                myMyVU(list, new W7Cnq5() { // from class: caylqlz.H8UuVVi
                    @Override // caylqlz.IMpOqqn.W7Cnq5
                    public final int eszJ2B0a(Object obj) {
                        return IMpOqqn.eLbhX59K((SFMiYa) obj);
                    }
                });
            }
        }
        if (i10 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((SFMiYa) list.get(0)).eszJ2B0a)) {
            return;
        }
        list.add((SFMiYa) list.remove(0));
    }

    public static SFMiYa jAM6dcNA(String str, boolean z10, boolean z11) {
        List listRtsRj = rtsRj(str, z10, z11);
        if (listRtsRj.isEmpty()) {
            return null;
        }
        return (SFMiYa) listRtsRj.get(0);
    }

    public static boolean jdF33N(MediaCodecInfo mediaCodecInfo, String str) {
        return YcaGN.eszJ2B0a >= 29 ? gA0EO(mediaCodecInfo) : !fk0tr(mediaCodecInfo, str);
    }

    public static Integer mK94T(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return 128;
            case "H93":
                return Integer.valueOf(ConstantsKt.MINIMUM_BLOCK_SIZE);
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return Integer.valueOf(EmiUtil.EMI_PLAN_REQUEST_CODE);
            case "H123":
                return 8192;
            case "H150":
                return Integer.valueOf(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return Integer.valueOf(RedirectTrail.MAX_SERIALIZED_LEN);
            case "L123":
                return 4096;
            case "L150":
                return Integer.valueOf(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    public static String mTWLV(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    public static void myMyVU(List list, final W7Cnq5 w7Cnq5) {
        Collections.sort(list, new Comparator() { // from class: caylqlz.RkdvoZ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return IMpOqqn.eszJ2B0a(w7Cnq5, obj, obj2);
            }
        });
    }

    public static List n84TFkA9(List list, final LzHtV lzHtV) {
        ArrayList arrayList = new ArrayList(list);
        myMyVU(arrayList, new W7Cnq5() { // from class: caylqlz.LksRT6
            @Override // caylqlz.IMpOqqn.W7Cnq5
            public final int eszJ2B0a(Object obj) {
                return IMpOqqn.zDWsfFRp(lzHtV, (SFMiYa) obj);
            }
        });
        return arrayList;
    }

    public static boolean nyeBEo(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    public static int oZ7qYn(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case ConstantsKt.MINIMUM_BLOCK_SIZE /* 512 */:
                return 921600;
            case RedirectTrail.MAX_SERIALIZED_LEN /* 1024 */:
                return 1310720;
            case EmiUtil.EMI_PLAN_REQUEST_CODE /* 2048 */:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE /* 16384 */:
                return 5652480;
            case p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE /* 32768 */:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    public static int osx7Pl0E(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return ConstantsKt.MINIMUM_BLOCK_SIZE;
            case 10:
                return RedirectTrail.MAX_SERIALIZED_LEN;
            case 11:
                return EmiUtil.EMI_PLAN_REQUEST_CODE;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            case 15:
                return p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[PHI: r16
  0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009c, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9 A[Catch: Exception -> 0x015e, TRY_ENTER, TryCatch #2 {Exception -> 0x015e, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0124, B:8:0x002b, B:11:0x0036, B:62:0x00f1, B:65:0x00f9, B:67:0x00ff, B:69:0x012a, B:70:0x015c), top: B:79:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x012a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static ArrayList oyaOvpOs(AAnYcst aAnYcst, LNd998w lNd998w) throws RFQ3AA8 {
        int i10;
        boolean z10;
        boolean z11;
        try {
            ArrayList arrayList = new ArrayList();
            String str = aAnYcst.eszJ2B0a;
            int iZDWsfFRp = lNd998w.zDWsfFRp();
            boolean zIvfTYNl = lNd998w.ivfTYNl();
            int i11 = 0;
            while (i11 < iZDWsfFRp) {
                MediaCodecInfo mediaCodecInfoAXYSYCVY = lNd998w.aXYSYCVY(i11);
                if (eTQUrp(mediaCodecInfoAXYSYCVY)) {
                    z10 = zIvfTYNl;
                    i10 = i11;
                } else {
                    String name = mediaCodecInfoAXYSYCVY.getName();
                    if (wtGiK9b(mediaCodecInfoAXYSYCVY, name, zIvfTYNl, str)) {
                        int i12 = i11;
                        String strMTWLV = mTWLV(mediaCodecInfoAXYSYCVY, name, str);
                        if (strMTWLV == null) {
                            z10 = zIvfTYNl;
                            i10 = i12;
                        } else {
                            boolean z12 = zIvfTYNl;
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoAXYSYCVY.getCapabilitiesForType(strMTWLV);
                                boolean zELbhX59K = lNd998w.eLbhX59K("tunneled-playback", strMTWLV, capabilitiesForType);
                                boolean zEszJ2B0a = lNd998w.eszJ2B0a("tunneled-playback", strMTWLV, capabilitiesForType);
                                boolean z13 = aAnYcst.eLbhX59K;
                                if ((z13 || !zEszJ2B0a) && (!z13 || zELbhX59K)) {
                                    boolean zELbhX59K2 = lNd998w.eLbhX59K("secure-playback", strMTWLV, capabilitiesForType);
                                    boolean zEszJ2B0a2 = lNd998w.eszJ2B0a("secure-playback", strMTWLV, capabilitiesForType);
                                    boolean z14 = aAnYcst.aXYSYCVY;
                                    if ((z14 || !zEszJ2B0a2) && (!z14 || zELbhX59K2)) {
                                        try {
                                            boolean zJdF33N = jdF33N(mediaCodecInfoAXYSYCVY, str);
                                            try {
                                                boolean zFk0tr = fk0tr(mediaCodecInfoAXYSYCVY, str);
                                                boolean zEgsKh = egsKh(mediaCodecInfoAXYSYCVY);
                                                if (z12) {
                                                    z11 = zEgsKh;
                                                    if (aAnYcst.aXYSYCVY == zELbhX59K2) {
                                                        z10 = z12;
                                                        boolean z15 = z11;
                                                        i10 = i12;
                                                        try {
                                                            arrayList.add(SFMiYa.nyeBEo(name, str, strMTWLV, capabilitiesForType, zJdF33N, zFk0tr, z15, false, false));
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            if (YcaGN.eszJ2B0a <= 23) {
                                                            }
                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(
                                                            /*  JADX ERROR: Method code generation error
                                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x013d: CONSTRUCTOR (r2v3 'sb2' java.lang.StringBuilder) = 
                                                                  (wrap int:0x013a: ARITH (wrap int:0x0134: ARITH (wrap int:0x0130: INVOKE 
                                                                  (wrap java.lang.String:0x012c: INVOKE (r6v2 java.lang.String) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[Catch: Exception -> 0x015e, MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:301))
                                                                 VIRTUAL call: java.lang.String.length():int A[Catch: Exception -> 0x015e, MD:():int (c), WRAPPED] (LINE:305)) + (25 int) A[Catch: Exception -> 0x015e, DONT_WRAP, WRAPPED] (LINE:309)) + (wrap int:0x0136: INVOKE (r8v2 'strMTWLV' java.lang.String) VIRTUAL call: java.lang.String.length():int A[Catch: Exception -> 0x015e, MD:():int (c), WRAPPED] (LINE:311)) A[Catch: Exception -> 0x015e, WRAPPED] (LINE:315))
                                                                 A[Catch: Exception -> 0x015e, DECLARE_VAR, MD:(int):void (c)] (LINE:318) call: java.lang.StringBuilder.<init>(int):void type: CONSTRUCTOR in method: caylqlz.IMpOqqn.oyaOvpOs(caylqlz.IMpOqqn$AAnYcst, caylqlz.IMpOqqn$LNd998w):java.util.ArrayList, file: classes8.dex
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:383)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:331)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v2 java.lang.String
                                                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                                                */
                                                            /*
                                                                Method dump skipped, instruction units count: 358
                                                                To view this dump change 'Code comments level' option to 'DEBUG'
                                                            */
                                                            throw new UnsupportedOperationException("Method not decompiled: caylqlz.IMpOqqn.oyaOvpOs(caylqlz.IMpOqqn$AAnYcst, caylqlz.IMpOqqn$LNd998w):java.util.ArrayList");
                                                        }

                                                        public static Pair q1ORKN(String str, String[] strArr) {
                                                            int iF4bPf;
                                                            if (strArr.length != 3) {
                                                                String strValueOf = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf) : new String("Ignoring malformed MP4A codec string: "));
                                                                return null;
                                                            }
                                                            try {
                                                                if ("audio/mp4a-latm".equals(t3jmd7k.XR9Xco.osx7Pl0E(Integer.parseInt(strArr[1], 16))) && (iF4bPf = f4bPf(Integer.parseInt(strArr[2]))) != -1) {
                                                                    return new Pair(Integer.valueOf(iF4bPf), 0);
                                                                }
                                                            } catch (NumberFormatException unused) {
                                                                String strValueOf2 = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf2) : new String("Ignoring malformed MP4A codec string: "));
                                                            }
                                                            return null;
                                                        }

                                                        public static Integer qLLw0g(String str) {
                                                            if (str == null) {
                                                                return null;
                                                            }
                                                            switch (str) {
                                                                case "00":
                                                                    return 1;
                                                                case "01":
                                                                    return 2;
                                                                case "02":
                                                                    return 4;
                                                                case "03":
                                                                    return 8;
                                                                case "04":
                                                                    return 16;
                                                                case "05":
                                                                    return 32;
                                                                case "06":
                                                                    return 64;
                                                                case "07":
                                                                    return 128;
                                                                case "08":
                                                                    return 256;
                                                                case "09":
                                                                    return Integer.valueOf(ConstantsKt.MINIMUM_BLOCK_SIZE);
                                                                default:
                                                                    return null;
                                                            }
                                                        }

                                                        public static Pair rJCQt16(LzHtV lzHtV) {
                                                            byte b10 = 0;
                                                            String str = lzHtV.dNE3s;
                                                            if (str == null) {
                                                                return null;
                                                            }
                                                            String[] strArrSplit = str.split("\\.");
                                                            if ("video/dolby-vision".equals(lzHtV.ca3iT)) {
                                                                return sMxPLer(lzHtV.dNE3s, strArrSplit);
                                                            }
                                                            String str2 = strArrSplit[0];
                                                            str2.getClass();
                                                            switch (str2.hashCode()) {
                                                                case 3004662:
                                                                    if (!str2.equals("av01")) {
                                                                        b10 = -1;
                                                                    }
                                                                    break;
                                                                case 3006243:
                                                                    b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 1;
                                                                    break;
                                                                case 3006244:
                                                                    b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 2;
                                                                    break;
                                                                case 3199032:
                                                                    b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 3;
                                                                    break;
                                                                case 3214780:
                                                                    b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 4;
                                                                    break;
                                                                case 3356560:
                                                                    b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 5;
                                                                    break;
                                                                case 3624515:
                                                                    b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 6;
                                                                    break;
                                                                default:
                                                                    b10 = -1;
                                                                    break;
                                                            }
                                                            switch (b10) {
                                                                case 0:
                                                                    return uYRSwDm(lzHtV.dNE3s, strArrSplit, lzHtV.lxTJQA);
                                                                case 1:
                                                                case 2:
                                                                    return yxejkub(lzHtV.dNE3s, strArrSplit);
                                                                case 3:
                                                                case 4:
                                                                    return c1pvtY(lzHtV.dNE3s, strArrSplit);
                                                                case 5:
                                                                    return q1ORKN(lzHtV.dNE3s, strArrSplit);
                                                                case 6:
                                                                    return eImdmIyv(lzHtV.dNE3s, strArrSplit);
                                                                default:
                                                                    return null;
                                                            }
                                                        }

                                                        public static int rjljd6i(int i10) {
                                                            if (i10 == 66) {
                                                                return 1;
                                                            }
                                                            if (i10 == 77) {
                                                                return 2;
                                                            }
                                                            if (i10 == 88) {
                                                                return 4;
                                                            }
                                                            if (i10 == 100) {
                                                                return 8;
                                                            }
                                                            if (i10 == 110) {
                                                                return 16;
                                                            }
                                                            if (i10 != 122) {
                                                                return i10 != 244 ? -1 : 64;
                                                            }
                                                            return 32;
                                                        }

                                                        public static synchronized List rtsRj(String str, boolean z10, boolean z11) {
                                                            try {
                                                                AAnYcst aAnYcst = new AAnYcst(str, z10, z11);
                                                                HashMap map = aXYSYCVY;
                                                                List list = (List) map.get(aAnYcst);
                                                                if (list != null) {
                                                                    return list;
                                                                }
                                                                int i10 = YcaGN.eszJ2B0a;
                                                                ArrayList arrayListOyaOvpOs = oyaOvpOs(aAnYcst, i10 >= 21 ? new XbU7b(z10, z11) : new N1vNRFSd());
                                                                if (z10 && arrayListOyaOvpOs.isEmpty() && 21 <= i10 && i10 <= 23) {
                                                                    arrayListOyaOvpOs = oyaOvpOs(aAnYcst, new N1vNRFSd());
                                                                    if (!arrayListOyaOvpOs.isEmpty()) {
                                                                        String str2 = ((SFMiYa) arrayListOyaOvpOs.get(0)).eszJ2B0a;
                                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                                                                        sb2.append("MediaCodecList API didn't list secure decoder for: ");
                                                                        sb2.append(str);
                                                                        sb2.append(". Assuming: ");
                                                                        sb2.append(str2);
                                                                        t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb2.toString());
                                                                    }
                                                                }
                                                                ivfTYNl(str, arrayListOyaOvpOs);
                                                                UhFXwfhx uhFXwfhxCopyOf = UhFXwfhx.copyOf((Collection) arrayListOyaOvpOs);
                                                                map.put(aAnYcst, uhFXwfhxCopyOf);
                                                                return uhFXwfhxCopyOf;
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                        }

                                                        public static Pair sMxPLer(String str, String[] strArr) {
                                                            if (strArr.length < 3) {
                                                                String strValueOf = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf) : new String("Ignoring malformed Dolby Vision codec string: "));
                                                                return null;
                                                            }
                                                            Matcher matcher = eszJ2B0a.matcher(strArr[1]);
                                                            if (!matcher.matches()) {
                                                                String strValueOf2 = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf2) : new String("Ignoring malformed Dolby Vision codec string: "));
                                                                return null;
                                                            }
                                                            String strGroup = matcher.group(1);
                                                            Integer numQLLw0g = qLLw0g(strGroup);
                                                            if (numQLLw0g == null) {
                                                                String strValueOf3 = String.valueOf(strGroup);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf3.length() != 0 ? "Unknown Dolby Vision profile string: ".concat(strValueOf3) : new String("Unknown Dolby Vision profile string: "));
                                                                return null;
                                                            }
                                                            String str2 = strArr[2];
                                                            Integer numZPJpxWz = zPJpxWz(str2);
                                                            if (numZPJpxWz != null) {
                                                                return new Pair(numQLLw0g, numZPJpxWz);
                                                            }
                                                            String strValueOf4 = String.valueOf(str2);
                                                            t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf4.length() != 0 ? "Unknown Dolby Vision level string: ".concat(strValueOf4) : new String("Unknown Dolby Vision level string: "));
                                                            return null;
                                                        }

                                                        public static int sgXstV(int i10) {
                                                            if (i10 == 10) {
                                                                return 1;
                                                            }
                                                            if (i10 == 11) {
                                                                return 2;
                                                            }
                                                            if (i10 == 20) {
                                                                return 4;
                                                            }
                                                            if (i10 == 21) {
                                                                return 8;
                                                            }
                                                            if (i10 == 30) {
                                                                return 16;
                                                            }
                                                            if (i10 == 31) {
                                                                return 32;
                                                            }
                                                            if (i10 == 40) {
                                                                return 64;
                                                            }
                                                            if (i10 == 41) {
                                                                return 128;
                                                            }
                                                            if (i10 == 50) {
                                                                return 256;
                                                            }
                                                            if (i10 == 51) {
                                                                return ConstantsKt.MINIMUM_BLOCK_SIZE;
                                                            }
                                                            switch (i10) {
                                                                case 60:
                                                                    return EmiUtil.EMI_PLAN_REQUEST_CODE;
                                                                case 61:
                                                                    return 4096;
                                                                case 62:
                                                                    return 8192;
                                                                default:
                                                                    return -1;
                                                            }
                                                        }

                                                        public static String uTIfLNK0(LzHtV lzHtV) {
                                                            Pair pairRJCQt16;
                                                            if ("audio/eac3-joc".equals(lzHtV.ca3iT)) {
                                                                return "audio/eac3";
                                                            }
                                                            if (!"video/dolby-vision".equals(lzHtV.ca3iT) || (pairRJCQt16 = rJCQt16(lzHtV)) == null) {
                                                                return null;
                                                            }
                                                            int iIntValue = ((Integer) pairRJCQt16.first).intValue();
                                                            if (iIntValue == 16 || iIntValue == 256) {
                                                                return "video/hevc";
                                                            }
                                                            if (iIntValue == 512) {
                                                                return "video/avc";
                                                            }
                                                            return null;
                                                        }

                                                        public static Pair uYRSwDm(String str, String[] strArr, tbabm.RFQ3AA8 rfq3aa8) {
                                                            int i10;
                                                            if (strArr.length < 4) {
                                                                String strValueOf = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf) : new String("Ignoring malformed AV1 codec string: "));
                                                                return null;
                                                            }
                                                            int i11 = 1;
                                                            try {
                                                                int i12 = Integer.parseInt(strArr[1]);
                                                                int i13 = Integer.parseInt(strArr[2].substring(0, 2));
                                                                int i14 = Integer.parseInt(strArr[3]);
                                                                if (i12 != 0) {
                                                                    StringBuilder sb2 = new StringBuilder(32);
                                                                    sb2.append("Unknown AV1 profile: ");
                                                                    sb2.append(i12);
                                                                    t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb2.toString());
                                                                    return null;
                                                                }
                                                                if (i14 != 8 && i14 != 10) {
                                                                    StringBuilder sb3 = new StringBuilder(34);
                                                                    sb3.append("Unknown AV1 bit depth: ");
                                                                    sb3.append(i14);
                                                                    t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb3.toString());
                                                                    return null;
                                                                }
                                                                if (i14 != 8) {
                                                                    i11 = (rfq3aa8 == null || !(rfq3aa8.zYD7SXW6 != null || (i10 = rfq3aa8.gmzPK) == 7 || i10 == 6)) ? 2 : 4096;
                                                                }
                                                                int iOsx7Pl0E = osx7Pl0E(i13);
                                                                if (iOsx7Pl0E != -1) {
                                                                    return new Pair(Integer.valueOf(i11), Integer.valueOf(iOsx7Pl0E));
                                                                }
                                                                StringBuilder sb4 = new StringBuilder(30);
                                                                sb4.append("Unknown AV1 level: ");
                                                                sb4.append(i13);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb4.toString());
                                                                return null;
                                                            } catch (NumberFormatException unused) {
                                                                String strValueOf2 = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf2) : new String("Ignoring malformed AV1 codec string: "));
                                                                return null;
                                                            }
                                                        }

                                                        public static boolean wtGiK9b(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
                                                            if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
                                                                return false;
                                                            }
                                                            int i10 = YcaGN.eszJ2B0a;
                                                            if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
                                                                return false;
                                                            }
                                                            if (i10 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
                                                                String str3 = YcaGN.aXYSYCVY;
                                                                if ("a70".equals(str3) || ("Xiaomi".equals(YcaGN.eLbhX59K) && str3.startsWith("HM"))) {
                                                                    return false;
                                                                }
                                                            }
                                                            if (i10 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
                                                                String str4 = YcaGN.aXYSYCVY;
                                                                if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                                                                    return false;
                                                                }
                                                            }
                                                            if (i10 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
                                                                String str5 = YcaGN.aXYSYCVY;
                                                                if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                                                                    return false;
                                                                }
                                                            }
                                                            if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(YcaGN.eLbhX59K))) {
                                                                String str6 = YcaGN.aXYSYCVY;
                                                                if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                                                                    return false;
                                                                }
                                                            }
                                                            if (i10 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(YcaGN.eLbhX59K)) {
                                                                String str7 = YcaGN.aXYSYCVY;
                                                                if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                                                                    return false;
                                                                }
                                                            }
                                                            if (i10 <= 19 && YcaGN.aXYSYCVY.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
                                                                return false;
                                                            }
                                                            return (i10 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
                                                        }

                                                        public static int ydGaB1bU(int i10) {
                                                            if (i10 == 0) {
                                                                return 1;
                                                            }
                                                            if (i10 == 1) {
                                                                return 2;
                                                            }
                                                            if (i10 != 2) {
                                                                return i10 != 3 ? -1 : 8;
                                                            }
                                                            return 4;
                                                        }

                                                        public static Pair yxejkub(String str, String[] strArr) {
                                                            int i10;
                                                            int i11;
                                                            if (strArr.length < 2) {
                                                                String strValueOf = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf) : new String("Ignoring malformed AVC codec string: "));
                                                                return null;
                                                            }
                                                            try {
                                                                if (strArr[1].length() == 6) {
                                                                    i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                                                                    i10 = Integer.parseInt(strArr[1].substring(4), 16);
                                                                } else {
                                                                    if (strArr.length < 3) {
                                                                        String strValueOf2 = String.valueOf(str);
                                                                        t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf2.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf2) : new String("Ignoring malformed AVC codec string: "));
                                                                        return null;
                                                                    }
                                                                    int i12 = Integer.parseInt(strArr[1]);
                                                                    i10 = Integer.parseInt(strArr[2]);
                                                                    i11 = i12;
                                                                }
                                                                int iRjljd6i = rjljd6i(i11);
                                                                if (iRjljd6i == -1) {
                                                                    StringBuilder sb2 = new StringBuilder(32);
                                                                    sb2.append("Unknown AVC profile: ");
                                                                    sb2.append(i11);
                                                                    t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb2.toString());
                                                                    return null;
                                                                }
                                                                int iDUI84 = dUI84(i10);
                                                                if (iDUI84 != -1) {
                                                                    return new Pair(Integer.valueOf(iRjljd6i), Integer.valueOf(iDUI84));
                                                                }
                                                                StringBuilder sb3 = new StringBuilder(30);
                                                                sb3.append("Unknown AVC level: ");
                                                                sb3.append(i10);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", sb3.toString());
                                                                return null;
                                                            } catch (NumberFormatException unused) {
                                                                String strValueOf3 = String.valueOf(str);
                                                                t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecUtil", strValueOf3.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf3) : new String("Ignoring malformed AVC codec string: "));
                                                                return null;
                                                            }
                                                        }

                                                        public static boolean z3luKc(MediaCodecInfo mediaCodecInfo) {
                                                            return mediaCodecInfo.isSoftwareOnly();
                                                        }

                                                        public static /* synthetic */ int zDWsfFRp(LzHtV lzHtV, SFMiYa sFMiYa) {
                                                            try {
                                                                return sFMiYa.uTIfLNK0(lzHtV) ? 1 : 0;
                                                            } catch (RFQ3AA8 unused) {
                                                                return -1;
                                                            }
                                                        }

                                                        public static Integer zPJpxWz(String str) {
                                                            if (str == null) {
                                                                return null;
                                                            }
                                                            switch (str) {
                                                                case "01":
                                                                    return 1;
                                                                case "02":
                                                                    return 2;
                                                                case "03":
                                                                    return 4;
                                                                case "04":
                                                                    return 8;
                                                                case "05":
                                                                    return 16;
                                                                case "06":
                                                                    return 32;
                                                                case "07":
                                                                    return 64;
                                                                case "08":
                                                                    return 128;
                                                                case "09":
                                                                    return 256;
                                                                case "10":
                                                                    return Integer.valueOf(ConstantsKt.MINIMUM_BLOCK_SIZE);
                                                                case "11":
                                                                    return Integer.valueOf(RedirectTrail.MAX_SERIALIZED_LEN);
                                                                case "12":
                                                                    return Integer.valueOf(EmiUtil.EMI_PLAN_REQUEST_CODE);
                                                                case "13":
                                                                    return 4096;
                                                                default:
                                                                    return null;
                                                            }
                                                        }
                                                    }
