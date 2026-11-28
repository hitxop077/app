package M8;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.paytmbank.ppssdk.util.BankPpsExtensions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class WU4rYI implements B7.RFQ3AA8 {
    public final /* synthetic */ ImageView eszJ2B0a;

    public WU4rYI(ImageView imageView) {
        this.eszJ2B0a = imageView;
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
        ImageView imageView = this.eszJ2B0a;
        if (imageView != null) {
            BankPpsExtensions.INSTANCE.gone(imageView);
        }
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        Drawable drawable = (Drawable) obj;
        ImageView imageView = this.eszJ2B0a;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        ImageView imageView2 = this.eszJ2B0a;
        if (imageView2 != null) {
            BankPpsExtensions.INSTANCE.show(imageView2);
        }
    }
}
