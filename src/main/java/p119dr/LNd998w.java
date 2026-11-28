package p119dr;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import p090cr.Bv3FS;
import p090cr.Lx1jI;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static final boolean aXYSYCVY(Bv3FS bv3FS, UjGBKKw path) {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        return bv3FS.rJCQt16(path) != null;
    }

    public static final Lx1jI eLbhX59K(Bv3FS bv3FS, UjGBKKw path) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        Lx1jI lx1jIRJCQt16 = bv3FS.rJCQt16(path);
        if (lx1jIRJCQt16 != null) {
            return lx1jIRJCQt16;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public static final void eszJ2B0a(Bv3FS bv3FS, UjGBKKw dir, boolean z10) {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        Intrinsics.checkNotNullParameter(dir, "dir");
        ArrayDeque arrayDeque = new ArrayDeque();
        for (UjGBKKw ujGBKKwQ1ORKN = dir; ujGBKKwQ1ORKN != null && !bv3FS.uTIfLNK0(ujGBKKwQ1ORKN); ujGBKKwQ1ORKN = ujGBKKwQ1ORKN.q1ORKN()) {
            arrayDeque.addFirst(ujGBKKwQ1ORKN);
        }
        if (z10 && arrayDeque.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it2 = arrayDeque.iterator();
        while (it2.hasNext()) {
            Bv3FS.zPJpxWz(bv3FS, (UjGBKKw) it2.next(), false, 2, null);
        }
    }
}
