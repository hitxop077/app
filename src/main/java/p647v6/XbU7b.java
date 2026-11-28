package p647v6;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.paymentsettings.common.widget.CircularImageView;
import com.paytm.paymentsettings.common.widget.OtpEditText;
import com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity;
import com.paytm.paymentsettings.merchantSubscriptions.viewmodel.ActiveSubscriptionViewModel;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p526r6.AAnYcst;
import p526r6.LNd998w;
import p526r6.N1vNRFSd;
import p526r6.RFQ3AA8;
import p562sd.HicDZW;
import p617u6.MY3jR;
import p617u6.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010-R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010-R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010\u001fR\u0018\u0010F\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010\u001fR\u0018\u0010H\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010\u001fR\u0018\u0010J\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\u001fR\u0018\u0010L\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010\u001fR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010\u001fR\u0018\u0010T\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010-¨\u0006W"}, d2 = {"Lv6/XbU7b;", "Lsd/HicDZW;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initUI", "setData", "k1LND7E1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "", "show", "mEx3H", "(Z)V", "fNlKEW8", "", "njNibPNp", "Ljava/lang/String;", "mMobNum", "Lcom/paytm/paymentsettings/merchantSubscriptions/viewmodel/ActiveSubscriptionViewModel;", "vo5p9AUA", "Lcom/paytm/paymentsettings/merchantSubscriptions/viewmodel/ActiveSubscriptionViewModel;", "mViewModel", "gmzPK", "mRenewDate", "Landroid/widget/ImageView;", "zYD7SXW6", "Landroid/widget/ImageView;", "mIvBackArrow", "Landroid/widget/TextView;", "xINpNt2d", "Landroid/widget/TextView;", "mTvMerchantName", "fdmP9GD", "mTvSubscriptionId", "vskcqLTQ", "mTvNextPaymentDate", "Lcom/paytm/paymentsettings/common/widget/CircularImageView;", "pz7TsV", "Lcom/paytm/paymentsettings/common/widget/CircularImageView;", "mIvMerchantLogo", "dNE3s", "mTvUserMobileNumber", "Lcom/paytm/paymentsettings/common/widget/OtpEditText;", "i2VlO", "Lcom/paytm/paymentsettings/common/widget/OtpEditText;", "mPassCode", "zigsCJW", "mTvResendOtp", "Landroid/widget/Button;", "ca3iT", "Landroid/widget/Button;", "mConfirmButton", "bBHqyf", "mName", "xnFvJEz", "mSubscriptionId", "cOkM2", "mLogoUrl", "sRtu3PUY", "mEndDate", "ytgMq", "mAmount", "Lu6/MY3jR;", "lw3QOa", "Lu6/MY3jR;", "mMerchant", "qLTwSRg", "mState", "kEFka3", "mTvInvalidOtp", "gzG2nSGx", "MY3jR", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class XbU7b extends HicDZW implements View.OnClickListener {

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String mName;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String mLogoUrl;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Button mConfirmButton;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mTvUserMobileNumber;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mTvSubscriptionId;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String mRenewDate;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public OtpEditText mPassCode;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView mTvInvalidOtp;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public MY3jR mMerchant;
    public HashMap nhkrxQ;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String mMobNum = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CircularImageView mIvMerchantLogo;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String mState;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String mEndDate;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ActiveSubscriptionViewModel mViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mTvNextPaymentDate;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mTvMerchantName;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String mSubscriptionId;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String mAmount;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ImageView mIvBackArrow;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView mTvResendOtp;

    /* JADX INFO: renamed from: v6.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final XbU7b eszJ2B0a(MY3jR mY3jR, String str, ActiveSubscriptionViewModel activeSubscriptionViewModel) {
            XbU7b xbU7b = new XbU7b();
            Bundle bundle = new Bundle();
            bundle.putSerializable(TooltipItemAddressModel.TYPE_ITEM, mY3jR);
            bundle.putString("state", str);
            xbU7b.setArguments(bundle);
            xbU7b.mViewModel = activeSubscriptionViewModel;
            return xbU7b;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void initUI() {
        FragmentActivity activity = getActivity();
        this.mIvBackArrow = activity != null ? (ImageView) activity.findViewById(RFQ3AA8.iv_back_arrow_csc) : null;
        FragmentActivity activity2 = getActivity();
        this.mTvMerchantName = activity2 != null ? (TextView) activity2.findViewById(RFQ3AA8.tv_merchant_detail_name_csc) : null;
        FragmentActivity activity3 = getActivity();
        this.mTvSubscriptionId = activity3 != null ? (TextView) activity3.findViewById(RFQ3AA8.tv_merchant_detail_subscription_id_csc) : null;
        FragmentActivity activity4 = getActivity();
        this.mTvNextPaymentDate = activity4 != null ? (TextView) activity4.findViewById(RFQ3AA8.tv_merchant_payment_detail_csc) : null;
        FragmentActivity activity5 = getActivity();
        this.mIvMerchantLogo = activity5 != null ? (CircularImageView) activity5.findViewById(RFQ3AA8.iv_merchant_detail_logo_csc) : null;
        FragmentActivity activity6 = getActivity();
        this.mTvUserMobileNumber = activity6 != null ? (TextView) activity6.findViewById(RFQ3AA8.tv_mobile_number_csc) : null;
        FragmentActivity activity7 = getActivity();
        this.mPassCode = activity7 != null ? (OtpEditText) activity7.findViewById(RFQ3AA8.et_otp_csc) : null;
        FragmentActivity activity8 = getActivity();
        this.mTvResendOtp = activity8 != null ? (TextView) activity8.findViewById(RFQ3AA8.tv_otp_not_received_csc) : null;
        FragmentActivity activity9 = getActivity();
        this.mTvInvalidOtp = activity9 != null ? (TextView) activity9.findViewById(RFQ3AA8.tv_invalid_otp_csc) : null;
        FragmentActivity activity10 = getActivity();
        this.mConfirmButton = activity10 != null ? (Button) activity10.findViewById(RFQ3AA8.btn_confirm_cancellation_csc) : null;
        fNlKEW8();
        setData();
    }

    private final void k1LND7E1() {
        String strRJf1uA1G = Lx1jI.rJf1uA1G(this.mAmount);
        Intrinsics.checkExpressionValueIsNotNull(strRJf1uA1G, "CJRAppCommonUtility.priceToString(mAmount)");
        if (TextUtils.isEmpty(this.mEndDate)) {
            String string = getString(N1vNRFSd.subscription_payment_date_missing, Lx1jI.rJf1uA1G(this.mAmount));
            Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.subsc…y.priceToString(mAmount))");
            TextView textView = this.mTvNextPaymentDate;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        String string2 = getString(N1vNRFSd.subscription_payment_date, strRJf1uA1G, this.mEndDate);
        Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.subsc…e, paymentText, mEndDate)");
        TextView textView2 = this.mTvNextPaymentDate;
        if (textView2 != null) {
            textView2.setText(string2);
        }
    }

    private final void setData() {
        TextView textView;
        TextView textView2;
        TextView textView3 = this.mTvResendOtp;
        if (textView3 != null) {
            textView3.setText(Html.fromHtml("Didn’t receive OTP?  <font color=#00b9f5>Request Another OTP </font>"));
        }
        if (!TextUtils.isEmpty(this.mName) && (textView2 = this.mTvMerchantName) != null) {
            textView2.setText(this.mName);
        }
        if (getContext() != null && !TextUtils.isEmpty(this.mLogoUrl)) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
            VVpVRy.MY3jR.C1237MY3jR.supclA(mY3jR.eszJ2B0a(context).pIeOLUO0(this.mLogoUrl).bJd1xA("Payment Gateway", XbU7b.class.getSimpleName()).aB0u11(Integer.valueOf(AAnYcst.img_no_active_subscriptions)), this.mIvMerchantLogo, null, 2, null);
        }
        if (TextUtils.isEmpty(this.mAmount)) {
            TextView textView4 = this.mTvNextPaymentDate;
            if (textView4 != null) {
                textView4.setText("");
            }
        } else {
            k1LND7E1();
        }
        if (!TextUtils.isEmpty(this.mSubscriptionId) && (textView = this.mTvSubscriptionId) != null) {
            textView.setText(getString(N1vNRFSd.f4158id, this.mSubscriptionId));
        }
        if (TextUtils.isEmpty(this.mMobNum)) {
            TextView textView5 = this.mTvUserMobileNumber;
            if (textView5 != null) {
                textView5.setText("");
                return;
            }
            return;
        }
        TextView textView6 = this.mTvUserMobileNumber;
        if (textView6 != null) {
            textView6.setText(this.mMobNum);
        }
    }

    public void ekiPo() {
        HashMap map = this.nhkrxQ;
        if (map != null) {
            map.clear();
        }
    }

    public final void fNlKEW8() {
        ImageView imageView = this.mIvBackArrow;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        Button button = this.mConfirmButton;
        if (button != null) {
            button.setOnClickListener(this);
        }
        TextView textView = this.mTvResendOtp;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
    }

    public final void mEx3H(boolean show) {
        if (show) {
            TextView textView = this.mTvInvalidOtp;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.mTvInvalidOtp;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initUI();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Editable text;
        String string = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = RFQ3AA8.iv_back_arrow_csc;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                fragmentManager.fJF5ikJ();
                return;
            }
            return;
        }
        int i11 = RFQ3AA8.tv_otp_not_received_csc;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            ActiveSubscriptionViewModel activeSubscriptionViewModel = this.mViewModel;
            if (activeSubscriptionViewModel == null) {
                Intrinsics.throwNpe();
            }
            activeSubscriptionViewModel.xaBTL6e(true);
            FragmentActivity activity = getActivity();
            if (activity == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity");
            }
            ((ActiveSubscriptionActivity) activity).callEditSubscriptionAPI(SFMiYa.CANCEL_BUTTON_ORDER_SUMMARY);
            return;
        }
        int i12 = RFQ3AA8.btn_confirm_cancellation_csc;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity");
            }
            ActiveSubscriptionActivity activeSubscriptionActivity = (ActiveSubscriptionActivity) activity2;
            String str = this.mState;
            OtpEditText otpEditText = this.mPassCode;
            if (otpEditText != null && (text = otpEditText.getText()) != null) {
                string = text.toString();
            }
            activeSubscriptionActivity.callAuthorisedEditSubscriptionAPI(str, string);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        W7Cnq5 customerDetails;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        String customerMobile = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(TooltipItemAddressModel.TYPE_ITEM) : null;
        if (serializable == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.model.ActiveSubscriptionDetailsItem");
        }
        this.mMerchant = (MY3jR) serializable;
        Bundle arguments2 = getArguments();
        this.mState = arguments2 != null ? arguments2.getString("state") : null;
        MY3jR mY3jR = this.mMerchant;
        this.mName = mY3jR != null ? mY3jR.getMerchantName() : null;
        MY3jR mY3jR2 = this.mMerchant;
        this.mSubscriptionId = mY3jR2 != null ? mY3jR2.getSubscriptionId() : null;
        MY3jR mY3jR3 = this.mMerchant;
        this.mLogoUrl = mY3jR3 != null ? mY3jR3.getMerchantLogo() : null;
        MY3jR mY3jR4 = this.mMerchant;
        this.mRenewDate = mY3jR4 != null ? mY3jR4.getNextRenewalDate() : null;
        this.mEndDate = Lx1jI.nyeBEo(getContext(), this.mRenewDate, getString(N1vNRFSd.date_output_format_details), getString(N1vNRFSd.date_output_format));
        MY3jR mY3jR5 = this.mMerchant;
        this.mAmount = mY3jR5 != null ? mY3jR5.getSubscriptionAmount() : null;
        MY3jR mY3jR6 = this.mMerchant;
        if (mY3jR6 != null && (customerDetails = mY3jR6.getCustomerDetails()) != null) {
            customerMobile = customerDetails.getCustomerMobile();
        }
        this.mMobNum = customerMobile;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        return inflater.inflate(LNd998w.layout_confirm_cancellation_subscription, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        ekiPo();
    }
}
