package wodoxfe;

import android.util.LongSparseArray;
import kotlin.collections.LongIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends LongIterator {
        public int njNibPNp;
        final /* synthetic */ LongSparseArray<Object> vo5p9AUA;

        public MY3jR(LongSparseArray longSparseArray) {
            this.vo5p9AUA = longSparseArray;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < this.vo5p9AUA.size();
        }

        @Override // kotlin.collections.LongIterator
        public long nextLong() {
            LongSparseArray<Object> longSparseArray = this.vo5p9AUA;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            return longSparseArray.keyAt(i10);
        }
    }

    public static final LongIterator eszJ2B0a(LongSparseArray longSparseArray) {
        return new MY3jR(longSparseArray);
    }
}
