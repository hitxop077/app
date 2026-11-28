package Ro;

import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Zo.CreateMandateUiModelPlugin;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.common.util.Qq2TyU2J;
import net.one97.paytm.upi.databinding.MandateListingFragmentBinding;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.paytm.upi.transaction.mandate.detail.activity.MandateDetailActivity;
import net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.MandateListingViewModelPayments;
import net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel;
import net.one97.paytm.upi.transaction.mandate.view.MandatePostTransactionActivity;
import net.one97.paytm.upi.transaction.mandate.view.model.PendingMandatePagerItemViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\u0007*\u0003|\u0080\u0001\u0018\u0000 \u0084\u00012\u00020\u0001:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u001f\u0010\u0019\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010 \u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0003J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010\u000eJ\u0017\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J+\u00104\u001a\u00020\u00072\u001a\u0010/\u001a\u0016\u0012\u0004\u0012\u00020.\u0018\u000102j\n\u0012\u0004\u0012\u00020.\u0018\u0001`3H\u0002¢\u0006\u0004\b4\u00105J3\u00107\u001a\u00020\u00072\u001a\u0010/\u001a\u0016\u0012\u0004\u0012\u00020.\u0018\u000102j\n\u0012\u0004\u0012\u00020.\u0018\u0001`32\u0006\u00106\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u0011\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0003J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0003J\u000f\u0010>\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010\u0003J\u0017\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bC\u0010BJ\u0017\u0010D\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bD\u0010BJ\u0017\u0010E\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bE\u0010\u000eJ\u0017\u0010F\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bF\u0010\u000eJ\u0017\u0010G\u001a\u00020\u00072\u0006\u0010@\u001a\u00020.H\u0002¢\u0006\u0004\bG\u00101J\u000f\u0010H\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0003J\u000f\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010\u0003J\u0017\u0010K\u001a\u00020\u00072\u0006\u0010@\u001a\u00020.H\u0002¢\u0006\u0004\bK\u00101J\u000f\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010\u0003J\u000f\u0010N\u001a\u00020\u0007H\u0002¢\u0006\u0004\bN\u0010\u0003J\u0017\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u000209H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bR\u0010\u000eJ-\u0010X\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u000b2\b\u0010U\u001a\u0004\u0018\u00010T2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bZ\u0010\u000eJ\u0017\u0010\\\u001a\u00020\u00072\u0006\u0010[\u001a\u00020$H\u0002¢\u0006\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010t\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR#\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010v0u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0016\u0010\u007f\u001a\u00020|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001a\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0086\u0001"}, d2 = {"LRo/GMtmhHQ;", "LDo/N1vNRFSd;", "<init>", "()V", "Landroidx/databinding/VI3TfJlk;", "kizXFy", "()Landroidx/databinding/VI3TfJlk;", "", "initViews", "onDetach", "cVesuPTl", "LIo/HicDZW;", "mandateItem", "c7h0nDNJ", "(LIo/HicDZW;)V", "t6NhO2", "x1WJE9FH", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "pJRO5", "(Lnet/one97/paytm/pluginupi/common/model/SFMiYa;)V", "tF6en9aP", "aB0u11", "hLnhOuCL", "", "showProgressView", "yhHcx", "(LIo/HicDZW;Z)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "zECWbFJ", "()Z", "", "oBgel", "()Ljava/lang/String;", "zQo6G", "wPmIc", "oUtADv", "lJbmTkk", "bnJzqfq", "_mandateItemModel", "bglEEIR", "LQo/MY3jR;", "_items", "qCGxj", "(LQo/MY3jR;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gqSXcI", "(Ljava/util/ArrayList;)V", "isPaginatedLoading", "k3ZBqHt3", "(Ljava/util/ArrayList;Z)V", "Lnet/one97/paytm/upi/databinding/MandateListingFragmentBinding;", "r3XKhbvb", "()Lnet/one97/paytm/upi/databinding/MandateListingFragmentBinding;", "setAdapter", "gOqrBax", "hmKWj3", "LQo/LNd998w;", "iPOListingViews", "nixfT0", "(LQo/LNd998w;)V", "zqnm7T", "bbm3Ae8Q", "yCg4C59z", "nXpFZpm", "kNsovV", "hYBrF", "qi41xwp", "vpxfL5", "gPR8wSDL", "gVPJ4", "ydWkWRd", "pI1P8L2", "it_options", "aIDER", "(Lnet/one97/paytm/upi/databinding/MandateListingFragmentBinding;)V", "yuVF0a", "response", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "Lso/RFQ3AA8;", "mandateRequestInvokeSource", "zLvhw", "(LIo/HicDZW;Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;Lso/RFQ3AA8;)V", "hKDYFgjB", "sTxnId", "jMuFaJ", "(Ljava/lang/String;)V", "LPo/HicDZW;", "xINpNt2d", "LPo/HicDZW;", "optionsAdapter", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "fdmP9GD", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "bankViewModel", "LWo/RFQ3AA8;", "vskcqLTQ", "LWo/RFQ3AA8;", "mandateDeclineBottomSheet", "pz7TsV", "LIo/HicDZW;", "selectedPendingRequest", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "dNE3s", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "pendingMandateViewModel", "LHj/LNd998w;", "i2VlO", "LHj/LNd998w;", "mandateSource", "Landroidx/lifecycle/RNKsLmd;", "Lnet/one97/paytm/upi/common/util/Qq2TyU2J$MY3jR;", "zigsCJW", "Lkotlin/Lazy;", "eeNMl", "()Landroidx/lifecycle/RNKsLmd;", "onViewAllObserver", "Ro/GMtmhHQ$LNd998w", "ca3iT", "LRo/GMtmhHQ$LNd998w;", "paginationScrollListener", "Ro/GMtmhHQ$XbU7b", "bBHqyf", "LRo/GMtmhHQ$XbU7b;", "titleScrollListener", "xnFvJEz", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GMtmhHQ extends Do.N1vNRFSd {

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public PendingMandatePagerItemViewModel pendingMandateViewModel;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public MandateConfirmationViewModel bankViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Hj.LNd998w mandateSource;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public MandateItem selectedPendingRequest;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Wo.RFQ3AA8 mandateDeclineBottomSheet;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Po.HicDZW optionsAdapter = new Po.HicDZW(this);

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy onViewAllObserver = LazyKt.lazy(new Function0() { // from class: Ro.NUIvmoc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GMtmhHQ.l9JoL(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public LNd998w paginationScrollListener = new LNd998w();

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public XbU7b titleScrollListener = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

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
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RecyclerView.AXWzg4r {
        public LNd998w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            MandateListingFragmentBinding mandateListingFragmentBindingR3XKhbvb = GMtmhHQ.this.r3XKhbvb();
            if (mandateListingFragmentBindingR3XKhbvb != null) {
                GMtmhHQ gMtmhHQ = GMtmhHQ.this;
                gMtmhHQ.aIDER(mandateListingFragmentBindingR3XKhbvb);
                int itemCount = gMtmhHQ.optionsAdapter.getItemCount();
                RecyclerView.VI3TfJlk layoutManager = mandateListingFragmentBindingR3XKhbvb.rvIPOOptions.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                PaymentsBaseViewModel paymentsBaseViewModelFNlKEW9 = gMtmhHQ.fNlKEW8();
                if (paymentsBaseViewModelFNlKEW9 != null) {
                    int i12 = paymentsBaseViewModelFNlKEW9.get_thresholdForScheduledMandate() / 3;
                    int i13 = itemCount >= i12 ? itemCount - i12 : i12 - itemCount;
                    String.valueOf(i12);
                    String.valueOf(iFindLastVisibleItemPosition);
                    String.valueOf(i13);
                    if (iFindLastVisibleItemPosition < i13 || (paymentsBaseViewModelFNlKEW8 = gMtmhHQ.fNlKEW8()) == null) {
                        return;
                    }
                    paymentsBaseViewModelFNlKEW8.i8UtiT();
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ro.GMtmhHQ$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GMtmhHQ eszJ2B0a() {
            return new GMtmhHQ();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public N1vNRFSd(Function1 function) {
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
    public static final class RFQ3AA8 implements Wo.LNd998w {
        public RFQ3AA8() {
        }

        @Override // Wo.LNd998w
        public void aB0u11(MandateItem mandateItem) {
            Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
            PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8 = GMtmhHQ.this.fNlKEW8();
            if (paymentsBaseViewModelFNlKEW8 != null) {
                GMtmhHQ gMtmhHQ = GMtmhHQ.this;
                MandateConfirmationViewModel mandateConfirmationViewModel = gMtmhHQ.bankViewModel;
                if (mandateConfirmationViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                    mandateConfirmationViewModel = null;
                }
                UpiSinglePspBankAccount upiSinglePspBankAccount = mandateConfirmationViewModel.get_defaultBank();
                if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(gMtmhHQ.getContext())) {
                    gMtmhHQ.eYV4OT();
                } else {
                    gMtmhHQ.yhHcx(mandateItem, true);
                    paymentsBaseViewModelFNlKEW8.pRC4y(mandateItem, upiSinglePspBankAccount);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RecyclerView.AXWzg4r {
        public XbU7b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            MandateListingFragmentBinding mandateListingFragmentBindingR3XKhbvb = GMtmhHQ.this.r3XKhbvb();
            if (mandateListingFragmentBindingR3XKhbvb != null) {
                GMtmhHQ.this.aIDER(mandateListingFragmentBindingR3XKhbvb);
            }
        }
    }

    public static final Unit aI4k8(MandateListingViewModelPayments mandateListingViewModelPayments, GMtmhHQ gMtmhHQ, ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                gMtmhHQ.qCGxj((Qo.MY3jR) it2.next());
            }
        }
        mandateListingViewModelPayments.n40GqHTQ();
        PaymentsBaseViewModel.vY04b(mandateListingViewModelPayments, 0, 1, null);
        return Unit.INSTANCE;
    }

    public static final void ag50RLn1(GMtmhHQ gMtmhHQ, View view) {
        FragmentActivity activity = gMtmhHQ.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void bbm3Ae8Q(Qo.LNd998w iPOListingViews) {
        this.optionsAdapter.bsO5Vo(iPOListingViews);
    }

    private final void bglEEIR(MandateItem _mandateItemModel) {
        PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8 = fNlKEW8();
        if (paymentsBaseViewModelFNlKEW8 != null) {
            yhHcx(this.selectedPendingRequest, false);
            this.optionsAdapter.sgXstV(_mandateItemModel);
            this.optionsAdapter.rtsRj(paymentsBaseViewModelFNlKEW8.q621agW());
        }
    }

    private final void bnJzqfq() {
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

    private final RNKsLmd eeNMl() {
        return (RNKsLmd) this.onViewAllObserver.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    public static final Unit fXhhr6w(GMtmhHQ gMtmhHQ, Ho.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY;
        int i10 = AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()];
        if (i10 == 1) {
            net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa = (net.one97.paytm.pluginupi.common.model.SFMiYa) mY3jR.eszJ2B0a();
            if (sFMiYa != null && (sFMiYa instanceof MandateItem)) {
                MandateItem mandateItem = (MandateItem) sFMiYa;
                gMtmhHQ.jMuFaJ(mandateItem.getUmn());
                gMtmhHQ.aB0u11(mandateItem);
            }
        } else if (i10 == 2) {
            gMtmhHQ.yhHcx(gMtmhHQ.selectedPendingRequest, false);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = mY3jR.aXYSYCVY();
            String str = n1vNRFSdAXYSYCVY2 != null ? n1vNRFSdAXYSYCVY2.getmErrorCode() : null;
            if (str == null || StringsKt.isBlank(str)) {
                n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                if (StringsKt.equals(n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorCode() : null, "1006", true)) {
                    ZTkvew3.rrOpSI();
                    gMtmhHQ.k1LND7E1("mandate_listing", "decline_request");
                } else {
                    gMtmhHQ.xdu68(net.one97.paytm.upi.Gyx10a.some_went_wrong);
                }
            } else {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY3 = mY3jR.aXYSYCVY();
                if (StringsKt.equals(n1vNRFSdAXYSYCVY3 != null ? n1vNRFSdAXYSYCVY3.getmErrorCode() : null, "514", true)) {
                    UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
                    Context contextRequireContext = gMtmhHQ.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    if (ujGBKKwRtsRj.nyeBEo(contextRequireContext)) {
                        gMtmhHQ.cHqesYC();
                    } else {
                        n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                        if (StringsKt.equals(n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorCode() : null, "1006", true)) {
                            ZTkvew3.rrOpSI();
                            gMtmhHQ.k1LND7E1("mandate_listing", "decline_request");
                        } else {
                            gMtmhHQ.xdu68(net.one97.paytm.upi.Gyx10a.some_went_wrong);
                        }
                    }
                } else {
                    n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                    if (StringsKt.equals(n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorCode() : null, "1006", true)) {
                        ZTkvew3.rrOpSI();
                        gMtmhHQ.k1LND7E1("mandate_listing", "decline_request");
                    } else {
                        gMtmhHQ.xdu68(net.one97.paytm.upi.Gyx10a.some_went_wrong);
                    }
                }
            }
        } else if (i10 == 4) {
            gMtmhHQ.yhHcx(gMtmhHQ.selectedPendingRequest, false);
            gMtmhHQ.k1LND7E1("mandate_listing", "decline_request");
        }
        return Unit.INSTANCE;
    }

    private final void gOqrBax() {
        PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8 = fNlKEW8();
        if (paymentsBaseViewModelFNlKEW8 != null) {
            ydWkWRd();
            paymentsBaseViewModelFNlKEW8.n40GqHTQ();
            PaymentsBaseViewModel.vY04b(paymentsBaseViewModelFNlKEW8, 0, 1, null);
            hmKWj3();
        }
    }

    private final void gPR8wSDL(Qo.MY3jR iPOListingViews) {
        this.optionsAdapter.eImdmIyv(iPOListingViews);
    }

    private final void gVPJ4() {
        vpxfL5();
        hYBrF();
        qi41xwp();
    }

    private final void gqSXcI(ArrayList _items) {
        PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8 = fNlKEW8();
        if (paymentsBaseViewModelFNlKEW8 != null) {
            if (_items == null || _items.isEmpty()) {
                this.optionsAdapter.rtsRj(paymentsBaseViewModelFNlKEW8.q621agW());
            } else {
                this.optionsAdapter.gA0EO();
                this.optionsAdapter.c1pvtY(_items);
            }
        }
    }

    private final void hKDYFgjB(final MandateItem mandateItem) {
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
        mandateConfirmationViewModel.lRish().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GMtmhHQ.o5jRF(this.njNibPNp, mandateItem, (Ho.MY3jR) obj);
            }
        }));
    }

    public static final void hTBFqFPh(GMtmhHQ gMtmhHQ, Qq2TyU2J.MY3jR mY3jR) {
        if ((mY3jR != null ? mY3jR.eszJ2B0a() : null) != null && Intrinsics.areEqual(mY3jR.aXYSYCVY(), "PAY")) {
            gMtmhHQ.gOqrBax();
        }
    }

    private final void hYBrF() {
        this.optionsAdapter.ydGaB1bU();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    public static final Unit hjl7J(GMtmhHQ gMtmhHQ, MandateListingViewModelPayments mandateListingViewModelPayments, MandateListingViewModelPayments mandateListingViewModelPayments2, Ho.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY;
        int i10 = AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()];
        if (i10 == 1) {
            gMtmhHQ.gVPJ4();
            if (mY3jR.eszJ2B0a() != null) {
                gMtmhHQ.k3ZBqHt3((ArrayList) mY3jR.eszJ2B0a(), mandateListingViewModelPayments.getIsPaginatedLoading());
                if (!mandateListingViewModelPayments.getIsPaginatedLoading()) {
                    gMtmhHQ.pI1P8L2();
                }
            }
        } else if (i10 == 2) {
            gMtmhHQ.vpxfL5();
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = mY3jR.aXYSYCVY();
            String str = n1vNRFSdAXYSYCVY2 != null ? n1vNRFSdAXYSYCVY2.getmErrorCode() : null;
            if (str == null || StringsKt.isBlank(str)) {
                n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                if ((n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                    gMtmhHQ.kNsovV(mandateListingViewModelPayments.wsnPLH());
                }
            } else {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY3 = mY3jR.aXYSYCVY();
                if (StringsKt.equals(n1vNRFSdAXYSYCVY3 != null ? n1vNRFSdAXYSYCVY3.getmErrorCode() : null, "514", true)) {
                    UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
                    Context contextRequireContext = gMtmhHQ.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    if (ujGBKKwRtsRj.nyeBEo(contextRequireContext)) {
                        gMtmhHQ.cHqesYC();
                    } else {
                        n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                        if ((n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                            gMtmhHQ.kNsovV(mandateListingViewModelPayments.wsnPLH());
                        }
                    }
                } else {
                    n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                    if ((n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                        gMtmhHQ.kNsovV(mandateListingViewModelPayments.wsnPLH());
                    }
                }
            }
        } else if (i10 == 3) {
            gMtmhHQ.gPR8wSDL(mandateListingViewModelPayments2.mdZSo());
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            gMtmhHQ.k1LND7E1("mandate_listing", "fetch_scheduled_mandates");
        }
        return Unit.INSTANCE;
    }

    private final void hmKWj3() {
        String vpa;
        UpiBankPspDetail pspLinkedAccount;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.bankViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            mandateConfirmationViewModel = null;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount = mandateConfirmationViewModel.get_defaultBank();
        if (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
            vpa = "";
        }
        eKMa02P("Page_refresh_clicked", "", "", "", vpa, "");
    }

    private final void jMuFaJ(String sTxnId) {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        gU39Hcg.uTIfLNK0();
        gU39Hcg.qLLw0g(gU39Hcg.aXYSYCVY(sTxnId, ""));
    }

    private final void k3ZBqHt3(ArrayList _items, boolean isPaginatedLoading) {
        PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8 = fNlKEW8();
        if (paymentsBaseViewModelFNlKEW8 != null) {
            if (isPaginatedLoading) {
                if (_items == null || _items.isEmpty()) {
                    return;
                }
                this.optionsAdapter.mK94T(_items);
                return;
            }
            if (_items == null || _items.isEmpty()) {
                this.optionsAdapter.rtsRj(paymentsBaseViewModelFNlKEW8.q621agW());
                return;
            }
            this.optionsAdapter.aNB31q();
            this.optionsAdapter.egsKh();
            this.optionsAdapter.mK94T(_items);
        }
    }

    private final void kNsovV(Qo.MY3jR iPOListingViews) {
        this.optionsAdapter.sMxPLer(iPOListingViews);
        eYV4OT();
    }

    public static final RNKsLmd l9JoL(final GMtmhHQ gMtmhHQ) {
        return new RNKsLmd() { // from class: Ro.ItX6BnZf
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                GMtmhHQ.hTBFqFPh(this.njNibPNp, (Qq2TyU2J.MY3jR) obj);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    public static final Unit m4NIP(GMtmhHQ gMtmhHQ, MandateListingViewModelPayments mandateListingViewModelPayments, MandateListingViewModelPayments mandateListingViewModelPayments2, Ho.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY;
        int i10 = AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()];
        if (i10 == 1) {
            gMtmhHQ.gVPJ4();
            if (mY3jR.eszJ2B0a() != null) {
                gMtmhHQ.gqSXcI((ArrayList) mY3jR.eszJ2B0a());
            }
        } else if (i10 == 2) {
            gMtmhHQ.vpxfL5();
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = mY3jR.aXYSYCVY();
            String str = n1vNRFSdAXYSYCVY2 != null ? n1vNRFSdAXYSYCVY2.getmErrorCode() : null;
            if (str == null || StringsKt.isBlank(str)) {
                n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                if ((n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                    gMtmhHQ.kNsovV(mandateListingViewModelPayments.wsnPLH());
                }
            } else {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY3 = mY3jR.aXYSYCVY();
                if (StringsKt.equals(n1vNRFSdAXYSYCVY3 != null ? n1vNRFSdAXYSYCVY3.getmErrorCode() : null, "514", true)) {
                    UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
                    Context contextRequireContext = gMtmhHQ.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    if (ujGBKKwRtsRj.nyeBEo(contextRequireContext)) {
                        gMtmhHQ.cHqesYC();
                    } else {
                        n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                        if ((n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                            gMtmhHQ.kNsovV(mandateListingViewModelPayments.wsnPLH());
                        }
                    }
                } else {
                    n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                    if ((n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                        gMtmhHQ.kNsovV(mandateListingViewModelPayments.wsnPLH());
                    }
                }
            }
        } else if (i10 == 3) {
            gMtmhHQ.gPR8wSDL(mandateListingViewModelPayments2.mdZSo());
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            gMtmhHQ.k1LND7E1("mandate_listing", "fetch_pending_mandates");
        }
        return Unit.INSTANCE;
    }

    private final void nXpFZpm(MandateItem mandateItem) {
        String vpa = mandateItem.getPayee().getVpa();
        if (vpa == null) {
            vpa = "";
        }
        eKMa02P("Pending_mandate_decline_clicked", "", "", "", vpa, "");
    }

    private final void nixfT0(Qo.LNd998w iPOListingViews) {
        this.optionsAdapter.oyaOvpOs(iPOListingViews);
    }

    public static final Unit o5jRF(GMtmhHQ gMtmhHQ, MandateItem mandateItem, Ho.MY3jR mY3jR) {
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        Ho.MY3jR.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            gMtmhHQ.yhHcx(mandateItem, false);
            MandateConfirmationViewModel mandateConfirmationViewModel2 = gMtmhHQ.bankViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                mandateConfirmationViewModel2 = null;
            }
            mandateConfirmationViewModel2.lRish().removeObservers(gMtmhHQ.getViewLifecycleOwner());
            gMtmhHQ.zLvhw(mandateItem, null, so.RFQ3AA8.MY3jR.INSTANCE);
        } else if (i10 == 2) {
            gMtmhHQ.yhHcx(mandateItem, false);
            MandateConfirmationViewModel mandateConfirmationViewModel3 = gMtmhHQ.bankViewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel3;
            }
            mandateConfirmationViewModel.lRish().removeObservers(gMtmhHQ.getViewLifecycleOwner());
        } else if (i10 == 3) {
            gMtmhHQ.yhHcx(mandateItem, true);
        }
        return Unit.INSTANCE;
    }

    private final void oUtADv() {
        PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8 = fNlKEW8();
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = null;
        final MandateListingViewModelPayments mandateListingViewModelPayments = paymentsBaseViewModelFNlKEW8 instanceof MandateListingViewModelPayments ? (MandateListingViewModelPayments) paymentsBaseViewModelFNlKEW8 : null;
        if (mandateListingViewModelPayments != null) {
            setAdapter();
            mandateListingViewModelPayments.hdY4U1I();
            mandateListingViewModelPayments.getIpoOptionsLiveData().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.XR9Xco
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.aI4k8(mandateListingViewModelPayments, this, (ArrayList) obj);
                }
            }));
            mandateListingViewModelPayments.get_pendingMandateData().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.H8UuVVi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.m4NIP(this.njNibPNp, mandateListingViewModelPayments, mandateListingViewModelPayments, (Ho.MY3jR) obj);
                }
            }));
            mandateListingViewModelPayments.getKnowMoreBottomSheetCallback().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.LksRT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.xpUQKT(this.njNibPNp, (View) obj);
                }
            }));
            mandateListingViewModelPayments.get_scheduledMandateData().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.RkdvoZ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.hjl7J(this.njNibPNp, mandateListingViewModelPayments, mandateListingViewModelPayments, (Ho.MY3jR) obj);
                }
            }));
            mandateListingViewModelPayments.get_authorizeMandateLiveData().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.IMpOqqn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GMtmhHQ.fXhhr6w(this.njNibPNp, (Ho.MY3jR) obj);
                }
            }));
        }
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel2 = this.pendingMandateViewModel;
        if (pendingMandatePagerItemViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
            pendingMandatePagerItemViewModel2 = null;
        }
        pendingMandatePagerItemViewModel2.getOpenSetMpinScreen().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GMtmhHQ.qxaeMne0((Ho.MY3jR) obj);
            }
        }));
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel3 = this.pendingMandateViewModel;
        if (pendingMandatePagerItemViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandateViewModel");
        } else {
            pendingMandatePagerItemViewModel = pendingMandatePagerItemViewModel3;
        }
        pendingMandatePagerItemViewModel.n40GqHTQ().observe(getViewLifecycleOwner(), new N1vNRFSd(new Function1() { // from class: Ro.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GMtmhHQ.ot8ywK(this.njNibPNp, (net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg) obj);
            }
        }));
        Qq2TyU2J.eszJ2B0a.eszJ2B0a().observeForever(eeNMl());
    }

    public static final Unit ot8ywK(GMtmhHQ gMtmhHQ, net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg gU39Hcg) {
        if (gU39Hcg != null) {
            int i10 = AAnYcst.aXYSYCVY[gU39Hcg.eLbhX59K().ordinal()];
            if (i10 == 1) {
                gMtmhHQ.yhHcx(gMtmhHQ.selectedPendingRequest, false);
                gMtmhHQ.xdu68(net.one97.paytm.upi.Gyx10a.some_went_wrong);
            } else if (i10 == 2) {
                gMtmhHQ.yhHcx(gMtmhHQ.selectedPendingRequest, false);
                gMtmhHQ.bnJzqfq();
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                gMtmhHQ.yhHcx(gMtmhHQ.selectedPendingRequest, true);
            }
        }
        return Unit.INSTANCE;
    }

    private final void pI1P8L2() {
        RecyclerView recyclerView;
        MandateListingFragmentBinding mandateListingFragmentBindingR3XKhbvb = r3XKhbvb();
        if (mandateListingFragmentBindingR3XKhbvb == null || (recyclerView = mandateListingFragmentBindingR3XKhbvb.rvIPOOptions) == null) {
            return;
        }
        recyclerView.addOnScrollListener(this.paginationScrollListener);
    }

    private final void qCGxj(Qo.MY3jR _items) {
        if (_items instanceof Qo.LNd998w.MY3jR) {
            nixfT0((Qo.LNd998w) _items);
        } else if (_items instanceof Qo.LNd998w.AAnYcst) {
            zqnm7T((Qo.LNd998w) _items);
        } else if (_items instanceof Qo.LNd998w.RFQ3AA8) {
            bbm3Ae8Q((Qo.LNd998w) _items);
        }
    }

    private final void qi41xwp() {
        this.optionsAdapter.f4bPf();
    }

    public static final Unit qxaeMne0(Ho.MY3jR mY3jR) {
        if (AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()] != 1) {
            O0DWnU.aXYSYCVY("PaytmTrace", "Forgot Mpin Error");
        }
        return Unit.INSTANCE;
    }

    public static final void s6YWl(GMtmhHQ gMtmhHQ, View view) {
        gMtmhHQ.gOqrBax();
    }

    private final void setAdapter() {
        MandateListingFragmentBinding mandateListingFragmentBindingR3XKhbvb = r3XKhbvb();
        if (mandateListingFragmentBindingR3XKhbvb != null) {
            mandateListingFragmentBindingR3XKhbvb.rvIPOOptions.setLayoutManager(new LinearLayoutManager(getContext()));
            RecyclerView.GU39Hcg adapter = mandateListingFragmentBindingR3XKhbvb.rvIPOOptions.getAdapter();
            if (adapter != null) {
                adapter.setHasStableIds(true);
            }
            mandateListingFragmentBindingR3XKhbvb.rvIPOOptions.setAdapter(this.optionsAdapter);
            mandateListingFragmentBindingR3XKhbvb.rvIPOOptions.addOnScrollListener(this.titleScrollListener);
            mandateListingFragmentBindingR3XKhbvb.ivBack.setOnClickListener(new View.OnClickListener() { // from class: Ro.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GMtmhHQ.ag50RLn1(this.njNibPNp, view);
                }
            });
            mandateListingFragmentBindingR3XKhbvb.ivRefresh.setOnClickListener(new View.OnClickListener() { // from class: Ro.AXWzg4r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GMtmhHQ.s6YWl(this.njNibPNp, view);
                }
            });
        }
    }

    private final void vpxfL5() {
        this.optionsAdapter.yiLiUsMh();
    }

    public static final Unit xpUQKT(GMtmhHQ gMtmhHQ, View view) {
        gMtmhHQ.yhZm6();
        gMtmhHQ.lJbmTkk();
        return Unit.INSTANCE;
    }

    private final void yCg4C59z(MandateItem mandateItem) {
        String vpa = mandateItem.getPayee().getVpa();
        if (vpa == null) {
            vpa = "";
        }
        eKMa02P("Pending_mandate_accept_clicked", "", "", "", vpa, "");
    }

    private final void ydWkWRd() {
        RecyclerView recyclerView;
        this.optionsAdapter.m7KrVcu();
        MandateListingFragmentBinding mandateListingFragmentBindingR3XKhbvb = r3XKhbvb();
        if (mandateListingFragmentBindingR3XKhbvb == null || (recyclerView = mandateListingFragmentBindingR3XKhbvb.rvIPOOptions) == null) {
            return;
        }
        recyclerView.addOnScrollListener(this.titleScrollListener);
    }

    private final void yuVF0a(MandateItem mandateItem) {
        Wo.RFQ3AA8 rfq3aa8;
        this.selectedPendingRequest = mandateItem;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            MandateConfirmationViewModel mandateConfirmationViewModel = this.bankViewModel;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                mandateConfirmationViewModel = null;
            }
            mandateConfirmationViewModel.rOicYIrx(activity, mandateItem.getMandateTransactionType(), mandateItem.getAccRefId());
        }
        Wo.RFQ3AA8 rfq3aa9 = this.mandateDeclineBottomSheet;
        if (rfq3aa9 == null || rfq3aa9 == null || !rfq3aa9.isAdded()) {
            Wo.RFQ3AA8 rfq3aa8EszJ2B0a = Wo.RFQ3AA8.INSTANCE.eszJ2B0a(mandateItem, new RFQ3AA8());
            this.mandateDeclineBottomSheet = rfq3aa8EszJ2B0a;
            if (rfq3aa8EszJ2B0a == null || rfq3aa8EszJ2B0a.isAdded() || (rfq3aa8 = this.mandateDeclineBottomSheet) == null) {
                return;
            }
            rfq3aa8.show(getChildFragmentManager(), Wo.RFQ3AA8.class.getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence yx4qN1St(UpiSinglePspBankAccount it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String bank = it2.getBank();
        return bank != null ? bank : "";
    }

    private final void zLvhw(MandateItem response, QChIE25g upiPendingRequestModel, p573so.RFQ3AA8 mandateRequestInvokeSource) {
        List list;
        String strJoinToString$default;
        net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw mandateDetails;
        String accRefId;
        if (upiPendingRequestModel == null || !Intrinsics.areEqual(SFConstants.COLLECT, upiPendingRequestModel.getType())) {
            String accRefId2 = response.getAccRefId();
            if (accRefId2 == null || StringsKt.isBlank(accRefId2)) {
                this.mandateSource = Hj.LNd998w.COLLECT;
            } else {
                this.mandateSource = Hj.LNd998w.PAYEE_UPDATE;
            }
        } else {
            this.mandateSource = Hj.LNd998w.COLLECT_AUTH;
        }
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
                    MandateConfirmationDetailActivity.Companion.eLbhX59K(companion, mY3jR.aXYSYCVY(response, context, str), lNd998w2, 0L, so.RFQ3AA8.MY3jR.INSTANCE, 4, null);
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
                    MandateConfirmationDetailActivity.Companion.eLbhX59K(MandateConfirmationDetailActivity.INSTANCE, Oo.MY3jR.eszJ2B0a.aXYSYCVY(response, context2, ""), lNd998w4, 0L, so.RFQ3AA8.MY3jR.INSTANCE, 4, null);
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
                    MandateConfirmationDetailActivity.Companion.eLbhX59K(companion2, mY3jR2.aXYSYCVY(response, context3, derivedAccRefId), lNd998w6, 0L, so.RFQ3AA8.MY3jR.INSTANCE, 4, null);
                    return;
                }
                return;
            }
        }
        UpiPluginBankLAPActivity.Companion.osx7Pl0E(UpiPluginBankLAPActivity.INSTANCE, this, 1009, null, null, null, false, null, false, false, false, null, 2044, null);
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.bankViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
        } else {
            mandateConfirmationViewModel2 = mandateConfirmationViewModel3;
        }
        Ho.MY3jR mY3jR3 = (Ho.MY3jR) mandateConfirmationViewModel2.lRish().getValue();
        if (mY3jR3 == null || (list = (List) mY3jR3.eszJ2B0a()) == null || (strJoinToString$default = CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: Ro.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GMtmhHQ.yx4qN1St((UpiSinglePspBankAccount) obj);
            }
        }, 31, null)) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        String vpa = response.getPayee().getVpa();
        p746yj.Qq2TyU2J.zDWsfFRp(contextRequireContext, "/Automatic_Payment_Collect_Creation", "Link_Another_Bank_clicked", "yes", strJoinToString$default, "", vpa == null ? "" : vpa, response.getAmount(), "/Automatic_Payment_create_bottomsheet", "TPAP_UPI");
    }

    private final void zqnm7T(Qo.LNd998w iPOListingViews) {
        this.optionsAdapter.n84TFkA9(iPOListingViews);
    }

    @Override // Do.N1vNRFSd, Wo.LNd998w
    public void aB0u11(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        bglEEIR(mandateItem);
    }

    public final void aIDER(MandateListingFragmentBinding it_options) {
        RecyclerView.VI3TfJlk layoutManager = it_options.rvIPOOptions.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (this.optionsAdapter.wtGiK9b(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()) instanceof Qo.LNd998w.MY3jR) {
            it_options.ivTitle.setVisibility(8);
            return;
        }
        Object objEszJ2B0a = this.optionsAdapter.wtGiK9b(0).eszJ2B0a();
        if (objEszJ2B0a instanceof So.AAnYcst) {
            it_options.ivTitle.setText(((So.AAnYcst) objEszJ2B0a).eszJ2B0a());
            it_options.ivTitle.setVisibility(0);
        }
    }

    @Override // Do.N1vNRFSd, Qo.RFQ3AA8
    public void c7h0nDNJ(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        hKDYFgjB(mandateItem);
        yCg4C59z(mandateItem);
    }

    @Override // Do.N1vNRFSd, Qo.RFQ3AA8
    public void cVesuPTl() {
        this.optionsAdapter.myMyVU();
    }

    @Override // Do.N1vNRFSd, Qo.RFQ3AA8
    public void hLnhOuCL() {
        PaymentsBaseViewModel paymentsBaseViewModelFNlKEW8 = fNlKEW8();
        MandateListingViewModelPayments mandateListingViewModelPayments = paymentsBaseViewModelFNlKEW8 instanceof MandateListingViewModelPayments ? (MandateListingViewModelPayments) paymentsBaseViewModelFNlKEW8 : null;
        if (mandateListingViewModelPayments != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                mandateListingViewModelPayments.aaT6EaG(activity);
            }
            mandateListingViewModelPayments.lJEvO();
        }
    }

    @Override // Do.N1vNRFSd
    public void initViews() {
        Application application;
        FragmentActivity activity = getActivity();
        if (activity != null && (application = activity.getApplication()) != null) {
            sxFvHXY((PaymentsBaseViewModel) new KpPYc30(this).eszJ2B0a(MandateListingViewModelPayments.class));
            this.bankViewModel = (MandateConfirmationViewModel) new KpPYc30(this, new net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5(application)).eszJ2B0a(MandateConfirmationViewModel.class);
            this.pendingMandateViewModel = (PendingMandatePagerItemViewModel) new KpPYc30(this).eszJ2B0a(PendingMandatePagerItemViewModel.class);
        }
        oUtADv();
        if (UpiUtilsKT.eszJ2B0a.zgyCN88q("upi_automatic_payments")) {
            p497q7.Lx1jI.pYrsb(requireActivity(), q7.Lx1jI.AAnYcst.Restricted);
        }
    }

    @Override // Do.N1vNRFSd
    public androidx.databinding.VI3TfJlk kizXFy() {
        MandateListingFragmentBinding mandateListingFragmentBindingInflate = MandateListingFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(mandateListingFragmentBindingInflate, "inflate(...)");
        return mandateListingFragmentBindingInflate;
    }

    public final void lJbmTkk() {
        String vpa;
        UpiBankPspDetail pspLinkedAccount;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.bankViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            mandateConfirmationViewModel = null;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount = mandateConfirmationViewModel.get_defaultBank();
        if (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
            vpa = "";
        }
        eKMa02P("Know_more_clicked", "", "", "", vpa, "");
    }

    @Override // Do.N1vNRFSd
    public String oBgel() {
        return "/mt_ipo_bid_requests";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentActivity activity;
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
            UpiSinglePspBankAccount upiSinglePspBankAccount = mandateConfirmationViewModel.get_defaultBank();
            if (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                vpa = "";
            }
            SingleBankLinkingActivity.Companion.q1ORKN(companion, this, c1889MY3jR, vpa, 1008, null, 16, null);
            return;
        }
        if ((requestCode == 1008 || requestCode == 1221) && resultCode == -1 && (activity = getActivity()) != null) {
            MandateItem mandateItem = this.selectedPendingRequest;
            if (mandateItem != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel3 = this.bankViewModel;
                if (mandateConfirmationViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                    mandateConfirmationViewModel3 = null;
                }
                MandateItem mandateItem2 = this.selectedPendingRequest;
                mandateConfirmationViewModel3.rOicYIrx(activity, mandateItem2 != null ? mandateItem2.getMandateTransactionType() : null, mandateItem.getAccRefId());
                return;
            }
            MandateConfirmationViewModel mandateConfirmationViewModel4 = this.bankViewModel;
            if (mandateConfirmationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
                mandateConfirmationViewModel4 = null;
            }
            MandateItem mandateItem3 = this.selectedPendingRequest;
            mandateConfirmationViewModel4.rOicYIrx(activity, mandateItem3 != null ? mandateItem3.getMandateTransactionType() : null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
        qq2TyU2J.eszJ2B0a().setValue(null);
        qq2TyU2J.eszJ2B0a().removeObserver(eeNMl());
        super.onDetach();
    }

    @Override // Do.N1vNRFSd, Qo.RFQ3AA8
    public void pJRO5(net.one97.paytm.pluginupi.common.model.SFMiYa mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        Context context = getContext();
        if (context != null) {
            MandateDetailActivity.INSTANCE.eszJ2B0a(context, mandateItem);
        }
    }

    public final MandateListingFragmentBinding r3XKhbvb() {
        androidx.databinding.VI3TfJlk vI3TfJlkMEx3H = mEx3H();
        if (vI3TfJlkMEx3H != null) {
            return (MandateListingFragmentBinding) vI3TfJlkMEx3H;
        }
        return null;
    }

    @Override // Do.N1vNRFSd, Qo.RFQ3AA8
    public void t6NhO2(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        yuVF0a(mandateItem);
        nXpFZpm(mandateItem);
    }

    @Override // Do.N1vNRFSd, Qo.RFQ3AA8
    public void tF6en9aP() {
        gOqrBax();
    }

    @Override // Do.N1vNRFSd
    public String wPmIc() {
        return "/Automatic_Scheduled_Payment_Section";
    }

    @Override // Do.N1vNRFSd, Qo.RFQ3AA8
    public void x1WJE9FH(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        Context context = getContext();
        if (context != null) {
            MandateDetailActivity.INSTANCE.eszJ2B0a(context, mandateItem);
        }
    }

    public final void yhHcx(MandateItem mandateItem, boolean showProgressView) {
        Qo.MY3jR mY3jR;
        RecyclerView recyclerView;
        if (mandateItem != null) {
            List listNyeBEo = this.optionsAdapter.nyeBEo(mandateItem);
            List list = listNyeBEo;
            if (list == null || list.isEmpty() || listNyeBEo == null || (mY3jR = (Qo.MY3jR) CollectionsKt.first(listNyeBEo)) == null) {
                return;
            }
            int iJdF33N = this.optionsAdapter.jdF33N(mY3jR);
            MandateListingFragmentBinding mandateListingFragmentBindingR3XKhbvb = r3XKhbvb();
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = (mandateListingFragmentBindingR3XKhbvb == null || (recyclerView = mandateListingFragmentBindingR3XKhbvb.rvIPOOptions) == null) ? null : recyclerView.findViewHolderForAdapterPosition(iJdF33N);
            if (gMtmhHQFindViewHolderForAdapterPosition instanceof Po.HicDZW.W7Cnq5) {
                ((Po.HicDZW.W7Cnq5) gMtmhHQFindViewHolderForAdapterPosition).bsO5Vo(showProgressView);
            }
        }
    }

    @Override // Do.N1vNRFSd
    public boolean zECWbFJ() {
        return false;
    }

    @Override // Do.N1vNRFSd
    public String zQo6G() {
        return "/mt_upi_automatic_payments";
    }
}
