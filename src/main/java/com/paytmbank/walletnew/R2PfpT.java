package com.paytmbank.walletnew;

import X7.bmQ.LXsi;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener;
import com.paytmbank.walletnew.p2b.view.CustomView.CustomAmountTextInputEditText;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.i;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 µ\u00012\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004:\u0002¶\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u0006J\u0015\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J#\u0010&\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0006J\u0019\u0010,\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b,\u0010)J\u001f\u00100\u001a\u00020\t2\u000e\u0010/\u001a\n\u0018\u00010-j\u0004\u0018\u0001`.H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u00020\t2\u000e\u00104\u001a\n\u0018\u000102j\u0004\u0018\u0001`3H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\u0006J#\u00109\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u00010#2\b\u0010+\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b9\u0010'J\u000f\u0010:\u001a\u00020\u001fH\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b<\u0010=J)\u0010C\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010\u0006J\u000f\u0010F\u001a\u00020\tH\u0016¢\u0006\u0004\bF\u0010\u0006J\u0017\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u0016H\u0002¢\u0006\u0004\bH\u0010\u0019J\u000f\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010\u0006J\u0019\u0010K\u001a\u00020\t2\b\u0010J\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bK\u0010)J%\u0010P\u001a\u00020\t2\n\u0010N\u001a\u00060Lj\u0002`M2\b\u0010O\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u001f2\u0006\u0010R\u001a\u00020#H\u0002¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010#2\u0006\u0010U\u001a\u00020#H\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\tH\u0002¢\u0006\u0004\bX\u0010\u0006J\u000f\u0010Y\u001a\u00020\tH\u0002¢\u0006\u0004\bY\u0010\u0006J\u000f\u0010Z\u001a\u00020\tH\u0002¢\u0006\u0004\bZ\u0010\u0006J\u0019\u0010]\u001a\u00020\t2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\tH\u0002¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020\tH\u0002¢\u0006\u0004\b`\u0010\u0006J\u000f\u0010a\u001a\u00020\tH\u0002¢\u0006\u0004\ba\u0010\u0006R\u0018\u0010d\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010gR\u0018\u0010n\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010gR\u0018\u0010p\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010gR\u0018\u0010r\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010gR\u0018\u0010t\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010gR\u0018\u0010v\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010gR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010yR\u0018\u0010\u007f\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008d\u0001\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010gR\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010~R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0097\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010~R!\u0010\u009a\u0001\u001a\n\u0018\u000102j\u0004\u0018\u0001`38\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010©\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001a\u0010«\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010~R\u0018\u0010¯\u0001\u001a\u00030¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010±\u0001\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010=R\u0017\u0010´\u0001\u001a\u00020\t8BX\u0082\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001¨\u0006·\u0001"}, d2 = {"Lcom/paytmbank/walletnew/R2PfpT;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/FYcTlQb;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "v", "onClick", "showProgressBar", "hideProgressBar", "", "value", "b", "(Z)V", "", "mMinP2BAmount", "mMaxP2BAmount", "rxiMtKDl", "(Ljava/lang/String;Ljava/lang/String;)V", "u4hrVG5i", "(Ljava/lang/String;)V", "onWalletLimitSuccess", "errorMsg", "d", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "ax4dV", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Lcom/paytmbank/walletnew/PxxW8Q1;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRP2BStatus;", "mP2BStatus", "oFBLnx7", "(Lcom/paytmbank/walletnew/PxxW8Q1;)V", "t", "titleText", "xtDvlagA", "c", "()Z", "q", "()Ljava/lang/String;", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "onStart", "contextpassed", "zECWbFJ", "k1LND7E1", "offerText", "y2LsG", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "combinedofferText", "deeplink", "ncaY0ovd", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "showOfferTextKey", "xdu68", "(Ljava/lang/String;)Z", "offerTextkey", "cHqesYC", "(Ljava/lang/String;)Ljava/lang/String;", "wPmIc", "lF33E", "dxmdhl6", "", "amount", "yhZm6", "(Ljava/lang/CharSequence;)V", "fNlKEW8", "mEx3H", "ekiPo", "njNibPNp", "Landroid/content/Context;", "mContext", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "mTVCashBack", "gmzPK", "mTvNetPayable", "zYD7SXW6", "mTxtNetPayableFee", "xINpNt2d", "mTvFeeLabel", "fdmP9GD", "mTvFeeDescription", "vskcqLTQ", "mTvSendMoneyHeader", "pz7TsV", "mBtnProceed", "dNE3s", "mTvRupeePrefix", "Landroid/widget/RelativeLayout;", "i2VlO", "Landroid/widget/RelativeLayout;", "mLlp2bNetPayable", "zigsCJW", "mLlp2bNetPayableFee", "ca3iT", "Ljava/lang/String;", "interestRate", "Lcom/paytmbank/walletnew/p2b/view/CustomView/CustomAmountTextInputEditText;", "bBHqyf", "Lcom/paytmbank/walletnew/p2b/view/CustomView/CustomAmountTextInputEditText;", "mEtAmount", "Lcom/airbnb/lottie/LottieAnimationView;", "xnFvJEz", "Lcom/airbnb/lottie/LottieAnimationView;", "mProgressView", "Lcom/paytmbank/walletnew/ELNnP;", "cOkM2", "Lcom/paytmbank/walletnew/ELNnP;", "mPresenter", "sRtu3PUY", "tvError", "ytgMq", "Landroid/view/View;", "lineView", "lw3QOa", "mRupeePrefix", "qLTwSRg", "Ljava/lang/Boolean;", "isViaCC", "kEFka3", "mAmountFromBundle", "nhkrxQ", "Lcom/paytmbank/walletnew/PxxW8Q1;", AddMoneyGTMConstants.KEY_P2B_STATUS, "Lcom/paytmbank/walletnew/CiTWua;", "gzG2nSGx", "Lcom/paytmbank/walletnew/CiTWua;", "mListener", "Lcom/paytmbank/walletnew/o7;", "aunfN", "Lcom/paytmbank/walletnew/o7;", "beneficiaryViewModel", "Landroid/widget/FrameLayout;", "lxTJQA", "Landroid/widget/FrameLayout;", "mRvSF", "c7YX1WU9", "Z", "isp2BBlockEnabled", "unpHX", "maxP2bBlockAmount", "Landroid/text/TextWatcher;", "jac3rpKK", "Landroid/text/TextWatcher;", "textWatcherAmount", "eLbhX59K", "amountEntered", "catQJwg", "()Lkotlin/Unit;", "commisionDetailAndValidateTransaction", "egwiL", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class R2PfpT extends W8ZYB implements View.OnClickListener, FYcTlQb {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public o7 beneficiaryViewModel;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public CustomAmountTextInputEditText mEtAmount;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isp2BBlockEnabled;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ELNnP mPresenter;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String interestRate;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mTvRupeePrefix;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mTvFeeDescription;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mTvNetPayable;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public CiTWua mListener;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public RelativeLayout mLlp2bNetPayable;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String mAmountFromBundle;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String mRupeePrefix;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public FrameLayout mRvSF;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public PxxW8Q1 p2bStatus;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mBtnProceed;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView tvError;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public String maxP2bBlockAmount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTVCashBack;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mTvSendMoneyHeader;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mTvFeeLabel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public LottieAnimationView mProgressView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public View lineView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mTxtNetPayableFee;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public RelativeLayout mLlp2bNetPayableFee;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Boolean isViaCC = Boolean.FALSE;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final TextWatcher textWatcherAmount = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextView.OnEditorActionListener {
        public AAnYcst() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v10, int i10, KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(v10, "v");
            if (i10 != 5) {
                return false;
            }
            R2PfpT.this.ekiPo();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ClickableSpan {
        public final /* synthetic */ String vo5p9AUA;

        public LNd998w(String str) {
            this.vo5p9AUA = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            if (R2PfpT.this.getContext() == null || TextUtils.isEmpty(this.vo5p9AUA)) {
                return;
            }
            IP2bInteractionListener p2bInteractionListener = P2bListenerProvider.INSTANCE.getP2bInteractionListener();
            Context context = R2PfpT.this.getContext();
            String str = this.vo5p9AUA;
            Intrinsics.checkNotNull(str);
            p2bInteractionListener.fireDeplink(context, str);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(R2PfpT.this.getResources().getColor(GOEop.p2b_blue));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.R2PfpT$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final R2PfpT eszJ2B0a(boolean z10, String str, PxxW8Q1 pxxW8Q1) {
            R2PfpT r2PfpT = new R2PfpT();
            Bundle bundle = new Bundle();
            bundle.putBoolean(DbVfpSJ.rjljd6i, z10);
            bundle.putString(DbVfpSJ.eszJ2B0a, str);
            bundle.putSerializable(DbVfpSJ.n84TFkA9, pxxW8Q1);
            r2PfpT.setArguments(bundle);
            return r2PfpT;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
            if (R2PfpT.this.getContext() != null) {
                if (TextUtils.isEmpty(s10.toString())) {
                    TextView textView = R2PfpT.this.mTvRupeePrefix;
                    if (textView != null) {
                        Context context = R2PfpT.this.getContext();
                        Intrinsics.checkNotNull(context);
                        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.p2b_edittext_hint_color));
                    }
                } else {
                    TextView textView2 = R2PfpT.this.mTvRupeePrefix;
                    if (textView2 != null) {
                        Context context2 = R2PfpT.this.getContext();
                        Intrinsics.checkNotNull(context2);
                        textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, GOEop.p2b_black));
                    }
                }
            }
            TextView textView3 = R2PfpT.this.tvError;
            if (textView3 != null) {
                textView3.setText("");
            }
            View view = R2PfpT.this.lineView;
            Intrinsics.checkNotNull(view);
            view.setBackgroundColor(R2PfpT.this.getResources().getColor(GOEop.p2b_blue));
            R2PfpT r2PfpT = R2PfpT.this;
            ELNnP eLNnP = r2PfpT.mPresenter;
            Intrinsics.checkNotNull(eLNnP);
            r2PfpT.yhZm6(eLNnP.f(s10.toString()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    private final void a(View view) {
        androidx.lifecycle.AfGFIA afGFIAT6NhO2;
        this.mProgressView = (LottieAnimationView) view.findViewById(IN53Wicu.lav_progress);
        this.mTVCashBack = (TextView) view.findViewById(IN53Wicu.tv_offer_text);
        TextView textView = (TextView) view.findViewById(IN53Wicu.btn_proceed);
        this.mBtnProceed = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        CustomAmountTextInputEditText customAmountTextInputEditText = (CustomAmountTextInputEditText) view.findViewById(IN53Wicu.et_amount);
        this.mEtAmount = customAmountTextInputEditText;
        if (customAmountTextInputEditText != null) {
            customAmountTextInputEditText.setPrefix("");
        }
        CustomAmountTextInputEditText customAmountTextInputEditText2 = this.mEtAmount;
        if (customAmountTextInputEditText2 != null) {
            customAmountTextInputEditText2.setMaxDigitsBeforeDecimalPoint(5);
        }
        this.mTvRupeePrefix = (TextView) view.findViewById(IN53Wicu.tv_rupee_prefix);
        this.mLlp2bNetPayable = (RelativeLayout) view.findViewById(IN53Wicu.lyt_p2b_net_payable);
        this.mTvNetPayable = (TextView) view.findViewById(IN53Wicu.txt_p2b_net_payable);
        this.mLlp2bNetPayableFee = (RelativeLayout) view.findViewById(IN53Wicu.lyt_p2b_fee);
        this.mTxtNetPayableFee = (TextView) view.findViewById(IN53Wicu.txt_p2b_fee);
        this.tvError = (TextView) view.findViewById(IN53Wicu.tv_error);
        this.lineView = view.findViewById(IN53Wicu.line);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(IN53Wicu.sf_fl);
        this.mRvSF = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        TextView textView2 = this.mTVCashBack;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        this.mTvFeeLabel = (TextView) view.findViewById(IN53Wicu.tv_fee_with_rate);
        CustomAmountTextInputEditText customAmountTextInputEditText3 = this.mEtAmount;
        if (customAmountTextInputEditText3 != null) {
            customAmountTextInputEditText3.setImeOptions(5);
        }
        CustomAmountTextInputEditText customAmountTextInputEditText4 = this.mEtAmount;
        if (customAmountTextInputEditText4 != null) {
            customAmountTextInputEditText4.setOnEditorActionListener(new AAnYcst());
        }
        this.mTvFeeDescription = (TextView) view.findViewById(IN53Wicu.tv_fee_charges_description);
        CustomAmountTextInputEditText customAmountTextInputEditText5 = this.mEtAmount;
        if (customAmountTextInputEditText5 != null) {
            customAmountTextInputEditText5.setOnClickListener(this);
        }
        this.mTvSendMoneyHeader = (TextView) view.findViewById(IN53Wicu.tv_send_money_header);
        wPmIc();
        ELNnP eLNnP = this.mPresenter;
        Intrinsics.checkNotNull(eLNnP);
        eLNnP.oyaOvpOs(this.p2bStatus);
        CustomAmountTextInputEditText customAmountTextInputEditText6 = this.mEtAmount;
        if (customAmountTextInputEditText6 != null) {
            customAmountTextInputEditText6.requestFocus();
        }
        CLofV.yxejkub(this.mEtAmount, getActivity());
        o7 o7Var = this.beneficiaryViewModel;
        Intrinsics.checkNotNull(o7Var);
        o7Var.fxjjp3L().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.P8DuKw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return R2PfpT.oBgel(this.njNibPNp, (Pair) obj);
            }
        }));
        o7 o7Var2 = this.beneficiaryViewModel;
        if (o7Var2 == null || (afGFIAT6NhO2 = o7Var2.t6NhO2()) == null) {
            return;
        }
        afGFIAT6NhO2.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: com.paytmbank.walletnew.UhAhsJN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return R2PfpT.oXxpXY(this.njNibPNp, (String) obj);
            }
        }));
    }

    public static final void kizXFy(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public static final void nZA6mbkU(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    public static final Unit oBgel(R2PfpT r2PfpT, Pair homeResponseResource) {
        Intrinsics.checkNotNullParameter(homeResponseResource, "homeResponseResource");
        if (r2PfpT.getActivity() != null) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            FragmentActivity activity = r2PfpT.getActivity();
            Intrinsics.checkNotNull(activity);
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FrameLayout frameLayout = r2PfpT.mRvSF;
            Intrinsics.checkNotNull(frameLayout);
            Object first = homeResponseResource.getFirst();
            Intrinsics.checkNotNull(first);
            o5z56vt6.eszJ2B0a(supportFragmentManager, frameLayout, (List) first, "P2B_landing", (StoreFrontGAHandler) homeResponseResource.getSecond());
        }
        return Unit.INSTANCE;
    }

    public static final Unit oXxpXY(R2PfpT r2PfpT, String str) {
        r2PfpT.y2LsG(str);
        return Unit.INSTANCE;
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void ax4dV(PBNetworkCustomError error) {
        com.paytmbank.walletnew.utilitycommon.N1vNRFSd.eszJ2B0a.aXYSYCVY(getActivity(), error, SendMoneyToBankActivity.class.getCanonicalName(), null, Boolean.FALSE, false, true);
    }

    public final void b(boolean value) {
        TextView textView = this.mBtnProceed;
        if (textView != null) {
            textView.setEnabled(value);
        }
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsp2BBlockEnabled() {
        return this.isp2BBlockEnabled;
    }

    public final String cHqesYC(String offerTextkey) {
        return P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM(offerTextkey);
    }

    public final Unit catQJwg() {
        if (CLofV.jAM6dcNA(getContext())) {
            ELNnP eLNnP = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP);
            ELNnP eLNnP2 = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP2);
            CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
            Intrinsics.checkNotNull(customAmountTextInputEditText);
            Editable text = customAmountTextInputEditText.getText();
            Objects.requireNonNull(text);
            eLNnP.d(eLNnP2.f(String.valueOf(text)));
        } else {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void d(String errorMsg) {
        String string = getString(KOcix7AQ.p2b_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(KOcix7AQ.p2b_default_error);
        if (TextUtils.isEmpty(errorMsg)) {
            errorMsg = string2;
        }
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getContext());
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMsg);
        jmXmcSi.eLbhX59K(-1, getString(KOcix7AQ.p2b_ok), new View.OnClickListener() { // from class: com.paytmbank.walletnew.ILk3jY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                R2PfpT.kizXFy(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    public final void dxmdhl6() {
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        customAmountTextInputEditText.addTextChangedListener(this.textWatcherAmount);
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public String eLbhX59K() {
        ELNnP eLNnP = this.mPresenter;
        Intrinsics.checkNotNull(eLNnP);
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        return eLNnP.f(String.valueOf(customAmountTextInputEditText.getText()));
    }

    public final void ekiPo() {
        PBNetworkCustomError pBNetworkCustomErrorAXYSYCVY;
        PBNetworkResponse pBNetworkResponse;
        int i10;
        androidx.lifecycle.AfGFIA afGFIAHk3cm;
        o7 o7Var = this.beneficiaryViewModel;
        L6ItbIS l6ItbIS = (o7Var == null || (afGFIAHk3cm = o7Var.hk3cm()) == null) ? null : (L6ItbIS) afGFIAHk3cm.getValue();
        Intrinsics.checkNotNull(l6ItbIS);
        if (l6ItbIS == null || l6ItbIS.eLbhX59K() == null || l6ItbIS.eLbhX59K() != BhxfkcI.ERROR || (pBNetworkCustomErrorAXYSYCVY = l6ItbIS.aXYSYCVY()) == null || (pBNetworkResponse = pBNetworkCustomErrorAXYSYCVY.networkResponse) == null || !((i10 = pBNetworkResponse.statusCode) == 401 || i10 == 403 || i10 == 410)) {
            k1LND7E1();
            return;
        }
        CiTWua ciTWua = this.mListener;
        if (ciTWua != null) {
            ciTWua.onSessionTimeOut();
        }
    }

    public final void fNlKEW8() {
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        String stringfromGTM = companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
        IP2bInteractionListener p2bInteractionListener = companion.getP2bInteractionListener();
        Context context = getContext();
        String source = SendMoneyToBankActivity.INSTANCE.getSource();
        ELNnP eLNnP = this.mPresenter;
        Intrinsics.checkNotNull(eLNnP);
        p2bInteractionListener.sendGTMEvents(context, "P2B", "Amount_entered", "Proceed_clicked", source, String.valueOf(eLNnP.d()), "p2b", stringfromGTM);
        CiTWua ciTWua = this.mListener;
        if (ciTWua != null) {
            ELNnP eLNnP2 = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP2);
            double d10 = eLNnP2.d();
            ELNnP eLNnP3 = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP3);
            double dC = eLNnP3.c();
            ELNnP eLNnP4 = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP4);
            double dH = eLNnP4.h();
            ELNnP eLNnP5 = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP5);
            double dL = eLNnP5.l();
            ELNnP eLNnP6 = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP6);
            ciTWua.saveAmountDetails(d10, dC, dH, dL, eLNnP6.a());
        }
        CiTWua ciTWua2 = this.mListener;
        if (ciTWua2 != null) {
            ciTWua2.addBeneficiaryListFragment();
        }
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void hideProgressBar() {
        CLofV.bsO5Vo(this.mProgressView);
        b(true);
    }

    public final void k1LND7E1() {
        CLofV.qLLw0g(getActivity());
        ELNnP eLNnP = this.mPresenter;
        Intrinsics.checkNotNull(eLNnP);
        if (!eLNnP.k()) {
            Toast.makeText(getActivity(), getString(KOcix7AQ.p2b_please_wait_p2b_status), 0).show();
            return;
        }
        ELNnP eLNnP2 = this.mPresenter;
        Intrinsics.checkNotNull(eLNnP2);
        ELNnP eLNnP3 = this.mPresenter;
        Intrinsics.checkNotNull(eLNnP3);
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        if (eLNnP2.eTQUrp(eLNnP3.f(String.valueOf(customAmountTextInputEditText.getText())))) {
            catQJwg();
        }
    }

    public final void lF33E() {
        TextView textView;
        PxxW8Q1 pxxW8Q1 = this.p2bStatus;
        if (pxxW8Q1 == null || pxxW8Q1.a() == null) {
            return;
        }
        PxxW8Q1 pxxW8Q2 = this.p2bStatus;
        CkUmZ9 ckUmZ9A = pxxW8Q2 != null ? pxxW8Q2.a() : null;
        Intrinsics.checkNotNull(ckUmZ9A);
        if (ckUmZ9A != null) {
            String strA = ckUmZ9A.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getFeeDescriptionText(...)");
            if (TextUtils.isEmpty(strA) || (textView = this.mTvFeeDescription) == null) {
                return;
            }
            textView.setText(strA);
        }
    }

    public final void mEx3H() {
        if (!CLofV.jAM6dcNA(getContext())) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
            return;
        }
        Boolean bool = this.isViaCC;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                i.eszJ2B0a.qLLw0g(getContext(), DbVfpSJ.uTIfLNK0, DbVfpSJ.uYRSwDm, DbVfpSJ.yxejkub, null);
                ELNnP eLNnP = this.mPresenter;
                Intrinsics.checkNotNull(eLNnP);
                ELNnP eLNnP2 = this.mPresenter;
                Intrinsics.checkNotNull(eLNnP2);
                double dH = eLNnP2.h();
                ELNnP eLNnP3 = this.mPresenter;
                Intrinsics.checkNotNull(eLNnP3);
                eLNnP.eLbhX59K(dH, eLNnP3.d());
                return;
            }
        }
        if (this.mListener != null) {
            fNlKEW8();
        }
    }

    public final void ncaY0ovd(StringBuilder combinedofferText, String deeplink) {
        try {
            String string = combinedofferText.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SpannableString spannableString = new SpannableString(string);
            String string2 = getString(KOcix7AQ.know_more_cash_back_p2b);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                spannableString.setSpan(new LNd998w(deeplink), iIndexOf$default, string.length(), 33);
                TextView textView = this.mTVCashBack;
                if (textView != null) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
            TextView textView2 = this.mTVCashBack;
            if (textView2 != null) {
                textView2.setText(spannableString);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void oFBLnx7(PxxW8Q1 mP2BStatus) {
        mEx3H();
        o7 o7Var = this.beneficiaryViewModel;
        if (o7Var != null) {
            o7Var.wsnPLH(mP2BStatus);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mContext = context;
        if (context instanceof CiTWua) {
            this.mListener = (CiTWua) context;
        }
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.isViaCC = arguments != null ? Boolean.valueOf(arguments.getBoolean(DbVfpSJ.rjljd6i)) : null;
            Bundle arguments2 = getArguments();
            this.mAmountFromBundle = arguments2 != null ? arguments2.getString(DbVfpSJ.eszJ2B0a) : null;
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable(DbVfpSJ.n84TFkA9) : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBP2BStatus");
            this.p2bStatus = (PxxW8Q1) serializable;
        }
        Context context2 = this.mContext;
        if (context2 != null) {
            Intrinsics.checkNotNull(context2);
            zECWbFJ(context2);
            com.paytmbank.walletnew.p2b.data.source.MY3jR.C1292MY3jR c1292MY3jR = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp;
            Context context3 = this.mContext;
            Intrinsics.checkNotNull(context3);
            com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jREszJ2B0a = c1292MY3jR.eszJ2B0a(context3);
            Boolean bool = this.isViaCC;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            String name = R2PfpT.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            QUO1U quo1u = new QUO1U(this, mY3jREszJ2B0a, zBooleanValue, name);
            this.mPresenter = quo1u;
            Intrinsics.checkNotNull(quo1u);
            quo1u.start();
        }
        ELNnP eLNnP = this.mPresenter;
        Intrinsics.checkNotNull(eLNnP);
        this.interestRate = CLofV.ivfTYNl(eLNnP.l());
        Boolean bool2 = this.isViaCC;
        if (bool2 != null) {
            Intrinsics.checkNotNull(bool2);
            if (bool2.booleanValue()) {
                i.eszJ2B0a.qLLw0g(getContext(), DbVfpSJ.rtsRj, null, null, null);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == IN53Wicu.btn_proceed) {
            ekiPo();
            return;
        }
        if (id2 != IN53Wicu.et_amount || (bool = this.isViaCC) == null) {
            return;
        }
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            i.eszJ2B0a.qLLw0g(getContext(), DbVfpSJ.uTIfLNK0, DbVfpSJ.uYRSwDm, DbVfpSJ.mTWLV, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mRupeePrefix = getString(KOcix7AQ.p2b_rupee_prefix);
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if ((activity != null ? activity.getApplication() : null) != null) {
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                androidx.lifecycle.KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = androidx.lifecycle.KpPYc30.MY3jR.Companion;
                FragmentActivity activity3 = getActivity();
                Application application = activity3 != null ? activity3.getApplication() : null;
                Intrinsics.checkNotNull(application);
                this.beneficiaryViewModel = (o7) new androidx.lifecycle.KpPYc30(activity2, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(o7.class);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.p2b_fragment_send_money_to_bank, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ELNnP eLNnP = this.mPresenter;
        if (eLNnP != null) {
            Intrinsics.checkNotNull(eLNnP);
            eLNnP.destroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mListener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void onWalletLimitSuccess() {
        if (this.mListener != null) {
            fNlKEW8();
        }
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    /* JADX INFO: renamed from: q, reason: from getter */
    public String getMaxP2bBlockAmount() {
        return this.maxP2bBlockAmount;
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void rxiMtKDl(String mMinP2BAmount, String mMaxP2BAmount) {
        String str = p497q7.Lx1jI.gA0EO(mMinP2BAmount) + getString(KOcix7AQ.p2b_wallet_p2b_amount_error_part_2) + p497q7.Lx1jI.gA0EO(mMaxP2BAmount);
        TextView textView = this.tvError;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.p2b_wallet_p2b_amount_error_part_1, str));
        }
        View view = this.lineView;
        Intrinsics.checkNotNull(view);
        view.setBackgroundColor(getResources().getColor(GOEop.p2b_error));
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        ViewParent parent = customAmountTextInputEditText.getParent();
        CustomAmountTextInputEditText customAmountTextInputEditText2 = this.mEtAmount;
        parent.requestChildFocus(customAmountTextInputEditText2, customAmountTextInputEditText2);
        CustomAmountTextInputEditText customAmountTextInputEditText3 = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText3);
        customAmountTextInputEditText3.requestFocus();
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TYPE, Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_SEND);
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TEXT, getString(KOcix7AQ.p2b_wallet_ifsc_code_error));
            if (getContext() != null) {
                i iVar = i.eszJ2B0a;
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                Boolean bool = this.isViaCC;
                iVar.yxejkub(context, map, bool != null ? bool.booleanValue() : false);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void showProgressBar() {
        CLofV.mTWLV(this.mProgressView);
        b(false);
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void t() {
        xtDvlagA(getString(KOcix7AQ.p2b_invalid_txn_title_text), getString(KOcix7AQ.p2b_invalid_txn_error_msg));
    }

    @Override // com.paytmbank.walletnew.FYcTlQb
    public void u4hrVG5i(String value) {
        try {
            this.interestRate = CLofV.ivfTYNl(Double.valueOf(value).doubleValue());
        } catch (Exception unused) {
            this.interestRate = value;
        }
        lF33E();
        TextView textView = this.mTvFeeLabel;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.p2b_fee_with_interest_new, this.interestRate));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public final void wPmIc() {
        TextView textView;
        Boolean bool = this.isViaCC;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                TextView textView2 = this.mTvSendMoneyHeader;
                if (textView2 != null) {
                    textView2.setText(getString(KOcix7AQ.p2b_enter_amount_title_via_cc));
                }
            } else {
                textView = this.mTvSendMoneyHeader;
                if (textView != null) {
                    textView.setText(getString(KOcix7AQ.p2b_enter_amount_title));
                }
            }
        } else {
            textView = this.mTvSendMoneyHeader;
            if (textView != null) {
                textView.setText(getString(KOcix7AQ.p2b_enter_amount_title));
            }
        }
        lF33E();
        TextView textView3 = this.mTvFeeLabel;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.p2b_fee_with_interest_new, this.interestRate));
        }
        dxmdhl6();
        if (TextUtils.isEmpty(this.mAmountFromBundle)) {
            return;
        }
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        customAmountTextInputEditText.setText(this.mAmountFromBundle);
    }

    public final boolean xdu68(String showOfferTextKey) {
        return P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBooleanFromGtm(showOfferTextKey, true);
    }

    public void xtDvlagA(String titleText, String errorMsg) {
        if (!isAdded() || requireActivity().isFinishing()) {
            return;
        }
        String string = getString(KOcix7AQ.p2b_error_title);
        if (TextUtils.isEmpty(titleText)) {
            titleText = string;
        }
        String string2 = getString(KOcix7AQ.p2b_default_error);
        if (TextUtils.isEmpty(errorMsg)) {
            errorMsg = string2;
        }
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getContext());
        jmXmcSi.setTitle(titleText);
        jmXmcSi.zDWsfFRp(errorMsg);
        jmXmcSi.eLbhX59K(-1, getString(KOcix7AQ.p2b_ok), new View.OnClickListener() { // from class: com.paytmbank.walletnew.Ds25C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                R2PfpT.nZA6mbkU(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    public final void yhZm6(CharSequence amount) {
        if (TextUtils.isEmpty(amount)) {
            return;
        }
        try {
            ELNnP eLNnP = this.mPresenter;
            Intrinsics.checkNotNull(eLNnP);
            eLNnP.b(String.valueOf(amount));
        } catch (NumberFormatException unused) {
        }
    }

    public final void zECWbFJ(Context contextpassed) {
        if (contextpassed == null) {
            return;
        }
        p497q7.Lx1jI.aNB31q(contextpassed);
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().getStringfromGTM("p2bLimitCheckEnabledVersion_Android");
        System.out.getClass();
        System.out.getClass();
        this.maxP2bBlockAmount = companion.getP2bInteractionListener().getStringfromGTM("p2bMaxTransactionAmount_Android");
        System.out.getClass();
    }

    public final void y2LsG(String offerText) {
        StringBuilder sb2 = new StringBuilder();
        boolean zXdu68 = xdu68("shouldShowP2bOfferText1");
        boolean zXdu69 = xdu68("shouldShowP2bOfferText2");
        boolean zXdu610 = xdu68("shouldShowP2bKnowMore");
        String strCHqesYC = cHqesYC(LXsi.GlJWwWfoS);
        if (!zXdu68 || TextUtils.isEmpty(offerText)) {
            return;
        }
        sb2.append(offerText);
        sb2.append(". ");
        if (zXdu69 && !TextUtils.isEmpty(strCHqesYC)) {
            sb2.append(strCHqesYC);
            sb2.append(". ");
        }
        if (zXdu610 && !TextUtils.isEmpty(sb2)) {
            sb2.append(getString(KOcix7AQ.know_more_cash_back_p2b));
            ncaY0ovd(sb2, cHqesYC("knowMoreOfferDeeplinkP2B"));
        } else {
            TextView textView = this.mTVCashBack;
            if (textView != null) {
                textView.setText(sb2.toString());
            }
        }
    }
}
