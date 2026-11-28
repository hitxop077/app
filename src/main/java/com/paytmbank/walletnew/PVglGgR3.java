package com.paytmbank.walletnew;

import android.R;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.p2b.view.CustomView.P2BOTPPasteEditText;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.i;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ³\u00012\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004:\u0002´\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0006J-\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b\n\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b+\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b,\u0010*J\u0011\u0010-\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b-\u0010*J\u001f\u00101\u001a\u00020\t2\u000e\u00100\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b4\u0010\u0010J\u001f\u00105\u001a\u00020\t2\u000e\u00100\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/H\u0016¢\u0006\u0004\b5\u00102J\u001f\u00109\u001a\u00020\t2\u000e\u00108\u001a\n\u0018\u000106j\u0004\u0018\u0001`7H\u0016¢\u0006\u0004\b9\u0010:J-\u0010=\u001a\u00020\t2\u0012\u00100\u001a\u000e\u0018\u00010;R\u000206j\u0004\u0018\u0001`<2\b\u00103\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ)\u0010J\u001a\u00020\t2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0019\u0010M\u001a\u0004\u0018\u00010L2\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010\u0006J\u0017\u0010R\u001a\u00020\t2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\t2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bT\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010WR\u0018\u0010_\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R\u0018\u0010e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010^R\u0018\u0010g\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010^R\u0018\u0010i\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010^R\u0018\u0010k\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010^R\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010nR\u0018\u0010v\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010uR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010WR\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R,\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R#\u0010 \u0001\u001a\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¨\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0016\u0010²\u0001\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010*¨\u0006µ\u0001"}, d2 = {"Lcom/paytmbank/walletnew/PVglGgR3;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/F0vTb;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "q", "", "errorMsg", "showErrorDialog", "(Ljava/lang/String;)V", "Landroid/widget/EditText;", "passcodeView", "previousPasscodeView", "wPmIc", "(Landroid/widget/EditText;Landroid/widget/EditText;)V", "f", "s", "r", "message", "b", "d", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "v", "onClick", "", "value", "(Z)V", "kizXFy", "()Ljava/lang/String;", "yhZm6", "zQo6G", "ncaY0ovd", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "pv6OM", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "referenceNumber", "ixFdeR", "xAepMXB", "Lcom/paytmbank/walletnew/J40qTdSw;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRAddBeneficiary;", "addBeneficiary", "dalcauvV", "(Lcom/paytmbank/walletnew/J40qTdSw;)V", "Lcom/paytmbank/walletnew/J40qTdSw$RFQ3AA8;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRAddBeneficiarySubError;", "sKXAQ1t", "(Lcom/paytmbank/walletnew/J40qTdSw$RFQ3AA8;Ljava/lang/String;)V", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/app/Dialog;", "lF33E", "(Landroid/content/Context;)Landroid/app/Dialog;", "onDestroy", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "Landroid/widget/TextView;", "njNibPNp", "Landroid/widget/TextView;", "mResendOtp", "vo5p9AUA", "mTvOtpError", "gmzPK", "mProceed", "zYD7SXW6", "Ljava/lang/String;", "mAccountNumber", "xINpNt2d", "mAccountHolderName", "fdmP9GD", "mIfsc", "vskcqLTQ", "mBankName", "pz7TsV", "mBranchName", "dNE3s", "mAmount", "i2VlO", "mReferenceId", "", "zigsCJW", "Ljava/lang/Double;", "mFixedCommission", "ca3iT", "mFloatCommissionRate", "bBHqyf", p497q7.SFMiYa.URL_TYPE_FEE_LOWER_CASE, "xnFvJEz", "Ljava/lang/Boolean;", "isFromBeneficiaryList", "cOkM2", "isSelf", "sRtu3PUY", "isViaCC", "Lcom/paytmbank/walletnew/X6H9XP;", "ytgMq", "Lcom/paytmbank/walletnew/X6H9XP;", "mPresenter", "lw3QOa", "Landroid/app/Dialog;", "progressdialog", "Lcom/paytmbank/walletnew/CiTWua;", "qLTwSRg", "Lcom/paytmbank/walletnew/CiTWua;", "mListener", "Landroid/widget/ImageView;", "kEFka3", "Landroid/widget/ImageView;", "ivCross", "nhkrxQ", "mTvOtpSentTo", "Lcom/paytmbank/walletnew/o7;", "gzG2nSGx", "Lcom/paytmbank/walletnew/o7;", "viewModel", "Landroid/widget/RelativeLayout;", "aunfN", "Landroid/widget/RelativeLayout;", "rlLoader", "Lcom/airbnb/lottie/LottieAnimationView;", "lxTJQA", "Lcom/airbnb/lottie/LottieAnimationView;", "getProgress", "()Lcom/airbnb/lottie/LottieAnimationView;", "setProgress", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "progress", "", "Lcom/paytmbank/walletnew/p2b/view/CustomView/P2BOTPPasteEditText;", "c7YX1WU9", "[Lcom/paytmbank/walletnew/p2b/view/CustomView/P2BOTPPasteEditText;", "otpEditViewsArr", "Lcom/paytmbank/walletnew/p2b/view/CustomView/P2BOTPPasteEditText$MY3jR;", "unpHX", "Lcom/paytmbank/walletnew/p2b/view/CustomView/P2BOTPPasteEditText$MY3jR;", "otpListner", "Landroid/view/View$OnFocusChangeListener;", "jac3rpKK", "Landroid/view/View$OnFocusChangeListener;", "onFocusChangeListener", "Landroid/view/View$OnKeyListener;", "egwiL", "Landroid/view/View$OnKeyListener;", "onDeleteKeyListener", "Landroid/text/TextWatcher;", "hPPIn", "Landroid/text/TextWatcher;", "textWatcher1", "eKMa02P", "otp", "tEbMphw", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PVglGgR3 extends OkJT6HP implements View.OnClickListener, F0vTb {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public RelativeLayout rlLoader;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Double fee;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public P2BOTPPasteEditText[] otpEditViewsArr;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public Boolean isSelf;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Double mFloatCommissionRate;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String mAmount;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final View.OnKeyListener onDeleteKeyListener;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String mIfsc;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mProceed;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public o7 viewModel;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final TextWatcher textWatcher1;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mReferenceId;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final View.OnFocusChangeListener onFocusChangeListener;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public ImageView ivCross;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public Dialog progressdialog;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public LottieAnimationView progress;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView mTvOtpSentTo;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextView mResendOtp;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mBranchName;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public CiTWua mListener;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Boolean isViaCC;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final P2BOTPPasteEditText.MY3jR otpListner;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTvOtpError;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String mBankName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mAccountHolderName;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Boolean isFromBeneficiaryList;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public X6H9XP mPresenter;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mAccountNumber;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Double mFixedCommission;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DialogInterface.OnShowListener {
        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Window window = ((BottomSheetDialog) dialog).getWindow();
            View viewFindViewById = window != null ? window.findViewById(g13xi.W7Cnq5.design_bottom_sheet) : null;
            Intrinsics.checkNotNull(viewFindViewById);
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.PVglGgR3$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PVglGgR3 eszJ2B0a(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, double d10, String str7, Double d11, Double d12, boolean z10, String str8, boolean z11) {
            PVglGgR3 pVglGgR3 = new PVglGgR3();
            Bundle bundle = new Bundle();
            bundle.putString(DbVfpSJ.ivfTYNl, str);
            bundle.putString(DbVfpSJ.osx7Pl0E, str2);
            bundle.putString(DbVfpSJ.dUI84, str3);
            bundle.putBoolean(DbVfpSJ.oZ7qYn, bool != null ? bool.booleanValue() : false);
            bundle.putString("bank_name", str5);
            bundle.putString("branch_name", str6);
            bundle.putString(DbVfpSJ.eszJ2B0a, str7);
            bundle.putDouble(DbVfpSJ.aXYSYCVY, d10);
            bundle.putDouble(DbVfpSJ.zDWsfFRp, d12 != null ? d12.doubleValue() : 0.0d);
            bundle.putDouble("fixed_commision", d11 != null ? d11.doubleValue() : 0.0d);
            bundle.putBoolean(DbVfpSJ.rjljd6i, z10);
            bundle.putString(DbVfpSJ.zPJpxWz, str8);
            bundle.putBoolean("is_self", z11);
            pVglGgR3.setArguments(bundle);
            return pVglGgR3;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            PVglGgR3.this.d();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    public PVglGgR3() {
        Double dValueOf = Double.valueOf(0.0d);
        this.mFixedCommission = dValueOf;
        this.mFloatCommissionRate = dValueOf;
        this.fee = dValueOf;
        Boolean bool = Boolean.FALSE;
        this.isFromBeneficiaryList = bool;
        this.isSelf = bool;
        this.isViaCC = bool;
        this.otpListner = new P2BOTPPasteEditText.MY3jR() { // from class: com.paytmbank.walletnew.C6iQI65
            @Override // com.paytmbank.walletnew.p2b.view.CustomView.P2BOTPPasteEditText.MY3jR
            public final void a(String str) {
                PVglGgR3.oBgel(this.eszJ2B0a, str);
            }
        };
        this.onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.paytmbank.walletnew.LrtrOw
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                PVglGgR3.oXxpXY(this.njNibPNp, view, z10);
            }
        };
        this.onDeleteKeyListener = new View.OnKeyListener() { // from class: com.paytmbank.walletnew.Vlp4RNy
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return PVglGgR3.tGEOvI2(this.njNibPNp, view, i10, keyEvent);
            }
        };
        this.textWatcher1 = new RFQ3AA8();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a(View view) {
        this.otpEditViewsArr = new P2BOTPPasteEditText[]{view.findViewById(IN53Wicu.p2b_editext1), view.findViewById(IN53Wicu.p2b_editext2), view.findViewById(IN53Wicu.p2b_editext3), view.findViewById(IN53Wicu.p2b_editext4), view.findViewById(IN53Wicu.p2b_editext5), view.findViewById(IN53Wicu.p2b_editext6)};
        f();
        this.mResendOtp = (TextView) view.findViewById(IN53Wicu.resend_otp);
        this.mProceed = (TextView) view.findViewById(IN53Wicu.btn_proceed);
        TextView textView = this.mResendOtp;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.mProceed;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        this.mTvOtpError = (TextView) view.findViewById(IN53Wicu.error_text_otp);
        this.rlLoader = (RelativeLayout) view.findViewById(IN53Wicu.rl_loader);
        this.progress = (LottieAnimationView) view.findViewById(IN53Wicu.lav_progress);
        Bundle arguments = getArguments();
        this.mAccountNumber = arguments != null ? arguments.getString(DbVfpSJ.ivfTYNl) : null;
        Bundle arguments2 = getArguments();
        this.mAccountHolderName = arguments2 != null ? arguments2.getString(DbVfpSJ.osx7Pl0E) : null;
        Bundle arguments3 = getArguments();
        this.mIfsc = arguments3 != null ? arguments3.getString(DbVfpSJ.dUI84) : null;
        Bundle arguments4 = getArguments();
        this.isFromBeneficiaryList = arguments4 != null ? Boolean.valueOf(arguments4.getBoolean(DbVfpSJ.oZ7qYn)) : null;
        Bundle arguments5 = getArguments();
        this.mBankName = arguments5 != null ? arguments5.getString("bank_name") : null;
        Bundle arguments6 = getArguments();
        this.mBranchName = arguments6 != null ? arguments6.getString("branch_name") : null;
        Bundle arguments7 = getArguments();
        this.mAmount = arguments7 != null ? arguments7.getString(DbVfpSJ.eszJ2B0a) : null;
        Bundle arguments8 = getArguments();
        this.fee = arguments8 != null ? Double.valueOf(arguments8.getDouble(DbVfpSJ.aXYSYCVY)) : null;
        Bundle arguments9 = getArguments();
        this.mFloatCommissionRate = arguments9 != null ? Double.valueOf(arguments9.getDouble(DbVfpSJ.zDWsfFRp)) : null;
        Bundle arguments10 = getArguments();
        this.mFixedCommission = arguments10 != null ? Double.valueOf(arguments10.getDouble("fixed_commision")) : null;
        Bundle arguments11 = getArguments();
        this.isViaCC = arguments11 != null ? Boolean.valueOf(arguments11.getBoolean(DbVfpSJ.rjljd6i)) : null;
        Bundle arguments12 = getArguments();
        this.mReferenceId = arguments12 != null ? arguments12.getString(DbVfpSJ.zPJpxWz) : null;
        Bundle arguments13 = getArguments();
        this.isSelf = arguments13 != null ? Boolean.valueOf(arguments13.getBoolean("is_self")) : null;
        QGXQfr23 qGXQfr23 = new QGXQfr23();
        P2BOTPPasteEditText[] p2BOTPPasteEditTextArr = this.otpEditViewsArr;
        if (p2BOTPPasteEditTextArr != null && p2BOTPPasteEditTextArr.length > 0) {
            for (P2BOTPPasteEditText p2BOTPPasteEditText : p2BOTPPasteEditTextArr) {
                if (p2BOTPPasteEditText != null) {
                    p2BOTPPasteEditText.setTransformationMethod(qGXQfr23);
                }
                if (p2BOTPPasteEditText != null) {
                    p2BOTPPasteEditText.addTextChangedListener(this.textWatcher1);
                }
                if (p2BOTPPasteEditText != null) {
                    p2BOTPPasteEditText.setOnKeyListener(this.onDeleteKeyListener);
                }
                if (p2BOTPPasteEditText != null) {
                    p2BOTPPasteEditText.setOnFocusChangeListener(this.onFocusChangeListener);
                }
                if (p2BOTPPasteEditText != null) {
                    p2BOTPPasteEditText.setOTPListner(this.otpListner);
                }
            }
        }
        ImageView imageView = (ImageView) view.findViewById(IN53Wicu.cross_iv);
        this.ivCross = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        this.progressdialog = lF33E(getContext());
        if (p2BOTPPasteEditTextArr != null && p2BOTPPasteEditTextArr.length > 0) {
            P2BOTPPasteEditText p2BOTPPasteEditText2 = p2BOTPPasteEditTextArr[0];
            if (p2BOTPPasteEditText2 != null) {
                p2BOTPPasteEditText2.requestFocus();
            }
            CLofV.yxejkub(p2BOTPPasteEditTextArr[0], getActivity());
        }
        TextView textView3 = (TextView) view.findViewById(IN53Wicu.tv_otp_sent_to);
        this.mTvOtpSentTo = textView3;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.p2b_enter_otp_sent_to, CLofV.oZ7qYn(p497q7.Lx1jI.jQ1un5PA(getContext()), 2, 2)));
        }
    }

    public static final void oBgel(PVglGgR3 pVglGgR3, String str) {
        P2BOTPPasteEditText[] p2BOTPPasteEditTextArr = pVglGgR3.otpEditViewsArr;
        if (p2BOTPPasteEditTextArr == null || p2BOTPPasteEditTextArr.length <= 0) {
            return;
        }
        int length = p2BOTPPasteEditTextArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            p2BOTPPasteEditTextArr[i10].setText(String.valueOf(str.charAt(i11)));
            i10++;
            i11++;
        }
    }

    public static final void oXxpXY(PVglGgR3 pVglGgR3, View view, boolean z10) {
        if (pVglGgR3.getContext() != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.EditText");
            EditText editText = (EditText) view;
            Context context = pVglGgR3.getContext();
            Intrinsics.checkNotNull(context);
            editText.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, z10 ? GOEop.p2b_color_00b9f5 : GOEop.p2b_color_002e6e));
        }
    }

    private final void q() {
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "P2B_txn_details_screen", "OTP_verified", SendMoneyToBankActivity.INSTANCE.getSource(), "", "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
        o7 o7Var = this.viewModel;
        if (o7Var != null) {
            o7Var.znIff(Boolean.TRUE);
        }
        dismissAllowingStateLoss();
    }

    private final void showErrorDialog(String errorMsg) {
        String string = getString(KOcix7AQ.p2b_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(KOcix7AQ.p2b_default_error);
        if (TextUtils.isEmpty(errorMsg)) {
            errorMsg = string2;
        }
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getContext());
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMsg);
        jmXmcSi.eLbhX59K(-1, getString(KOcix7AQ.p2b_ok), new View.OnClickListener() { // from class: com.paytmbank.walletnew.YQIZyC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PVglGgR3.zECWbFJ(jmXmcSi, view);
            }
        });
        jmXmcSi.show();
    }

    public static final boolean tGEOvI2(PVglGgR3 pVglGgR3, View view, int i10, KeyEvent keyEvent) {
        int i11 = 0;
        if (i10 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        P2BOTPPasteEditText[] p2BOTPPasteEditTextArr = pVglGgR3.otpEditViewsArr;
        if (p2BOTPPasteEditTextArr == null || p2BOTPPasteEditTextArr.length <= 0) {
            return true;
        }
        int length = p2BOTPPasteEditTextArr.length;
        P2BOTPPasteEditText p2BOTPPasteEditText = null;
        while (i11 < length) {
            P2BOTPPasteEditText p2BOTPPasteEditText2 = p2BOTPPasteEditTextArr[i11];
            if (Intrinsics.areEqual(view, p2BOTPPasteEditText2)) {
                pVglGgR3.wPmIc(p2BOTPPasteEditText2, p2BOTPPasteEditText);
            }
            i11++;
            p2BOTPPasteEditText = p2BOTPPasteEditText2;
        }
        return true;
    }

    public static final void zECWbFJ(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.dismiss();
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void b() {
        RelativeLayout relativeLayout = this.rlLoader;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        CLofV.bsO5Vo(this.progress);
        a(true);
    }

    public final void d() {
        P2BOTPPasteEditText[] p2BOTPPasteEditTextArr = this.otpEditViewsArr;
        if (p2BOTPPasteEditTextArr == null || p2BOTPPasteEditTextArr.length <= 0) {
            return;
        }
        int length = p2BOTPPasteEditTextArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            P2BOTPPasteEditText p2BOTPPasteEditText = p2BOTPPasteEditTextArr[i10];
            if (TextUtils.isEmpty(String.valueOf(p2BOTPPasteEditText != null ? p2BOTPPasteEditText.getText() : null))) {
                if (p2BOTPPasteEditText != null) {
                    p2BOTPPasteEditText.requestFocus();
                    return;
                }
                return;
            }
        }
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void dalcauvV(J40qTdSw addBeneficiary) {
        if (addBeneficiary == null) {
            showErrorDialog(null);
            return;
        }
        if (addBeneficiary.a() == null) {
            if (StringsKt.equals(addBeneficiary.d(), WebLogin.RESPONSE_CODE_SUCCESS, true)) {
                q();
            }
        } else if (TextUtils.isEmpty(addBeneficiary.a().a()) || !StringsKt.equals(addBeneficiary.a().a(), "B-1008", true)) {
            showErrorDialog(addBeneficiary.a().b());
        } else {
            q();
        }
    }

    public final String eKMa02P() throws EknO3 {
        StringBuilder sb2 = new StringBuilder();
        P2BOTPPasteEditText[] p2BOTPPasteEditTextArr = this.otpEditViewsArr;
        if (p2BOTPPasteEditTextArr != null && p2BOTPPasteEditTextArr.length > 0) {
            int length = p2BOTPPasteEditTextArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                P2BOTPPasteEditText p2BOTPPasteEditText = p2BOTPPasteEditTextArr[i10];
                Editable text = null;
                if (TextUtils.isEmpty(String.valueOf(p2BOTPPasteEditText != null ? p2BOTPPasteEditText.getText() : null))) {
                    throw new EknO3("Invalid Exception");
                }
                if (p2BOTPPasteEditText != null) {
                    text = p2BOTPPasteEditText.getText();
                }
                sb2.append(String.valueOf(text));
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void f() {
        P2BOTPPasteEditText[] p2BOTPPasteEditTextArr = this.otpEditViewsArr;
        if (p2BOTPPasteEditTextArr == null || p2BOTPPasteEditTextArr.length <= 0) {
            return;
        }
        for (P2BOTPPasteEditText p2BOTPPasteEditText : p2BOTPPasteEditTextArr) {
            if (p2BOTPPasteEditText != null) {
                p2BOTPPasteEditText.setText("");
            }
        }
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void ixFdeR(String referenceNumber) {
        this.mReferenceId = referenceNumber;
        f();
        String string = getString(KOcix7AQ.p2b_resend_otp_success);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        b(string);
    }

    /* JADX INFO: renamed from: kizXFy, reason: from getter */
    public String getMIfsc() {
        return this.mIfsc;
    }

    public final Dialog lF33E(Context context) {
        if (context == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(context);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(UpCEL.p2b_lyt_progress_bar);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(R.color.transparent);
            }
            return dialog;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ncaY0ovd, reason: from getter */
    public String getMBankName() {
        return this.mBankName;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof CiTWua) {
            this.mListener = (CiTWua) context;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        CLofV.qLLw0g(getActivity());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == IN53Wicu.resend_otp) {
            r();
            return;
        }
        if (id2 != IN53Wicu.btn_proceed) {
            if (id2 == IN53Wicu.cross_iv) {
                dismissAllowingStateLoss();
            }
        } else {
            Boolean bool = this.isViaCC;
            if (bool != null) {
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    i.eszJ2B0a.qLLw0g(getContext(), DbVfpSJ.uTIfLNK0, DbVfpSJ.uYRSwDm, DbVfpSJ.rJCQt16, null);
                }
            }
            s();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getContext() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            androidx.lifecycle.KpPYc30.MY3jR.C0606MY3jR c0606MY3jR = androidx.lifecycle.KpPYc30.MY3jR.Companion;
            FragmentActivity activity2 = getActivity();
            Application application = activity2 != null ? activity2.getApplication() : null;
            Intrinsics.checkNotNull(application);
            this.viewModel = (o7) new androidx.lifecycle.KpPYc30(activity, c0606MY3jR.eszJ2B0a(application)).eszJ2B0a(o7.class);
            setStyle(0, G3aFYR0.p2bAppBottomSheetDialogTheme);
            setCancelable(true);
            com.paytmbank.walletnew.p2b.data.source.MY3jR.C1292MY3jR c1292MY3jR = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jREszJ2B0a = c1292MY3jR.eszJ2B0a(context);
            Boolean bool = this.isViaCC;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            String name = PVglGgR3.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.mPresenter = new FLPyF60W(this, mY3jREszJ2B0a, zBooleanValue, name);
        }
        setStyle(0, G3aFYR0.p2bAppBottomSheetDialogTheme);
        setCancelable(true);
        com.paytmbank.walletnew.p2b.data.source.MY3jR.C1292MY3jR c1292MY3jR2 = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp;
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jREszJ2B0a2 = c1292MY3jR2.eszJ2B0a(context2);
        Boolean bool2 = this.isViaCC;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        String name2 = PVglGgR3.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        this.mPresenter = new FLPyF60W(this, mY3jREszJ2B0a2, zBooleanValue2, name2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new AAnYcst());
        }
        View viewInflate = inflater.inflate(UpCEL.p2b_fragment_enter_otp, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (getActivity() != null) {
            CLofV.qLLw0g(getActivity());
        }
        o7 o7Var = this.viewModel;
        if (o7Var != null) {
            o7Var.pRC4y(Boolean.FALSE);
        }
        X6H9XP x6h9xp = this.mPresenter;
        if (x6h9xp != null) {
            Intrinsics.checkNotNull(x6h9xp);
            x6h9xp.destroy();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        CLofV.qLLw0g(getActivity());
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void pv6OM(PBNetworkCustomError error) {
        a(true);
        if (error == null) {
            showErrorDialog(null);
            return;
        }
        String strValueOf = String.valueOf(error.getStatusCode());
        Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
        if (!StringsKt.equals("401", strValueOf, true) && !StringsKt.equals("403", strValueOf, true) && !StringsKt.equals("410", strValueOf, true)) {
            showErrorDialog(error.getAlertMessage());
            return;
        }
        CiTWua ciTWua = this.mListener;
        if (ciTWua != null) {
            ciTWua.onSessionTimeOut();
        }
    }

    public final void r() {
        P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
        companion.getP2bInteractionListener().sendGTMEvents(getContext(), "P2B", "P2B_txn_details_screen", "OTP_triggered", SendMoneyToBankActivity.INSTANCE.getSource(), "", "p2b", companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
        o7 o7Var = this.viewModel;
        if (o7Var != null) {
            o7Var.pRC4y(Boolean.TRUE);
        }
        if (!CLofV.jAM6dcNA(getContext())) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
            return;
        }
        Boolean bool = this.isFromBeneficiaryList;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                X6H9XP x6h9xp = this.mPresenter;
                Intrinsics.checkNotNull(x6h9xp);
                o7 o7Var2 = this.viewModel;
                BeneficiaryEntity beneficiaryEntityROicYIrx = o7Var2 != null ? o7Var2.rOicYIrx() : null;
                Boolean bool2 = this.isSelf;
                x6h9xp.aXYSYCVY(beneficiaryEntityROicYIrx, bool2 != null ? bool2.booleanValue() : false);
                return;
            }
        }
        X6H9XP x6h9xp2 = this.mPresenter;
        Intrinsics.checkNotNull(x6h9xp2);
        String mAccountNumber = getMAccountNumber();
        String mIfsc = getMIfsc();
        String mAccountHolderName = getMAccountHolderName();
        String mBankName = getMBankName();
        Boolean bool3 = this.isSelf;
        x6h9xp2.zDWsfFRp(mAccountNumber, mIfsc, mAccountHolderName, mBankName, bool3 != null ? bool3.booleanValue() : false);
    }

    public final void s() {
        try {
            String strEKMa02P = eKMa02P();
            if (!CLofV.jAM6dcNA(getContext())) {
                p497q7.Lx1jI.iu8f9oI(getActivity(), getResources().getString(KOcix7AQ.p2b_no_connection), getResources().getString(KOcix7AQ.p2b_no_internet));
                return;
            }
            X6H9XP x6h9xp = this.mPresenter;
            Intrinsics.checkNotNull(x6h9xp);
            x6h9xp.c1pvtY(strEKMa02P, this.mReferenceId);
        } catch (EknO3 unused) {
            a(true);
            showErrorDialog(getString(KOcix7AQ.p2b_invalid_otp_error));
        }
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void sKXAQ1t(J40qTdSw.RFQ3AA8 error, String referenceNumber) {
        androidx.lifecycle.AfGFIA afGFIARGuJugJ;
        o7 o7Var = this.viewModel;
        if (o7Var != null) {
            o7Var.ueK9oLv(referenceNumber);
        }
        o7 o7Var2 = this.viewModel;
        if (o7Var2 != null && (afGFIARGuJugJ = o7Var2.rGuJugJ()) != null) {
            afGFIARGuJugJ.setValue(error);
        }
        dismissAllowingStateLoss();
    }

    public final void wPmIc(EditText passcodeView, EditText previousPasscodeView) {
        if (!Intrinsics.areEqual(String.valueOf(passcodeView != null ? passcodeView.getText() : null), "")) {
            if (passcodeView != null) {
                passcodeView.setText("");
            }
        } else if (previousPasscodeView != null) {
            previousPasscodeView.setText("");
            previousPasscodeView.setEnabled(true);
            previousPasscodeView.requestFocus();
        }
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void xAepMXB(PBNetworkCustomError error) {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() || !isResumed()) {
                return;
            }
            if (error != null) {
                String strValueOf = String.valueOf(error.getStatusCode());
                Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
                if (StringsKt.equals("401", strValueOf, true) || StringsKt.equals("403", strValueOf, true) || StringsKt.equals("410", strValueOf, true)) {
                    CiTWua ciTWua = this.mListener;
                    if (ciTWua != null) {
                        ciTWua.onSessionTimeOut();
                    }
                } else {
                    showErrorDialog(error.getAlertMessage());
                }
            } else {
                showErrorDialog(null);
            }
            a(true);
        }
    }

    /* JADX INFO: renamed from: yhZm6, reason: from getter */
    public String getMAccountNumber() {
        return this.mAccountNumber;
    }

    /* JADX INFO: renamed from: zQo6G, reason: from getter */
    public String getMAccountHolderName() {
        return this.mAccountHolderName;
    }

    public final void b(String message) {
        Toast.makeText(getContext(), message, 0).show();
    }

    @Override // com.paytmbank.walletnew.F0vTb
    public void a() {
        RelativeLayout relativeLayout = this.rlLoader;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        CLofV.mTWLV(this.progress);
        a(false);
    }

    public void a(boolean value) {
        TextView textView = this.mProceed;
        if (textView != null) {
            textView.setEnabled(value);
        }
    }
}
