package caylqlz;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.google.android.exoplayer2.LzHtV;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa {
    public final String aXYSYCVY;
    public final boolean dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean qLLw0g;
    public final boolean rjljd6i;
    public final MediaCodecInfo.CodecCapabilities zDWsfFRp;
    public final boolean zPJpxWz;

    public SFMiYa(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.eszJ2B0a = (String) t3jmd7k.MY3jR.ivfTYNl(str);
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = codecCapabilities;
        this.oZ7qYn = z10;
        this.rjljd6i = z11;
        this.zPJpxWz = z12;
        this.ivfTYNl = z13;
        this.osx7Pl0E = z14;
        this.dUI84 = z15;
        this.qLLw0g = t3jmd7k.XR9Xco.yxejkub(str2);
    }

    public static boolean c1pvtY(String str) {
        return "audio/opus".equals(str);
    }

    public static boolean eImdmIyv(String str) {
        return YcaGN.zDWsfFRp.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    public static Point eLbhX59K(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(YcaGN.q1ORKN(i10, widthAlignment) * widthAlignment, YcaGN.q1ORKN(i11, heightAlignment) * heightAlignment);
    }

    public static final boolean eTQUrp(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(YcaGN.aXYSYCVY)) ? false : true;
    }

    public static int eszJ2B0a(String str, String str2, int i10) {
        int i11;
        if (i10 > 1 || ((YcaGN.eszJ2B0a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        if ("audio/ac3".equals(str2)) {
            i11 = 6;
        } else {
            i11 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
        sb2.append("AssumedMaxChannelAdjustment: ");
        sb2.append(str);
        sb2.append(", [");
        sb2.append(i10);
        sb2.append(" to ");
        sb2.append(i11);
        sb2.append("]");
        t3jmd7k.O5Z56VT6.rjljd6i("MediaCodecInfo", sb2.toString());
        return i11;
    }

    public static boolean jAM6dcNA(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    public static boolean mK94T(String str) {
        if (YcaGN.eszJ2B0a > 22) {
            return false;
        }
        String str2 = YcaGN.zDWsfFRp;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    public static SFMiYa nyeBEo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new SFMiYa(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !oZ7qYn(codecCapabilities) || mK94T(str)) ? false : true, codecCapabilities != null && rtsRj(codecCapabilities), z14 || (codecCapabilities != null && rJCQt16(codecCapabilities)));
    }

    public static boolean oZ7qYn(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return YcaGN.eszJ2B0a >= 19 && rjljd6i(codecCapabilities);
    }

    public static MediaCodecInfo.CodecProfileLevel[] osx7Pl0E(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i10 = RedirectTrail.MAX_SERIALIZED_LEN;
        } else if (iIntValue >= 120000000) {
            i10 = ConstantsKt.MINIMUM_BLOCK_SIZE;
        } else if (iIntValue >= 60000000) {
            i10 = 256;
        } else if (iIntValue >= 30000000) {
            i10 = 128;
        } else if (iIntValue >= 18000000) {
            i10 = 64;
        } else if (iIntValue >= 12000000) {
            i10 = 32;
        } else if (iIntValue >= 7200000) {
            i10 = 16;
        } else if (iIntValue >= 3600000) {
            i10 = 8;
        } else if (iIntValue >= 1800000) {
            i10 = 4;
        } else {
            i10 = iIntValue >= 800000 ? 2 : 1;
        }
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i10;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    public static boolean oyaOvpOs(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public static boolean rJCQt16(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return YcaGN.eszJ2B0a >= 21 && jAM6dcNA(codecCapabilities);
    }

    public static boolean rjljd6i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    public static boolean rtsRj(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return YcaGN.eszJ2B0a >= 21 && oyaOvpOs(codecCapabilities);
    }

    public static boolean zDWsfFRp(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointELbhX59K = eLbhX59K(videoCapabilities, i10, i11);
        int i12 = pointELbhX59K.x;
        int i13 = pointELbhX59K.y;
        return (d10 == -1.0d || d10 < 1.0d) ? videoCapabilities.isSizeSupported(i12, i13) : videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
    }

    public Point aXYSYCVY(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zDWsfFRp;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return eLbhX59K(videoCapabilities, i10, i11);
    }

    public final void bsO5Vo(String str) {
        String str2 = this.eszJ2B0a;
        String str3 = this.aXYSYCVY;
        String str4 = YcaGN.ivfTYNl;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb2.append("AssumedSupport [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append("] [");
        sb2.append(str4);
        sb2.append("]");
        t3jmd7k.O5Z56VT6.aXYSYCVY("MediaCodecInfo", sb2.toString());
    }

    public MediaCodecInfo.CodecProfileLevel[] dUI84() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zDWsfFRp;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public btej7.HicDZW ivfTYNl(LzHtV lzHtV, LzHtV lzHtV2) {
        LzHtV lzHtV3;
        LzHtV lzHtV4;
        int i10 = !YcaGN.eLbhX59K(lzHtV.ca3iT, lzHtV2.ca3iT) ? 8 : 0;
        if (this.qLLw0g) {
            if (lzHtV.kEFka3 != lzHtV2.kEFka3) {
                i10 |= RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if (!this.ivfTYNl && (lzHtV.ytgMq != lzHtV2.ytgMq || lzHtV.lw3QOa != lzHtV2.lw3QOa)) {
                i10 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
            if (!YcaGN.eLbhX59K(lzHtV.lxTJQA, lzHtV2.lxTJQA)) {
                i10 |= EmiUtil.EMI_PLAN_REQUEST_CODE;
            }
            if (eImdmIyv(this.eszJ2B0a) && !lzHtV.dUI84(lzHtV2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new btej7.HicDZW(this.eszJ2B0a, lzHtV, lzHtV2, lzHtV.dUI84(lzHtV2) ? 3 : 2, 0);
            }
            lzHtV3 = lzHtV;
            lzHtV4 = lzHtV2;
        } else {
            lzHtV3 = lzHtV;
            lzHtV4 = lzHtV2;
            if (lzHtV3.c7YX1WU9 != lzHtV4.c7YX1WU9) {
                i10 |= 4096;
            }
            if (lzHtV3.unpHX != lzHtV4.unpHX) {
                i10 |= 8192;
            }
            if (lzHtV3.jac3rpKK != lzHtV4.jac3rpKK) {
                i10 |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.aXYSYCVY)) {
                Pair pairRJCQt16 = IMpOqqn.rJCQt16(lzHtV3);
                Pair pairRJCQt17 = IMpOqqn.rJCQt16(lzHtV4);
                if (pairRJCQt16 != null && pairRJCQt17 != null) {
                    int iIntValue = ((Integer) pairRJCQt16.first).intValue();
                    int iIntValue2 = ((Integer) pairRJCQt17.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new btej7.HicDZW(this.eszJ2B0a, lzHtV3, lzHtV4, 3, 0);
                    }
                }
            }
            if (!lzHtV3.dUI84(lzHtV4)) {
                i10 |= 32;
            }
            if (c1pvtY(this.aXYSYCVY)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new btej7.HicDZW(this.eszJ2B0a, lzHtV3, lzHtV4, 1, 0);
            }
        }
        return new btej7.HicDZW(this.eszJ2B0a, lzHtV3, lzHtV4, 0, i10);
    }

    public boolean mTWLV(LzHtV lzHtV) {
        if (this.qLLw0g) {
            return this.ivfTYNl;
        }
        Pair pairRJCQt16 = IMpOqqn.rJCQt16(lzHtV);
        return pairRJCQt16 != null && ((Integer) pairRJCQt16.first).intValue() == 42;
    }

    public boolean n84TFkA9(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zDWsfFRp;
        if (codecCapabilities == null) {
            sMxPLer("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            sMxPLer("sizeAndRate.vCaps");
            return false;
        }
        if (zDWsfFRp(videoCapabilities, i10, i11, d10)) {
            return true;
        }
        if (i10 < i11 && eTQUrp(this.eszJ2B0a) && zDWsfFRp(videoCapabilities, i11, i10, d10)) {
            StringBuilder sb2 = new StringBuilder(69);
            sb2.append("sizeAndRate.rotated, ");
            sb2.append(i10);
            sb2.append("x");
            sb2.append(i11);
            sb2.append("x");
            sb2.append(d10);
            bsO5Vo(sb2.toString());
            return true;
        }
        StringBuilder sb3 = new StringBuilder(69);
        sb3.append("sizeAndRate.support, ");
        sb3.append(i10);
        sb3.append("x");
        sb3.append(i11);
        sb3.append("x");
        sb3.append(d10);
        sMxPLer(sb3.toString());
        return false;
    }

    public final boolean q1ORKN(LzHtV lzHtV) {
        Pair pairRJCQt16;
        if (lzHtV.dNE3s == null || (pairRJCQt16 = IMpOqqn.rJCQt16(lzHtV)) == null) {
            return true;
        }
        int iIntValue = ((Integer) pairRJCQt16.first).intValue();
        int iIntValue2 = ((Integer) pairRJCQt16.second).intValue();
        if ("video/dolby-vision".equals(lzHtV.ca3iT)) {
            if (!"video/avc".equals(this.aXYSYCVY)) {
                iIntValue = "video/hevc".equals(this.aXYSYCVY) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.qLLw0g && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrDUI84 = dUI84();
        if (YcaGN.eszJ2B0a <= 23 && "video/x-vnd.on2.vp9".equals(this.aXYSYCVY) && codecProfileLevelArrDUI84.length == 0) {
            codecProfileLevelArrDUI84 = osx7Pl0E(this.zDWsfFRp);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrDUI84) {
            if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2) {
                return true;
            }
        }
        String str = lzHtV.dNE3s;
        String str2 = this.eLbhX59K;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(str2).length());
        sb2.append("codec.profileLevel, ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sMxPLer(sb2.toString());
        return false;
    }

    public final void sMxPLer(String str) {
        String str2 = this.eszJ2B0a;
        String str3 = this.aXYSYCVY;
        String str4 = YcaGN.ivfTYNl;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb2.append("NoSupport [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append("] [");
        sb2.append(str4);
        sb2.append("]");
        t3jmd7k.O5Z56VT6.aXYSYCVY("MediaCodecInfo", sb2.toString());
    }

    public String toString() {
        return this.eszJ2B0a;
    }

    public boolean uTIfLNK0(LzHtV lzHtV) {
        int i10;
        int i11;
        int i12;
        if (!yxejkub(lzHtV) || !q1ORKN(lzHtV)) {
            return false;
        }
        if (!this.qLLw0g) {
            return YcaGN.eszJ2B0a < 21 || (((i10 = lzHtV.unpHX) == -1 || qLLw0g(i10)) && ((i11 = lzHtV.c7YX1WU9) == -1 || zPJpxWz(i11)));
        }
        int i13 = lzHtV.ytgMq;
        if (i13 <= 0 || (i12 = lzHtV.lw3QOa) <= 0) {
            return true;
        }
        if (YcaGN.eszJ2B0a >= 21) {
            return n84TFkA9(i13, i12, lzHtV.qLTwSRg);
        }
        boolean z10 = i13 * i12 <= IMpOqqn.d3penA();
        if (!z10) {
            int i14 = lzHtV.ytgMq;
            int i15 = lzHtV.lw3QOa;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("legacyFrameSize, ");
            sb2.append(i14);
            sb2.append("x");
            sb2.append(i15);
            sMxPLer(sb2.toString());
        }
        return z10;
    }

    public boolean uYRSwDm() {
        if (YcaGN.eszJ2B0a >= 29 && "video/x-vnd.on2.vp9".equals(this.aXYSYCVY)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : dUI84()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean yxejkub(LzHtV lzHtV) {
        return this.aXYSYCVY.equals(lzHtV.ca3iT) || this.aXYSYCVY.equals(IMpOqqn.uTIfLNK0(lzHtV));
    }

    public boolean zPJpxWz(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zDWsfFRp;
        if (codecCapabilities == null) {
            sMxPLer("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            sMxPLer("channelCount.aCaps");
            return false;
        }
        if (eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("channelCount.support, ");
        sb2.append(i10);
        sMxPLer(sb2.toString());
        return false;
    }

    public boolean qLLw0g(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zDWsfFRp;
        if (codecCapabilities == null) {
            sMxPLer("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            sMxPLer(jGfEYZZVjlBl.AqMVz);
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(31);
        sb2.append("sampleRate.support, ");
        sb2.append(i10);
        sMxPLer(sb2.toString());
        return false;
    }
}
