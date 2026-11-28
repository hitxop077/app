package net.one97.paytm.upi.transaction.mandate.confirmation.fragments;

import Ej.UpiPluginCheckBalanceModel;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Zo.CreateMandateUiModelPlugin;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.common.widget.UpiPluginShimmerFrameLayout;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.databinding.ActivityMandateConfirmationFragmentBinding;
import net.one97.paytm.upi.onboarding.profile.view.UpiSetMPINActivity;
import net.one97.paytm.upi.transaction.common.CustomAmountTextInputEditText;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.paytm.upi.transaction.mandate.view.MandatePostTransactionActivity;
import net.one97.paytm.upi.transaction.mandate.view.model.PendingMandatePagerItemViewModel;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\b\u0007*\u0002\u0091\u0001\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0096\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J7\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u00152\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\u00020\u00072\u001a\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J!\u0010 \u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u001eH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\rJ\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b/\u0010(J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0002¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u0010\u0003J\u001b\u00107\u001a\u00020\u00072\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b7\u0010$J\u000f\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u0003J\u000f\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0003J\u0019\u0010>\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u001e2\b\u0010@\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0007H\u0002¢\u0006\u0004\bC\u0010\u0003J\u000f\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010\u0003J\u000f\u0010E\u001a\u00020\u0007H\u0002¢\u0006\u0004\bE\u0010\u0003J\u000f\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010\u0003J#\u0010H\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010\u00112\b\u0010G\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00072\u0006\u0010J\u001a\u000200H\u0002¢\u0006\u0004\bK\u00103J\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010\u0003J\u0019\u0010O\u001a\u00020\u00072\b\u0010N\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bO\u0010?J\u000f\u0010P\u001a\u000200H\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u000200H\u0002¢\u0006\u0004\bR\u0010QJ\u000f\u0010S\u001a\u00020\u0007H\u0002¢\u0006\u0004\bS\u0010\u0003J\u000f\u0010T\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0003J\u000f\u0010U\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010\u0003J\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010\u0003J\u000f\u0010W\u001a\u00020\u0004H\u0016¢\u0006\u0004\bW\u0010\u0006J\u000f\u0010X\u001a\u00020\u0007H\u0016¢\u0006\u0004\bX\u0010\u0003J\u000f\u0010Y\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bY\u0010ZJ)\u0010`\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020[2\b\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\b`\u0010aJ!\u0010c\u001a\u00020\u00072\b\u0010b\u001a\u0004\u0018\u00010\u00112\b\u0010G\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bc\u0010IJ+\u0010g\u001a\u00020\u00072\b\u0010d\u001a\u0004\u0018\u00010\u001e2\b\u0010e\u001a\u0004\u0018\u00010\u001e2\u0006\u0010f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u000200H\u0016¢\u0006\u0004\bi\u0010QJ\u000f\u0010j\u001a\u00020\u001eH\u0016¢\u0006\u0004\bj\u0010(J\u000f\u0010k\u001a\u00020\u001eH\u0016¢\u0006\u0004\bk\u0010(J\u000f\u0010l\u001a\u00020\u001eH\u0016¢\u0006\u0004\bl\u0010(J\u0017\u0010o\u001a\u00020\u00072\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pR\u0016\u0010t\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010x\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010|\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0087\u0001\u001a\u00020[8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u0089\u0001\u001a\u00020[8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u0017\u0010\u008b\u0001\u001a\u00020[8\u0002X\u0082D¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0086\u0001R\u0017\u0010\u008d\u0001\u001a\u00020[8\u0002X\u0082D¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0086\u0001R-\u0010\u0090\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0097\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/confirmation/fragments/NUIvmoc;", "LDo/N1vNRFSd;", "<init>", "()V", "Lnet/one97/paytm/upi/databinding/ActivityMandateConfirmationFragmentBinding;", "yx4qN1St", "()Lnet/one97/paytm/upi/databinding/ActivityMandateConfirmationFragmentBinding;", "", "ydWkWRd", "mCGnzV2j", "LGo/AAnYcst;", "it", "qxaeMne0", "(LGo/AAnYcst;)V", "bglEEIR", "LHo/MY3jR;", "", "LMj/AXWzg4r;", "response", "Ljava/util/ArrayList;", "LGo/RFQ3AA8;", "Lkotlin/collections/ArrayList;", "ag50RLn1", "(LHo/MY3jR;)Ljava/util/ArrayList;", "bankList", "r3XKhbvb", "(Ljava/util/ArrayList;)V", "gVPJ4", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", "uiError", "", "flowname", "qCGxj", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;Ljava/lang/String;)V", "flowName", "rqdlQdup", "(Ljava/lang/String;)V", "initViewModel", "mr1fTNK", "o5jRF", "()Ljava/lang/String;", "bankAccountUI", "gqSXcI", "LGo/MY3jR;", "addBankAccountItemViewUIModel", "s6YWl", "(LGo/MY3jR;)V", "hTBFqFPh", "", "shouldFinish", "mJ8rD82V", "(Z)V", "fHcjTPEy", "bdisc7a", "updatedValue", "i73tA", "pkC1aPfm", "showLoader", "hideLoader", "hjl7J", "m4NIP", "upiProfileDefaultBank", "vpxfL5", "(LMj/AXWzg4r;)V", "vpaName", "bnJzqfq", "(Ljava/lang/String;)Ljava/lang/String;", "setAdapter", "ofGNXQ6U", "f5ULtAb", "lJbmTkk", "bankAccountItemViewUIModel", "l9JoL", "(LMj/AXWzg4r;LGo/AAnYcst;)V", "showWithoutReEnter", "cAStK", "hmKWj3", "pI1P8L2", "defaultBank", "eeNMl", "yCg4C59z", "()Z", "nXpFZpm", "qi41xwp", "aI4k8", "ot8ywK", "oUtADv", "k3ZBqHt3", "initViews", "zLvhw", "()LMj/AXWzg4r;", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "upiSinglePspBankAccount", "hKDYFgjB", "totalBalance", PayUtility.AVAILABLE_BALANCE, CJRConstants.PASS_ACCT_TYPE, "onFetchBalanceSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "zECWbFJ", "oBgel", "zQo6G", "wPmIc", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;", "errorUPI", "onError", "(Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;)V", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "xINpNt2d", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "confirmationViewModel", "LEo/MY3jR;", "fdmP9GD", "LEo/MY3jR;", "viewMandateDetailAdapter", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "vskcqLTQ", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "pendingMandatePagerItemViewModel", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "pz7TsV", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "mandateViewDetailBottomSheetFragment", "Lnet/one97/paytm/pluginupi/checkbalance/UPICheckBalanceHelper;", "dNE3s", "Lnet/one97/paytm/pluginupi/checkbalance/UPICheckBalanceHelper;", "checkBalanceHelper", "i2VlO", "I", "addBankRequestCode", "zigsCJW", "selectBankRequestCode", "ca3iT", "resetPinRequestCode", "bBHqyf", "checkBalanceAndDeviceBinding", "xnFvJEz", "Ljava/util/ArrayList;", "supportedBankList", "net/one97/paytm/upi/transaction/mandate/confirmation/fragments/NUIvmoc$GU39Hcg", "cOkM2", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/fragments/NUIvmoc$GU39Hcg;", "textWatcherAmount", "sRtu3PUY", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NUIvmoc extends Do.N1vNRFSd {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ytgMq = "MandateConfirmationDetailFragment";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public UPICheckBalanceHelper checkBalanceHelper;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Eo.MY3jR viewMandateDetailAdapter;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public com.google.android.material.bottomsheet.RFQ3AA8 mandateViewDetailBottomSheetFragment;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MandateConfirmationViewModel confirmationViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final int addBankRequestCode = 1008;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final int selectBankRequestCode = 1009;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final int resetPinRequestCode = 1010;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final int checkBalanceAndDeviceBinding = SDKConstants.REQUEST_LOCATION;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ArrayList supportedBankList = new ArrayList();

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final GU39Hcg textWatcherAmount = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;
        public static final /* synthetic */ int[] zDWsfFRp;

        static {
            int[] iArr = new int[Ho.MY3jR.AAnYcst.values().length];
            try {
                iArr[Ho.MY3jR.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ho.MY3jR.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ho.MY3jR.AAnYcst.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Ho.MY3jR.AAnYcst.AUTHENTICATION_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.values().length];
            try {
                iArr2[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[Hj.LNd998w.values().length];
            try {
                iArr3[Hj.LNd998w.PAYEE_UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[Hj.LNd998w.PAYER_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Hj.LNd998w.COLLECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Hj.LNd998w.COLLECT_AUTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[Hj.LNd998w.INTENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            eLbhX59K = iArr3;
            int[] iArr4 = new int[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.values().length];
            try {
                iArr4[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_BACK_PRESSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            zDWsfFRp = iArr4;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements TextWatcher {
        public GU39Hcg() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "editable");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            if (NUIvmoc.this.getContext() == null) {
                return;
            }
            NUIvmoc.this.yx4qN1St().amountErrorTextView.setText((CharSequence) null);
            TextView amountErrorTextView = NUIvmoc.this.yx4qN1St().amountErrorTextView;
            Intrinsics.checkNotNullExpressionValue(amountErrorTextView, "amountErrorTextView");
            ZKBAd.eszJ2B0a(amountErrorTextView);
            MandateConfirmationViewModel mandateConfirmationViewModel = NUIvmoc.this.confirmationViewModel;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel = null;
            }
            String amount = mandateConfirmationViewModel.aaT6EaG().getAmount();
            if (amount == null) {
                amount = "";
            }
            String strGOqrBax = p497q7.Lx1jI.gOqrBax(amount);
            String strGOqrBax2 = p497q7.Lx1jI.gOqrBax(charSequence.toString());
            if (TextUtils.isEmpty(strGOqrBax) || !strGOqrBax.equals(strGOqrBax2)) {
                MandateConfirmationViewModel mandateConfirmationViewModel2 = NUIvmoc.this.confirmationViewModel;
                if (mandateConfirmationViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel2 = null;
                }
                mandateConfirmationViewModel2.aaT6EaG().setAmount(strGOqrBax2);
                if (strGOqrBax2 == null || StringsKt.isBlank(strGOqrBax2)) {
                    TextView amountInWordsTextView = NUIvmoc.this.yx4qN1St().amountInWordsTextView;
                    Intrinsics.checkNotNullExpressionValue(amountInWordsTextView, "amountInWordsTextView");
                    ZKBAd.eszJ2B0a(amountInWordsTextView);
                } else {
                    TextView amountInWordsTextView2 = NUIvmoc.this.yx4qN1St().amountInWordsTextView;
                    Intrinsics.checkNotNullExpressionValue(amountInWordsTextView2, "amountInWordsTextView");
                    ZKBAd.osx7Pl0E(amountInWordsTextView2);
                    TextView textView = NUIvmoc.this.yx4qN1St().amountInWordsTextView;
                    NUIvmoc nUIvmoc = NUIvmoc.this;
                    int i13 = net.one97.paytm.upi.Gyx10a.mt_amount_in_words_placeholder;
                    MandateConfirmationViewModel mandateConfirmationViewModel3 = nUIvmoc.confirmationViewModel;
                    if (mandateConfirmationViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                        mandateConfirmationViewModel3 = null;
                    }
                    textView.setText(nUIvmoc.getString(i13, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(mandateConfirmationViewModel3.aaT6EaG().getAmount())));
                }
                NUIvmoc.tfU2Um2C(NUIvmoc.this, null, 1, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ MandateConfirmationViewModel $this_with;
        int label;
        final /* synthetic */ NUIvmoc this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MandateConfirmationViewModel njNibPNp;
            public final /* synthetic */ NUIvmoc vo5p9AUA;

            public MY3jR(MandateConfirmationViewModel mandateConfirmationViewModel, NUIvmoc nUIvmoc) {
                this.njNibPNp = mandateConfirmationViewModel;
                this.vo5p9AUA = nUIvmoc;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Go.RFQ3AA8 rfq3aa8, Continuation continuation) {
                if (rfq3aa8 instanceof Go.AAnYcst) {
                    Go.AAnYcst aAnYcst = (Go.AAnYcst) rfq3aa8;
                    this.njNibPNp.mVdmkF(aAnYcst);
                    this.vo5p9AUA.gqSXcI(aAnYcst);
                    this.vo5p9AUA.qxaeMne0(aAnYcst);
                } else if (rfq3aa8 instanceof Go.MY3jR) {
                    this.vo5p9AUA.s6YWl((Go.MY3jR) rfq3aa8);
                    this.vo5p9AUA.hjl7J();
                    this.njNibPNp.cSLNcU();
                }
                Eo.MY3jR mY3jR = this.vo5p9AUA.viewMandateDetailAdapter;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
                    mY3jR = null;
                }
                mY3jR.qLLw0g(rfq3aa8);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(MandateConfirmationViewModel mandateConfirmationViewModel, NUIvmoc nUIvmoc, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$this_with = mandateConfirmationViewModel;
            this.this$0 = nUIvmoc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$this_with, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I bankAccountCallbackFlow = this.$this_with.getBankAccountCallbackFlow();
                MY3jR mY3jR = new MY3jR(this.$this_with, this.this$0);
                this.label = 1;
                if (bankAccountCallbackFlow.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.NUIvmoc$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NUIvmoc eszJ2B0a(Bo.AAnYcst mandateConfirmationUiModel, Hj.LNd998w source) {
            Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
            Intrinsics.checkNotNullParameter(source, "source");
            NUIvmoc nUIvmoc = new NUIvmoc();
            Bundle bundle = new Bundle();
            bundle.putSerializable(Bo.AAnYcst.class.getSimpleName(), mandateConfirmationUiModel);
            bundle.putSerializable(Hj.LNd998w.class.getSimpleName(), source);
            nUIvmoc.setArguments(bundle);
            return nUIvmoc;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ MandateConfirmationViewModel $this_with;
        int label;
        final /* synthetic */ NUIvmoc this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ NUIvmoc njNibPNp;
            public final /* synthetic */ MandateConfirmationViewModel vo5p9AUA;

            public MY3jR(NUIvmoc nUIvmoc, MandateConfirmationViewModel mandateConfirmationViewModel) {
                this.njNibPNp = nUIvmoc;
                this.vo5p9AUA = mandateConfirmationViewModel;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Go.AAnYcst aAnYcst, Continuation continuation) {
                List list;
                UpiSinglePspBankAccount upiSinglePspBankAccountIvfTYNl;
                String derivedAccRefId;
                if (!aAnYcst.rjljd6i()) {
                    this.vo5p9AUA.sjlceay();
                } else if (p497q7.LNd998w.dhljW(this.njNibPNp.getContext())) {
                    ActivityMandateConfirmationFragmentBinding activityMandateConfirmationFragmentBindingYx4qN1St = this.njNibPNp.yx4qN1St();
                    Eo.MY3jR mY3jR = this.njNibPNp.viewMandateDetailAdapter;
                    Object obj = null;
                    if (mY3jR == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
                        mY3jR = null;
                    }
                    mY3jR.q1ORKN(aAnYcst, true);
                    Go.AAnYcst bottomBankUIModel = activityMandateConfirmationFragmentBindingYx4qN1St.getBottomBankUIModel();
                    if (bottomBankUIModel != null && (upiSinglePspBankAccountIvfTYNl = bottomBankUIModel.ivfTYNl()) != null && (derivedAccRefId = upiSinglePspBankAccountIvfTYNl.getDerivedAccRefId()) != null) {
                        UpiSinglePspBankAccount upiSinglePspBankAccountIvfTYNl2 = aAnYcst.ivfTYNl();
                        if (StringsKt.equals(derivedAccRefId, upiSinglePspBankAccountIvfTYNl2 != null ? upiSinglePspBankAccountIvfTYNl2.getDerivedAccRefId() : null, true)) {
                            TextView tvCheckBalance = activityMandateConfirmationFragmentBindingYx4qN1St.tvCheckBalance;
                            Intrinsics.checkNotNullExpressionValue(tvCheckBalance, "tvCheckBalance");
                            ZKBAd.eszJ2B0a(tvCheckBalance);
                            LottieAnimationView upiProgressBar = activityMandateConfirmationFragmentBindingYx4qN1St.upiProgressBar;
                            Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
                            ZKBAd.osx7Pl0E(upiProgressBar);
                        }
                    }
                    MandateConfirmationViewModel mandateConfirmationViewModel = this.njNibPNp.confirmationViewModel;
                    if (mandateConfirmationViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                        mandateConfirmationViewModel = null;
                    }
                    Ho.MY3jR mY3jR2 = (Ho.MY3jR) mandateConfirmationViewModel.lRish().getValue();
                    if (mY3jR2 != null && (list = (List) mY3jR2.eszJ2B0a()) != null) {
                        NUIvmoc nUIvmoc = this.njNibPNp;
                        for (Object obj2 : list) {
                            String derivedAccRefId2 = ((UpiSinglePspBankAccount) obj2).getDerivedAccRefId();
                            if (derivedAccRefId2 != null) {
                                UpiSinglePspBankAccount upiSinglePspBankAccountIvfTYNl3 = aAnYcst.ivfTYNl();
                                if (derivedAccRefId2.equals(upiSinglePspBankAccountIvfTYNl3 != null ? upiSinglePspBankAccountIvfTYNl3.getDerivedAccRefId() : null)) {
                                    obj = obj2;
                                    break;
                                }
                            }
                        }
                        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) obj;
                        if (upiSinglePspBankAccount != null) {
                            nUIvmoc.hKDYFgjB(upiSinglePspBankAccount, aAnYcst);
                        }
                    }
                } else {
                    ZTkvew3.supclA(this.njNibPNp.getActivity());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(MandateConfirmationViewModel mandateConfirmationViewModel, NUIvmoc nUIvmoc, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$this_with = mandateConfirmationViewModel;
            this.this$0 = nUIvmoc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$this_with, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I checkBalanceAccountCallbackFlow = this.$this_with.getCheckBalanceAccountCallbackFlow();
                MY3jR mY3jR = new MY3jR(this.this$0, this.$this_with);
                this.label = 1;
                if (checkBalanceAccountCallbackFlow.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public static final Unit aDOYv(NUIvmoc nUIvmoc, MandateConfirmationViewModel mandateConfirmationViewModel, Ho.MY3jR mY3jR) {
        Ho.MY3jR.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
            Context contextRequireContext = nUIvmoc.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (ujGBKKwRtsRj.nyeBEo(contextRequireContext)) {
                ConstraintLayout collapseView = nUIvmoc.yx4qN1St().collapseView;
                Intrinsics.checkNotNullExpressionValue(collapseView, "collapseView");
                ZKBAd.eszJ2B0a(collapseView);
                ConstraintLayout ExpandedView = nUIvmoc.yx4qN1St().ExpandedView;
                Intrinsics.checkNotNullExpressionValue(ExpandedView, "ExpandedView");
                ZKBAd.eszJ2B0a(ExpandedView);
                nUIvmoc.i73tA(nUIvmoc.getString(net.one97.paytm.upi.Gyx10a.mandate_upi_reactivate_account));
            } else if (mY3jR.eszJ2B0a() != null) {
                nUIvmoc.supportedBankList = nUIvmoc.ag50RLn1(mY3jR);
            } else {
                nUIvmoc.yx4qN1St().icArrowExpand.setEnabled(false);
                nUIvmoc.yx4qN1St().icArrowExpand.setAlpha(0.5f);
                nUIvmoc.s6YWl(mandateConfirmationViewModel.zY0gbzI(true));
            }
        } else if (i10 == 2) {
            ExtensionsKt.jdF33N(nUIvmoc, "Could not fetch banks", 0);
            UpiSinglePspBankAccount upiSinglePspBankAccountZLvhw = nUIvmoc.zLvhw();
            UjGBKKw ujGBKKwRtsRj2 = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
            Context contextRequireContext2 = nUIvmoc.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            if (ujGBKKwRtsRj2.nyeBEo(contextRequireContext2)) {
                ConstraintLayout collapseView2 = nUIvmoc.yx4qN1St().collapseView;
                Intrinsics.checkNotNullExpressionValue(collapseView2, "collapseView");
                ZKBAd.eszJ2B0a(collapseView2);
                ConstraintLayout ExpandedView2 = nUIvmoc.yx4qN1St().ExpandedView;
                Intrinsics.checkNotNullExpressionValue(ExpandedView2, "ExpandedView");
                ZKBAd.eszJ2B0a(ExpandedView2);
                nUIvmoc.i73tA(nUIvmoc.getString(net.one97.paytm.upi.Gyx10a.mandate_upi_reactivate_account));
            } else if (upiSinglePspBankAccountZLvhw != null) {
                Context context = nUIvmoc.getContext();
                if (context != null) {
                    nUIvmoc.gqSXcI(net.one97.paytm.upi.common.util.W7Cnq5.dUI84(upiSinglePspBankAccountZLvhw, context, true));
                }
            } else {
                nUIvmoc.s6YWl(mandateConfirmationViewModel.zY0gbzI(true));
            }
        } else if (i10 == 3) {
            ConstraintLayout root = nUIvmoc.yx4qN1St().noBankSupportedLayout.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ZKBAd.eszJ2B0a(root);
        } else if (i10 == 4) {
            nUIvmoc.k1LND7E1("mandate_eas", "get_profile");
        }
        return Unit.INSTANCE;
    }

    private final void aI4k8() {
        if (p497q7.LNd998w.dhljW(getContext())) {
            UpiPluginBankLAPActivity.Companion.osx7Pl0E(UpiPluginBankLAPActivity.INSTANCE, this, this.selectBankRequestCode, "MANDATE", null, null, false, null, false, false, false, null, 2040, null);
        } else {
            ZTkvew3.supclA(getActivity());
        }
    }

    public static final void b4SuACK(final NUIvmoc nUIvmoc, final boolean z10) {
        IMpOqqn.uTIfLNK0(nUIvmoc.getActivity(), nUIvmoc.getString(net.one97.paytm.upi.Gyx10a.invalid_mandate_request_message), new IMpOqqn.MY3jR() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.GU39Hcg
            @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
            public final void onDialogDismissed() {
                NUIvmoc.vxfwH(z10, nUIvmoc);
            }
        });
    }

    private final String bnJzqfq(String vpaName) {
        if (vpaName == null || vpaName.length() == 0) {
            return "";
        }
        return UpiGTMLoader.pv6OM().ewis9() + vpaName + ".png";
    }

    private final void cAStK(boolean showWithoutReEnter) {
        if (isAdded()) {
            net.one97.paytm.upi.common.util.Bv3FS.Companion companion = net.one97.paytm.upi.common.util.Bv3FS.INSTANCE;
            XbU7b xbU7b = new XbU7b();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            companion.eszJ2B0a(xbU7b, childFragmentManager, showWithoutReEnter);
        }
    }

    public static final void fXhhr6w(NUIvmoc nUIvmoc, View view) {
        nUIvmoc.f5ULtAb();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0041  */
    public static final Unit gQPRgpV(NUIvmoc nUIvmoc, MandateConfirmationViewModel mandateConfirmationViewModel, Ho.MY3jR mY3jR) {
        UpiPluginShimmerFrameLayout dummyPayeeNameShimmer = nUIvmoc.yx4qN1St().dummyPayeeNameShimmer;
        Intrinsics.checkNotNullExpressionValue(dummyPayeeNameShimmer, "dummyPayeeNameShimmer");
        ZKBAd.eszJ2B0a(dummyPayeeNameShimmer);
        UpiPluginShimmerFrameLayout dummyPayeeLogoShimmer = nUIvmoc.yx4qN1St().dummyPayeeLogoShimmer;
        Intrinsics.checkNotNullExpressionValue(dummyPayeeLogoShimmer, "dummyPayeeLogoShimmer");
        ZKBAd.eszJ2B0a(dummyPayeeLogoShimmer);
        if (AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()] == 1) {
            Bo.AAnYcst aAnYcstAaT6EaG = mandateConfirmationViewModel.aaT6EaG();
            String payeeName = (String) mY3jR.eszJ2B0a();
            if (payeeName == null) {
                payeeName = mandateConfirmationViewModel.aaT6EaG().getPayeeName();
            } else {
                if (StringsKt.isBlank(payeeName)) {
                    payeeName = null;
                }
                if (payeeName == null) {
                    payeeName = mandateConfirmationViewModel.aaT6EaG().getPayeeName();
                }
            }
            aAnYcstAaT6EaG.setPayeeName(payeeName);
        }
        nUIvmoc.yx4qN1St().payeeName.setText(mandateConfirmationViewModel.aaT6EaG().getPayeeName());
        UpiCircularImageView payeeLogo = nUIvmoc.yx4qN1St().payeeLogo;
        Intrinsics.checkNotNullExpressionValue(payeeLogo, "payeeLogo");
        net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(payeeLogo, mandateConfirmationViewModel.aaT6EaG().getLogoUrl(), mandateConfirmationViewModel.aaT6EaG().getPayeeName(), nUIvmoc.yx4qN1St().initialsTv, Integer.valueOf(net.one97.paytm.upi.HicDZW.upi_paytm_blue));
        return Unit.INSTANCE;
    }

    public static final void h0P4LE(NUIvmoc nUIvmoc, View view) {
        nUIvmoc.m4NIP();
        UpiPluginBankLAPActivity.Companion.osx7Pl0E(UpiPluginBankLAPActivity.INSTANCE, nUIvmoc, nUIvmoc.selectBankRequestCode, "MANDATE", null, null, false, null, false, false, false, null, 2040, null);
    }

    public static final p023ak.AAnYcst hYBrF() {
        return new ak.AAnYcst.MY3jR(new BankLinkingMetaData(false, false, "MANDATE", null, null, false, 59, null));
    }

    private final void hideLoader() {
        ConstraintLayout proceedButton = yx4qN1St().proceedButton;
        Intrinsics.checkNotNullExpressionValue(proceedButton, "proceedButton");
        ZKBAd.osx7Pl0E(proceedButton);
        LottieAnimationView confirmBtnLoader = yx4qN1St().confirmBtnLoader;
        Intrinsics.checkNotNullExpressionValue(confirmBtnLoader, "confirmBtnLoader");
        ZKBAd.eszJ2B0a(confirmBtnLoader);
        net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(yx4qN1St().confirmBtnLoader);
    }

    private final void hmKWj3() {
        if (!yCg4C59z()) {
            qi41xwp();
        } else if (nXpFZpm()) {
            aI4k8();
        } else {
            rqdlQdup("add_bank_pay_cta");
        }
        ArrayList arrayList = this.supportedBankList;
        if (arrayList != null) {
            arrayList.size();
        }
        hjl7J();
    }

    private final void initViewModel() {
        Application application;
        FragmentActivity activity = getActivity();
        if (activity != null && (application = activity.getApplication()) != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.confirmationViewModel = (MandateConfirmationViewModel) new KpPYc30(fragmentActivityRequireActivity, new net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5(application)).eszJ2B0a(MandateConfirmationViewModel.class);
        }
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.pendingMandatePagerItemViewModel = (PendingMandatePagerItemViewModel) new KpPYc30(fragmentActivityRequireActivity2).eszJ2B0a(PendingMandatePagerItemViewModel.class);
    }

    public static final void jMuFaJ(NUIvmoc nUIvmoc) {
        FragmentActivity activity = nUIvmoc.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final boolean nXpFZpm() {
        return ZTkvew3.gOqrBax(getContext());
    }

    public static final Unit oc8Tbfa(NUIvmoc nUIvmoc, MandateConfirmationViewModel mandateConfirmationViewModel, net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg gU39Hcg) {
        Intent intent;
        if (gU39Hcg != null) {
            int i10 = AAnYcst.aXYSYCVY[gU39Hcg.eLbhX59K().ordinal()];
            if (i10 == 1) {
                nUIvmoc.hideLoader();
                nUIvmoc.qCGxj(gU39Hcg.aXYSYCVY(), "mandate_operation");
            } else if (i10 == 2) {
                Object objEszJ2B0a = gU39Hcg.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a);
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) objEszJ2B0a;
                FragmentActivity activity = nUIvmoc.getActivity();
                if (activity != null && (intent = activity.getIntent()) != null) {
                    intent.addFlags(33554432);
                }
                Context context = nUIvmoc.getContext();
                if (context != null) {
                    MandatePostTransactionActivity.INSTANCE.eszJ2B0a(context, mandateDefaultResponseModelPlugin, mandateConfirmationViewModel.cS1hSU(), mandateConfirmationViewModel.gUh8W());
                }
                FragmentActivity activity2 = nUIvmoc.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            } else if (i10 == 3) {
                nUIvmoc.showLoader();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit odQfI1(Ho.MY3jR mY3jR) {
        if (AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()] != 1) {
            O0DWnU.aXYSYCVY("PaytmTrace", "Forgot Mpin Error");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    private final void pI1P8L2() {
        MandateConfirmationViewModel mandateConfirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2;
        MandateConfirmationViewModel mandateConfirmationViewModel3;
        if (!yCg4C59z()) {
            qi41xwp();
            return;
        }
        if (!nXpFZpm()) {
            rqdlQdup("pay_cta");
            return;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel5 = null;
        if (mandateConfirmationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel4 = null;
        }
        int i10 = AAnYcst.eLbhX59K[mandateConfirmationViewModel4.gUh8W().ordinal()];
        if (i10 == 1 || i10 == 3) {
            showLoader();
            mandateConfirmationViewModel = this.confirmationViewModel;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel = null;
            }
            mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel2 = null;
            }
            Bo.AAnYcst aAnYcstAaT6EaG = mandateConfirmationViewModel2.aaT6EaG();
            mandateConfirmationViewModel3 = this.confirmationViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel3 = null;
            }
            mandateConfirmationViewModel.xh7Miikf(aAnYcstAaT6EaG, mandateConfirmationViewModel3.gUh8W());
        } else if (i10 == 4) {
            eeNMl(zLvhw());
        } else if (i10 == 5) {
            showLoader();
            mandateConfirmationViewModel = this.confirmationViewModel;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel = null;
            }
            mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel2 = null;
            }
            Bo.AAnYcst aAnYcstAaT6EaG2 = mandateConfirmationViewModel2.aaT6EaG();
            mandateConfirmationViewModel3 = this.confirmationViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel3 = null;
            }
            mandateConfirmationViewModel.xh7Miikf(aAnYcstAaT6EaG2, mandateConfirmationViewModel3.gUh8W());
        }
        MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
        if (mandateConfirmationViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
        } else {
            mandateConfirmationViewModel5 = mandateConfirmationViewModel6;
        }
        String payeeVpa = mandateConfirmationViewModel5.aaT6EaG().getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = "";
        }
        eKMa02P("Create_setup_confirmation_clicked", "bank_not_linked", "", "proceeded_next _screen", payeeVpa, "");
    }

    private final void qi41xwp() {
        Wn.VVpVRy.osx7Pl0E(Wn.VVpVRy.eszJ2B0a, null, this, SDKConstants.REQUEST_CODE_UPI_ONBOARDING, new Function0() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.hYBrF();
            }
        }, null, "mandate_eas", "add_bank_pay_cta", 17, null);
    }

    public static final void rTaR0(NUIvmoc nUIvmoc, View view) {
        MandateConfirmationViewModel mandateConfirmationViewModel = nUIvmoc.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        if (mandateConfirmationViewModel.p9kPGd()) {
            MandateConfirmationViewModel mandateConfirmationViewModel3 = nUIvmoc.confirmationViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel3 = null;
            }
            if (mandateConfirmationViewModel3.j7Fl83()) {
                MandateConfirmationViewModel mandateConfirmationViewModel4 = nUIvmoc.confirmationViewModel;
                if (mandateConfirmationViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel4 = null;
                }
                if (mandateConfirmationViewModel4.aaT6EaG().isIPOTxn()) {
                    if (nUIvmoc.mandateViewDetailBottomSheetFragment == null) {
                        O5Z56VT6.Companion companion = O5Z56VT6.INSTANCE;
                        MandateConfirmationViewModel mandateConfirmationViewModel5 = nUIvmoc.confirmationViewModel;
                        if (mandateConfirmationViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                            mandateConfirmationViewModel5 = null;
                        }
                        Bo.AAnYcst aAnYcstAaT6EaG = mandateConfirmationViewModel5.aaT6EaG();
                        MandateConfirmationViewModel mandateConfirmationViewModel6 = nUIvmoc.confirmationViewModel;
                        if (mandateConfirmationViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                            mandateConfirmationViewModel6 = null;
                        }
                        nUIvmoc.mandateViewDetailBottomSheetFragment = companion.eszJ2B0a(aAnYcstAaT6EaG, mandateConfirmationViewModel6.gUh8W());
                    }
                    com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa8 = nUIvmoc.mandateViewDetailBottomSheetFragment;
                    if (rfq3aa8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateViewDetailBottomSheetFragment");
                        rfq3aa8 = null;
                    }
                    if (!rfq3aa8.isAdded()) {
                        com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa9 = nUIvmoc.mandateViewDetailBottomSheetFragment;
                        if (rfq3aa9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mandateViewDetailBottomSheetFragment");
                            rfq3aa9 = null;
                        }
                        O5Z56VT6 o5z56vt6 = rfq3aa9 instanceof O5Z56VT6 ? (O5Z56VT6) rfq3aa9 : null;
                        if (o5z56vt6 != null) {
                            O5Z56VT6.tGEOvI2(o5z56vt6, nUIvmoc.getChildFragmentManager(), null, 2, null);
                        }
                    }
                    MandateConfirmationViewModel mandateConfirmationViewModel7 = nUIvmoc.confirmationViewModel;
                    if (mandateConfirmationViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    } else {
                        mandateConfirmationViewModel2 = mandateConfirmationViewModel7;
                    }
                    String payeeVpa = mandateConfirmationViewModel2.aaT6EaG().getPayeeVpa();
                    nUIvmoc.eKMa02P("View_ipo_payment_details_label_clicked", "", "", "", payeeVpa == null ? "" : payeeVpa, "");
                    return;
                }
                if (nUIvmoc.mandateViewDetailBottomSheetFragment == null) {
                    AXWzg4r.Companion companion2 = AXWzg4r.INSTANCE;
                    MandateConfirmationViewModel mandateConfirmationViewModel8 = nUIvmoc.confirmationViewModel;
                    if (mandateConfirmationViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                        mandateConfirmationViewModel8 = null;
                    }
                    Bo.AAnYcst aAnYcstAaT6EaG2 = mandateConfirmationViewModel8.aaT6EaG();
                    MandateConfirmationViewModel mandateConfirmationViewModel9 = nUIvmoc.confirmationViewModel;
                    if (mandateConfirmationViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                        mandateConfirmationViewModel9 = null;
                    }
                    nUIvmoc.mandateViewDetailBottomSheetFragment = companion2.eszJ2B0a(aAnYcstAaT6EaG2, mandateConfirmationViewModel9.gUh8W());
                }
                com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa10 = nUIvmoc.mandateViewDetailBottomSheetFragment;
                if (rfq3aa10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateViewDetailBottomSheetFragment");
                    rfq3aa10 = null;
                }
                if (!rfq3aa10.isAdded()) {
                    com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa11 = nUIvmoc.mandateViewDetailBottomSheetFragment;
                    if (rfq3aa11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateViewDetailBottomSheetFragment");
                        rfq3aa11 = null;
                    }
                    AXWzg4r aXWzg4r = rfq3aa11 instanceof AXWzg4r ? (AXWzg4r) rfq3aa11 : null;
                    if (aXWzg4r != null) {
                        AXWzg4r.zQo6G(aXWzg4r, nUIvmoc.getChildFragmentManager(), null, 2, null);
                    }
                }
                MandateConfirmationViewModel mandateConfirmationViewModel10 = nUIvmoc.confirmationViewModel;
                if (mandateConfirmationViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                } else {
                    mandateConfirmationViewModel2 = mandateConfirmationViewModel10;
                }
                String payeeVpa2 = mandateConfirmationViewModel2.aaT6EaG().getPayeeVpa();
                nUIvmoc.eKMa02P("View_automatic_payment_details_label_clicked", "", "", "", payeeVpa2 == null ? "" : payeeVpa2, "");
            }
        }
    }

    private final void setAdapter() {
        Eo.MY3jR mY3jR = null;
        if (this.viewMandateDetailAdapter == null) {
            ArrayList arrayList = new ArrayList();
            MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel = null;
            }
            this.viewMandateDetailAdapter = new Eo.MY3jR(arrayList, mandateConfirmationViewModel);
        }
        RecyclerView recyclerView = yx4qN1St().rvBankAccountList;
        Eo.MY3jR mY3jR2 = this.viewMandateDetailAdapter;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
        } else {
            mY3jR = mY3jR2;
        }
        recyclerView.setAdapter(mY3jR);
        yx4qN1St().icArrowCollapse.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.fXhhr6w(this.njNibPNp, view);
            }
        });
        yx4qN1St().icArrowExpand.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.yhHcx(this.njNibPNp, view);
            }
        });
    }

    private final void showLoader() {
        ConstraintLayout proceedButton = yx4qN1St().proceedButton;
        Intrinsics.checkNotNullExpressionValue(proceedButton, "proceedButton");
        ZKBAd.eszJ2B0a(proceedButton);
        net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(yx4qN1St().confirmBtnLoader);
        LottieAnimationView confirmBtnLoader = yx4qN1St().confirmBtnLoader;
        Intrinsics.checkNotNullExpressionValue(confirmBtnLoader, "confirmBtnLoader");
        ZKBAd.osx7Pl0E(confirmBtnLoader);
    }

    public static /* synthetic */ void tfU2Um2C(NUIvmoc nUIvmoc, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        nUIvmoc.i73tA(str);
    }

    public static final Unit uQYm2Wum(Ho.MY3jR mY3jR) {
        if (AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()] != 1) {
            O0DWnU.aXYSYCVY("PaytmTrace", "Forgot Mpin Error");
        }
        return Unit.INSTANCE;
    }

    public static final Unit uwVTjyq(NUIvmoc nUIvmoc, net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg gU39Hcg) {
        if (gU39Hcg != null) {
            int i10 = AAnYcst.aXYSYCVY[gU39Hcg.eLbhX59K().ordinal()];
            if (i10 == 1) {
                nUIvmoc.hideLoader();
                nUIvmoc.qCGxj(gU39Hcg.aXYSYCVY(), "mandate_operation");
            } else if (i10 == 2) {
                nUIvmoc.showLoader();
                nUIvmoc.bglEEIR();
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                nUIvmoc.showLoader();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void vxViW(NUIvmoc nUIvmoc, View view) {
        UpiBankPspDetail pspLinkedAccount;
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        MandateConfirmationViewModel mandateConfirmationViewModel = nUIvmoc.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        Double dValueOf = Double.valueOf(upiUtilsKT.zlPyDfl(mandateConfirmationViewModel.aaT6EaG().getFirstDebitAmount()));
        if (dValueOf.doubleValue() <= 0.0d) {
            dValueOf = null;
        }
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 1.0d;
        MandateConfirmationViewModel mandateConfirmationViewModel3 = nUIvmoc.confirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        String qrData = mandateConfirmationViewModel3.aaT6EaG().getQrData();
        if (qrData != null && !StringsKt.isBlank(qrData)) {
            MandateConfirmationViewModel mandateConfirmationViewModel4 = nUIvmoc.confirmationViewModel;
            if (mandateConfirmationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel4 = null;
            }
            MandateConfirmationViewModel mandateConfirmationViewModel5 = nUIvmoc.confirmationViewModel;
            if (mandateConfirmationViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel5 = null;
            }
            if (!mandateConfirmationViewModel4.mtvoSHYx(upiUtilsKT.zlPyDfl(mandateConfirmationViewModel5.aaT6EaG().getAmount()), dDoubleValue)) {
                TextView textView = nUIvmoc.yx4qN1St().amountErrorTextView;
                int i10 = net.one97.paytm.upi.Gyx10a.upi_mandate_qr_mam_error_message;
                if (dDoubleValue >= ZTkvew3.jdF33N(nUIvmoc.getContext())) {
                    dDoubleValue = ZTkvew3.gA0EO();
                }
                textView.setText(nUIvmoc.getString(i10, net.one97.paytm.pluginupi.common.utils.VVpVRy.egsKh(Double.valueOf(dDoubleValue)), upiUtilsKT.sgXstV(ZTkvew3.jdF33N(nUIvmoc.getContext()))));
                TextView amountErrorTextView = nUIvmoc.yx4qN1St().amountErrorTextView;
                Intrinsics.checkNotNullExpressionValue(amountErrorTextView, "amountErrorTextView");
                ZKBAd.osx7Pl0E(amountErrorTextView);
                return;
            }
        }
        MandateConfirmationViewModel mandateConfirmationViewModel6 = nUIvmoc.confirmationViewModel;
        if (mandateConfirmationViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
        } else {
            mandateConfirmationViewModel2 = mandateConfirmationViewModel6;
        }
        Go.RFQ3AA8 rfq3aa8 = mandateConfirmationViewModel2.get_selectedBankItemView();
        if (rfq3aa8 instanceof Go.MY3jR) {
            nUIvmoc.hmKWj3();
            return;
        }
        if (rfq3aa8 instanceof Go.AAnYcst) {
            if (nUIvmoc.zLvhw() == null) {
                nUIvmoc.hmKWj3();
                return;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccountZLvhw = nUIvmoc.zLvhw();
            if (upiSinglePspBankAccountZLvhw == null || (pspLinkedAccount = upiSinglePspBankAccountZLvhw.getPspLinkedAccount()) == null || !pspLinkedAccount.isMpinSet()) {
                nUIvmoc.vpxfL5(nUIvmoc.zLvhw());
            } else {
                nUIvmoc.hjl7J();
                nUIvmoc.pI1P8L2();
            }
        }
    }

    public static final void vxfwH(boolean z10, NUIvmoc nUIvmoc) {
        FragmentActivity activity;
        if (!z10 || (activity = nUIvmoc.getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public static final CharSequence xpUQKT(UpiSinglePspBankAccount it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String bank = it2.getBank();
        return bank != null ? bank : "";
    }

    private final boolean yCg4C59z() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("is_upi_user", false, true);
    }

    public static final void ybuvckV(NUIvmoc nUIvmoc, View view) {
        FragmentActivity activity = nUIvmoc.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void yhHcx(NUIvmoc nUIvmoc, View view) {
        nUIvmoc.ofGNXQ6U();
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0126  */
    public final ArrayList ag50RLn1(Ho.MY3jR response) {
        MandateConfirmationViewModel mandateConfirmationViewModel;
        ArrayList arrayListVtWRdB6;
        List listFilterIsInstance;
        MandateConfirmationViewModel mandateConfirmationViewModel2;
        UpiSinglePspBankAccount upiSinglePspBankAccountAJzbOa5L;
        MandateConfirmationViewModel mandateConfirmationViewModel3;
        MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel5 = null;
        if (mandateConfirmationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel4 = null;
        }
        String amount = mandateConfirmationViewModel4.aaT6EaG().getAmount();
        if (amount == null || StringsKt.isBlank(amount)) {
            return null;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccountZLvhw = zLvhw();
        if (upiSinglePspBankAccountZLvhw == null) {
            MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
            if (mandateConfirmationViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel6 = null;
            }
            String amount2 = mandateConfirmationViewModel6.aaT6EaG().getAmount();
            if (amount2 != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel7 = this.confirmationViewModel;
                if (mandateConfirmationViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel3 = null;
                } else {
                    mandateConfirmationViewModel3 = mandateConfirmationViewModel7;
                }
                List list = (List) response.eszJ2B0a();
                MandateConfirmationViewModel mandateConfirmationViewModel8 = this.confirmationViewModel;
                if (mandateConfirmationViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel8 = null;
                }
                String bankFilterType = mandateConfirmationViewModel8.aaT6EaG().getBankFilterType();
                MandateConfirmationViewModel mandateConfirmationViewModel9 = this.confirmationViewModel;
                if (mandateConfirmationViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel9 = null;
                }
                boolean zIsIPOTxn = mandateConfirmationViewModel9.aaT6EaG().isIPOTxn();
                MandateConfirmationViewModel mandateConfirmationViewModel10 = this.confirmationViewModel;
                if (mandateConfirmationViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel10 = null;
                }
                upiSinglePspBankAccountAJzbOa5L = mandateConfirmationViewModel3.aJzbOa5L(list, bankFilterType, zIsIPOTxn, amount2, mandateConfirmationViewModel10.aaT6EaG().getAccRefId());
            } else {
                upiSinglePspBankAccountAJzbOa5L = null;
            }
            if (upiSinglePspBankAccountAJzbOa5L != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel11 = this.confirmationViewModel;
                if (mandateConfirmationViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel11 = null;
                }
                mandateConfirmationViewModel11.ewis9(upiSinglePspBankAccountAJzbOa5L);
                Context context = getContext();
                if (context != null) {
                    gqSXcI(net.one97.paytm.upi.common.util.W7Cnq5.dUI84(upiSinglePspBankAccountAJzbOa5L, context, true));
                }
            } else {
                MandateConfirmationViewModel mandateConfirmationViewModel12 = this.confirmationViewModel;
                if (mandateConfirmationViewModel12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel12 = null;
                }
                s6YWl(mandateConfirmationViewModel12.zY0gbzI(true));
            }
        } else {
            Context context2 = getContext();
            if (context2 != null) {
                gqSXcI(net.one97.paytm.upi.common.util.W7Cnq5.dUI84(upiSinglePspBankAccountZLvhw, context2, true));
            }
        }
        MandateConfirmationViewModel mandateConfirmationViewModel13 = this.confirmationViewModel;
        if (mandateConfirmationViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel13 = null;
        }
        String accRefId = mandateConfirmationViewModel13.aaT6EaG().getAccRefId();
        if (accRefId == null || StringsKt.isBlank(accRefId)) {
            MandateConfirmationViewModel mandateConfirmationViewModel14 = this.confirmationViewModel;
            if (mandateConfirmationViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel14 = null;
            }
            String amount3 = mandateConfirmationViewModel14.aaT6EaG().getAmount();
            if (amount3 != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel15 = this.confirmationViewModel;
                if (mandateConfirmationViewModel15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel = null;
                } else {
                    mandateConfirmationViewModel = mandateConfirmationViewModel15;
                }
                MandateConfirmationViewModel mandateConfirmationViewModel16 = this.confirmationViewModel;
                if (mandateConfirmationViewModel16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel16 = null;
                }
                List unfilterBankList = mandateConfirmationViewModel16.getUnfilterBankList();
                MandateConfirmationViewModel mandateConfirmationViewModel17 = this.confirmationViewModel;
                if (mandateConfirmationViewModel17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel17 = null;
                }
                String bankFilterType2 = mandateConfirmationViewModel17.aaT6EaG().getBankFilterType();
                MandateConfirmationViewModel mandateConfirmationViewModel18 = this.confirmationViewModel;
                if (mandateConfirmationViewModel18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel18 = null;
                }
                arrayListVtWRdB6 = mandateConfirmationViewModel.vtWRdB6(unfilterBankList, bankFilterType2, mandateConfirmationViewModel18.aaT6EaG().isIPOTxn(), amount3, null);
            } else {
                arrayListVtWRdB6 = null;
            }
        } else {
            MandateConfirmationViewModel mandateConfirmationViewModel19 = this.confirmationViewModel;
            if (mandateConfirmationViewModel19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel19 = null;
            }
            String amount4 = mandateConfirmationViewModel19.aaT6EaG().getAmount();
            if (amount4 != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel20 = this.confirmationViewModel;
                if (mandateConfirmationViewModel20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel2 = null;
                } else {
                    mandateConfirmationViewModel2 = mandateConfirmationViewModel20;
                }
                List list2 = (List) response.eszJ2B0a();
                MandateConfirmationViewModel mandateConfirmationViewModel21 = this.confirmationViewModel;
                if (mandateConfirmationViewModel21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel21 = null;
                }
                String bankFilterType3 = mandateConfirmationViewModel21.aaT6EaG().getBankFilterType();
                MandateConfirmationViewModel mandateConfirmationViewModel22 = this.confirmationViewModel;
                if (mandateConfirmationViewModel22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel22 = null;
                }
                boolean zIsIPOTxn2 = mandateConfirmationViewModel22.aaT6EaG().isIPOTxn();
                MandateConfirmationViewModel mandateConfirmationViewModel23 = this.confirmationViewModel;
                if (mandateConfirmationViewModel23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel23 = null;
                }
                arrayListVtWRdB6 = mandateConfirmationViewModel2.vtWRdB6(list2, bankFilterType3, zIsIPOTxn2, amount4, mandateConfirmationViewModel23.aaT6EaG().getAccRefId());
            } else {
                arrayListVtWRdB6 = null;
            }
        }
        Eo.MY3jR mY3jR = this.viewMandateDetailAdapter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
            mY3jR = null;
        }
        mY3jR.zPJpxWz(arrayListVtWRdB6);
        if (arrayListVtWRdB6 == null || (listFilterIsInstance = CollectionsKt.filterIsInstance(arrayListVtWRdB6, Go.AAnYcst.class)) == null) {
            MandateConfirmationViewModel mandateConfirmationViewModel24 = this.confirmationViewModel;
            if (mandateConfirmationViewModel24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel5 = mandateConfirmationViewModel24;
            }
            s6YWl(mandateConfirmationViewModel5.zY0gbzI(true));
        } else {
            MandateConfirmationViewModel mandateConfirmationViewModel25 = this.confirmationViewModel;
            if (mandateConfirmationViewModel25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel25 = null;
            }
            if (mandateConfirmationViewModel25.ytuWpJ(listFilterIsInstance)) {
                gVPJ4();
                MandateConfirmationViewModel mandateConfirmationViewModel26 = this.confirmationViewModel;
                if (mandateConfirmationViewModel26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                } else {
                    mandateConfirmationViewModel5 = mandateConfirmationViewModel26;
                }
                s6YWl(mandateConfirmationViewModel5.zY0gbzI(true));
            }
        }
        r3XKhbvb(arrayListVtWRdB6);
        return arrayListVtWRdB6;
    }

    public final void bdisc7a() {
        Double doubleOrNull;
        ActivityMandateConfirmationFragmentBinding activityMandateConfirmationFragmentBindingYx4qN1St = yx4qN1St();
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        try {
            CustomAmountTextInputEditText customAmountTextInputEditText = activityMandateConfirmationFragmentBindingYx4qN1St.amountEditTextView;
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel2 = null;
            }
            customAmountTextInputEditText.setEnabled(upiUtilsKT.cn2fu(mandateConfirmationViewModel2.aaT6EaG().getQrData()));
            if (activityMandateConfirmationFragmentBindingYx4qN1St.amountEditTextView.isEnabled()) {
                activityMandateConfirmationFragmentBindingYx4qN1St.amountEditTextView.requestFocus();
            }
        } catch (Exception unused) {
            mJ8rD82V(true);
        }
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        String amount = mandateConfirmationViewModel3.aaT6EaG().getAmount();
        if (((amount == null || (doubleOrNull = StringsKt.toDoubleOrNull(amount)) == null) ? 0.0d : doubleOrNull.doubleValue()) > 0.0d) {
            CustomAmountTextInputEditText customAmountTextInputEditText2 = activityMandateConfirmationFragmentBindingYx4qN1St.amountEditTextView;
            MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
            if (mandateConfirmationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel4 = null;
            }
            customAmountTextInputEditText2.setText(net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(mandateConfirmationViewModel4.aaT6EaG().getAmount()));
            TextView textView = activityMandateConfirmationFragmentBindingYx4qN1St.amountInWordsTextView;
            int i10 = net.one97.paytm.upi.Gyx10a.mt_amount_in_words_placeholder;
            MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
            if (mandateConfirmationViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel5;
            }
            textView.setText(getString(i10, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(mandateConfirmationViewModel.aaT6EaG().getAmount())));
        } else {
            activityMandateConfirmationFragmentBindingYx4qN1St.amountEditTextView.setText((CharSequence) null);
            TextView amountInWordsTextView = activityMandateConfirmationFragmentBindingYx4qN1St.amountInWordsTextView;
            Intrinsics.checkNotNullExpressionValue(amountInWordsTextView, "amountInWordsTextView");
            ZKBAd.eszJ2B0a(amountInWordsTextView);
        }
        activityMandateConfirmationFragmentBindingYx4qN1St.amountEditTextView.addTextChangedListener(this.textWatcherAmount);
    }

    public final void bglEEIR() {
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = this.pendingMandatePagerItemViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (pendingMandatePagerItemViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
            pendingMandatePagerItemViewModel = null;
        }
        MandateDefaultResponseModelPlugin mandateDefaultResponseModel = pendingMandatePagerItemViewModel.getMandateDefaultResponseModel();
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel2 = this.pendingMandatePagerItemViewModel;
        if (pendingMandatePagerItemViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
            pendingMandatePagerItemViewModel2 = null;
        }
        CreateMandateUiModelPlugin createMandateUiModelPluginUeK9oLv = pendingMandatePagerItemViewModel2.ueK9oLv();
        Context context = getContext();
        if (context != null) {
            MandatePostTransactionActivity.Companion companion = MandatePostTransactionActivity.INSTANCE;
            Intrinsics.checkNotNull(mandateDefaultResponseModel);
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel2;
            }
            companion.eszJ2B0a(context, mandateDefaultResponseModel, createMandateUiModelPluginUeK9oLv, mandateConfirmationViewModel.gUh8W());
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public final void eeNMl(UpiSinglePspBankAccount defaultBank) {
        if (defaultBank != null) {
            Oo.MY3jR mY3jR = Oo.MY3jR.eszJ2B0a;
            MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
            PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = null;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel = null;
            }
            MandateItem mandateItemOZ7qYn = mY3jR.oZ7qYn(mandateConfirmationViewModel.aaT6EaG(), defaultBank);
            QChIE25g qChIE25gZPJpxWz = mY3jR.zPJpxWz(mandateItemOZ7qYn);
            PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel2 = this.pendingMandatePagerItemViewModel;
            if (pendingMandatePagerItemViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
                pendingMandatePagerItemViewModel2 = null;
            }
            pendingMandatePagerItemViewModel2.hk3cm(mandateItemOZ7qYn);
            PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel3 = this.pendingMandatePagerItemViewModel;
            if (pendingMandatePagerItemViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
            } else {
                pendingMandatePagerItemViewModel = pendingMandatePagerItemViewModel3;
            }
            pendingMandatePagerItemViewModel.vZ7b2(qChIE25gZPJpxWz, defaultBank);
        }
    }

    public final void f5ULtAb() {
        ConstraintLayout collapseView = yx4qN1St().collapseView;
        Intrinsics.checkNotNullExpressionValue(collapseView, "collapseView");
        ZKBAd.osx7Pl0E(collapseView);
        ConstraintLayout ExpandedView = yx4qN1St().ExpandedView;
        Intrinsics.checkNotNullExpressionValue(ExpandedView, "ExpandedView");
        ZKBAd.eszJ2B0a(ExpandedView);
    }

    public final void fHcjTPEy() {
        String string;
        ActivityMandateConfirmationFragmentBinding activityMandateConfirmationFragmentBindingYx4qN1St = yx4qN1St();
        bdisc7a();
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        if (mandateConfirmationViewModel.aaT6EaG().isIPOTxn()) {
            MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel3 = null;
            }
            Bo.AAnYcst aAnYcstAaT6EaG = mandateConfirmationViewModel3.aaT6EaG();
            MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
            if (mandateConfirmationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel4 = null;
            }
            aAnYcstAaT6EaG.setLogoUrl(bnJzqfq(mandateConfirmationViewModel4.aaT6EaG().getPayeeVpa()));
            String strHTBFqFPh = hTBFqFPh();
            if (strHTBFqFPh == null) {
                strHTBFqFPh = getString(net.one97.paytm.upi.Gyx10a.label_ipo_payment_request_detail_screen);
                Intrinsics.checkNotNullExpressionValue(strHTBFqFPh, "getString(...)");
            }
            String string2 = getString(net.one97.paytm.upi.Gyx10a.view_ipo_payment_details);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int i10 = net.one97.paytm.upi.Gyx10a.ipo_pay_format;
            MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
            if (mandateConfirmationViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel5 = null;
            }
            String string3 = getString(i10, mandateConfirmationViewModel5.aaT6EaG().getDisplayAmount());
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
            if (mandateConfirmationViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel6 = null;
            }
            activityMandateConfirmationFragmentBindingYx4qN1St.setUiData(new Go.LNd998w(strHTBFqFPh, string2, string3, mandateConfirmationViewModel6.aaT6EaG()));
        } else {
            MandateConfirmationViewModel mandateConfirmationViewModel7 = this.confirmationViewModel;
            if (mandateConfirmationViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel7 = null;
            }
            Bo.AAnYcst aAnYcstAaT6EaG2 = mandateConfirmationViewModel7.aaT6EaG();
            MandateConfirmationViewModel mandateConfirmationViewModel8 = this.confirmationViewModel;
            if (mandateConfirmationViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel8 = null;
            }
            aAnYcstAaT6EaG2.setLogoUrl(bnJzqfq(mandateConfirmationViewModel8.aaT6EaG().getPayeeVpa()));
            String strHTBFqFPh2 = hTBFqFPh();
            if (strHTBFqFPh2 == null) {
                strHTBFqFPh2 = getString(net.one97.paytm.upi.Gyx10a.confirm_to_schedule_payment_for);
                Intrinsics.checkNotNullExpressionValue(strHTBFqFPh2, "getString(...)");
            }
            MandateConfirmationViewModel mandateConfirmationViewModel9 = this.confirmationViewModel;
            if (mandateConfirmationViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel9 = null;
            }
            String accRefId = mandateConfirmationViewModel9.aaT6EaG().getAccRefId();
            if (accRefId == null || StringsKt.isBlank(accRefId)) {
                MandateConfirmationViewModel mandateConfirmationViewModel10 = this.confirmationViewModel;
                if (mandateConfirmationViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel10 = null;
                }
                if (mandateConfirmationViewModel10.aaT6EaG().getFirstDebitAmount() != null) {
                    int i11 = net.one97.paytm.upi.Gyx10a.mandate_pay_format;
                    MandateConfirmationViewModel mandateConfirmationViewModel11 = this.confirmationViewModel;
                    if (mandateConfirmationViewModel11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                        mandateConfirmationViewModel11 = null;
                    }
                    string = getString(i11, mandateConfirmationViewModel11.aaT6EaG().getFirstDebitAmount());
                } else {
                    string = getString(net.one97.paytm.upi.Gyx10a.mandate_setup_automatic_payment);
                }
            } else {
                string = getString(net.one97.paytm.upi.Gyx10a.mandate_collet_pay_securely_automatic_payment);
            }
            Intrinsics.checkNotNull(string);
            String string4 = getString(net.one97.paytm.upi.Gyx10a.view_automatic_payment_details);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            MandateConfirmationViewModel mandateConfirmationViewModel12 = this.confirmationViewModel;
            if (mandateConfirmationViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel12 = null;
            }
            activityMandateConfirmationFragmentBindingYx4qN1St.setUiData(new Go.LNd998w(strHTBFqFPh2, string4, string, mandateConfirmationViewModel12.aaT6EaG()));
        }
        MandateConfirmationViewModel mandateConfirmationViewModel13 = this.confirmationViewModel;
        if (mandateConfirmationViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel13 = null;
        }
        activityMandateConfirmationFragmentBindingYx4qN1St.setViewModel(mandateConfirmationViewModel13);
        try {
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            MandateConfirmationViewModel mandateConfirmationViewModel14 = this.confirmationViewModel;
            if (mandateConfirmationViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel14 = null;
            }
            if (upiUtilsKT.zlPyDfl(mandateConfirmationViewModel14.aaT6EaG().getAmount()) > 0.0d) {
                CustomAmountTextInputEditText customAmountTextInputEditText = activityMandateConfirmationFragmentBindingYx4qN1St.amountEditTextView;
                MandateConfirmationViewModel mandateConfirmationViewModel15 = this.confirmationViewModel;
                if (mandateConfirmationViewModel15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel15 = null;
                }
                customAmountTextInputEditText.setText(net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(mandateConfirmationViewModel15.aaT6EaG().getAmount()));
                TextView textView = activityMandateConfirmationFragmentBindingYx4qN1St.amountInWordsTextView;
                int i12 = net.one97.paytm.upi.Gyx10a.mt_amount_in_words_placeholder;
                MandateConfirmationViewModel mandateConfirmationViewModel16 = this.confirmationViewModel;
                if (mandateConfirmationViewModel16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                } else {
                    mandateConfirmationViewModel2 = mandateConfirmationViewModel16;
                }
                textView.setText(getString(i12, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(mandateConfirmationViewModel2.aaT6EaG().getAmount())));
            }
        } catch (Exception unused) {
            String string5 = getString(net.one97.paytm.upi.Gyx10a.upi_invalid_amount);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            qCGxj(new net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst(new net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR(string5)), "mandate_operation");
        }
        activityMandateConfirmationFragmentBindingYx4qN1St.executePendingBindings();
    }

    public final void gVPJ4() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        if (mandateConfirmationViewModel.aaT6EaG().isIPOTxn()) {
            yx4qN1St().tvHeadingExpandView.setText(getString(net.one97.paytm.upi.Gyx10a.your_linked_bank_accounts_currently_do_not_support_ipo_payments));
        } else {
            yx4qN1St().tvHeadingExpandView.setText(getString(net.one97.paytm.upi.Gyx10a.your_linked_bank_accounts_currently_do_not_support_scheduled_payments));
        }
    }

    public final void gqSXcI(Go.AAnYcst bankAccountUI) {
        yx4qN1St().setBottomBankUIModel(bankAccountUI);
        yx4qN1St().executePendingBindings();
        tfU2Um2C(this, null, 1, null);
    }

    public final void hKDYFgjB(UpiSinglePspBankAccount upiSinglePspBankAccount, Go.AAnYcst bankAccountItemViewUIModel) {
        String bank;
        String ifsc;
        if (upiSinglePspBankAccount != null) {
            UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
            if ((pspLinkedAccount == null || !pspLinkedAccount.isMpinSet()) && ((ifsc = upiSinglePspBankAccount.getIfsc()) == null || !StringsKt.startsWith(ifsc, p497q7.SFMiYa.PAYTM_IFSC, true))) {
                lJbmTkk();
                vpxfL5(upiSinglePspBankAccount);
            } else {
                l9JoL(upiSinglePspBankAccount, bankAccountItemViewUIModel);
            }
        } else {
            vpxfL5(upiSinglePspBankAccount);
        }
        String str = (upiSinglePspBankAccount == null || (bank = upiSinglePspBankAccount.getBank()) == null) ? "" : bank;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        String payeeVpa = mandateConfirmationViewModel.aaT6EaG().getPayeeVpa();
        eKMa02P("Create_check_balance_clicked", str, "", "", payeeVpa == null ? "" : payeeVpa, "");
    }

    public final void hjl7J() {
        String bank;
        String bank2;
        String bank3;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        if (mandateConfirmationViewModel.gUh8W() == Hj.LNd998w.INTENT) {
            Context context = getContext();
            UpiSinglePspBankAccount upiSinglePspBankAccountZLvhw = zLvhw();
            String str = (upiSinglePspBankAccountZLvhw == null || (bank3 = upiSinglePspBankAccountZLvhw.getBank()) == null) ? "" : bank3;
            MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel3 = null;
            }
            String recurrencePattern = mandateConfirmationViewModel3.aaT6EaG().getRecurrencePattern();
            String str2 = recurrencePattern == null ? "" : recurrencePattern;
            MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
            if (mandateConfirmationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel4 = null;
            }
            String payeeVpa = mandateConfirmationViewModel4.aaT6EaG().getPayeeVpa();
            String str3 = payeeVpa == null ? "" : payeeVpa;
            MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
            if (mandateConfirmationViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel5;
            }
            Qq2TyU2J.zDWsfFRp(context, "/Automatic_Payment_Intent_Creation", "Create_Intent_Confirm_confirmation_clicked", str, str2, "", str3, mandateConfirmationViewModel2.aaT6EaG().getAmount(), "/Automatic_Payment_create_confirmation_Intent", "TPAP_UPI");
            return;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
        if (mandateConfirmationViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel6 = null;
        }
        if (mandateConfirmationViewModel6.gUh8W() == Hj.LNd998w.COLLECT) {
            Context context2 = getContext();
            UpiSinglePspBankAccount upiSinglePspBankAccountZLvhw2 = zLvhw();
            String str4 = (upiSinglePspBankAccountZLvhw2 == null || (bank2 = upiSinglePspBankAccountZLvhw2.getBank()) == null) ? "" : bank2;
            MandateConfirmationViewModel mandateConfirmationViewModel7 = this.confirmationViewModel;
            if (mandateConfirmationViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel7 = null;
            }
            String recurrencePattern2 = mandateConfirmationViewModel7.aaT6EaG().getRecurrencePattern();
            String str5 = recurrencePattern2 == null ? "" : recurrencePattern2;
            MandateConfirmationViewModel mandateConfirmationViewModel8 = this.confirmationViewModel;
            if (mandateConfirmationViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel8 = null;
            }
            String payeeVpa2 = mandateConfirmationViewModel8.aaT6EaG().getPayeeVpa();
            String str6 = payeeVpa2 == null ? "" : payeeVpa2;
            MandateConfirmationViewModel mandateConfirmationViewModel9 = this.confirmationViewModel;
            if (mandateConfirmationViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel9;
            }
            Qq2TyU2J.zDWsfFRp(context2, "/Automatic_Payment_Collect_Creation", "Create_Confirm_confirmation_clicked", str4, str5, "", str6, mandateConfirmationViewModel2.aaT6EaG().getAmount(), "/Automatic_Payment_create_confirmation", "TPAP_UPI");
            return;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel10 = this.confirmationViewModel;
        if (mandateConfirmationViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel10 = null;
        }
        if (mandateConfirmationViewModel10.gUh8W() == Hj.LNd998w.PAYEE_UPDATE) {
            Context context3 = getContext();
            UpiSinglePspBankAccount upiSinglePspBankAccountZLvhw3 = zLvhw();
            String str7 = (upiSinglePspBankAccountZLvhw3 == null || (bank = upiSinglePspBankAccountZLvhw3.getBank()) == null) ? "" : bank;
            MandateConfirmationViewModel mandateConfirmationViewModel11 = this.confirmationViewModel;
            if (mandateConfirmationViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel11 = null;
            }
            String recurrencePattern3 = mandateConfirmationViewModel11.aaT6EaG().getRecurrencePattern();
            String str8 = recurrencePattern3 == null ? "" : recurrencePattern3;
            MandateConfirmationViewModel mandateConfirmationViewModel12 = this.confirmationViewModel;
            if (mandateConfirmationViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel12 = null;
            }
            String payeeVpa3 = mandateConfirmationViewModel12.aaT6EaG().getPayeeVpa();
            String str9 = payeeVpa3 == null ? "" : payeeVpa3;
            MandateConfirmationViewModel mandateConfirmationViewModel13 = this.confirmationViewModel;
            if (mandateConfirmationViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel13;
            }
            Qq2TyU2J.zDWsfFRp(context3, "/Automatic_Payment_Collect_Update", "Update_Confirm_confirmation_clicked", str7, str8, "", str9, mandateConfirmationViewModel2.aaT6EaG().getAmount(), "/Automatic_Payment_create_confirmation", "TPAP_UPI");
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    public final void i73tA(String updatedValue) {
        Go.LNd998w uiData;
        Go.LNd998w uiData2;
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (updatedValue != null && !StringsKt.isBlank(updatedValue)) {
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel2 = null;
            }
            String accRefId = mandateConfirmationViewModel2.aaT6EaG().getAccRefId();
            if (accRefId == null || StringsKt.isBlank(accRefId)) {
                if (updatedValue != null && (uiData2 = yx4qN1St().getUiData()) != null) {
                    uiData2.setPayButtonText(updatedValue);
                }
                TextView textView = yx4qN1St().btProceed;
                Go.LNd998w uiData3 = yx4qN1St().getUiData();
                textView.setText(uiData3 != null ? uiData3.getPayButtonText() : null);
                return;
            }
        }
        ActivityMandateConfirmationFragmentBinding activityMandateConfirmationFragmentBindingYx4qN1St = yx4qN1St();
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        if (mandateConfirmationViewModel3.aaT6EaG().isIPOTxn()) {
            Go.LNd998w uiData4 = activityMandateConfirmationFragmentBindingYx4qN1St.getUiData();
            if (uiData4 != null) {
                int i10 = net.one97.paytm.upi.Gyx10a.ipo_pay_format;
                MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
                if (mandateConfirmationViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                } else {
                    mandateConfirmationViewModel = mandateConfirmationViewModel4;
                }
                uiData4.setPayButtonText(getString(i10, mandateConfirmationViewModel.aaT6EaG().getDisplayAmount()));
                return;
            }
            return;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
        if (mandateConfirmationViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel5 = null;
        }
        String accRefId2 = mandateConfirmationViewModel5.aaT6EaG().getAccRefId();
        if (accRefId2 == null || StringsKt.isBlank(accRefId2)) {
            MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
            if (mandateConfirmationViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel6 = null;
            }
            String firstDebitAmount = mandateConfirmationViewModel6.aaT6EaG().getFirstDebitAmount();
            if (firstDebitAmount == null || StringsKt.isBlank(firstDebitAmount)) {
                uiData = activityMandateConfirmationFragmentBindingYx4qN1St.getUiData();
                if (uiData != null) {
                    uiData.setPayButtonText(getString(net.one97.paytm.upi.Gyx10a.mandate_setup_automatic_payment));
                }
            } else {
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                MandateConfirmationViewModel mandateConfirmationViewModel7 = this.confirmationViewModel;
                if (mandateConfirmationViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel7 = null;
                }
                if (upiUtilsKT.zlPyDfl(mandateConfirmationViewModel7.aaT6EaG().getFirstDebitAmount()) == 0.0d) {
                    uiData = activityMandateConfirmationFragmentBindingYx4qN1St.getUiData();
                    if (uiData != null) {
                        uiData.setPayButtonText(getString(net.one97.paytm.upi.Gyx10a.mandate_setup_automatic_payment));
                    }
                }
            }
        } else {
            Go.LNd998w uiData5 = activityMandateConfirmationFragmentBindingYx4qN1St.getUiData();
            if (uiData5 != null) {
                uiData5.setPayButtonText(getString(net.one97.paytm.upi.Gyx10a.mandate_collet_pay_securely_automatic_payment));
            }
        }
        TextView textView2 = activityMandateConfirmationFragmentBindingYx4qN1St.btProceed;
        Go.LNd998w uiData6 = yx4qN1St().getUiData();
        textView2.setText(uiData6 != null ? uiData6.getPayButtonText() : null);
    }

    @Override // Do.N1vNRFSd
    public void initViews() {
        initViewModel();
        ydWkWRd();
        mr1fTNK();
        pkC1aPfm();
        mCGnzV2j();
        if (UpiUtilsKT.eszJ2B0a.zgyCN88q("mandate_enter_amount")) {
            p497q7.Lx1jI.pYrsb(getActivity(), q7.Lx1jI.AAnYcst.Restricted);
        }
    }

    @Override // Do.N1vNRFSd
    /* JADX INFO: renamed from: k3ZBqHt3, reason: merged with bridge method [inline-methods] */
    public ActivityMandateConfirmationFragmentBinding kizXFy() {
        ActivityMandateConfirmationFragmentBinding activityMandateConfirmationFragmentBindingInflate = ActivityMandateConfirmationFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMandateConfirmationFragmentBindingInflate, "inflate(...)");
        return activityMandateConfirmationFragmentBindingInflate;
    }

    public final void l9JoL(UpiSinglePspBankAccount upiProfileDefaultBank, Go.AAnYcst bankAccountItemViewUIModel) {
        Context context;
        if (!p497q7.LNd998w.dhljW(getContext())) {
            lJbmTkk();
            ZTkvew3.supclA(getActivity());
        } else {
            if (this.checkBalanceHelper != null || (context = getContext()) == null) {
                return;
            }
            UPICheckBalanceHelper.MY3jR mY3jRRjljd6i = new UPICheckBalanceHelper.MY3jR(context, this, "mandate_eas", null, 8, null).eLbhX59K(Integer.valueOf(this.checkBalanceAndDeviceBinding)).osx7Pl0E(this).oZ7qYn(NUIvmoc.class.getName()).rjljd6i(NUIvmoc.class.getName());
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            this.checkBalanceHelper = mY3jRRjljd6i.zDWsfFRp(viewLifecycleOwner).eszJ2B0a();
        }
    }

    public final void lJbmTkk() {
        UpiSinglePspBankAccount upiSinglePspBankAccountIvfTYNl;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        Eo.MY3jR mY3jR = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        Go.AAnYcst aAnYcst = mandateConfirmationViewModel.get_selectedCheckBalanceBankAccountItem();
        if (aAnYcst == null) {
            Go.AAnYcst bottomBankUIModel = yx4qN1St().getBottomBankUIModel();
            if (bottomBankUIModel != null) {
                Eo.MY3jR mY3jR2 = this.viewMandateDetailAdapter;
                if (mY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
                } else {
                    mY3jR = mY3jR2;
                }
                mY3jR.uTIfLNK0(bottomBankUIModel);
                bottomBankUIModel.q1ORKN(false);
                yx4qN1St().executePendingBindings();
                return;
            }
            return;
        }
        aAnYcst.q1ORKN(false);
        Eo.MY3jR mY3jR3 = this.viewMandateDetailAdapter;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
            mY3jR3 = null;
        }
        mY3jR3.uTIfLNK0(aAnYcst);
        Go.AAnYcst bottomBankUIModel2 = yx4qN1St().getBottomBankUIModel();
        String derivedAccRefId = (bottomBankUIModel2 == null || (upiSinglePspBankAccountIvfTYNl = bottomBankUIModel2.ivfTYNl()) == null) ? null : upiSinglePspBankAccountIvfTYNl.getDerivedAccRefId();
        UpiSinglePspBankAccount upiSinglePspBankAccountIvfTYNl2 = aAnYcst.ivfTYNl();
        if (StringsKt.equals(derivedAccRefId, upiSinglePspBankAccountIvfTYNl2 != null ? upiSinglePspBankAccountIvfTYNl2.getDerivedAccRefId() : null, true)) {
            yx4qN1St().setBottomBankUIModel(aAnYcst);
            yx4qN1St().executePendingBindings();
        }
    }

    public final void m4NIP() {
        List list;
        String strJoinToString$default;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        if (mandateConfirmationViewModel.gUh8W() == Hj.LNd998w.INTENT) {
            MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel3 = null;
            }
            Ho.MY3jR mY3jR = (Ho.MY3jR) mandateConfirmationViewModel3.lRish().getValue();
            if (mY3jR == null || (list = (List) mY3jR.eszJ2B0a()) == null || (strJoinToString$default = CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NUIvmoc.xpUQKT((UpiSinglePspBankAccount) obj);
                }
            }, 31, null)) == null) {
                return;
            }
            Context context = getContext();
            MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
            if (mandateConfirmationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel4 = null;
            }
            String payeeVpa = mandateConfirmationViewModel4.aaT6EaG().getPayeeVpa();
            if (payeeVpa == null) {
                payeeVpa = "";
            }
            String str = payeeVpa;
            MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
            if (mandateConfirmationViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel5;
            }
            Qq2TyU2J.zDWsfFRp(context, "/Automatic_Payment_Intent_Creation", "Link_Another_Bank_clicked", "yes", strJoinToString$default, "", str, mandateConfirmationViewModel2.aaT6EaG().getAmount(), "/Automatic_Payment_create_confirmation_Intent", "TPAP_UPI");
        }
    }

    public final void mCGnzV2j() {
        final MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        mandateConfirmationViewModel.lRish().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.aDOYv(this.njNibPNp, mandateConfirmationViewModel, (Ho.MY3jR) obj);
            }
        }));
        mandateConfirmationViewModel.mpAwBV().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.gQPRgpV(this.njNibPNp, mandateConfirmationViewModel, (Ho.MY3jR) obj);
            }
        }));
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = this.pendingMandatePagerItemViewModel;
        if (pendingMandatePagerItemViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
            pendingMandatePagerItemViewModel = null;
        }
        pendingMandatePagerItemViewModel.n40GqHTQ().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.uwVTjyq(this.njNibPNp, (net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg) obj);
            }
        }));
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel2 = this.pendingMandatePagerItemViewModel;
        if (pendingMandatePagerItemViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
            pendingMandatePagerItemViewModel2 = null;
        }
        pendingMandatePagerItemViewModel2.getOpenSetMpinScreen().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.odQfI1((Ho.MY3jR) obj);
            }
        }));
        mandateConfirmationViewModel.getOpenSetMpinScreen().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.uQYm2Wum((Ho.MY3jR) obj);
            }
        }));
        mandateConfirmationViewModel.xaBTL6e().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.oc8Tbfa(this.njNibPNp, mandateConfirmationViewModel, (net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg) obj);
            }
        }));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(mandateConfirmationViewModel), null, null, new LNd998w(mandateConfirmationViewModel, this, null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(mandateConfirmationViewModel), null, null, new N1vNRFSd(mandateConfirmationViewModel, this, null), 3, null);
    }

    public final void mJ8rD82V(final boolean shouldFinish) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                NUIvmoc.b4SuACK(this.njNibPNp, shouldFinish);
            }
        });
    }

    public final void mr1fTNK() {
        String strZPJpxWz;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        mandateConfirmationViewModel.pYrsb();
        String payeeVpa = mandateConfirmationViewModel.aaT6EaG().getPayeeVpa();
        if (payeeVpa != null && (strZPJpxWz = ExtensionsKt.zPJpxWz(payeeVpa)) != null) {
            mandateConfirmationViewModel.mVyDwN(strZPJpxWz, o5jRF());
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            mandateConfirmationViewModel.rOicYIrx(activity, mandateConfirmationViewModel.aaT6EaG().getMandateTransactionType(), mandateConfirmationViewModel.aaT6EaG().getAccRefId());
        }
    }

    public final String o5jRF() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        return "upi://mandate?tr=" + mandateConfirmationViewModel.aaT6EaG().getTransactionRefId();
    }

    @Override // Do.N1vNRFSd
    public String oBgel() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        int i10 = AAnYcst.eLbhX59K[mandateConfirmationViewModel.gUh8W().ordinal()];
        return (i10 == 1 || i10 == 2) ? "/IPO_update_request_pop-up" : "/IPO_Payment_create_cashier_screen";
    }

    public final void oUtADv() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        String payeeVpa = mandateConfirmationViewModel.aaT6EaG().getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = "";
        }
        eKMa02P("Back_from_add_bank_screen", "", "", "", payeeVpa, "");
    }

    public final void ofGNXQ6U() {
        ConstraintLayout ExpandedView = yx4qN1St().ExpandedView;
        Intrinsics.checkNotNullExpressionValue(ExpandedView, "ExpandedView");
        ZKBAd.osx7Pl0E(ExpandedView);
        ConstraintLayout collapseView = yx4qN1St().collapseView;
        Intrinsics.checkNotNullExpressionValue(collapseView, "collapseView");
        ZKBAd.eszJ2B0a(collapseView);
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        String payeeVpa = mandateConfirmationViewModel.aaT6EaG().getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = "";
        }
        eKMa02P("Create_expand_arrow_clicked", "", "", "", payeeVpa, "");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentActivity activity;
        super.onActivityResult(requestCode, resultCode, data);
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (requestCode == this.selectBankRequestCode) {
            if (resultCode != -1) {
                oUtADv();
                return;
            }
            Intrinsics.checkNotNull(data);
            Serializable serializableExtra = data.getSerializableExtra("account_provider");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra;
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel2;
            }
            mandateConfirmationViewModel.yFlnvGrD(c1889MY3jR, this, this.addBankRequestCode, "MANDATE");
            return;
        }
        if (requestCode != this.addBankRequestCode) {
            if (requestCode == this.resetPinRequestCode && resultCode == -1 && (activity = getActivity()) != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
                if (mandateConfirmationViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel3 = null;
                }
                MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
                if (mandateConfirmationViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel4 = null;
                }
                Hj.XbU7b mandateTransactionType = mandateConfirmationViewModel4.aaT6EaG().getMandateTransactionType();
                MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
                if (mandateConfirmationViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                } else {
                    mandateConfirmationViewModel = mandateConfirmationViewModel5;
                }
                mandateConfirmationViewModel3.rOicYIrx(activity, mandateTransactionType, mandateConfirmationViewModel.aaT6EaG().getAccRefId());
                return;
            }
            return;
        }
        if (resultCode != -1) {
            oUtADv();
            return;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
        if (mandateConfirmationViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel6 = null;
        }
        mandateConfirmationViewModel6.l7N8t(true);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            MandateConfirmationViewModel mandateConfirmationViewModel7 = this.confirmationViewModel;
            if (mandateConfirmationViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel7 = null;
            }
            MandateConfirmationViewModel mandateConfirmationViewModel8 = this.confirmationViewModel;
            if (mandateConfirmationViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel8 = null;
            }
            Hj.XbU7b mandateTransactionType2 = mandateConfirmationViewModel8.aaT6EaG().getMandateTransactionType();
            MandateConfirmationViewModel mandateConfirmationViewModel9 = this.confirmationViewModel;
            if (mandateConfirmationViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel9;
            }
            mandateConfirmationViewModel7.rOicYIrx(activity2, mandateTransactionType2, mandateConfirmationViewModel.aaT6EaG().getAccRefId());
        }
    }

    @Override // Do.N1vNRFSd, net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
        Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        Eo.MY3jR mY3jR = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        Go.AAnYcst aAnYcst = mandateConfirmationViewModel.get_selectedCheckBalanceBankAccountItem();
        if (aAnYcst != null) {
            aAnYcst.q1ORKN(false);
            Eo.MY3jR mY3jR2 = this.viewMandateDetailAdapter;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
            } else {
                mY3jR = mY3jR2;
            }
            mY3jR.q1ORKN(aAnYcst, false);
            yx4qN1St().setBottomBankUIModel(aAnYcst);
            yx4qN1St().executePendingBindings();
        }
        int i10 = AAnYcst.zDWsfFRp[errorUPI.ordinal()];
        if (i10 == 1) {
            cAStK(false);
            return;
        }
        if (i10 == 2) {
            cAStK(true);
        } else if (i10 != 3) {
            ZTkvew3.m7KrVcu(getActivity(), errorUPI);
        } else {
            ot8ywK();
        }
    }

    @Override // Do.N1vNRFSd, net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onFetchBalanceSuccess(String totalBalance, String availableBalance, String accountType) {
        Unit unit;
        Object next;
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        Eo.MY3jR mY3jR = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        Go.AAnYcst aAnYcst = mandateConfirmationViewModel.get_selectedCheckBalanceBankAccountItem();
        if (aAnYcst != null) {
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel2 = null;
            }
            Ho.MY3jR mY3jR2 = (Ho.MY3jR) mandateConfirmationViewModel2.lRish().getValue();
            List list = mY3jR2 != null ? (List) mY3jR2.eszJ2B0a() : null;
            if (list != null) {
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((UpiSinglePspBankAccount) next).isPrimary(), Boolean.TRUE));
                UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) next;
                if (upiSinglePspBankAccount != null) {
                    MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
                    if (mandateConfirmationViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                        mandateConfirmationViewModel3 = null;
                    }
                    mandateConfirmationViewModel3.get_balanceMapper().put(upiSinglePspBankAccount, new UpiPluginCheckBalanceModel(totalBalance, availableBalance));
                }
                aAnYcst.zPJpxWz(getString(net.one97.paytm.upi.Gyx10a.upi_balance_is, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(String.valueOf(availableBalance))));
                aAnYcst.q1ORKN(false);
                Eo.MY3jR mY3jR3 = this.viewMandateDetailAdapter;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
                    mY3jR3 = null;
                }
                mY3jR3.uTIfLNK0(aAnYcst);
                yx4qN1St().setBottomBankUIModel(aAnYcst);
                yx4qN1St().executePendingBindings();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        Go.AAnYcst bottomBankUIModel = yx4qN1St().getBottomBankUIModel();
        if (bottomBankUIModel != null) {
            bottomBankUIModel.zPJpxWz(getString(net.one97.paytm.upi.Gyx10a.upi_balance_is, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(String.valueOf(availableBalance))));
            Eo.MY3jR mY3jR4 = this.viewMandateDetailAdapter;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewMandateDetailAdapter");
            } else {
                mY3jR = mY3jR4;
            }
            mY3jR.uTIfLNK0(bottomBankUIModel);
            bottomBankUIModel.q1ORKN(false);
            yx4qN1St().executePendingBindings();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void ot8ywK() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        String payeeVpa = mandateConfirmationViewModel.aaT6EaG().getPayeeVpa();
        if (payeeVpa == null) {
            payeeVpa = "";
        }
        eKMa02P("Create_back_from_MPIN_screen", "", "", "", payeeVpa, "");
    }

    public final void pkC1aPfm() {
        ActivityMandateConfirmationFragmentBinding activityMandateConfirmationFragmentBindingYx4qN1St = yx4qN1St();
        fHcjTPEy();
        activityMandateConfirmationFragmentBindingYx4qN1St.backArrow.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.ybuvckV(this.njNibPNp, view);
            }
        });
        activityMandateConfirmationFragmentBindingYx4qN1St.tvViewDetail.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.rTaR0(this.njNibPNp, view);
            }
        });
        activityMandateConfirmationFragmentBindingYx4qN1St.proceedButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.vxViW(this.njNibPNp, view);
            }
        });
        activityMandateConfirmationFragmentBindingYx4qN1St.noBankSupportedLayout.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.h0P4LE(this.njNibPNp, view);
            }
        });
        TextView textView = activityMandateConfirmationFragmentBindingYx4qN1St.noBankSupportedLayout.xINpNt2d;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        textView.setText(mandateConfirmationViewModel.aaT6EaG().getMandateTransactionType() == Hj.XbU7b.ASBA ? getString(net.one97.paytm.upi.Gyx10a.your_linked_bank_accounts_currently_do_not_support_ipo_payments) : getString(net.one97.paytm.upi.Gyx10a.your_linked_bank_accounts_currently_do_not_support_scheduled_payments));
        setAdapter();
    }

    public final void qCGxj(net.one97.paytm.upi.transaction.mandate.utils.Lx1jI uiError, String flowname) {
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8) {
            rqdlQdup(flowname);
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.MY3jR) {
            String strEszJ2B0a = ((net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.MY3jR) uiError).eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = getString(net.one97.paytm.upi.Gyx10a.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
            }
            ExtensionsKt.jdF33N(this, strEszJ2B0a, 1);
            return;
        }
        if ((uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.C2066Lx1jI) || Intrinsics.areEqual(uiError, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.GU39Hcg.eszJ2B0a)) {
            ExtensionsKt.wtGiK9b(this, net.one97.paytm.upi.Gyx10a.error_fetching_profile_details, 1);
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.HicDZW) {
            IMpOqqn.rjljd6i(getContext(), getResources().getString(net.one97.paytm.upi.Gyx10a.no_connection), getResources().getString(net.one97.paytm.upi.Gyx10a.no_internet));
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.XbU7b) {
            String strEszJ2B0a2 = ((net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.XbU7b) uiError).eszJ2B0a();
            if (strEszJ2B0a2 == null) {
                strEszJ2B0a2 = getString(net.one97.paytm.upi.Gyx10a.something_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a2, "getString(...)");
            }
            ExtensionsKt.jdF33N(this, strEszJ2B0a2, 1);
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.N1vNRFSd) {
            net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.N1vNRFSd n1vNRFSd = (net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.N1vNRFSd) uiError;
            if (!StringsKt.equals(n1vNRFSd.eszJ2B0a(), SDKConstants.MPIN_BACK_PRESS_MESSAGE, true)) {
                String strEszJ2B0a3 = n1vNRFSd.eszJ2B0a();
                if (strEszJ2B0a3 == null) {
                    strEszJ2B0a3 = getString(net.one97.paytm.upi.Gyx10a.something_went_wrong);
                    Intrinsics.checkNotNullExpressionValue(strEszJ2B0a3, "getString(...)");
                }
                ExtensionsKt.jdF33N(this, strEszJ2B0a3, 1);
            }
            ot8ywK();
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.JQAVH) {
            net.one97.paytm.upi.QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), MandateConfirmationDetailActivity.class.getName(), null, "");
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.W7Cnq5) {
            ExtensionsKt.wtGiK9b(this, net.one97.paytm.upi.Gyx10a.something_went_wrong, 1);
        } else if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst) {
            IMpOqqn.uYRSwDm(getContext(), getString(net.one97.paytm.upi.Gyx10a.upi_invalid_amount), getString(net.one97.paytm.upi.Gyx10a.upi_new_request_msg), new IMpOqqn.MY3jR() { // from class: net.one97.paytm.upi.transaction.mandate.confirmation.fragments.XbU7b
                @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
                public final void onDialogDismissed() {
                    NUIvmoc.jMuFaJ(this.eszJ2B0a);
                }
            });
        } else {
            ExtensionsKt.wtGiK9b(this, net.one97.paytm.upi.Gyx10a.something_went_wrong, 1);
        }
    }

    public final void qxaeMne0(Go.AAnYcst it2) {
        hjl7J();
    }

    public final void r3XKhbvb(ArrayList bankList) {
        ActivityMandateConfirmationFragmentBinding activityMandateConfirmationFragmentBindingYx4qN1St = yx4qN1St();
        activityMandateConfirmationFragmentBindingYx4qN1St.icArrowExpand.setEnabled((bankList != null ? bankList.size() : 0) != 1);
        if (activityMandateConfirmationFragmentBindingYx4qN1St.icArrowExpand.isEnabled()) {
            ImageView icArrowExpand = activityMandateConfirmationFragmentBindingYx4qN1St.icArrowExpand;
            Intrinsics.checkNotNullExpressionValue(icArrowExpand, "icArrowExpand");
            ZKBAd.osx7Pl0E(icArrowExpand);
        } else {
            ImageView icArrowExpand2 = activityMandateConfirmationFragmentBindingYx4qN1St.icArrowExpand;
            Intrinsics.checkNotNullExpressionValue(icArrowExpand2, "icArrowExpand");
            ZKBAd.aXYSYCVY(icArrowExpand2);
        }
    }

    public final void rqdlQdup(String flowName) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new W7Cnq5(), true, true, flowName, "mandate_eas", "", "", null, null, null, 1792, null);
        }
    }

    public final void s6YWl(Go.MY3jR addBankAccountItemViewUIModel) {
        yx4qN1St().tvCheckBalance.setText(addBankAccountItemViewUIModel.eLbhX59K());
        yx4qN1St().tvSelectedAccount.setText(addBankAccountItemViewUIModel.zDWsfFRp());
        yx4qN1St().ivSelectedBankIcon.setImageDrawable(addBankAccountItemViewUIModel.ivfTYNl());
        yx4qN1St().tvCheckBalance.setTextColor(ExtensionsKt.ivfTYNl(this, net.one97.paytm.upi.HicDZW.black));
        yx4qN1St().tvCheckBalance.setEnabled(false);
        i73tA(getString(net.one97.paytm.upi.Gyx10a.mandate_bt_text_open_new_account));
    }

    public final void vpxfL5(UpiSinglePspBankAccount upiProfileDefaultBank) {
        String vpa;
        if (upiProfileDefaultBank != null) {
            Intent intent = new Intent(getContext(), (Class<?>) UpiSetMPINActivity.class);
            MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel = null;
            }
            String payerVpa = mandateConfirmationViewModel.aaT6EaG().getPayerVpa();
            if (payerVpa == null || StringsKt.isBlank(payerVpa)) {
                UpiBankPspDetail pspLinkedAccount = upiProfileDefaultBank.getPspLinkedAccount();
                vpa = pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null;
            } else {
                MandateConfirmationViewModel mandateConfirmationViewModel2 = this.confirmationViewModel;
                if (mandateConfirmationViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel2 = null;
                }
                vpa = String.valueOf(mandateConfirmationViewModel2.aaT6EaG().getPayerVpa());
            }
            List listListOf = CollectionsKt.listOf(upiProfileDefaultBank);
            Intrinsics.checkNotNull(vpa);
            intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, new ItX6BnZf.MY3jR(null, vpa).dUI84(listListOf).eszJ2B0a());
            startActivityForResult(intent, this.resetPinRequestCode);
        }
    }

    @Override // Do.N1vNRFSd
    public String wPmIc() {
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (zECWbFJ()) {
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.confirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel2;
            }
            int i10 = AAnYcst.eLbhX59K[mandateConfirmationViewModel.gUh8W().ordinal()];
            if (i10 == 1 || i10 == 2) {
                return "/IPO_Payment_Update_Request";
            }
            return i10 != 3 ? "/IPO_Payment_Creation_Request" : "/IPO_Collect_Execution";
        }
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        int i11 = AAnYcst.eLbhX59K[mandateConfirmationViewModel3.gUh8W().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return "/Automatic_Payment_Collect_Update";
        }
        if (i11 != 3) {
            return "/Automatic_Payment_Creation";
        }
        MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
        if (mandateConfirmationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel4 = null;
        }
        if (mandateConfirmationViewModel4.p9kPGd()) {
            MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
            if (mandateConfirmationViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel5;
            }
            String accRefId = mandateConfirmationViewModel.aaT6EaG().getAccRefId();
            if (accRefId != null && !StringsKt.isBlank(accRefId)) {
                return "/Automatic_Payment_Collect_Execution";
            }
        }
        return "/Automatic_Payment_Creation";
    }

    public final void ydWkWRd() {
        Bundle arguments;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        if (mandateConfirmationViewModel.p9kPGd() || (arguments = getArguments()) == null) {
            return;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        Serializable serializable = arguments.getSerializable(Bo.AAnYcst.class.getSimpleName());
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.deeplink.model.MandateConfirmationUiModelPlugin");
        mandateConfirmationViewModel3.smw6jwGK((Bo.AAnYcst) serializable);
        MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
        if (mandateConfirmationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
        } else {
            mandateConfirmationViewModel2 = mandateConfirmationViewModel4;
        }
        Serializable serializable2 = arguments.getSerializable(Hj.LNd998w.class.getSimpleName());
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.constants.MandateSource");
        mandateConfirmationViewModel2.um2Aw((Hj.LNd998w) serializable2);
    }

    public final ActivityMandateConfirmationFragmentBinding yx4qN1St() {
        androidx.databinding.VI3TfJlk vI3TfJlkMEx3H = mEx3H();
        Intrinsics.checkNotNull(vI3TfJlkMEx3H, "null cannot be cast to non-null type net.one97.paytm.upi.databinding.ActivityMandateConfirmationFragmentBinding");
        return (ActivityMandateConfirmationFragmentBinding) vI3TfJlkMEx3H;
    }

    @Override // Do.N1vNRFSd
    public boolean zECWbFJ() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        return mandateConfirmationViewModel.aaT6EaG().isIPOTxn();
    }

    public final UpiSinglePspBankAccount zLvhw() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        String amount = mandateConfirmationViewModel.aaT6EaG().getAmount();
        if (amount == null) {
            return null;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
        if (mandateConfirmationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel4 = null;
        }
        String bankFilterType = mandateConfirmationViewModel4.aaT6EaG().getBankFilterType();
        MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
        if (mandateConfirmationViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel5 = null;
        }
        boolean zIsIPOTxn = mandateConfirmationViewModel5.aaT6EaG().isIPOTxn();
        MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
        if (mandateConfirmationViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
        } else {
            mandateConfirmationViewModel2 = mandateConfirmationViewModel6;
        }
        return mandateConfirmationViewModel3.m8rcW6(bankFilterType, zIsIPOTxn, amount, mandateConfirmationViewModel2.aaT6EaG().getAccRefId());
    }

    @Override // Do.N1vNRFSd
    public String zQo6G() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        int i10 = AAnYcst.eLbhX59K[mandateConfirmationViewModel.gUh8W().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "/Automatic_Payment_Collect_Update";
        }
        if (i10 != 3) {
            return "/Automatic_Payment_create_cashier_screen";
        }
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        if (mandateConfirmationViewModel3.p9kPGd()) {
            MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
            if (mandateConfirmationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel4;
            }
            String accRefId = mandateConfirmationViewModel2.aaT6EaG().getAccRefId();
            if (accRefId != null && !StringsKt.isBlank(accRefId)) {
                return "/Automatic_Payment_Execution_cashier_screen";
            }
        }
        return "/Automatic_Payment_create_cashier_screen";
    }

    public final String hTBFqFPh() {
        MandateConfirmationViewModel mandateConfirmationViewModel = this.confirmationViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        String str = lOwuPvixBgDWa.MGKLSwDwZ;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            mandateConfirmationViewModel = null;
        }
        if (mandateConfirmationViewModel.p9kPGd()) {
            MandateConfirmationViewModel mandateConfirmationViewModel3 = this.confirmationViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                mandateConfirmationViewModel3 = null;
            }
            if (mandateConfirmationViewModel3.aaT6EaG().isIPOTxn()) {
                yx4qN1St();
                String string = getString(net.one97.paytm.upi.Gyx10a.ipo_payment_request_detail_screen);
                MandateConfirmationViewModel mandateConfirmationViewModel4 = this.confirmationViewModel;
                if (mandateConfirmationViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                } else {
                    mandateConfirmationViewModel2 = mandateConfirmationViewModel4;
                }
                return mandateConfirmationViewModel2.gUh8W() == Hj.LNd998w.PAYEE_UPDATE ? getString(net.one97.paytm.upi.Gyx10a.ipo_update_payment_request_detail_screen) : string;
            }
        }
        yx4qN1St();
        MandateConfirmationViewModel mandateConfirmationViewModel5 = this.confirmationViewModel;
        if (mandateConfirmationViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            mandateConfirmationViewModel5 = null;
        }
        if (mandateConfirmationViewModel5.gUh8W() == Hj.LNd998w.PAYEE_UPDATE) {
            MandateConfirmationViewModel mandateConfirmationViewModel6 = this.confirmationViewModel;
            if (mandateConfirmationViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                mandateConfirmationViewModel6 = null;
            }
            if (Intrinsics.areEqual(mandateConfirmationViewModel6.aaT6EaG().getAmountRule(), "MAX")) {
                MandateConfirmationViewModel mandateConfirmationViewModel7 = this.confirmationViewModel;
                if (mandateConfirmationViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                } else {
                    mandateConfirmationViewModel2 = mandateConfirmationViewModel7;
                }
                String accRefId = mandateConfirmationViewModel2.aaT6EaG().getAccRefId();
                return (accRefId == null || StringsKt.isBlank(accRefId)) ? getString(net.one97.paytm.upi.Gyx10a.confirm_to_update_schedule_payment, getString(net.one97.paytm.upi.Gyx10a.upi_mandate_upto)) : getString(net.one97.paytm.upi.Gyx10a.confirm_to_update_collect_payment_title, getString(net.one97.paytm.upi.Gyx10a.upi_mandate_upto));
            }
            MandateConfirmationViewModel mandateConfirmationViewModel8 = this.confirmationViewModel;
            if (mandateConfirmationViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel8;
            }
            String accRefId2 = mandateConfirmationViewModel2.aaT6EaG().getAccRefId();
            if (accRefId2 == null || StringsKt.isBlank(accRefId2)) {
                String string2 = getString(net.one97.paytm.upi.Gyx10a.confirm_to_update_schedule_payment, "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return StringsKt.trim((CharSequence) string2).toString();
            }
            String string3 = getString(net.one97.paytm.upi.Gyx10a.confirm_to_update_collect_payment_title, "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return StringsKt.trim((CharSequence) string3).toString();
        }
        MandateConfirmationViewModel mandateConfirmationViewModel9 = this.confirmationViewModel;
        if (mandateConfirmationViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            mandateConfirmationViewModel9 = null;
        }
        if (Intrinsics.areEqual(mandateConfirmationViewModel9.aaT6EaG().getAmountRule(), "MAX")) {
            MandateConfirmationViewModel mandateConfirmationViewModel10 = this.confirmationViewModel;
            if (mandateConfirmationViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel10;
            }
            String accRefId3 = mandateConfirmationViewModel2.aaT6EaG().getAccRefId();
            return (accRefId3 == null || StringsKt.isBlank(accRefId3)) ? getString(net.one97.paytm.upi.Gyx10a.confirm_to_scheduled_payment_title, getString(net.one97.paytm.upi.Gyx10a.upi_mandate_upto)) : getString(net.one97.paytm.upi.Gyx10a.confirm_to_update_collect_payment_title, getString(net.one97.paytm.upi.Gyx10a.upi_mandate_upto));
        }
        MandateConfirmationViewModel mandateConfirmationViewModel11 = this.confirmationViewModel;
        if (mandateConfirmationViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        } else {
            mandateConfirmationViewModel2 = mandateConfirmationViewModel11;
        }
        String accRefId4 = mandateConfirmationViewModel2.aaT6EaG().getAccRefId();
        if (accRefId4 == null || StringsKt.isBlank(accRefId4)) {
            String string4 = getString(net.one97.paytm.upi.Gyx10a.confirm_to_scheduled_payment_title, "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return StringsKt.trim((CharSequence) string4).toString();
        }
        String string5 = getString(net.one97.paytm.upi.Gyx10a.confirm_to_update_collect_payment_title, "");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return StringsKt.trim((CharSequence) string5).toString();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements net.one97.paytm.upi.common.util.Bv3FS.AAnYcst {
        public XbU7b() {
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            MandateConfirmationViewModel mandateConfirmationViewModel = NUIvmoc.this.confirmationViewModel;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                mandateConfirmationViewModel = null;
            }
            Go.AAnYcst aAnYcst = mandateConfirmationViewModel.get_selectedCheckBalanceBankAccountItem();
            if (aAnYcst != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel2 = NUIvmoc.this.confirmationViewModel;
                if (mandateConfirmationViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationViewModel");
                    mandateConfirmationViewModel2 = null;
                }
                mandateConfirmationViewModel2.nuVNgEgU(aAnYcst, null, null);
            }
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Zj.RFQ3AA8 {
        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
        }
    }
}
