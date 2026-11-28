package bi7w9jc;

import android.graphics.Matrix;
import irvr1b.RkdvoZ;
import nuw20tz.BcXKTU;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final Matrix eszJ2B0a;

    public MY3jR(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (!RkdvoZ.zPJpxWz(rfq3aa8.aXYSYCVY(), rfq3aa9.aXYSYCVY())) {
            BcXKTU.q1ORKN("CoordinateTransform", String.format("The source viewport (%s) does not match the target viewport (%s). Please make sure they are associated with the same Viewport.", rfq3aa8.aXYSYCVY(), rfq3aa9.aXYSYCVY()));
        }
        Matrix matrix = new Matrix();
        this.eszJ2B0a = matrix;
        HicDZW.zPJpxWz(rfq3aa8.eszJ2B0a().invert(matrix), "The source transform cannot be inverted");
        matrix.postConcat(rfq3aa9.eszJ2B0a());
    }

    public void eszJ2B0a(Matrix matrix) {
        matrix.set(this.eszJ2B0a);
    }
}
