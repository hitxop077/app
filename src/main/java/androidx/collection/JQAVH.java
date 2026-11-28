package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH implements Iterator, KMutableIterator {
    public boolean gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;

    public JQAVH(int i10) {
        this.njNibPNp = i10;
    }

    public abstract void eLbhX59K(int i10);

    public abstract Object eszJ2B0a(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.vo5p9AUA < this.njNibPNp;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objEszJ2B0a = eszJ2B0a(this.vo5p9AUA);
        this.vo5p9AUA++;
        this.gmzPK = true;
        return objEszJ2B0a;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.gmzPK) {
            z4fg5.LNd998w.aXYSYCVY("Call next() before removing an element.");
        }
        int i10 = this.vo5p9AUA - 1;
        this.vo5p9AUA = i10;
        eLbhX59K(i10);
        this.njNibPNp--;
        this.gmzPK = false;
    }
}
