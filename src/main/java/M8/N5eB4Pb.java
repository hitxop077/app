package M8;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N5eB4Pb implements B7.RFQ3AA8 {
    public final /* synthetic */ VxC6IxVA eszJ2B0a;

    public N5eB4Pb(VxC6IxVA vxC6IxVA) {
        this.eszJ2B0a = vxC6IxVA;
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
        LinearLayout linearLayout;
        AEY8zQq aEY8zQq = this.eszJ2B0a.vo5p9AUA;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        FL9zl3 fL9zl3 = aEY8zQq.zYD7SXW6;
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
        AEY8zQq aEY8zQq = this.eszJ2B0a.vo5p9AUA;
        AEY8zQq aEY8zQq2 = null;
        if (aEY8zQq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aEY8zQq = null;
        }
        FL9zl3 fL9zl3 = aEY8zQq.zYD7SXW6;
        if (fL9zl3 != null && (imageView = fL9zl3.xINpNt2d) != null) {
            imageView.setImageDrawable(drawable);
        }
        AEY8zQq aEY8zQq3 = this.eszJ2B0a.vo5p9AUA;
        if (aEY8zQq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aEY8zQq2 = aEY8zQq3;
        }
        FL9zl3 fL9zl4 = aEY8zQq2.zYD7SXW6;
        if (fL9zl4 != null && (linearLayout = fL9zl4.fdmP9GD) != null) {
            BankPpsExtensions.INSTANCE.show(linearLayout);
        }
        this.eszJ2B0a.d();
    }
}
