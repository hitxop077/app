package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst implements Iterator {
    public MY3jR njNibPNp = MY3jR.NOT_READY;
    public Object vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public final Object aXYSYCVY() {
        this.njNibPNp = MY3jR.DONE;
        return null;
    }

    public final boolean eLbhX59K() {
        this.njNibPNp = MY3jR.FAILED;
        this.vo5p9AUA = eszJ2B0a();
        if (this.njNibPNp == MY3jR.DONE) {
            return false;
        }
        this.njNibPNp = MY3jR.READY;
        return true;
    }

    public abstract Object eszJ2B0a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        O5Z56VT6.rtsRj(this.njNibPNp != MY3jR.FAILED);
        int iOrdinal = this.njNibPNp.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return eLbhX59K();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.njNibPNp = MY3jR.NOT_READY;
        Object objEszJ2B0a = Bv3FS.eszJ2B0a(this.vo5p9AUA);
        this.vo5p9AUA = null;
        return objEszJ2B0a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
