package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FgkUs1 implements Iterable, Iterator, KMappedMarker {
    public int fdmP9GD;
    public final int gmzPK;
    public final Xad7syi njNibPNp;
    public final int vo5p9AUA;
    public final GU39Hcg xINpNt2d;
    public final int zYD7SXW6;

    public FgkUs1(Xad7syi xad7syi, int i10, ZTkvew3 zTkvew3) {
        this.njNibPNp = xad7syi;
        int iFk0tr = DuA2vx.fk0tr(xad7syi.egsKh(), i10);
        this.vo5p9AUA = iFk0tr;
        this.gmzPK = zTkvew3.eLbhX59K();
        int iAXYSYCVY = zTkvew3.aXYSYCVY();
        if (iAXYSYCVY <= 0) {
            int i11 = i10 + 1;
            iAXYSYCVY = (i11 < xad7syi.ceTXybVl() ? DuA2vx.fk0tr(xad7syi.egsKh(), i11) : xad7syi.myMyVU()) - iFk0tr;
        }
        this.zYD7SXW6 = iAXYSYCVY;
        GU39Hcg gU39Hcg = new GU39Hcg();
        ArrayList arrayListZDWsfFRp = zTkvew3.zDWsfFRp();
        if (arrayListZDWsfFRp != null) {
            int size = arrayListZDWsfFRp.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = arrayListZDWsfFRp.get(i12);
                if (obj instanceof ZTkvew3) {
                    ZTkvew3 zTkvew4 = (ZTkvew3) obj;
                    gU39Hcg.ivfTYNl(zTkvew4.eLbhX59K(), zTkvew4.aXYSYCVY());
                }
            }
        }
        this.xINpNt2d = gU39Hcg;
        this.fdmP9GD = gU39Hcg.eLbhX59K(this.gmzPK);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.fdmP9GD < this.zYD7SXW6;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.zYD7SXW6;
        int i11 = this.fdmP9GD;
        Object obj = (i11 < 0 || i11 >= i10) ? null : this.njNibPNp.d3penA()[this.vo5p9AUA + this.fdmP9GD];
        this.fdmP9GD = this.xINpNt2d.eLbhX59K(this.fdmP9GD + 1);
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this;
    }
}
