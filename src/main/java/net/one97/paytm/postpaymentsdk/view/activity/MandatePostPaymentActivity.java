package net.one97.paytm.postpaymentsdk.view.activity;

import Yk.MandateBridgePayload;
import Zk.Bv3FS;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ZKBAd;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.YcaGN;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.mandate.IMandatePostPaymentHost;
import net.one97.paytm.postpaymentsdk.mandate.MandatePpsSessionManager;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentPrefetchSource;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.StatusBarBaseActivity;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.paytm.utils.XaeRKn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0014¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0004H\u0017¢\u0006\u0004\b*\u0010\u0003R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/activity/MandatePostPaymentActivity;", "Lnet/one97/paytm/postpaymentsdk/util/StatusBarBaseActivity;", "<init>", "()V", "", "dUMDR3", "tsE7SX", "", "rawJson", "", "loadFragment", "vzUOf", "(Ljava/lang/String;Z)V", "pJRO5", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "model", "gWHlGdCk", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "xDFeab8G", "pLwVUFgf", "iKLSkMU1", "qfNLGfG", "lMYBjm1Z", "text", "jjhZYMmG", "(Ljava/lang/String;)V", "copiedText", "t6vEnjR", "(Ljava/lang/String;)Ljava/lang/String;", "kbvYIwF", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "onDestroy", "onBackPressed", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "gmzPK", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "zYD7SXW6", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "currentModel", "Lnet/one97/paytm/postpaymentsdk/mandate/AAnYcst;", "xINpNt2d", "Lnet/one97/paytm/postpaymentsdk/mandate/AAnYcst;", "sessionContext", "LXk/MY3jR;", "fdmP9GD", "LXk/MY3jR;", "clickHandler", "vskcqLTQ", "Z", "isHandlingUserBack", "pz7TsV", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandatePostPaymentActivity extends StatusBarBaseActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Xk.MY3jR clickHandler;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isHandlingUserBack;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public net.one97.paytm.postpaymentsdk.mandate.AAnYcst sessionContext;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel currentModel;
    public static final int dNE3s = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
            int label;
            final /* synthetic */ MandatePostPaymentActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1903MY3jR implements JQAVH {
                public final /* synthetic */ MandatePostPaymentActivity njNibPNp;

                public C1903MY3jR(MandatePostPaymentActivity mandatePostPaymentActivity) {
                    this.njNibPNp = mandatePostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Zk.JQAVH jqavh, Continuation continuation) {
                    if (jqavh instanceof Zk.JQAVH.MY3jR) {
                        Zk.JQAVH.MY3jR mY3jR = (Zk.JQAVH.MY3jR) jqavh;
                        this.njNibPNp.currentModel = mY3jR.eszJ2B0a();
                        MandatePostPaymentActivity mandatePostPaymentActivity = this.njNibPNp;
                        net.one97.paytm.postpaymentsdk.mandate.AAnYcst sessionContext$PaytmPps_release = MandatePpsSessionManager.INSTANCE.getSessionContext$PaytmPps_release();
                        if (sessionContext$PaytmPps_release == null) {
                            sessionContext$PaytmPps_release = this.njNibPNp.sessionContext;
                        }
                        mandatePostPaymentActivity.sessionContext = sessionContext$PaytmPps_release;
                        this.njNibPNp.gWHlGdCk(mY3jR.eszJ2B0a());
                        this.njNibPNp.xDFeab8G(mY3jR.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, MandatePostPaymentActivity mandatePostPaymentActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$viewModel = postPaymentEventSharedViewModel;
                this.this$0 = mandatePostPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$viewModel, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u postTxnUIData = this.$viewModel.getPostTxnUIData();
                    C1903MY3jR c1903MY3jR = new C1903MY3jR(this.this$0);
                    this.label = 1;
                    if (postTxnUIData.collect(c1903MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$viewModel = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePostPaymentActivity.this.new AAnYcst(this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePostPaymentActivity mandatePostPaymentActivity = MandatePostPaymentActivity.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$viewModel, mandatePostPaymentActivity, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(mandatePostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1904MY3jR implements JQAVH {
                public final /* synthetic */ PostPaymentEventSharedViewModel njNibPNp;

                public C1904MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel) {
                    this.njNibPNp = postPaymentEventSharedViewModel;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Bv3FS bv3FS, Continuation continuation) {
                    if (bv3FS instanceof Bv3FS.RFQ3AA8) {
                        this.njNibPNp.updatePollingTimerStatus(Bv3FS.AAnYcst.eszJ2B0a);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$viewModel = postPaymentEventSharedViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$viewModel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u timerAndProgressBarFlow = this.$viewModel.getTimerAndProgressBarFlow();
                    C1904MY3jR c1904MY3jR = new C1904MY3jR(this.$viewModel);
                    this.label = 1;
                    if (timerAndProgressBarFlow.collect(c1904MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$viewModel = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePostPaymentActivity.this.new GU39Hcg(this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePostPaymentActivity mandatePostPaymentActivity = MandatePostPaymentActivity.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$viewModel, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(mandatePostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ZKBAd {
        public HicDZW() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            MandatePostPaymentActivity.this.iKLSkMU1();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
            int label;
            final /* synthetic */ MandatePostPaymentActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1905MY3jR implements JQAVH {
                public final /* synthetic */ MandatePostPaymentActivity njNibPNp;

                public C1905MY3jR(MandatePostPaymentActivity mandatePostPaymentActivity) {
                    this.njNibPNp = mandatePostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    if (z10) {
                        this.njNibPNp.iKLSkMU1();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, MandatePostPaymentActivity mandatePostPaymentActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$viewModel = postPaymentEventSharedViewModel;
                this.this$0 = mandatePostPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$viewModel, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J backIconClicked = this.$viewModel.getBackIconClicked();
                    C1905MY3jR c1905MY3jR = new C1905MY3jR(this.this$0);
                    this.label = 1;
                    if (backIconClicked.collect(c1905MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$viewModel = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePostPaymentActivity.this.new LNd998w(this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePostPaymentActivity mandatePostPaymentActivity = MandatePostPaymentActivity.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$viewModel, mandatePostPaymentActivity, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(mandatePostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
            int label;
            final /* synthetic */ MandatePostPaymentActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1906MY3jR implements JQAVH {
                public final /* synthetic */ MandatePostPaymentActivity njNibPNp;

                public C1906MY3jR(MandatePostPaymentActivity mandatePostPaymentActivity) {
                    this.njNibPNp = mandatePostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    if (z10) {
                        this.njNibPNp.qfNLGfG();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, MandatePostPaymentActivity mandatePostPaymentActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$viewModel = postPaymentEventSharedViewModel;
                this.this$0 = mandatePostPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$viewModel, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u doneIconClicked = this.$viewModel.getDoneIconClicked();
                    C1906MY3jR c1906MY3jR = new C1906MY3jR(this.this$0);
                    this.label = 1;
                    if (doneIconClicked.collect(c1906MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$viewModel = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePostPaymentActivity.this.new N1vNRFSd(this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePostPaymentActivity mandatePostPaymentActivity = MandatePostPaymentActivity.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$viewModel, mandatePostPaymentActivity, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(mandatePostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
            int label;
            final /* synthetic */ MandatePostPaymentActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1907MY3jR implements JQAVH {
                public final /* synthetic */ MandatePostPaymentActivity njNibPNp;

                public C1907MY3jR(MandatePostPaymentActivity mandatePostPaymentActivity) {
                    this.njNibPNp = mandatePostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(CTA cta, Continuation continuation) {
                    Xk.MY3jR mY3jR = this.njNibPNp.clickHandler;
                    if (mY3jR != null) {
                        mY3jR.zDWsfFRp(cta);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, MandatePostPaymentActivity mandatePostPaymentActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$viewModel = postPaymentEventSharedViewModel;
                this.this$0 = mandatePostPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$viewModel, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J ctaClicked = this.$viewModel.getCtaClicked();
                    C1907MY3jR c1907MY3jR = new C1907MY3jR(this.this$0);
                    this.label = 1;
                    if (ctaClicked.collect(c1907MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$viewModel = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePostPaymentActivity.this.new RFQ3AA8(this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePostPaymentActivity mandatePostPaymentActivity = MandatePostPaymentActivity.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$viewModel, mandatePostPaymentActivity, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(mandatePostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
            int label;
            final /* synthetic */ MandatePostPaymentActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1908MY3jR implements JQAVH {
                public final /* synthetic */ MandatePostPaymentActivity njNibPNp;

                public C1908MY3jR(MandatePostPaymentActivity mandatePostPaymentActivity) {
                    this.njNibPNp = mandatePostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(String str, Continuation continuation) {
                    this.njNibPNp.jjhZYMmG(str);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, MandatePostPaymentActivity mandatePostPaymentActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$viewModel = postPaymentEventSharedViewModel;
                this.this$0 = mandatePostPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$viewModel, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J copiedText = this.$viewModel.getCopiedText();
                    C1908MY3jR c1908MY3jR = new C1908MY3jR(this.this$0);
                    this.label = 1;
                    if (copiedText.collect(c1908MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$viewModel = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePostPaymentActivity.this.new W7Cnq5(this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePostPaymentActivity mandatePostPaymentActivity = MandatePostPaymentActivity.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$viewModel, mandatePostPaymentActivity, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(mandatePostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentEventSharedViewModel $viewModel;
            int label;
            final /* synthetic */ MandatePostPaymentActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1909MY3jR implements JQAVH {
                public final /* synthetic */ MandatePostPaymentActivity njNibPNp;

                public C1909MY3jR(MandatePostPaymentActivity mandatePostPaymentActivity) {
                    this.njNibPNp = mandatePostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    if (z10) {
                        this.njNibPNp.lMYBjm1Z();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, MandatePostPaymentActivity mandatePostPaymentActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$viewModel = postPaymentEventSharedViewModel;
                this.this$0 = mandatePostPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$viewModel, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J helpIconClicked = this.$viewModel.getHelpIconClicked();
                    C1909MY3jR c1909MY3jR = new C1909MY3jR(this.this$0);
                    this.label = 1;
                    if (helpIconClicked.collect(c1909MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$viewModel = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePostPaymentActivity.this.new XbU7b(this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePostPaymentActivity mandatePostPaymentActivity = MandatePostPaymentActivity.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.$viewModel, mandatePostPaymentActivity, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(mandatePostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final PostPaymentTransactionUIDataModel rIHX3(MandatePostPaymentActivity mandatePostPaymentActivity) {
        return mandatePostPaymentActivity.currentModel;
    }

    public static final HTDmd rNBr2J6(View view, HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int i10 = insets.osx7Pl0E(HTDmd.VI3TfJlk.dUI84()).aXYSYCVY;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = i10;
            view.setLayoutParams(marginLayoutParams);
        }
        return insets;
    }

    public static final Unit rVVCuD(MandatePostPaymentActivity mandatePostPaymentActivity) {
        mandatePostPaymentActivity.qfNLGfG();
        return Unit.INSTANCE;
    }

    public static final net.one97.paytm.postpaymentsdk.mandate.AAnYcst utI2b6(MandatePostPaymentActivity mandatePostPaymentActivity) {
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst = mandatePostPaymentActivity.sessionContext;
        return aAnYcst == null ? MandatePpsSessionManager.INSTANCE.getSessionContext$PaytmPps_release() : aAnYcst;
    }

    public final void dUMDR3() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel == null) {
            return;
        }
        this.clickHandler = new Xk.MY3jR(this, new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.activity.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MandatePostPaymentActivity.utI2b6(this.njNibPNp);
            }
        }, new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.activity.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MandatePostPaymentActivity.rIHX3(this.njNibPNp);
            }
        }, postPaymentEventSharedViewModel, new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.activity.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MandatePostPaymentActivity.rVVCuD(this.njNibPNp);
            }
        });
    }

    public final void gWHlGdCk(PostPaymentTransactionUIDataModel model) {
        net.one97.paytm.postpaymentsdk.mandate.MY3jR mY3jR = net.one97.paytm.postpaymentsdk.mandate.MY3jR.eszJ2B0a;
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst sessionContext$PaytmPps_release = this.sessionContext;
        if (sessionContext$PaytmPps_release == null) {
            sessionContext$PaytmPps_release = MandatePpsSessionManager.INSTANCE.getSessionContext$PaytmPps_release();
        }
        mY3jR.eszJ2B0a(this, model, sessionContext$PaytmPps_release);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final void iKLSkMU1() {
        if (this.isHandlingUserBack) {
            return;
        }
        this.isHandlingUserBack = true;
        Xk.MY3jR mY3jR = this.clickHandler;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        if (MandatePpsSessionManager.INSTANCE.notifyBackPressed$PaytmPps_release()) {
            finish();
        } else {
            qfNLGfG();
            this.isHandlingUserBack = false;
        }
    }

    public final void jjhZYMmG(String text) {
        if (StringsKt.isBlank(text)) {
            return;
        }
        Object systemService = getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            return;
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText("pps_reference", text));
        p236hl.MY3jR.mTWLV(p236hl.MY3jR.eszJ2B0a, this, t6vEnjR(text), 0, 2, null);
    }

    @Override // net.one97.paytm.postpaymentsdk.util.StatusBarBaseActivity
    public void kbvYIwF() {
        if (Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0()) {
            setTheme(Sk.HicDZW.Theme_PpsSample);
        } else {
            setTheme(Sk.HicDZW.Theme_PpsSample_Light);
        }
    }

    public final void lMYBjm1Z() {
        IPostPaymentListener ppsListener;
        IPostPaymentListener ppsListener2 = PostPaymentAppCommunicator.getPpsListener();
        String stringFromGTM = ppsListener2 != null ? ppsListener2.getStringFromGTM("post_payment_help_deep_link_tpap", "paytmmp://help") : null;
        if (stringFromGTM == null) {
            stringFromGTM = "";
        }
        if (StringsKt.isBlank(stringFromGTM) || (ppsListener = PostPaymentAppCommunicator.getPpsListener()) == null) {
            return;
        }
        ppsListener.checkDeepLinking(this, stringFromGTM);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        iKLSkMU1();
    }

    @Override // net.one97.paytm.postpaymentsdk.util.StatusBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModelOyaOvpOs;
        super.onCreate(savedInstanceState);
        setContentView(Sk.XbU7b.activity_mandate_post_payment);
        tsE7SX();
        this.eventViewModel = (PostPaymentEventSharedViewModel) new KpPYc30(this).eszJ2B0a(PostPaymentEventSharedViewModel.class);
        dUMDR3();
        pLwVUFgf();
        Intent intent = getIntent();
        TransactionStatus txnStatus = null;
        String stringExtra = intent != null ? intent.getStringExtra(MandatePpsSessionManager.EXTRA_PAYLOAD_JSON) : null;
        MandateBridgePayload mandateBridgePayloadOZ7qYn = Xk.W7Cnq5.eszJ2B0a.oZ7qYn(stringExtra);
        if (mandateBridgePayloadOZ7qYn != null && (postPaymentTransactionUIDataModelOyaOvpOs = Xk.N1vNRFSd.eszJ2B0a.oyaOvpOs(mandateBridgePayloadOZ7qYn, this)) != null) {
            txnStatus = postPaymentTransactionUIDataModelOyaOvpOs.getTxnStatus();
        }
        if (txnStatus != TransactionStatus.FAILURE) {
            net.one97.paytm.postpaymentsdk.viewmodel.RFQ3AA8.njNibPNp.n84TFkA9(PostPaymentPrefetchSource.POST_MPIN, PPSTxnChannel.P2M, Wk.MY3jR.eszJ2B0a.sMxPLer());
        }
        if (savedInstanceState == null) {
            vzUOf(stringExtra, true);
        } else {
            this.sessionContext = MandatePpsSessionManager.INSTANCE.getSessionContext$PaytmPps_release();
            pJRO5();
        }
        getOnBackPressedDispatcher().rjljd6i(this, new HicDZW());
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            MandatePpsSessionManager.INSTANCE.unregisterSession$PaytmPps_release(postPaymentEventSharedViewModel);
        }
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        vzUOf(intent.getStringExtra(MandatePpsSessionManager.EXTRA_PAYLOAD_JSON), false);
    }

    public final void pJRO5() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel == null) {
            return;
        }
        MandatePpsSessionManager mandatePpsSessionManager = MandatePpsSessionManager.INSTANCE;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.currentModel;
        mandatePpsSessionManager.registerSession$PaytmPps_release(postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnId() : null, postPaymentEventSharedViewModel);
    }

    public final void pLwVUFgf() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel == null) {
            return;
        }
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(postPaymentEventSharedViewModel, null), 3, null);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(postPaymentEventSharedViewModel, null), 3, null);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(postPaymentEventSharedViewModel, null), 3, null);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new N1vNRFSd(postPaymentEventSharedViewModel, null), 3, null);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(postPaymentEventSharedViewModel, null), 3, null);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new W7Cnq5(postPaymentEventSharedViewModel, null), 3, null);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new GU39Hcg(postPaymentEventSharedViewModel, null), 3, null);
    }

    public final void qfNLGfG() {
        IMandatePostPaymentHost mandateHost;
        Xk.MY3jR mY3jR = this.clickHandler;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        Xk.RFQ3AA8 rfq3aa8 = Xk.RFQ3AA8.eszJ2B0a;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.currentModel;
        MandatePpsSessionManager mandatePpsSessionManager = MandatePpsSessionManager.INSTANCE;
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst sessionContext$PaytmPps_release = mandatePpsSessionManager.getSessionContext$PaytmPps_release();
        if (sessionContext$PaytmPps_release == null) {
            sessionContext$PaytmPps_release = this.sessionContext;
        }
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst = sessionContext$PaytmPps_release;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        rfq3aa8.oZ7qYn(this, postPaymentTransactionUIDataModel, aAnYcst, postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getTxnStartTime() : 0L);
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst sessionContext$PaytmPps_release2 = this.sessionContext;
        if (sessionContext$PaytmPps_release2 == null) {
            sessionContext$PaytmPps_release2 = mandatePpsSessionManager.getSessionContext$PaytmPps_release();
        }
        if (sessionContext$PaytmPps_release2 != null && sessionContext$PaytmPps_release2.zPJpxWz() && (mandateHost = PostPaymentAppCommunicator.getMandateHost()) != null) {
            mandateHost.notifyLiteAutoPayResult(false, "PENDING", null, SDKConstants.MPIN_BACK_PRESS_MESSAGE);
        }
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        String stringFromGTM = ppsListener != null ? ppsListener.getStringFromGTM("post_payment_mandate_back_cta_url_tpap", "paytmmp://homepage_primary") : null;
        if (stringFromGTM == null) {
            stringFromGTM = "";
        }
        if (StringsKt.isBlank(stringFromGTM)) {
            finish();
            return;
        }
        IPostPaymentListener ppsListener2 = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener2 != null) {
            ppsListener2.checkDeepLinking(this, stringFromGTM);
        }
    }

    public final String t6vEnjR(String copiedText) {
        ArrayList<TxnMeta> txnMeta;
        TxnMeta txnMeta2;
        TxnReferenceInfo txnReferenceInfo;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.currentModel;
        String umnNo = (postPaymentTransactionUIDataModel == null || (txnMeta = postPaymentTransactionUIDataModel.getTxnMeta()) == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta)) == null || (txnReferenceInfo = txnMeta2.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo.getUmnNo();
        String txnId = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnId() : null;
        if (txnId != null && !StringsKt.isBlank(txnId)) {
            if (StringsKt.equals(copiedText, postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnId() : null, false)) {
                String string = getString(Sk.GU39Hcg.pps_txn_id_copy_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        }
        if (umnNo == null || StringsKt.isBlank(umnNo) || !StringsKt.equals(copiedText, umnNo, false)) {
            String string2 = getString(Sk.GU39Hcg.pps_ref_id_copy_msg);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = getString(Sk.GU39Hcg.pps_umn_id_copy_msg);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final void tsE7SX() {
        View viewFindViewById;
        if (findViewById(getStatusBarId()) == null && (viewFindViewById = findViewById(Sk.N1vNRFSd.mandate_post_payment_container)) != null) {
            B7egvu.oG3PNj(viewFindViewById, new RNKsLmd() { // from class: net.one97.paytm.postpaymentsdk.view.activity.LNd998w
                @Override // androidx.core.view.RNKsLmd
                public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                    return MandatePostPaymentActivity.rNBr2J6(view, hTDmd);
                }
            });
            B7egvu.e13FQ6(viewFindViewById);
        }
    }

    public final void vzUOf(String rawJson, boolean loadFragment) {
        MandateBridgePayload mandateBridgePayloadOZ7qYn = Xk.W7Cnq5.eszJ2B0a.oZ7qYn(rawJson);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModelOyaOvpOs = mandateBridgePayloadOZ7qYn != null ? Xk.N1vNRFSd.eszJ2B0a.oyaOvpOs(mandateBridgePayloadOZ7qYn, this) : null;
        if (postPaymentTransactionUIDataModelOyaOvpOs == null) {
            finish();
            return;
        }
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst.MY3jR mY3jR = net.one97.paytm.postpaymentsdk.mandate.AAnYcst.qLLw0g;
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst sessionContext$PaytmPps_release = this.sessionContext;
        if (sessionContext$PaytmPps_release == null) {
            sessionContext$PaytmPps_release = MandatePpsSessionManager.INSTANCE.getSessionContext$PaytmPps_release();
        }
        this.sessionContext = mY3jR.eLbhX59K(sessionContext$PaytmPps_release, mY3jR.aXYSYCVY(rawJson, mandateBridgePayloadOZ7qYn));
        this.currentModel = postPaymentTransactionUIDataModelOyaOvpOs;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null && postPaymentEventSharedViewModel.getTxnStartTime() <= 0) {
            postPaymentEventSharedViewModel.updateTxnStartTime(System.currentTimeMillis());
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.updateUiData(postPaymentTransactionUIDataModelOyaOvpOs);
        }
        MandatePpsSessionManager.INSTANCE.updateLastStatus$PaytmPps_release(postPaymentTransactionUIDataModelOyaOvpOs.getTxnStatus());
        pJRO5();
        gWHlGdCk(postPaymentTransactionUIDataModelOyaOvpOs);
        xDFeab8G(postPaymentTransactionUIDataModelOyaOvpOs);
        if (loadFragment) {
            O5Z56VT6.eszJ2B0a.loadPostTxnFragmentWithArguments(this, Sk.N1vNRFSd.mandate_post_payment_container, PostPaymentConstants.PPS_FRAGMENT_TAG, getSupportFragmentManager(), postPaymentTransactionUIDataModelOyaOvpOs);
        }
    }

    public final void xDFeab8G(PostPaymentTransactionUIDataModel model) {
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst sessionContext$PaytmPps_release = MandatePpsSessionManager.INSTANCE.getSessionContext$PaytmPps_release();
        if (sessionContext$PaytmPps_release == null) {
            sessionContext$PaytmPps_release = this.sessionContext;
        }
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst = sessionContext$PaytmPps_release;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        long txnStartTime = postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getTxnStartTime() : 0L;
        Xk.RFQ3AA8 rfq3aa8 = Xk.RFQ3AA8.eszJ2B0a;
        rfq3aa8.rjljd6i(this, model, aAnYcst);
        rfq3aa8.qLLw0g(this, model, aAnYcst, txnStartTime);
    }
}
