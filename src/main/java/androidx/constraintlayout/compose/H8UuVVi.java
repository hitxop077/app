package androidx.constraintlayout.compose;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi extends vdb0zgj.N1vNRFSd {
    public final fxz8mb.LNd998w dUI84;
    public long oZ7qYn;
    public final Set q1ORKN;
    public boolean qLLw0g;
    public fxz8mb.AXWzg4r rjljd6i;
    public final List zPJpxWz;

    public H8UuVVi(fxz8mb.LNd998w density) {
        Intrinsics.checkNotNullParameter(density, "density");
        this.dUI84 = density;
        this.oZ7qYn = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null);
        this.zPJpxWz = new ArrayList();
        this.qLLw0g = true;
        this.q1ORKN = new LinkedHashSet();
    }

    public final boolean jAM6dcNA(nxhfvpq.N1vNRFSd constraintWidget) {
        Intrinsics.checkNotNullParameter(constraintWidget, "constraintWidget");
        if (this.qLLw0g) {
            this.q1ORKN.clear();
            Iterator it2 = this.zPJpxWz.iterator();
            while (it2.hasNext()) {
                vdb0zgj.LNd998w lNd998w = (vdb0zgj.LNd998w) this.eszJ2B0a.get(it2.next());
                nxhfvpq.N1vNRFSd n1vNRFSdEszJ2B0a = lNd998w == null ? null : lNd998w.eszJ2B0a();
                if (n1vNRFSdEszJ2B0a != null) {
                    this.q1ORKN.add(n1vNRFSdEszJ2B0a);
                }
            }
            this.qLLw0g = false;
        }
        return this.q1ORKN.contains(constraintWidget);
    }

    public final fxz8mb.AXWzg4r mTWLV() {
        fxz8mb.AXWzg4r aXWzg4r = this.rjljd6i;
        if (aXWzg4r != null) {
            return aXWzg4r;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutDirection");
        throw null;
    }

    public final void oyaOvpOs(long j10) {
        this.oZ7qYn = j10;
    }

    public final long rJCQt16() {
        return this.oZ7qYn;
    }

    public final void rtsRj(fxz8mb.AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNullParameter(aXWzg4r, "<set-?>");
        this.rjljd6i = aXWzg4r;
    }

    @Override // vdb0zgj.N1vNRFSd
    public int zDWsfFRp(Object obj) {
        return obj instanceof fxz8mb.GU39Hcg ? this.dUI84.e0iijGfH(((fxz8mb.GU39Hcg) obj).rJCQt16()) : super.zDWsfFRp(obj);
    }

    @Override // vdb0zgj.N1vNRFSd
    public void zPJpxWz() {
        nxhfvpq.N1vNRFSd n1vNRFSdEszJ2B0a;
        HashMap mReferences = this.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(mReferences, "mReferences");
        Iterator it2 = mReferences.entrySet().iterator();
        while (it2.hasNext()) {
            vdb0zgj.LNd998w lNd998w = (vdb0zgj.LNd998w) ((Map.Entry) it2.next()).getValue();
            if (lNd998w != null && (n1vNRFSdEszJ2B0a = lNd998w.eszJ2B0a()) != null) {
                n1vNRFSdEszJ2B0a.cNOKsX();
            }
        }
        this.eszJ2B0a.clear();
        HashMap mReferences2 = this.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(mReferences2, "mReferences");
        mReferences2.put(vdb0zgj.N1vNRFSd.osx7Pl0E, this.zDWsfFRp);
        this.zPJpxWz.clear();
        this.qLLw0g = true;
        super.zPJpxWz();
    }
}
