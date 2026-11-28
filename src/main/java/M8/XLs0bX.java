package M8;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XLs0bX implements B7.RFQ3AA8 {
    public final /* synthetic */ Drawable aXYSYCVY;
    public final /* synthetic */ B7.RFQ3AA8 eLbhX59K;
    public final /* synthetic */ ImageView eszJ2B0a;

    public XLs0bX(ImageView imageView, Drawable drawable, B7.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = imageView;
        this.aXYSYCVY = drawable;
        this.eLbhX59K = rfq3aa8;
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
        if (exc != null) {
            exc.getLocalizedMessage();
        }
        this.eszJ2B0a.setImageDrawable(this.aXYSYCVY);
        B7.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.onSuccess(this.aXYSYCVY, null);
        }
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        Drawable drawable = (Drawable) obj;
        this.eszJ2B0a.setImageDrawable(drawable);
        B7.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.onSuccess(drawable, lNd998w);
        }
    }
}
