package net.one97.paytm.nativesdk.orflow.customviews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.databinding.LayoutOrFeeAndOfferBinding;
import net.one97.paytm.nativesdk.orflow.customviews.OrFeesAndOfferView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J!\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0002J!\u0010#\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ\b\u0010&\u001a\u00020\u001aH\u0016J\b\u0010'\u001a\u00020\u001aH\u0016J\b\u0010(\u001a\u00020\u001aH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/customviews/OrFeesAndOfferView;", "Landroid/widget/FrameLayout;", "Lnet/one97/paytm/nativesdk/orflow/customviews/IOrFeeAndOfferViewCommunicator;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/LayoutOrFeeAndOfferBinding;", "viewModel", "Lnet/one97/paytm/nativesdk/orflow/customviews/OrFeesAndOfferViewController;", "platformFeeDetails", "Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "setFragmentManager", "", "setPlatformFeeData", "setPlatformFeeDetails", "pFFeeAmount", "", "pFLabel", "", "(Ljava/lang/Double;Ljava/lang/String;)V", "setConvenienceFeeInfo", "convenienceFeeAmount", "convFeeLabel", "showChargesInfoDetailBottomSheet", "fm", "isConvenienceFeeEnabled", "", "setDiscountDetails", "discountAmount", "label", "getDefaultPlatformFeeLabel", "getDefaultConvenienceFeeLabel", "getDefaultDiscountLabel", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrFeesAndOfferView extends FrameLayout implements IOrFeeAndOfferViewCommunicator {
    public static final int $stable = 8;
    private FragmentManager fragmentManager;
    private VerticalFeeDisplayModel platformFeeDetails;
    private LayoutOrFeeAndOfferBinding viewBinding;
    private OrFeesAndOfferViewController viewModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrFeesAndOfferView(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setConvenienceFeeInfo$lambda$4(OrFeesAndOfferView orFeesAndOfferView, View view) {
        FragmentManager fragmentManager = orFeesAndOfferView.fragmentManager;
        if (fragmentManager != null) {
            orFeesAndOfferView.showChargesInfoDetailBottomSheet(fragmentManager, PaymentCalcUtils.isConvenienceFeeApplicableORFlow());
        }
    }

    public static /* synthetic */ void setDiscountDetails$default(OrFeesAndOfferView orFeesAndOfferView, Double d10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        orFeesAndOfferView.setDiscountDetails(d10, str);
    }

    private final void setPlatformFeeDetails(Double pFFeeAmount, String pFLabel) {
        if (pFFeeAmount == null || pFFeeAmount.doubleValue() < 0.0d || !VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable()) {
            this.viewModel.getMPlatformFeesVisibility().set(8);
            return;
        }
        this.viewModel.getMPlatformFeesVisibility().set(0);
        this.viewModel.getMPlatformFeeAmount().set(getContext().getString(R.string.pg_amount, AmountFormatUtils.priceWithDecimal(pFFeeAmount.doubleValue())));
        if (ExtensionsKt.isNotNullNotBlank(pFLabel)) {
            this.viewModel.getPlatformFeeLabel().set(pFLabel);
        }
        this.viewBinding.imgInfoPlatformFee.setOnClickListener(new View.OnClickListener() { // from class: cg.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrFeesAndOfferView.setPlatformFeeDetails$lambda$2(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPlatformFeeDetails$lambda$2(OrFeesAndOfferView orFeesAndOfferView, View view) {
        FragmentManager fragmentManager = orFeesAndOfferView.fragmentManager;
        if (fragmentManager != null) {
            orFeesAndOfferView.showChargesInfoDetailBottomSheet(fragmentManager, PaymentCalcUtils.isConvenienceFeeApplicableORFlow());
        }
    }

    private final void showChargesInfoDetailBottomSheet(FragmentManager fm2, boolean isConvenienceFeeEnabled) {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        verticalFeeUtility.showChargesInfoDetailBottomSheet(context, isConvenienceFeeEnabled, String.valueOf(ConvenienceFeeOrController.INSTANCE.getInstance().getCurrentConvFee()), AmountFormatUtils.priceWithDecimal(verticalFeeUtility.getPlatformFee()));
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.IOrFeeAndOfferViewCommunicator
    public String getDefaultConvenienceFeeLabel() {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return VerticalFeeUtility.getConvenienceFeeLabel$default(verticalFeeUtility, context, null, 2, null);
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.IOrFeeAndOfferViewCommunicator
    public String getDefaultDiscountLabel() {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return verticalFeeUtility.getBankOfferLabel(context);
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.IOrFeeAndOfferViewCommunicator
    public String getDefaultPlatformFeeLabel() {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return verticalFeeUtility.getPlatformFeeLabel(context);
    }

    public final void setConvenienceFeeInfo(Double convenienceFeeAmount, String convFeeLabel) {
        Intrinsics.checkNotNullParameter(convFeeLabel, "convFeeLabel");
        if (!ConvenienceFeeOrController.INSTANCE.getInstance().isConvenienceFeeEnabled() || convenienceFeeAmount == null || convenienceFeeAmount.doubleValue() <= 0.0d) {
            this.viewModel.getMConvFeeVisibility().set(8);
            return;
        }
        this.viewModel.getMConvFeeVisibility().set(0);
        this.viewModel.getMConvenienceFeeAmount().set(getContext().getString(R.string.pg_amount, ExtensionsKt.priceWithDecimal(convenienceFeeAmount)));
        this.viewModel.getConvenienceFeeFeeLabel().set(convFeeLabel);
        if (convFeeLabel.length() > 0) {
            this.viewBinding.imgInfoConvFee.setContentDescription(getContext().getString(R.string.pg__icon_help, convFeeLabel));
        }
        this.viewBinding.imgInfoConvFee.setOnClickListener(new View.OnClickListener() { // from class: cg.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrFeesAndOfferView.setConvenienceFeeInfo$lambda$4(this.njNibPNp, view);
            }
        });
    }

    public final void setDiscountDetails(Double discountAmount, String label) {
        if (discountAmount == null || discountAmount.doubleValue() <= 0.0d) {
            return;
        }
        this.viewModel.getMInstantDiscountVisibility().set(0);
        this.viewModel.getMInstantDiscountAmount().set(getContext().getString(R.string.pg_amount_negative, ExtensionsKt.priceWithDecimal(discountAmount)));
        if (ExtensionsKt.isNotNullNotBlank(label)) {
            this.viewModel.getDiscountLabel().set(label);
        }
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.fragmentManager = fragmentManager;
    }

    public final void setPlatformFeeData(VerticalFeeDisplayModel platformFeeDetails) {
        this.platformFeeDetails = platformFeeDetails;
        if (platformFeeDetails == null) {
            ConstraintLayout rootView = this.viewBinding.rootView;
            Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
            ExtensionsKt.gone(rootView);
        } else {
            Double platformFee = platformFeeDetails.getPlatformFee();
            VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setPlatformFeeDetails(platformFee, verticalFeeUtility.getPlatformFeeLabel(context));
        }
    }

    public /* synthetic */ OrFeesAndOfferView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrFeesAndOfferView(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.viewBinding = (LayoutOrFeeAndOfferBinding) W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.layout_or_fee_and_offer, this, true);
        OrFeesAndOfferViewController orFeesAndOfferViewController = new OrFeesAndOfferViewController(this);
        this.viewModel = orFeesAndOfferViewController;
        this.viewBinding.setViewModel(orFeesAndOfferViewController);
    }
}
