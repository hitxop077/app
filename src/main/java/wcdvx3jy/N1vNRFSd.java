package wcdvx3jy;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd implements Iterator, KMappedMarker {
    public boolean gmzPK = true;
    public final JmXmcSi[] njNibPNp;
    public int vo5p9AUA;

    public N1vNRFSd(AXWzg4r aXWzg4r, JmXmcSi[] jmXmcSiArr) {
        this.njNibPNp = jmXmcSiArr;
        jmXmcSiArr[0].qLLw0g(aXWzg4r.mTWLV(), aXWzg4r.uTIfLNK0() * 2);
        this.vo5p9AUA = 0;
        ivfTYNl();
    }

    public final int dUI84(int i10) {
        if (this.njNibPNp[i10].dUI84()) {
            return i10;
        }
        if (!this.njNibPNp[i10].oZ7qYn()) {
            return -1;
        }
        AXWzg4r aXWzg4rELbhX59K = this.njNibPNp[i10].eLbhX59K();
        if (i10 == 6) {
            this.njNibPNp[i10 + 1].qLLw0g(aXWzg4rELbhX59K.mTWLV(), aXWzg4rELbhX59K.mTWLV().length);
        } else {
            this.njNibPNp[i10 + 1].qLLw0g(aXWzg4rELbhX59K.mTWLV(), aXWzg4rELbhX59K.uTIfLNK0() * 2);
        }
        return dUI84(i10 + 1);
    }

    public final Object eLbhX59K() {
        eszJ2B0a();
        return this.njNibPNp[this.vo5p9AUA].eszJ2B0a();
    }

    public final void eszJ2B0a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.gmzPK;
    }

    public final void ivfTYNl() {
        if (this.njNibPNp[this.vo5p9AUA].dUI84()) {
            return;
        }
        for (int i10 = this.vo5p9AUA; -1 < i10; i10--) {
            int iDUI84 = dUI84(i10);
            if (iDUI84 == -1 && this.njNibPNp[i10].oZ7qYn()) {
                this.njNibPNp[i10].zPJpxWz();
                iDUI84 = dUI84(i10);
            }
            if (iDUI84 != -1) {
                this.vo5p9AUA = iDUI84;
                return;
            }
            if (i10 > 0) {
                this.njNibPNp[i10 - 1].zPJpxWz();
            }
            this.njNibPNp[i10].qLLw0g(AXWzg4r.ivfTYNl.eszJ2B0a().mTWLV(), 0);
        }
        this.gmzPK = false;
    }

    @Override // java.util.Iterator
    public Object next() {
        eszJ2B0a();
        Object next = this.njNibPNp[this.vo5p9AUA].next();
        ivfTYNl();
        return next;
    }

    public final void oZ7qYn(int i10) {
        this.vo5p9AUA = i10;
    }

    public final JmXmcSi[] osx7Pl0E() {
        return this.njNibPNp;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
