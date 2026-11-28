package net.one97.paytm.nativesdk.emi.adapter;

import android.content.Context;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/OnEmiPlanSelectionListener;", "", "onPlanItemSelected", "", "isSubventionFlow", "", "emiDetails", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "selectedPosition", "", "showBottomSheet", "context", "Landroid/content/Context;", "selectedItem", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OnEmiPlanSelectionListener {
    void onPlanItemSelected(boolean isSubventionFlow, EmiDetailsModel emiDetails, int selectedPosition);

    void showBottomSheet(Context context, int selectedItem);
}
