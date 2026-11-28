package p409na;

import Jk.lHPv.dmEsJK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UjGBKKw {
    public static final TPlO3 q1ORKN;
    public static final MY3jR qLLw0g;
    public boolean aXYSYCVY;
    public String dUI84;
    public int eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public List oZ7qYn;
    public String osx7Pl0E;
    public EY5bX rjljd6i;
    public BgOcqi zDWsfFRp;
    public EY5bX zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        MY3jR mY3jR = new MY3jR(null);
        qLLw0g = mY3jR;
        q1ORKN = ECK8f.eLbhX59K(QChIE25g.eszJ2B0a(mY3jR));
    }

    public UjGBKKw(BgOcqi bgOcqi, String host, int i10, String str, String str2, List list, ZKBAd parameters, String fragment, boolean z10) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(list, dmEsJK.fphO);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = host;
        this.aXYSYCVY = z10;
        this.eLbhX59K = i10;
        this.zDWsfFRp = bgOcqi;
        this.ivfTYNl = str != null ? XbU7b.uTIfLNK0(str, false, 1, null) : null;
        this.osx7Pl0E = str2 != null ? XbU7b.uTIfLNK0(str2, false, 1, null) : null;
        this.dUI84 = XbU7b.n84TFkA9(fragment, false, false, null, 7, null);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(XbU7b.rtsRj((String) it2.next()));
        }
        this.oZ7qYn = arrayList;
        EY5bX eY5bXZDWsfFRp = CuakH3s9.zDWsfFRp(parameters);
        this.rjljd6i = eY5bXZDWsfFRp;
        this.zPJpxWz = new Q5YIo(eY5bXZDWsfFRp);
    }

    public final TPlO3 aXYSYCVY() {
        eszJ2B0a();
        return new TPlO3(this.zDWsfFRp, this.eszJ2B0a, this.eLbhX59K, uTIfLNK0(), this.zPJpxWz.build(), rjljd6i(), jAM6dcNA(), q1ORKN(), this.aXYSYCVY, eLbhX59K());
    }

    public final void bsO5Vo(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.oZ7qYn = list;
    }

    public final void c1pvtY(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eszJ2B0a = str;
    }

    public final List dUI84() {
        return this.oZ7qYn;
    }

    public final void eImdmIyv(int i10) {
        if (i10 >= 0 && i10 < 65536) {
            this.eLbhX59K = i10;
            return;
        }
        throw new IllegalArgumentException(("Port must be between 0 and 65535, or 0 if not set. Provided: " + i10).toString());
    }

    public final String eLbhX59K() {
        eszJ2B0a();
        String string = ((StringBuilder) UvR31Td.osx7Pl0E(this, new StringBuilder(256))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void eTQUrp(BgOcqi bgOcqi) {
        this.zDWsfFRp = bgOcqi;
    }

    public final void eszJ2B0a() {
        if (this.eszJ2B0a.length() <= 0 && !Intrinsics.areEqual(yxejkub().getName(), "file")) {
            TPlO3 tPlO3 = q1ORKN;
            this.eszJ2B0a = tPlO3.getHost();
            if (this.zDWsfFRp == null) {
                this.zDWsfFRp = tPlO3.getProtocolOrNull();
            }
            if (this.eLbhX59K == 0) {
                eImdmIyv(tPlO3.getSpecifiedPort());
            }
        }
    }

    public final EY5bX ivfTYNl() {
        return this.rjljd6i;
    }

    public final String jAM6dcNA() {
        String str = this.ivfTYNl;
        if (str != null) {
            return XbU7b.rjljd6i(str, 0, 0, null, 7, null);
        }
        return null;
    }

    public final void mK94T(BgOcqi value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zDWsfFRp = value;
    }

    public final BgOcqi mTWLV() {
        return this.zDWsfFRp;
    }

    public final void n84TFkA9(String str) {
        this.osx7Pl0E = str;
    }

    public final void nyeBEo(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public final String oZ7qYn() {
        return this.ivfTYNl;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final void oyaOvpOs(EY5bX value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.rjljd6i = value;
        this.zPJpxWz = new Q5YIo(value);
    }

    public final String q1ORKN() {
        String str = this.osx7Pl0E;
        if (str != null) {
            return XbU7b.rjljd6i(str, 0, 0, null, 7, null);
        }
        return null;
    }

    public final EY5bX qLLw0g() {
        return this.zPJpxWz;
    }

    public final boolean rJCQt16() {
        return this.aXYSYCVY;
    }

    public final String rjljd6i() {
        return XbU7b.qLLw0g(this.dUI84, 0, 0, false, null, 15, null);
    }

    public final void rtsRj(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dUI84 = str;
    }

    public final void sMxPLer(String str) {
        this.ivfTYNl = str;
    }

    public String toString() {
        String string = ((StringBuilder) UvR31Td.osx7Pl0E(this, new StringBuilder(256))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final List uTIfLNK0() {
        List list = this.oZ7qYn;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(XbU7b.rjljd6i((String) it2.next(), 0, 0, null, 7, null));
        }
        return arrayList;
    }

    public final int uYRSwDm() {
        return this.eLbhX59K;
    }

    public final void wtGiK9b(String str) {
        this.ivfTYNl = str != null ? XbU7b.uTIfLNK0(str, false, 1, null) : null;
    }

    public final BgOcqi yxejkub() {
        BgOcqi bgOcqi = this.zDWsfFRp;
        return bgOcqi == null ? BgOcqi.Companion.eLbhX59K() : bgOcqi;
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }

    public final String zPJpxWz() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ UjGBKKw(BgOcqi bgOcqi, String str, int i10, String str2, String str3, List list, ZKBAd zKBAd, String str4, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bgOcqi, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? CollectionsKt.emptyList() : list, (i11 & 64) != 0 ? ZKBAd.aXYSYCVY.eszJ2B0a() : zKBAd, (i11 & 128) != 0 ? "" : str4, (i11 & 256) != 0 ? false : z10);
    }
}
