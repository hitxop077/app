package bdf11f7;

import android.graphics.Path;
import f3xyot.O5Z56VT6;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VVpVRy extends MY3jR {
    public Path q1ORKN;
    public Path qLLw0g;
    public final gvghbx0k.U080F rjljd6i;
    public List uTIfLNK0;
    public final Path zPJpxWz;

    public VVpVRy(List list) {
        super(list);
        this.rjljd6i = new gvghbx0k.U080F();
        this.zPJpxWz = new Path();
    }

    public void jAM6dcNA(List list) {
        this.uTIfLNK0 = list;
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public Path rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        gvghbx0k.U080F u080f = (gvghbx0k.U080F) mY3jR.aXYSYCVY;
        gvghbx0k.U080F u080f2 = (gvghbx0k.U080F) mY3jR.eLbhX59K;
        this.rjljd6i.eLbhX59K(u080f, u080f2 == null ? u080f : u080f2, f10);
        gvghbx0k.U080F u080fOZ7qYn = this.rjljd6i;
        List list = this.uTIfLNK0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                u080fOZ7qYn = ((O5Z56VT6) this.uTIfLNK0.get(size)).oZ7qYn(u080fOZ7qYn);
            }
        }
        j05nfv3.Lx1jI.oZ7qYn(u080fOZ7qYn, this.zPJpxWz);
        if (this.ivfTYNl == null) {
            return this.zPJpxWz;
        }
        if (this.qLLw0g == null) {
            this.qLLw0g = new Path();
            this.q1ORKN = new Path();
        }
        j05nfv3.Lx1jI.oZ7qYn(u080f, this.qLLw0g);
        if (u080f2 != null) {
            j05nfv3.Lx1jI.oZ7qYn(u080f2, this.q1ORKN);
        }
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        float f11 = mY3jR.dUI84;
        float fFloatValue = mY3jR.oZ7qYn.floatValue();
        Path path = this.qLLw0g;
        return (Path) rfq3aa8.aXYSYCVY(f11, fFloatValue, path, u080f2 == null ? path : this.q1ORKN, f10, ivfTYNl(), osx7Pl0E());
    }
}
