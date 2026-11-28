package qj7xas;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.QChIE25g;
import gvghbx0k.Gyx10a;
import hkpzcs0s.JQAVH;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 extends AAnYcst {
    public final RFQ3AA8 fk0tr;
    public final f3xyot.LNd998w gA0EO;

    public W7Cnq5(QChIE25g qChIE25g, N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW) {
        super(qChIE25g, n1vNRFSd);
        this.fk0tr = rfq3aa8;
        f3xyot.LNd998w lNd998w = new f3xyot.LNd998w(qChIE25g, this, new Gyx10a("__container", n1vNRFSd.yxejkub(), false), hicDZW);
        this.gA0EO = lNd998w;
        List list = Collections.EMPTY_LIST;
        lNd998w.dUI84(list, list);
    }

    @Override // qj7xas.AAnYcst, f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        super.aXYSYCVY(rectF, matrix, z10);
        this.gA0EO.aXYSYCVY(rectF, this.yxejkub, z10);
    }

    @Override // qj7xas.AAnYcst
    public JQAVH eImdmIyv() {
        JQAVH jqavhEImdmIyv = super.eImdmIyv();
        return jqavhEImdmIyv != null ? jqavhEImdmIyv : this.fk0tr.eImdmIyv();
    }

    @Override // qj7xas.AAnYcst
    public void egsKh(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        this.gA0EO.eLbhX59K(n1vNRFSd, i10, list, n1vNRFSd2);
    }

    @Override // qj7xas.AAnYcst
    public void oyaOvpOs(Canvas canvas, Matrix matrix, int i10) {
        this.gA0EO.ivfTYNl(canvas, matrix, i10);
    }

    @Override // qj7xas.AAnYcst
    public gvghbx0k.MY3jR sMxPLer() {
        gvghbx0k.MY3jR mY3jRSMxPLer = super.sMxPLer();
        return mY3jRSMxPLer != null ? mY3jRSMxPLer : this.fk0tr.sMxPLer();
    }
}
