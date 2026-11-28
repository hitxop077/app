package com.paytm.android.chat.usecase.channel;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QChIE25g {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public final boolean aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final Long osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final QChIE25g eszJ2B0a() {
            return new QChIE25g(false, false, false, 0, false, null, false, 127, null);
        }

        public MY3jR() {
        }
    }

    public QChIE25g(boolean z10, boolean z11, boolean z12, int i10, boolean z13, Long l10, boolean z14) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = i10;
        this.ivfTYNl = z13;
        this.osx7Pl0E = l10;
        this.dUI84 = z14;
    }

    public static /* synthetic */ QChIE25g aXYSYCVY(QChIE25g qChIE25g, boolean z10, boolean z11, boolean z12, int i10, boolean z13, Long l10, boolean z14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = qChIE25g.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            z11 = qChIE25g.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            z12 = qChIE25g.eLbhX59K;
        }
        if ((i11 & 8) != 0) {
            i10 = qChIE25g.zDWsfFRp;
        }
        if ((i11 & 16) != 0) {
            z13 = qChIE25g.ivfTYNl;
        }
        if ((i11 & 32) != 0) {
            l10 = qChIE25g.osx7Pl0E;
        }
        if ((i11 & 64) != 0) {
            z14 = qChIE25g.dUI84;
        }
        Long l11 = l10;
        boolean z15 = z14;
        boolean z16 = z13;
        boolean z17 = z12;
        return qChIE25g.eszJ2B0a(z10, z11, z17, i10, z16, l11, z15);
    }

    public final boolean dUI84() {
        return this.ivfTYNl;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QChIE25g)) {
            return false;
        }
        QChIE25g qChIE25g = (QChIE25g) obj;
        return this.eszJ2B0a == qChIE25g.eszJ2B0a && this.aXYSYCVY == qChIE25g.aXYSYCVY && this.eLbhX59K == qChIE25g.eLbhX59K && this.zDWsfFRp == qChIE25g.zDWsfFRp && this.ivfTYNl == qChIE25g.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, qChIE25g.osx7Pl0E) && this.dUI84 == qChIE25g.dUI84;
    }

    public final QChIE25g eszJ2B0a(boolean z10, boolean z11, boolean z12, int i10, boolean z13, Long l10, boolean z14) {
        return new QChIE25g(z10, z11, z12, i10, z13, l10, z14);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31;
        Long l10 = this.osx7Pl0E;
        return ((iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + Boolean.hashCode(this.dUI84);
    }

    public final Long ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean oZ7qYn() {
        return this.dUI84;
    }

    public final int osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final boolean rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "RefreshChannelState(isLoading=" + this.eszJ2B0a + ", hasDataOnLocal=" + this.aXYSYCVY + ", hasDataOnRemote=" + this.eLbhX59K + ", successRefreshCount=" + this.zDWsfFRp + ", isFailure=" + this.ivfTYNl + ", lastRefreshedAt=" + this.osx7Pl0E + ", isFirstPageLoaded=" + this.dUI84 + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ QChIE25g(boolean z10, boolean z11, boolean z12, int i10, boolean z13, Long l10, boolean z14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? 0 : i10, (i11 & 16) != 0 ? false : z13, (i11 & 32) != 0 ? null : l10, (i11 & 64) != 0 ? false : z14);
    }
}
