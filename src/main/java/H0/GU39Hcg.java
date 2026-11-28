package H0;

import android.graphics.Point;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_barcode.ARNUWjfH;
import com.google.android.gms.internal.mlkit_vision_barcode.AYbzSm;
import com.google.android.gms.internal.mlkit_vision_barcode.CpZ3BeBD;
import com.google.android.gms.internal.mlkit_vision_barcode.Lz95qjo;
import com.google.android.gms.internal.mlkit_vision_barcode.Mjg9EEu;
import com.google.android.gms.internal.mlkit_vision_barcode.SBUCIPYw;
import com.google.android.gms.internal.mlkit_vision_barcode.SDBZv;
import com.google.android.gms.internal.mlkit_vision_barcode.Vq9PQRN;
import com.google.android.gms.internal.mlkit_vision_barcode.W1m5t;
import com.google.android.gms.internal.mlkit_vision_barcode.WEiZIW;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends J0.N1vNRFSd implements D0.MY3jR {
    public static final D0.AAnYcst ca3iT = new D0.AAnYcst.MY3jR().eszJ2B0a();
    public final Vq9PQRN dNE3s;
    public int i2VlO;
    public final D0.AAnYcst pz7TsV;
    public final boolean vskcqLTQ;
    public boolean zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(D0.AAnYcst aAnYcst, Bv3FS bv3FS, Executor executor, AYbzSm aYbzSm, B0.HicDZW hicDZW) {
        Vq9PQRN vq9PQRNZDWsfFRp;
        super(bv3FS, executor);
        D0.LNd998w lNd998wAXYSYCVY = aAnYcst.aXYSYCVY();
        if (lNd998wAXYSYCVY == null) {
            vq9PQRNZDWsfFRp = null;
        } else {
            vq9PQRNZDWsfFRp = Vq9PQRN.zDWsfFRp(hicDZW.aXYSYCVY(), hicDZW.aXYSYCVY().getPackageName());
            vq9PQRNZDWsfFRp.yxejkub(new N1vNRFSd(lNd998wAXYSYCVY), WEiZIW.eszJ2B0a());
            if (lNd998wAXYSYCVY.eszJ2B0a() >= 1.0f) {
                vq9PQRNZDWsfFRp.qLLw0g(lNd998wAXYSYCVY.eszJ2B0a());
            }
            vq9PQRNZDWsfFRp.uTIfLNK0();
        }
        this.pz7TsV = aAnYcst;
        boolean zOsx7Pl0E = AAnYcst.osx7Pl0E();
        this.vskcqLTQ = zOsx7Pl0E;
        CpZ3BeBD cpZ3BeBD = new CpZ3BeBD();
        cpZ3BeBD.rjljd6i(AAnYcst.eLbhX59K(aAnYcst));
        Lz95qjo lz95qjoZPJpxWz = cpZ3BeBD.zPJpxWz();
        W1m5t w1m5t = new W1m5t();
        w1m5t.ivfTYNl(zOsx7Pl0E ? ARNUWjfH.TYPE_THICK : ARNUWjfH.TYPE_THIN);
        w1m5t.dUI84(lz95qjoZPJpxWz);
        aYbzSm.zDWsfFRp(SDBZv.osx7Pl0E(w1m5t, 1), SBUCIPYw.ON_DEVICE_BARCODE_CREATE);
        this.dNE3s = vq9PQRNZDWsfFRp;
    }

    @Override // D0.MY3jR
    public final Task bzHsCEa(I0.MY3jR mY3jR) {
        return qLLw0g(super.dUI84(mY3jR), mY3jR.uTIfLNK0(), mY3jR.rjljd6i());
    }

    @Override // J0.N1vNRFSd, java.io.Closeable, java.lang.AutoCloseable, D0.MY3jR
    public final synchronized void close() {
        try {
            Vq9PQRN vq9PQRN = this.dNE3s;
            if (vq9PQRN != null) {
                vq9PQRN.uYRSwDm(this.zigsCJW);
                this.dNE3s.zPJpxWz();
            }
            super.close();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.common.api.XbU7b
    public final Feature[] eszJ2B0a() {
        return this.vskcqLTQ ? B0.Bv3FS.eszJ2B0a : new Feature[]{B0.Bv3FS.aXYSYCVY};
    }

    public final Task qLLw0g(Task task, final int i10, final int i11) {
        return task.rtsRj(new a4dh7ol.GU39Hcg() { // from class: H0.XbU7b
            @Override // a4dh7ol.GU39Hcg
            public final Task eszJ2B0a(Object obj) {
                return this.eszJ2B0a.zPJpxWz(i10, i11, (List) obj);
            }
        });
    }

    public final /* synthetic */ Task zPJpxWz(int i10, int i11, List list) {
        if (this.dNE3s == null) {
            return a4dh7ol.Lx1jI.osx7Pl0E(list);
        }
        this.i2VlO++;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            F0.MY3jR mY3jR = (F0.MY3jR) it2.next();
            if (mY3jR.aXYSYCVY() == -1) {
                arrayList2.add(mY3jR);
            } else {
                arrayList.add(mY3jR);
            }
        }
        if (arrayList.isEmpty()) {
            int size = arrayList2.size();
            for (int i12 = 0; i12 < size; i12++) {
                Point[] pointArrEszJ2B0a = ((F0.MY3jR) arrayList2.get(i12)).eszJ2B0a();
                if (pointArrEszJ2B0a != null) {
                    this.dNE3s.rjljd6i(this.i2VlO, Mjg9EEu.dUI84(Arrays.asList(pointArrEszJ2B0a), i10, i11, 0.0f));
                }
            }
        } else {
            this.zigsCJW = true;
        }
        if (true != this.pz7TsV.zDWsfFRp()) {
            list = arrayList;
        }
        return a4dh7ol.Lx1jI.osx7Pl0E(list);
    }
}
