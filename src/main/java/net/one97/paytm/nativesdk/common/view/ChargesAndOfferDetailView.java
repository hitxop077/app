package net.one97.paytm.nativesdk.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferDetailViewModel;
import net.one97.storefront.client.internal.SFContainerImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewModel", "Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferDetailViewModel;", "initialize", "", "listener", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "chargesAndOfferBottomListener", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;", SFContainerImpl.REFRESH_TAG, "clear", "checkValidatePromoText", "", "isPromoCheckNeeded", "ChargesAndOfferDataListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChargesAndOfferDetailView extends FrameLayout {
    public static final int $stable = 8;
    private ChargesAndOfferDetailViewModel viewModel;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH&J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H&J\b\u0010\u0017\u001a\u00020\u0010H&J\b\u0010\u0018\u001a\u00020\u0010H&J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "", "getContext", "Landroid/content/Context;", "getPayMethod", "", "getPaymentIntent", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", "getPaymentOption", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "isSelected", "", "isDisable", "enableDisableProceedButton", "", "isEnable", "setTotalDiscount", "totalDiscount", "", "setConvenienceFee", "convenienceFee", "onChargesAndOfferFetched", "onOfferNotApplicable", "showOfferAnimation", "isShow", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ChargesAndOfferDataListener {
        void enableDisableProceedButton(boolean isEnable);

        Context getContext();

        String getPayMethod();

        ArrayList<PaymentIntent> getPaymentIntent();

        ApplyPromoRequest.PaymentOption getPaymentOption();

        boolean isDisable();

        boolean isSelected();

        void onChargesAndOfferFetched();

        void onOfferNotApplicable();

        void setConvenienceFee(double convenienceFee);

        void setTotalDiscount(double totalDiscount);

        void showOfferAnimation(boolean isShow);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargesAndOfferDetailView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialize$lambda$0(ChargesAndOfferDetailView chargesAndOfferDetailView, ChargesAndOfferDetailViewModel vm2) {
        Intrinsics.checkNotNullParameter(vm2, "vm");
        chargesAndOfferDetailView.viewModel = vm2;
        return Unit.INSTANCE;
    }

    public final boolean checkValidatePromoText(boolean isPromoCheckNeeded) {
        ChargesAndOfferDetailViewModel chargesAndOfferDetailViewModel = this.viewModel;
        if (chargesAndOfferDetailViewModel != null) {
            return chargesAndOfferDetailViewModel.checkValidatePromoText(isPromoCheckNeeded);
        }
        return false;
    }

    public final void clear() {
        ChargesAndOfferDetailViewModel chargesAndOfferDetailViewModel = this.viewModel;
        if (chargesAndOfferDetailViewModel != null) {
            chargesAndOfferDetailViewModel.reset();
        }
    }

    public final void initialize(ChargesAndOfferDataListener listener, ChargesAndOfferBottomListener chargesAndOfferBottomListener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addView(ChargesAndOfferDetailComposeView.create(context, listener, chargesAndOfferBottomListener, new Function1() { // from class: net.one97.paytm.nativesdk.common.view.QChIE25g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChargesAndOfferDetailView.initialize$lambda$0(this.njNibPNp, (ChargesAndOfferDetailViewModel) obj);
            }
        }));
    }

    public final void refresh() {
        ChargesAndOfferDetailViewModel chargesAndOfferDetailViewModel = this.viewModel;
        if (chargesAndOfferDetailViewModel != null) {
            chargesAndOfferDetailViewModel.initialize();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargesAndOfferDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ChargesAndOfferDetailView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargesAndOfferDetailView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
