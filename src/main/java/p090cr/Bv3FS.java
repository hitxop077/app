package p090cr;

import java.io.Closeable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p119dr.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Bv3FS implements Closeable, AutoCloseable {
    public static final UjGBKKw gmzPK;
    public static final MY3jR njNibPNp = new MY3jR(null);
    public static final Bv3FS vo5p9AUA;
    public static final Bv3FS zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        Bv3FS jg4Z0Io9;
        try {
            Class.forName("java.nio.file.Files");
            jg4Z0Io9 = new GMtmhHQ();
        } catch (ClassNotFoundException unused) {
            jg4Z0Io9 = new Jg4Z0Io9();
        }
        vo5p9AUA = jg4Z0Io9;
        UjGBKKw.MY3jR mY3jR = UjGBKKw.vo5p9AUA;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        gmzPK = UjGBKKw.MY3jR.ivfTYNl(mY3jR, property, false, 1, null);
        ClassLoader classLoader = p119dr.Bv3FS.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
        zYD7SXW6 = new p119dr.Bv3FS(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ void zPJpxWz(Bv3FS bv3FS, UjGBKKw ujGBKKw, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        bv3FS.rjljd6i(ujGBKKw, z10);
    }

    public final void dUI84(UjGBKKw dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        oZ7qYn(dir, false);
    }

    public final FsJiNjAN eszJ2B0a(UjGBKKw file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return ivfTYNl(file, false);
    }

    public abstract FsJiNjAN ivfTYNl(UjGBKKw ujGBKKw, boolean z10);

    public abstract JQAVH jAM6dcNA(UjGBKKw ujGBKKw);

    public abstract Kuh1mAB7 n84TFkA9(UjGBKKw ujGBKKw);

    public final void oZ7qYn(UjGBKKw dir, boolean z10) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        LNd998w.eszJ2B0a(this, dir, z10);
    }

    public abstract void osx7Pl0E(UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2);

    public abstract FsJiNjAN oyaOvpOs(UjGBKKw ujGBKKw, boolean z10);

    public abstract void q1ORKN(UjGBKKw ujGBKKw, boolean z10);

    public final void qLLw0g(UjGBKKw path) {
        Intrinsics.checkNotNullParameter(path, "path");
        q1ORKN(path, false);
    }

    public abstract Lx1jI rJCQt16(UjGBKKw ujGBKKw);

    public abstract void rjljd6i(UjGBKKw ujGBKKw, boolean z10);

    public final FsJiNjAN rtsRj(UjGBKKw file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return oyaOvpOs(file, false);
    }

    public final boolean uTIfLNK0(UjGBKKw path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return LNd998w.aXYSYCVY(this, path);
    }

    public abstract List uYRSwDm(UjGBKKw ujGBKKw);

    public final Lx1jI yxejkub(UjGBKKw path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return LNd998w.eLbhX59K(this, path);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
