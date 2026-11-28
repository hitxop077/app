package androidx.compose.ui.input.pointer;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf {
    public final long aXYSYCVY;
    public final int dUI84;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final float osx7Pl0E;
    public final long qLLw0g;
    public final List rjljd6i;
    public final long zDWsfFRp;
    public final long zPJpxWz;

    public /* synthetic */ ItX6BnZf(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, z10, f10, i10, z11, list, j14, j15);
    }

    public final boolean aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final long dUI84() {
        return this.eLbhX59K;
    }

    public final List eLbhX59K() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItX6BnZf)) {
            return false;
        }
        ItX6BnZf itX6BnZf = (ItX6BnZf) obj;
        return RkdvoZ.zDWsfFRp(this.eszJ2B0a, itX6BnZf.eszJ2B0a) && this.aXYSYCVY == itX6BnZf.aXYSYCVY && fu36n3.W7Cnq5.zPJpxWz(this.eLbhX59K, itX6BnZf.eLbhX59K) && fu36n3.W7Cnq5.zPJpxWz(this.zDWsfFRp, itX6BnZf.zDWsfFRp) && this.ivfTYNl == itX6BnZf.ivfTYNl && Float.compare(this.osx7Pl0E, itX6BnZf.osx7Pl0E) == 0 && O0DWnU.dUI84(this.dUI84, itX6BnZf.dUI84) && this.oZ7qYn == itX6BnZf.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, itX6BnZf.rjljd6i) && fu36n3.W7Cnq5.zPJpxWz(this.zPJpxWz, itX6BnZf.zPJpxWz) && fu36n3.W7Cnq5.zPJpxWz(this.qLLw0g, itX6BnZf.qLLw0g);
    }

    public final boolean eszJ2B0a() {
        return this.oZ7qYn;
    }

    public int hashCode() {
        return (((((((((((((((((((RkdvoZ.ivfTYNl(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + fu36n3.W7Cnq5.yxejkub(this.eLbhX59K)) * 31) + fu36n3.W7Cnq5.yxejkub(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E)) * 31) + O0DWnU.oZ7qYn(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + fu36n3.W7Cnq5.yxejkub(this.zPJpxWz)) * 31) + fu36n3.W7Cnq5.yxejkub(this.qLLw0g);
    }

    public final long ivfTYNl() {
        return this.qLLw0g;
    }

    public final float oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final long osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final long qLLw0g() {
        return this.aXYSYCVY;
    }

    public final long rjljd6i() {
        return this.zPJpxWz;
    }

    public String toString() {
        return "PointerInputEventData(id=" + ((Object) RkdvoZ.osx7Pl0E(this.eszJ2B0a)) + ", uptime=" + this.aXYSYCVY + ", positionOnScreen=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.eLbhX59K)) + ", position=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.zDWsfFRp)) + ", down=" + this.ivfTYNl + ", pressure=" + this.osx7Pl0E + ", type=" + ((Object) O0DWnU.rjljd6i(this.dUI84)) + ", activeHover=" + this.oZ7qYn + ", historical=" + this.rjljd6i + ", scrollDelta=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.zPJpxWz)) + ", originalEventPosition=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.qLLw0g)) + ')';
    }

    public final long zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final int zPJpxWz() {
        return this.dUI84;
    }

    public ItX6BnZf(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = j13;
        this.ivfTYNl = z10;
        this.osx7Pl0E = f10;
        this.dUI84 = i10;
        this.oZ7qYn = z11;
        this.rjljd6i = list;
        this.zPJpxWz = j14;
        this.qLLw0g = j15;
    }
}
