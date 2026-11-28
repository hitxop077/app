package net.one97.paytm.moneytransfer.eas.view.activity;

import Je.LNd998w;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.moneytransfer.AXWzg4r;
import net.one97.paytm.moneytransfer.O5Z56VT6;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3;
import net.one97.paytm.moneytransfer.eas.helper.Bv3FS;
import net.one97.paytm.moneytransfer.eas.helper.SFMiYa;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;
import net.one97.paytm.moneytransfer.eas.model.VPADetails;
import net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR;
import net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment;
import net.one97.paytm.moneytransfer.toself.view.ToSelfActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.ReceiverInfo;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.common.models.GU39Hcg;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.UpiMerchantIntentPaymentModelClass;
import p524r4.HicDZW;
import p557s7.XbU7b;
import p664vo.MTRequesterWrapper;
import p664vo.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 h2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010)J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010#\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00122\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u001aH\u0002¢\u0006\u0004\b8\u0010\u001dJ\u0019\u0010;\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b=\u0010<J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\bF\u0010\u001dJ\u000f\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\u0003J\r\u0010H\u001a\u00020\u0004¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0004H\u0014¢\u0006\u0004\bI\u0010\u0003J)\u0010O\u001a\u00020\u00042\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020J2\b\u0010N\u001a\u0004\u0018\u00010MH\u0014¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u0004\u0018\u00010>2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\u0004¢\u0006\u0004\bS\u0010\u0003J\u0017\u0010U\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u001aH\u0014¢\u0006\u0004\bU\u0010\u001dR\u0016\u0010X\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010WR\u0016\u0010[\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010ZR\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010e\u001a\u00020>8\u0006X\u0086D¢\u0006\f\n\u0004\bH\u0010b\u001a\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010f¨\u0006j"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/view/activity/MTEnterAmountActivity;", "Lnet/one97/paytm/moneytransfer/base/view/MTBaseActivityV3;", "<init>", "()V", "", "tsE7SX", "xDFeab8G", "dUMDR3", "pLwVUFgf", "rNBr2J6", "rVVCuD", "lMYBjm1Z", "utI2b6", "qfNLGfG", "rIHX3", "iKLSkMU1", "gWHlGdCk", "jjhZYMmG", "Lnet/one97/paytm/moneytransfer/eas/model/BeneficiaryContactPaymentModel;", "model", "ytgMq", "(Lnet/one97/paytm/moneytransfer/eas/model/BeneficiaryContactPaymentModel;)V", "Lnet/one97/paytm/upi/transaction/common/models/payment/deeplink/DeeplinkPaymentModel;", "deeplinkPaymentModel", "qLTwSRg", "(Lnet/one97/paytm/upi/transaction/common/models/payment/deeplink/DeeplinkPaymentModel;)V", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "sRtu3PUY", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/upi/transaction/common/models/payment/collectpayment/CollectPaymentModelClass;", "uiModel", "nhkrxQ", "(Lnet/one97/paytm/upi/transaction/common/models/payment/collectpayment/CollectPaymentModelClass;)V", "Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/IntentPaymentModelClass;", "intentPaymentModelClass", "c7YX1WU9", "(Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/IntentPaymentModelClass;)V", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "paymentBaseClass", "tEbMphw", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;)V", "scanPaymentModelClass", "jac3rpKK", "Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/UpiMerchantIntentPaymentModelClass;", "unpHX", "(Lnet/one97/paytm/upi/transaction/common/models/payment/intentpayment/UpiMerchantIntentPaymentModelClass;)V", "Lnet/one97/paytm/common/entity/IJRDataModel;", "searchScreenResponse", "fdmP9GD", "(Lnet/one97/paytm/common/entity/IJRDataModel;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "_combinationResponse", "njNibPNp", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)Lnet/one97/paytm/moneytransfer/eas/model/BeneficiaryContactPaymentModel;", "postTxnData", "pJRO5", "Lnet/one97/paytm/deeplink/DeepLinkData;", "deepLinkData", "nimiGA", "(Lnet/one97/paytm/deeplink/DeepLinkData;)V", "i2VlO", "", "featureType", "vzUOf", "(Ljava/lang/String;)V", "Lnet/one97/paytm/moneytransfer/eas/view/fragment/MY3jR;", "vo5p9AUA", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;)Lnet/one97/paytm/moneytransfer/eas/view/fragment/MY3jR;", "savedInstanceState", "onCreate", "onBackPressed", "xINpNt2d", "onDestroy", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "ldrPnFf5", "(Lnet/one97/paytm/deeplink/DeepLinkData;)Ljava/lang/String;", "loadFragment", "outState", "onSaveInstanceState", "Lnet/one97/paytm/upi/transaction/common/models/GU39Hcg;", "Lnet/one97/paytm/upi/transaction/common/models/GU39Hcg;", "flowType", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "mpcChatSourceTracker", "gmzPK", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Landroidx/fragment/app/Fragment;", "zYD7SXW6", "Landroidx/fragment/app/Fragment;", "currentFragment", "Ljava/lang/String;", "getACC_REF_KEY", "()Ljava/lang/String;", "ACC_REF_KEY", "Lnet/one97/paytm/moneytransfer/eas/view/fragment/MY3jR;", "EASFragment", "vskcqLTQ", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MTEnterAmountActivity extends MTBaseActivityV3 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public MY3jR EASFragment;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public IJRDataModel searchScreenResponse;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public GU39Hcg flowType;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public MPCChatSourceTracker mpcChatSourceTracker;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String ACC_REF_KEY = HicDZW.KEY_ACC_REF_ID;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Fragment currentFragment;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SFMiYa.MY3jR {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.moneytransfer.eas.helper.SFMiYa.MY3jR
        public void aXYSYCVY(net.one97.paytm.moneytransfer.eas.model.SFMiYa paymentFlow) {
            Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
            ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
            net.one97.paytm.moneytransfer.eas.model.SFMiYa.PaymentCombination mY3jR = (net.one97.paytm.moneytransfer.eas.model.SFMiYa.PaymentCombination) paymentFlow;
            ReceiverInfo receiverInfo = mY3jR.getData().getReceiverInfo();
            contactDetail.setDisplayName(receiverInfo != null ? receiverInfo.getName() : null);
            ReceiverInfo receiverInfo2 = mY3jR.getData().getReceiverInfo();
            contactDetail.setPrimaryPhoneNumber(receiverInfo2 != null ? receiverInfo2.getPhoneNumber() : null);
            ReceiverInfo receiverInfo3 = mY3jR.getData().getReceiverInfo();
            contactDetail.setDisplayImageUrl(receiverInfo3 != null ? receiverInfo3.getPicture() : null);
            SvaBAkIt.aXYSYCVY.eLbhX59K().oZ7qYn(MTEnterAmountActivity.this, contactDetail.getDisplayName(), "", RFQ3AA8.CUSTOMER_ID, ReceiverUserState.INVITE, contactDetail, new MPCChatSourceTracker("mt_eas", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, null, null, 12, null));
            MTEnterAmountActivity.this.finish();
        }

        @Override // net.one97.paytm.moneytransfer.eas.helper.SFMiYa.MY3jR
        public void eszJ2B0a(net.one97.paytm.moneytransfer.eas.model.SFMiYa paymentFlow) {
            PaymentCombinationAPIResponse data;
            Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
            net.one97.paytm.moneytransfer.eas.model.SFMiYa.PaymentCombination mY3jR = paymentFlow instanceof net.one97.paytm.moneytransfer.eas.model.SFMiYa.PaymentCombination ? (net.one97.paytm.moneytransfer.eas.model.SFMiYa.PaymentCombination) paymentFlow : null;
            if (mY3jR == null || (data = mY3jR.getData()) == null) {
                return;
            }
            MTEnterAmountActivity mTEnterAmountActivity = MTEnterAmountActivity.this;
            mTEnterAmountActivity.ytgMq(mTEnterAmountActivity.njNibPNp(data));
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.view.activity.MTEnterAmountActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent aXYSYCVY(Companion companion, Context context, IJRDataModel iJRDataModel, GU39Hcg gU39Hcg, MPCChatSourceTracker mPCChatSourceTracker, String str, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                str = null;
            }
            return companion.eszJ2B0a(context, iJRDataModel, gU39Hcg, mPCChatSourceTracker, str);
        }

        public static /* synthetic */ void q1ORKN(Companion companion, Context context, GU39Hcg gU39Hcg, PaymentBaseClass paymentBaseClass, MPCChatSourceTracker mPCChatSourceTracker, Bundle bundle, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                gU39Hcg = GU39Hcg.W7Cnq5.INSTANCE;
            }
            GU39Hcg gU39Hcg2 = gU39Hcg;
            if ((i10 & 8) != 0) {
                mPCChatSourceTracker = UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null);
            }
            MPCChatSourceTracker mPCChatSourceTracker2 = mPCChatSourceTracker;
            if ((i10 & 16) != 0) {
                bundle = null;
            }
            companion.qLLw0g(context, gU39Hcg2, paymentBaseClass, mPCChatSourceTracker2, bundle);
        }

        public static /* synthetic */ Intent zDWsfFRp(Companion companion, Context context, GU39Hcg gU39Hcg, PaymentBaseClass paymentBaseClass, MPCChatSourceTracker mPCChatSourceTracker, Bundle bundle, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                gU39Hcg = GU39Hcg.W7Cnq5.INSTANCE;
            }
            GU39Hcg gU39Hcg2 = gU39Hcg;
            if ((i10 & 8) != 0) {
                mPCChatSourceTracker = UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null);
            }
            MPCChatSourceTracker mPCChatSourceTracker2 = mPCChatSourceTracker;
            if ((i10 & 16) != 0) {
                bundle = null;
            }
            return companion.eLbhX59K(context, gU39Hcg2, paymentBaseClass, mPCChatSourceTracker2, bundle);
        }

        public final Intent dUI84(Context context, GU39Hcg enterAmountFlow, CollectPaymentModelClass collectRequestModel, MPCChatSourceTracker mpcChatSourceTracker) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            Intrinsics.checkNotNullParameter(collectRequestModel, "collectRequestModel");
            Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
            Intent intent = new Intent(context, (Class<?>) MTEnterAmountActivity.class);
            intent.putExtra(GU39Hcg.class.getSimpleName(), enterAmountFlow);
            intent.putExtra(MPCChatSourceTracker.class.getSimpleName(), mpcChatSourceTracker);
            collectRequestModel.zlPyDfl(SFMiYa.eszJ2B0a.oZ7qYn(mpcChatSourceTracker));
            collectRequestModel.sVizei(enterAmountFlow);
            intent.putExtra("key_is_collect_flow", true);
            intent.putExtra(CollectPaymentModelClass.class.getSimpleName(), collectRequestModel);
            intent.setFlags(537001984);
            return intent;
        }

        public final Intent eLbhX59K(Context context, GU39Hcg flow, PaymentBaseClass paymentBaseClass, MPCChatSourceTracker mpcChatSourceTracker, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flow, "flow");
            Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
            Intent intent = new Intent(context, (Class<?>) MTEnterAmountActivity.class);
            intent.putExtra(MPCChatSourceTracker.class.getSimpleName(), mpcChatSourceTracker);
            intent.putExtra(GU39Hcg.class.getSimpleName(), flow);
            if (paymentBaseClass != null) {
                paymentBaseClass.zlPyDfl(SFMiYa.eszJ2B0a.oZ7qYn(mpcChatSourceTracker));
            }
            if (paymentBaseClass != null) {
                paymentBaseClass.sVizei(flow);
            }
            if (bundle != null) {
                intent.putExtra("post_txn_data", bundle);
            }
            if (!(paymentBaseClass instanceof BeneficiaryContactPaymentModel)) {
                intent.putExtra(PaymentBaseClass.class.getSimpleName(), paymentBaseClass);
                return intent;
            }
            String simpleName = PaymentBaseClass.class.getSimpleName();
            Intrinsics.checkNotNull(paymentBaseClass, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel");
            intent.putExtra(simpleName, (BeneficiaryContactPaymentModel) paymentBaseClass);
            return intent;
        }

        public final Intent eszJ2B0a(Context context, IJRDataModel iJRDataModel, GU39Hcg flow, MPCChatSourceTracker mpcChatSourceTracker, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flow, "flow");
            Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
            Intent intent = new Intent(context, (Class<?>) MTEnterAmountActivity.class);
            if (iJRDataModel != null) {
                intent.putExtra(IJRDataModel.class.getSimpleName(), iJRDataModel);
            }
            intent.putExtra(GU39Hcg.class.getSimpleName(), flow);
            intent.putExtra(MPCChatSourceTracker.class.getSimpleName(), mpcChatSourceTracker);
            if (str != null) {
                intent.putExtra("entryPoint", str);
            }
            return intent;
        }

        public final Intent ivfTYNl(Context context, int i10, PaymentBaseClass response, GU39Hcg enterAmountFlow, MPCChatSourceTracker mpcChatSourceTracker) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
            Intent intent = new Intent(context, (Class<?>) MTEnterAmountActivity.class);
            intent.putExtra(GU39Hcg.class.getSimpleName(), enterAmountFlow);
            intent.putExtra(MPCChatSourceTracker.class.getSimpleName(), mpcChatSourceTracker);
            response.zlPyDfl(SFMiYa.eszJ2B0a.oZ7qYn(mpcChatSourceTracker));
            response.sVizei(enterAmountFlow);
            intent.putExtra(PaymentBaseClass.class.getSimpleName(), response);
            return intent;
        }

        public final boolean oZ7qYn(Context context) {
            return (context instanceof Activity) && !((Activity) context).isFinishing();
        }

        public final Intent osx7Pl0E(Context context, IJRDataModel receiverDetail, IJRDataModel iJRDataModel, GU39Hcg enterAmountFlow, MPCChatSourceTracker mpcChatSourceTracker) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
            Intent intent = new Intent(context, (Class<?>) MTEnterAmountActivity.class);
            intent.putExtra(GU39Hcg.class.getSimpleName(), enterAmountFlow);
            intent.putExtra(MPCChatSourceTracker.class.getSimpleName(), mpcChatSourceTracker);
            intent.putExtra(IJRDataModel.class.getSimpleName(), iJRDataModel);
            intent.putExtra(MTRequesterWrapper.class.getSimpleName(), receiverDetail);
            return intent;
        }

        public final void qLLw0g(Context context, GU39Hcg flow, PaymentBaseClass paymentBaseClass, MPCChatSourceTracker mpcChatSourceTracker, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(flow, "flow");
            Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
            if (oZ7qYn(context)) {
                Intent intent = new Intent(context, (Class<?>) MTEnterAmountActivity.class);
                intent.putExtra(MPCChatSourceTracker.class.getSimpleName(), mpcChatSourceTracker);
                intent.putExtra(GU39Hcg.class.getSimpleName(), flow);
                if (paymentBaseClass != null) {
                    paymentBaseClass.zlPyDfl(SFMiYa.eszJ2B0a.oZ7qYn(mpcChatSourceTracker));
                }
                if (paymentBaseClass != null) {
                    paymentBaseClass.sVizei(flow);
                }
                if (bundle != null) {
                    intent.putExtra("post_txn_data", bundle);
                }
                if (paymentBaseClass instanceof BeneficiaryContactPaymentModel) {
                    String simpleName = PaymentBaseClass.class.getSimpleName();
                    Intrinsics.checkNotNull(paymentBaseClass, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel");
                    intent.putExtra(simpleName, (BeneficiaryContactPaymentModel) paymentBaseClass);
                } else {
                    intent.putExtra(PaymentBaseClass.class.getSimpleName(), paymentBaseClass);
                }
                context.startActivity(intent);
            }
        }

        public final Intent rjljd6i(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) MTEnterAmountActivity.class);
        }

        public final Intent zPJpxWz(Context context, IntentPaymentModelClass intentPaymentModelClass, MPCChatSourceTracker mPCChatSourceTracker) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intentPaymentModelClass, "intentPaymentModelClass");
            Intent intent = new Intent(context, (Class<?>) MTEnterAmountActivity.class);
            intent.putExtra(GU39Hcg.class.getSimpleName(), GU39Hcg.N1vNRFSd.INSTANCE);
            String simpleName = IntentPaymentModelClass.class.getSimpleName();
            UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
            UhFXwfhx uhFXwfhxQ1ORKN = mY3jR.q1ORKN();
            Uri uriPwNLHN6 = intentPaymentModelClass.pwNLHN6();
            intentPaymentModelClass.bYzRfh(uhFXwfhxQ1ORKN.yhZm6(uriPwNLHN6 != null ? uriPwNLHN6.getQueryParameter("source") : null));
            intentPaymentModelClass.fDw2PHn((intentPaymentModelClass.getIsReplayIntent() || !ECK8f.eszJ2B0a.zDWsfFRp(context, mY3jR.eszJ2B0a()) || intentPaymentModelClass.pv6OM() || !Intrinsics.areEqual(intentPaymentModelClass.getIsAmountEditable(), Boolean.FALSE) || Intrinsics.areEqual(intentPaymentModelClass.getOnusFlow(), Boolean.TRUE)) ? false : true);
            Unit unit = Unit.INSTANCE;
            intent.putExtra(simpleName, intentPaymentModelClass);
            intent.putExtra(MPCChatSourceTracker.class.getSimpleName(), mPCChatSourceTracker);
            intentPaymentModelClass.zlPyDfl(mPCChatSourceTracker != null ? SFMiYa.eszJ2B0a.oZ7qYn(mPCChatSourceTracker) : null);
            return intent;
        }

        public Companion() {
        }
    }

    public static final Intent gmzPK(Context context, int i10, PaymentBaseClass paymentBaseClass, GU39Hcg gU39Hcg, MPCChatSourceTracker mPCChatSourceTracker) {
        return INSTANCE.ivfTYNl(context, i10, paymentBaseClass, gU39Hcg, mPCChatSourceTracker);
    }

    public static final Intent xnFvJEz(Context context, IntentPaymentModelClass intentPaymentModelClass, MPCChatSourceTracker mPCChatSourceTracker) {
        return INSTANCE.zPJpxWz(context, intentPaymentModelClass, mPCChatSourceTracker);
    }

    public final void c7YX1WU9(IntentPaymentModelClass intentPaymentModelClass) {
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        intentPaymentModelClass.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(intentPaymentModelClass);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.ivfTYNl(intentPaymentModelClass, gU39Hcg);
        loadFragment();
    }

    public final void dUMDR3() {
        if (!getIntent().hasExtra(IJRDataModel.class.getSimpleName()) || getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName()) == null) {
            return;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName());
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.IJRDataModel");
        IJRDataModel iJRDataModel = (IJRDataModel) serializableExtra;
        this.searchScreenResponse = iJRDataModel;
        if (iJRDataModel != null) {
            fdmP9GD(iJRDataModel);
        }
    }

    public final void fdmP9GD(IJRDataModel searchScreenResponse) {
        if (searchScreenResponse instanceof PaymentCombinationAPIResponse) {
            Ee.MY3jR.C0035MY3jR.eszJ2B0a(Ee.AAnYcst.eszJ2B0a, false, 1, null);
            SFMiYa.eszJ2B0a.rjljd6i((PaymentCombinationAPIResponse) searchScreenResponse, new AAnYcst());
            String simpleName = MTEnterAmountActivity.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            O0DWnU.eszJ2B0a(simpleName, "PaymentCombinationAPIResponse");
            return;
        }
        if (searchScreenResponse instanceof ContactDetail) {
            ytgMq(SFMiYa.eszJ2B0a.zDWsfFRp((ContactDetail) searchScreenResponse));
        } else if (searchScreenResponse instanceof VPADetails) {
            ytgMq(SFMiYa.eszJ2B0a.ivfTYNl((VPADetails) searchScreenResponse));
        }
    }

    public final void gWHlGdCk() {
        if (getIntent().hasExtra(IJRDataModel.class.getSimpleName()) && getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName()) != null) {
            Serializable serializableExtra = getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName());
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.IJRDataModel");
            IJRDataModel iJRDataModel = (IJRDataModel) serializableExtra;
            this.searchScreenResponse = iJRDataModel;
            if (iJRDataModel != null) {
                fdmP9GD(iJRDataModel);
                return;
            }
            return;
        }
        if (getIntent().hasExtra(MTRequesterWrapper.class.getSimpleName()) && getIntent().getSerializableExtra(MTRequesterWrapper.class.getSimpleName()) != null) {
            Serializable serializableExtra2 = getIntent().getSerializableExtra(MTRequesterWrapper.class.getSimpleName());
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.combination.MTRequesterWrapper");
            ytgMq(SFMiYa.eszJ2B0a.osx7Pl0E((MTRequesterWrapper) serializableExtra2, null));
            return;
        }
        if (!getIntent().hasExtra(PaymentBaseClass.class.getSimpleName()) || getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName()) == null) {
            return;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName());
        Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel");
        ytgMq((BeneficiaryContactPaymentModel) parcelableExtra);
    }

    public final void i2VlO(DeepLinkData deepLinkData) {
        String strLdrPnFf5;
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        if (mDeepLinkUrl == null || Uri.parse(mDeepLinkUrl) == null || (strLdrPnFf5 = ldrPnFf5(deepLinkData)) == null || strLdrPnFf5.length() == 0) {
            vzUOf("money_transfer_self");
        }
    }

    public final void iKLSkMU1() {
        if (!getIntent().hasExtra(UpiMerchantIntentPaymentModelClass.class.getSimpleName()) || getIntent().getParcelableExtra(UpiMerchantIntentPaymentModelClass.class.getSimpleName()) == null) {
            return;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra(UpiMerchantIntentPaymentModelClass.class.getSimpleName());
        Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.intentpayment.UpiMerchantIntentPaymentModelClass");
        unpHX((UpiMerchantIntentPaymentModelClass) parcelableExtra);
    }

    public final void jac3rpKK(PaymentBaseClass scanPaymentModelClass) {
        boolean booleanExtra = getIntent().getBooleanExtra("key_is_referrel_flow", false);
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        scanPaymentModelClass.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(scanPaymentModelClass);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.aXYSYCVY(scanPaymentModelClass, gU39Hcg, booleanExtra);
        loadFragment();
    }

    public final void jjhZYMmG() {
        CollectPaymentModelClass collectPaymentModelClass;
        if (!getIntent().hasExtra(CollectPaymentModelClass.class.getSimpleName()) || getIntent().getParcelableExtra(CollectPaymentModelClass.class.getSimpleName()) == null || (collectPaymentModelClass = (CollectPaymentModelClass) getIntent().getParcelableExtra(CollectPaymentModelClass.class.getSimpleName())) == null) {
            return;
        }
        nhkrxQ(collectPaymentModelClass);
    }

    public final void lMYBjm1Z() {
        if (getIntent().hasExtra(PaymentBaseClass.class.getSimpleName()) && getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName()) != null) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName());
            Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass");
            tEbMphw((PaymentBaseClass) parcelableExtra);
            return;
        }
        if (!getIntent().hasExtra(IJRDataModel.class.getSimpleName()) || getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName()) == null) {
            if (!getIntent().hasExtra(PaymentBaseClass.class.getSimpleName()) || getIntent().getSerializableExtra(MTRequesterWrapper.class.getSimpleName()) == null) {
                return;
            }
            Serializable serializableExtra = getIntent().getSerializableExtra(MTRequesterWrapper.class.getSimpleName());
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.combination.MTRequesterWrapper");
            ytgMq(SFMiYa.eszJ2B0a.osx7Pl0E((MTRequesterWrapper) serializableExtra, null));
            return;
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName());
        Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type net.one97.paytm.common.entity.IJRDataModel");
        IJRDataModel iJRDataModel = (IJRDataModel) serializableExtra2;
        this.searchScreenResponse = iJRDataModel;
        if (iJRDataModel != null) {
            fdmP9GD(iJRDataModel);
        }
    }

    public final String ldrPnFf5(DeepLinkData deepLinkData) {
        Uri mDeepLinkUri;
        String queryParameter;
        if (deepLinkData == null || (mDeepLinkUri = deepLinkData.getMDeepLinkUri()) == null || (queryParameter = mDeepLinkUri.getQueryParameter(this.ACC_REF_KEY)) == null) {
            return null;
        }
        return queryParameter;
    }

    public final void loadFragment() {
        int i10 = O5Z56VT6.container;
        Fragment fragment = this.currentFragment;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
            fragment = null;
        }
        Je.GU39Hcg.mK94T(i10, fragment, getSupportFragmentManager());
    }

    public final void nhkrxQ(CollectPaymentModelClass uiModel) {
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        uiModel.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(uiModel);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.osx7Pl0E(uiModel, gU39Hcg);
        loadFragment();
    }

    public final void nimiGA(DeepLinkData deepLinkData) {
        Uri uri;
        if (deepLinkData != null) {
            try {
                if (StringsKt.equals("money_transfer", deepLinkData.getMFeatureType(), true)) {
                    String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
                    if (mDeepLinkUrl == null || (uri = Uri.parse(mDeepLinkUrl)) == null) {
                        return;
                    }
                    DeeplinkPaymentModel deeplinkPaymentModel = new DeeplinkPaymentModel();
                    deeplinkPaymentModel.wzitIAJ8(deepLinkData.getIsInternal());
                    deeplinkPaymentModel.rCZ0V(deepLinkData.getMBundle(), this);
                    qLTwSRg(deeplinkPaymentModel.vtWRdB6(uri, this));
                    return;
                }
                if (StringsKt.equals("money_transfer_to_contact", deepLinkData.getMFeatureType(), true)) {
                    return;
                }
                if (StringsKt.equals("money_transfer_bankaccount", deepLinkData.getMFeatureType(), true)) {
                    vzUOf("money_transfer_bankaccount");
                    return;
                }
                if (p078cf.GU39Hcg.eszJ2B0a.jAM6dcNA(deepLinkData.getMDeepLinkUrl(), deepLinkData)) {
                    return;
                }
                if (StringsKt.equals("money_transfer_enter_bankaccount", deepLinkData.getMFeatureType(), true)) {
                    QChIE25g.zDWsfFRp().ivfTYNl().egsKh(this, UhFXwfhx.pOWyalWZ.q1ORKN().jeZdGEk());
                    return;
                }
                if (StringsKt.equals("money_transfer_contact", deepLinkData.getMFeatureType(), true)) {
                    vzUOf("money_transfer_contact");
                    return;
                }
                if (StringsKt.equals("money_transfer_self", deepLinkData.getMFeatureType(), true)) {
                    i2VlO(deepLinkData);
                    return;
                }
                if (StringsKt.equals("money_transfer_check_balance", deepLinkData.getMFeatureType(), true)) {
                    vzUOf("money_transfer_check_balance");
                    return;
                }
                Uri uriBuild = Uri.parse(deepLinkData.getMDeepLinkUrl()).buildUpon().build();
                String queryParameter = uriBuild.getQueryParameter("source");
                if (queryParameter == null || StringsKt.isBlank(queryParameter) || !StringsKt.equals(p497q7.SFMiYa.FROM_NOTIFICATION, uriBuild.getQueryParameter("source"), true)) {
                    return;
                }
                Je.MY3jR.eszJ2B0a(getApplicationContext(), "new_upi_push_notification", "deep_link_mt_home_clicked", "/mt_home_page_from_deeplink", "", "");
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
    }

    public final BeneficiaryContactPaymentModel njNibPNp(PaymentCombinationAPIResponse _combinationResponse) {
        return new BeneficiaryContactPaymentModel().rCZ0V(_combinationResponse);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Fragment fragmentYRhi0ouT;
        super.onActivityResult(requestCode, resultCode, data);
        O0DWnU.aXYSYCVY("EAS", "onActivityResult requestCode " + requestCode + " resultCode " + resultCode + " data " + data);
        if (resultCode == -1 && requestCode == 2002) {
            setResult(-1, data);
            finish();
            return;
        }
        if (requestCode != 1701) {
            if (requestCode != 2026 || (fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(O5Z56VT6.container)) == null) {
                return;
            }
            fragmentYRhi0ouT.onActivityResult(requestCode, resultCode, data);
            return;
        }
        Fragment fragmentYRhi0ouT2 = getSupportFragmentManager().yRhi0ouT(O5Z56VT6.container);
        String.valueOf(fragmentYRhi0ouT2 == null);
        if (fragmentYRhi0ouT2 != null) {
            fragmentYRhi0ouT2.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MY3jR mY3jR = null;
        net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a.wtGiK9b(null);
        try {
            RkdvoZ rkdvoZ = this.currentFragment;
            if (rkdvoZ != null) {
                if (rkdvoZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                    rkdvoZ = null;
                }
                Bv3FS bv3FS = rkdvoZ instanceof Bv3FS ? (Bv3FS) rkdvoZ : null;
                if (bv3FS != null) {
                    bv3FS.fUgw8K();
                }
            } else {
                try {
                    Object obj = getSupportFragmentManager().oG3PNj().get(0);
                    Bv3FS bv3FS2 = obj instanceof Bv3FS ? (Bv3FS) obj : null;
                    if (bv3FS2 != null) {
                        bv3FS2.fUgw8K();
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception e10) {
                    ZKBAd.zDWsfFRp(e10);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        } catch (Exception e11) {
            ZKBAd.zDWsfFRp(e11);
        }
        MY3jR mY3jR2 = this.EASFragment;
        if (mY3jR2 != null) {
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("EASFragment");
            } else {
                mY3jR = mY3jR2;
            }
            if (mY3jR instanceof EasComposeFragment.Companion) {
                return;
            }
            xINpNt2d();
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.view.MTBaseActivityV3, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        VVpVRy.hOK23P5(this);
        XbU7b.oyaOvpOs(XbU7b.eszJ2B0a, this, null, 2, null);
        setContentView(AXWzg4r.money_transfer_enter_amount_activity);
        getWindow().setSoftInputMode(16);
        Ee.AAnYcst.eszJ2B0a.ivfTYNl();
        LNd998w.aXYSYCVY().aXYSYCVY().create().aXYSYCVY(this);
        if (savedInstanceState == null) {
            net.one97.paytm.moneytransfer.eas.helper.HicDZW hicDZW = net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a;
            hicDZW.wtGiK9b(null);
            hicDZW.c1pvtY(null);
            tsE7SX();
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            GU39Hcg gU39Hcg = (GU39Hcg) savedInstanceState.getSerializable("flowType", GU39Hcg.class);
            if (gU39Hcg != null) {
                this.flowType = gU39Hcg;
            }
        } else {
            Serializable serializable = savedInstanceState.getSerializable("flowType");
            GU39Hcg gU39Hcg2 = serializable instanceof GU39Hcg ? (GU39Hcg) serializable : null;
            if (gU39Hcg2 != null) {
                this.flowType = gU39Hcg2;
            }
        }
        O0DWnU.eszJ2B0a("Process_kill_handling_tag", "We are in activity recreation case");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            super.onDestroy();
        } catch (Exception unused) {
            QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(this, "Activity destroy crash", "EAS", "");
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        GU39Hcg gU39Hcg = this.flowType;
        if (gU39Hcg != null) {
            if (gU39Hcg == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowType");
                gU39Hcg = null;
            }
            outState.putSerializable("flowType", gU39Hcg);
        }
        super.onSaveInstanceState(outState);
    }

    public final void pJRO5(Bundle postTxnData) {
        boolean z10;
        PaymentBaseClass paymentBaseClass;
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModelDUI84;
        InstrumentData instrumentDataMTWLV;
        ReceiverData receiverDataMK94T;
        String name;
        InstrumentData instrumentDataMTWLV2;
        InstrumentData instrumentDataMTWLV3;
        InstrumentData instrumentDataMTWLV4;
        InstrumentData instrumentDataMTWLV5;
        PaymentData paymentDataBsO5Vo;
        ReceiverData receiverDataMK94T2;
        InstrumentData instrumentDataMTWLV6;
        ReceiverData receiverDataMK94T3;
        String name2;
        ExtraDataPlugin extraDataPluginYxejkub;
        ExtraDataPlugin extraDataPluginYxejkub2;
        ExtraDataPlugin extraDataPluginYxejkub3;
        String string = postTxnData.getString("payee_name");
        String string2 = postTxnData.getString(p497q7.SFMiYa.CUST_ID);
        String string3 = postTxnData.getString(SDKConstants.NATIVESDK_PAYEE_VPA);
        String string4 = postTxnData.getString(AddMoneyConstants.PPB_ACCOUNT_NO);
        String string5 = postTxnData.getString("ifsc");
        String string6 = postTxnData.getString("bankname");
        String string7 = postTxnData.getString("receiver_profile_image");
        boolean z11 = postTxnData.getBoolean("post_txn_scan_flow");
        boolean z12 = postTxnData.getBoolean("post_txn_collect_flow");
        String string8 = postTxnData.getString("amount");
        String string9 = postTxnData.getString("comments");
        boolean z13 = (string9 == null || StringsKt.isBlank(string9)) ? true : postTxnData.getBoolean("is_comment_editable");
        String string10 = postTxnData.getString("selected_payment_mode_identifier");
        Serializable serializable = postTxnData.getSerializable("post_txn_flow_identifier");
        Map mapOsx7Pl0E = null;
        ZTkvew3.AAnYcst aAnYcst = serializable instanceof ZTkvew3.AAnYcst ? (ZTkvew3.AAnYcst) serializable : null;
        Parcelable parcelable = postTxnData.getParcelable(PaymentBaseClass.class.getSimpleName());
        PaymentBaseClass paymentBaseClass2 = parcelable instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable : null;
        if (paymentBaseClass2 != null && (extraDataPluginYxejkub3 = paymentBaseClass2.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null) {
            extraDataPluginYxejkub3.isCommentEditable();
        }
        boolean z14 = postTxnData.getBoolean("is_eas_revamp", false);
        Boolean boolIsMobileNumberMasked = (paymentBaseClass2 == null || (extraDataPluginYxejkub2 = paymentBaseClass2.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) == null) ? null : extraDataPluginYxejkub2.isMobileNumberMasked();
        Boolean boolIsVpaEntered = (paymentBaseClass2 == null || (extraDataPluginYxejkub = paymentBaseClass2.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) == null) ? null : extraDataPluginYxejkub.isVpaEntered();
        if (TextUtils.isEmpty(string4)) {
            z10 = false;
            if (paymentBaseClass2 != null && (receiverDataMK94T = paymentBaseClass2.getReceiverData()) != null && (name = receiverDataMK94T.getName()) != null) {
                string = name;
            }
            String strRjljd6i = (paymentBaseClass2 == null || (instrumentDataMTWLV = paymentBaseClass2.getInstrumentData()) == null) ? null : instrumentDataMTWLV.getReceiverAccountRefId();
            Boolean boolValueOf = paymentBaseClass2 != null ? Boolean.valueOf(paymentBaseClass2.ceTXybVl()) : null;
            BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBaseClass2 instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClass2 : null;
            PaymentBaseClass paymentBaseClass3 = paymentBaseClass2;
            String str = string;
            paymentBaseClass = paymentBaseClass3;
            beneficiaryContactPaymentModelDUI84 = SFMiYa.dUI84(string3, str, null, null, string7, null, true, z11, z12, string8, string9, z13, string10, aAnYcst, strRjljd6i, string2, null, boolValueOf, beneficiaryContactPaymentModel != null ? beneficiaryContactPaymentModel.getP2pEASMode() : null, boolIsMobileNumberMasked, boolIsVpaEntered, 65580, null);
        } else {
            if (paymentBaseClass2 != null && (receiverDataMK94T3 = paymentBaseClass2.getReceiverData()) != null && (name2 = receiverDataMK94T3.getName()) != null) {
                string = name2;
            }
            String strRjljd6i2 = (paymentBaseClass2 == null || (instrumentDataMTWLV6 = paymentBaseClass2.getInstrumentData()) == null) ? null : instrumentDataMTWLV6.getReceiverAccountRefId();
            Boolean boolValueOf2 = paymentBaseClass2 != null ? Boolean.valueOf(paymentBaseClass2.ceTXybVl()) : null;
            BeneficiaryContactPaymentModel beneficiaryContactPaymentModel2 = paymentBaseClass2 instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClass2 : null;
            PaymentBaseClass paymentBaseClass4 = paymentBaseClass2;
            String str2 = string;
            paymentBaseClass = paymentBaseClass4;
            z10 = false;
            beneficiaryContactPaymentModelDUI84 = SFMiYa.dUI84(string4, str2, string6, string5, string7, null, true, z11, z12, string8, string9, z13, string10, aAnYcst, strRjljd6i2, string2, null, boolValueOf2, beneficiaryContactPaymentModel2 != null ? beneficiaryContactPaymentModel2.getP2pEASMode() : null, boolIsMobileNumberMasked, boolIsVpaEntered, 65568, null);
        }
        beneficiaryContactPaymentModelDUI84.pv6OM(z14);
        ReceiverData receiverDataMK94T4 = beneficiaryContactPaymentModelDUI84.getReceiverData();
        if (receiverDataMK94T4 != null) {
            receiverDataMK94T4.d3penA((paymentBaseClass == null || (receiverDataMK94T2 = paymentBaseClass.getReceiverData()) == null) ? null : receiverDataMK94T2.getType());
        }
        PaymentData paymentDataBsO5Vo2 = beneficiaryContactPaymentModelDUI84.getPaymentData();
        if (paymentDataBsO5Vo2 != null) {
            paymentDataBsO5Vo2.f4bPf((paymentBaseClass == null || (paymentDataBsO5Vo = paymentBaseClass.getPaymentData()) == null) ? null : paymentDataBsO5Vo.getMcc());
        }
        InstrumentData instrumentDataMTWLV7 = beneficiaryContactPaymentModelDUI84.getInstrumentData();
        if (instrumentDataMTWLV7 != null) {
            instrumentDataMTWLV7.wtGiK9b((paymentBaseClass == null || (instrumentDataMTWLV5 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV5.getReceiverMid());
        }
        InstrumentData instrumentDataMTWLV8 = beneficiaryContactPaymentModelDUI84.getInstrumentData();
        if (instrumentDataMTWLV8 != null) {
            instrumentDataMTWLV8.jdF33N((paymentBaseClass == null || (instrumentDataMTWLV4 = paymentBaseClass.getInstrumentData()) == null) ? z10 : instrumentDataMTWLV4.oyaOvpOs());
        }
        if (beneficiaryContactPaymentModelDUI84.ceTXybVl() && (instrumentDataMTWLV2 = beneficiaryContactPaymentModelDUI84.getInstrumentData()) != null) {
            if (paymentBaseClass != null && (instrumentDataMTWLV3 = paymentBaseClass.getInstrumentData()) != null) {
                mapOsx7Pl0E = instrumentDataMTWLV3.getDestinationInstruments();
            }
            instrumentDataMTWLV2.n84TFkA9(mapOsx7Pl0E);
        }
        ytgMq(beneficiaryContactPaymentModelDUI84);
    }

    public final void pLwVUFgf() {
        if (!getIntent().hasExtra(PaymentBaseClass.class.getSimpleName()) || getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName()) == null) {
            return;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName());
        Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass");
        PaymentBaseClass paymentBaseClass = (PaymentBaseClass) parcelableExtra;
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        paymentBaseClass.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(paymentBaseClass);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.eLbhX59K(paymentBaseClass, gU39Hcg, false);
        loadFragment();
    }

    public final void qLTwSRg(DeeplinkPaymentModel deeplinkPaymentModel) {
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        deeplinkPaymentModel.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(deeplinkPaymentModel);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.zDWsfFRp(deeplinkPaymentModel, gU39Hcg);
        loadFragment();
    }

    public final void qfNLGfG() {
        if (!getIntent().hasExtra(IntentPaymentModelClass.class.getSimpleName()) || getIntent().getParcelableExtra(IntentPaymentModelClass.class.getSimpleName()) == null) {
            return;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra(IntentPaymentModelClass.class.getSimpleName());
        Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass");
        c7YX1WU9((IntentPaymentModelClass) parcelableExtra);
    }

    public final void rIHX3() {
        if (!getIntent().hasExtra(PaymentBaseClass.class.getSimpleName()) || getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName()) == null) {
            return;
        }
        Parcelable parcelableExtra = getIntent().getParcelableExtra(PaymentBaseClass.class.getSimpleName());
        Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass");
        jac3rpKK((PaymentBaseClass) parcelableExtra);
    }

    public final void rNBr2J6() {
        Bundle bundleExtra;
        if (!getIntent().hasExtra(Bundle.class.getSimpleName()) || (bundleExtra = getIntent().getBundleExtra(Bundle.class.getSimpleName())) == null) {
            return;
        }
        sRtu3PUY(bundleExtra);
    }

    public final void rVVCuD() {
        if (!getIntent().hasExtra(IJRDataModel.class.getSimpleName()) || getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName()) == null) {
            return;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName());
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.IJRDataModel");
        IJRDataModel iJRDataModel = (IJRDataModel) serializableExtra;
        this.searchScreenResponse = iJRDataModel;
        if (iJRDataModel != null) {
            fdmP9GD(iJRDataModel);
        }
    }

    public final void sRtu3PUY(Bundle bundle) {
        IntentPaymentModelClass intentPaymentModelClassDUI84 = p078cf.XbU7b.eszJ2B0a.dUI84(bundle);
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        intentPaymentModelClassDUI84.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(intentPaymentModelClassDUI84);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.eLbhX59K(intentPaymentModelClassDUI84, gU39Hcg, false);
        loadFragment();
    }

    public final void tEbMphw(PaymentBaseClass paymentBaseClass) {
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        paymentBaseClass.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(paymentBaseClass);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.eLbhX59K(paymentBaseClass, gU39Hcg, false);
        loadFragment();
    }

    public final void tsE7SX() {
        if (getIntent().hasExtra(GU39Hcg.class.getSimpleName())) {
            Serializable serializableExtra = getIntent().getSerializableExtra(GU39Hcg.class.getSimpleName());
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.EnterAmountFlows");
            this.flowType = (GU39Hcg) serializableExtra;
            Serializable serializableExtra2 = getIntent().getSerializableExtra(MPCChatSourceTracker.class.getSimpleName());
            GU39Hcg gU39Hcg = null;
            MPCChatSourceTracker mPCChatSourceTrackerD3penA = serializableExtra2 instanceof MPCChatSourceTracker ? (MPCChatSourceTracker) serializableExtra2 : null;
            if (mPCChatSourceTrackerD3penA == null) {
                mPCChatSourceTrackerD3penA = UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null);
            }
            this.mpcChatSourceTracker = mPCChatSourceTrackerD3penA;
            GU39Hcg gU39Hcg2 = this.flowType;
            if (gU39Hcg2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowType");
            } else {
                gU39Hcg = gU39Hcg2;
            }
            if (gU39Hcg instanceof GU39Hcg.RFQ3AA8) {
                xDFeab8G();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.W7Cnq5) {
                rNBr2J6();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.VVpVRy) {
                pLwVUFgf();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.AAnYcst) {
                jjhZYMmG();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.Lx1jI) {
                rVVCuD();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.MY3jR) {
                gWHlGdCk();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.Bv3FS) {
                lMYBjm1Z();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.HicDZW) {
                utI2b6();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.C2064GU39Hcg) {
                dUMDR3();
                return;
            }
            if (gU39Hcg instanceof GU39Hcg.N1vNRFSd) {
                qfNLGfG();
            } else if (gU39Hcg instanceof GU39Hcg.JQAVH) {
                rIHX3();
            } else if (gU39Hcg instanceof GU39Hcg.XbU7b) {
                iKLSkMU1();
            }
        }
    }

    public final void unpHX(UpiMerchantIntentPaymentModelClass intentPaymentModelClass) {
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        intentPaymentModelClass.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        this.currentFragment = vo5p9AUA(intentPaymentModelClass).eszJ2B0a(intentPaymentModelClass, GU39Hcg.XbU7b.INSTANCE);
        loadFragment();
    }

    public final void utI2b6() {
        Bundle bundle;
        if (getIntent().hasExtra("post_txn_data") && (bundle = (Bundle) getIntent().getParcelableExtra("post_txn_data")) != null) {
            try {
                Serializable serializable = bundle.getSerializable("post_txn_flow_identifier");
                if ((serializable instanceof ZTkvew3.AAnYcst ? (ZTkvew3.AAnYcst) serializable : null) != ZTkvew3.AAnYcst.ERROR_ON_EAS) {
                    pJRO5(bundle);
                    return;
                }
                Parcelable parcelable = bundle.getParcelable(PaymentBaseClass.class.getSimpleName());
                PaymentBaseClass paymentBaseClass = parcelable instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable : null;
                if (paymentBaseClass == null) {
                    return;
                }
                BeneficiaryContactPaymentModel beneficiaryContactPaymentModelEszJ2B0a = SFMiYa.eszJ2B0a(paymentBaseClass, bundle);
                beneficiaryContactPaymentModelEszJ2B0a.pv6OM(bundle.getBoolean("is_eas_revamp", false));
                ytgMq(beneficiaryContactPaymentModelEszJ2B0a);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
    }

    public final MY3jR vo5p9AUA(PaymentBaseClass paymentBaseClass) {
        EasComposeFragment.Companion mY3jR = EasComposeFragment.INSTANCE;
        this.EASFragment = mY3jR;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("EASFragment");
        return null;
    }

    public final void vzUOf(String featureType) {
        Intent intent = new Intent(this, (Class<?>) ToSelfActivity.class);
        DeepLinkData deepLinkData = new DeepLinkData();
        deepLinkData.setMFeatureType(featureType);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        startActivity(intent);
        finish();
    }

    public final void xDFeab8G() {
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_DEEP_LINK_DATA") || getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA") == null) {
            return;
        }
        nimiGA((DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA"));
    }

    public final void xINpNt2d() {
        GU39Hcg gU39Hcg = this.flowType;
        if (gU39Hcg == null) {
            super.onBackPressed();
            return;
        }
        if (gU39Hcg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
            gU39Hcg = null;
        }
        if (gU39Hcg instanceof GU39Hcg.Bv3FS) {
            return;
        }
        if (gU39Hcg instanceof GU39Hcg.MY3jR) {
            finish();
        } else {
            if (gU39Hcg instanceof GU39Hcg.N1vNRFSd) {
                return;
            }
            super.onBackPressed();
        }
    }

    public final void ytgMq(BeneficiaryContactPaymentModel model) {
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        MPCChatSourceTracker mPCChatSourceTracker = this.mpcChatSourceTracker;
        GU39Hcg gU39Hcg = null;
        if (mPCChatSourceTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mpcChatSourceTracker");
            mPCChatSourceTracker = null;
        }
        model.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTracker));
        MY3jR mY3jRVo5p9AUA = vo5p9AUA(model);
        GU39Hcg gU39Hcg2 = this.flowType;
        if (gU39Hcg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            gU39Hcg = gU39Hcg2;
        }
        this.currentFragment = mY3jRVo5p9AUA.eLbhX59K(model, gU39Hcg, false);
        loadFragment();
    }
}
