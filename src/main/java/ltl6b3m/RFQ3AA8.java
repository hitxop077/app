package ltl6b3m;

import java.util.List;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface RFQ3AA8 extends List, AAnYcst, KMappedMarker {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractList implements RFQ3AA8 {
        public final int gmzPK;
        public final RFQ3AA8 njNibPNp;
        public final int vo5p9AUA;
        public int zYD7SXW6;

        public MY3jR(RFQ3AA8 rfq3aa8, int i10, int i11) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = i10;
            this.gmzPK = i11;
            bb5cu.LNd998w.eLbhX59K(i10, i11, rfq3aa8.size());
            this.zYD7SXW6 = i11 - i10;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public Object get(int i10) {
            bb5cu.LNd998w.eszJ2B0a(i10, this.zYD7SXW6);
            return this.njNibPNp.get(this.vo5p9AUA + i10);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        /* JADX INFO: renamed from: getSize */
        public int get_size() {
            return this.zYD7SXW6;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public RFQ3AA8 subList(int i10, int i11) {
            bb5cu.LNd998w.eLbhX59K(i10, i11, this.zYD7SXW6);
            RFQ3AA8 rfq3aa8 = this.njNibPNp;
            int i12 = this.vo5p9AUA;
            return new MY3jR(rfq3aa8, i10 + i12, i12 + i11);
        }
    }

    @Override // java.util.List
    default RFQ3AA8 subList(int i10, int i11) {
        return new MY3jR(this, i10, i11);
    }
}
