package f3xyot;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Bv3FS implements VVpVRy, JQAVH {
    public final gvghbx0k.JQAVH osx7Pl0E;
    public final String zDWsfFRp;
    public final Path eszJ2B0a = new Path();
    public final Path aXYSYCVY = new Path();
    public final Path eLbhX59K = new Path();
    public final List ivfTYNl = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[gvghbx0k.JQAVH.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[gvghbx0k.JQAVH.MY3jR.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[gvghbx0k.JQAVH.MY3jR.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[gvghbx0k.JQAVH.MY3jR.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[gvghbx0k.JQAVH.MY3jR.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[gvghbx0k.JQAVH.MY3jR.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public Bv3FS(gvghbx0k.JQAVH jqavh) {
        this.zDWsfFRp = jqavh.eLbhX59K();
        this.osx7Pl0E = jqavh;
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        for (int i10 = 0; i10 < this.ivfTYNl.size(); i10++) {
            ((VVpVRy) this.ivfTYNl.get(i10)).dUI84(list, list2);
        }
    }

    public final void eLbhX59K(Path.Op op2) {
        this.aXYSYCVY.reset();
        this.eszJ2B0a.reset();
        for (int size = this.ivfTYNl.size() - 1; size >= 1; size--) {
            VVpVRy vVpVRy = (VVpVRy) this.ivfTYNl.get(size);
            if (vVpVRy instanceof LNd998w) {
                LNd998w lNd998w = (LNd998w) vVpVRy;
                List listQLLw0g = lNd998w.qLLw0g();
                for (int size2 = listQLLw0g.size() - 1; size2 >= 0; size2--) {
                    Path path = ((VVpVRy) listQLLw0g.get(size2)).getPath();
                    path.transform(lNd998w.q1ORKN());
                    this.aXYSYCVY.addPath(path);
                }
            } else {
                this.aXYSYCVY.addPath(vVpVRy.getPath());
            }
        }
        VVpVRy vVpVRy2 = (VVpVRy) this.ivfTYNl.get(0);
        if (vVpVRy2 instanceof LNd998w) {
            LNd998w lNd998w2 = (LNd998w) vVpVRy2;
            List listQLLw0g2 = lNd998w2.qLLw0g();
            for (int i10 = 0; i10 < listQLLw0g2.size(); i10++) {
                Path path2 = ((VVpVRy) listQLLw0g2.get(i10)).getPath();
                path2.transform(lNd998w2.q1ORKN());
                this.eszJ2B0a.addPath(path2);
            }
        } else {
            this.eszJ2B0a.set(vVpVRy2.getPath());
        }
        this.eLbhX59K.op(this.eszJ2B0a, this.aXYSYCVY, op2);
    }

    public final void eszJ2B0a() {
        for (int i10 = 0; i10 < this.ivfTYNl.size(); i10++) {
            this.eLbhX59K.addPath(((VVpVRy) this.ivfTYNl.get(i10)).getPath());
        }
    }

    @Override // f3xyot.VVpVRy
    public Path getPath() {
        this.eLbhX59K.reset();
        if (this.osx7Pl0E.zDWsfFRp()) {
            return this.eLbhX59K;
        }
        int i10 = MY3jR.eszJ2B0a[this.osx7Pl0E.aXYSYCVY().ordinal()];
        if (i10 == 1) {
            eszJ2B0a();
        } else if (i10 == 2) {
            eLbhX59K(Path.Op.UNION);
        } else if (i10 == 3) {
            eLbhX59K(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            eLbhX59K(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            eLbhX59K(Path.Op.XOR);
        }
        return this.eLbhX59K;
    }

    @Override // f3xyot.JQAVH
    public void zDWsfFRp(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) listIterator.previous();
            if (rfq3aa8 instanceof VVpVRy) {
                this.ivfTYNl.add((VVpVRy) rfq3aa8);
                listIterator.remove();
            }
        }
    }
}
