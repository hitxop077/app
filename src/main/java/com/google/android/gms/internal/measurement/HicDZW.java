package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Iterator {
    public int njNibPNp = 0;
    public final /* synthetic */ W7Cnq5 vo5p9AUA;

    public HicDZW(W7Cnq5 w7Cnq5) {
        this.vo5p9AUA = w7Cnq5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp < this.vo5p9AUA.eImdmIyv();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (this.njNibPNp < this.vo5p9AUA.eImdmIyv()) {
            W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            return w7Cnq5.mTWLV(i10);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.njNibPNp);
    }
}
