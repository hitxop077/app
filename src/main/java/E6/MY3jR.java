package E6;

import android.graphics.Matrix;
import android.util.Size;
import androidx.camera.core.LNd998w;
import bi7w9jc.RFQ3AA8;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final bi7w9jc.AAnYcst eszJ2B0a;

    public MY3jR(bi7w9jc.AAnYcst imageProxyTransformFactory) {
        Intrinsics.checkNotNullParameter(imageProxyTransformFactory, "imageProxyTransformFactory");
        this.eszJ2B0a = imageProxyTransformFactory;
    }

    public final AAnYcst.MY3jR eszJ2B0a(LNd998w imageProxy, Matrix matrix) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        if (matrix == null) {
            return null;
        }
        Matrix matrix2 = new Matrix();
        RFQ3AA8 rfq3aa8AXYSYCVY = this.eszJ2B0a.aXYSYCVY(imageProxy);
        Intrinsics.checkNotNullExpressionValue(rfq3aa8AXYSYCVY, "getOutputTransform(...)");
        new bi7w9jc.MY3jR(rfq3aa8AXYSYCVY, new RFQ3AA8(matrix, new Size(imageProxy.rJZoEBN().width(), imageProxy.rJZoEBN().height()))).eszJ2B0a(matrix2);
        return new AAnYcst.MY3jR(imageProxy, matrix2);
    }
}
