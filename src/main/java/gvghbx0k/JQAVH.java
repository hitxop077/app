package gvghbx0k;

import com.airbnb.lottie.QChIE25g;
import com.airbnb.lottie.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JQAVH implements RFQ3AA8 {
    public final MY3jR aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MY3jR forId(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public JQAVH(String str, MY3jR mY3jR, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = z10;
    }

    public MY3jR aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // gvghbx0k.RFQ3AA8
    public f3xyot.RFQ3AA8 eszJ2B0a(QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW, qj7xas.AAnYcst aAnYcst) {
        if (qChIE25g.yRhi0ouT(UvR31Td.MergePathsApi19)) {
            return new f3xyot.Bv3FS(this);
        }
        j05nfv3.XbU7b.eLbhX59K("Animation contains merge paths but they are disabled.");
        return null;
    }

    public String toString() {
        return "MergePaths{mode=" + this.aXYSYCVY + '}';
    }

    public boolean zDWsfFRp() {
        return this.eLbhX59K;
    }
}
