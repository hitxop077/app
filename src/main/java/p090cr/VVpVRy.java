package p090cr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class VVpVRy extends Bv3FS {
    public final Bv3FS xINpNt2d;

    public VVpVRy(Bv3FS delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.xINpNt2d = delegate;
    }

    public UjGBKKw bsO5Vo(UjGBKKw path, String functionName, String parameterName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
        return path;
    }

    @Override // p090cr.Bv3FS, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.xINpNt2d.close();
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN ivfTYNl(UjGBKKw file, boolean z10) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.xINpNt2d.ivfTYNl(bsO5Vo(file, "appendingSink", "file"), z10);
    }

    @Override // p090cr.Bv3FS
    public JQAVH jAM6dcNA(UjGBKKw file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.xINpNt2d.jAM6dcNA(bsO5Vo(file, "openReadOnly", "file"));
    }

    public UjGBKKw mK94T(UjGBKKw path, String functionName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        return path;
    }

    @Override // p090cr.Bv3FS
    public Kuh1mAB7 n84TFkA9(UjGBKKw file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.xINpNt2d.n84TFkA9(bsO5Vo(file, "source", "file"));
    }

    @Override // p090cr.Bv3FS
    public void osx7Pl0E(UjGBKKw source, UjGBKKw target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        this.xINpNt2d.osx7Pl0E(bsO5Vo(source, "atomicMove", "source"), bsO5Vo(target, "atomicMove", "target"));
    }

    @Override // p090cr.Bv3FS
    public FsJiNjAN oyaOvpOs(UjGBKKw file, boolean z10) {
        Intrinsics.checkNotNullParameter(file, "file");
        return this.xINpNt2d.oyaOvpOs(bsO5Vo(file, "sink", "file"), z10);
    }

    @Override // p090cr.Bv3FS
    public void q1ORKN(UjGBKKw path, boolean z10) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.xINpNt2d.q1ORKN(bsO5Vo(path, SFConstants.DELETE_ITEM, "path"), z10);
    }

    @Override // p090cr.Bv3FS
    public Lx1jI rJCQt16(UjGBKKw path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Lx1jI lx1jIRJCQt16 = this.xINpNt2d.rJCQt16(bsO5Vo(path, "metadataOrNull", "path"));
        if (lx1jIRJCQt16 == null) {
            return null;
        }
        return lx1jIRJCQt16.ivfTYNl() == null ? lx1jIRJCQt16 : Lx1jI.aXYSYCVY(lx1jIRJCQt16, false, false, mK94T(lx1jIRJCQt16.ivfTYNl(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // p090cr.Bv3FS
    public void rjljd6i(UjGBKKw dir, boolean z10) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.xINpNt2d.rjljd6i(bsO5Vo(dir, "createDirectory", "dir"), z10);
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(getClass()).getSimpleName() + '(' + this.xINpNt2d + ')';
    }

    @Override // p090cr.Bv3FS
    public List uYRSwDm(UjGBKKw dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List listUYRSwDm = this.xINpNt2d.uYRSwDm(bsO5Vo(dir, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listUYRSwDm.iterator();
        while (it2.hasNext()) {
            arrayList.add(mK94T((UjGBKKw) it2.next(), "list"));
        }
        CollectionsKt.sort(arrayList);
        return arrayList;
    }
}
