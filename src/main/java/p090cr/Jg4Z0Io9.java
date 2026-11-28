package p090cr;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 extends Bv3FS {
    public final List bsO5Vo(UjGBKKw ujGBKKw, boolean z10) throws IOException {
        File fileJAM6dcNA = ujGBKKw.jAM6dcNA();
        String[] list = fileJAM6dcNA.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                Intrinsics.checkNotNull(str);
                arrayList.add(ujGBKKw.yxejkub(str));
            }
            CollectionsKt.sort(arrayList);
            return arrayList;
        }
        if (!z10) {
            return null;
        }
        if (fileJAM6dcNA.exists()) {
            throw new IOException("failed to list " + ujGBKKw);
        }
        throw new FileNotFoundException("no such file: " + ujGBKKw);
    }

    public final void eTQUrp(UjGBKKw ujGBKKw) throws IOException {
        if (uTIfLNK0(ujGBKKw)) {
            return;
        }
        throw new IOException(ujGBKKw + " doesn't exist.");
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN ivfTYNl(UjGBKKw file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z10) {
            eTQUrp(file);
        }
        return ZKBAd.ivfTYNl(file.jAM6dcNA(), true);
    }

    @Override // p090cr.Bv3FS
    public JQAVH jAM6dcNA(UjGBKKw file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new JmXmcSi(false, new RandomAccessFile(file.jAM6dcNA(), "r"));
    }

    public final void mK94T(UjGBKKw ujGBKKw) throws IOException {
        if (uTIfLNK0(ujGBKKw)) {
            throw new IOException(ujGBKKw + " already exists.");
        }
    }

    @Override // p090cr.Bv3FS
    public Kuh1mAB7 n84TFkA9(UjGBKKw file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return ZKBAd.rjljd6i(file.jAM6dcNA());
    }

    @Override // p090cr.Bv3FS
    public void osx7Pl0E(UjGBKKw source, UjGBKKw target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.jAM6dcNA().renameTo(target.jAM6dcNA())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN oyaOvpOs(UjGBKKw file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (z10) {
            mK94T(file);
        }
        return EY5bX.zDWsfFRp(file.jAM6dcNA(), false, 1, null);
    }

    @Override // p090cr.Bv3FS
    public void q1ORKN(UjGBKKw path, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileJAM6dcNA = path.jAM6dcNA();
        if (fileJAM6dcNA.delete()) {
            return;
        }
        if (fileJAM6dcNA.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (z10) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // p090cr.Bv3FS
    public Lx1jI rJCQt16(UjGBKKw path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File fileJAM6dcNA = path.jAM6dcNA();
        boolean zIsFile = fileJAM6dcNA.isFile();
        boolean zIsDirectory = fileJAM6dcNA.isDirectory();
        long jLastModified = fileJAM6dcNA.lastModified();
        long length = fileJAM6dcNA.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileJAM6dcNA.exists()) {
            return null;
        }
        return new Lx1jI(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
    }

    @Override // p090cr.Bv3FS
    public void rjljd6i(UjGBKKw dir, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.jAM6dcNA().mkdir()) {
            return;
        }
        Lx1jI lx1jIRJCQt16 = rJCQt16(dir);
        if (lx1jIRJCQt16 == null || !lx1jIRJCQt16.osx7Pl0E()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (z10) {
            throw new IOException(dir + " already exists.");
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // p090cr.Bv3FS
    public List uYRSwDm(UjGBKKw dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List listBsO5Vo = bsO5Vo(dir, true);
        Intrinsics.checkNotNull(listBsO5Vo);
        return listBsO5Vo;
    }
}
