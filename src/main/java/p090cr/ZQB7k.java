package p090cr;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p119dr.HicDZW;
import p119dr.O5Z56VT6;
import p119dr.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class ZQB7k extends Bv3FS {
    public static final MY3jR dNE3s = new MY3jR(null);
    public static final UjGBKKw i2VlO = UjGBKKw.MY3jR.ivfTYNl(UjGBKKw.vo5p9AUA, "/", false, 1, null);
    public final Bv3FS fdmP9GD;
    public final String pz7TsV;
    public final Map vskcqLTQ;
    public final UjGBKKw xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public ZQB7k(UjGBKKw zipPath, Bv3FS fileSystem, Map entries, String str) {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.xINpNt2d = zipPath;
        this.fdmP9GD = fileSystem;
        this.vskcqLTQ = entries;
        this.pz7TsV = str;
    }

    private final List mK94T(UjGBKKw ujGBKKw, boolean z10) throws IOException {
        SFMiYa sFMiYa = (SFMiYa) this.vskcqLTQ.get(bsO5Vo(ujGBKKw));
        if (sFMiYa != null) {
            return CollectionsKt.toList(sFMiYa.eLbhX59K());
        }
        if (!z10) {
            return null;
        }
        throw new IOException("not a directory: " + ujGBKKw);
    }

    public final UjGBKKw bsO5Vo(UjGBKKw ujGBKKw) {
        return i2VlO.uYRSwDm(ujGBKKw, true);
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN ivfTYNl(UjGBKKw file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p090cr.Bv3FS
    public JQAVH jAM6dcNA(UjGBKKw file) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // p090cr.Bv3FS
    public Kuh1mAB7 n84TFkA9(UjGBKKw file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        SFMiYa sFMiYa = (SFMiYa) this.vskcqLTQ.get(bsO5Vo(file));
        if (sFMiYa == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        JQAVH jqavhJAM6dcNA = this.fdmP9GD.jAM6dcNA(this.xINpNt2d);
        W7Cnq5 th2 = null;
        try {
            W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(jqavhJAM6dcNA.uTIfLNK0(sFMiYa.rjljd6i()));
            if (jqavhJAM6dcNA != null) {
                try {
                    jqavhJAM6dcNA.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            th = th2;
            th2 = w7Cnq5ELbhX59K;
        } catch (Throwable th4) {
            th = th4;
            if (jqavhJAM6dcNA != null) {
                try {
                    jqavhJAM6dcNA.close();
                } catch (Throwable th5) {
                    ExceptionsKt.addSuppressed(th, th5);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        O5Z56VT6.n84TFkA9(th2);
        return sFMiYa.ivfTYNl() == 0 ? new HicDZW(th2, sFMiYa.zPJpxWz(), true) : new HicDZW(new O5Z56VT6(new HicDZW(th2, sFMiYa.zDWsfFRp(), true), new Inflater(true)), sFMiYa.zPJpxWz(), false);
    }

    @Override // p090cr.Bv3FS
    public void osx7Pl0E(UjGBKKw source, UjGBKKw target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN oyaOvpOs(UjGBKKw file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p090cr.Bv3FS
    public void q1ORKN(UjGBKKw path, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p090cr.Bv3FS
    public Lx1jI rJCQt16(UjGBKKw path) throws Throwable {
        Throwable th2;
        Throwable th3;
        Intrinsics.checkNotNullParameter(path, "path");
        SFMiYa sFMiYaRJCQt16 = (SFMiYa) this.vskcqLTQ.get(bsO5Vo(path));
        if (sFMiYaRJCQt16 == null) {
            return null;
        }
        if (sFMiYaRJCQt16.rjljd6i() != -1) {
            JQAVH jqavhJAM6dcNA = this.fdmP9GD.jAM6dcNA(this.xINpNt2d);
            try {
                W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(jqavhJAM6dcNA.uTIfLNK0(sFMiYaRJCQt16.rjljd6i()));
                try {
                    sFMiYaRJCQt16 = O5Z56VT6.rJCQt16(w7Cnq5ELbhX59K, sFMiYaRJCQt16);
                    if (w7Cnq5ELbhX59K != null) {
                        try {
                            w7Cnq5ELbhX59K.close();
                        } catch (Throwable th4) {
                            th3 = th4;
                        }
                    }
                    th3 = null;
                } catch (Throwable th5) {
                    if (w7Cnq5ELbhX59K != null) {
                        try {
                            w7Cnq5ELbhX59K.close();
                        } catch (Throwable th6) {
                            ExceptionsKt.addSuppressed(th5, th6);
                        }
                    }
                    th3 = th5;
                    sFMiYaRJCQt16 = null;
                }
                if (th3 != null) {
                    throw th3;
                }
                if (jqavhJAM6dcNA != null) {
                    try {
                        jqavhJAM6dcNA.close();
                    } catch (Throwable th7) {
                        th2 = th7;
                    }
                }
                th2 = null;
            } catch (Throwable th8) {
                if (jqavhJAM6dcNA != null) {
                    try {
                        jqavhJAM6dcNA.close();
                    } catch (Throwable th9) {
                        ExceptionsKt.addSuppressed(th8, th9);
                    }
                }
                th2 = th8;
                sFMiYaRJCQt16 = null;
            }
            if (th2 != null) {
                throw th2;
            }
        }
        return new Lx1jI(!sFMiYaRJCQt16.qLLw0g(), sFMiYaRJCQt16.qLLw0g(), null, sFMiYaRJCQt16.qLLw0g() ? null : Long.valueOf(sFMiYaRJCQt16.zPJpxWz()), sFMiYaRJCQt16.osx7Pl0E(), sFMiYaRJCQt16.oZ7qYn(), sFMiYaRJCQt16.dUI84(), null, 128, null);
    }

    @Override // p090cr.Bv3FS
    public void rjljd6i(UjGBKKw dir, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p090cr.Bv3FS
    public List uYRSwDm(UjGBKKw dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List listMK94T = mK94T(dir, true);
        Intrinsics.checkNotNull(listMK94T);
        return listMK94T;
    }
}
