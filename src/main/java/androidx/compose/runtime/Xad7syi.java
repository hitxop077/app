package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Xad7syi implements ejcerpj.MY3jR, Iterable, KMappedMarker {
    public HashMap dNE3s;
    public boolean fdmP9GD;
    public androidx.collection.AliKj1I i2VlO;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;
    public int[] njNibPNp = new int[0];
    public Object[] gmzPK = new Object[0];
    public ArrayList pz7TsV = new ArrayList();

    public final boolean aNB31q() {
        return this.fdmP9GD;
    }

    public final void bzHsCEa(int[] iArr, int i10, Object[] objArr, int i11, ArrayList arrayList, HashMap map, androidx.collection.AliKj1I aliKj1I) {
        this.njNibPNp = iArr;
        this.vo5p9AUA = i10;
        this.gmzPK = objArr;
        this.zYD7SXW6 = i11;
        this.pz7TsV = arrayList;
        this.dNE3s = map;
        this.i2VlO = aliKj1I;
    }

    public final void c1pvtY() {
        this.dNE3s = new HashMap();
    }

    public final int ceTXybVl() {
        return this.vo5p9AUA;
    }

    public final Object[] d3penA() {
        return this.gmzPK;
    }

    public final boolean eImdmIyv() {
        return this.vo5p9AUA > 0 && DuA2vx.jdF33N(this.njNibPNp, 0);
    }

    public final int[] egsKh() {
        return this.njNibPNp;
    }

    public final boolean fIz14cTt(int i10, LNd998w lNd998w) {
        if (this.fdmP9GD) {
            Gyx10a.rtsRj("Writer is active");
        }
        if (!(i10 >= 0 && i10 < this.vo5p9AUA)) {
            Gyx10a.rtsRj("Invalid group index");
        }
        if (yiLiUsMh(lNd998w)) {
            int iCeTXybVl = DuA2vx.ceTXybVl(this.njNibPNp, i10) + i10;
            int iEszJ2B0a = lNd998w.eszJ2B0a();
            if (i10 <= iEszJ2B0a && iEszJ2B0a < iCeTXybVl) {
                return true;
            }
        }
        return false;
    }

    public final androidx.collection.AliKj1I fk0tr() {
        return this.i2VlO;
    }

    public final ArqY6z hOK23P5() {
        if (this.fdmP9GD) {
            Gyx10a.rtsRj("Cannot start a writer when another writer is pending");
        }
        if (!(this.xINpNt2d <= 0)) {
            Gyx10a.rtsRj("Cannot start a writer when a reader is pending");
        }
        this.fdmP9GD = true;
        this.vskcqLTQ++;
        return new ArqY6z(this);
    }

    public boolean isEmpty() {
        return this.vo5p9AUA == 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new Kuh1mAB7(this, 0, this.vo5p9AUA);
    }

    public final ZTkvew3 kOOHmYh(int i10) {
        LNd998w lNd998wWZvYQ;
        HashMap map = this.dNE3s;
        if (map == null || (lNd998wWZvYQ = wZvYQ(i10)) == null) {
            return null;
        }
        return (ZTkvew3) map.get(lNd998wWZvYQ);
    }

    public final void mTWLV(ArqY6z arqY6z, int[] iArr, int i10, Object[] objArr, int i11, ArrayList arrayList, HashMap map, androidx.collection.AliKj1I aliKj1I) {
        if (!(arqY6z.baBvqf() == this && this.fdmP9GD)) {
            CpUzy.eszJ2B0a("Unexpected writer close()");
        }
        this.fdmP9GD = false;
        bzHsCEa(iArr, i10, objArr, i11, arrayList, map, aliKj1I);
    }

    public final int myMyVU() {
        return this.zYD7SXW6;
    }

    public final ArrayList nyeBEo() {
        return this.pz7TsV;
    }

    public final int q1ORKN(LNd998w lNd998w) {
        if (this.fdmP9GD) {
            Gyx10a.rtsRj("Use active SlotWriter to determine anchor location instead");
        }
        if (!lNd998w.aXYSYCVY()) {
            CpUzy.eszJ2B0a("Anchor refers to a group that was removed");
        }
        return lNd998w.eszJ2B0a();
    }

    public final LNd998w qLLw0g(int i10) {
        if (this.fdmP9GD) {
            Gyx10a.rtsRj("use active SlotWriter to create an anchor location instead");
        }
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.vo5p9AUA) {
            z10 = true;
        }
        if (!z10) {
            CpUzy.eszJ2B0a("Parameter index is out of range");
        }
        ArrayList arrayList = this.pz7TsV;
        int iYiLiUsMh = DuA2vx.yiLiUsMh(arrayList, i10, this.vo5p9AUA);
        if (iYiLiUsMh >= 0) {
            return (LNd998w) arrayList.get(iYiLiUsMh);
        }
        LNd998w lNd998w = new LNd998w(i10);
        arrayList.add(-(iYiLiUsMh + 1), lNd998w);
        return lNd998w;
    }

    public final void sMxPLer() {
        this.i2VlO = new androidx.collection.AliKj1I(0, 1, null);
    }

    public final S104V sVizei() {
        if (this.fdmP9GD) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.xINpNt2d++;
        return new S104V(this);
    }

    public final HashMap sgXstV() {
        return this.dNE3s;
    }

    public final LNd998w wZvYQ(int i10) {
        int i11;
        if (this.fdmP9GD) {
            Gyx10a.rtsRj("use active SlotWriter to crate an anchor for location instead");
        }
        if (i10 < 0 || i10 >= (i11 = this.vo5p9AUA)) {
            return null;
        }
        return DuA2vx.z3luKc(this.pz7TsV, i10, i11);
    }

    public final int ydGaB1bU() {
        return this.vskcqLTQ;
    }

    public final boolean yiLiUsMh(LNd998w lNd998w) {
        int iYiLiUsMh;
        return lNd998w.aXYSYCVY() && (iYiLiUsMh = DuA2vx.yiLiUsMh(this.pz7TsV, lNd998w.eszJ2B0a(), this.vo5p9AUA)) >= 0 && Intrinsics.areEqual(this.pz7TsV.get(iYiLiUsMh), lNd998w);
    }

    public final void yxejkub(S104V s104v, HashMap map) {
        if (!(s104v.eImdmIyv() == this && this.xINpNt2d > 0)) {
            Gyx10a.rtsRj("Unexpected reader close()");
        }
        this.xINpNt2d--;
        if (map != null) {
            synchronized (this) {
                try {
                    HashMap map2 = this.dNE3s;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.dNE3s = map;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // ejcerpj.MY3jR
    public Iterable dUI84() {
        return this;
    }
}
