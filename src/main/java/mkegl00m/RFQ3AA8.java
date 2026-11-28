package mkegl00m;

import f5zilcb.VVpVRy;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements Iterator {
    public final AAnYcst njNibPNp;
    public int vo5p9AUA = -1;

    public RFQ3AA8(AAnYcst aAnYcst) {
        this.njNibPNp = (AAnYcst) VVpVRy.uTIfLNK0(aAnYcst);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.vo5p9AUA < this.njNibPNp.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            AAnYcst aAnYcst = this.njNibPNp;
            int i10 = this.vo5p9AUA + 1;
            this.vo5p9AUA = i10;
            return aAnYcst.get(i10);
        }
        throw new NoSuchElementException("Cannot advance the iterator beyond " + this.vo5p9AUA);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
