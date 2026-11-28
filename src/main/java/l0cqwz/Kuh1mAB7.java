package l0cqwz;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Kuh1mAB7 {
    public FtRxP0tp aXYSYCVY;
    public final int dUI84;
    public final nuw20tz.B7egvu.GU39Hcg eLbhX59K;
    public final int eszJ2B0a;
    public final Rect ivfTYNl;
    public final Matrix oZ7qYn;
    public final int osx7Pl0E;
    public final kh5243.N1vNRFSd q1ORKN;
    public final VX4rr rjljd6i;
    public final nuw20tz.B7egvu.GU39Hcg zDWsfFRp;
    public final String zPJpxWz;
    public int uTIfLNK0 = -1;
    public final List qLLw0g = new ArrayList();

    public Kuh1mAB7(androidx.camera.core.impl.Q5YIo q5YIo, FtRxP0tp ftRxP0tp, VX4rr vX4rr, kh5243.N1vNRFSd n1vNRFSd, int i10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = ftRxP0tp;
        this.eLbhX59K = ftRxP0tp.uTIfLNK0();
        this.zDWsfFRp = ftRxP0tp.yxejkub();
        this.dUI84 = ftRxP0tp.qLLw0g();
        this.osx7Pl0E = ftRxP0tp.uYRSwDm();
        this.ivfTYNl = ftRxP0tp.rjljd6i();
        this.oZ7qYn = ftRxP0tp.mTWLV();
        this.rjljd6i = vX4rr;
        this.zPJpxWz = String.valueOf(q5YIo.hashCode());
        List listEszJ2B0a = q5YIo.eszJ2B0a();
        Objects.requireNonNull(listEszJ2B0a);
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            this.qLLw0g.add(Integer.valueOf(((androidx.camera.core.impl.IJQvNt) it2.next()).getId()));
        }
        this.q1ORKN = n1vNRFSd;
    }

    public Rect aXYSYCVY() {
        return this.ivfTYNl;
    }

    public nuw20tz.B7egvu.GU39Hcg dUI84() {
        return this.zDWsfFRp;
    }

    public int eLbhX59K() {
        return this.dUI84;
    }

    public kh5243.N1vNRFSd eszJ2B0a() {
        return this.q1ORKN;
    }

    public int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public void jAM6dcNA(nuw20tz.B7egvu.HicDZW hicDZW) {
        this.rjljd6i.oZ7qYn(hicDZW);
    }

    public void mTWLV() {
        this.rjljd6i.aXYSYCVY();
    }

    public void n84TFkA9(nuw20tz.TPlO3 tPlO3) {
        this.rjljd6i.dUI84(tPlO3);
    }

    public Matrix oZ7qYn() {
        return this.oZ7qYn;
    }

    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public void oyaOvpOs(Bitmap bitmap) {
        this.rjljd6i.eLbhX59K(bitmap);
    }

    public boolean q1ORKN() {
        return this.rjljd6i.isAborted();
    }

    public FtRxP0tp qLLw0g() {
        return this.aXYSYCVY;
    }

    public void rJCQt16(androidx.camera.core.LNd998w lNd998w) {
        this.rjljd6i.ivfTYNl(lNd998w);
    }

    public List rjljd6i() {
        return this.qLLw0g;
    }

    public void rtsRj() {
        if (this.uTIfLNK0 != -1) {
            yxejkub(100);
        }
        this.rjljd6i.osx7Pl0E();
    }

    public boolean uTIfLNK0() {
        return zDWsfFRp() == null && dUI84() == null;
    }

    public void uYRSwDm(nuw20tz.TPlO3 tPlO3) {
        this.rjljd6i.zDWsfFRp(tPlO3);
    }

    public void yxejkub(int i10) {
        if (this.uTIfLNK0 != i10) {
            this.uTIfLNK0 = i10;
            this.rjljd6i.eszJ2B0a(i10);
        }
    }

    public nuw20tz.B7egvu.GU39Hcg zDWsfFRp() {
        return this.eLbhX59K;
    }

    public String zPJpxWz() {
        return this.zPJpxWz;
    }
}
