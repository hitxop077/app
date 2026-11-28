package p269io.netty.channel.nio;

import com.paytm.network.utils.RedirectTrail;
import java.nio.channels.SelectionKey;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends AbstractSet {
    public SelectionKey[] njNibPNp = new SelectionKey[RedirectTrail.MAX_SERIALIZED_LEN];
    public int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Iterator {
        public int njNibPNp;

        public MY3jR() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SelectionKey next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            SelectionKey[] selectionKeyArr = XbU7b.this.njNibPNp;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            return selectionKeyArr[i10];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < XbU7b.this.vo5p9AUA;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean add(SelectionKey selectionKey) {
        if (selectionKey == null) {
            return false;
        }
        if (this.vo5p9AUA == this.njNibPNp.length) {
            eLbhX59K();
        }
        SelectionKey[] selectionKeyArr = this.njNibPNp;
        int i10 = this.vo5p9AUA;
        this.vo5p9AUA = i10 + 1;
        selectionKeyArr[i10] = selectionKey;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        SelectionKey[] selectionKeyArr = this.njNibPNp;
        int i10 = this.vo5p9AUA;
        for (int i11 = 0; i11 < i10; i11++) {
            if (selectionKeyArr[i11].equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void eLbhX59K() {
        SelectionKey[] selectionKeyArr = this.njNibPNp;
        SelectionKey[] selectionKeyArr2 = new SelectionKey[selectionKeyArr.length << 1];
        System.arraycopy(selectionKeyArr, 0, selectionKeyArr2, 0, this.vo5p9AUA);
        this.njNibPNp = selectionKeyArr2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new MY3jR();
    }

    public void ivfTYNl(int i10) {
        Arrays.fill(this.njNibPNp, i10, this.vo5p9AUA, (Object) null);
        this.vo5p9AUA = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.vo5p9AUA;
    }

    public void zDWsfFRp() {
        ivfTYNl(0);
    }
}
