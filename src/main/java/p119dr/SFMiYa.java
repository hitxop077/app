package p119dr;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class SFMiYa {
    public final boolean aXYSYCVY;
    public final int dUI84;
    public final String eLbhX59K;
    public final UjGBKKw eszJ2B0a;
    public final long ivfTYNl;
    public final Integer mTWLV;
    public final long oZ7qYn;
    public final long osx7Pl0E;
    public final Long q1ORKN;
    public final Long qLLw0g;
    public final List rJCQt16;
    public final int rjljd6i;
    public final Long uTIfLNK0;
    public final Integer uYRSwDm;
    public final Integer yxejkub;
    public final long zDWsfFRp;
    public final int zPJpxWz;

    public SFMiYa(UjGBKKw canonicalPath, boolean z10, String comment, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.eszJ2B0a = canonicalPath;
        this.aXYSYCVY = z10;
        this.eLbhX59K = comment;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        this.osx7Pl0E = j12;
        this.dUI84 = i10;
        this.oZ7qYn = j13;
        this.rjljd6i = i11;
        this.zPJpxWz = i12;
        this.qLLw0g = l10;
        this.q1ORKN = l11;
        this.uTIfLNK0 = l12;
        this.uYRSwDm = num;
        this.yxejkub = num2;
        this.mTWLV = num3;
        this.rJCQt16 = new ArrayList();
    }

    public final UjGBKKw aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Long dUI84() {
        Long l10 = this.q1ORKN;
        if (l10 != null) {
            return Long.valueOf(O5Z56VT6.dUI84(l10.longValue()));
        }
        Integer num = this.yxejkub;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final List eLbhX59K() {
        return this.rJCQt16;
    }

    public final SFMiYa eszJ2B0a(Integer num, Integer num2, Integer num3) {
        return new SFMiYa(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, num, num2, num3);
    }

    public final int ivfTYNl() {
        return this.dUI84;
    }

    public final Long oZ7qYn() {
        Long l10 = this.qLLw0g;
        if (l10 != null) {
            return Long.valueOf(O5Z56VT6.dUI84(l10.longValue()));
        }
        Integer num = this.uYRSwDm;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i10 = this.zPJpxWz;
        if (i10 != -1) {
            return O5Z56VT6.osx7Pl0E(this.rjljd6i, i10);
        }
        return null;
    }

    public final Long osx7Pl0E() {
        Long l10 = this.uTIfLNK0;
        if (l10 != null) {
            return Long.valueOf(O5Z56VT6.dUI84(l10.longValue()));
        }
        Integer num = this.mTWLV;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final boolean qLLw0g() {
        return this.aXYSYCVY;
    }

    public final long rjljd6i() {
        return this.oZ7qYn;
    }

    public final long zDWsfFRp() {
        return this.ivfTYNl;
    }

    public final long zPJpxWz() {
        return this.osx7Pl0E;
    }

    public /* synthetic */ SFMiYa(UjGBKKw ujGBKKw, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(ujGBKKw, (i13 & 2) != 0 ? false : z10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? -1L : j10, (i13 & 16) != 0 ? -1L : j11, (i13 & 32) != 0 ? -1L : j12, (i13 & 64) != 0 ? -1 : i10, (i13 & 128) == 0 ? j13 : -1L, (i13 & 256) != 0 ? -1 : i11, (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? i12 : -1, (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l10, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : l11, (i13 & 4096) != 0 ? null : l12, (i13 & 8192) != 0 ? null : num, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : num2, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : num3);
    }
}
