package p647v6;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.paymentsettings.common.widget.CircularImageView;
import com.paytm.utility.RoboTextView;
import com.paytm.utility.imagelib.VVpVRy;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import p526r6.AAnYcst;
import p526r6.N1vNRFSd;
import p526r6.RFQ3AA8;
import p562sd.HicDZW;
import p617u6.Lx1jI;
import p617u6.MY3jR;
import p617u6.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 S2\u00020\u00012\u00020\u0002:\u0001TB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0004J\u0019\u0010+\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0018\u00105\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0018\u00107\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u00109\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00100R\u0018\u0010;\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00100R\u0018\u0010=\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00100R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00100R\u0018\u0010E\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010@R\u0018\u0010G\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010@R\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006U"}, d2 = {"Lv6/LNd998w;", "Lsd/HicDZW;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initUI", "setData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "v", "onClick", "(Landroid/view/View;)V", "wPmIc", "oXxpXY", "", "isDetailVisible", "oBgel", "(Z)V", "", Constants.EXTRA_BANK_SCHEME, "cardSchemeLogo", "dxmdhl6", "(Ljava/lang/String;Ljava/lang/String;)V", "paymentDetailText", "catQJwg", "(Ljava/lang/String;)Ljava/lang/String;", "cardType", "k1LND7E1", "(Ljava/lang/String;)V", "mEx3H", "Lu6/Lx1jI;", "subsPaymentInstDetails", "fNlKEW8", "(Lu6/Lx1jI;)V", "lF33E", "Lcom/paytm/utility/RoboTextView;", "njNibPNp", "Lcom/paytm/utility/RoboTextView;", "mMerchantName", "vo5p9AUA", "mMerchantSubscriptionId", "gmzPK", "mMerchantPaymentDetail", "zYD7SXW6", "mMerchantSubscriptionAmount", "xINpNt2d", "mMerchantSubscriptionCycle", "fdmP9GD", "mMerchantPaymentInstrumentName", "vskcqLTQ", "mMerchantPaymentInstrumentDetail", "Landroid/widget/ImageView;", "pz7TsV", "Landroid/widget/ImageView;", "mMerchantSubscriptionInfo", "dNE3s", "mMerchantCancelSubscription", "i2VlO", "mMerchantSubscriptionInstrumentLogo", "zigsCJW", "mIvBackButton", "Lcom/paytm/paymentsettings/common/widget/CircularImageView;", "ca3iT", "Lcom/paytm/paymentsettings/common/widget/CircularImageView;", "mMerchantLogo", "Lu6/MY3jR;", "bBHqyf", "Lu6/MY3jR;", "mSubscriptionDetailItem", "xnFvJEz", "Ljava/lang/String;", "mEmptyString", "sRtu3PUY", "MY3jR", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class LNd998w extends HicDZW implements View.OnClickListener {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public MY3jR mSubscriptionDetailItem;
    public HashMap cOkM2;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CircularImageView mMerchantLogo;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public RoboTextView mMerchantCancelSubscription;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RoboTextView mMerchantPaymentInstrumentName;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RoboTextView mMerchantPaymentDetail;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ImageView mMerchantSubscriptionInstrumentLogo;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RoboTextView mMerchantName;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ImageView mMerchantSubscriptionInfo;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RoboTextView mMerchantSubscriptionId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public RoboTextView mMerchantPaymentInstrumentDetail;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public RoboTextView mMerchantSubscriptionCycle;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String mEmptyString;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RoboTextView mMerchantSubscriptionAmount;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public ImageView mIvBackButton;

    /* JADX INFO: renamed from: v6.LNd998w$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final LNd998w eszJ2B0a(MY3jR mY3jR) {
            LNd998w lNd998w = new LNd998w();
            Bundle bundle = new Bundle();
            bundle.putSerializable("dataList", mY3jR);
            lNd998w.setArguments(bundle);
            return lNd998w;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void initUI() {
        FragmentActivity activity = getActivity();
        this.mMerchantName = activity != null ? (RoboTextView) activity.findViewById(RFQ3AA8.tv_merchant_detail_name) : null;
        FragmentActivity activity2 = getActivity();
        this.mMerchantSubscriptionId = activity2 != null ? (RoboTextView) activity2.findViewById(RFQ3AA8.tv_merchant_detail_subscription_id) : null;
        FragmentActivity activity3 = getActivity();
        this.mMerchantPaymentDetail = activity3 != null ? (RoboTextView) activity3.findViewById(RFQ3AA8.tv_merchant_payment_detail) : null;
        FragmentActivity activity4 = getActivity();
        this.mMerchantSubscriptionAmount = activity4 != null ? (RoboTextView) activity4.findViewById(RFQ3AA8.tv_merchant_detail_subscription_amount) : null;
        FragmentActivity activity5 = getActivity();
        this.mMerchantSubscriptionCycle = activity5 != null ? (RoboTextView) activity5.findViewById(RFQ3AA8.tv_merchant_detail_subscription_cycle) : null;
        FragmentActivity activity6 = getActivity();
        this.mMerchantPaymentInstrumentName = activity6 != null ? (RoboTextView) activity6.findViewById(RFQ3AA8.tv_merchant_subscription_payment_instrument_name) : null;
        FragmentActivity activity7 = getActivity();
        this.mMerchantPaymentInstrumentDetail = activity7 != null ? (RoboTextView) activity7.findViewById(RFQ3AA8.tv_merchant_subscription_payment_instrument_detail) : null;
        FragmentActivity activity8 = getActivity();
        this.mMerchantSubscriptionInfo = activity8 != null ? (ImageView) activity8.findViewById(RFQ3AA8.iv_information_merchant_subscription) : null;
        FragmentActivity activity9 = getActivity();
        this.mMerchantCancelSubscription = activity9 != null ? (RoboTextView) activity9.findViewById(RFQ3AA8.tv_merchant_subscription_cancel) : null;
        FragmentActivity activity10 = getActivity();
        this.mMerchantSubscriptionInstrumentLogo = activity10 != null ? (ImageView) activity10.findViewById(RFQ3AA8.iv_merchant_subscription_payment_instrument_detail_logo) : null;
        FragmentActivity activity11 = getActivity();
        this.mMerchantLogo = activity11 != null ? (CircularImageView) activity11.findViewById(RFQ3AA8.iv_merchant_detail_logo) : null;
        FragmentActivity activity12 = getActivity();
        ImageView imageView = activity12 != null ? (ImageView) activity12.findViewById(RFQ3AA8.iv_back_arrow_asd) : null;
        this.mIvBackButton = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.mMerchantSubscriptionInfo;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        RoboTextView roboTextView = this.mMerchantCancelSubscription;
        if (roboTextView != null) {
            roboTextView.setOnClickListener(this);
        }
    }

    private final void setData() {
        RoboTextView roboTextView;
        RoboTextView roboTextView2;
        MY3jR mY3jR = this.mSubscriptionDetailItem;
        if (mY3jR == null) {
            toString();
            return;
        }
        if (!TextUtils.isEmpty(mY3jR != null ? mY3jR.getMerchantName() : null) && (roboTextView2 = this.mMerchantName) != null) {
            MY3jR mY3jR2 = this.mSubscriptionDetailItem;
            roboTextView2.setText(mY3jR2 != null ? mY3jR2.getMerchantName() : null);
        }
        MY3jR mY3jR3 = this.mSubscriptionDetailItem;
        if (!TextUtils.isEmpty(mY3jR3 != null ? mY3jR3.getSubscriptionId() : null) && (roboTextView = this.mMerchantSubscriptionId) != null) {
            int i10 = N1vNRFSd.f4158id;
            MY3jR mY3jR4 = this.mSubscriptionDetailItem;
            roboTextView.setText(getString(i10, mY3jR4 != null ? mY3jR4.getSubscriptionId() : null));
        }
        MY3jR mY3jR5 = this.mSubscriptionDetailItem;
        if (TextUtils.isEmpty(mY3jR5 != null ? mY3jR5.getSubscriptionAmount() : null)) {
            RoboTextView roboTextView3 = this.mMerchantPaymentDetail;
            if (roboTextView3 != null) {
                roboTextView3.setText(this.mEmptyString);
            }
        } else {
            oXxpXY();
        }
        MY3jR mY3jR6 = this.mSubscriptionDetailItem;
        if (TextUtils.isEmpty(mY3jR6 != null ? mY3jR6.getFrequencyUnit() : null)) {
            RoboTextView roboTextView4 = this.mMerchantSubscriptionCycle;
            if (roboTextView4 != null) {
                roboTextView4.setText(this.mEmptyString);
            }
        } else {
            lF33E();
        }
        MY3jR mY3jR7 = this.mSubscriptionDetailItem;
        if ((mY3jR7 != null ? mY3jR7.getSubsPaymentInstDetails() : null) != null) {
            mEx3H();
        } else {
            oBgel(false);
        }
        MY3jR mY3jR8 = this.mSubscriptionDetailItem;
        if (URLUtil.isValidUrl(mY3jR8 != null ? mY3jR8.getMerchantLogo() : null)) {
            wPmIc();
        }
    }

    public final String catQJwg(String paymentDetailText) {
        if (Pattern.compile(Pattern.quote("bank"), 2).matcher(paymentDetailText).find()) {
            return paymentDetailText + " - ";
        }
        return paymentDetailText + " Bank - ";
    }

    public final void dxmdhl6(String cardScheme, String cardSchemeLogo) {
        ImageView imageView = this.mMerchantSubscriptionInstrumentLogo;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (getContext() != null && !TextUtils.isEmpty(cardSchemeLogo)) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
            VVpVRy.MY3jR.C1237MY3jR.supclA(mY3jR.eszJ2B0a(context).pIeOLUO0(cardSchemeLogo).bJd1xA("Payment Gateway", LNd998w.class.getSimpleName()), this.mMerchantSubscriptionInstrumentLogo, null, 2, null);
            return;
        }
        if (Intrinsics.areEqual(cardScheme, getString(N1vNRFSd.subscription_paymode_card_type_visa))) {
            ImageView imageView2 = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView2 != null) {
                imageView2.setImageResource(AAnYcst.ic_visa);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(cardScheme, getString(N1vNRFSd.subscription_paymode_card_type_master))) {
            ImageView imageView3 = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView3 != null) {
                imageView3.setImageResource(AAnYcst.ic_mastercard);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(cardScheme, getString(N1vNRFSd.subscription_paymode_card_type_rupay))) {
            ImageView imageView4 = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView4 != null) {
                imageView4.setImageResource(AAnYcst.ic_rupay);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(cardScheme, getString(N1vNRFSd.subscription_paymode_card_type_amex))) {
            ImageView imageView5 = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView5 != null) {
                imageView5.setImageResource(AAnYcst.ic_amex);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(cardScheme, getString(N1vNRFSd.subscription_paymode_card_type_maestro))) {
            ImageView imageView6 = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView6 != null) {
                imageView6.setImageResource(AAnYcst.ic_maestro);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(cardScheme, getString(N1vNRFSd.subscription_paymode_card_type_diners))) {
            ImageView imageView7 = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView7 != null) {
                imageView7.setImageResource(AAnYcst.ic_diners);
                return;
            }
            return;
        }
        ImageView imageView8 = this.mMerchantSubscriptionInstrumentLogo;
        if (imageView8 != null) {
            imageView8.setVisibility(8);
        }
    }

    public void ekiPo() {
        HashMap map = this.cOkM2;
        if (map != null) {
            map.clear();
        }
    }

    public final void fNlKEW8(Lx1jI subsPaymentInstDetails) {
        String issuingBank;
        Lx1jI subsPaymentInstDetails2;
        Lx1jI subsPaymentInstDetails3;
        Lx1jI subsPaymentInstDetails4;
        Lx1jI subsPaymentInstDetails5;
        Lx1jI subsPaymentInstDetails6;
        Lx1jI subsPaymentInstDetails7;
        MY3jR mY3jR = this.mSubscriptionDetailItem;
        if (mY3jR == null || (subsPaymentInstDetails7 = mY3jR.getSubsPaymentInstDetails()) == null || (issuingBank = subsPaymentInstDetails7.getIssuingBank()) == null) {
            issuingBank = "";
        }
        String strCatQJwg = catQJwg(issuingBank);
        RoboTextView roboTextView = this.mMerchantPaymentInstrumentName;
        if (roboTextView != null) {
            roboTextView.setText(strCatQJwg);
        }
        MY3jR mY3jR2 = this.mSubscriptionDetailItem;
        if (TextUtils.isEmpty((mY3jR2 == null || (subsPaymentInstDetails6 = mY3jR2.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails6.getMaskedAccountNumber())) {
            RoboTextView roboTextView2 = this.mMerchantPaymentInstrumentDetail;
            if (roboTextView2 != null) {
                roboTextView2.setText("");
            }
        } else {
            MY3jR mY3jR3 = this.mSubscriptionDetailItem;
            String maskedAccountNumber = (mY3jR3 == null || (subsPaymentInstDetails5 = mY3jR3.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails5.getMaskedAccountNumber();
            RoboTextView roboTextView3 = this.mMerchantPaymentInstrumentDetail;
            if (roboTextView3 != null) {
                roboTextView3.setText(maskedAccountNumber);
            }
        }
        MY3jR mY3jR4 = this.mSubscriptionDetailItem;
        if (TextUtils.isEmpty((mY3jR4 == null || (subsPaymentInstDetails4 = mY3jR4.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails4.getIssuingBankLogo())) {
            ImageView imageView = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (getContext() != null) {
            MY3jR mY3jR5 = this.mSubscriptionDetailItem;
            if (TextUtils.isEmpty((mY3jR5 == null || (subsPaymentInstDetails3 = mY3jR5.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails3.getIssuingBankLogo())) {
                return;
            }
            VVpVRy.MY3jR mY3jR6 = VVpVRy.dhljW;
            Context context = getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR6.eszJ2B0a(context);
            MY3jR mY3jR7 = this.mSubscriptionDetailItem;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jREszJ2B0a.pIeOLUO0((mY3jR7 == null || (subsPaymentInstDetails2 = mY3jR7.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails2.getIssuingBankLogo()).bJd1xA("Payment Gateway", LNd998w.class.getSimpleName()), this.mMerchantSubscriptionInstrumentLogo, null, 2, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dd  */
    public final void k1LND7E1(String cardType) {
        String issuingBank;
        String string;
        RoboTextView roboTextView;
        Lx1jI subsPaymentInstDetails;
        Lx1jI subsPaymentInstDetails2;
        String cardScheme;
        Lx1jI subsPaymentInstDetails3;
        Lx1jI subsPaymentInstDetails4;
        Lx1jI subsPaymentInstDetails5;
        Lx1jI subsPaymentInstDetails6;
        Lx1jI subsPaymentInstDetails7;
        Lx1jI subsPaymentInstDetails8;
        Lx1jI subsPaymentInstDetails9;
        MY3jR mY3jR = this.mSubscriptionDetailItem;
        String cardSchemeLogo = null;
        String issuingBank2 = (mY3jR == null || (subsPaymentInstDetails9 = mY3jR.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails9.getIssuingBank();
        if (issuingBank2 == null || issuingBank2.length() == 0) {
            oBgel(false);
            return;
        }
        MY3jR mY3jR2 = this.mSubscriptionDetailItem;
        String str = "";
        if (mY3jR2 == null || (subsPaymentInstDetails8 = mY3jR2.getSubsPaymentInstDetails()) == null || (issuingBank = subsPaymentInstDetails8.getIssuingBank()) == null) {
            issuingBank = "";
        }
        if (Intrinsics.areEqual(cardType, getString(N1vNRFSd.subscription_paymode_cc))) {
            string = getString(N1vNRFSd.subscriptions_paymode_credit_card);
        } else {
            string = Intrinsics.areEqual(cardType, getString(N1vNRFSd.subscription_paymode_dc)) ? getString(N1vNRFSd.subscriptions_paymode_debit_card) : this.mEmptyString;
        }
        String str2 = catQJwg(issuingBank) + string;
        RoboTextView roboTextView2 = this.mMerchantPaymentInstrumentName;
        if (roboTextView2 != null) {
            roboTextView2.setText(str2);
        }
        MY3jR mY3jR3 = this.mSubscriptionDetailItem;
        if (TextUtils.isEmpty((mY3jR3 == null || (subsPaymentInstDetails7 = mY3jR3.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails7.getBin())) {
            roboTextView = this.mMerchantPaymentInstrumentDetail;
            if (roboTextView != null) {
                roboTextView.setText("");
            }
        } else {
            MY3jR mY3jR4 = this.mSubscriptionDetailItem;
            if (TextUtils.isEmpty((mY3jR4 == null || (subsPaymentInstDetails6 = mY3jR4.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails6.getLastFourDigits())) {
                roboTextView = this.mMerchantPaymentInstrumentDetail;
                if (roboTextView != null) {
                    roboTextView.setText("");
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                MY3jR mY3jR5 = this.mSubscriptionDetailItem;
                sb2.append((mY3jR5 == null || (subsPaymentInstDetails5 = mY3jR5.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails5.getBin());
                sb2.append("XXXXXX");
                MY3jR mY3jR6 = this.mSubscriptionDetailItem;
                sb2.append((mY3jR6 == null || (subsPaymentInstDetails4 = mY3jR6.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails4.getLastFourDigits());
                String string2 = sb2.toString();
                RoboTextView roboTextView3 = this.mMerchantPaymentInstrumentDetail;
                if (roboTextView3 != null) {
                    roboTextView3.setText(string2);
                }
            }
        }
        MY3jR mY3jR7 = this.mSubscriptionDetailItem;
        if (TextUtils.isEmpty((mY3jR7 == null || (subsPaymentInstDetails3 = mY3jR7.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails3.getCardScheme())) {
            ImageView imageView = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        MY3jR mY3jR8 = this.mSubscriptionDetailItem;
        if (mY3jR8 != null && (subsPaymentInstDetails2 = mY3jR8.getSubsPaymentInstDetails()) != null && (cardScheme = subsPaymentInstDetails2.getCardScheme()) != null) {
            str = cardScheme;
        }
        MY3jR mY3jR9 = this.mSubscriptionDetailItem;
        if (mY3jR9 != null && (subsPaymentInstDetails = mY3jR9.getSubsPaymentInstDetails()) != null) {
            cardSchemeLogo = subsPaymentInstDetails.getCardSchemeLogo();
        }
        dxmdhl6(str, cardSchemeLogo);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    public final void lF33E() {
        String string;
        MY3jR mY3jR = this.mSubscriptionDetailItem;
        Integer numValueOf = mY3jR != null ? Integer.valueOf(mY3jR.getFrequency()) : null;
        if (numValueOf == null) {
            Intrinsics.throwNpe();
        }
        long jIntValue = numValueOf.intValue();
        MY3jR mY3jR2 = this.mSubscriptionDetailItem;
        String frequencyUnit = mY3jR2 != null ? mY3jR2.getFrequencyUnit() : null;
        RoboTextView roboTextView = this.mMerchantSubscriptionCycle;
        if (roboTextView != null) {
            roboTextView.setVisibility(0);
        }
        if (jIntValue == 0) {
            string = getString(N1vNRFSd.subscription_frequency_cycle_on_demand);
            Intrinsics.checkExpressionValueIsNotNull(string, "getString(\n             …e_on_demand\n            )");
        } else {
            if (frequencyUnit == null) {
                Intrinsics.throwNpe();
            }
            if (Intrinsics.areEqual(frequencyUnit, SDKConstants.ONDEMND_LABEL)) {
                string = getString(N1vNRFSd.subscription_frequency_cycle_on_demand);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(\n             …e_on_demand\n            )");
            } else if (Intrinsics.areEqual(frequencyUnit, "BI_MONTHLY")) {
                string = getString(N1vNRFSd.subscription_frequency_cycle_bi_monthly);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(\n             …_bi_monthly\n            )");
            } else if (Intrinsics.areEqual(frequencyUnit, "SEMI_ANNUALLY")) {
                string = getString(N1vNRFSd.subscription_frequency_cycle_semi_annually);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(\n             …mi_annually\n            )");
            } else if (jIntValue > 1) {
                StringBuilder sb2 = new StringBuilder();
                MY3jR mY3jR3 = this.mSubscriptionDetailItem;
                sb2.append(String.valueOf(mY3jR3 != null ? Integer.valueOf(mY3jR3.getFrequency()) : null));
                sb2.append(" ");
                MY3jR mY3jR4 = this.mSubscriptionDetailItem;
                sb2.append(p497q7.Lx1jI.dPwO8aR(mY3jR4 != null ? mY3jR4.getFrequencyUnit() : null));
                sb2.append("s");
                string = sb2.toString();
            } else if (jIntValue == 1) {
                MY3jR mY3jR5 = this.mSubscriptionDetailItem;
                string = p497q7.Lx1jI.dPwO8aR(mY3jR5 != null ? mY3jR5.getFrequencyUnit() : null);
                Intrinsics.checkExpressionValueIsNotNull(string, "CJRAppCommonUtility.toCa…etailItem?.frequencyUnit)");
            } else {
                RoboTextView roboTextView2 = this.mMerchantSubscriptionCycle;
                if (roboTextView2 != null) {
                    roboTextView2.setText("");
                }
                string = "";
            }
        }
        if (frequencyUnit == null) {
            Intrinsics.throwNpe();
        }
        if (Intrinsics.areEqual(frequencyUnit, SDKConstants.ONDEMND_LABEL)) {
            RoboTextView roboTextView3 = this.mMerchantSubscriptionCycle;
            if (roboTextView3 != null) {
                roboTextView3.setText(string);
                return;
            }
            return;
        }
        RoboTextView roboTextView4 = this.mMerchantSubscriptionCycle;
        if (roboTextView4 != null) {
            roboTextView4.setText(getString(N1vNRFSd.subscription_frequency_cycle, string));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void mEx3H() {
        W7Cnq5 customerDetails;
        W7Cnq5 customerDetails2;
        Lx1jI subsPaymentInstDetails;
        W7Cnq5 customerDetails3;
        Lx1jI subsPaymentInstDetails2;
        MY3jR mY3jR = this.mSubscriptionDetailItem;
        String customerMobile = null;
        customerMobile = null;
        String customerMobile2 = null;
        maskedVpa = null;
        String maskedVpa = null;
        customerMobile = null;
        String paymode = (mY3jR == null || (subsPaymentInstDetails2 = mY3jR.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails2.getPaymode();
        oBgel(true);
        if (Intrinsics.areEqual(paymode, "PPI") || Intrinsics.areEqual(paymode, "NORMAL")) {
            MY3jR mY3jR2 = this.mSubscriptionDetailItem;
            if (TextUtils.isEmpty((mY3jR2 == null || (customerDetails2 = mY3jR2.getCustomerDetails()) == null) ? null : customerDetails2.getCustomerMobile())) {
                oBgel(false);
                return;
            }
            RoboTextView roboTextView = this.mMerchantPaymentInstrumentDetail;
            if (roboTextView != null) {
                MY3jR mY3jR3 = this.mSubscriptionDetailItem;
                if (mY3jR3 != null && (customerDetails = mY3jR3.getCustomerDetails()) != null) {
                    customerMobile = customerDetails.getCustomerMobile();
                }
                roboTextView.setText(customerMobile);
            }
            ImageView imageView = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView != null) {
                imageView.setImageResource(AAnYcst.ic_wallet);
            }
            String string = getString(N1vNRFSd.paytm_wallet);
            Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.paytm_wallet)");
            RoboTextView roboTextView2 = this.mMerchantPaymentInstrumentName;
            if (roboTextView2 != null) {
                roboTextView2.setText(string);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(paymode, "PPBL")) {
            MY3jR mY3jR4 = this.mSubscriptionDetailItem;
            if (mY3jR4 == null) {
                oBgel(false);
                return;
            }
            RoboTextView roboTextView3 = this.mMerchantPaymentInstrumentDetail;
            if (roboTextView3 != null) {
                if (mY3jR4 != null && (customerDetails3 = mY3jR4.getCustomerDetails()) != null) {
                    customerMobile2 = customerDetails3.getCustomerMobile();
                }
                roboTextView3.setText(customerMobile2);
            }
            ImageView imageView2 = this.mMerchantSubscriptionInstrumentLogo;
            if (imageView2 != null) {
                imageView2.setImageResource(AAnYcst.ic_ppb);
            }
            String string2 = getString(N1vNRFSd.paytm_payment_bank);
            Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.paytm_payment_bank)");
            RoboTextView roboTextView4 = this.mMerchantPaymentInstrumentName;
            if (roboTextView4 != null) {
                roboTextView4.setText(string2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(paymode, getString(N1vNRFSd.subscription_paymode_dc)) || Intrinsics.areEqual(paymode, getString(N1vNRFSd.subscription_paymode_cc))) {
            k1LND7E1(paymode);
            return;
        }
        if (Intrinsics.areEqual(paymode, SDKConstants.TYPE_BANK_MANDATE)) {
            MY3jR mY3jR5 = this.mSubscriptionDetailItem;
            fNlKEW8(mY3jR5 != null ? mY3jR5.getSubsPaymentInstDetails() : null);
            return;
        }
        if (!Intrinsics.areEqual(paymode, "UPI")) {
            oBgel(false);
            return;
        }
        RoboTextView roboTextView5 = this.mMerchantPaymentInstrumentName;
        if (roboTextView5 != null) {
            roboTextView5.setText(paymode);
        }
        RoboTextView roboTextView6 = this.mMerchantPaymentInstrumentDetail;
        if (roboTextView6 != null) {
            MY3jR mY3jR6 = this.mSubscriptionDetailItem;
            if (mY3jR6 != null && (subsPaymentInstDetails = mY3jR6.getSubsPaymentInstDetails()) != null) {
                maskedVpa = subsPaymentInstDetails.getMaskedVpa();
            }
            roboTextView6.setText(maskedVpa);
        }
    }

    public final void oBgel(boolean isDetailVisible) {
        int i10 = isDetailVisible ? 0 : 8;
        RoboTextView roboTextView = this.mMerchantPaymentInstrumentName;
        if (roboTextView != null) {
            roboTextView.setVisibility(i10);
        }
        ImageView imageView = this.mMerchantSubscriptionInstrumentLogo;
        if (imageView != null) {
            imageView.setVisibility(i10);
        }
        RoboTextView roboTextView2 = this.mMerchantPaymentInstrumentDetail;
        if (roboTextView2 != null) {
            roboTextView2.setVisibility(i10);
        }
    }

    public final void oXxpXY() {
        String string;
        MY3jR mY3jR = this.mSubscriptionDetailItem;
        String strRJf1uA1G = p497q7.Lx1jI.rJf1uA1G(mY3jR != null ? mY3jR.getSubscriptionAmount() : null);
        Intrinsics.checkExpressionValueIsNotNull(strRJf1uA1G, "CJRAppCommonUtility.pric…Item?.subscriptionAmount)");
        String str = getString(N1vNRFSd.rupees) + strRJf1uA1G;
        MY3jR mY3jR2 = this.mSubscriptionDetailItem;
        String nextRenewalDate = "";
        if (TextUtils.isEmpty(mY3jR2 != null ? mY3jR2.getSubscriptionAmount() : null)) {
            int i10 = N1vNRFSd.subscription_payment_date_missing;
            MY3jR mY3jR3 = this.mSubscriptionDetailItem;
            Intrinsics.checkExpressionValueIsNotNull(getString(i10, p497q7.Lx1jI.rJf1uA1G(mY3jR3 != null ? mY3jR3.getSubscriptionAmount() : null)), "getString(\n             …tionAmount)\n            )");
            RoboTextView roboTextView = this.mMerchantSubscriptionAmount;
            if (roboTextView != null) {
                roboTextView.setText(getString(N1vNRFSd.subscription_amount_upto, str));
            }
            RoboTextView roboTextView2 = this.mMerchantPaymentDetail;
            if (roboTextView2 != null) {
                roboTextView2.setText("");
                return;
            }
            return;
        }
        MY3jR mY3jR4 = this.mSubscriptionDetailItem;
        if (!TextUtils.isEmpty(mY3jR4 != null ? mY3jR4.getNextRenewalDate() : null)) {
            MY3jR mY3jR5 = this.mSubscriptionDetailItem;
            nextRenewalDate = mY3jR5 != null ? mY3jR5.getNextRenewalDate() : null;
            if (nextRenewalDate == null) {
                Intrinsics.throwNpe();
            }
        }
        String strNyeBEo = p497q7.Lx1jI.nyeBEo(getContext(), nextRenewalDate, getString(N1vNRFSd.date_output_format_details), getString(N1vNRFSd.date_output_format));
        Intrinsics.checkExpressionValueIsNotNull(strNyeBEo, "CJRAppCommonUtility.form…put_format)\n            )");
        MY3jR mY3jR6 = this.mSubscriptionDetailItem;
        if (StringsKt.equals$default(mY3jR6 != null ? mY3jR6.getSubscriptionAmountType() : null, SDKConstants.PG_SUBS_TYPE_VARIABLE, false, 2, null)) {
            if (TextUtils.isEmpty(strNyeBEo)) {
                Context context = getContext();
                Resources resources = context != null ? context.getResources() : null;
                if (resources == null) {
                    Intrinsics.throwNpe();
                }
                string = resources.getString(N1vNRFSd.subscription_payment_date_non_renewal, strRJf1uA1G);
                Intrinsics.checkExpressionValueIsNotNull(string, "context?.resources!!.get…             paymentText)");
                RoboTextView roboTextView3 = this.mMerchantSubscriptionAmount;
                if (roboTextView3 != null) {
                    roboTextView3.setText(getString(N1vNRFSd.subscription_amount_upto, str));
                }
            } else {
                Context context2 = getContext();
                Resources resources2 = context2 != null ? context2.getResources() : null;
                if (resources2 == null) {
                    Intrinsics.throwNpe();
                }
                string = resources2.getString(N1vNRFSd.subscription_payment_date_upto, strRJf1uA1G, strNyeBEo);
                Intrinsics.checkExpressionValueIsNotNull(string, "context?.resources!!.get…ate\n                    )");
                RoboTextView roboTextView4 = this.mMerchantSubscriptionAmount;
                if (roboTextView4 != null) {
                    roboTextView4.setText(getString(N1vNRFSd.subscription_amount_upto, str));
                }
            }
        } else if (TextUtils.isEmpty(strNyeBEo)) {
            Context context3 = getContext();
            Resources resources3 = context3 != null ? context3.getResources() : null;
            if (resources3 == null) {
                Intrinsics.throwNpe();
            }
            string = resources3.getString(N1vNRFSd.subscription_payment_date_non_renewal, strRJf1uA1G);
            Intrinsics.checkExpressionValueIsNotNull(string, "context?.resources!!.get…xt\n\n                    )");
            RoboTextView roboTextView5 = this.mMerchantSubscriptionAmount;
            if (roboTextView5 != null) {
                roboTextView5.setText(str);
            }
        } else {
            Context context4 = getContext();
            Resources resources4 = context4 != null ? context4.getResources() : null;
            if (resources4 == null) {
                Intrinsics.throwNpe();
            }
            string = resources4.getString(N1vNRFSd.subscription_payment_date, strRJf1uA1G, strNyeBEo);
            Intrinsics.checkExpressionValueIsNotNull(string, "context?.resources!!.get…ate\n                    )");
            RoboTextView roboTextView6 = this.mMerchantSubscriptionAmount;
            if (roboTextView6 != null) {
                roboTextView6.setText(str);
            }
        }
        RoboTextView roboTextView7 = this.mMerchantPaymentDetail;
        if (roboTextView7 != null) {
            roboTextView7.setText(string);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initUI();
        setData();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        FragmentManager supportFragmentManager3;
        Intrinsics.checkParameterIsNotNull(v10, "v");
        int id2 = v10.getId();
        if (id2 == RFQ3AA8.iv_information_merchant_subscription) {
            RFQ3AA8.Companion mY3jR = RFQ3AA8.INSTANCE;
            MY3jR mY3jR2 = this.mSubscriptionDetailItem;
            if (mY3jR2 == null) {
                Intrinsics.throwNpe();
            }
            mY3jR.eszJ2B0a(mY3jR2, "information").show(getChildFragmentManager(), "information_active_subscription_fragment");
            return;
        }
        if (id2 == RFQ3AA8.tv_merchant_subscription_cancel) {
            RFQ3AA8.Companion mY3jR3 = RFQ3AA8.INSTANCE;
            MY3jR mY3jR4 = this.mSubscriptionDetailItem;
            if (mY3jR4 == null) {
                Intrinsics.throwNpe();
            }
            mY3jR3.eszJ2B0a(mY3jR4, DirectFormItemType.CANCEL).show(getChildFragmentManager(), "cancel_active_subscription_fragment");
            return;
        }
        if (id2 == RFQ3AA8.iv_back_arrow_asd) {
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager3 = activity.getSupportFragmentManager()) != null) {
                supportFragmentManager3.qCP0O();
            }
            FragmentActivity activity2 = getActivity();
            Integer numValueOf = (activity2 == null || (supportFragmentManager2 = activity2.getSupportFragmentManager()) == null) ? null : Integer.valueOf(supportFragmentManager2.cNOKsX());
            if (numValueOf == null) {
                Intrinsics.throwNpe();
            }
            if (numValueOf.intValue() <= 1) {
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    activity3.finish();
                    return;
                }
                return;
            }
            FragmentActivity activity4 = getActivity();
            if (activity4 == null || (supportFragmentManager = activity4.getSupportFragmentManager()) == null) {
                return;
            }
            supportFragmentManager.fJF5ikJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("dataList") : null;
        if (serializable == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.paytm.paymentsettings.merchantSubscriptions.model.ActiveSubscriptionDetailsItem");
        }
        this.mSubscriptionDetailItem = (MY3jR) serializable;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        return inflater.inflate(p526r6.LNd998w.activity_active_subscription_detail_view, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        ekiPo();
    }

    public final void wPmIc() {
        Context it2 = getContext();
        if (it2 != null) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(it2);
            MY3jR mY3jR2 = this.mSubscriptionDetailItem;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jREszJ2B0a.pIeOLUO0(mY3jR2 != null ? mY3jR2.getMerchantLogo() : null).bJd1xA("Payment Gateway", LNd998w.class.getSimpleName()).aB0u11(Integer.valueOf(AAnYcst.img_no_active_subscriptions)), this.mMerchantLogo, null, 2, null);
        }
    }
}
