package com.google.android.gms.internal.time;

import java.io.Closeable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class BUkEd implements Closeable, AutoCloseable {
    public static final ThreadLocal vo5p9AUA = new RVm1H();
    public int njNibPNp = 0;

    public static BUkEd dUI84() {
        return (BUkEd) vo5p9AUA.get();
    }

    public static int eszJ2B0a() {
        return dUI84().njNibPNp;
    }

    public static BUkEd osx7Pl0E() {
        BUkEd bUkEdDUI84 = dUI84();
        int i10 = bUkEdDUI84.njNibPNp + 1;
        bUkEdDUI84.njNibPNp = i10;
        if (i10 != 0) {
            return bUkEdDUI84;
        }
        throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.njNibPNp;
        if (i10 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.njNibPNp = i10 - 1;
    }

    public final int ivfTYNl() {
        return this.njNibPNp;
    }
}
