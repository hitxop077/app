package Pe;

import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Vn.PYiNAdIe;
import Zo.CreateMandateUiModelPlugin;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.transition.Slide;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.common.util.UpiWebViewActivity;
import net.one97.paytm.upi.databinding.FragmentUpiMandateMoneyRequestDialogBinding;
import net.one97.paytm.upi.onboarding.profile.view.UpiSetMPINActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.paytm.upi.transaction.mandate.view.MandatePostTransactionActivity;
import net.one97.paytm.upi.transaction.mandate.view.model.PendingMandatePagerItemViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010$\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010\u001bJ\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u0010/J\u0017\u00102\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b2\u0010/J\u0019\u00103\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b3\u0010/J\u0019\u00104\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b4\u0010/J\u0017\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u0010\u0003J\u0017\u00109\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b9\u0010 J\u0019\u0010<\u001a\u00020;2\b\u0010:\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020;2\b\b\u0002\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0018H\u0002¢\u0006\u0004\bC\u0010\u001bJ+\u0010K\u001a\u00020J2\u0006\u0010E\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bK\u0010LJ!\u0010N\u001a\u00020\u00042\u0006\u0010M\u001a\u00020J2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\n¢\u0006\u0004\bP\u0010\fJ)\u0010U\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020>2\u0006\u0010R\u001a\u00020>2\b\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u00042\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b[\u0010/J\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\\\u0010/J\u0017\u0010]\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b]\u0010/J\u0017\u0010^\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b^\u0010/J\u0017\u0010_\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b_\u0010/J\u0017\u0010`\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b`\u0010/R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010y\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u0089\u0001\u001a\u00020\u00188\u0002X\u0082D¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u00188\u0002X\u0082D¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0086\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u00188\u0002X\u0082D¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0086\u0001¨\u0006\u0090\u0001"}, d2 = {"LPe/IJQvNt;", "LQe/XbU7b;", "<init>", "()V", "", "k3ZBqHt3", "o5jRF", "hmKWj3", "initView", "jMuFaJ", "", "zqnm7T", "()Z", "hTBFqFPh", "vpxfL5", "bglEEIR", "qi41xwp", "iQdQxA", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "kNsovV", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)Z", "ii763sXT", "hKDYFgjB", "", "flowName", "zHXKq7", "(Ljava/lang/String;)V", "wfoNLtWI", "LIo/HicDZW;", "mandateItem", "aIDER", "(LIo/HicDZW;)V", "response", "Lso/RFQ3AA8;", "mandateRequestInvokeSource", "eeNMl", "(LIo/HicDZW;Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;Lso/RFQ3AA8;)V", "aDAs2Wj", "showLoader", "hideLoader", "action", "qCGxj", "Lxo/MY3jR;", "bbm3Ae8Q", "()Lxo/MY3jR;", "qxaeMne0", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)V", "oUtADv", "zLvhw", "bnJzqfq", "ot8ywK", "yx4qN1St", "isShow", "aI4k8", "(Z)V", "yCg4C59z", "egPsQi", "amount", "Landroid/text/Spannable;", "xUx1Ru", "(Ljava/lang/String;)Landroid/text/Spannable;", "", "noteValue", "b2Rm3GCi", "(I)Landroid/text/Spannable;", "sTxnId", "l9JoL", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "gPR8wSDL", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "pWVfDNv", "d3penA", "jjhZYMmG", "jMJwZ", "nQhc4EwB", "pfHToxF", "vskcqLTQ", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "pz7TsV", "Lxo/MY3jR;", "upiPaymentRequestListener", "Lnet/one97/paytm/upi/databinding/FragmentUpiMandateMoneyRequestDialogBinding;", "dNE3s", "Lnet/one97/paytm/upi/databinding/FragmentUpiMandateMoneyRequestDialogBinding;", "binding", "LPe/NUIvmoc;", "i2VlO", "LPe/NUIvmoc;", "reasonBottomSheet", "LPe/VI3TfJlk;", "zigsCJW", "LPe/VI3TfJlk;", "blockUserInformationFragment", "LPe/N1vNRFSd;", "ca3iT", "LPe/N1vNRFSd;", "actionsButtonSheetFragment", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "bBHqyf", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "bankViewModel", "xnFvJEz", "LIo/HicDZW;", "selectedPendingRequest", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "cOkM2", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "pendingMandateViewModel", "LHj/LNd998w;", "sRtu3PUY", "LHj/LNd998w;", "mandateSource", "ytgMq", "Ljava/lang/String;", "pspName", "lw3QOa", "umn", "qLTwSRg", "rrn", "kEFka3", "source", "nhkrxQ", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IJQvNt extends Qe.XbU7b {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public MandateConfirmationViewModel bankViewModel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public PendingMandatePagerItemViewModel pendingMandateViewModel;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Pe.N1vNRFSd actionsButtonSheetFragment;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public FragmentUpiMandateMoneyRequestDialogBinding binding;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public NUIvmoc reasonBottomSheet;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public p722xo.MY3jR upiPaymentRequestListener;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Hj.LNd998w mandateSource;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public MandateItem selectedPendingRequest;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public VI3TfJlk blockUserInformationFragment;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gzG2nSGx = 8;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String pspName = "";

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final String umn = "umn";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final String rrn = "rrn";

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final String source = "source";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ge.AAnYcst.values().length];
            try {
                iArr[Ge.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ge.AAnYcst.AUTHENTICATION_FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ge.AAnYcst.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Ge.AAnYcst.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Ho.MY3jR.AAnYcst.values().length];
            try {
                iArr2[Ho.MY3jR.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Ho.MY3jR.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.values().length];
            try {
                iArr3[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            eLbhX59K = iArr3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Zj.RFQ3AA8 {
        public final /* synthetic */ MandateItem aXYSYCVY;

        public LNd998w(MandateItem mandateItem) {
            this.aXYSYCVY = mandateItem;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            IJQvNt.this.hideLoader();
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            IJQvNt.this.hideLoader();
            if (z10) {
                IJQvNt.this.tGEOvI2().hk3cm(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: renamed from: Pe.IJQvNt$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IJQvNt eszJ2B0a(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str) {
            IJQvNt iJQvNt = new IJQvNt();
            Bundle bundle = new Bundle();
            bundle.putSerializable(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g.class.getSimpleName(), qChIE25g);
            bundle.putSerializable(Pj.N1vNRFSd.class.getSimpleName(), n1vNRFSd);
            bundle.putString("directJourney", str);
            iJQvNt.setArguments(bundle);
            return iJQvNt;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public N1vNRFSd(Function1 function) {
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

    private final void aDAs2Wj() {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g != null) {
            aI4k8(false);
            oUtADv(qChIE25g);
        }
        qCGxj("block_clicked");
    }

    private final void aI4k8(boolean isShow) {
        Bundle arguments = getArguments();
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = null;
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string == null || StringsKt.isBlank(string)) {
            if (isShow) {
                yCg4C59z();
                FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = this.binding;
                if (fragmentUpiMandateMoneyRequestDialogBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentUpiMandateMoneyRequestDialogBinding = fragmentUpiMandateMoneyRequestDialogBinding2;
                }
                fragmentUpiMandateMoneyRequestDialogBinding.parentConst.setVisibility(0);
                return;
            }
            yCg4C59z();
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentUpiMandateMoneyRequestDialogBinding = fragmentUpiMandateMoneyRequestDialogBinding3;
            }
            fragmentUpiMandateMoneyRequestDialogBinding.parentConst.setVisibility(4);
        }
    }

    private final void aIDER(final MandateItem mandateItem) {
        this.selectedPendingRequest = mandateItem;
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = this.pendingMandateViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (pendingMandatePagerItemViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
            pendingMandatePagerItemViewModel = null;
        }
        pendingMandatePagerItemViewModel.hk3cm(mandateItem);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.bankViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                mandateConfirmationViewModel2 = null;
            }
            mandateConfirmationViewModel2.rOicYIrx(activity, mandateItem.getMandateTransactionType(), mandateItem.getAccRefId());
        }
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.bankViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            mandateConfirmationViewModel3 = null;
        }
        mandateConfirmationViewModel3.lRish().removeObservers(getViewLifecycleOwner());
        MandateConfirmationViewModel mandateConfirmationViewModel4 = this.bankViewModel;
        if (mandateConfirmationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
        } else {
            mandateConfirmationViewModel = mandateConfirmationViewModel4;
        }
        mandateConfirmationViewModel.lRish().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Pe.ZTkvew3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.yuVF0a(this.njNibPNp, mandateItem, (Ho.MY3jR) obj);
            }
        }));
    }

    public static final Unit ag50RLn1(IJQvNt iJQvNt, Ge.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        iJQvNt.hideLoader();
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = iJQvNt.upiPendingRequestModel;
            if (qChIE25g2 != null && (qChIE25g = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a()) != null && StringsKt.equals(qChIE25g2.getTxnId(), qChIE25g.getTxnId(), true)) {
                iJQvNt.qxaeMne0(qChIE25g);
            }
        } else if (i10 == 2) {
            iJQvNt.zHXKq7("mandate_spam");
        }
        return Unit.INSTANCE;
    }

    private final p722xo.MY3jR bbm3Ae8Q() {
        p722xo.MY3jR mY3jR = this.upiPaymentRequestListener;
        if (mY3jR == null) {
            return null;
        }
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiPaymentRequestListener");
        return null;
    }

    public static final Unit eLTtT(IJQvNt iJQvNt, MandateItem mandateItem) {
        iJQvNt.tGEOvI2().hk3cm(mandateItem);
        return Unit.INSTANCE;
    }

    private final void eeNMl(MandateItem response, net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel, p573so.RFQ3AA8 mandateRequestInvokeSource) {
        List list;
        String strJoinToString$default;
        String vpa;
        net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails;
        String accRefId;
        hideLoader();
        this.mandateSource = net.one97.paytm.upi.common.util.U080F.eszJ2B0a.osx7Pl0E(upiPendingRequestModel, response.getAccRefId());
        MandateConfirmationViewModel mandateConfirmationViewModel = this.bankViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            mandateConfirmationViewModel = null;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount = mandateConfirmationViewModel.get_defaultBank();
        String str = "";
        if (upiSinglePspBankAccount != null) {
            Hj.LNd998w lNd998w = this.mandateSource;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w = null;
            }
            Hj.LNd998w lNd998w2 = Hj.LNd998w.COLLECT_AUTH;
            if (lNd998w == lNd998w2) {
                Context context = getContext();
                if (context != null) {
                    MandateConfirmationDetailActivity.Companion companion = MandateConfirmationDetailActivity.INSTANCE;
                    Oo.MY3jR mY3jR = Oo.MY3jR.eszJ2B0a;
                    if (upiPendingRequestModel != null && (mandateDetails = upiPendingRequestModel.getMandateDetails()) != null && (accRefId = mandateDetails.getAccRefId()) != null) {
                        str = accRefId;
                    }
                    MandateConfirmationDetailActivity.Companion.eLbhX59K(companion, mY3jR.aXYSYCVY(response, context, str), lNd998w2, 0L, so.RFQ3AA8.AAnYcst.INSTANCE, 4, null);
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    if (activity != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (response.getAccRefId() == null) {
            Hj.LNd998w lNd998w3 = this.mandateSource;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w3 = null;
            }
            Hj.LNd998w lNd998w4 = Hj.LNd998w.COLLECT;
            if (lNd998w3 == lNd998w4) {
                Context context2 = getContext();
                if (context2 != null) {
                    MandateConfirmationDetailActivity.Companion.eLbhX59K(MandateConfirmationDetailActivity.INSTANCE, Oo.MY3jR.eszJ2B0a.aXYSYCVY(response, context2, ""), lNd998w4, 0L, so.RFQ3AA8.AAnYcst.INSTANCE, 4, null);
                    Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                    if (activity2 != null) {
                        activity2.finish();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (upiSinglePspBankAccount != null) {
            Hj.LNd998w lNd998w5 = this.mandateSource;
            if (lNd998w5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w5 = null;
            }
            Hj.LNd998w lNd998w6 = Hj.LNd998w.PAYEE_UPDATE;
            if (lNd998w5 == lNd998w6) {
                Context context3 = getContext();
                if (context3 != null) {
                    MandateConfirmationDetailActivity.Companion companion2 = MandateConfirmationDetailActivity.INSTANCE;
                    Oo.MY3jR mY3jR2 = Oo.MY3jR.eszJ2B0a;
                    String derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId();
                    Intrinsics.checkNotNull(derivedAccRefId);
                    MandateConfirmationDetailActivity.Companion.eLbhX59K(companion2, mY3jR2.aXYSYCVY(response, context3, derivedAccRefId), lNd998w6, 0L, so.RFQ3AA8.AAnYcst.INSTANCE, 4, null);
                    Activity activity3 = context3 instanceof Activity ? (Activity) context3 : null;
                    if (activity3 != null) {
                        activity3.finish();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        UpiPluginBankLAPActivity.Companion.osx7Pl0E(UpiPluginBankLAPActivity.INSTANCE, this, 1009, "upi_mandate_request_money", null, null, false, null, false, false, false, null, 2040, null);
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.bankViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
        } else {
            mandateConfirmationViewModel2 = mandateConfirmationViewModel3;
        }
        Ho.MY3jR mY3jR3 = (Ho.MY3jR) mandateConfirmationViewModel2.lRish().getValue();
        if (mY3jR3 == null || (list = (List) mY3jR3.eszJ2B0a()) == null || (strJoinToString$default = CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: Pe.ZQB7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.r3XKhbvb((UpiSinglePspBankAccount) obj);
            }
        }, 31, null)) == null || (vpa = response.getPayee().getVpa()) == null) {
            return;
        }
        p746yj.Qq2TyU2J.zDWsfFRp(requireContext(), "/Automatic_Payment_Collect_Creation", "Link_Another_Bank_clicked", "yes", strJoinToString$default, "", vpa, response.getAmount(), "/Automatic_Payment_create_bottomsheet", "TPAP_UPI");
    }

    public static final Unit gqSXcI(IJQvNt iJQvNt, net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg gU39Hcg) {
        if (gU39Hcg != null) {
            int i10 = AAnYcst.eLbhX59K[gU39Hcg.eLbhX59K().ordinal()];
            if (i10 == 1) {
                iJQvNt.hideLoader();
                iJQvNt.showToast(iJQvNt.getString(net.one97.paytm.moneytransfer.XR9Xco.some_went_wrong));
            } else if (i10 == 2) {
                iJQvNt.hideLoader();
                iJQvNt.hKDYFgjB();
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                iJQvNt.showLoader();
            }
        }
        return Unit.INSTANCE;
    }

    private final void hKDYFgjB() {
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = this.pendingMandateViewModel;
        Hj.LNd998w lNd998w = null;
        if (pendingMandatePagerItemViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
            pendingMandatePagerItemViewModel = null;
        }
        MandateDefaultResponseModelPlugin mandateDefaultResponseModel = pendingMandatePagerItemViewModel.getMandateDefaultResponseModel();
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel2 = this.pendingMandateViewModel;
        if (pendingMandatePagerItemViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
            pendingMandatePagerItemViewModel2 = null;
        }
        CreateMandateUiModelPlugin createMandateUiModelPluginUeK9oLv = pendingMandatePagerItemViewModel2.ueK9oLv();
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g != null) {
            net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails = qChIE25g.getMandateDetails();
            if (StringsKt.equals(mandateDetails != null ? mandateDetails.getUmn() : null, createMandateUiModelPluginUeK9oLv.getUmn(), true)) {
                Context context = getContext();
                if (context != null) {
                    MandatePostTransactionActivity.Companion companion = MandatePostTransactionActivity.INSTANCE;
                    Intrinsics.checkNotNull(mandateDefaultResponseModel);
                    Hj.LNd998w lNd998w2 = this.mandateSource;
                    if (lNd998w2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                    } else {
                        lNd998w = lNd998w2;
                    }
                    companion.eszJ2B0a(context, mandateDefaultResponseModel, createMandateUiModelPluginUeK9oLv, lNd998w);
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
    }

    public static final void hYBrF(IJQvNt iJQvNt, View view) {
        if (!Qe.XbU7b.k1LND7E1(iJQvNt, null, 1, null) || iJQvNt.upiPendingRequestModel == null) {
            return;
        }
        iJQvNt.aDAs2Wj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding.upiPay.setEnabled(true);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding3 = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding3.upiPay.setVisibility(0);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding4 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding4 = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding4.upiDecline.setVisibility(0);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding5 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding5 = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding5.upiProgressBar.setVisibility(8);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding6 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding6;
        }
        LottieAnimationView upiProgressBar = fragmentUpiMandateMoneyRequestDialogBinding2.upiProgressBar;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.upi.common.util.N1vNRFSd.eLbhX59K(upiProgressBar, false, true);
    }

    private final void hmKWj3() {
        String payeeName;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding = null;
        }
        TextView textView = fragmentUpiMandateMoneyRequestDialogBinding.upiBankName;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        textView.setText((qChIE25g == null || (payeeName = qChIE25g.getPayeeName()) == null) ? null : net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(payeeName));
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding3 = null;
        }
        TextView textView2 = fragmentUpiMandateMoneyRequestDialogBinding3.upiBankUpiid;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
        textView2.setText(qChIE25g2 != null ? qChIE25g2.getPayeeVa() : null);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
        String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g3 != null ? qChIE25g3.getAmount() : null);
        if (gPR8wSDL()) {
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding4 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding4 = null;
            }
            fragmentUpiMandateMoneyRequestDialogBinding4.upiPaymentRequest.setText(getString(net.one97.paytm.moneytransfer.XR9Xco.header_popup_ipo_request_text));
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding5 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding5 = null;
            }
            PaytmButton paytmButton = fragmentUpiMandateMoneyRequestDialogBinding5.upiPay;
            int i10 = net.one97.paytm.moneytransfer.XR9Xco.pay_popup_ipo_request;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = this.upiPendingRequestModel;
            Intrinsics.checkNotNull(qChIE25g4);
            paytmButton.setText(getString(i10, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g4.getAmount())));
        } else {
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding6 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding6 = null;
            }
            fragmentUpiMandateMoneyRequestDialogBinding6.upiPaymentRequest.setText(getString(net.one97.paytm.moneytransfer.XR9Xco.header_popup_mandate_request_text));
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g5 = this.upiPendingRequestModel;
            if (qChIE25g5 != null) {
                if (kNsovV(qChIE25g5)) {
                    strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g5.getFirstDebitAmount());
                    FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding7 = this.binding;
                    if (fragmentUpiMandateMoneyRequestDialogBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentUpiMandateMoneyRequestDialogBinding7 = null;
                    }
                    fragmentUpiMandateMoneyRequestDialogBinding7.upiPay.setText(getString(net.one97.paytm.moneytransfer.XR9Xco.mandate_req_popup_pay_cta1, strCeTXybVl));
                } else {
                    FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding8 = this.binding;
                    if (fragmentUpiMandateMoneyRequestDialogBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentUpiMandateMoneyRequestDialogBinding8 = null;
                    }
                    fragmentUpiMandateMoneyRequestDialogBinding8.upiPay.setText(getString(net.one97.paytm.moneytransfer.XR9Xco.mandate_req_popup_pay_cta2));
                }
            }
        }
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding9 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding9;
        }
        fragmentUpiMandateMoneyRequestDialogBinding2.tvUpiAmount.setText(getString(net.one97.paytm.moneytransfer.XR9Xco.upi_rupee) + ((Object) strCeTXybVl));
    }

    private final void initView() {
        ii763sXT();
        iQdQxA();
        qi41xwp();
        bglEEIR();
        jMuFaJ();
        vpxfL5();
    }

    private final void l9JoL(String sTxnId) {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        gU39Hcg.uTIfLNK0();
        gU39Hcg.qLLw0g(gU39Hcg.aXYSYCVY(sTxnId, ""));
    }

    public static final void lJbmTkk(IJQvNt iJQvNt, View view) {
        String isIpoTxn;
        iJQvNt.showLoader();
        if (!iJQvNt.zqnm7T() && !iJQvNt.hTBFqFPh()) {
            iJQvNt.wfoNLtWI();
            iJQvNt.qCGxj("Create_proceed_cashier_sheet_clicked");
            return;
        }
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = iJQvNt.upiPendingRequestModel;
        MandateItem mandateItemEszJ2B0a = qChIE25g != null ? Oo.MY3jR.eszJ2B0a.eszJ2B0a(qChIE25g) : null;
        if (mandateItemEszJ2B0a != null) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = iJQvNt.upiPendingRequestModel;
            String str = (qChIE25g2 == null || (isIpoTxn = qChIE25g2.getIsIpoTxn()) == null || !StringsKt.equals(isIpoTxn, "Y", true)) ? "paytmmp://upi_mandate_landing?" : "paytmmp://upi_ipo_landing?";
            String str2 = str + iJQvNt.umn + p497q7.SFMiYa.EQUAL_TO + mandateItemEszJ2B0a.getUmn() + "&" + iJQvNt.rrn + p497q7.SFMiYa.EQUAL_TO + mandateItemEszJ2B0a.getRrn() + "&" + iJQvNt.source + "=request_popup";
            Context context = iJQvNt.getContext();
            if (context != null) {
                net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().myMyVU(context, "", str2);
            }
        }
        FragmentActivity activity = iJQvNt.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void nXpFZpm(IJQvNt iJQvNt, View view) {
        if (Qe.XbU7b.k1LND7E1(iJQvNt, null, 1, null)) {
            iJQvNt.showLoader();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = iJQvNt.upiPendingRequestModel;
            if (qChIE25g != null) {
                iJQvNt.pWVfDNv(qChIE25g);
            }
        }
    }

    public static final IJQvNt nixfT0(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str) {
        return INSTANCE.eszJ2B0a(qChIE25g, n1vNRFSd, str);
    }

    private final void o5jRF() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g.class.getSimpleName()) : null;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = serializable instanceof net.one97.paytm.pluginupi.common.model.transaction.QChIE25g ? (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) serializable : null;
            this.upiPendingRequestModel = qChIE25g;
            this.mandateSource = net.one97.paytm.upi.common.util.U080F.dUI84(net.one97.paytm.upi.common.util.U080F.eszJ2B0a, qChIE25g, null, 2, null);
        }
    }

    private final void oUtADv(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        if (this.actionsButtonSheetFragment == null) {
            this.actionsButtonSheetFragment = Pe.N1vNRFSd.INSTANCE.eszJ2B0a();
        }
        Pe.N1vNRFSd n1vNRFSd = this.actionsButtonSheetFragment;
        Pe.N1vNRFSd n1vNRFSd2 = null;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionsButtonSheetFragment");
            n1vNRFSd = null;
        }
        if (n1vNRFSd.isVisible()) {
            return;
        }
        Pe.N1vNRFSd n1vNRFSd3 = this.actionsButtonSheetFragment;
        if (n1vNRFSd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionsButtonSheetFragment");
            n1vNRFSd3 = null;
        }
        Bundle arguments = getArguments();
        n1vNRFSd3.sxFvHXY(upiPendingRequestModel, "/Automatic_Payment_create_request_pop-up", this, arguments != null ? arguments.getString("directJourney") : null);
        Pe.N1vNRFSd n1vNRFSd4 = this.actionsButtonSheetFragment;
        if (n1vNRFSd4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionsButtonSheetFragment");
        } else {
            n1vNRFSd2 = n1vNRFSd4;
        }
        n1vNRFSd2.show(getChildFragmentManager(), Pe.N1vNRFSd.class.getSimpleName());
    }

    private final void ot8ywK(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        if (upiPendingRequestModel != null) {
            if (this.reasonBottomSheet == null) {
                this.reasonBottomSheet = NUIvmoc.INSTANCE.eszJ2B0a();
            }
            NUIvmoc nUIvmoc = this.reasonBottomSheet;
            NUIvmoc nUIvmoc2 = null;
            if (nUIvmoc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
                nUIvmoc = null;
            }
            if (!nUIvmoc.isVisible()) {
                NUIvmoc nUIvmoc3 = this.reasonBottomSheet;
                if (nUIvmoc3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
                    nUIvmoc3 = null;
                }
                nUIvmoc3.oTNo2(upiPendingRequestModel, this);
            }
            NUIvmoc nUIvmoc4 = this.reasonBottomSheet;
            if (nUIvmoc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
            } else {
                nUIvmoc2 = nUIvmoc4;
            }
            nUIvmoc2.show(getParentFragmentManager(), NUIvmoc.class.getSimpleName());
        }
        yx4qN1St(upiPendingRequestModel);
    }

    public static final Unit pI1P8L2(IJQvNt iJQvNt, Ge.MY3jR mY3jR) {
        String str;
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            iJQvNt.hideLoader();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = iJQvNt.upiPendingRequestModel;
            if (qChIE25g != null) {
                String umn = qChIE25g.getMandateDetails().getUmn();
                Object objEszJ2B0a = mY3jR.eszJ2B0a();
                MandateItem mandateItem = objEszJ2B0a instanceof MandateItem ? (MandateItem) objEszJ2B0a : null;
                if (StringsKt.equals(umn, mandateItem != null ? mandateItem.getUmn() : null, true)) {
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                    if (StringsKt.equals(n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorCode() : null, "1006", true)) {
                        iJQvNt.zHXKq7("mandate_decline");
                    } else {
                        String umn2 = qChIE25g.getMandateDetails().getUmn();
                        Intrinsics.checkNotNullExpressionValue(umn2, "getUmn(...)");
                        iJQvNt.l9JoL(umn2);
                        iJQvNt.aI4k8(false);
                        iJQvNt.ot8ywK(iJQvNt.upiPendingRequestModel);
                    }
                }
            }
        } else if (i10 == 2) {
            iJQvNt.hideLoader();
            iJQvNt.zHXKq7("mandate_decline");
        } else if (i10 == 3) {
            iJQvNt.showLoader();
        } else if (i10 == 4) {
            iJQvNt.hideLoader();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = iJQvNt.upiPendingRequestModel;
            if (qChIE25g2 != null) {
                String umn3 = qChIE25g2.getMandateDetails().getUmn();
                Object objEszJ2B0a2 = mY3jR.eszJ2B0a();
                MandateItem mandateItem2 = objEszJ2B0a2 instanceof MandateItem ? (MandateItem) objEszJ2B0a2 : null;
                if (StringsKt.equals(umn3, mandateItem2 != null ? mandateItem2.getUmn() : null, true)) {
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = mY3jR.aXYSYCVY();
                    if (n1vNRFSdAXYSYCVY2 == null || (str = n1vNRFSdAXYSYCVY2.getmErrorCode()) == null || !StringsKt.equals(str, "1006", true)) {
                        String umn4 = qChIE25g2.getMandateDetails().getUmn();
                        Intrinsics.checkNotNullExpressionValue(umn4, "getUmn(...)");
                        iJQvNt.l9JoL(umn4);
                        iJQvNt.aI4k8(false);
                        iJQvNt.ot8ywK(iJQvNt.upiPendingRequestModel);
                    } else {
                        iJQvNt.zHXKq7("mandate_decline");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void qCGxj(String action) {
        String str;
        net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails;
        String payeeVa;
        String refCategory;
        String isIpoTxn;
        net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails2;
        String isIpoTxn2;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g != null) {
            String str2 = (qChIE25g == null || (isIpoTxn2 = qChIE25g.getIsIpoTxn()) == null || !StringsKt.equals(isIpoTxn2, "Y", true)) ? "/Automatic_Payment_Creation" : "/IPO_Payment_Creation_Request";
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
            String accRefId = null;
            if (qChIE25g2 == null || (isIpoTxn = qChIE25g2.getIsIpoTxn()) == null || !StringsKt.equals(isIpoTxn, "Y", true)) {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
                if (qChIE25g3 != null && (mandateDetails = qChIE25g3.getMandateDetails()) != null) {
                    accRefId = mandateDetails.getAccRefId();
                }
                str = (accRefId == null || StringsKt.isBlank(accRefId)) ? "/Automatic_Payment_create_request_pop-up" : "/Automatic_Payment_update_request_pop-up";
            } else {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = this.upiPendingRequestModel;
                if (qChIE25g4 != null && (mandateDetails2 = qChIE25g4.getMandateDetails()) != null) {
                    accRefId = mandateDetails2.getAccRefId();
                }
                str = (accRefId == null || StringsKt.isBlank(accRefId)) ? "/IPO_Payment_create_request_pop-up" : "/IPO_update_request_pop-up";
            }
            String str3 = str;
            Context context = getContext();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g5 = this.upiPendingRequestModel;
            String str4 = (qChIE25g5 == null || (refCategory = qChIE25g5.getRefCategory()) == null) ? "" : refCategory;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g6 = this.upiPendingRequestModel;
            p746yj.Qq2TyU2J.zDWsfFRp(context, str2, action, "homepage_pop_up", str4, "", (qChIE25g6 == null || (payeeVa = qChIE25g6.getPayeeVa()) == null) ? "" : payeeVa, "", str3, "TPAP_UPI");
        }
    }

    private final void qxaeMne0(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        if (this.blockUserInformationFragment == null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("block_user_cta_enable", true);
            this.blockUserInformationFragment = VI3TfJlk.INSTANCE.eszJ2B0a(bundle);
        }
        VI3TfJlk vI3TfJlk = this.blockUserInformationFragment;
        VI3TfJlk vI3TfJlk2 = null;
        if (vI3TfJlk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockUserInformationFragment");
            vI3TfJlk = null;
        }
        if (vI3TfJlk.isVisible()) {
            return;
        }
        VI3TfJlk vI3TfJlk3 = this.blockUserInformationFragment;
        if (vI3TfJlk3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockUserInformationFragment");
            vI3TfJlk3 = null;
        }
        vI3TfJlk3.sxFvHXY(upiPendingRequestModel, "/Automatic_Payment_create_request_pop-up", this, null);
        VI3TfJlk vI3TfJlk4 = this.blockUserInformationFragment;
        if (vI3TfJlk4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockUserInformationFragment");
        } else {
            vI3TfJlk2 = vI3TfJlk4;
        }
        vI3TfJlk2.show(getParentFragmentManager(), VI3TfJlk.class.getSimpleName());
    }

    public static final CharSequence r3XKhbvb(UpiSinglePspBankAccount it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String bank = it2.getBank();
        return bank != null ? bank : "";
    }

    public static final Unit s6YWl(IJQvNt iJQvNt, Ho.MY3jR mY3jR) {
        String derivedAccRefId;
        List<UpiSinglePspBankAccount> bankAccountList;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        if (AAnYcst.aXYSYCVY[mY3jR.eLbhX59K().ordinal()] == 1) {
            UpiSetMPINActivity.Companion companion = UpiSetMPINActivity.INSTANCE;
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = (net.one97.paytm.pluginupi.common.model.ItX6BnZf) mY3jR.eszJ2B0a();
            if (itX6BnZf == null || (bankAccountList = itX6BnZf.getBankAccountList()) == null || (upiSinglePspBankAccount = bankAccountList.get(0)) == null || (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) == null) {
                derivedAccRefId = "";
            }
            companion.eLbhX59K(iJQvNt, derivedAccRefId, 1221, true, true, "upi_mandate_request_money", "reset_pin", false);
        } else {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.aXYSYCVY("PaytmTrace", "Forgot Mpin Error");
        }
        return Unit.INSTANCE;
    }

    private final void showLoader() {
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding.upiPay.setEnabled(false);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding3 = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding3.upiPay.setVisibility(4);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding4 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding4 = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding4.upiDecline.setVisibility(4);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding5 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding5 = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding5.upiProgressBar.setVisibility(0);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding6 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding6;
        }
        LottieAnimationView upiProgressBar = fragmentUpiMandateMoneyRequestDialogBinding2.upiProgressBar;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.upi.common.util.N1vNRFSd.eLbhX59K(upiProgressBar, true, true);
    }

    public static final void ujRx4Hw0(IJQvNt iJQvNt, View view) {
        String refUrl;
        FragmentActivity activity = iJQvNt.getActivity();
        if (activity != null) {
            UpiWebViewActivity.Companion companion = UpiWebViewActivity.INSTANCE;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = iJQvNt.upiPendingRequestModel;
            if (qChIE25g == null || (refUrl = qChIE25g.getRefUrl()) == null) {
                refUrl = "";
            }
            UpiWebViewActivity.Companion.aXYSYCVY(companion, activity, refUrl, null, 4, null);
        }
    }

    private final void vpxfL5() {
        tGEOvI2().getDeclinePaymentRequestsLiveData().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Pe.ZnYtB8l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.ydWkWRd(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        tGEOvI2().getOnRequestMarkedAsBlock().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Pe.DrXCNOo9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.ag50RLn1(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = this.pendingMandateViewModel;
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel2 = null;
        if (pendingMandatePagerItemViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
            pendingMandatePagerItemViewModel = null;
        }
        pendingMandatePagerItemViewModel.getOpenSetMpinScreen().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Pe.B7egvu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.s6YWl(this.njNibPNp, (Ho.MY3jR) obj);
            }
        }));
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel3 = this.pendingMandateViewModel;
        if (pendingMandatePagerItemViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
        } else {
            pendingMandatePagerItemViewModel2 = pendingMandatePagerItemViewModel3;
        }
        pendingMandatePagerItemViewModel2.n40GqHTQ().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Pe.Db8eU7XV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.gqSXcI(this.njNibPNp, (net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg) obj);
            }
        }));
        tGEOvI2().get_authorizeMandateLiveData().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Pe.TPlO3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.pI1P8L2(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
    }

    private final void wfoNLtWI() {
        Context context = getContext();
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g);
        String payeeVa = qChIE25g.getPayeeVa();
        Intrinsics.checkNotNullExpressionValue(payeeVa, "getPayeeVa(...)");
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g2);
        p746yj.Qq2TyU2J.zDWsfFRp(context, "upi_collect_pay_v1", "screen_open", "homepage_pop_up", "", "", payeeVa, qChIE25g2.getAmount(), "/mt_enter_amt_screen", "TPAP_UPI");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
            if (qChIE25g3 != null) {
                Unit unit = null;
                MandateItem mandateItemEszJ2B0a = qChIE25g3 != null ? Oo.MY3jR.eszJ2B0a.eszJ2B0a(qChIE25g3) : null;
                if (mandateItemEszJ2B0a != null) {
                    aIDER(mandateItemEszJ2B0a);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            activity.finish();
        }
    }

    private final void yCg4C59z() {
        Slide slide = new Slide(80);
        slide.nZaGFW(300L);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding = null;
        }
        slide.ivfTYNl(fragmentUpiMandateMoneyRequestDialogBinding.parentConst);
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding3;
        }
        View root = fragmentUpiMandateMoneyRequestDialogBinding2.getRoot();
        Intrinsics.checkNotNull(root, "null cannot be cast to non-null type android.view.ViewGroup");
        androidx.transition.RFQ3AA8.aXYSYCVY((ViewGroup) root, slide);
    }

    public static final Unit ydWkWRd(IJQvNt iJQvNt, Ge.MY3jR mY3jR) {
        iJQvNt.hideLoader();
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = iJQvNt.upiPendingRequestModel;
            if (qChIE25g != null) {
                String txnId = qChIE25g.getTxnId();
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                if (StringsKt.equals(txnId, qChIE25g2 != null ? qChIE25g2.getTxnId() : null, true)) {
                    iJQvNt.aI4k8(false);
                    iJQvNt.ot8ywK(iJQvNt.upiPendingRequestModel);
                }
            }
        } else if (i10 == 2) {
            iJQvNt.zHXKq7("mandate_decline");
        }
        return Unit.INSTANCE;
    }

    public static final Unit yuVF0a(IJQvNt iJQvNt, MandateItem mandateItem, Ho.MY3jR mY3jR) {
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        Ho.MY3jR.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.aXYSYCVY[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            MandateConfirmationViewModel mandateConfirmationViewModel2 = iJQvNt.bankViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                mandateConfirmationViewModel2 = null;
            }
            mandateConfirmationViewModel2.lRish().removeObservers(iJQvNt.getViewLifecycleOwner());
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = iJQvNt.upiPendingRequestModel;
            if (qChIE25g != null) {
                net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails = qChIE25g.getMandateDetails();
                if (StringsKt.equals(mandateDetails != null ? mandateDetails.getUmn() : null, mandateItem.getUmn(), true)) {
                    iJQvNt.eeNMl(mandateItem, qChIE25g, so.RFQ3AA8.AAnYcst.INSTANCE);
                }
            }
        } else if (i10 == 2) {
            iJQvNt.hideLoader();
            MandateConfirmationViewModel mandateConfirmationViewModel3 = iJQvNt.bankViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel3;
            }
            mandateConfirmationViewModel.lRish().removeObservers(iJQvNt.getViewLifecycleOwner());
        }
        return Unit.INSTANCE;
    }

    private final void zHXKq7(String flowName) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new RFQ3AA8(), true, true, flowName, "MandateUpiMoneyPagerFragment", "", "", this.pspName, null, null, 1536, null);
        }
    }

    public final Spannable b2Rm3GCi(int noteValue) {
        String string = getString(noteValue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i10 = net.one97.paytm.moneytransfer.XR9Xco.txt_notes;
        SpannableString spannableString = new SpannableString(getString(i10) + " " + string);
        if (!TextUtils.isEmpty(string)) {
            int length = getString(i10).length();
            spannableString.setSpan(null, 0, length, 17);
            Context context = getContext();
            if (context != null) {
                spannableString.setSpan(new ForegroundColorSpan(Yc.XbU7b.eszJ2B0a.eszJ2B0a(context, net.one97.paytm.moneytransfer.U080F.textNoticeStrong, fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.moneytransfer.VI3TfJlk.mt_color_ff9d00))), 0, length, 17);
            }
        }
        return spannableString;
    }

    public final void bglEEIR() {
        int[] iArrRjljd6i = Je.GU39Hcg.rjljd6i();
        Intrinsics.checkNotNullExpressionValue(iArrRjljd6i, "getColorArray(...)");
        int iRandom = ArraysKt.random(iArrRjljd6i, (Random) Random.INSTANCE);
        try {
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding = null;
            }
            UpiCircularImageView receiverIv = fragmentUpiMandateMoneyRequestDialogBinding.receiverIv;
            Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
            String logoUrl = qChIE25g != null ? qChIE25g.getLogoUrl() : null;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
            String payeeName = qChIE25g2 != null ? qChIE25g2.getPayeeName() : null;
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding2 = null;
            }
            Je.AAnYcst.eszJ2B0a(receiverIv, logoUrl, payeeName, fragmentUpiMandateMoneyRequestDialogBinding2.initialsTv, Integer.valueOf(iRandom));
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding3 = null;
            }
            UpiCircularImageView receiverIv2 = fragmentUpiMandateMoneyRequestDialogBinding3.receiverIv;
            Intrinsics.checkNotNullExpressionValue(receiverIv2, "receiverIv");
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
            String payeeName2 = qChIE25g3 != null ? qChIE25g3.getPayeeName() : null;
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding4 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding4 = null;
            }
            Je.AAnYcst.eszJ2B0a(receiverIv2, null, payeeName2, fragmentUpiMandateMoneyRequestDialogBinding4.initialsTv, Integer.valueOf(iRandom));
        }
    }

    public final void bnJzqfq(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        p746yj.Qq2TyU2J.zDWsfFRp(getContext(), "upi_collect_pay_v1", "Create_do_it_later_bottomsheet_clicked", "Create_decline_request_pop_up_bottomsheet", "", "", "", "", "/Automatic_Payment_create_request_pop-up", "TPAP_UPI");
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void d3penA(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        showLoader();
        PaymentRequestVM.vY04b(tGEOvI2(), upiPendingRequestModel, null, 2, null);
        qCGxj("blocked_Click_bottom_sheet");
    }

    public final void egPsQi(final MandateItem mandateItem) {
        String payerPspName;
        String payerDefaultAccRefId;
        this.selectedPendingRequest = mandateItem;
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = this.pendingMandateViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (pendingMandatePagerItemViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
            pendingMandatePagerItemViewModel = null;
        }
        pendingMandatePagerItemViewModel.hk3cm(mandateItem);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.bankViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel2;
            }
            mandateConfirmationViewModel.rOicYIrx(activity, mandateItem.getMandateTransactionType(), mandateItem.getAccRefId());
        }
        showLoader();
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g == null || (payerPspName = qChIE25g.getPayerPspName()) == null) {
            new Function0() { // from class: Pe.VX4rr
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return IJQvNt.eLTtT(this.njNibPNp, mandateItem);
                }
            };
            return;
        }
        this.pspName = payerPspName;
        if (Zj.LNd998w.dUI84(Zj.LNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, payerPspName, null, null, 12, null)) {
            tGEOvI2().hk3cm(mandateItem);
            return;
        }
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
        PaytmActivity paytmActivity = (PaytmActivity) activity2;
        LNd998w lNd998w = new LNd998w(mandateItem);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
        if (qChIE25g2 == null || (payerDefaultAccRefId = qChIE25g2.getPayerDefaultAccRefId()) == null) {
            payerDefaultAccRefId = "";
        }
        Zj.LNd998w.zDWsfFRp(paytmActivity, lNd998w, true, false, "Decline Mandate Request", "HomePopUP", "deb local check fail", "", payerPspName, payerDefaultAccRefId, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
    }

    public final boolean gPR8wSDL() {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        return StringsKt.equals(qChIE25g != null ? qChIE25g.getIsIpoTxn() : null, "y", true);
    }

    public final boolean hTBFqFPh() {
        String isIpoTxn;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        return (qChIE25g == null || (isIpoTxn = qChIE25g.getIsIpoTxn()) == null || StringsKt.equals(isIpoTxn, "Y", true)) ? false : true;
    }

    public final void iQdQxA() {
        net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails;
        net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails2;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding.upiProgressBar.setVisibility(8);
        if (gPR8wSDL()) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
            String accRefId = (qChIE25g == null || (mandateDetails = qChIE25g.getMandateDetails()) == null) ? null : mandateDetails.getAccRefId();
            if (accRefId == null || StringsKt.isBlank(accRefId)) {
                return;
            }
            Hj.LNd998w lNd998w = this.mandateSource;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w = null;
            }
            if (lNd998w != Hj.LNd998w.COLLECT_AUTH) {
                FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
                if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentUpiMandateMoneyRequestDialogBinding3 = null;
                }
                fragmentUpiMandateMoneyRequestDialogBinding3.constraintNote.setText(b2Rm3GCi(net.one97.paytm.moneytransfer.XR9Xco.txt_ipo_updated_request_notes));
                FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding4 = this.binding;
                if (fragmentUpiMandateMoneyRequestDialogBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding4;
                }
                TextView constraintNote = fragmentUpiMandateMoneyRequestDialogBinding2.constraintNote;
                Intrinsics.checkNotNullExpressionValue(constraintNote, "constraintNote");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(constraintNote);
                return;
            }
            return;
        }
        if (kNsovV(this.upiPendingRequestModel)) {
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding5 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding5 = null;
            }
            fragmentUpiMandateMoneyRequestDialogBinding5.tvMandateRule.setText(getString(net.one97.paytm.moneytransfer.XR9Xco.mt_req_popup_amount_label2));
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding6 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding6 = null;
            }
            TextView textView = fragmentUpiMandateMoneyRequestDialogBinding6.constraintNote;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
            textView.setText(xUx1Ru(net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl((qChIE25g2 == null || (mandateDetails2 = qChIE25g2.getMandateDetails()) == null) ? null : mandateDetails2.getMaxDebitAmount())));
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding7 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding7 = null;
            }
            TextView constraintNote2 = fragmentUpiMandateMoneyRequestDialogBinding7.constraintNote;
            Intrinsics.checkNotNullExpressionValue(constraintNote2, "constraintNote");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(constraintNote2);
        } else {
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding8 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding8 = null;
            }
            fragmentUpiMandateMoneyRequestDialogBinding8.tvMandateRule.setText(getString(net.one97.paytm.moneytransfer.XR9Xco.mt_req_popup_amount_label1));
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding9 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding9 = null;
            }
            TextView constraintNote3 = fragmentUpiMandateMoneyRequestDialogBinding9.constraintNote;
            Intrinsics.checkNotNullExpressionValue(constraintNote3, "constraintNote");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(constraintNote3);
        }
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding10 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding10;
        }
        fragmentUpiMandateMoneyRequestDialogBinding2.tvMandateRule.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    public final void ii763sXT() {
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding;
        String refCategory;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        String refCategory2 = qChIE25g != null ? qChIE25g.getRefCategory() : null;
        if (refCategory2 == null || StringsKt.isBlank(refCategory2) || !UhFXwfhx.pOWyalWZ.q1ORKN().nZssKt()) {
            fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding = null;
            }
            fragmentUpiMandateMoneyRequestDialogBinding.tvOrderDetails.setVisibility(8);
        } else {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
            if (qChIE25g2 == null || (refCategory = qChIE25g2.getRefCategory()) == null) {
                refCategory = "";
            }
            if (StringsKt.equals("02", refCategory, true)) {
                FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
                if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentUpiMandateMoneyRequestDialogBinding3 = null;
                }
                fragmentUpiMandateMoneyRequestDialogBinding3.tvOrderDetails.setVisibility(0);
            } else {
                fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
                if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentUpiMandateMoneyRequestDialogBinding = null;
                }
                fragmentUpiMandateMoneyRequestDialogBinding.tvOrderDetails.setVisibility(8);
            }
        }
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding4 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding4;
        }
        fragmentUpiMandateMoneyRequestDialogBinding2.tvOrderDetails.setOnClickListener(new View.OnClickListener() { // from class: Pe.AL02fFI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IJQvNt.ujRx4Hw0(this.njNibPNp, view);
            }
        });
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void jMJwZ(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        p722xo.MY3jR mY3jRBbm3Ae8Q = bbm3Ae8Q();
        if (mY3jRBbm3Ae8Q != null) {
            mY3jRBbm3Ae8Q.mtvoSHYx(upiPendingRequestModel);
        }
        bnJzqfq(upiPendingRequestModel);
    }

    public final void jMuFaJ() {
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding.upiPay.setOnClickListener(new View.OnClickListener() { // from class: Pe.Q5YIo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IJQvNt.lJbmTkk(this.njNibPNp, view);
            }
        });
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding2 = fragmentUpiMandateMoneyRequestDialogBinding3;
        }
        fragmentUpiMandateMoneyRequestDialogBinding2.upiDecline.setOnClickListener(new View.OnClickListener() { // from class: Pe.CuakH3s9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IJQvNt.nXpFZpm(this.njNibPNp, view);
            }
        });
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void jjhZYMmG(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        p722xo.MY3jR mY3jRBbm3Ae8Q = bbm3Ae8Q();
        if (mY3jRBbm3Ae8Q != null) {
            mY3jRBbm3Ae8Q.mtvoSHYx(upiPendingRequestModel);
        }
    }

    public final void k3ZBqHt3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            eKMa02P((PaymentRequestVM) new KpPYc30(activity, zQo6G()).eszJ2B0a(PaymentRequestVM.class));
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            this.bankViewModel = (MandateConfirmationViewModel) new KpPYc30(this, new net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5(application)).eszJ2B0a(MandateConfirmationViewModel.class);
            this.pendingMandateViewModel = (PendingMandatePagerItemViewModel) new KpPYc30(this).eszJ2B0a(PendingMandatePagerItemViewModel.class);
        }
    }

    public final boolean kNsovV(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        String firstDebitAmount = upiPendingRequestModel != null ? upiPendingRequestModel.getFirstDebitAmount() : null;
        return !(firstDebitAmount == null || firstDebitAmount.length() == 0);
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void nQhc4EwB(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        p722xo.MY3jR mY3jRBbm3Ae8Q = bbm3Ae8Q();
        if (mY3jRBbm3Ae8Q != null) {
            mY3jRBbm3Ae8Q.d3penA(upiPendingRequestModel);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        String vpa;
        UpiBankPspDetail pspLinkedAccount;
        super.onActivityResult(requestCode, resultCode, data);
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (requestCode == 1009 && resultCode == -1) {
            Intrinsics.checkNotNull(data);
            Serializable serializableExtra = data.getSerializableExtra("account_provider");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra;
            SingleBankLinkingActivity.Companion companion = SingleBankLinkingActivity.INSTANCE;
            MandateConfirmationViewModel mandateConfirmationViewModel2 = this.bankViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel2;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccountEGN7m5 = mandateConfirmationViewModel.eGN7m5();
            if (upiSinglePspBankAccountEGN7m5 == null || (pspLinkedAccount = upiSinglePspBankAccountEGN7m5.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                vpa = "";
            }
            companion.oZ7qYn(this, c1889MY3jR, vpa, 1008, "upi_mandate_request_money");
            return;
        }
        if ((requestCode == 1008 || requestCode == 1221) && resultCode == -1 && (qChIE25g = this.upiPendingRequestModel) != null) {
            MandateItem mandateItemEszJ2B0a = qChIE25g != null ? Oo.MY3jR.eszJ2B0a.eszJ2B0a(qChIE25g) : null;
            FragmentActivity activity = getActivity();
            if (activity == null || mandateItemEszJ2B0a == null) {
                return;
            }
            MandateConfirmationViewModel mandateConfirmationViewModel3 = this.bankViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                mandateConfirmationViewModel3 = null;
            }
            MandateItem mandateItem = this.selectedPendingRequest;
            mandateConfirmationViewModel3.rOicYIrx(activity, mandateItem != null ? mandateItem.getMandateTransactionType() : null, mandateItemEszJ2B0a.getAccRefId());
        }
    }

    @Override // Qe.XbU7b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if ((context instanceof Activity) && (getActivity() instanceof p722xo.MY3jR)) {
            fc6oya3h.XbU7b activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.fragment.UpiPaymentRequestListener");
            this.upiPaymentRequestListener = (p722xo.MY3jR) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = FragmentUpiMandateMoneyRequestDialogBinding.inflate(inflater);
        Bundle arguments = getArguments();
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = null;
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string != null && !StringsKt.isBlank(string)) {
            FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = this.binding;
            if (fragmentUpiMandateMoneyRequestDialogBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentUpiMandateMoneyRequestDialogBinding2 = null;
            }
            fragmentUpiMandateMoneyRequestDialogBinding2.parentConst.setVisibility(8);
        }
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding3 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentUpiMandateMoneyRequestDialogBinding = fragmentUpiMandateMoneyRequestDialogBinding3;
        }
        View root = fragmentUpiMandateMoneyRequestDialogBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Qe.XbU7b, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getActivity() != null) {
            k3ZBqHt3();
            o5jRF();
            initView();
            hmKWj3();
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string != null && !StringsKt.isBlank(string) && Qe.XbU7b.k1LND7E1(this, null, 1, null) && (qChIE25g = this.upiPendingRequestModel) != null) {
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("directJourney") : null;
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            if (StringsKt.equals$default(string2, pYiNAdIe.tWvQZCn(), false, 2, null)) {
                pWVfDNv(qChIE25g);
            } else {
                Bundle arguments3 = getArguments();
                if (StringsKt.equals$default(arguments3 != null ? arguments3.getString("directJourney") : null, pYiNAdIe.jmqgT(), false, 2, null)) {
                    aDAs2Wj();
                }
            }
        }
        if (UpiUtilsKT.eszJ2B0a.zgyCN88q("collect_request_pop_up_hp")) {
            p497q7.Lx1jI.pYrsb(getActivity(), q7.Lx1jI.AAnYcst.Restricted);
        }
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void pWVfDNv(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        showLoader();
        egPsQi(Oo.MY3jR.eszJ2B0a.eszJ2B0a(upiPendingRequestModel));
        zLvhw(upiPendingRequestModel);
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void pfHToxF(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        aI4k8(true);
    }

    public final void qi41xwp() {
        String payeeName;
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding = this.binding;
        String strDUI84 = null;
        if (fragmentUpiMandateMoneyRequestDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding = null;
        }
        fragmentUpiMandateMoneyRequestDialogBinding.upiMarkSpam.setOnClickListener(new View.OnClickListener() { // from class: Pe.ECK8f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IJQvNt.hYBrF(this.njNibPNp, view);
            }
        });
        FragmentUpiMandateMoneyRequestDialogBinding fragmentUpiMandateMoneyRequestDialogBinding2 = this.binding;
        if (fragmentUpiMandateMoneyRequestDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentUpiMandateMoneyRequestDialogBinding2 = null;
        }
        TextView textView = fragmentUpiMandateMoneyRequestDialogBinding2.upiMarkSpam;
        int i10 = net.one97.paytm.moneytransfer.XR9Xco.txt_block_this_user;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g != null && (payeeName = qChIE25g.getPayeeName()) != null) {
            strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(payeeName);
        }
        textView.setText(getString(i10, strDUI84));
    }

    public final Spannable xUx1Ru(String amount) {
        String string = getString(net.one97.paytm.moneytransfer.XR9Xco.mt_req_popup_max_amount_note);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i10 = net.one97.paytm.moneytransfer.XR9Xco.upi_setting_rupee;
        if (amount == null) {
            amount = "";
        }
        String string2 = getString(i10, amount);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string + " " + string2);
        try {
            Context context = getContext();
            if (context != null) {
                spannableString.setSpan(new ForegroundColorSpan(Yc.XbU7b.eszJ2B0a.eszJ2B0a(context, net.one97.paytm.moneytransfer.U080F.textNeutralStrong, context.getColor(net.one97.paytm.moneytransfer.VI3TfJlk.black))), 0, (string + string2).length() + 1, 33);
                spannableString.setSpan(new StyleSpan(1), string.length() + 1, (string + string2).length() + 1, 33);
                return spannableString;
            }
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
        return spannableString;
    }

    public final void yx4qN1St(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        String isIpoTxn;
        if (upiPendingRequestModel == null || (isIpoTxn = upiPendingRequestModel.getIsIpoTxn()) == null || !StringsKt.equals(isIpoTxn, "Y", true)) {
            qCGxj("Create_decline_request_pop_up_bottomsheet");
        } else {
            qCGxj("Create_do_it_later_bottomsheet_clicked");
        }
    }

    public final void zLvhw(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        String isIpoTxn = upiPendingRequestModel.getIsIpoTxn();
        if (isIpoTxn == null || !StringsKt.equals(isIpoTxn, "Y", true)) {
            qCGxj("decline_Click_bottom_sheet");
        } else {
            qCGxj("Create_do_it_later_request_pop_up_clicked");
        }
    }

    public final boolean zqnm7T() {
        String isIpoTxn;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        return (qChIE25g == null || (isIpoTxn = qChIE25g.getIsIpoTxn()) == null || !StringsKt.equals(isIpoTxn, "Y", true)) ? false : true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Zj.RFQ3AA8 {
        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
        }
    }
}
