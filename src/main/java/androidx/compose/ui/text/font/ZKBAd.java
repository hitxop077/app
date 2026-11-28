package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZKBAd implements Comparable {
    public static final ZKBAd bBHqyf;
    public static final ZKBAd cOkM2;
    public static final ZKBAd ca3iT;
    public static final ZKBAd dNE3s;
    public static final ZKBAd fdmP9GD;
    public static final ZKBAd gmzPK;
    public static final ZKBAd i2VlO;
    public static final ZKBAd kEFka3;
    public static final ZKBAd lw3QOa;
    public static final List nhkrxQ;
    public static final ZKBAd pz7TsV;
    public static final ZKBAd qLTwSRg;
    public static final ZKBAd sRtu3PUY;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final ZKBAd vskcqLTQ;
    public static final ZKBAd xINpNt2d;
    public static final ZKBAd xnFvJEz;
    public static final ZKBAd ytgMq;
    public static final ZKBAd zYD7SXW6;
    public static final ZKBAd zigsCJW;
    public final int njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd aXYSYCVY() {
            return ZKBAd.lw3QOa;
        }

        public final ZKBAd dUI84() {
            return ZKBAd.cOkM2;
        }

        public final ZKBAd eLbhX59K() {
            return ZKBAd.qLTwSRg;
        }

        public final ZKBAd eszJ2B0a() {
            return ZKBAd.kEFka3;
        }

        public final ZKBAd ivfTYNl() {
            return ZKBAd.xnFvJEz;
        }

        public final ZKBAd oZ7qYn() {
            return ZKBAd.ytgMq;
        }

        public final ZKBAd osx7Pl0E() {
            return ZKBAd.sRtu3PUY;
        }

        public final ZKBAd q1ORKN() {
            return ZKBAd.pz7TsV;
        }

        public final ZKBAd qLLw0g() {
            return ZKBAd.vskcqLTQ;
        }

        public final ZKBAd rjljd6i() {
            return ZKBAd.ca3iT;
        }

        public final ZKBAd uTIfLNK0() {
            return ZKBAd.dNE3s;
        }

        public final ZKBAd uYRSwDm() {
            return ZKBAd.i2VlO;
        }

        public final ZKBAd zDWsfFRp() {
            return ZKBAd.bBHqyf;
        }

        public final ZKBAd zPJpxWz() {
            return ZKBAd.fdmP9GD;
        }

        public MY3jR() {
        }
    }

    static {
        ZKBAd zKBAd = new ZKBAd(100);
        gmzPK = zKBAd;
        ZKBAd zKBAd2 = new ZKBAd(200);
        zYD7SXW6 = zKBAd2;
        ZKBAd zKBAd3 = new ZKBAd(300);
        xINpNt2d = zKBAd3;
        ZKBAd zKBAd4 = new ZKBAd(400);
        fdmP9GD = zKBAd4;
        ZKBAd zKBAd5 = new ZKBAd(500);
        vskcqLTQ = zKBAd5;
        ZKBAd zKBAd6 = new ZKBAd(p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
        pz7TsV = zKBAd6;
        ZKBAd zKBAd7 = new ZKBAd(700);
        dNE3s = zKBAd7;
        ZKBAd zKBAd8 = new ZKBAd(800);
        i2VlO = zKBAd8;
        ZKBAd zKBAd9 = new ZKBAd(900);
        zigsCJW = zKBAd9;
        ca3iT = zKBAd;
        bBHqyf = zKBAd2;
        xnFvJEz = zKBAd3;
        cOkM2 = zKBAd4;
        sRtu3PUY = zKBAd5;
        ytgMq = zKBAd6;
        lw3QOa = zKBAd7;
        qLTwSRg = zKBAd8;
        kEFka3 = zKBAd9;
        nhkrxQ = CollectionsKt.listOf((Object[]) new ZKBAd[]{zKBAd, zKBAd2, zKBAd3, zKBAd4, zKBAd5, zKBAd6, zKBAd7, zKBAd8, zKBAd9});
    }

    public ZKBAd(int i10) {
        this.njNibPNp = i10;
        if (1 > i10 || i10 >= 1001) {
            throw new IllegalArgumentException(("Font weight can be in range [1, 1000]. Current value: " + i10).toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZKBAd) && this.njNibPNp == ((ZKBAd) obj).njNibPNp;
    }

    public int hashCode() {
        return this.njNibPNp;
    }

    public final int n84TFkA9() {
        return this.njNibPNp;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public int compareTo(ZKBAd zKBAd) {
        return Intrinsics.compare(this.njNibPNp, zKBAd.njNibPNp);
    }

    public String toString() {
        return "FontWeight(weight=" + this.njNibPNp + ')';
    }
}
