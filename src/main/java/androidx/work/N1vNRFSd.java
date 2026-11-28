package androidx.work;

import android.net.NetworkRequest;
import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final androidx.work.impl.utils.IMpOqqn aXYSYCVY;
    public final long dUI84;
    public final boolean eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public final boolean ivfTYNl;
    public final long oZ7qYn;
    public final boolean osx7Pl0E;
    public final Set rjljd6i;
    public final boolean zDWsfFRp;
    public static final AAnYcst zPJpxWz = new AAnYcst(null);
    public static final N1vNRFSd qLLw0g = new N1vNRFSd(null, false, false, false, 15, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY;
        public boolean eszJ2B0a;
        public boolean ivfTYNl;
        public boolean osx7Pl0E;
        public androidx.work.impl.utils.IMpOqqn eLbhX59K = new androidx.work.impl.utils.IMpOqqn(null, 1, null);
        public LksRT6 zDWsfFRp = LksRT6.NOT_REQUIRED;
        public long dUI84 = -1;
        public long oZ7qYn = -1;
        public Set rjljd6i = new LinkedHashSet();

        public final MY3jR aXYSYCVY(LksRT6 networkType) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            this.zDWsfFRp = networkType;
            this.eLbhX59K = new androidx.work.impl.utils.IMpOqqn(null, 1, null);
            return this;
        }

        public final MY3jR eLbhX59K(boolean z10) {
            this.ivfTYNl = z10;
            return this;
        }

        public final N1vNRFSd eszJ2B0a() {
            Set set = CollectionsKt.toSet(this.rjljd6i);
            return new N1vNRFSd(this.eLbhX59K, this.zDWsfFRp, this.eszJ2B0a, this.aXYSYCVY, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, set);
        }

        public final MY3jR ivfTYNl(boolean z10) {
            this.osx7Pl0E = z10;
            return this;
        }

        public final MY3jR zDWsfFRp(boolean z10) {
            this.aXYSYCVY = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final Uri eszJ2B0a;

        public RFQ3AA8(Uri uri, boolean z10) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.eszJ2B0a = uri;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(RFQ3AA8.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public final Uri eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
        }
    }

    public /* synthetic */ N1vNRFSd(LksRT6 lksRT6, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? LksRT6.NOT_REQUIRED : lksRT6, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12);
    }

    public final long aXYSYCVY() {
        return this.dUI84;
    }

    public final boolean dUI84() {
        return !this.rjljd6i.isEmpty();
    }

    public final Set eLbhX59K() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(N1vNRFSd.class, obj.getClass())) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        if (this.eLbhX59K == n1vNRFSd.eLbhX59K && this.zDWsfFRp == n1vNRFSd.zDWsfFRp && this.ivfTYNl == n1vNRFSd.ivfTYNl && this.osx7Pl0E == n1vNRFSd.osx7Pl0E && this.dUI84 == n1vNRFSd.dUI84 && this.oZ7qYn == n1vNRFSd.oZ7qYn && Intrinsics.areEqual(zDWsfFRp(), n1vNRFSd.zDWsfFRp()) && this.eszJ2B0a == n1vNRFSd.eszJ2B0a) {
            return Intrinsics.areEqual(this.rjljd6i, n1vNRFSd.rjljd6i);
        }
        return false;
    }

    public final long eszJ2B0a() {
        return this.oZ7qYn;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + (this.eLbhX59K ? 1 : 0)) * 31) + (this.zDWsfFRp ? 1 : 0)) * 31) + (this.ivfTYNl ? 1 : 0)) * 31) + (this.osx7Pl0E ? 1 : 0)) * 31;
        long j10 = this.dUI84;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.oZ7qYn;
        int iHashCode2 = (((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.rjljd6i.hashCode()) * 31;
        NetworkRequest networkRequestZDWsfFRp = zDWsfFRp();
        return iHashCode2 + (networkRequestZDWsfFRp != null ? networkRequestZDWsfFRp.hashCode() : 0);
    }

    public final androidx.work.impl.utils.IMpOqqn ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean oZ7qYn() {
        return this.ivfTYNl;
    }

    public final LksRT6 osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final boolean qLLw0g() {
        return this.osx7Pl0E;
    }

    public final boolean rjljd6i() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "Constraints{requiredNetworkType=" + this.eszJ2B0a + ", requiresCharging=" + this.eLbhX59K + ", requiresDeviceIdle=" + this.zDWsfFRp + ", requiresBatteryNotLow=" + this.ivfTYNl + ", requiresStorageNotLow=" + this.osx7Pl0E + ", contentTriggerUpdateDelayMillis=" + this.dUI84 + ", contentTriggerMaxDelayMillis=" + this.oZ7qYn + ", contentUriTriggers=" + this.rjljd6i + ", }";
    }

    public final NetworkRequest zDWsfFRp() {
        return this.aXYSYCVY.aXYSYCVY();
    }

    public final boolean zPJpxWz() {
        return this.zDWsfFRp;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(LksRT6 requiredNetworkType, boolean z10, boolean z11, boolean z12) {
        this(requiredNetworkType, z10, false, z11, z12);
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(LksRT6 requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13) {
        this(requiredNetworkType, z10, z11, z12, z13, -1L, 0L, null, 192, null);
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
    }

    public /* synthetic */ N1vNRFSd(LksRT6 lksRT6, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? LksRT6.NOT_REQUIRED : lksRT6, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? -1L : j10, (i10 & 64) != 0 ? -1L : j11, (i10 & 128) != 0 ? SetsKt.emptySet() : set);
    }

    public N1vNRFSd(LksRT6 requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set contentUriTriggers) {
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.aXYSYCVY = new androidx.work.impl.utils.IMpOqqn(null, 1, null);
        this.eszJ2B0a = requiredNetworkType;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
        this.dUI84 = j10;
        this.oZ7qYn = j11;
        this.rjljd6i = contentUriTriggers;
    }

    public N1vNRFSd(androidx.work.impl.utils.IMpOqqn requiredNetworkRequestCompat, LksRT6 requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set contentUriTriggers) {
        Intrinsics.checkNotNullParameter(requiredNetworkRequestCompat, "requiredNetworkRequestCompat");
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.aXYSYCVY = requiredNetworkRequestCompat;
        this.eszJ2B0a = requiredNetworkType;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
        this.dUI84 = j10;
        this.oZ7qYn = j11;
        this.rjljd6i = contentUriTriggers;
    }

    public N1vNRFSd(N1vNRFSd other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.eLbhX59K = other.eLbhX59K;
        this.zDWsfFRp = other.zDWsfFRp;
        this.aXYSYCVY = other.aXYSYCVY;
        this.eszJ2B0a = other.eszJ2B0a;
        this.ivfTYNl = other.ivfTYNl;
        this.osx7Pl0E = other.osx7Pl0E;
        this.rjljd6i = other.rjljd6i;
        this.dUI84 = other.dUI84;
        this.oZ7qYn = other.oZ7qYn;
    }
}
