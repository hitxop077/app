package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.OrderSummaryBinding;
import net.one97.paytm.nativesdk.paymethods.factory.TranscationViewModelFactory;
import net.one97.paytm.nativesdk.paymethods.viewmodel.TranscationStatus;
import net.one97.paytm.nativesdk.paymethods.viewmodel.TranscationViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J!\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/OrderSummaryFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "", "inflateSuccessView", "inflateFailureView", "inflatePendingView", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "transcationStatus", "Ljava/lang/String;", "resultMsg", "transcationResponseBundle", "Landroid/os/Bundle;", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/TranscationViewModel;", "transcationViewModel", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/TranscationViewModel;", "Lnet/one97/paytm/nativesdk/databinding/OrderSummaryBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/OrderSummaryBinding;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrderSummaryFragment extends p562sd.W7Cnq5 {
    public static final String TAG = "OrderSummaryFragment";
    private OrderSummaryBinding binding;
    private String resultMsg;
    private Bundle transcationResponseBundle;
    private String transcationStatus;
    private TranscationViewModel transcationViewModel;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TranscationStatus.values().length];
            try {
                iArr[TranscationStatus.TXN_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TranscationStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TranscationStatus.TXN_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void inflateFailureView() {
        OrderSummaryBinding orderSummaryBinding = this.binding;
        OrderSummaryBinding orderSummaryBinding2 = null;
        if (orderSummaryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding = null;
        }
        TextView textView = orderSummaryBinding.paymentStatus;
        textView.setText(textView.getResources().getString(R.string.pg_payment_failure));
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
        OrderSummaryBinding orderSummaryBinding3 = this.binding;
        if (orderSummaryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding3 = null;
        }
        TextView textView2 = orderSummaryBinding3.paymentDescription;
        String str = this.resultMsg;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultMsg");
            str = null;
        }
        textView2.setText(str);
        OrderSummaryBinding orderSummaryBinding4 = this.binding;
        if (orderSummaryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            orderSummaryBinding2 = orderSummaryBinding4;
        }
        LottieAnimationView paymentImage = orderSummaryBinding2.paymentImage;
        Intrinsics.checkNotNullExpressionValue(paymentImage, "paymentImage");
        ExtensionsKt.startLoaderAnimation(paymentImage, R.raw.cancel_animation, 0.5f);
    }

    private final void inflatePendingView() {
        OrderSummaryBinding orderSummaryBinding = this.binding;
        OrderSummaryBinding orderSummaryBinding2 = null;
        if (orderSummaryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding = null;
        }
        TextView textView = orderSummaryBinding.paymentStatus;
        textView.setText(textView.getResources().getString(R.string.pg_payment_pending));
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong));
        OrderSummaryBinding orderSummaryBinding3 = this.binding;
        if (orderSummaryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding3 = null;
        }
        orderSummaryBinding3.paymentDescription.setText(getResources().getString(R.string.pg_payment_pending_desc));
        OrderSummaryBinding orderSummaryBinding4 = this.binding;
        if (orderSummaryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            orderSummaryBinding2 = orderSummaryBinding4;
        }
        LottieAnimationView paymentImage = orderSummaryBinding2.paymentImage;
        Intrinsics.checkNotNullExpressionValue(paymentImage, "paymentImage");
        ExtensionsKt.startLoaderAnimation(paymentImage, R.raw.pending_animation, 0.5f);
    }

    private final void inflateSuccessView() {
        OrderSummaryBinding orderSummaryBinding = this.binding;
        OrderSummaryBinding orderSummaryBinding2 = null;
        if (orderSummaryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding = null;
        }
        TextView textView = orderSummaryBinding.paymentStatus;
        textView.setText(textView.getResources().getString(R.string.pg_payment_success));
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong));
        OrderSummaryBinding orderSummaryBinding3 = this.binding;
        if (orderSummaryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding3 = null;
        }
        orderSummaryBinding3.paymentDescription.setText(getResources().getString(R.string.pg_payment_success_desc));
        OrderSummaryBinding orderSummaryBinding4 = this.binding;
        if (orderSummaryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            orderSummaryBinding2 = orderSummaryBinding4;
        }
        LottieAnimationView paymentImage = orderSummaryBinding2.paymentImage;
        Intrinsics.checkNotNullExpressionValue(paymentImage, "paymentImage");
        ExtensionsKt.startLoaderAnimation(paymentImage, R.raw.payment_success_tick, 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(OrderSummaryFragment orderSummaryFragment) {
        FragmentActivity activity = orderSummaryFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(OrderSummaryFragment orderSummaryFragment, TranscationStatus transcationStatus) {
        if (transcationStatus != null) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[transcationStatus.ordinal()];
            if (i10 == 1) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_SUCCESS_TXN_SCREEN, ""));
                }
                orderSummaryFragment.inflateSuccessView();
            } else if (i10 == 2) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PENDING_TXN_SCREEN, ""));
                }
                orderSummaryFragment.inflatePendingView();
            } else {
                if (i10 != 3) {
                    return;
                }
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_FAILURE_TXN_SCREEN, ""));
                }
                orderSummaryFragment.inflateFailureView();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        String string2;
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.CustomBottomSheetDialogTheme);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("STATUS")) == null) {
            string = "";
        }
        this.transcationStatus = string;
        Bundle arguments2 = getArguments();
        Bundle bundle = arguments2 != null ? arguments2.getBundle("data") : null;
        this.transcationResponseBundle = bundle;
        if (bundle != null && (string2 = bundle.getString(SDKConstants.RESULT_MSG)) != null) {
            str = string2;
        }
        this.resultMsg = str;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OrderSummaryBinding orderSummaryBindingInflate = OrderSummaryBinding.inflate(inflater);
        this.binding = orderSummaryBindingInflate;
        String str = null;
        if (orderSummaryBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBindingInflate = null;
        }
        View root = orderSummaryBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        String str2 = this.transcationStatus;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcationStatus");
        } else {
            str = str2;
        }
        this.transcationViewModel = (TranscationViewModel) new KpPYc30(this, new TranscationViewModelFactory(context, str)).eszJ2B0a(TranscationViewModel.class);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String amount;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OrderSummaryBinding orderSummaryBinding = this.binding;
        TranscationViewModel transcationViewModel = null;
        if (orderSummaryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding = null;
        }
        orderSummaryBinding.toolbar.setBackOnClickListener(new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.I1KGSb0S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OrderSummaryFragment.onViewCreated$lambda$1(this.njNibPNp);
            }
        });
        OrderSummaryBinding orderSummaryBinding2 = this.binding;
        if (orderSummaryBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding2 = null;
        }
        orderSummaryBinding2.toolbar.setToolbarValues(false);
        OrderSummaryBinding orderSummaryBinding3 = this.binding;
        if (orderSummaryBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding3 = null;
        }
        ViewKeyboardUtils.setPaytmHeaderLogo(orderSummaryBinding3.ivHeaderLogo);
        Bundle bundle = this.transcationResponseBundle;
        String strOptString = new JSONObject(bundle != null ? bundle.getString(SDKConstants.RESPONSE, "") : null).optString(SDKConstants.AI_TXN_AMOUNT);
        if (TextUtils.isEmpty(strOptString)) {
            amount = MerchantBL.getMerchantInstance().getAmount();
        } else {
            Context context = getContext();
            amount = context != null ? context.getString(R.string.pg_amount_pay, String.valueOf(AmountFormatUtils.parseDouble(strOptString))) : null;
        }
        OrderSummaryBinding orderSummaryBinding4 = this.binding;
        if (orderSummaryBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding4 = null;
        }
        orderSummaryBinding4.toolbar.setAppInvokeStatusAmount(amount);
        OrderSummaryBinding orderSummaryBinding5 = this.binding;
        if (orderSummaryBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            orderSummaryBinding5 = null;
        }
        orderSummaryBinding5.toolbar.setBackButtonVisibility(false);
        TranscationViewModel transcationViewModel2 = this.transcationViewModel;
        if (transcationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcationViewModel");
        } else {
            transcationViewModel = transcationViewModel2;
        }
        transcationViewModel.getTranscationStatusData().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.UjGBKKw
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                OrderSummaryFragment.onViewCreated$lambda$3(this.njNibPNp, (TranscationStatus) obj);
            }
        });
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = manager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }
}
