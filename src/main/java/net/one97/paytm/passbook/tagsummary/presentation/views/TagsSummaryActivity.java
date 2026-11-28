package net.one97.paytm.passbook.tagsummary.presentation.views;

import Mg.PaymentHistoryTransactionItems;
import Mh.TransactionGetTagResponse;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.SvaBAkIt;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.passbook.PassbookTagUpdate;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.budget.presentation.views.BudgetActivity;
import net.one97.paytm.passbook.common.compose.FtzTzIH2;
import net.one97.paytm.passbook.common.compose.HUx1xD;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.tagsummary.presentation.viewmodel.TagsSummaryViewModel;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.utility.B7egvu;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p106dd.ECK8f;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J%\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J9\u0010'\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\r2 \b\u0002\u0010&\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010$j\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u0001`%H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H\u0014¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0004H\u0014¢\u0006\u0004\b6\u0010\u0003R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lnet/one97/paytm/passbook/tagsummary/presentation/views/TagsSummaryActivity;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "<init>", "()V", "", "observeHideState", "observeSwipeActions", "LMg/GU39Hcg;", "transaction", "showHideConfirmationSheet", "(LMg/GU39Hcg;)V", "showHideSessionAutoSheet", "dismissHideBottomSheet", "", "msg", "Lkotlin/Function0;", "onDismissed", "showHideTxnErrorBottomSheet", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "sendHideConfirmedFailurePulse", "(Ljava/lang/String;)V", "showSuccessSnackBar", "openEditTagSheet", "txnId", "LOh/MY3jR;", "state", "handleTagResult", "(Ljava/lang/String;LOh/MY3jR;)V", "", "index", "openTransactionDetailsPage", "(ILMg/GU39Hcg;)V", "Landroid/content/Intent;", "createIntentForTransactionDetails", "(LMg/GU39Hcg;)Landroid/content/Intent;", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "sendPulse", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Lah/N1vNRFSd$MY3jR;", AddMoneyConstants.THIRD_PARTY_ERROR, "showDialog", "(Lah/N1vNRFSd$MY3jR;)V", "registerEvents", "handleBackPress", "getStatusBarColor", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onDestroy", "Lnet/one97/paytm/passbook/tagsummary/presentation/viewmodel/TagsSummaryViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lnet/one97/paytm/passbook/tagsummary/presentation/viewmodel/TagsSummaryViewModel;", "viewModel", "Ldd/ECK8f;", "mErrorAlertDialog", "Ldd/ECK8f;", "Lnet/one97/paytm/passbook/hideunhidetxn/ui/RkdvoZ;", "hideBottomSheet", "Lnet/one97/paytm/passbook/hideunhidetxn/ui/RkdvoZ;", "Lkotlinx/coroutines/IDClkQ0;", "eventFluxJob", "Lkotlinx/coroutines/IDClkQ0;", "", "isTagUpdated", "Z", "isTagUpdatedOnDetailPage", "pendingHideForErrorPulse", "LMg/GU39Hcg;", "lastBudgetRevision", "I", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class TagsSummaryActivity extends Hilt_TagsSummaryActivity {
    public static final String EXTRA_HAS_TAG_AMOUNT = "hasTagAmount";
    public static final String EXTRA_SELECTED_MONTH = "selectedMonth";
    public static final String EXTRA_SOURCE = "source";
    public static final String EXTRA_TAG_AMOUNT = "tagAmount";
    public static final String EXTRA_TAG_NAME = "tagName";
    public static final String EXTRA_TAG_UPDATED = "tagUpdated";
    public static final String EXTRA_TXN_DATE = "txnDate";
    private IDClkQ0 eventFluxJob;
    private net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ hideBottomSheet;
    private boolean isTagUpdated;
    private boolean isTagUpdatedOnDetailPage;
    private ECK8f mErrorAlertDialog;
    private PaymentHistoryTransactionItems pendingHideForErrorPulse;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(TagsSummaryViewModel.class), new Lx1jI(this), new JQAVH(this), new Bv3FS(null, this));
    private int lastBudgetRevision = Ng.MY3jR.eszJ2B0a.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ TagsSummaryActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1773MY3jR extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ TagsSummaryActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1773MY3jR(TagsSummaryActivity tagsSummaryActivity, Continuation<? super C1773MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = tagsSummaryActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(TagsSummaryActivity tagsSummaryActivity) {
                    tagsSummaryActivity.getViewModel().mVyDwN();
                    tagsSummaryActivity.pendingHideForErrorPulse = null;
                    return Unit.INSTANCE;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1773MY3jR c1773MY3jR = new C1773MY3jR(this.this$0, continuation);
                    c1773MY3jR.L$0 = obj;
                    return c1773MY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR mY3jR = (net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR) this.L$0;
                    if (mY3jR instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.XbU7b) {
                        net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.XbU7b xbU7b = (net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.XbU7b) mY3jR;
                        this.this$0.pendingHideForErrorPulse = xbU7b.eszJ2B0a();
                        this.this$0.showHideConfirmationSheet(xbU7b.eszJ2B0a());
                    } else if (mY3jR instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.W7Cnq5) {
                        net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.W7Cnq5 w7Cnq5 = (net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.W7Cnq5) mY3jR;
                        this.this$0.pendingHideForErrorPulse = w7Cnq5.eszJ2B0a();
                        this.this$0.showHideSessionAutoSheet(w7Cnq5.eszJ2B0a());
                    } else if (mY3jR instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.C1771MY3jR) {
                        this.this$0.dismissHideBottomSheet();
                        this.this$0.getViewModel().m9CVKvQy(((net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.C1771MY3jR) mY3jR).eszJ2B0a());
                    } else if (mY3jR instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.N1vNRFSd) {
                        net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.osx7Pl0E(true);
                        net.one97.paytm.passbook.utility.QChIE25g.njNibPNp.zDWsfFRp();
                        this.this$0.pendingHideForErrorPulse = null;
                        this.this$0.showSuccessSnackBar();
                        this.this$0.getViewModel().mVyDwN();
                    } else if (mY3jR instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.AAnYcst) {
                        this.this$0.dismissHideBottomSheet();
                        String strEszJ2B0a = ((net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.AAnYcst) mY3jR).eszJ2B0a();
                        if (strEszJ2B0a == null) {
                            strEszJ2B0a = this.this$0.getString(net.one97.paytm.passbook.Gyx10a.passbook_payment_history_list_default_failure_msg);
                            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
                        }
                        this.this$0.sendHideConfirmedFailurePulse(strEszJ2B0a);
                        final TagsSummaryActivity tagsSummaryActivity = this.this$0;
                        tagsSummaryActivity.showHideTxnErrorBottomSheet(strEszJ2B0a, new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.EY5bX
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TagsSummaryActivity.AAnYcst.MY3jR.C1773MY3jR.invokeSuspend$lambda$0(tagsSummaryActivity);
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR mY3jR, Continuation<? super Unit> continuation) {
                    return ((C1773MY3jR) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TagsSummaryActivity tagsSummaryActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = tagsSummaryActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uMpAwBV = this.this$0.getViewModel().getHideTransactionState();
                    C1773MY3jR c1773MY3jR = new C1773MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(cWlPQz9uMpAwBV, c1773MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryActivity.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TagsSummaryActivity tagsSummaryActivity = TagsSummaryActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(tagsSummaryActivity, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(tagsSummaryActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(PaymentHistoryTransactionItems paymentHistoryTransactionItems, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryActivity.this.new GU39Hcg(this.$transaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TagsSummaryActivity.this.sendPulse("hide_bottomsheet_action", CollectionsKt.arrayListOf("confirmed"));
                this.label = 1;
                if (VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TagsSummaryActivity.this.getViewModel().uGNMI(this.$transaction);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryTransactionItems $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(PaymentHistoryTransactionItems paymentHistoryTransactionItems, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$transaction = paymentHistoryTransactionItems;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryActivity.this.new HicDZW(this.$transaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TagsSummaryActivity.this.getViewModel().uGNMI(this.$transaction);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {
        public final /* synthetic */ String vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ TagsSummaryActivity njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public MY3jR(TagsSummaryActivity tagsSummaryActivity, String str) {
                this.njNibPNp = tagsSummaryActivity;
                this.vo5p9AUA = str;
            }

            public static final Unit jAM6dcNA(TagsSummaryActivity tagsSummaryActivity) {
                tagsSummaryActivity.getOnBackPressedDispatcher().q1ORKN();
                return Unit.INSTANCE;
            }

            public static final Unit mTWLV(TagsSummaryActivity tagsSummaryActivity) {
                tagsSummaryActivity.startActivity(BudgetActivity.INSTANCE.eszJ2B0a(tagsSummaryActivity, tagsSummaryActivity.getViewModel().getTagName()));
                return Unit.INSTANCE;
            }

            public static final Unit n84TFkA9(FtzTzIH2 ftzTzIH2, TagsSummaryActivity tagsSummaryActivity, p202gi.LNd998w swipeItem, PaymentHistoryTransactionItems transaction) {
                Intrinsics.checkNotNullParameter(swipeItem, "swipeItem");
                Intrinsics.checkNotNullParameter(transaction, "transaction");
                ftzTzIH2.eLbhX59K();
                if (net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(tagsSummaryActivity)) {
                    tagsSummaryActivity.getViewModel().sjlceay(swipeItem, transaction);
                } else {
                    net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(tagsSummaryActivity);
                }
                return Unit.INSTANCE;
            }

            public static final List oyaOvpOs(TagsSummaryActivity tagsSummaryActivity, PaymentHistoryTransactionItems transaction) {
                Intrinsics.checkNotNullParameter(transaction, "transaction");
                return tagsSummaryActivity.getViewModel().ywA25jds(transaction);
            }

            public static final Unit q1ORKN(TagsSummaryActivity tagsSummaryActivity, int i10, PaymentHistoryTransactionItems transaction) {
                Intrinsics.checkNotNullParameter(transaction, "transaction");
                tagsSummaryActivity.openTransactionDetailsPage(i10, transaction);
                return Unit.INSTANCE;
            }

            public static final Unit rJCQt16(TagsSummaryActivity tagsSummaryActivity) {
                tagsSummaryActivity.startActivity(BudgetActivity.INSTANCE.eszJ2B0a(tagsSummaryActivity, tagsSummaryActivity.getViewModel().getTagName()));
                return Unit.INSTANCE;
            }

            public static final Unit rtsRj(TagsSummaryActivity tagsSummaryActivity, String txnId) {
                Intrinsics.checkNotNullParameter(txnId, "txnId");
                tagsSummaryActivity.getViewModel().hLnhOuCL(txnId);
                return Unit.INSTANCE;
            }

            public static final Unit uTIfLNK0(TagsSummaryActivity tagsSummaryActivity) {
                tagsSummaryActivity.getViewModel().c8t6q();
                return Unit.INSTANCE;
            }

            public static final Unit uYRSwDm(TagsSummaryActivity tagsSummaryActivity) {
                tagsSummaryActivity.getViewModel().mam7B();
                return Unit.INSTANCE;
            }

            public static final Unit yxejkub(TagsSummaryActivity tagsSummaryActivity, int i10, PaymentHistoryTransactionItems txn) {
                Intrinsics.checkNotNullParameter(txn, "txn");
                tagsSummaryActivity.getViewModel().rJf1uA1G(i10, txn);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                qLLw0g((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:65:0x0213  */
            /* JADX WARN: Code duplicated, block: B:70:0x023c  */
            /* JADX WARN: Code duplicated, block: B:73:0x026d  */
            /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
            public final void qLLw0g(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                p020ah.N1vNRFSd n1vNRFSd;
                boolean zANB31q;
                final TagsSummaryActivity tagsSummaryActivity;
                Object objSgXstV;
                boolean zANB31q2;
                final TagsSummaryActivity tagsSummaryActivity2;
                Object objSgXstV2;
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(382121562, i10, -1, "net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity.onCreate.<anonymous>.<anonymous> (TagsSummaryActivity.kt:112)");
                }
                net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR mY3jR = (net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR) SvaBAkIt.aXYSYCVY(this.njNibPNp.getViewModel().getHideTransactionState(), null, sFMiYa, 0, 1).getValue();
                net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.LNd998w lNd998w = mY3jR instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.LNd998w ? (net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR.LNd998w) mY3jR : null;
                String strEszJ2B0a = lNd998w != null ? lNd998w.eszJ2B0a() : null;
                final FtzTzIH2 ftzTzIH2AXYSYCVY = HUx1xD.aXYSYCVY(sFMiYa, 0);
                String str = this.vo5p9AUA;
                p020ah.MY3jR mY3jR2 = (p020ah.MY3jR) SvaBAkIt.aXYSYCVY(this.njNibPNp.getViewModel().getMonthListState(), null, sFMiYa, 0, 1).getValue();
                p020ah.LNd998w lNd998w2 = (p020ah.LNd998w) SvaBAkIt.aXYSYCVY(this.njNibPNp.getViewModel().getTagSummaryState(), null, sFMiYa, 0, 1).getValue();
                p020ah.N1vNRFSd n1vNRFSd2 = (p020ah.N1vNRFSd) SvaBAkIt.aXYSYCVY(this.njNibPNp.getViewModel().getTransactionListState(), null, sFMiYa, 0, 1).getValue();
                sFMiYa.rJCQt16(1472080413);
                boolean zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity3 = this.njNibPNp;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function2() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TagsSummaryActivity.LNd998w.MY3jR.q1ORKN(tagsSummaryActivity3, ((Integer) obj).intValue(), (PaymentHistoryTransactionItems) obj2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function2 function2 = (Function2) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472085312);
                boolean zANB31q4 = sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity4 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.AfGFIA
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TagsSummaryActivity.LNd998w.MY3jR.jAM6dcNA(tagsSummaryActivity4);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                Function0 function0 = (Function0) objSgXstV4;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472091594);
                boolean zANB31q5 = sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity5 = this.njNibPNp;
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.RNKsLmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TagsSummaryActivity.LNd998w.MY3jR.rtsRj(tagsSummaryActivity5, (String) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV5);
                }
                Function1 function1 = (Function1) objSgXstV5;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472095930);
                boolean zANB31q6 = sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity6 = this.njNibPNp;
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.I1KGSb0S
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TagsSummaryActivity.LNd998w.MY3jR.oyaOvpOs(tagsSummaryActivity6, (PaymentHistoryTransactionItems) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV6);
                }
                Function1 function3 = (Function1) objSgXstV6;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472101035);
                boolean zMTWLV = sFMiYa.mTWLV(ftzTzIH2AXYSYCVY) | sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity7 = this.njNibPNp;
                Object objSgXstV7 = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function2() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.UjGBKKw
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TagsSummaryActivity.LNd998w.MY3jR.n84TFkA9(ftzTzIH2AXYSYCVY, tagsSummaryActivity7, (p202gi.LNd998w) obj, (PaymentHistoryTransactionItems) obj2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV7);
                }
                Function2 function4 = (Function2) objSgXstV7;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472114807);
                boolean zANB31q7 = sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity8 = this.njNibPNp;
                Object objSgXstV8 = sFMiYa.sgXstV();
                if (zANB31q7 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV8 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.QChIE25g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TagsSummaryActivity.LNd998w.MY3jR.uTIfLNK0(tagsSummaryActivity8);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV8);
                }
                Function0 function5 = (Function0) objSgXstV8;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472118171);
                boolean zANB31q8 = sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity9 = this.njNibPNp;
                Object objSgXstV9 = sFMiYa.sgXstV();
                if (zANB31q8 || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV9 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.UvR31Td
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TagsSummaryActivity.LNd998w.MY3jR.uYRSwDm(tagsSummaryActivity9);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV9);
                }
                Function0 function6 = (Function0) objSgXstV9;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472121252);
                boolean zANB31q9 = sFMiYa.aNB31q(this.njNibPNp);
                final TagsSummaryActivity tagsSummaryActivity10 = this.njNibPNp;
                Object objSgXstV10 = sFMiYa.sgXstV();
                if (!zANB31q9) {
                    n1vNRFSd = n1vNRFSd2;
                    if (objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    }
                    Function2 function7 = (Function2) objSgXstV10;
                    sFMiYa.uYRSwDm();
                    boolean zWbdsoq = this.njNibPNp.getViewModel().wbdsoq();
                    sFMiYa.rJCQt16(1472131823);
                    zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                    tagsSummaryActivity = this.njNibPNp;
                    objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.QLaNltKD
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TagsSummaryActivity.LNd998w.MY3jR.mTWLV(tagsSummaryActivity);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    Function0 function8 = (Function0) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(1472148525);
                    zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                    tagsSummaryActivity2 = this.njNibPNp;
                    objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.YcaGN
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TagsSummaryActivity.LNd998w.MY3jR.rJCQt16(tagsSummaryActivity2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    sFMiYa.uYRSwDm();
                    JmXmcSi.oyaOvpOs(str, mY3jR2, lNd998w2, n1vNRFSd, function2, function0, strEszJ2B0a, function1, function3, function4, function5, function6, function7, ftzTzIH2AXYSYCVY, zWbdsoq, function8, (Function0) objSgXstV2, sFMiYa, 0, 0, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                n1vNRFSd = n1vNRFSd2;
                objSgXstV10 = new Function2() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.O0DWnU
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TagsSummaryActivity.LNd998w.MY3jR.yxejkub(tagsSummaryActivity10, ((Integer) obj).intValue(), (PaymentHistoryTransactionItems) obj2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV10);
                Function2 function9 = (Function2) objSgXstV10;
                sFMiYa.uYRSwDm();
                boolean zWbdsoq2 = this.njNibPNp.getViewModel().wbdsoq();
                sFMiYa.rJCQt16(1472131823);
                zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                tagsSummaryActivity = this.njNibPNp;
                objSgXstV = sFMiYa.sgXstV();
                if (zANB31q) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.QLaNltKD
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TagsSummaryActivity.LNd998w.MY3jR.mTWLV(tagsSummaryActivity);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.QLaNltKD
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TagsSummaryActivity.LNd998w.MY3jR.mTWLV(tagsSummaryActivity);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function10 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1472148525);
                zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                tagsSummaryActivity2 = this.njNibPNp;
                objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.YcaGN
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TagsSummaryActivity.LNd998w.MY3jR.rJCQt16(tagsSummaryActivity2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.YcaGN
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TagsSummaryActivity.LNd998w.MY3jR.rJCQt16(tagsSummaryActivity2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                JmXmcSi.oyaOvpOs(str, mY3jR2, lNd998w2, n1vNRFSd, function2, function0, strEszJ2B0a, function1, function3, function4, function5, function6, function9, ftzTzIH2AXYSYCVY, zWbdsoq2, function10, (Function0) objSgXstV2, sFMiYa, 0, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public LNd998w(String str) {
            this.vo5p9AUA = str;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2019666466, i10, -1, "net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity.onCreate.<anonymous> (TagsSummaryActivity.kt:111)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(382121562, true, new MY3jR(TagsSummaryActivity.this, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ TagsSummaryActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TagsSummaryActivity tagsSummaryActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = tagsSummaryActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.Z$0 = ((Boolean) obj).booleanValue();
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.Z$0) {
                    net.one97.paytm.passbook.utility.JQAVH.rtsRj.pVONR3(this.this$0, null, null, false, true);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryActivity.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uXh7Miikf = TagsSummaryActivity.this.getViewModel().getTxnSSOTokenError();
                MY3jR mY3jR = new MY3jR(TagsSummaryActivity.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(cWlPQz9uXh7Miikf, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ TagsSummaryActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.tagsummary.presentation.views.TagsSummaryActivity$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1774MY3jR extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ TagsSummaryActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1774MY3jR(TagsSummaryActivity tagsSummaryActivity, Continuation<? super C1774MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = tagsSummaryActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1774MY3jR c1774MY3jR = new C1774MY3jR(this.this$0, continuation);
                    c1774MY3jR.L$0 = obj;
                    return c1774MY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst aAnYcst = (net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst) this.L$0;
                    if (aAnYcst instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.MY3jR) {
                        this.this$0.openEditTagSheet(((net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.MY3jR) aAnYcst).eszJ2B0a());
                    } else {
                        if (!(aAnYcst instanceof net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.C1770AAnYcst)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(((net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst.C1770AAnYcst) aAnYcst).eszJ2B0a(), this.this$0);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                    return ((C1774MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TagsSummaryActivity tagsSummaryActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = tagsSummaryActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2JJ7Fl83 = this.this$0.getViewModel().getSwipeActionEvents();
                    C1774MY3jR c1774MY3jR = new C1774MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(qq2TyU2JJ7Fl83, c1774MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryActivity.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TagsSummaryActivity tagsSummaryActivity = TagsSummaryActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(tagsSummaryActivity, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(tagsSummaryActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements com.paytm.eventflux.sdk.Lx1jI {
        @Override // com.paytm.eventflux.sdk.Lx1jI
        public String getSubscriberName() {
            return BgOcqi.eszJ2B0a.ivfTYNl().name();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TagsSummaryActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TagsSummaryActivity tagsSummaryActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = tagsSummaryActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) this.L$0;
                if (pair == null) {
                    return Unit.INSTANCE;
                }
                this.this$0.sendPulse((String) pair.getFirst(), (ArrayList) pair.getSecond());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Pair<String, ? extends ArrayList<String>> pair, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TagsSummaryActivity.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uMtvoSHYx = TagsSummaryActivity.this.getViewModel().getPulseEvents();
                MY3jR mY3jR = new MY3jR(TagsSummaryActivity.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(cWlPQz9uMtvoSHYx, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final Intent createIntentForTransactionDetails(PaymentHistoryTransactionItems transaction) {
        Intent intent = new Intent(this, (Class<?>) TransactionDetailsV2Activity.class);
        intent.addFlags(67108864);
        intent.putExtra(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.sMxPLer(this));
        TransactionDetailsV2Activity.INSTANCE.eszJ2B0a(transaction, intent, null, "uth_listing");
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissHideBottomSheet() {
        try {
            net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZ = this.hideBottomSheet;
            if (rkdvoZ != null) {
                rkdvoZ.dismiss();
            }
        } catch (Exception unused) {
        }
        this.hideBottomSheet = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TagsSummaryViewModel getViewModel() {
        return (TagsSummaryViewModel) this.viewModel.getValue();
    }

    private final void handleBackPress() {
        androidx.activity.AfGFIA.aXYSYCVY(getOnBackPressedDispatcher(), null, false, new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TagsSummaryActivity.handleBackPress$lambda$16(this.njNibPNp, (androidx.activity.ZKBAd) obj);
            }
        }, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleBackPress$lambda$16(TagsSummaryActivity tagsSummaryActivity, androidx.activity.ZKBAd addCallback) {
        ah.AAnYcst.MY3jR mY3jRIvfTYNl;
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        Object value = tagsSummaryActivity.getViewModel().getMonthListState().getValue();
        String str = null;
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        if (aAnYcst != null && (mY3jRIvfTYNl = aAnYcst.ivfTYNl()) != null) {
            str = mY3jRIvfTYNl.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jRIvfTYNl.osx7Pl0E();
        }
        Intent intent = new Intent();
        intent.putExtra("selectedMonth", str);
        intent.putExtra(EXTRA_TAG_UPDATED, tagsSummaryActivity.isTagUpdatedOnDetailPage);
        tagsSummaryActivity.setResult(-1, intent);
        tagsSummaryActivity.finish();
        return Unit.INSTANCE;
    }

    private final void handleTagResult(String txnId, Oh.MY3jR state) {
        if (state instanceof Oh.MY3jR.AAnYcst) {
            net.one97.paytm.passbook.utility.QChIE25g.njNibPNp.zDWsfFRp();
            getViewModel().cSLNcU(txnId);
        } else if (state instanceof Oh.MY3jR.C0144MY3jR) {
            Ph.LNd998w.uTIfLNK0(this, ((Oh.MY3jR.C0144MY3jR) state).eszJ2B0a(), new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.ZKBAd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
        }
    }

    private final void observeHideState() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
    }

    private final void observeSwipeActions() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openEditTagSheet(final PaymentHistoryTransactionItems transaction) {
        if (!net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(this)) {
            net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(this);
            return;
        }
        int iFDw2PHn = GTMLoader.eszJ2B0a.fDw2PHn();
        long jEszJ2B0a = BgOcqi.eszJ2B0a.eszJ2B0a();
        Long txnDate = transaction.getTxnDate();
        if (jEszJ2B0a - (txnDate != null ? txnDate.longValue() : -1L) > ((long) iFDw2PHn) * BonusExtensionDefaults.MILLIS_PER_DAY) {
            Ph.LNd998w.uTIfLNK0(this, new Oh.RFQ3AA8.MY3jR("", null, new TransactionGetTagResponse(0, getString(net.one97.paytm.passbook.Gyx10a.pb_edit_tag_days_limit_error), null, null, null, Boolean.FALSE, 28, null), 2, null), new Function0() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.AliKj1I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        TxnTagBottomSheetV3.Companion companion = TxnTagBottomSheetV3.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String txnId = transaction.getTxnId();
        String str = txnId == null ? "" : txnId;
        String streamSource = transaction.getStreamSource();
        String str2 = streamSource == null ? "" : streamSource;
        Long txnDate2 = transaction.getTxnDate();
        Long lValueOf = Long.valueOf(txnDate2 != null ? txnDate2.longValue() : 0L);
        p050bh.MY3jR mY3jR = p050bh.MY3jR.eszJ2B0a;
        companion.eszJ2B0a(supportFragmentManager, str, str2, lValueOf, (384 & 16) != 0 ? "" : null, (384 & 32) != 0 ? "Edit Tag" : mY3jR.qLLw0g(), (384 & 64) != 0 ? "" : mY3jR.eszJ2B0a(), (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null, (384 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : null, (384 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : false, (384 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : null, new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TagsSummaryActivity.openEditTagSheet$lambda$10(this.njNibPNp, transaction, (Oh.MY3jR) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openEditTagSheet$lambda$10(TagsSummaryActivity tagsSummaryActivity, PaymentHistoryTransactionItems paymentHistoryTransactionItems, Oh.MY3jR state) {
        Intrinsics.checkNotNullParameter(state, "state");
        tagsSummaryActivity.handleTagResult(paymentHistoryTransactionItems.getTxnId(), state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openTransactionDetailsPage(int index, PaymentHistoryTransactionItems transaction) {
        if (!net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(this)) {
            net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(this);
        } else {
            startActivity(createIntentForTransactionDetails(transaction));
            sendPulse(p050bh.MY3jR.eszJ2B0a.uTIfLNK0(), CollectionsKt.arrayListOf(String.valueOf(index), String.valueOf(transaction.getAmount())));
        }
    }

    private final void registerEvents() {
        if (this.eventFluxJob == null) {
            this.eventFluxJob = com.paytm.eventflux.sdk.N1vNRFSd.rtsRj(com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a, new W7Cnq5(), CollectionsKt.arrayListOf(EventType.PB_TAG_UPDATE), null, new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.LksRT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(TagsSummaryActivity.registerEvents$lambda$13(this.njNibPNp, (com.paytm.eventflux.sdk.MY3jR) obj));
                }
            }, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerEvents$lambda$13(TagsSummaryActivity tagsSummaryActivity, com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Objects.toString(it2);
        if (it2.eLbhX59K() == EventType.PB_TAG_UPDATE) {
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = it2.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.passbook.PassbookTagUpdate");
            if (((PassbookTagUpdate) gU39HcgEszJ2B0a).isTagUpdated()) {
                tagsSummaryActivity.isTagUpdated = true;
                tagsSummaryActivity.isTagUpdatedOnDetailPage = true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendHideConfirmedFailurePulse(String msg) {
        long jAdXMZ;
        PaymentHistoryTransactionItems paymentHistoryTransactionItems = this.pendingHideForErrorPulse;
        if (paymentHistoryTransactionItems != null) {
            Long txnDate = paymentHistoryTransactionItems.getTxnDate();
            if (txnDate != null) {
                jAdXMZ = net.one97.paytm.passbook.utility.JQAVH.rtsRj.adXMZ(txnDate.longValue());
            } else {
                jAdXMZ = 0;
            }
            sendPulse("hide_result", CollectionsKt.arrayListOf("failure", msg, String.valueOf(jAdXMZ), paymentHistoryTransactionItems.getTxnTag(), String.valueOf(paymentHistoryTransactionItems.getAmount())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendPulse(String action, ArrayList<String> labels) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, "uth_passbook", action, labels, null, p050bh.MY3jR.eszJ2B0a.eszJ2B0a(), (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendPulse$default(TagsSummaryActivity tagsSummaryActivity, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        tagsSummaryActivity.sendPulse(str, arrayList);
    }

    private final void showDialog(final ah.N1vNRFSd.MY3jR error) {
        String string;
        ECK8f eCK8f = this.mErrorAlertDialog;
        if (eCK8f != null) {
            eCK8f.dismiss();
        }
        this.mErrorAlertDialog = null;
        final boolean zZDWsfFRp = error != null ? error.zDWsfFRp() : false;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.GMtmhHQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagsSummaryActivity.showDialog$lambda$12(this.njNibPNp, zZDWsfFRp, error, view);
            }
        };
        String string2 = zZDWsfFRp ? getString(net.one97.paytm.passbook.Gyx10a.passbook_try_again_btn_txt) : getString(net.one97.paytm.passbook.Gyx10a.passbook_ok);
        Intrinsics.checkNotNull(string2);
        String string3 = getString(net.one97.paytm.passbook.Gyx10a.passbook_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (error == null || (string = error.aXYSYCVY()) == null) {
            string = getString(net.one97.paytm.passbook.Gyx10a.passbook_payment_history_list_default_failure_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        String str = string;
        net.one97.paytm.passbook.utility.JQAVH jqavh = net.one97.paytm.passbook.utility.JQAVH.rtsRj;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.mErrorAlertDialog = jqavh.quq9gmL(supportFragmentManager, string3, str, string2, null, true, onClickListener, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialog$lambda$12(TagsSummaryActivity tagsSummaryActivity, boolean z10, ah.N1vNRFSd.MY3jR mY3jR, View view) {
        Function0 function0ELbhX59K;
        ECK8f eCK8f = tagsSummaryActivity.mErrorAlertDialog;
        if (eCK8f != null) {
            eCK8f.dismiss();
        }
        if (!z10 || mY3jR == null || (function0ELbhX59K = mY3jR.eLbhX59K()) == null) {
            return;
        }
        function0ELbhX59K.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showHideConfirmationSheet(final PaymentHistoryTransactionItems transaction) {
        if (!net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(this)) {
            net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(this);
            this.pendingHideForErrorPulse = null;
            getViewModel().mVyDwN();
            return;
        }
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = new net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_title_hide_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_hiding_payment_msg);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.osx7Pl0E(string, string2);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TagsSummaryActivity.showHideConfirmationSheet$lambda$2$lambda$1(this.njNibPNp, transaction, (net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg) obj);
            }
        });
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZEszJ2B0a = mY3jR.eszJ2B0a();
        this.hideBottomSheet = rkdvoZEszJ2B0a;
        if (rkdvoZEszJ2B0a != null) {
            rkdvoZEszJ2B0a.setCancelable(false);
        }
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZ = this.hideBottomSheet;
        if (rkdvoZ != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            rkdvoZ.show(supportFragmentManager, "HideTxnBottomSheet");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showHideConfirmationSheet$lambda$2$lambda$1(TagsSummaryActivity tagsSummaryActivity, PaymentHistoryTransactionItems paymentHistoryTransactionItems, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(tagsSummaryActivity), null, null, tagsSummaryActivity.new GU39Hcg(paymentHistoryTransactionItems, null), 3, null);
        } else {
            if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            tagsSummaryActivity.sendPulse("hide_bottomsheet_action", CollectionsKt.arrayListOf("cancelled"));
            tagsSummaryActivity.pendingHideForErrorPulse = null;
            tagsSummaryActivity.getViewModel().mVyDwN();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showHideSessionAutoSheet(final PaymentHistoryTransactionItems transaction) {
        if (!net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(this)) {
            net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(this);
            this.pendingHideForErrorPulse = null;
            getViewModel().mVyDwN();
            return;
        }
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = new net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_hiding_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_hiding_payment_msg);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.osx7Pl0E(string, string2);
        mY3jR.dUI84(true);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TagsSummaryActivity.showHideSessionAutoSheet$lambda$4$lambda$3(this.njNibPNp, transaction, (net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg) obj);
            }
        });
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZEszJ2B0a = mY3jR.eszJ2B0a();
        this.hideBottomSheet = rkdvoZEszJ2B0a;
        if (rkdvoZEszJ2B0a != null) {
            rkdvoZEszJ2B0a.setCancelable(false);
        }
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZ = this.hideBottomSheet;
        if (rkdvoZ != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            rkdvoZ.show(supportFragmentManager, "HideTxnBottomSheet");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showHideSessionAutoSheet$lambda$4$lambda$3(TagsSummaryActivity tagsSummaryActivity, PaymentHistoryTransactionItems paymentHistoryTransactionItems, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(tagsSummaryActivity), null, null, tagsSummaryActivity.new HicDZW(paymentHistoryTransactionItems, null), 3, null);
        } else {
            if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            tagsSummaryActivity.pendingHideForErrorPulse = null;
            tagsSummaryActivity.getViewModel().mVyDwN();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showHideTxnErrorBottomSheet(String msg, final Function0<Unit> onDismissed) {
        final net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR = new net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR();
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_cannot_hide_this_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mY3jR.osx7Pl0E(string, msg);
        String string2 = getString(net.one97.paytm.passbook.Gyx10a.pb_got_it);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.ivfTYNl(string2);
        mY3jR.eLbhX59K(false);
        mY3jR.aXYSYCVY(new Function1() { // from class: net.one97.paytm.passbook.tagsummary.presentation.views.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TagsSummaryActivity.showHideTxnErrorBottomSheet$lambda$6$lambda$5(mY3jR, onDismissed, (net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg) obj);
            }
        });
        net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ rkdvoZEszJ2B0a = mY3jR.eszJ2B0a();
        if (rkdvoZEszJ2B0a != null) {
            rkdvoZEszJ2B0a.setCancelable(false);
        }
        if (rkdvoZEszJ2B0a != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            rkdvoZEszJ2B0a.show(supportFragmentManager, "HideTxnBottomSheet");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showHideTxnErrorBottomSheet$lambda$6$lambda$5(net.one97.paytm.passbook.hideunhidetxn.ui.RkdvoZ.MY3jR mY3jR, Function0 function0, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.MY3jR.eszJ2B0a)) {
            if (!Intrinsics.areEqual(action, net.one97.paytm.passbook.hideunhidetxn.ui.GU39Hcg.AAnYcst.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            mY3jR.zDWsfFRp();
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSuccessSnackBar() {
        B7egvu b7egvu = B7egvu.eszJ2B0a;
        String string = getString(net.one97.paytm.passbook.Gyx10a.pb_payment_hidden_successfully);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        b7egvu.osx7Pl0E(this, string, net.one97.paytm.passbook.SFMiYa.txn_success_inverse_themed, net.one97.paytm.passbook.utility.UvR31Td.dUI84(this, net.one97.paytm.passbook.Bv3FS.backgroundPositiveStrong), customStatusbarEnabled());
    }

    @Override // net.one97.paytm.passbook.base.BaseActivity
    public int getStatusBarColor() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(getViewModel().wbdsoq() ? net.one97.paytm.passbook.Bv3FS.surface4 : super.getStatusBarColor()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Integer numValueOf = Integer.valueOf(super.getStatusBarColor());
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = numValueOf;
        }
        return ((Number) objM429constructorimpl).intValue();
    }

    @Override // net.one97.paytm.passbook.tagsummary.presentation.views.Hilt_TagsSummaryActivity, net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        String stringExtra2 = intent != null ? intent.getStringExtra(EXTRA_TAG_NAME) : null;
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            finish();
            return;
        }
        TagsSummaryViewModel viewModel = getViewModel();
        Intent intent2 = getIntent();
        String stringExtra3 = intent2 != null ? intent2.getStringExtra("selectedMonth") : null;
        Intent intent3 = getIntent();
        long longExtra = intent3 != null ? intent3.getLongExtra("txnDate", -1L) : -1L;
        Intent intent4 = getIntent();
        if (intent4 == null || (stringExtra = intent4.getStringExtra("source")) == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        Intent intent5 = getIntent();
        viewModel.e6rmnLZn(stringExtra2, stringExtra3, longExtra, str, (intent5 == null || !intent5.getBooleanExtra(EXTRA_HAS_TAG_AMOUNT, false)) ? null : Double.valueOf(getIntent().getDoubleExtra(EXTRA_TAG_AMOUNT, 0.0d)));
        registerEvents();
        androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-2019666466, true, new LNd998w(stringExtra2)), 1, null);
        observeHideState();
        observeSwipeActions();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new N1vNRFSd(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
        handleBackPress();
    }

    @Override // net.one97.paytm.passbook.tagsummary.presentation.views.Hilt_TagsSummaryActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        IDClkQ0 iDClkQ0 = this.eventFluxJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        int iAXYSYCVY = Ng.MY3jR.eszJ2B0a.aXYSYCVY();
        boolean z10 = iAXYSYCVY != this.lastBudgetRevision;
        this.lastBudgetRevision = iAXYSYCVY;
        if (this.isTagUpdated) {
            getViewModel().l7N8t();
        } else if (z10) {
            getViewModel().pOWyalWZ();
        }
        this.isTagUpdated = false;
    }
}
