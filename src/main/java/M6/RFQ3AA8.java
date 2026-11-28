package M6;

import com.paytm.network.utils.RedirectTrail;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final boolean aXYSYCVY;
    public final int bsO5Vo;
    public final boolean c1pvtY;
    public final float dUI84;
    public final boolean eImdmIyv;
    public final String eLbhX59K;
    public final Lazy eTQUrp;
    public final int eszJ2B0a;
    public final boolean ivfTYNl;
    public final int jAM6dcNA;
    public final boolean mK94T;
    public final long mTWLV;
    public final int n84TFkA9;
    public final float oZ7qYn;
    public final float osx7Pl0E;
    public final int oyaOvpOs;
    public final float q1ORKN;
    public final float qLLw0g;
    public final int rJCQt16;
    public final boolean rjljd6i;
    public final int rtsRj;
    public final int sMxPLer;
    public final long uTIfLNK0;
    public final int uYRSwDm;
    public final boolean yxejkub;
    public final boolean zDWsfFRp;
    public final float zPJpxWz;
    public static final MY3jR nyeBEo = new MY3jR(null);
    public static final P6.MY3jR wtGiK9b = new P6.MY3jR("TextScannerConfig");
    public static final RFQ3AA8 jdF33N = new RFQ3AA8(0, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0, 0, false, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108863, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a() {
            return RFQ3AA8.jdF33N;
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(int i10, boolean z10, String str, boolean z11, boolean z12, float f10, float f11, float f12, boolean z13, float f13, float f14, float f15, long j10, int i11, boolean z14, long j11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z15, boolean z16, boolean z17) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = str;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = f10;
        this.dUI84 = f11;
        this.oZ7qYn = f12;
        this.rjljd6i = z13;
        this.zPJpxWz = f13;
        this.qLLw0g = f14;
        this.q1ORKN = f15;
        this.uTIfLNK0 = j10;
        this.uYRSwDm = i11;
        this.yxejkub = z14;
        this.mTWLV = j11;
        this.rJCQt16 = i12;
        this.jAM6dcNA = i13;
        this.rtsRj = i14;
        this.oyaOvpOs = i15;
        this.n84TFkA9 = i16;
        this.bsO5Vo = i17;
        this.sMxPLer = i18;
        this.c1pvtY = z15;
        this.eImdmIyv = z16;
        this.mK94T = z17;
        this.eTQUrp = LazyKt.lazy(new Function0() { // from class: M6.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.eLbhX59K(this.njNibPNp);
            }
        });
    }

    public static final Pattern eLbhX59K(RFQ3AA8 rfq3aa8) {
        StringsKt.trimIndent("\n            📋 Compiling regex pattern:\n            Custom Pattern: " + rfq3aa8.eLbhX59K + "\n            Alphanumeric Only: " + rfq3aa8.dUI84() + "\n            Allow Spaces: " + rfq3aa8.zDWsfFRp + "\n            Allow Special Chars: " + rfq3aa8.ivfTYNl + "\n            ");
        if (rfq3aa8.eLbhX59K != null) {
            return Pattern.compile(rfq3aa8.eLbhX59K);
        }
        if (rfq3aa8.dUI84()) {
            return Pattern.compile("^[a-zA-Z0-9]*$");
        }
        boolean z10 = rfq3aa8.zDWsfFRp;
        if (z10 && rfq3aa8.ivfTYNl) {
            return Pattern.compile("^[a-zA-Z0-9\\s\\p{Punct}]*$");
        }
        if (z10) {
            return Pattern.compile("^[a-zA-Z0-9\\s]*$");
        }
        return rfq3aa8.ivfTYNl ? Pattern.compile("^[a-zA-Z0-9\\p{Punct}]*$") : Pattern.compile("^[a-zA-Z0-9]*$");
    }

    public static /* synthetic */ RFQ3AA8 ivfTYNl(RFQ3AA8 rfq3aa8, int i10, boolean z10, String str, boolean z11, boolean z12, float f10, float f11, float f12, boolean z13, float f13, float f14, float f15, long j10, int i11, boolean z14, long j11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z15, boolean z16, boolean z17, int i19, Object obj) {
        boolean z18;
        boolean z19;
        int iJAM6dcNA = (i19 & 1) != 0 ? rfq3aa8.jAM6dcNA() : i10;
        boolean zDUI84 = (i19 & 2) != 0 ? rfq3aa8.dUI84() : z10;
        String str2 = (i19 & 4) != 0 ? rfq3aa8.eLbhX59K : str;
        boolean z20 = (i19 & 8) != 0 ? rfq3aa8.zDWsfFRp : z11;
        boolean z21 = (i19 & 16) != 0 ? rfq3aa8.ivfTYNl : z12;
        float f16 = (i19 & 32) != 0 ? rfq3aa8.osx7Pl0E : f10;
        float f17 = (i19 & 64) != 0 ? rfq3aa8.dUI84 : f11;
        float f18 = (i19 & 128) != 0 ? rfq3aa8.oZ7qYn : f12;
        boolean z22 = (i19 & 256) != 0 ? rfq3aa8.rjljd6i : z13;
        float f19 = (i19 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? rfq3aa8.zPJpxWz : f13;
        float f20 = (i19 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? rfq3aa8.qLLw0g : f14;
        float f21 = (i19 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? rfq3aa8.q1ORKN : f15;
        long j12 = (i19 & 4096) != 0 ? rfq3aa8.uTIfLNK0 : j10;
        int i20 = iJAM6dcNA;
        int i21 = (i19 & 8192) != 0 ? rfq3aa8.uYRSwDm : i11;
        boolean z23 = (i19 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? rfq3aa8.yxejkub : z14;
        long j13 = (i19 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? rfq3aa8.mTWLV : j11;
        int i22 = (i19 & 65536) != 0 ? rfq3aa8.rJCQt16 : i12;
        int i23 = (i19 & 131072) != 0 ? rfq3aa8.jAM6dcNA : i13;
        int i24 = i22;
        int i25 = (i19 & 262144) != 0 ? rfq3aa8.rtsRj : i14;
        int i26 = (i19 & 524288) != 0 ? rfq3aa8.oyaOvpOs : i15;
        int i27 = (i19 & 1048576) != 0 ? rfq3aa8.n84TFkA9 : i16;
        int i28 = (i19 & 2097152) != 0 ? rfq3aa8.bsO5Vo : i17;
        int i29 = (i19 & 4194304) != 0 ? rfq3aa8.sMxPLer : i18;
        boolean z24 = (i19 & 8388608) != 0 ? rfq3aa8.c1pvtY : z15;
        boolean z25 = (i19 & 16777216) != 0 ? rfq3aa8.eImdmIyv : z16;
        if ((i19 & 33554432) != 0) {
            z19 = z25;
            z18 = rfq3aa8.mK94T;
        } else {
            z18 = z17;
            z19 = z25;
        }
        return rfq3aa8.zDWsfFRp(i20, zDUI84, str2, z20, z21, f16, f17, f18, z22, f19, f20, f21, j12, i21, z23, j13, i24, i23, i25, i26, i27, i28, i29, z24, z19, z18);
    }

    public final int bsO5Vo() {
        return this.rJCQt16;
    }

    public final long c1pvtY() {
        return this.uTIfLNK0;
    }

    public boolean dUI84() {
        return this.aXYSYCVY;
    }

    public final int eImdmIyv() {
        return this.sMxPLer;
    }

    public final boolean eTQUrp(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return nyeBEo(text);
    }

    public int jAM6dcNA() {
        return this.eszJ2B0a;
    }

    public final int mK94T() {
        return this.bsO5Vo;
    }

    public final int mTWLV() {
        return this.uYRSwDm;
    }

    public final int n84TFkA9() {
        return this.rtsRj;
    }

    public final String oZ7qYn() {
        return this.eLbhX59K;
    }

    public final boolean osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final int oyaOvpOs() {
        return this.oyaOvpOs;
    }

    public final boolean q1ORKN() {
        return this.yxejkub;
    }

    public final boolean qLLw0g() {
        return this.rjljd6i;
    }

    public final int rJCQt16() {
        return this.jAM6dcNA;
    }

    public final float rjljd6i() {
        return this.dUI84;
    }

    public final int rtsRj() {
        return this.n84TFkA9;
    }

    public final float sMxPLer() {
        return this.oZ7qYn;
    }

    public String toString() {
        return StringsKt.trimIndent("\n            DefaultTextScannerConfig(\n                exactLength=" + jAM6dcNA() + ",\n                alphanumericOnly=" + dUI84() + ", allowSpaces=" + this.zDWsfFRp + ",\n                lineConfidence=" + this.osx7Pl0E + ", elementConfidence=" + this.dUI84 + ",\n                minimumAcceptable=" + this.oZ7qYn + ", enableDotMatrix=" + this.rjljd6i + ",\n                processingInterval=" + this.uTIfLNK0 + "ms\n            )\n        ");
    }

    public final long uTIfLNK0() {
        return this.mTWLV;
    }

    public final float uYRSwDm(boolean z10) {
        return (this.rjljd6i && z10) ? this.zPJpxWz : this.osx7Pl0E;
    }

    public final boolean yxejkub() {
        return this.mK94T;
    }

    public final RFQ3AA8 zDWsfFRp(int i10, boolean z10, String str, boolean z11, boolean z12, float f10, float f11, float f12, boolean z13, float f13, float f14, float f15, long j10, int i11, boolean z14, long j11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z15, boolean z16, boolean z17) {
        return new RFQ3AA8(i10, z10, str, z11, z12, f10, f11, f12, z13, f13, f14, f15, j10, i11, z14, j11, i12, i13, i14, i15, i16, i17, i18, z15, z16, z17);
    }

    public final float zPJpxWz(boolean z10) {
        return (this.rjljd6i && z10) ? this.qLLw0g : this.dUI84;
    }

    public final boolean nyeBEo(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String strReplace = this.zDWsfFRp ? text : new Regex("\\s").replace(text, "");
        boolean z10 = strReplace.length() == jAM6dcNA();
        if (!z10) {
            StringsKt.trimIndent("\n                ❌ LENGTH VALIDATION FAILED\n                Text: '" + text + "'\n                Clean Text: '" + strReplace + "'\n                Required Length: " + jAM6dcNA() + lkIInf.rZEafrLZ + strReplace.length() + "\n                ");
        }
        return z10;
    }

    public /* synthetic */ RFQ3AA8(int i10, boolean z10, String str, boolean z11, boolean z12, float f10, float f11, float f12, boolean z13, float f13, float f14, float f15, long j10, int i11, boolean z14, long j11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z15, boolean z16, boolean z17, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        this((i19 & 1) != 0 ? 16 : i10, (i19 & 2) != 0 ? true : z10, (i19 & 4) != 0 ? null : str, (i19 & 8) != 0 ? false : z11, (i19 & 16) == 0 ? z12 : false, (i19 & 32) != 0 ? 0.25f : f10, (i19 & 64) != 0 ? 0.3f : f11, (i19 & 128) != 0 ? 0.1f : f12, (i19 & 256) != 0 ? true : z13, (i19 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 0.15f : f13, (i19 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0.2f : f14, (i19 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0.05f : f15, (i19 & 4096) != 0 ? 100L : j10, (i19 & 8192) != 0 ? 999 : i11, (i19 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? true : z14, (i19 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? 4000L : j11, (i19 & 65536) != 0 ? 5 : i12, (i19 & 131072) != 0 ? 50 : i13, (i19 & 262144) != 0 ? 640 : i14, (i19 & 524288) != 0 ? 480 : i15, (i19 & 1048576) != 0 ? 12 : i16, (i19 & 2097152) != 0 ? 1280 : i17, (i19 & 4194304) != 0 ? 720 : i18, (i19 & 8388608) != 0 ? true : z15, (i19 & 16777216) != 0 ? true : z16, (i19 & 33554432) != 0 ? true : z17);
    }
}
