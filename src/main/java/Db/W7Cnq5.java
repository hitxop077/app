package Db;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public final boolean aXYSYCVY;
    public final String dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public MY3jR mTWLV;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final boolean rjljd6i;
    public final boolean uTIfLNK0;
    public final boolean uYRSwDm;
    public final boolean yxejkub;
    public final boolean zDWsfFRp;
    public final String zPJpxWz;

    public W7Cnq5(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String prettyPrintIndent, boolean z16, boolean z17, String classDiscriminator, boolean z18, boolean z19, RkdvoZ rkdvoZ, boolean z20, boolean z21, boolean z22, MY3jR classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(classDiscriminator, "classDiscriminator");
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "classDiscriminatorMode");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = z13;
        this.ivfTYNl = z14;
        this.osx7Pl0E = z15;
        this.dUI84 = prettyPrintIndent;
        this.oZ7qYn = z16;
        this.rjljd6i = z17;
        this.zPJpxWz = classDiscriminator;
        this.qLLw0g = z18;
        this.q1ORKN = z19;
        this.uTIfLNK0 = z20;
        this.uYRSwDm = z21;
        this.yxejkub = z22;
        this.mTWLV = classDiscriminatorMode;
    }

    public final boolean aXYSYCVY() {
        return this.qLLw0g;
    }

    public final boolean dUI84() {
        return this.oZ7qYn;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final boolean eszJ2B0a() {
        return this.yxejkub;
    }

    public final String ivfTYNl() {
        return this.zPJpxWz;
    }

    public final boolean mTWLV() {
        return this.rjljd6i;
    }

    public final boolean oZ7qYn() {
        return this.uTIfLNK0;
    }

    public final MY3jR osx7Pl0E() {
        return this.mTWLV;
    }

    public final RkdvoZ q1ORKN() {
        return null;
    }

    public final boolean qLLw0g() {
        return this.aXYSYCVY;
    }

    public final boolean rJCQt16() {
        return this.eLbhX59K;
    }

    public final boolean rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.eszJ2B0a + ", ignoreUnknownKeys=" + this.aXYSYCVY + ", isLenient=" + this.eLbhX59K + ", allowStructuredMapKeys=" + this.zDWsfFRp + ", prettyPrint=" + this.ivfTYNl + ", explicitNulls=" + this.osx7Pl0E + ", prettyPrintIndent='" + this.dUI84 + "', coerceInputValues=" + this.oZ7qYn + ", useArrayPolymorphism=" + this.rjljd6i + ", classDiscriminator='" + this.zPJpxWz + "', allowSpecialFloatingPointValues=" + this.qLLw0g + ", useAlternativeNames=" + this.q1ORKN + ", namingStrategy=" + ((Object) null) + ", decodeEnumsCaseInsensitive=" + this.uTIfLNK0 + ", allowTrailingComma=" + this.uYRSwDm + ", allowComments=" + this.yxejkub + ", classDiscriminatorMode=" + this.mTWLV + ')';
    }

    public final boolean uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final String uYRSwDm() {
        return this.dUI84;
    }

    public final boolean yxejkub() {
        return this.q1ORKN;
    }

    public final boolean zDWsfFRp() {
        return this.uYRSwDm;
    }

    public final boolean zPJpxWz() {
        return this.osx7Pl0E;
    }

    public /* synthetic */ W7Cnq5(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, RkdvoZ rkdvoZ, boolean z20, boolean z21, boolean z22, MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & 128) != 0 ? false : z16, (i10 & 256) != 0 ? false : z17, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "type" : str2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z18, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 ? z19 : true, (i10 & 4096) != 0 ? null : rkdvoZ, (i10 & 8192) != 0 ? false : z20, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z21, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z22, (i10 & 65536) != 0 ? MY3jR.POLYMORPHIC : mY3jR);
    }
}
