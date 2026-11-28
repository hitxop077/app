package dkax3h0;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b extends Property {
    public final Matrix eszJ2B0a;

    public XbU7b() {
        super(Matrix.class, "imageMatrixProperty");
        this.eszJ2B0a = new Matrix();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Matrix get(ImageView imageView) {
        this.eszJ2B0a.set(imageView.getImageMatrix());
        return this.eszJ2B0a;
    }
}
