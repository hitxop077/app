package androidx.compose.ui.input.pointer;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IMpOqqn {
    public final long aXYSYCVY;
    public final long dUI84;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final float ivfTYNl;
    public final boolean oZ7qYn;
    public final long osx7Pl0E;
    public long q1ORKN;
    public List qLLw0g;
    public final int rjljd6i;
    public LNd998w uTIfLNK0;
    public final boolean zDWsfFRp;
    public final long zPJpxWz;

    public /* synthetic */ IMpOqqn(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15);
    }

    public static /* synthetic */ IMpOqqn eLbhX59K(IMpOqqn iMpOqqn, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15, int i11, Object obj) {
        long j16;
        long j17 = (i11 & 1) != 0 ? iMpOqqn.eszJ2B0a : j10;
        long j18 = (i11 & 2) != 0 ? iMpOqqn.aXYSYCVY : j11;
        long j19 = (i11 & 4) != 0 ? iMpOqqn.eLbhX59K : j12;
        boolean z12 = (i11 & 8) != 0 ? iMpOqqn.zDWsfFRp : z10;
        long j20 = (i11 & 16) != 0 ? iMpOqqn.osx7Pl0E : j13;
        long j21 = (i11 & 32) != 0 ? iMpOqqn.dUI84 : j14;
        boolean z13 = (i11 & 64) != 0 ? iMpOqqn.oZ7qYn : z11;
        int i12 = (i11 & 128) != 0 ? iMpOqqn.rjljd6i : i10;
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            j16 = iMpOqqn.zPJpxWz;
            j17 = j17;
        } else {
            j16 = j15;
        }
        return iMpOqqn.aXYSYCVY(j17, j18, j19, z12, j20, j21, z13, i12, list, j16);
    }

    public final IMpOqqn aXYSYCVY(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15) {
        return zDWsfFRp(j10, j11, j12, z10, this.ivfTYNl, j13, j14, z11, i10, list, j15);
    }

    public final long dUI84() {
        return this.q1ORKN;
    }

    public final void eszJ2B0a() {
        this.uTIfLNK0.eLbhX59K(true);
        this.uTIfLNK0.zDWsfFRp(true);
    }

    public final List ivfTYNl() {
        List list = this.qLLw0g;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final boolean mTWLV() {
        return this.uTIfLNK0.eszJ2B0a() || this.uTIfLNK0.aXYSYCVY();
    }

    public final long oZ7qYn() {
        return this.eLbhX59K;
    }

    public final long osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final boolean q1ORKN() {
        return this.oZ7qYn;
    }

    public final long qLLw0g() {
        return this.dUI84;
    }

    public final boolean rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "PointerInputChange(id=" + ((Object) RkdvoZ.osx7Pl0E(this.eszJ2B0a)) + ", uptimeMillis=" + this.aXYSYCVY + ", position=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.eLbhX59K)) + ", pressed=" + this.zDWsfFRp + ", pressure=" + this.ivfTYNl + ", previousUptimeMillis=" + this.osx7Pl0E + ", previousPosition=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.dUI84)) + ", previousPressed=" + this.oZ7qYn + ", isConsumed=" + mTWLV() + ", type=" + ((Object) O0DWnU.rjljd6i(this.rjljd6i)) + ", historical=" + ivfTYNl() + ",scrollDelta=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.zPJpxWz)) + ')';
    }

    public final long uTIfLNK0() {
        return this.zPJpxWz;
    }

    public final int uYRSwDm() {
        return this.rjljd6i;
    }

    public final long yxejkub() {
        return this.aXYSYCVY;
    }

    public final IMpOqqn zDWsfFRp(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, List list, long j15) {
        IMpOqqn iMpOqqn = new IMpOqqn(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, list, j15, this.q1ORKN, null);
        iMpOqqn.uTIfLNK0 = this.uTIfLNK0;
        return iMpOqqn;
    }

    public final float zPJpxWz() {
        return this.ivfTYNl;
    }

    public /* synthetic */ IMpOqqn(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, list, j15, j16);
    }

    public IMpOqqn(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = z10;
        this.ivfTYNl = f10;
        this.osx7Pl0E = j13;
        this.dUI84 = j14;
        this.oZ7qYn = z11;
        this.rjljd6i = i10;
        this.zPJpxWz = j15;
        this.q1ORKN = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        this.uTIfLNK0 = new LNd998w(z12, z12);
    }

    public /* synthetic */ IMpOqqn(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? O0DWnU.eszJ2B0a.zDWsfFRp() : i10, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j15, null);
    }

    public IMpOqqn(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15, null);
        this.qLLw0g = list;
        this.q1ORKN = j16;
    }
}
