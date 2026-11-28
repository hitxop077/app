package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR implements ListIterator, KMappedMarker {
    public int njNibPNp;
    public int vo5p9AUA;

    public MY3jR(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void dUI84(int i10) {
        this.njNibPNp = i10;
    }

    public final void eLbhX59K() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
    }

    public final void eszJ2B0a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.njNibPNp < this.vo5p9AUA;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.njNibPNp > 0;
    }

    public final int ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.njNibPNp;
    }

    public final void oZ7qYn(int i10) {
        this.vo5p9AUA = i10;
    }

    public final int osx7Pl0E() {
        return this.vo5p9AUA;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.njNibPNp - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
