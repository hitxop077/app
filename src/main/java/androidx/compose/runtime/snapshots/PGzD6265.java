package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 implements ListIterator, KMutableListIterator {
    public int gmzPK = -1;
    public final Jg4Z0Io9 njNibPNp;
    public int vo5p9AUA;
    public int zYD7SXW6;

    public PGzD6265(Jg4Z0Io9 jg4Z0Io9, int i10) {
        this.njNibPNp = jg4Z0Io9;
        this.vo5p9AUA = i10 - 1;
        this.zYD7SXW6 = jg4Z0Io9.dUI84();
    }

    private final void eszJ2B0a() {
        if (this.njNibPNp.dUI84() != this.zYD7SXW6) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        eszJ2B0a();
        this.njNibPNp.add(this.vo5p9AUA + 1, obj);
        this.gmzPK = -1;
        this.vo5p9AUA++;
        this.zYD7SXW6 = this.njNibPNp.dUI84();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.vo5p9AUA < this.njNibPNp.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.vo5p9AUA >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        eszJ2B0a();
        int i10 = this.vo5p9AUA + 1;
        this.gmzPK = i10;
        XR9Xco.dUI84(i10, this.njNibPNp.size());
        Object obj = this.njNibPNp.get(i10);
        this.vo5p9AUA = i10;
        return obj;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.vo5p9AUA + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        eszJ2B0a();
        XR9Xco.dUI84(this.vo5p9AUA, this.njNibPNp.size());
        int i10 = this.vo5p9AUA;
        this.gmzPK = i10;
        Object obj = this.njNibPNp.get(i10);
        this.vo5p9AUA--;
        return obj;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.vo5p9AUA;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        eszJ2B0a();
        this.njNibPNp.remove(this.vo5p9AUA);
        this.vo5p9AUA--;
        this.gmzPK = -1;
        this.zYD7SXW6 = this.njNibPNp.dUI84();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        eszJ2B0a();
        int i10 = this.gmzPK;
        if (i10 < 0) {
            XR9Xco.ivfTYNl();
            throw new KotlinNothingValueException();
        }
        this.njNibPNp.set(i10, obj);
        this.zYD7SXW6 = this.njNibPNp.dUI84();
    }
}
