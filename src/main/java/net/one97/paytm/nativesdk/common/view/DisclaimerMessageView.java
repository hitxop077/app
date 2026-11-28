package net.one97.paytm.nativesdk.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Utils.AnimationUtils;
import net.one97.paytm.nativesdk.databinding.DisclaimerMessageViewBinding;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/DisclaimerMessageView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lnet/one97/paytm/nativesdk/databinding/DisclaimerMessageViewBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/DisclaimerMessageViewBinding;", SFConstants.VIEW, "Landroid/view/View;", "getView", "()Landroid/view/View;", "setDisclaimerText", "", "message", "", "showDisclaimer", "hideDisclaimer", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DisclaimerMessageView extends RelativeLayout {
    public static final int $stable = 8;
    private final DisclaimerMessageViewBinding binding;
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisclaimerMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        DisclaimerMessageViewBinding disclaimerMessageViewBindingInflate = DisclaimerMessageViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(disclaimerMessageViewBindingInflate, "inflate(...)");
        this.binding = disclaimerMessageViewBindingInflate;
        View root = disclaimerMessageViewBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.view = root;
    }

    public final DisclaimerMessageViewBinding getBinding() {
        return this.binding;
    }

    public final View getView() {
        return this.view;
    }

    public final void hideDisclaimer() {
        AnimationUtils.slideUp(this.view);
    }

    public final void setDisclaimerText(String message) {
        this.binding.tvDisclaimerMessage.setText(message);
    }

    public final void showDisclaimer() {
        this.view.setVisibility(0);
    }
}
