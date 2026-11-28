package net.one97.paytm.nativesdk.bank_mandate.listeners;

import android.view.View;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/bank_mandate/listeners/MandateViewActionListener;", "Lnet/one97/paytm/nativesdk/common/listeners/BaseViewActions;", "clearAllSelection", "", "selectedView", "setAmount", "amount", "", "updateCheckBalanceLayout", "scrollTo", SFConstants.VIEW, "Landroid/view/View;", "onCloseClick", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MandateViewActionListener extends BaseViewActions {
    void clearAllSelection();

    void onCloseClick();

    void scrollTo(View view);

    void selectedView();

    void setAmount(String amount);

    void updateCheckBalanceLayout();
}
