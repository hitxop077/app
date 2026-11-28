package net.one97.paytm.upi.transaction.mandate.utils;

import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ROakya;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import com.google.gson.Gson;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.paytm.upi.transaction.mandate.update.UpdateMandateViewModel;
import net.one97.paytm.upi.transaction.mandate.view.MandatePostTransactionActivity;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public static MandateConfirmationViewModel aXYSYCVY;
    public static UpdateMandateViewModel eLbhX59K;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Hj.Lx1jI.values().length];
            try {
                iArr[Hj.Lx1jI.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ MandateConfirmationViewModel $_mandateViewModel;
        final /* synthetic */ RkdvoZ $_owner;
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Bo.AAnYcst $mandateConfirmationUiModel;
        final /* synthetic */ MY3jR $upiPaymentCallBack;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ MandateConfirmationViewModel $_mandateViewModel;
            final /* synthetic */ RkdvoZ $_owner;
            final /* synthetic */ Activity $activity;
            final /* synthetic */ Bo.AAnYcst $mandateConfirmationUiModel;
            final /* synthetic */ MY3jR $upiPaymentCallBack;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C2067MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[Bv3FS.values().length];
                    try {
                        iArr[Bv3FS.ERROR.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Bv3FS.SUCCESS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(MandateConfirmationViewModel mandateConfirmationViewModel, Activity activity, Bo.AAnYcst aAnYcst, RkdvoZ rkdvoZ, MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$_mandateViewModel = mandateConfirmationViewModel;
                this.$activity = activity;
                this.$mandateConfirmationUiModel = aAnYcst;
                this.$_owner = rkdvoZ;
                this.$upiPaymentCallBack = mY3jR;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(MandateConfirmationViewModel mandateConfirmationViewModel, RkdvoZ rkdvoZ, MY3jR mY3jR, Bo.AAnYcst aAnYcst, GMtmhHQ gMtmhHQ) {
                if (gMtmhHQ instanceof GMtmhHQ.MY3jR) {
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                    rfq3aa8.mTWLV("_mandateViewModel.bankAccountList - ERROR");
                    rfq3aa8.jAM6dcNA(mandateConfirmationViewModel, rkdvoZ);
                    mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((GMtmhHQ.MY3jR) gMtmhHQ).eLbhX59K());
                    rfq3aa8.mTWLV("UpiPluginSdkInteractor.getUpiProfile - fail()");
                } else if (gMtmhHQ instanceof GMtmhHQ.AAnYcst) {
                    mandateConfirmationViewModel.jG8vLKI(aAnYcst, (UpiSinglePspBankAccount) ((GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K(), RFQ3AA8.eszJ2B0a.qLLw0g(aAnYcst));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$3(MandateConfirmationViewModel mandateConfirmationViewModel, RkdvoZ rkdvoZ, Activity activity, MY3jR mY3jR, GU39Hcg gU39Hcg) {
                if (gU39Hcg != null) {
                    int i10 = C2067MY3jR.eszJ2B0a[gU39Hcg.eLbhX59K().ordinal()];
                    if (i10 == 1) {
                        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                        rfq3aa8.mTWLV("_mandateViewModel.authorizeMandateLiveData - ERROR");
                        rfq3aa8.rtsRj(mandateConfirmationViewModel, rkdvoZ);
                        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                        n1vNRFSd.setAlertMessage(activity.getString(Gyx10a.something_went_wrong));
                        net.one97.paytm.pluginupi.common.network.N1vNRFSd authorizeError = mandateConfirmationViewModel.getAuthorizeError();
                        if (authorizeError != null) {
                            n1vNRFSd = authorizeError;
                        }
                        mY3jR.eszJ2B0a(n1vNRFSd);
                    } else if (i10 == 2) {
                        RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                        rfq3aa9.mTWLV("_mandateViewModel.authorizeMandateLiveData - SUCCESS");
                        rfq3aa9.rtsRj(mandateConfirmationViewModel, rkdvoZ);
                        mY3jR.aXYSYCVY(gU39Hcg);
                        Object objEszJ2B0a = gU39Hcg.eszJ2B0a();
                        Intrinsics.checkNotNull(objEszJ2B0a);
                        MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) objEszJ2B0a;
                        Intent intent = activity.getIntent();
                        if (intent != null) {
                            intent.addFlags(33554432);
                        }
                        MandatePostTransactionActivity.INSTANCE.eszJ2B0a(activity, mandateDefaultResponseModelPlugin, mandateConfirmationViewModel.cS1hSU(), mandateConfirmationViewModel.mbqfW());
                        activity.finish();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$_mandateViewModel, this.$activity, this.$mandateConfirmationUiModel, this.$_owner, this.$upiPaymentCallBack, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$_mandateViewModel.sgsBv(true);
                RFQ3AA8.eszJ2B0a.mTWLV("_mandateViewModel.getBankList");
                net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                Activity activity = this.$activity;
                String accRefId = this.$mandateConfirmationUiModel.getAccRefId();
                Intrinsics.checkNotNull(accRefId);
                final MandateConfirmationViewModel mandateConfirmationViewModel = this.$_mandateViewModel;
                final RkdvoZ rkdvoZ = this.$_owner;
                final MY3jR mY3jR = this.$upiPaymentCallBack;
                final Bo.AAnYcst aAnYcst = this.$mandateConfirmationUiModel;
                gU39Hcg.yxejkub(activity, accRefId, null, new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.utils.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RFQ3AA8.LNd998w.MY3jR.invokeSuspend$lambda$0(mandateConfirmationViewModel, rkdvoZ, mY3jR, aAnYcst, (GMtmhHQ) obj2);
                    }
                });
                ZKBAd zKBAdXaBTL6e = this.$_mandateViewModel.xaBTL6e();
                final RkdvoZ rkdvoZ2 = this.$_owner;
                final MandateConfirmationViewModel mandateConfirmationViewModel2 = this.$_mandateViewModel;
                final Activity activity2 = this.$activity;
                final MY3jR mY3jR2 = this.$upiPaymentCallBack;
                zKBAdXaBTL6e.observe(rkdvoZ2, new C2069RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.utils.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RFQ3AA8.LNd998w.MY3jR.invokeSuspend$lambda$3(mandateConfirmationViewModel2, rkdvoZ2, activity2, mY3jR2, (GU39Hcg) obj2);
                    }
                }));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(MandateConfirmationViewModel mandateConfirmationViewModel, Activity activity, Bo.AAnYcst aAnYcst, RkdvoZ rkdvoZ, MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$_mandateViewModel = mandateConfirmationViewModel;
            this.$activity = activity;
            this.$mandateConfirmationUiModel = aAnYcst;
            this.$_owner = rkdvoZ;
            this.$upiPaymentCallBack = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$_mandateViewModel, this.$activity, this.$mandateConfirmationUiModel, this.$_owner, this.$upiPaymentCallBack, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                MY3jR mY3jR = new MY3jR(this.$_mandateViewModel, this.$activity, this.$mandateConfirmationUiModel, this.$_owner, this.$upiPaymentCallBack, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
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
    public interface MY3jR {
        void aXYSYCVY(GU39Hcg gU39Hcg);

        void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ RkdvoZ $_owner;
        final /* synthetic */ UpdateMandateViewModel $_updateViewModel;
        final /* synthetic */ Activity $activity;
        final /* synthetic */ MandateItem $mandateItem;
        final /* synthetic */ Hj.Lx1jI $transactionType;
        final /* synthetic */ MY3jR $upiPaymentCallBack;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ RkdvoZ $_owner;
            final /* synthetic */ UpdateMandateViewModel $_updateViewModel;
            final /* synthetic */ Activity $activity;
            final /* synthetic */ MandateItem $mandateItem;
            final /* synthetic */ Hj.Lx1jI $transactionType;
            final /* synthetic */ MY3jR $upiPaymentCallBack;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C2068MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[Bv3FS.values().length];
                    try {
                        iArr[Bv3FS.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Bv3FS.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Hj.Lx1jI lx1jI, Activity activity, MandateItem mandateItem, RkdvoZ rkdvoZ, UpdateMandateViewModel updateMandateViewModel, MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$transactionType = lx1jI;
                this.$activity = activity;
                this.$mandateItem = mandateItem;
                this.$_owner = rkdvoZ;
                this.$_updateViewModel = updateMandateViewModel;
                this.$upiPaymentCallBack = mY3jR;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(UpdateMandateViewModel updateMandateViewModel, RkdvoZ rkdvoZ, MY3jR mY3jR, Activity activity, GU39Hcg gU39Hcg) {
                Bv3FS bv3FSELbhX59K = gU39Hcg != null ? gU39Hcg.eLbhX59K() : null;
                int i10 = bv3FSELbhX59K == null ? -1 : C2068MY3jR.eszJ2B0a[bv3FSELbhX59K.ordinal()];
                if (i10 == 1) {
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                    rfq3aa8.mTWLV("updateMandateViewModel.updateLiveData) - observe - SUCCESS");
                    rfq3aa8.oyaOvpOs(updateMandateViewModel, rkdvoZ);
                    if (gU39Hcg != null) {
                        mY3jR.aXYSYCVY(gU39Hcg);
                    }
                    Object objEszJ2B0a = gU39Hcg.eszJ2B0a();
                    Intrinsics.checkNotNull(objEszJ2B0a);
                    rfq3aa8.yxejkub(activity, (MandateDefaultResponseModelPlugin) objEszJ2B0a);
                } else if (i10 != 2) {
                    RFQ3AA8.eszJ2B0a.mTWLV("updateMandateViewModel.updateLiveData) - observe - else part");
                } else {
                    RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                    rfq3aa9.mTWLV("updateMandateViewModel.updateLiveData) - observe - ERROR");
                    rfq3aa9.oyaOvpOs(updateMandateViewModel, rkdvoZ);
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                    n1vNRFSd.setAlertMessage(rfq3aa9.uYRSwDm(activity, gU39Hcg.aXYSYCVY()));
                    mY3jR.eszJ2B0a(n1vNRFSd);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$transactionType, this.$activity, this.$mandateItem, this.$_owner, this.$_updateViewModel, this.$upiPaymentCallBack, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                rfq3aa8.mTWLV("getUpdateMandateViewModel() - observe");
                UpdateMandateViewModel updateMandateViewModel = null;
                if (this.$transactionType == Hj.Lx1jI.UPDATE) {
                    rfq3aa8.mTWLV("getUpdateMandateViewModel() - observe - UPDATE");
                    UpdateMandateViewModel updateMandateViewModel2 = RFQ3AA8.eLbhX59K;
                    if (updateMandateViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                        updateMandateViewModel2 = null;
                    }
                    updateMandateViewModel2.vtWRdB6(this.$activity, String.valueOf(UpiUtilsKT.eszJ2B0a.zlPyDfl(this.$mandateItem.getAmount())), this.$mandateItem.getAccRefId());
                } else {
                    rfq3aa8.mTWLV("getUpdateMandateViewModel() - observe - else part");
                    UpdateMandateViewModel updateMandateViewModel3 = RFQ3AA8.eLbhX59K;
                    if (updateMandateViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                        updateMandateViewModel3 = null;
                    }
                    updateMandateViewModel3.vtWRdB6(this.$activity, null, this.$mandateItem.getAccRefId());
                }
                UpdateMandateViewModel updateMandateViewModel4 = RFQ3AA8.eLbhX59K;
                if (updateMandateViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                } else {
                    updateMandateViewModel = updateMandateViewModel4;
                }
                ZKBAd zKBAdZnIff = updateMandateViewModel.znIff();
                final RkdvoZ rkdvoZ = this.$_owner;
                final UpdateMandateViewModel updateMandateViewModel5 = this.$_updateViewModel;
                final MY3jR mY3jR = this.$upiPaymentCallBack;
                final Activity activity = this.$activity;
                zKBAdZnIff.observe(rkdvoZ, new C2069RFQ3AA8(new Function1() { // from class: net.one97.paytm.upi.transaction.mandate.utils.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RFQ3AA8.N1vNRFSd.MY3jR.invokeSuspend$lambda$0(updateMandateViewModel5, rkdvoZ, mY3jR, activity, (GU39Hcg) obj2);
                    }
                }));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Hj.Lx1jI lx1jI, Activity activity, MandateItem mandateItem, RkdvoZ rkdvoZ, UpdateMandateViewModel updateMandateViewModel, MY3jR mY3jR, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$transactionType = lx1jI;
            this.$activity = activity;
            this.$mandateItem = mandateItem;
            this.$_owner = rkdvoZ;
            this.$_updateViewModel = updateMandateViewModel;
            this.$upiPaymentCallBack = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$transactionType, this.$activity, this.$mandateItem, this.$_owner, this.$_updateViewModel, this.$upiPaymentCallBack, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                MY3jR mY3jR = new MY3jR(this.$transactionType, this.$activity, this.$mandateItem, this.$_owner, this.$_updateViewModel, this.$upiPaymentCallBack, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.utils.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2069RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public C2069RFQ3AA8(Function1 function) {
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

    public final void bsO5Vo(Activity activity, JSONObject mandateConfirmationInput, Hj.Lx1jI transactionType, MY3jR upiPaymentCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mandateConfirmationInput, "mandateConfirmationInput");
        Intrinsics.checkNotNullParameter(transactionType, "transactionType");
        Intrinsics.checkNotNullParameter(upiPaymentCallBack, "upiPaymentCallBack");
        mTWLV("startTransaction()");
        if (AAnYcst.eszJ2B0a[transactionType.ordinal()] == 1) {
            mTWLV("startTransaction() - CREATE");
            Bo.AAnYcst aAnYcstRjljd6i = rjljd6i(mandateConfirmationInput);
            rJCQt16(mandateConfirmationInput, aAnYcstRjljd6i);
            MandateConfirmationViewModel mandateConfirmationViewModelZPJpxWz = zPJpxWz(activity);
            RkdvoZ rkdvoZEszJ2B0a = ROakya.eszJ2B0a(ExtensionsKt.dUI84(activity));
            if (rkdvoZEszJ2B0a != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a), null, null, new LNd998w(mandateConfirmationViewModelZPJpxWz, activity, aAnYcstRjljd6i, rkdvoZEszJ2B0a, upiPaymentCallBack, null), 3, null);
                return;
            }
            return;
        }
        mTWLV("startTransaction() - UPDATE - else part");
        Object objFromJson = new Gson().fromJson(mandateConfirmationInput.toString(), (Class<Object>) MandateItem.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
        MandateItem mandateItem = (MandateItem) objFromJson;
        UpdateMandateViewModel updateMandateViewModelUTIfLNK0 = uTIfLNK0(activity);
        if (updateMandateViewModelUTIfLNK0 != null) {
            updateMandateViewModelUTIfLNK0.lLajV96G(transactionType, mandateItem);
            RkdvoZ rkdvoZEszJ2B0a2 = ROakya.eszJ2B0a(ExtensionsKt.dUI84(activity));
            if (rkdvoZEszJ2B0a2 != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a2), null, null, new N1vNRFSd(transactionType, activity, mandateItem, rkdvoZEszJ2B0a2, updateMandateViewModelUTIfLNK0, upiPaymentCallBack, null), 3, null);
            }
        }
    }

    public final void jAM6dcNA(MandateConfirmationViewModel mandateConfirmationViewModel, RkdvoZ rkdvoZ) {
        mandateConfirmationViewModel.lRish().removeObservers(rkdvoZ);
        mandateConfirmationViewModel.wbdsoq();
    }

    public final void n84TFkA9(Activity activity, JSONObject input, UPICheckBalanceWrapper.UPICheckBalanceListener callBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        String strOptString = input.optString(p524r4.HicDZW.KEY_ACC_REF_ID, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Intrinsics.checkNotNullExpressionValue(input.optString(SDKConstants.PAYER_VPA, ""), "optString(...)");
        String strOptString2 = input.optString("screenName", "");
        String str = strOptString2 == null ? "" : strOptString2;
        String strOptString3 = input.optString("flowName", "");
        String str2 = strOptString3 != null ? strOptString3 : "";
        if (str2.length() == 0) {
            str2 = "check_balance_bridge";
        }
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.oZ7qYn(strOptString, activity, SDKConstants.REQUEST_LOCATION, new net.one97.paytm.pluginupi.AAnYcst(str, str2, null, null, null, null, 60, null), callBack);
    }

    public final void oyaOvpOs(UpdateMandateViewModel updateMandateViewModel, RkdvoZ rkdvoZ) {
        updateMandateViewModel.znIff().removeObservers(rkdvoZ);
        updateMandateViewModel.zY0gbzI();
    }

    public final Hj.Lx1jI q1ORKN(String str) {
        if (str != null) {
            Hj.Lx1jI lx1jI = Hj.Lx1jI.PAUSE;
            if (StringsKt.equals(str, lx1jI.getValue(), true)) {
                return lx1jI;
            }
        }
        if (str != null) {
            Hj.Lx1jI lx1jI2 = Hj.Lx1jI.RESUME;
            if (StringsKt.equals(str, lx1jI2.getValue(), true)) {
                return lx1jI2;
            }
        }
        if (str != null) {
            Hj.Lx1jI lx1jI3 = Hj.Lx1jI.CANCEL;
            if (StringsKt.equals(str, lx1jI3.getValue(), true)) {
                return lx1jI3;
            }
        }
        if (str != null) {
            Hj.Lx1jI lx1jI4 = Hj.Lx1jI.UPDATE;
            if (StringsKt.equals(str, lx1jI4.getValue(), true)) {
                return lx1jI4;
            }
        }
        return Hj.Lx1jI.CREATE;
    }

    public final Hj.LNd998w qLLw0g(Bo.AAnYcst aAnYcst) {
        String mandateSource = aAnYcst.getMandateSource();
        if (mandateSource != null) {
            return StringsKt.equals(mandateSource, SFConstants.COLLECT, true) ? Hj.LNd998w.COLLECT : Hj.LNd998w.INTENT;
        }
        return Hj.LNd998w.INTENT;
    }

    public final void rJCQt16(JSONObject mandateConfirmationInput, Bo.AAnYcst mandateConfirmationUiModel) {
        Intrinsics.checkNotNullParameter(mandateConfirmationInput, "mandateConfirmationInput");
        Intrinsics.checkNotNullParameter(mandateConfirmationUiModel, "mandateConfirmationUiModel");
        Object objFromJson = new Gson().fromJson(mandateConfirmationInput.toString(), (Class<Object>) Bo.MY3jR.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.deeplink.model.ExtraIntentParams");
        mandateConfirmationUiModel.setExtraIntentParams((Bo.MY3jR) objFromJson);
    }

    public final Bo.AAnYcst rjljd6i(JSONObject mandateConfirmationInput) {
        Intrinsics.checkNotNullParameter(mandateConfirmationInput, "mandateConfirmationInput");
        Object objFromJson = new Gson().fromJson(mandateConfirmationInput.toString(), (Class<Object>) Bo.AAnYcst.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.deeplink.model.MandateConfirmationUiModelPlugin");
        Bo.AAnYcst aAnYcst = (Bo.AAnYcst) objFromJson;
        rJCQt16(mandateConfirmationInput, aAnYcst);
        return aAnYcst;
    }

    public final void rtsRj(MandateConfirmationViewModel mandateConfirmationViewModel, RkdvoZ rkdvoZ) {
        mandateConfirmationViewModel.xaBTL6e().removeObservers(rkdvoZ);
        mandateConfirmationViewModel.rjEcYLh();
    }

    public final UpdateMandateViewModel uTIfLNK0(Activity activity) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Application application = fragmentActivity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(fragmentActivity.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
        Ho.AAnYcst aAnYcstAXYSYCVY = Rn.MY3jR.aXYSYCVY(fragmentActivity.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY, "provideUpiMandateRepository(...)");
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        UpdateMandateViewModel updateMandateViewModel = (UpdateMandateViewModel) new KpPYc30(fragmentActivity, new VVpVRy(application, hicDZWOZ7qYn, aAnYcstAXYSYCVY, new MandateMpinHelper(applicationContext))).eszJ2B0a(UpdateMandateViewModel.class);
        eLbhX59K = updateMandateViewModel;
        if (updateMandateViewModel != null) {
            return updateMandateViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
        return null;
    }

    public final String uYRSwDm(Activity activity, Lx1jI lx1jI) {
        if (lx1jI instanceof Lx1jI.MY3jR) {
            String strEszJ2B0a = ((Lx1jI.MY3jR) lx1jI).eszJ2B0a();
            if (strEszJ2B0a != null) {
                return strEszJ2B0a;
            }
            String string = activity.getString(Gyx10a.upi_some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if ((lx1jI instanceof Lx1jI.C2066Lx1jI) || Intrinsics.areEqual(lx1jI, Lx1jI.GU39Hcg.eszJ2B0a)) {
            return activity.getString(Gyx10a.error_fetching_profile_details);
        }
        if (lx1jI instanceof Lx1jI.HicDZW) {
            return activity.getString(Gyx10a.no_connection);
        }
        if (!(lx1jI instanceof Lx1jI.XbU7b)) {
            return lx1jI instanceof Lx1jI.W7Cnq5 ? activity.getString(Gyx10a.something_went_wrong) : activity.getString(Gyx10a.something_went_wrong);
        }
        String strEszJ2B0a2 = ((Lx1jI.XbU7b) lx1jI).eszJ2B0a();
        if (strEszJ2B0a2 != null) {
            return strEszJ2B0a2;
        }
        String string2 = activity.getString(Gyx10a.something_went_wrong);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final void yxejkub(Activity activity, MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin) {
        MandatePostTransactionActivity.Companion companion = MandatePostTransactionActivity.INSTANCE;
        UpdateMandateViewModel updateMandateViewModel = eLbhX59K;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        companion.eszJ2B0a(activity, mandateDefaultResponseModelPlugin, updateMandateViewModel.vY04b(), Hj.LNd998w.PAYER_UPDATE);
        activity.finish();
    }

    public final MandateConfirmationViewModel zPJpxWz(Activity activity) {
        MandateConfirmationViewModel mandateConfirmationViewModel = aXYSYCVY;
        if (mandateConfirmationViewModel != null) {
            if (mandateConfirmationViewModel != null) {
                return mandateConfirmationViewModel;
            }
            Intrinsics.throwUninitializedPropertyAccessException("bankViewModel");
            return null;
        }
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(activity.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
        Ho.AAnYcst aAnYcstAXYSYCVY = Rn.MY3jR.aXYSYCVY(activity.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY, "provideUpiMandateRepository(...)");
        p148ep.AAnYcst aAnYcstZDWsfFRp = Rn.MY3jR.zDWsfFRp(activity.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(aAnYcstZDWsfFRp, "provideUpiRequestMoneyRepository(...)");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        MandateConfirmationViewModel mandateConfirmationViewModel2 = new MandateConfirmationViewModel(application, hicDZWOZ7qYn, aAnYcstAXYSYCVY, aAnYcstZDWsfFRp, new MandateMpinHelper(applicationContext));
        aXYSYCVY = mandateConfirmationViewModel2;
        return mandateConfirmationViewModel2;
    }

    public final void mTWLV(String str) {
    }
}
