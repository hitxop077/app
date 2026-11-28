package net.one97.paytm.nativesdk.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener;
import net.one97.paytm.nativesdk.databinding.ChargesAndOfferBottomViewBinding;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0019H\u0016J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0002J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0019H\u0016J\b\u0010%\u001a\u00020\u0017H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/FeesAndDiscountBottomView;", "Landroid/widget/FrameLayout;", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/ChargesAndOfferBottomViewBinding;", "isConvenienceFeeEnable", "", "value", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "openInfoBottomSheet", "", "showPlatformFeeLabel", "", "showPlatformFee", "showConvinienceFeeLabel", "showConvinienceFee", "showDiscountLabel", "showDiscount", "removeAll", "loaderVisibility", "visibility", "hasVisibleFeeContent", "loaderMsg", "msg", "showAdditionalFeeMightApplied", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeesAndDiscountBottomView extends FrameLayout implements ChargesAndOfferBottomListener {
    public static final int $stable = 8;
    private FragmentManager fragmentManager;
    private boolean isConvenienceFeeEnable;
    private ChargesAndOfferBottomViewBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeesAndDiscountBottomView(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    private final boolean hasVisibleFeeContent() {
        return this.viewBinding.tvConvenienceFee.getVisibility() == 0 || this.viewBinding.tvPlatformFee.getVisibility() == 0 || this.viewBinding.tvDiscount.getVisibility() == 0 || this.viewBinding.tvFeeMightAppliedText.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openInfoBottomSheet() {
        String string = this.viewBinding.tvConvenienceFee.getText().toString();
        String string2 = this.viewBinding.tvPlatformFee.getText().toString();
        if (getContext() instanceof AppCompatActivity) {
            VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            verticalFeeUtility.showChargesInfoDetailBottomSheet(context, this.isConvenienceFeeEnable, string, string2);
            return;
        }
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null) {
            VerticalFeeUtility.INSTANCE.showChargesInfoDetailBottomSheet(fragmentManager, this.isConvenienceFeeEnable, string, string2);
        }
    }

    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void loaderMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.viewBinding.tvLoader.setText(msg);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void loaderVisibility(boolean visibility) {
        if (visibility) {
            this.viewBinding.llLoader.setVisibility(0);
            this.viewBinding.cfAndDiscountRootView.setVisibility(0);
            ViewKeyboardUtils.startAnimation(this.viewBinding.lavLoaderFees);
        } else {
            this.viewBinding.llLoader.setVisibility(8);
            this.viewBinding.cfAndDiscountRootView.setVisibility(hasVisibleFeeContent() ? 0 : 8);
            ViewKeyboardUtils.stopAnimation(this.viewBinding.lavLoaderFees);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void removeAll() {
        this.isConvenienceFeeEnable = false;
        this.viewBinding.cfAndDiscountRootView.setVisibility(8);
        this.viewBinding.tvDiscountText.setVisibility(8);
        this.viewBinding.tvDiscount.setVisibility(8);
        this.viewBinding.tvConvenienceFeeText.setVisibility(8);
        this.viewBinding.tvConvenienceFee.setVisibility(8);
        this.viewBinding.tvPlatformFeeText.setVisibility(8);
        this.viewBinding.tvPlatformFee.setVisibility(8);
        this.viewBinding.ivFeeMightAppliedInfo.setVisibility(8);
        this.viewBinding.tvFeeMightAppliedText.setVisibility(8);
        LogUtility.d("SavedCardSelected", "RemoveAll");
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void showAdditionalFeeMightApplied() {
        this.viewBinding.ivFeeMightAppliedInfo.setVisibility(0);
        this.viewBinding.tvFeeMightAppliedText.setVisibility(0);
        this.viewBinding.cfAndDiscountRootView.setVisibility(0);
        if (VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable()) {
            BreakLineTextView breakLineTextView = this.viewBinding.tvFeeMightAppliedText;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context activity = ViewKeyboardUtils.getActivity(context);
            breakLineTextView.setText(activity != null ? activity.getString(R.string.pg_fees_will_be_applied) : null);
            return;
        }
        BreakLineTextView breakLineTextView2 = this.viewBinding.tvFeeMightAppliedText;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Context activity2 = ViewKeyboardUtils.getActivity(context2);
        breakLineTextView2.setText(activity2 != null ? activity2.getString(R.string.pg_additional_fee_might_be_applied) : null);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void showConvinienceFee(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.isConvenienceFeeEnable = true;
        RoboTextView roboTextView = this.viewBinding.tvConvenienceFee;
        Context context = getContext();
        roboTextView.setText(context != null ? context.getString(R.string.pg_nativesdk_amount, value) : null);
        this.viewBinding.tvConvenienceFee.setVisibility(0);
        this.viewBinding.cfAndDiscountRootView.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void showConvinienceFeeLabel(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.viewBinding.tvConvenienceFeeText.setText(value);
        this.viewBinding.tvConvenienceFeeText.setVisibility(0);
        this.viewBinding.cfAndDiscountRootView.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void showDiscount(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.viewBinding.tvDiscount.setText(value);
        this.viewBinding.tvDiscount.setVisibility(0);
        this.viewBinding.cfAndDiscountRootView.setVisibility(0);
        LogUtility.d("SavedCardSelected", "ShowDiscount");
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void showDiscountLabel(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.viewBinding.tvDiscountText.setText(value);
        this.viewBinding.tvDiscountText.setVisibility(0);
        this.viewBinding.cfAndDiscountRootView.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void showPlatformFee(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        RoboTextView roboTextView = this.viewBinding.tvPlatformFee;
        Context context = getContext();
        roboTextView.setText(context != null ? context.getString(R.string.pg_nativesdk_amount, value) : null);
        this.viewBinding.tvPlatformFee.setVisibility(0);
        this.viewBinding.cfAndDiscountRootView.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener
    public void showPlatformFeeLabel(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.viewBinding.tvPlatformFeeText.setText(value);
        this.viewBinding.tvPlatformFeeText.setVisibility(0);
        this.viewBinding.cfAndDiscountRootView.setVisibility(0);
    }

    public /* synthetic */ FeesAndDiscountBottomView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeesAndDiscountBottomView(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.viewBinding = (ChargesAndOfferBottomViewBinding) androidx.databinding.W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.charges_and_offer_bottom_view, this, true);
        OnDelayClickListener onDelayClickListener = new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView$clickListener$1
            {
                super(0L, 1, null);
            }

            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View v10) {
                this.this$0.openInfoBottomSheet();
            }
        };
        this.viewBinding.ivConvenienceFeeInfo.setOnClickListener(onDelayClickListener);
        this.viewBinding.ivPlatformFeeInfo.setOnClickListener(onDelayClickListener);
        this.viewBinding.ivFeeMightAppliedInfo.setOnClickListener(onDelayClickListener);
    }
}
