package p090cr;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p119dr.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class UjGBKKw implements Comparable {
    public static final String gmzPK;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public final GU39Hcg njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ UjGBKKw ivfTYNl(MY3jR mY3jR, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.aXYSYCVY(str, z10);
        }

        public static /* synthetic */ UjGBKKw osx7Pl0E(MY3jR mY3jR, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.eLbhX59K(path, z10);
        }

        public static /* synthetic */ UjGBKKw zDWsfFRp(MY3jR mY3jR, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.eszJ2B0a(file, z10);
        }

        public final UjGBKKw aXYSYCVY(String str, boolean z10) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return N1vNRFSd.qLLw0g(str, z10);
        }

        public final UjGBKKw eLbhX59K(Path path, boolean z10) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return aXYSYCVY(path.toString(), z10);
        }

        public final UjGBKKw eszJ2B0a(File file, boolean z10) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return aXYSYCVY(string, z10);
        }

        public MY3jR() {
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        gmzPK = separator;
    }

    public UjGBKKw(GU39Hcg bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.njNibPNp = bytes;
    }

    public static /* synthetic */ UjGBKKw rJCQt16(UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return ujGBKKw.uYRSwDm(ujGBKKw2, z10);
    }

    public final UjGBKKw dUI84() {
        int iYxejkub = N1vNRFSd.yxejkub(this);
        if (iYxejkub == -1) {
            return null;
        }
        return new UjGBKKw(osx7Pl0E().substring(0, iYxejkub));
    }

    public boolean equals(Object obj) {
        return (obj instanceof UjGBKKw) && Intrinsics.areEqual(((UjGBKKw) obj).osx7Pl0E(), osx7Pl0E());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(UjGBKKw other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return osx7Pl0E().compareTo(other.osx7Pl0E());
    }

    public int hashCode() {
        return osx7Pl0E().hashCode();
    }

    public final File jAM6dcNA() {
        return new File(toString());
    }

    public final List oZ7qYn() {
        ArrayList arrayList = new ArrayList();
        int iYxejkub = N1vNRFSd.yxejkub(this);
        if (iYxejkub == -1) {
            iYxejkub = 0;
        } else if (iYxejkub < osx7Pl0E().size() && osx7Pl0E().getByte(iYxejkub) == 92) {
            iYxejkub++;
        }
        int size = osx7Pl0E().size();
        int i10 = iYxejkub;
        while (iYxejkub < size) {
            if (osx7Pl0E().getByte(iYxejkub) == 47 || osx7Pl0E().getByte(iYxejkub) == 92) {
                arrayList.add(osx7Pl0E().substring(i10, iYxejkub));
                i10 = iYxejkub + 1;
            }
            iYxejkub++;
        }
        if (i10 < osx7Pl0E().size()) {
            arrayList.add(osx7Pl0E().substring(i10, osx7Pl0E().size()));
        }
        return arrayList;
    }

    public final GU39Hcg osx7Pl0E() {
        return this.njNibPNp;
    }

    public final Character oyaOvpOs() {
        if (GU39Hcg.indexOf$default(osx7Pl0E(), N1vNRFSd.eszJ2B0a, 0, 2, (Object) null) != -1 || osx7Pl0E().size() < 2 || osx7Pl0E().getByte(1) != 58) {
            return null;
        }
        char c10 = (char) osx7Pl0E().getByte(0);
        if (('a' > c10 || c10 >= '{') && ('A' > c10 || c10 >= '[')) {
            return null;
        }
        return Character.valueOf(c10);
    }

    public final UjGBKKw q1ORKN() {
        if (Intrinsics.areEqual(osx7Pl0E(), N1vNRFSd.zDWsfFRp) || Intrinsics.areEqual(osx7Pl0E(), N1vNRFSd.eszJ2B0a) || Intrinsics.areEqual(osx7Pl0E(), N1vNRFSd.aXYSYCVY) || N1vNRFSd.uYRSwDm(this)) {
            return null;
        }
        int iQ1ORKN = N1vNRFSd.q1ORKN(this);
        if (iQ1ORKN == 2 && oyaOvpOs() != null) {
            if (osx7Pl0E().size() == 3) {
                return null;
            }
            return new UjGBKKw(GU39Hcg.substring$default(osx7Pl0E(), 0, 3, 1, null));
        }
        if (iQ1ORKN == 1 && osx7Pl0E().startsWith(N1vNRFSd.aXYSYCVY)) {
            return null;
        }
        if (iQ1ORKN != -1 || oyaOvpOs() == null) {
            if (iQ1ORKN == -1) {
                return new UjGBKKw(N1vNRFSd.zDWsfFRp);
            }
            return iQ1ORKN == 0 ? new UjGBKKw(GU39Hcg.substring$default(osx7Pl0E(), 0, 1, 1, null)) : new UjGBKKw(GU39Hcg.substring$default(osx7Pl0E(), 0, iQ1ORKN, 1, null));
        }
        if (osx7Pl0E().size() == 2) {
            return null;
        }
        return new UjGBKKw(GU39Hcg.substring$default(osx7Pl0E(), 0, 2, 1, null));
    }

    public final GU39Hcg qLLw0g() {
        int iQ1ORKN = N1vNRFSd.q1ORKN(this);
        if (iQ1ORKN != -1) {
            return GU39Hcg.substring$default(osx7Pl0E(), iQ1ORKN + 1, 0, 2, null);
        }
        return (oyaOvpOs() == null || osx7Pl0E().size() != 2) ? osx7Pl0E() : GU39Hcg.EMPTY;
    }

    public final boolean rjljd6i() {
        return N1vNRFSd.yxejkub(this) != -1;
    }

    public final Path rtsRj() {
        Path path = Paths.get(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    public String toString() {
        return osx7Pl0E().utf8();
    }

    public final UjGBKKw uTIfLNK0(UjGBKKw other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(dUI84(), other.dUI84())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List listOZ7qYn = oZ7qYn();
        List listOZ7qYn2 = other.oZ7qYn();
        int iMin = Math.min(listOZ7qYn.size(), listOZ7qYn2.size());
        int i10 = 0;
        while (i10 < iMin && Intrinsics.areEqual(listOZ7qYn.get(i10), listOZ7qYn2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && osx7Pl0E().size() == other.osx7Pl0E().size()) {
            return MY3jR.ivfTYNl(vo5p9AUA, ".", false, 1, null);
        }
        if (listOZ7qYn2.subList(i10, listOZ7qYn2.size()).indexOf(N1vNRFSd.ivfTYNl) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.areEqual(other.osx7Pl0E(), N1vNRFSd.zDWsfFRp)) {
            return this;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        GU39Hcg gU39HcgUTIfLNK0 = N1vNRFSd.uTIfLNK0(other);
        if (gU39HcgUTIfLNK0 == null && (gU39HcgUTIfLNK0 = N1vNRFSd.uTIfLNK0(this)) == null) {
            gU39HcgUTIfLNK0 = N1vNRFSd.rtsRj(gmzPK);
        }
        int size = listOZ7qYn2.size();
        for (int i11 = i10; i11 < size; i11++) {
            n1vNRFSd.kuaYnerb(N1vNRFSd.ivfTYNl);
            n1vNRFSd.kuaYnerb(gU39HcgUTIfLNK0);
        }
        int size2 = listOZ7qYn.size();
        while (i10 < size2) {
            n1vNRFSd.kuaYnerb((GU39Hcg) listOZ7qYn.get(i10));
            n1vNRFSd.kuaYnerb(gU39HcgUTIfLNK0);
            i10++;
        }
        return N1vNRFSd.rJCQt16(n1vNRFSd, false);
    }

    public final UjGBKKw uYRSwDm(UjGBKKw child, boolean z10) {
        Intrinsics.checkNotNullParameter(child, "child");
        return N1vNRFSd.zPJpxWz(this, child, z10);
    }

    public final UjGBKKw yxejkub(String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return N1vNRFSd.zPJpxWz(this, N1vNRFSd.rJCQt16(new N1vNRFSd().p5ixf7A(child), false), false);
    }

    public final String zPJpxWz() {
        return qLLw0g().utf8();
    }
}
