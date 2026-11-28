package M8;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.widget.BankPPSShareView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VaiTyLF implements B7.RFQ3AA8 {
    public final /* synthetic */ BankPPSShareView eszJ2B0a;

    public VaiTyLF(BankPPSShareView bankPPSShareView) {
        this.eszJ2B0a = bankPPSShareView;
    }

    @Override // B7.RFQ3AA8
    public final void onError(Exception exc) {
        TextView textView;
        this.eszJ2B0a.getBinding();
        MHwrO binding = this.eszJ2B0a.getBinding();
        if (binding == null || (textView = binding.sRtu3PUY) == null) {
            return;
        }
        BankPpsExtensions.INSTANCE.gone(textView);
    }

    @Override // B7.RFQ3AA8
    public final void onSuccess(Object obj, B7.LNd998w lNd998w) {
        TextView textView;
        TextView textView2;
        Drawable drawable = (Drawable) obj;
        this.eszJ2B0a.getBinding();
        BankPPSShareView bankPPSShareView = this.eszJ2B0a;
        MHwrO binding = bankPPSShareView.getBinding();
        if (binding != null && (textView2 = binding.sRtu3PUY) != null) {
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
        MHwrO binding2 = bankPPSShareView.getBinding();
        if (binding2 == null || (textView = binding2.sRtu3PUY) == null) {
            return;
        }
        BankPpsExtensions.INSTANCE.show(textView);
    }
}
