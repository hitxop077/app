package net.one97.paytm.moneytransfer.sprint.bioauth;

import Nj.UpiRefreshAccountResponse;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CuakH3s9;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.UvR31Td;
import net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.sprint.host.SprintHostViewModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u0082\u00012\u00020\u0001:\n\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010 \u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010\u0014J\u000f\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010\u0014J\u0018\u0010'\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b'\u0010(JC\u0010/\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00100,H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b2\u00103J]\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0=2\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u00010\u001a2\b\u00109\u001a\u0004\u0018\u00010\u001a2\b\u0010:\u001a\u0004\u0018\u00010\u001a2\b\u0010;\u001a\u0004\u0018\u00010\u001a2\b\u0010<\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b>\u0010?J\u0013\u0010@\u001a\u00020\u001a*\u000204H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00102\b\b\u0002\u0010B\u001a\u00020\u001a¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0010H\u0016¢\u0006\u0004\bE\u0010\u0014J\u0015\u0010G\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u001a¢\u0006\u0004\bG\u0010DJ\r\u0010H\u001a\u00020\u0010¢\u0006\u0004\bH\u0010\u0014J\r\u0010I\u001a\u00020\u0010¢\u0006\u0004\bI\u0010\u0014J\r\u0010J\u001a\u00020\u0010¢\u0006\u0004\bJ\u0010\u0014J\r\u0010K\u001a\u00020\u0010¢\u0006\u0004\bK\u0010\u0014J\u0017\u0010L\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bL\u0010\u0012J\u0019\u0010M\u001a\u00020\u00102\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bM\u0010\u0012J\r\u0010N\u001a\u00020\u0010¢\u0006\u0004\bN\u0010\u0014J\r\u0010O\u001a\u00020\u001c¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\u0010¢\u0006\u0004\bQ\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u0002040^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u0002060^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010`R\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010r\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010u\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010tR\u0014\u0010{\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010tR.\u0010\u0081\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0=0|8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0088\u0001"}, d2 = {"Lnet/one97/paytm/moneytransfer/sprint/bioauth/BioActivationSheetViewModel;", "Lnet/one97/paytm/moneytransfer/sprint/host/SprintHostViewModel;", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/VVpVRy;", "clientParams", "Lff/MY3jR;", "sheetVariant", "Llf/MY3jR;", "bioAuthActivationUseCase", "Lef/RFQ3AA8;", "bioAuthAnalyticsFactory", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/PGzD6265;", "titleResolver", "<init>", "(Lnet/one97/paytm/moneytransfer/sprint/bioauth/VVpVRy;Lff/MY3jR;Llf/MY3jR;Lef/RFQ3AA8;Lnet/one97/paytm/moneytransfer/sprint/bioauth/PGzD6265;)V", "Landroidx/fragment/app/FragmentActivity;", "hostActivity", "", "fxjjp3L", "(Landroidx/fragment/app/FragmentActivity;)V", "zY0gbzI", "()V", "params", "xaBTL6e", "(Lnet/one97/paytm/moneytransfer/sprint/bioauth/VVpVRy;)V", "eeGvX4e", "(Lnet/one97/paytm/moneytransfer/sprint/bioauth/VVpVRy;Landroidx/fragment/app/FragmentActivity;)V", "", "errorCode", "", "fromRefreshFailure", "fromClFailure", "fromServiceAction", "jcL6PiUV", "(Ljava/lang/String;ZZZ)V", "rJZoEBN", "aaT6EaG", "nTsRtF9", "lJEvO", "cS1hSU", "o8XBpFs", "(Lnet/one97/paytm/moneytransfer/sprint/bioauth/VVpVRy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activity", "pspName", "txnId", "Lkotlin/Function1;", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/BioActivationSheetViewModel$MY3jR;", "onResult", "vtWRdB6", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/moneytransfer/sprint/bioauth/VVpVRy;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "alertMessage", "dQccS3", "(Ljava/lang/String;)Z", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/BioActivationSheetViewModel$N1vNRFSd;", "rootState", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/BioActivationSheetViewModel$RFQ3AA8;", "ctaState", Constants.EVENTS_BANK_NAME, "bankLogoUrl", "badgeText", "accountDisplay", "bankTcUrl", "", "kHUok5hr", "(Lnet/one97/paytm/moneytransfer/sprint/bioauth/BioActivationSheetViewModel$N1vNRFSd;Lnet/one97/paytm/moneytransfer/sprint/bioauth/BioActivationSheetViewModel$RFQ3AA8;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "mnnFu", "(Lnet/one97/paytm/moneytransfer/sprint/bioauth/BioActivationSheetViewModel$N1vNRFSd;)Ljava/lang/String;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "lLajV96G", "(Ljava/lang/String;)V", "kwniG", "dismissMethod", "gUh8W", "kYt7w", "eGN7m5", "m8rcW6", "uGNMI", "zqwV0", "mO2eijT", "hOufK", "rGuJugJ", "()Z", "mbqfW", "njNibPNp", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/VVpVRy;", "vo5p9AUA", "Lff/MY3jR;", "lAA5v0F", "()Lff/MY3jR;", "gmzPK", "Llf/MY3jR;", "zYD7SXW6", "Lef/RFQ3AA8;", "xINpNt2d", "Lnet/one97/paytm/moneytransfer/sprint/bioauth/PGzD6265;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "fdmP9GD", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_rootState", "vskcqLTQ", "_ctaState", "Lef/XbU7b;", "pz7TsV", "Lef/XbU7b;", "bioAuthAnalytics", "Lgf/NUIvmoc;", "dNE3s", "Lgf/NUIvmoc;", "bioAuthAnalyticsState", "Lkotlinx/coroutines/IDClkQ0;", "i2VlO", "Lkotlinx/coroutines/IDClkQ0;", "successAutoDismissJob", "zigsCJW", "Z", "sheetClosedByExplicitAction", "ca3iT", "Ljava/lang/String;", "lastActivationErrorCode", "bBHqyf", "clMpin", "xnFvJEz", "flowRequestId", "cOkM2", "landingTitle", "Lkotlinx/coroutines/flow/CWlPQz9u;", "sRtu3PUY", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getUiState", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "uiState", "ytgMq", "N1vNRFSd", "RFQ3AA8", "MY3jR", "LNd998w", "AAnYcst", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BioActivationSheetViewModel extends SprintHostViewModel {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String clMpin;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final String landingTitle;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String lastActivationErrorCode;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public p199gf.NUIvmoc bioAuthAnalyticsState;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final ItX6BnZf _rootState;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p353lf.MY3jR bioAuthActivationUseCase;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public IDClkQ0 successAutoDismissJob;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final VVpVRy clientParams;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public p138ef.XbU7b bioAuthAnalytics;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final CWlPQz9u uiState;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final p168ff.MY3jR sheetVariant;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final ItX6BnZf _ctaState;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final PGzD6265 titleResolver;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String flowRequestId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final p138ef.RFQ3AA8 bioAuthAnalyticsFactory;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean sheetClosedByExplicitAction;
    public static final int lw3QOa = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ VVpVRy $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(VVpVRy vVpVRy, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$params = vVpVRy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BioActivationSheetViewModel.this.new GU39Hcg(this.$params, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p353lf.MY3jR mY3jR = BioActivationSheetViewModel.this.bioAuthActivationUseCase;
                String strAXYSYCVY = this.$params.aXYSYCVY();
                String strUTIfLNK0 = this.$params.uTIfLNK0();
                this.label = 1;
                obj = mY3jR.q1ORKN(strAXYSYCVY, strUTIfLNK0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p001if.MY3jR mY3jR2 = (p001if.MY3jR) obj;
            if (mY3jR2 instanceof p001if.MY3jR.C1411MY3jR) {
                p001if.MY3jR.C1411MY3jR c1411MY3jR = (p001if.MY3jR.C1411MY3jR) mY3jR2;
                c1411MY3jR.eszJ2B0a().getmErrorCode();
                c1411MY3jR.eszJ2B0a().getAlertMessage();
            } else {
                if (!(mY3jR2 instanceof if.MY3jR.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                UpiRefreshAccountResponse upiRefreshAccountResponseEszJ2B0a = ((if.MY3jR.AAnYcst) mY3jR2).eszJ2B0a();
                upiRefreshAccountResponseEszJ2B0a.getStatus();
                upiRefreshAccountResponseEszJ2B0a.getRespCode();
                upiRefreshAccountResponseEszJ2B0a.getRespMessage();
                upiRefreshAccountResponseEszJ2B0a.getRequestId();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ FragmentActivity $hostActivity;
        final /* synthetic */ VVpVRy $params;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ MY3jR $clResult;
            final /* synthetic */ FragmentActivity $hostActivity;
            final /* synthetic */ VVpVRy $params;
            final /* synthetic */ String $txnId;
            int label;
            final /* synthetic */ BioActivationSheetViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(MY3jR mY3jR, BioActivationSheetViewModel bioActivationSheetViewModel, VVpVRy vVpVRy, String str, FragmentActivity fragmentActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$clResult = mY3jR;
                this.this$0 = bioActivationSheetViewModel;
                this.$params = vVpVRy;
                this.$txnId = str;
                this.$hostActivity = fragmentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$clResult, this.this$0, this.$params, this.$txnId, this.$hostActivity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR = this.$clResult;
                    if (mY3jR instanceof MY3jR.RFQ3AA8) {
                        this.this$0._ctaState.setValue(RFQ3AA8.DEFAULT);
                        this.this$0.lJEvO();
                    } else if (mY3jR instanceof MY3jR.C1686MY3jR) {
                        ((MY3jR.C1686MY3jR) mY3jR).aXYSYCVY();
                        String strEszJ2B0a = ((MY3jR.C1686MY3jR) this.$clResult).eszJ2B0a();
                        if (strEszJ2B0a != null) {
                            StringsKt.isBlank(strEszJ2B0a);
                        }
                        String strELbhX59K = ((MY3jR.C1686MY3jR) this.$clResult).eLbhX59K();
                        if (strELbhX59K != null) {
                            StringsKt.isBlank(strELbhX59K);
                        }
                        BioActivationSheetViewModel bioActivationSheetViewModel = this.this$0;
                        String strAXYSYCVY = ((MY3jR.C1686MY3jR) this.$clResult).aXYSYCVY();
                        BioActivationSheetViewModel.ahxwvx7(bioActivationSheetViewModel, strAXYSYCVY == null ? SDKConstants.UNKNOWN : strAXYSYCVY, false, true, false, 10, null);
                    } else {
                        if (!(mY3jR instanceof MY3jR.AAnYcst)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (this.this$0.getSheetVariant() == p168ff.MY3jR.CHECK_BALANCE) {
                            this.this$0.clMpin = ((MY3jR.AAnYcst) this.$clResult).aXYSYCVY();
                        }
                        this.this$0._ctaState.setValue(RFQ3AA8.DEFAULT);
                        this.this$0._rootState.setValue(N1vNRFSd.PROCESSING);
                        p353lf.MY3jR mY3jR2 = this.this$0.bioAuthActivationUseCase;
                        p001if.AAnYcst aAnYcst = new p001if.AAnYcst(this.$params.aXYSYCVY(), this.$params.uYRSwDm(), ((MY3jR.AAnYcst) this.$clResult).aXYSYCVY(), ((MY3jR.AAnYcst) this.$clResult).eszJ2B0a(), this.$txnId);
                        String strUTIfLNK0 = this.$params.uTIfLNK0();
                        this.label = 1;
                        obj = mY3jR2.dUI84(aAnYcst, strUTIfLNK0, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                p001if.RFQ3AA8 rfq3aa8 = (p001if.RFQ3AA8) obj;
                if (rfq3aa8 instanceof if.RFQ3AA8.MY3jR) {
                    Objects.toString(rfq3aa8);
                    BioActivationSheetViewModel bioActivationSheetViewModel2 = this.this$0;
                    String str = ((if.RFQ3AA8.MY3jR) rfq3aa8).eszJ2B0a().getmErrorCode();
                    BioActivationSheetViewModel.ahxwvx7(bioActivationSheetViewModel2, str == null ? SDKConstants.UNKNOWN : str, false, false, true, 6, null);
                } else {
                    if (!(rfq3aa8 instanceof if.RFQ3AA8.AAnYcst)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.cS1hSU();
                    this.this$0._rootState.setValue(N1vNRFSd.SUCCESS);
                    this.this$0.zqwV0(this.$hostActivity);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(VVpVRy vVpVRy, FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$params = vVpVRy;
            this.$activity = fragmentActivity;
            this.$hostActivity = fragmentActivity2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(BioActivationSheetViewModel bioActivationSheetViewModel, VVpVRy vVpVRy, String str, FragmentActivity fragmentActivity, MY3jR mY3jR) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(bioActivationSheetViewModel), null, null, new MY3jR(mY3jR, bioActivationSheetViewModel, vVpVRy, str, fragmentActivity, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BioActivationSheetViewModel.this.new HicDZW(this.$params, this.$activity, this.$hostActivity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BioActivationSheetViewModel bioActivationSheetViewModel = BioActivationSheetViewModel.this;
                VVpVRy vVpVRy = this.$params;
                this.label = 1;
                obj = bioActivationSheetViewModel.o8XBpFs(vVpVRy, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (StringsKt.isBlank(str)) {
                BioActivationSheetViewModel.ahxwvx7(BioActivationSheetViewModel.this, null, false, false, false, 15, null);
                return Unit.INSTANCE;
            }
            StringsKt.isBlank(this.$params.q1ORKN());
            final String strEgsKh = net.one97.paytm.pluginupi.common.utils.Gyx10a.egsKh();
            BioActivationSheetViewModel.this.flowRequestId = strEgsKh;
            BioActivationSheetViewModel.this._ctaState.setValue(RFQ3AA8.LOADING);
            final BioActivationSheetViewModel bioActivationSheetViewModel2 = BioActivationSheetViewModel.this;
            FragmentActivity fragmentActivity = this.$activity;
            final VVpVRy vVpVRy2 = this.$params;
            final FragmentActivity fragmentActivity2 = this.$hostActivity;
            bioActivationSheetViewModel2.vtWRdB6(fragmentActivity, vVpVRy2, str, strEgsKh, new Function1() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.NUIvmoc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BioActivationSheetViewModel.HicDZW.invokeSuspend$lambda$0(bioActivationSheetViewModel2, vVpVRy2, strEgsKh, fragmentActivity2, (BioActivationSheetViewModel.MY3jR) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ int $dismissDelaySeconds;
        final /* synthetic */ FragmentActivity $hostActivity;
        int label;
        final /* synthetic */ BioActivationSheetViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(int i10, BioActivationSheetViewModel bioActivationSheetViewModel, FragmentActivity fragmentActivity, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$dismissDelaySeconds = i10;
            this.this$0 = bioActivationSheetViewModel;
            this.$hostActivity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$dismissDelaySeconds, this.this$0, this.$hostActivity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = ((long) this.$dismissDelaySeconds) * 1000;
                this.label = 1;
                if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.this$0._rootState.getValue() != N1vNRFSd.SUCCESS) {
                Objects.toString(this.this$0._rootState.getValue());
                return Unit.INSTANCE;
            }
            this.this$0.fxjjp3L(this.$hostActivity);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        BioActivationSheetViewModel eszJ2B0a(VVpVRy vVpVRy, p168ff.MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.L$0;
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.L$1;
            BioActivationSheetViewModel bioActivationSheetViewModel = BioActivationSheetViewModel.this;
            return bioActivationSheetViewModel.kHUok5hr(n1vNRFSd, rfq3aa8, bioActivationSheetViewModel.clientParams.osx7Pl0E(), BioActivationSheetViewModel.this.clientParams.ivfTYNl(), BioActivationSheetViewModel.this.clientParams.zDWsfFRp(), BioActivationSheetViewModel.this.clientParams.eszJ2B0a(), BioActivationSheetViewModel.this.clientParams.dUI84());
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8, Continuation<? super Map<String, String>> continuation) {
            Lx1jI lx1jI = BioActivationSheetViewModel.this.new Lx1jI(continuation);
            lx1jI.L$0 = n1vNRFSd;
            lx1jI.L$1 = rfq3aa8;
            return lx1jI.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String bioAuthCred, String verificationData) {
                super(null);
                Intrinsics.checkNotNullParameter(bioAuthCred, "bioAuthCred");
                Intrinsics.checkNotNullParameter(verificationData, "verificationData");
                this.eszJ2B0a = bioAuthCred;
                this.aXYSYCVY = verificationData;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AAnYcst)) {
                    return false;
                }
                AAnYcst aAnYcst = (AAnYcst) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Success(bioAuthCred=" + this.eszJ2B0a + ", verificationData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.BioActivationSheetViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1686MY3jR extends MY3jR {
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final String eszJ2B0a;

            public C1686MY3jR(String str, String str2, String str3) {
                super(null);
                this.eszJ2B0a = str;
                this.aXYSYCVY = str2;
                this.eLbhX59K = str3;
            }

            public final String aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public final String eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1686MY3jR)) {
                    return false;
                }
                C1686MY3jR c1686MY3jR = (C1686MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, c1686MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c1686MY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, c1686MY3jR.eLbhX59K);
            }

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                String str = this.eszJ2B0a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.aXYSYCVY;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.eLbhX59K;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                return "Failed(message=" + this.eszJ2B0a + ", bioAuthCred=" + this.aXYSYCVY + ", verificationData=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RFQ3AA8);
            }

            public int hashCode() {
                return -1380185208;
            }

            public String toString() {
                return "UserCancelled";
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        DEFAULT,
        PROCESSING,
        SUCCESS,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<N1vNRFSd> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        DEFAULT,
        LOADING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $hostActivity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(FragmentActivity fragmentActivity, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$hostActivity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BioActivationSheetViewModel.this.new W7Cnq5(this.$hostActivity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (BioActivationSheetViewModel.this._rootState.getValue() != N1vNRFSd.PROCESSING) {
                    Object value = BioActivationSheetViewModel.this._ctaState.getValue();
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.LOADING;
                    if (value != rfq3aa8) {
                        BioActivationSheetViewModel.this.aaT6EaG();
                        if (UhFXwfhx.pOWyalWZ.q1ORKN().idA9qq()) {
                            BioActivationSheetViewModel.this._ctaState.setValue(rfq3aa8);
                            p353lf.MY3jR mY3jR = BioActivationSheetViewModel.this.bioAuthActivationUseCase;
                            String strAXYSYCVY = BioActivationSheetViewModel.this.clientParams.aXYSYCVY();
                            String strUTIfLNK0 = BioActivationSheetViewModel.this.clientParams.uTIfLNK0();
                            this.label = 1;
                            obj = mY3jR.q1ORKN(strAXYSYCVY, strUTIfLNK0, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            BioActivationSheetViewModel bioActivationSheetViewModel = BioActivationSheetViewModel.this;
                            bioActivationSheetViewModel.xaBTL6e(bioActivationSheetViewModel.clientParams);
                            BioActivationSheetViewModel bioActivationSheetViewModel2 = BioActivationSheetViewModel.this;
                            bioActivationSheetViewModel2.eeGvX4e(bioActivationSheetViewModel2.clientParams, this.$hostActivity);
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p001if.MY3jR mY3jR2 = (p001if.MY3jR) obj;
            if (mY3jR2 instanceof p001if.MY3jR.C1411MY3jR) {
                p001if.MY3jR.C1411MY3jR c1411MY3jR = (p001if.MY3jR.C1411MY3jR) mY3jR2;
                c1411MY3jR.eszJ2B0a().getmErrorCode();
                c1411MY3jR.eszJ2B0a().getAlertMessage();
                BioActivationSheetViewModel.ahxwvx7(BioActivationSheetViewModel.this, null, true, false, false, 13, null);
                return Unit.INSTANCE;
            }
            if (!(mY3jR2 instanceof if.MY3jR.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            UpiRefreshAccountResponse upiRefreshAccountResponseEszJ2B0a = ((if.MY3jR.AAnYcst) mY3jR2).eszJ2B0a();
            upiRefreshAccountResponseEszJ2B0a.getStatus();
            upiRefreshAccountResponseEszJ2B0a.getRespCode();
            upiRefreshAccountResponseEszJ2B0a.getRespMessage();
            upiRefreshAccountResponseEszJ2B0a.getRequestId();
            Objects.toString(upiRefreshAccountResponseEszJ2B0a.getRespDetails());
            BioActivationSheetViewModel.this._ctaState.setValue(RFQ3AA8.DEFAULT);
            BioActivationSheetViewModel bioActivationSheetViewModel3 = BioActivationSheetViewModel.this;
            bioActivationSheetViewModel3.eeGvX4e(bioActivationSheetViewModel3.clientParams, this.$hostActivity);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.values().length];
            try {
                iArr[N1vNRFSd.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N1vNRFSd.PROCESSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N1vNRFSd.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N1vNRFSd.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public BioActivationSheetViewModel(VVpVRy clientParams, p168ff.MY3jR sheetVariant, p353lf.MY3jR bioAuthActivationUseCase, p138ef.RFQ3AA8 bioAuthAnalyticsFactory, PGzD6265 titleResolver) {
        Intrinsics.checkNotNullParameter(clientParams, "clientParams");
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        Intrinsics.checkNotNullParameter(bioAuthActivationUseCase, "bioAuthActivationUseCase");
        Intrinsics.checkNotNullParameter(bioAuthAnalyticsFactory, "bioAuthAnalyticsFactory");
        Intrinsics.checkNotNullParameter(titleResolver, "titleResolver");
        this.clientParams = clientParams;
        this.sheetVariant = sheetVariant;
        this.bioAuthActivationUseCase = bioAuthActivationUseCase;
        this.bioAuthAnalyticsFactory = bioAuthAnalyticsFactory;
        this.titleResolver = titleResolver;
        N1vNRFSd n1vNRFSd = N1vNRFSd.DEFAULT;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(n1vNRFSd);
        this._rootState = itX6BnZfEszJ2B0a;
        RFQ3AA8 rfq3aa8 = RFQ3AA8.DEFAULT;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(rfq3aa8);
        this._ctaState = itX6BnZfEszJ2B0a2;
        this.bioAuthAnalyticsState = new p199gf.NUIvmoc(false, false, false, null, 0L, false, false, false, false, false, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, 134217727, null);
        this.lastActivationErrorCode = SDKConstants.UNKNOWN;
        this.landingTitle = titleResolver.aXYSYCVY(sheetVariant);
        this.uiState = kotlinx.coroutines.flow.Lx1jI.akPTh9t(kotlinx.coroutines.flow.Lx1jI.q1ORKN(itX6BnZfEszJ2B0a, itX6BnZfEszJ2B0a2, new Lx1jI(null)), CuakH3s9.eszJ2B0a(this), UvR31Td.eszJ2B0a.eLbhX59K(), kHUok5hr(n1vNRFSd, rfq3aa8, clientParams.osx7Pl0E(), clientParams.ivfTYNl(), clientParams.zDWsfFRp(), clientParams.eszJ2B0a(), clientParams.dUI84()));
    }

    public static /* synthetic */ void ahxwvx7(BioActivationSheetViewModel bioActivationSheetViewModel, String str, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = SDKConstants.UNKNOWN;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            z12 = false;
        }
        bioActivationSheetViewModel.jcL6PiUV(str, z10, z11, z12);
    }

    public static /* synthetic */ void lRish(BioActivationSheetViewModel bioActivationSheetViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "TPAP_MONEYTRANSFER";
        }
        bioActivationSheetViewModel.lLajV96G(str);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    public static final Unit rOicYIrx(Function1 function1, BioActivationSheetViewModel bioActivationSheetViewModel, boolean z10, String str, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z12, Map map, String str2) {
        Object obj = map != null ? map.get(Ae.AAnYcst.EnumC0002AAnYcst.INITIAL.getType()) : null;
        String str3 = obj instanceof String ? (String) obj : null;
        if (n1vNRFSd != null) {
            n1vNRFSd.getAlertMessage();
        }
        if (z10 && str3 != null && !StringsKt.isBlank(str3) && str != null && !StringsKt.isBlank(str)) {
            function1.invoke(new MY3jR.AAnYcst(str3, str));
        } else if (z12) {
            function1.invoke(MY3jR.RFQ3AA8.eszJ2B0a);
        } else {
            if (bioActivationSheetViewModel.dQccS3(n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null)) {
                function1.invoke(MY3jR.RFQ3AA8.eszJ2B0a);
            } else {
                function1.invoke(new MY3jR.C1686MY3jR(n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null, str3, str));
            }
        }
        return Unit.INSTANCE;
    }

    public final void aaT6EaG() {
        p138ef.XbU7b xbU7b = this.bioAuthAnalytics;
        if (xbU7b != null) {
            xbU7b.eLbhX59K();
        }
    }

    public final void cS1hSU() {
        p138ef.XbU7b xbU7b = this.bioAuthAnalytics;
        if (xbU7b != null) {
            xbU7b.dUI84("autodismiss");
        }
    }

    public final boolean dQccS3(String alertMessage) {
        return StringsKt.equals(alertMessage, SDKConstants.MPIN_BACK_PRESS_MESSAGE, true);
    }

    public final void eGN7m5() {
        this.sheetClosedByExplicitAction = true;
    }

    public final void eeGvX4e(VVpVRy params, FragmentActivity hostActivity) {
        if (hostActivity == null) {
            ahxwvx7(this, null, false, false, false, 15, null);
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(params, hostActivity, hostActivity, null), 3, null);
        }
    }

    public final void fxjjp3L(FragmentActivity hostActivity) {
        eGN7m5();
        zY0gbzI();
        Mf.AAnYcst.aXYSYCVY(hostActivity);
    }

    public final void gUh8W(String dismissMethod) {
        p138ef.XbU7b xbU7b;
        Intrinsics.checkNotNullParameter(dismissMethod, "dismissMethod");
        if (this.sheetClosedByExplicitAction || (xbU7b = this.bioAuthAnalytics) == null) {
            return;
        }
        xbU7b.aXYSYCVY(dismissMethod, this.bioAuthAnalyticsState);
    }

    @Override // net.one97.paytm.moneytransfer.sprint.host.SprintHostViewModel
    public CWlPQz9u getUiState() {
        return this.uiState;
    }

    public final void hOufK() {
        p138ef.XbU7b xbU7b;
        if (this._rootState.getValue() == N1vNRFSd.ERROR && (xbU7b = this.bioAuthAnalytics) != null) {
            xbU7b.osx7Pl0E(this.lastActivationErrorCode);
        }
    }

    public final void jcL6PiUV(String errorCode, boolean fromRefreshFailure, boolean fromClFailure, boolean fromServiceAction) {
        this._rootState.setValue(N1vNRFSd.ERROR);
        this._ctaState.setValue(RFQ3AA8.DEFAULT);
        this.clMpin = null;
        this.flowRequestId = null;
        if (fromRefreshFailure) {
            return;
        }
        if (fromClFailure || fromServiceAction) {
            this.lastActivationErrorCode = errorCode;
            p138ef.XbU7b xbU7b = this.bioAuthAnalytics;
            if (xbU7b != null) {
                xbU7b.zPJpxWz(errorCode, p138ef.W7Cnq5.ivfTYNl(errorCode, null, 2, null));
            }
        }
    }

    public final Map kHUok5hr(N1vNRFSd rootState, RFQ3AA8 ctaState, String bankName, String bankLogoUrl, String badgeText, String accountDisplay, String bankTcUrl) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("step", mnnFu(rootState));
        mapCreateMapBuilder.put("ctaLoading", String.valueOf(ctaState == RFQ3AA8.LOADING));
        if (bankName != null && !StringsKt.isBlank(bankName)) {
            mapCreateMapBuilder.put(Constants.EVENTS_BANK_NAME, bankName);
        }
        if (bankLogoUrl != null && !StringsKt.isBlank(bankLogoUrl)) {
            mapCreateMapBuilder.put("bankLogoUrl", bankLogoUrl);
        }
        if (badgeText != null && !StringsKt.isBlank(badgeText)) {
            mapCreateMapBuilder.put("badgeText", badgeText);
        }
        if (accountDisplay != null && !StringsKt.isBlank(accountDisplay)) {
            mapCreateMapBuilder.put("accountDisplay", accountDisplay);
        }
        if (bankTcUrl != null && !StringsKt.isBlank(bankTcUrl)) {
            mapCreateMapBuilder.put("bankTcUrl", bankTcUrl);
        }
        mapCreateMapBuilder.put("landingTitle", this.landingTitle);
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final void kYt7w() {
        p138ef.XbU7b xbU7b = this.bioAuthAnalytics;
        if (xbU7b != null) {
            xbU7b.oZ7qYn();
        }
    }

    public void kwniG() {
        uGNMI();
        rJZoEBN();
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final p168ff.MY3jR getSheetVariant() {
        return this.sheetVariant;
    }

    public final void lJEvO() {
        p138ef.XbU7b xbU7b = this.bioAuthAnalytics;
        if (xbU7b != null) {
            xbU7b.ivfTYNl(this.bioAuthAnalyticsState);
        }
    }

    public final void lLajV96G(String verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.bioAuthAnalytics = this.bioAuthAnalyticsFactory.eszJ2B0a(this.sheetVariant, this.clientParams.aXYSYCVY(), verticalId, this.clientParams.qLLw0g(), this.clientParams.eLbhX59K());
        this.bioAuthAnalyticsState = new p199gf.NUIvmoc(false, false, false, null, 0L, false, false, false, false, false, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, 134217727, null);
    }

    public final void m8rcW6() {
        p138ef.XbU7b xbU7b;
        if (this._rootState.getValue() == N1vNRFSd.ERROR && (xbU7b = this.bioAuthAnalytics) != null) {
            xbU7b.zDWsfFRp(this.lastActivationErrorCode);
        }
    }

    public final void mO2eijT(FragmentActivity hostActivity) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(hostActivity, null), 3, null);
    }

    public final void mbqfW() {
        uGNMI();
    }

    public final String mnnFu(N1vNRFSd n1vNRFSd) {
        int i10 = XbU7b.eszJ2B0a[n1vNRFSd.ordinal()];
        if (i10 == 1) {
            return "default";
        }
        if (i10 == 2) {
            return "processing";
        }
        if (i10 == 3) {
            return "success";
        }
        if (i10 == 4) {
            return AddMoneyConstants.THIRD_PARTY_ERROR;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void nTsRtF9() {
        p138ef.XbU7b xbU7b = this.bioAuthAnalytics;
        if (xbU7b != null) {
            xbU7b.rjljd6i();
        }
    }

    public final Object o8XBpFs(VVpVRy vVpVRy, Continuation continuation) {
        String string = StringsKt.trim((CharSequence) vVpVRy.q1ORKN()).toString();
        return string.length() > 0 ? string : this.bioAuthActivationUseCase.uTIfLNK0(vVpVRy.aXYSYCVY(), continuation);
    }

    public final boolean rGuJugJ() {
        return this._rootState.getValue() == N1vNRFSd.ERROR;
    }

    public final void rJZoEBN() {
        p138ef.XbU7b xbU7b = this.bioAuthAnalytics;
        if (xbU7b != null) {
            xbU7b.eszJ2B0a(this.bioAuthAnalyticsState);
        }
    }

    public final void uGNMI() {
        IDClkQ0 iDClkQ0 = this.successAutoDismissJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.successAutoDismissJob = null;
        this.sheetClosedByExplicitAction = false;
        this.lastActivationErrorCode = SDKConstants.UNKNOWN;
        this.clMpin = null;
        this.flowRequestId = null;
        this._rootState.setValue(N1vNRFSd.DEFAULT);
        this._ctaState.setValue(RFQ3AA8.DEFAULT);
    }

    public final void vtWRdB6(FragmentActivity activity, VVpVRy params, String pspName, String txnId, final Function1 onResult) {
        if (StringsKt.isBlank(params.oZ7qYn()) || params.zPJpxWz().isEmpty()) {
            StringsKt.isBlank(params.oZ7qYn());
            params.zPJpxWz().size();
            onResult.invoke(new MY3jR.C1686MY3jR("Activation context is missing", null, null));
            return;
        }
        params.aXYSYCVY();
        StringsKt.isBlank(pspName);
        nTsRtF9();
        MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
        QLaNltKD qLaNltKDEszJ2B0a = CuakH3s9.eszJ2B0a(this);
        String strRjljd6i = params.rjljd6i();
        String strUYRSwDm = params.uYRSwDm();
        String strUYRSwDm2 = params.uYRSwDm();
        String strAXYSYCVY = params.aXYSYCVY();
        net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc = net.one97.paytm.pluginupi.common.utils.NUIvmoc.BioAuth;
        ArrayList arrayListZPJpxWz = params.zPJpxWz();
        String strOZ7qYn = params.oZ7qYn();
        mTSDKInteractor.myMyVU(activity, qLaNltKDEszJ2B0a, strRjljd6i, strUYRSwDm, strUYRSwDm2, strAXYSYCVY, txnId, nUIvmoc, arrayListZPJpxWz, pspName, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : new net.one97.paytm.pluginupi.common.model.LNd998w(params.osx7Pl0E(), null, txnId, null, params.osx7Pl0E(), params.eszJ2B0a(), false, false, null, null, null, false, false, null, 16330, null), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 4096) != 0 ? null : null, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & 8192) != 0 ? null : null, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : strOZ7qYn, (p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : null, new Function7() { // from class: net.one97.paytm.moneytransfer.sprint.bioauth.Gyx10a
            @Override // kotlin.jvm.functions.Function7
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return BioActivationSheetViewModel.rOicYIrx(onResult, this, ((Boolean) obj).booleanValue(), (String) obj2, ((Boolean) obj3).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj4, ((Boolean) obj5).booleanValue(), (Map) obj6, (String) obj7);
            }
        });
    }

    public final void xaBTL6e(VVpVRy params) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(params, null), 3, null);
    }

    public final void zY0gbzI() {
        Mf.LNd998w lNd998w = Mf.LNd998w.eszJ2B0a;
        String strAXYSYCVY = lNd998w.aXYSYCVY();
        if (strAXYSYCVY == null) {
            strAXYSYCVY = "";
        }
        if (StringsKt.isBlank(strAXYSYCVY)) {
            return;
        }
        lNd998w.eszJ2B0a(strAXYSYCVY, new Mf.RFQ3AA8.AAnYcst(net.one97.paytm.moneytransfer.sprint.bioauth.MY3jR.eszJ2B0a.eszJ2B0a(this.sheetVariant, this.clMpin, this.clientParams.aXYSYCVY(), this.flowRequestId)));
        this.clMpin = null;
        this.flowRequestId = null;
    }

    public final void zqwV0(FragmentActivity hostActivity) {
        int iSjlceay = UhFXwfhx.pOWyalWZ.q1ORKN().sjlceay();
        if (iSjlceay <= 0) {
            return;
        }
        IDClkQ0 iDClkQ0 = this.successAutoDismissJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.successAutoDismissJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JQAVH(iSjlceay, this, hostActivity, null), 3, null);
    }
}
