package kvnq9ju;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends LNd998w {
    public RFQ3AA8(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // kvnq9ju.LNd998w
    public void eLbhX59K(int i10, int i11, int i12, Rect rect, Rect rect2) {
        Gravity.apply(i10, i11, i12, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        oZ7qYn();
        outline.setRoundRect(this.oZ7qYn, aXYSYCVY());
    }
}
