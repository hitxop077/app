package com.paytmbank.walletnew.p2b.view.activity;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.CLofV;
import com.paytmbank.walletnew.CiTWua;
import com.paytmbank.walletnew.CkUmZ9;
import com.paytmbank.walletnew.DbVfpSJ;
import com.paytmbank.walletnew.FUFQHvXg;
import com.paytmbank.walletnew.G3aFYR0;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.InternationalUserConfig;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.L6ItbIS;
import com.paytmbank.walletnew.MBkY20;
import com.paytmbank.walletnew.Pp7Xv6vv;
import com.paytmbank.walletnew.PxxW8Q1;
import com.paytmbank.walletnew.Q578wLb;
import com.paytmbank.walletnew.R2PfpT;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.TYys0Y;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VsPVe;
import com.paytmbank.walletnew.W4ATocO;
import com.paytmbank.walletnew.ZUn3V;
import com.paytmbank.walletnew.o7;
import com.paytmbank.walletnew.p2b.listener.P2bWalletKycStateListener;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.f;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.wallet.FeeDetailsBreakupList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0092\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0007J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0007J\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0007J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0007J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0007J\u0019\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0007J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0007J\u001f\u00103\u001a\u00020\b2\u000e\u00102\u001a\n\u0018\u000100j\u0004\u0018\u0001`1H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\b2\u000e\u00105\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+H\u0016¢\u0006\u0004\b6\u00107J)\u0010<\u001a\u00020\b2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0014¢\u0006\u0004\bB\u0010\u0007J\u000f\u0010C\u001a\u00020\bH\u0016¢\u0006\u0004\bC\u0010\u0007J\u000f\u0010D\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u0010\u0007J\u0017\u0010E\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\bE\u0010\u000fJ7\u0010J\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010\u0007JI\u0010T\u001a\u00020\b2\b\u0010M\u001a\u0004\u0018\u00010\u00112\b\u0010N\u001a\u0004\u0018\u00010\u00112\b\u0010O\u001a\u0004\u0018\u00010\u00112\u0006\u0010Q\u001a\u00020P2\b\u0010R\u001a\u0004\u0018\u00010\u00112\b\u0010S\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010V\u001a\u00020PH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\b2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bY\u0010XJ\u001f\u0010]\u001a\u00020\b2\u000e\u0010\\\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[H\u0016¢\u0006\u0004\b]\u0010^J/\u0010c\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u00132\u0016\u0010b\u001a\u0012\u0012\f\u0012\n\u0018\u00010`j\u0004\u0018\u0001`a\u0018\u00010_H\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0007R\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001e\u0010o\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010q\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010w\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010rR\u0018\u0010{\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010~\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0080\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010rR\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008c\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010rR\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/paytmbank/walletnew/p2b/view/activity/SendMoneyToBankActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/VsPVe;", "Landroid/view/View$OnClickListener;", "Landroidx/fragment/app/FragmentManager$SFMiYa;", "Lcom/paytmbank/walletnew/CiTWua;", "<init>", "()V", "", "checkFromWhichOpenSource", "initObserver", "findViews", "Landroid/content/Intent;", "mIntent", "initView", "(Landroid/content/Intent;)V", "initDataFromIntent", "", "amount", "", "getAmountInDouble", "(Ljava/lang/String;)D", "launchScreenAfterCheckingKycState", "getWalletKycStateFromAPI", "showKYCUpgradeOrCallCommissionAPI", "showNetworkDialog", "showKycRetryDialog", "showNetworkDialogForWalletKycState", "addEnterAccountDetailsfragment", SDKConstants.PUSH_FROM_INTENT, "checkDeepLinking", "openKycDeeplink", "removeAllFragments", "checkAndRemoveAddAccountFragment", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytmbank/walletnew/PxxW8Q1;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRP2BStatus;", "getP2Bstatus", "()Lcom/paytmbank/walletnew/PxxW8Q1;", "showProgressBar", "hideProgressBar", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "handleError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "mP2BStatus", "onCommisionDetailFetched", "(Lcom/paytmbank/walletnew/PxxW8Q1;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "onResume", "onBackPressed", "onBackStackChanged", "onNewIntent", "interestAmount", "netPayableAmount", "interestRate", "fixedComission", "saveAmountDetails", "(DDDDD)V", "addBeneficiaryListFragment", "accountNumber", "accountHolderName", "ifsc", "", "isfromBeneficiary", "mBankName", "branchName", "saveBeneficiaryDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "isFromAddBeneficiary", "addAddAccountFragment", "(Z)V", "addTransferSummaryFragment", "Lnet/one97/paytm/common/entity/beneficiaryModels/BeneficiaryEntity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletBeneficiaryEntity;", "entity", "saveBeneficiaryEntity", "(Lnet/one97/paytm/common/entity/beneficiaryModels/BeneficiaryEntity;)V", "", "Lnet/one97/paytm/common/entity/wallet/FeeDetailsBreakupList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletFeeDetailsBreakupList;", "feeDetailsBreakupLists", "showInformatoryPopUp", "(DLjava/util/List;)V", "onSessionTimeOut", "Landroidx/fragment/app/FragmentManager;", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "Landroid/widget/FrameLayout;", "mContainer", "Landroid/widget/FrameLayout;", "Lcom/paytmbank/walletnew/FUFQHvXg;", "mPresenter", "Lcom/paytmbank/walletnew/FUFQHvXg;", "mP2Bstatus", "Lcom/paytmbank/walletnew/PxxW8Q1;", "mIsFromPassbook", "Z", "Landroid/widget/ImageView;", "mIvBack", "Landroid/widget/ImageView;", "Lcom/paytmbank/walletnew/ZUn3V;", "mP2BtransferFragment", "Lcom/paytmbank/walletnew/ZUn3V;", "mIsFromDeeplink", "Landroid/widget/LinearLayout;", "mLlKycLayout", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "mProceedButtonFromKyc", "Landroid/widget/TextView;", "isViaCreditCard", "Lcom/paytmbank/walletnew/o7;", "beneficiaryViewModel", "Lcom/paytmbank/walletnew/o7;", "beneficiaryTotalCount", "I", "Lcom/airbnb/lottie/LottieAnimationView;", "mProgressView", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/paytmbank/walletnew/AX5tPR;", "internationUserConfig", "Lcom/paytmbank/walletnew/AX5tPR;", "isInternationalNumber", SFMiYa.KEY_KYC_STATE, "Ljava/lang/String;", "Landroid/widget/RelativeLayout;", "parentContanerLayout", "Landroid/widget/RelativeLayout;", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SendMoneyToBankActivity extends BaseActivity implements VsPVe, View.OnClickListener, FragmentManager.SFMiYa, CiTWua {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String source;
    private int beneficiaryTotalCount;
    private o7 beneficiaryViewModel;
    private InternationalUserConfig internationUserConfig;
    private boolean isInternationalNumber;
    private boolean isViaCreditCard;
    private String kycState;
    private FrameLayout mContainer;
    private FragmentManager mFragmentManager;
    private boolean mIsFromDeeplink;
    private boolean mIsFromPassbook;
    private ImageView mIvBack;
    private LinearLayout mLlKycLayout;
    private PxxW8Q1 mP2Bstatus;
    private ZUn3V mP2BtransferFragment;
    private FUFQHvXg mPresenter;
    private TextView mProceedButtonFromKyc;
    private LottieAnimationView mProgressView;
    private RelativeLayout parentContanerLayout;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            o7 o7Var = SendMoneyToBankActivity.this.beneficiaryViewModel;
            Intrinsics.checkNotNull(o7Var);
            o7Var.a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/paytmbank/walletnew/p2b/view/activity/SendMoneyToBankActivity$Companion;", "", "<init>", "()V", "source", "", "getSource", "()Ljava/lang/String;", "setSource", "(Ljava/lang/String;)V", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getSource() {
            return SendMoneyToBankActivity.source;
        }

        public final void setSource(String str) {
            SendMoneyToBankActivity.source = str;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetBehavior njNibPNp;
        public final /* synthetic */ SendMoneyToBankActivity vo5p9AUA;

        public LNd998w(BottomSheetBehavior bottomSheetBehavior, SendMoneyToBankActivity sendMoneyToBankActivity) {
            this.njNibPNp = bottomSheetBehavior;
            this.vo5p9AUA = sendMoneyToBankActivity;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.njNibPNp.setState(4);
            CLofV.qLLw0g(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements P2bWalletKycStateListener {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bWalletKycStateListener
        public void onFailed() {
            SendMoneyToBankActivity.this.showKycRetryDialog();
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bWalletKycStateListener
        public void onSuccess(String str) {
            SendMoneyToBankActivity.this.kycState = str;
            SendMoneyToBankActivity.this.showKYCUpgradeOrCallCommissionAPI();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetDialog eszJ2B0a;

        public N1vNRFSd(BottomSheetDialog bottomSheetDialog) {
            this.eszJ2B0a = bottomSheetDialog;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.eszJ2B0a.cancel();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements DialogInterface.OnClickListener {
        public W7Cnq5() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int i10) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.cancel();
            if (!Lx1jI.eGN7m5(SendMoneyToBankActivity.this)) {
                SendMoneyToBankActivity.this.showNetworkDialog();
                return;
            }
            FUFQHvXg fUFQHvXg = SendMoneyToBankActivity.this.mPresenter;
            if (fUFQHvXg != null) {
                fUFQHvXg.j();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ClickableSpan {
        public XbU7b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            SendMoneyToBankActivity.this.finish();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(SendMoneyToBankActivity.this.getResources().getColor(GOEop.p2b_blue));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    private final void addEnterAccountDetailsfragment() {
        String string;
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        FUFQHvXg fUFQHvXg = this.mPresenter;
        if (fUFQHvXg != null) {
            fUFQHvXg.getAmount();
            FUFQHvXg fUFQHvXg2 = this.mPresenter;
            Intrinsics.checkNotNull(fUFQHvXg2);
            if (fUFQHvXg2.getAmount() > 0.0d) {
                FUFQHvXg fUFQHvXg3 = this.mPresenter;
                Double dValueOf = fUFQHvXg3 != null ? Double.valueOf(fUFQHvXg3.getAmount()) : null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(dValueOf);
                string = sb2.toString();
            } else {
                string = "";
            }
        } else {
            string = "";
        }
        uvR31TdRtsRj.aXYSYCVY(IN53Wicu.fl_fragment_container, R2PfpT.INSTANCE.eszJ2B0a(this.isViaCreditCard, string, this.mP2Bstatus));
        uvR31TdRtsRj.qLLw0g();
    }

    private final void checkAndRemoveAddAccountFragment() {
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        Fragment fragmentYRhi0ouT = fragmentManager.yRhi0ouT(IN53Wicu.fl_fragment_container);
        if (fragmentYRhi0ouT == null || !(fragmentYRhi0ouT instanceof Q578wLb)) {
            return;
        }
        FragmentManager fragmentManager2 = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager2);
        fragmentManager2.k3b39g5();
    }

    private final void checkDeepLinking(Intent intent) {
        double d10;
        double d11;
        double d12;
        double d13;
        double dEszJ2B0a;
        CkUmZ9 ckUmZ9A;
        try {
            Serializable serializableExtra = intent.getSerializableExtra("extra_home_data");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.shopping.CJRHomePageItem");
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) serializableExtra;
            String bankUserName = cJRHomePageItem.getBankUserName();
            String bankAccountNumber = cJRHomePageItem.getBankAccountNumber();
            String ifsc = cJRHomePageItem.getIfsc();
            String bankAmount = cJRHomePageItem.getBankAmount();
            cJRHomePageItem.getBankComment();
            FUFQHvXg fUFQHvXg = this.mPresenter;
            if (fUFQHvXg != null) {
                fUFQHvXg.ivfTYNl(bankAccountNumber, bankUserName, ifsc, false, null, null);
            }
            PxxW8Q1 pxxW8Q1 = this.mP2Bstatus;
            TYys0Y tYys0YC = (pxxW8Q1 == null || (ckUmZ9A = pxxW8Q1.a()) == null) ? null : ckUmZ9A.c();
            if (TextUtils.isEmpty(tYys0YC != null ? tYys0YC.a() : null)) {
                d10 = 0.0d;
            } else {
                String strA = tYys0YC != null ? tYys0YC.a() : null;
                Intrinsics.checkNotNull(strA);
                d10 = Double.parseDouble(strA);
            }
            if (TextUtils.isEmpty(tYys0YC != null ? tYys0YC.b() : null)) {
                d11 = 0.0d;
            } else {
                String strB = tYys0YC != null ? tYys0YC.b() : null;
                Intrinsics.checkNotNull(strB);
                d11 = Double.parseDouble(strB);
            }
            if (TextUtils.isEmpty(bankAmount)) {
                d12 = 0.0d;
                d13 = 0.0d;
                dEszJ2B0a = 0.0d;
            } else {
                double d14 = Double.parseDouble(bankAmount);
                d13 = d11;
                d12 = d14;
                dEszJ2B0a = CLofV.eszJ2B0a(d14, d11);
            }
            if (!TextUtils.isEmpty(bankAmount) && !TextUtils.isEmpty(bankUserName) && !TextUtils.isEmpty(bankAccountNumber) && !TextUtils.isEmpty(ifsc)) {
                this.mIsFromDeeplink = true;
            }
            FUFQHvXg fUFQHvXg2 = this.mPresenter;
            if (fUFQHvXg2 != null) {
                fUFQHvXg2.saveAmountDetails(d12, d13, d11, dEszJ2B0a, d10);
            }
        } catch (Exception unused) {
        }
    }

    private final void checkFromWhichOpenSource() {
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var != null) {
            o7Var.n40GqHTQ(Integer.valueOf(getIntent().getIntExtra(CJRConstants.EXTRA_MODULE_OPEN_SOURCE, 0)));
        }
    }

    private final void findViews() {
        this.mContainer = (FrameLayout) findViewById(IN53Wicu.fl_fragment_container);
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jREszJ2B0a = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp.eszJ2B0a(this);
        if (mY3jREszJ2B0a != null) {
            String name = SendMoneyToBankActivity.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.mPresenter = new MBkY20(this, name, mY3jREszJ2B0a);
        }
        this.mLlKycLayout = (LinearLayout) findViewById(IN53Wicu.ll_kyc);
        this.mProceedButtonFromKyc = (TextView) findViewById(IN53Wicu.proceed_btn);
        this.mProgressView = (LottieAnimationView) findViewById(IN53Wicu.lav_progress);
        this.parentContanerLayout = (RelativeLayout) findViewById(IN53Wicu.fl_parent_fragment_container);
        TextView textView = this.mProceedButtonFromKyc;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = (ImageView) findViewById(IN53Wicu.iv_back);
        this.mIvBack = imageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: Y8.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onBackPressed();
            }
        });
    }

    private final double getAmountInDouble(String amount) {
        try {
            if (TextUtils.isEmpty(amount)) {
                return 0.0d;
            }
            Intrinsics.checkNotNull(amount);
            return Double.parseDouble(amount);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private final void getWalletKycStateFromAPI() {
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().getWalletKycStateFromAPI(new MY3jR());
    }

    private final void initDataFromIntent(Intent mIntent) {
        FUFQHvXg fUFQHvXg;
        if (mIntent != null) {
            try {
                this.isViaCreditCard = mIntent.getBooleanExtra(DbVfpSJ.rjljd6i, false);
                this.mIsFromPassbook = mIntent.getBooleanExtra("is_from_passbook", false);
                String stringExtra = mIntent.getStringExtra(DbVfpSJ.eszJ2B0a);
                source = mIntent.getStringExtra("key_source");
                if (TextUtils.isEmpty(stringExtra) || (fUFQHvXg = this.mPresenter) == null) {
                    return;
                }
                fUFQHvXg.eszJ2B0a(getAmountInDouble(stringExtra));
            } catch (Exception unused) {
            }
        }
    }

    private final void initObserver() {
        o7 o7Var = this.beneficiaryViewModel;
        Intrinsics.checkNotNull(o7Var);
        o7Var.hk3cm().observe(this, new RFQ3AA8(new Function1() { // from class: Y8.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SendMoneyToBankActivity.initObserver$lambda$0(this.njNibPNp, (L6ItbIS) obj);
            }
        }));
        o7 o7Var2 = this.beneficiaryViewModel;
        Intrinsics.checkNotNull(o7Var2);
        o7Var2.mO2eijT().observe(this, new AAnYcst());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$0(SendMoneyToBankActivity sendMoneyToBankActivity, L6ItbIS l6ItbIS) {
        if (l6ItbIS != null && l6ItbIS.eszJ2B0a() != null) {
            Object objEszJ2B0a = l6ItbIS.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            sendMoneyToBankActivity.beneficiaryTotalCount = ((Number) objEszJ2B0a).intValue();
        }
        return Unit.INSTANCE;
    }

    private final void initView(Intent mIntent) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.mFragmentManager = supportFragmentManager;
        Intrinsics.checkNotNull(supportFragmentManager);
        supportFragmentManager.uYRSwDm(this);
        findViews();
        removeAllFragments();
        initDataFromIntent(mIntent);
        launchScreenAfterCheckingKycState();
    }

    private final void launchScreenAfterCheckingKycState() {
        String cachedWalletKycState = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getCachedWalletKycState();
        this.kycState = cachedWalletKycState;
        if (TextUtils.isEmpty(cachedWalletKycState)) {
            getWalletKycStateFromAPI();
        } else {
            showKYCUpgradeOrCallCommissionAPI();
        }
    }

    private final void openKycDeeplink() {
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().openKycDeeplink(this);
    }

    private final void removeAllFragments() {
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        List<Fragment> listOG3PNj = fragmentManager.oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        if (listOG3PNj.size() > 0) {
            for (Fragment fragment : listOG3PNj) {
                FragmentManager fragmentManager2 = this.mFragmentManager;
                Intrinsics.checkNotNull(fragmentManager2);
                fragmentManager2.rtsRj().rtsRj(fragment).qLLw0g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showKYCUpgradeOrCallCommissionAPI() {
        List listSplit$default;
        String[] strArr;
        String stringfromGTM = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM("p2bAllowedRBIWalletStates", "PAYTM_PRIME_WALLET,PAYTM_PRIME_RESTRICTED,PAYTM_ADHAAR_OTP_KYC");
        List list = null;
        if (!TextUtils.isEmpty(stringfromGTM) && stringfromGTM != null && (listSplit$default = StringsKt.split$default((CharSequence) stringfromGTM, new String[]{","}, false, 0, 6, (Object) null)) != null && (strArr = (String[]) listSplit$default.toArray(new String[0])) != null) {
            list = ArraysKt.toList(strArr);
        }
        if (list == null || !list.contains(this.kycState)) {
            LinearLayout linearLayout = this.mLlKycLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RelativeLayout relativeLayout = this.parentContanerLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            FrameLayout frameLayout = this.mContainer;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.mLlKycLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.parentContanerLayout;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        FrameLayout frameLayout2 = this.mContainer;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (!Lx1jI.eGN7m5(this)) {
            showNetworkDialog();
            return;
        }
        FUFQHvXg fUFQHvXg = this.mPresenter;
        if (fUFQHvXg != null) {
            fUFQHvXg.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showKycRetryDialog() {
        if (isFinishing()) {
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.osx7Pl0E(getString(KOcix7AQ.p2b_blocked_kyc_error_msg));
        mY3jR.qLLw0g(getString(KOcix7AQ.p2b_blocked_kyc_yes), new DialogInterface.OnClickListener() { // from class: Y8.LNd998w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                SendMoneyToBankActivity.showKycRetryDialog$lambda$2(this.njNibPNp, dialogInterface, i10);
            }
        });
        mY3jR.dUI84(getString(KOcix7AQ.p2b_blocked_kyc_no), new DialogInterface.OnClickListener() { // from class: Y8.N1vNRFSd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                SendMoneyToBankActivity.showKycRetryDialog$lambda$3(this.njNibPNp, dialogInterface, i10);
            }
        });
        mY3jR.uYRSwDm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKycRetryDialog$lambda$2(SendMoneyToBankActivity sendMoneyToBankActivity, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (Lx1jI.eGN7m5(sendMoneyToBankActivity)) {
            sendMoneyToBankActivity.getWalletKycStateFromAPI();
        } else {
            sendMoneyToBankActivity.showNetworkDialogForWalletKycState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKycRetryDialog$lambda$3(SendMoneyToBankActivity sendMoneyToBankActivity, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        sendMoneyToBankActivity.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNetworkDialog() {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.setTitle(getString(KOcix7AQ.no_connection));
        mY3jR.osx7Pl0E(getString(KOcix7AQ.no_internet));
        mY3jR.qLLw0g(getString(KOcix7AQ.network_retry_yes), new W7Cnq5());
        mY3jR.uYRSwDm();
    }

    private final void showNetworkDialogForWalletKycState() {
        if (isFinishing()) {
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.setTitle(getString(KOcix7AQ.no_connection));
        mY3jR.osx7Pl0E(getString(KOcix7AQ.no_internet));
        mY3jR.qLLw0g(getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: Y8.MY3jR
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                SendMoneyToBankActivity.showNetworkDialogForWalletKycState$lambda$4(this.njNibPNp, dialogInterface, i10);
            }
        });
        mY3jR.uYRSwDm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetworkDialogForWalletKycState$lambda$4(SendMoneyToBankActivity sendMoneyToBankActivity, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (Lx1jI.eGN7m5(sendMoneyToBankActivity)) {
            sendMoneyToBankActivity.getWalletKycStateFromAPI();
        } else {
            sendMoneyToBankActivity.showNetworkDialogForWalletKycState();
        }
    }

    @Override // com.paytmbank.walletnew.CiTWua
    public void addAddAccountFragment(boolean isFromAddBeneficiary) {
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        Q578wLb.Companion mY3jR = Q578wLb.INSTANCE;
        FUFQHvXg fUFQHvXg = this.mPresenter;
        double amount = fUFQHvXg != null ? fUFQHvXg.getAmount() : 0.0d;
        FUFQHvXg fUFQHvXg2 = this.mPresenter;
        double dN = fUFQHvXg2 != null ? fUFQHvXg2.n() : 0.0d;
        FUFQHvXg fUFQHvXg3 = this.mPresenter;
        double dF = fUFQHvXg3 != null ? fUFQHvXg3.f() : 0.0d;
        FUFQHvXg fUFQHvXg4 = this.mPresenter;
        Q578wLb q578wLbEszJ2B0a = mY3jR.eszJ2B0a(amount, dN, dF, fUFQHvXg4 != null ? fUFQHvXg4.g() : 0.0d, isFromAddBeneficiary, this.isViaCreditCard);
        int i10 = W4ATocO.p2b_fade_in;
        int i11 = W4ATocO.p2b_fade_out;
        uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11);
        uvR31TdRtsRj.aXYSYCVY(IN53Wicu.fl_fragment_container, q578wLbEszJ2B0a);
        uvR31TdRtsRj.oZ7qYn(q578wLbEszJ2B0a.getClass().getName());
        uvR31TdRtsRj.qLLw0g();
    }

    @Override // com.paytmbank.walletnew.CiTWua
    public void addBeneficiaryListFragment() {
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        Pp7Xv6vv.Companion mY3jR = Pp7Xv6vv.INSTANCE;
        FUFQHvXg fUFQHvXg = this.mPresenter;
        Fragment fragmentEszJ2B0a = mY3jR.eszJ2B0a(fUFQHvXg != null ? fUFQHvXg.getAmount() : 0.0d);
        int i10 = W4ATocO.p2b_fade_in;
        int i11 = W4ATocO.p2b_fade_out;
        uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11);
        uvR31TdRtsRj.aXYSYCVY(IN53Wicu.fl_fragment_container, fragmentEszJ2B0a);
        uvR31TdRtsRj.oZ7qYn(Pp7Xv6vv.class.getName());
        uvR31TdRtsRj.qLLw0g();
    }

    @Override // com.paytmbank.walletnew.CiTWua
    public void addTransferSummaryFragment(boolean isfromBeneficiary) {
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        ZUn3V.Companion mY3jR = ZUn3V.INSTANCE;
        FUFQHvXg fUFQHvXg = this.mPresenter;
        String strO = fUFQHvXg != null ? fUFQHvXg.o() : null;
        FUFQHvXg fUFQHvXg2 = this.mPresenter;
        String strI = fUFQHvXg2 != null ? fUFQHvXg2.i() : null;
        FUFQHvXg fUFQHvXg3 = this.mPresenter;
        String strM = fUFQHvXg3 != null ? fUFQHvXg3.m() : null;
        FUFQHvXg fUFQHvXg4 = this.mPresenter;
        String strP = fUFQHvXg4 != null ? fUFQHvXg4.p() : null;
        FUFQHvXg fUFQHvXg5 = this.mPresenter;
        String strE = fUFQHvXg5 != null ? fUFQHvXg5.e() : null;
        FUFQHvXg fUFQHvXg6 = this.mPresenter;
        double dN = fUFQHvXg6 != null ? fUFQHvXg6.n() : 0.0d;
        FUFQHvXg fUFQHvXg7 = this.mPresenter;
        Double dValueOf = fUFQHvXg7 != null ? Double.valueOf(fUFQHvXg7.getAmount()) : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(dValueOf);
        String string = sb2.toString();
        FUFQHvXg fUFQHvXg8 = this.mPresenter;
        double dA = fUFQHvXg8 != null ? fUFQHvXg8.a() : 0.0d;
        FUFQHvXg fUFQHvXg9 = this.mPresenter;
        ZUn3V zUn3VEszJ2B0a = mY3jR.eszJ2B0a(strO, strI, strM, isfromBeneficiary, "", strP, strE, dN, string, dA, fUFQHvXg9 != null ? fUFQHvXg9.f() : 0.0d, this.isViaCreditCard);
        this.mP2BtransferFragment = zUn3VEszJ2B0a;
        if (zUn3VEszJ2B0a != null) {
            int i10 = W4ATocO.p2b_fade_in;
            int i11 = W4ATocO.p2b_fade_out;
            uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11);
            int i12 = IN53Wicu.fl_fragment_container;
            ZUn3V zUn3V = this.mP2BtransferFragment;
            Intrinsics.checkNotNull(zUn3V);
            uvR31TdRtsRj.aXYSYCVY(i12, zUn3V);
            uvR31TdRtsRj.oZ7qYn(ZUn3V.class.getName());
            uvR31TdRtsRj.qLLw0g();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        if (companion.getP2bInteractionListener().restringBase(newBase) != null) {
            super.attachBaseContext(companion.getP2bInteractionListener().restringBase(newBase));
        } else {
            super.attachBaseContext(newBase);
        }
    }

    /* JADX INFO: renamed from: getP2Bstatus, reason: from getter */
    public PxxW8Q1 getMP2Bstatus() {
        return this.mP2Bstatus;
    }

    @Override // com.paytmbank.walletnew.VsPVe
    public void handleError(PBNetworkCustomError error) {
        if (isFinishing()) {
            return;
        }
        com.paytmbank.walletnew.utilitycommon.N1vNRFSd.eszJ2B0a.aXYSYCVY(this, error, SendMoneyToBankActivity.class.getCanonicalName(), null, Boolean.FALSE, true, false);
    }

    @Override // com.paytmbank.walletnew.VsPVe
    public void hideProgressBar() {
        CLofV.bsO5Vo(this.mProgressView);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        o7 o7Var;
        super.onActivityResult(requestCode, resultCode, data);
        FragmentManager fragmentManager = this.mFragmentManager;
        Fragment fragmentYRhi0ouT = fragmentManager != null ? fragmentManager.yRhi0ouT(IN53Wicu.fl_fragment_container) : null;
        if (fragmentYRhi0ouT != null) {
            fragmentYRhi0ouT.onActivityResult(requestCode, resultCode, data);
        }
        if (requestCode == 1234) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (fragmentYRhi0ouT instanceof ZUn3V) {
                if (!linkedHashSet.contains("P2BTransferSummaryV2Fragment")) {
                    ZUn3V zUn3V = (ZUn3V) fragmentYRhi0ouT;
                    if (zUn3V != null) {
                        zUn3V.onActivityResult(requestCode, resultCode, data);
                    }
                    linkedHashSet.add("P2BTransferSummaryV2Fragment");
                }
            } else if (fragmentYRhi0ouT instanceof Pp7Xv6vv) {
                if (!linkedHashSet.contains("P2BWalletBeneficiaryListFragment")) {
                    Pp7Xv6vv pp7Xv6vv = (Pp7Xv6vv) fragmentYRhi0ouT;
                    if (pp7Xv6vv != null) {
                        pp7Xv6vv.onActivityResult(requestCode, resultCode, data);
                    }
                    linkedHashSet.add("P2BWalletBeneficiaryListFragment");
                }
            } else if (fragmentYRhi0ouT instanceof R2PfpT) {
                if (!linkedHashSet.contains("P2bEnterAmountFragment")) {
                    R2PfpT r2PfpT = (R2PfpT) fragmentYRhi0ouT;
                    if (r2PfpT != null) {
                        r2PfpT.onActivityResult(requestCode, resultCode, data);
                    }
                    linkedHashSet.add("P2bEnterAmountFragment");
                }
            } else if (!(fragmentYRhi0ouT instanceof Q578wLb)) {
                o7 o7Var2 = this.beneficiaryViewModel;
                if (o7Var2 != null) {
                    o7Var2.a();
                }
                launchScreenAfterCheckingKycState();
            } else if (!linkedHashSet.contains("P2bAccountSelectAddFragment")) {
                Q578wLb q578wLb = (Q578wLb) fragmentYRhi0ouT;
                if (q578wLb != null) {
                    q578wLb.onActivityResult(requestCode, resultCode, data);
                }
                linkedHashSet.add("P2bAccountSelectAddFragment");
            }
        }
        if ((requestCode == 3 || requestCode == 1234) && resultCode == -1 && (o7Var = this.beneficiaryViewModel) != null) {
            o7Var.a();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        Fragment fragmentYRhi0ouT = fragmentManager.yRhi0ouT(IN53Wicu.fl_fragment_container);
        if (fragmentYRhi0ouT instanceof Pp7Xv6vv) {
            if (this.beneficiaryTotalCount == 0) {
                getSupportFragmentManager().k3b39g5();
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        if (fragmentYRhi0ouT instanceof ZUn3V) {
            super.onBackPressed();
            return;
        }
        if (fragmentYRhi0ouT instanceof Q578wLb) {
            super.onBackPressed();
            return;
        }
        BaseActivity.Companion companion = BaseActivity.INSTANCE;
        if (companion.eszJ2B0a() == 1 || companion.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.SFMiYa
    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super.onBackStackChangeCancelled();
    }

    @Override // androidx.fragment.app.FragmentManager.SFMiYa
    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z10) {
        super.onBackStackChangeCommitted(fragment, z10);
    }

    @Override // androidx.fragment.app.FragmentManager.SFMiYa
    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(androidx.activity.AAnYcst aAnYcst) {
        super.onBackStackChangeProgressed(aAnYcst);
    }

    @Override // androidx.fragment.app.FragmentManager.SFMiYa
    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z10) {
        super.onBackStackChangeStarted(fragment, z10);
    }

    @Override // androidx.fragment.app.FragmentManager.SFMiYa
    public void onBackStackChanged() {
        FragmentManager fragmentManager = this.mFragmentManager;
        Intrinsics.checkNotNull(fragmentManager);
        fragmentManager.yRhi0ouT(IN53Wicu.fl_fragment_container);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == IN53Wicu.proceed_btn) {
            openKycDeeplink();
        } else if (id2 == IN53Wicu.iv_back) {
            onBackPressed();
        }
    }

    @Override // com.paytmbank.walletnew.VsPVe
    public void onCommisionDetailFetched(PxxW8Q1 mP2BStatus) {
        this.mP2Bstatus = mP2BStatus;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        checkDeepLinking(intent);
        addEnterAccountDetailsfragment();
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.p2b_activity_send_money_to_bank);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = KpPYc30.MY3jR.Companion;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        o7 o7Var = (o7) new KpPYc30(this, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(o7.class);
        this.beneficiaryViewModel = o7Var;
        if (o7Var != null) {
            o7Var.a();
        }
        checkFromWhichOpenSource();
        initObserver();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        initView(intent);
        this.isInternationalNumber = Lx1jI.rJZoEBN(this);
        this.internationUserConfig = f.eLbhX59K();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        initView(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (isFinishing() || !this.isInternationalNumber) {
            return;
        }
        InternationalUserConfig internationalUserConfig = this.internationUserConfig;
        if (internationalUserConfig != null ? Intrinsics.areEqual(Boolean.TRUE, internationalUserConfig.getIsTransferToBankDisabled()) : false) {
            String string = getString(KOcix7AQ.p2b_international_user_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            f.zDWsfFRp(this, string);
        }
    }

    @Override // com.paytmbank.walletnew.CiTWua
    public void onSessionTimeOut() {
        P2bListenerProvider.INSTANCE.getP2bInteractionListener().showSessionTimeoutAlert(this, null, null, new PBNetworkCustomError(), false, true);
    }

    @Override // com.paytmbank.walletnew.CiTWua
    public void saveAmountDetails(double amount, double interestAmount, double netPayableAmount, double interestRate, double fixedComission) {
        FUFQHvXg fUFQHvXg = this.mPresenter;
        if (fUFQHvXg != null) {
            fUFQHvXg.saveAmountDetails(amount, interestAmount, interestRate, netPayableAmount, fixedComission);
        }
    }

    @Override // com.paytmbank.walletnew.CiTWua
    public void saveBeneficiaryDetails(String accountNumber, String accountHolderName, String ifsc, boolean isfromBeneficiary, String mBankName, String branchName) {
        FUFQHvXg fUFQHvXg = this.mPresenter;
        if (fUFQHvXg != null) {
            fUFQHvXg.ivfTYNl(accountNumber, accountHolderName, ifsc, isfromBeneficiary, mBankName, branchName);
        }
    }

    public void saveBeneficiaryEntity(BeneficiaryEntity entity) {
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var != null) {
            o7Var.vZ7b2(entity);
        }
    }

    @Override // com.paytmbank.walletnew.CiTWua
    public void showInformatoryPopUp(double interestRate, List<? extends FeeDetailsBreakupList> feeDetailsBreakupLists) {
        FUFQHvXg fUFQHvXg = this.mPresenter;
        String strIvfTYNl = CLofV.ivfTYNl(fUFQHvXg != null ? fUFQHvXg.f() : 0.0d);
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getInterestDisplayedValue(...)");
        if (interestRate != 0.0d) {
            strIvfTYNl = CLofV.ivfTYNl(interestRate);
        }
        CLofV.qLLw0g(this);
        View viewInflate = getLayoutInflater().inflate(UpCEL.p2b_informatory_popup, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this, G3aFYR0.p2bAppBottomSheetDialogTheme);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new LNd998w(bottomSheetBehaviorFrom, this));
        bottomSheetBehaviorFrom.setBottomSheetCallback(new N1vNRFSd(bottomSheetDialog));
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setPeekHeight(Lx1jI.leZeY(this));
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        bottomSheetDialog.show();
        int i10 = IN53Wicu.iv_cross;
        viewInflate.findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: Y8.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomSheetDialog.cancel();
            }
        });
        viewInflate.findViewById(IN53Wicu.tv_i_understand).setOnClickListener(new View.OnClickListener() { // from class: Y8.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomSheetDialog.cancel();
            }
        });
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.tv_info_via_money_transfer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.tv_pop_up_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(IN53Wicu.tv_rbi_guideline);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById4;
        ImageView imageView = (ImageView) viewInflate.findViewById(IN53Wicu.iv_transfer_flow);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(i10);
        imageView2.setColorFilter(imageView2.getContext().getColor(GOEop.icon_dark_medium_emphasis), PorterDuff.Mode.SRC_IN);
        if (feeDetailsBreakupLists == null || feeDetailsBreakupLists.size() <= 1) {
            textView.setText(getString(KOcix7AQ.p2b_interest_charge, strIvfTYNl));
            textView4.setText(getString(KOcix7AQ.p2b_rbi_guideline, strIvfTYNl));
        } else {
            textView.setText(getString(KOcix7AQ.p2b_slab_heading));
            textView4.setText(com.paytmbank.walletnew.utilitycommon.N1vNRFSd.eszJ2B0a.eszJ2B0a(this, feeDetailsBreakupLists));
        }
        textView3.setVisibility(8);
        textView4.setVisibility(0);
        textView2.setVisibility(0);
        imageView.setVisibility(0);
        try {
            int i11 = KOcix7AQ.p2b_recommend_via_money_transfer;
            String string = getString(i11);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SpannableString spannableString = new SpannableString(string);
            String string2 = getString(KOcix7AQ.p2b_money_transfer);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                XbU7b xbU7b = new XbU7b();
                String string3 = getString(i11);
                spannableString.setSpan(xbU7b, iIndexOf$default, string3 != null ? string3.length() : 0, 33);
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            textView2.setText(spannableString);
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.VsPVe
    public void showProgressBar() {
        CLofV.mTWLV(this.mProgressView);
    }
}
