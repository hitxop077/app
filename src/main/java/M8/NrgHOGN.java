package M8;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.paytmbank.ppssdk.util.BankPpsExtensions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class NrgHOGN implements B7.RFQ3AA8 {
    public final /* synthetic */ NkLCk eszJ2B0a;

    public NrgHOGN(NkLCk nkLCk) {
        this.eszJ2B0a = nkLCk;
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
        LinearLayout linearLayout;
        FL9zl3 fL9zl3 = this.eszJ2B0a.gmzPK;
        if (fL9zl3 == null || (linearLayout = fL9zl3.fdmP9GD) == null) {
            return;
        }
        BankPpsExtensions.INSTANCE.gone(linearLayout);
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        LinearLayout linearLayout;
        ImageView imageView;
        Drawable drawable = (Drawable) obj;
        FL9zl3 fL9zl3 = this.eszJ2B0a.gmzPK;
        if (fL9zl3 != null && (imageView = fL9zl3.xINpNt2d) != null) {
            imageView.setImageDrawable(drawable);
        }
        FL9zl3 fL9zl4 = this.eszJ2B0a.gmzPK;
        if (fL9zl4 != null && (linearLayout = fL9zl4.fdmP9GD) != null) {
            BankPpsExtensions.INSTANCE.show(linearLayout);
        }
        this.eszJ2B0a.nyeBEo();
    }
}
