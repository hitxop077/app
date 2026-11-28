package M8;

import android.view.View;
import android.view.ViewGroup;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Uax1Qkb extends SFBaseViewHolder {
    public final View njNibPNp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Uax1Qkb(View v10) {
        super(v10);
        Intrinsics.checkNotNullParameter(v10, "v");
        this.njNibPNp = v10;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public final void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        try {
            this.njNibPNp.setLayoutParams(new ViewGroup.LayoutParams(-1, view != null ? view.getMaxItemsShown() : 0));
        } catch (Exception unused) {
            BankPpsExtensions.INSTANCE.setHeight(this.njNibPNp, view != null ? view.getMaxItemsShown() : 0);
            this.njNibPNp.requestLayout();
        }
    }
}
