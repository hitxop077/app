package net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VaiTyLF;
import androidx.lifecycle.YcaGN;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.UpiPluginFetchBankDataViewModel;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J!\u0010\u001c\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001e\u00106\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/IMpOqqn;", "Lsd/HicDZW;", "<init>", "()V", "", "kizXFy", "", "showLoader", "awwDYus", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "oXxpXY", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "accountProvider", "showLap", "oBgel", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;Z)V", "", "errorAPI", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "zQo6G", "(ILnet/one97/paytm/pluginupi/common/network/N1vNRFSd;Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "", "njNibPNp", "Ljava/lang/String;", "ifsc", "Lmp/GU39Hcg;", "vo5p9AUA", "Lmp/GU39Hcg;", "binding", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginFetchBankDataViewModel;", "gmzPK", "Lkotlin/Lazy;", "tGEOvI2", "()Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginFetchBankDataViewModel;", "fetchBankDataViewModel", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "zYD7SXW6", "Lby9d0b1/AAnYcst;", "resultForDeB", "xINpNt2d", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IMpOqqn extends p562sd.HicDZW {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy fetchBankDataViewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String ifsc;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public p394mp.GU39Hcg binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public by9d0b1.AAnYcst resultForDeB;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ IMpOqqn this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.IMpOqqn$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1864MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ IMpOqqn njNibPNp;

                public C1864MY3jR(IMpOqqn iMpOqqn) {
                    this.njNibPNp = iMpOqqn;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(UpiPluginFetchBankDataViewModel.MY3jR mY3jR, Continuation continuation) {
                    O0DWnU.eszJ2B0a("UPI_IFSC_D", "bankDataState = " + mY3jR);
                    if (mY3jR instanceof UpiPluginFetchBankDataViewModel.MY3jR.LNd998w) {
                        this.njNibPNp.awwDYus(((UpiPluginFetchBankDataViewModel.MY3jR.LNd998w) mY3jR).eszJ2B0a());
                    } else if (mY3jR instanceof UpiPluginFetchBankDataViewModel.MY3jR.C1868MY3jR) {
                        this.njNibPNp.oBgel(((UpiPluginFetchBankDataViewModel.MY3jR.C1868MY3jR) mY3jR).eszJ2B0a(), false);
                    } else if (Intrinsics.areEqual(mY3jR, UpiPluginFetchBankDataViewModel.MY3jR.AAnYcst.eszJ2B0a)) {
                        this.njNibPNp.oBgel(null, true);
                    } else {
                        if (!(mY3jR instanceof UpiPluginFetchBankDataViewModel.MY3jR.RFQ3AA8)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        IMpOqqn.yhZm6(this.njNibPNp, 1, ((UpiPluginFetchBankDataViewModel.MY3jR.RFQ3AA8) mY3jR).eszJ2B0a(), null, 4, null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(IMpOqqn iMpOqqn, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = iMpOqqn;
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
                    CWlPQz9u bankDataState = this.this$0.tGEOvI2().getBankDataState();
                    C1864MY3jR c1864MY3jR = new C1864MY3jR(this.this$0);
                    this.label = 1;
                    if (bankDataState.collect(c1864MY3jR, this) == coroutine_suspended) {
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

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMpOqqn.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IMpOqqn iMpOqqn = IMpOqqn.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(iMpOqqn, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(iMpOqqn, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.IMpOqqn$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IMpOqqn eszJ2B0a(String ifsc) {
            Intrinsics.checkNotNullParameter(ifsc, "ifsc");
            IMpOqqn iMpOqqn = new IMpOqqn();
            Bundle bundle = new Bundle();
            bundle.putString("ifsc_code", ifsc);
            iMpOqqn.setArguments(bundle);
            return iMpOqqn;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final VaiTyLF invoke() {
            return (VaiTyLF) this.$ownerProducer.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ IMpOqqn this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.IMpOqqn$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1865MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ IMpOqqn njNibPNp;

                public C1865MY3jR(IMpOqqn iMpOqqn) {
                    this.njNibPNp = iMpOqqn;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(UpiPluginFetchBankDataViewModel.AAnYcst aAnYcst, Continuation continuation) {
                    O0DWnU.eszJ2B0a("UPI_IFSC_D", "profileDataState = " + aAnYcst);
                    if (aAnYcst instanceof UpiPluginFetchBankDataViewModel.AAnYcst.C1867AAnYcst) {
                        this.njNibPNp.awwDYus(((UpiPluginFetchBankDataViewModel.AAnYcst.C1867AAnYcst) aAnYcst).eszJ2B0a());
                    } else if (aAnYcst instanceof UpiPluginFetchBankDataViewModel.AAnYcst.RFQ3AA8) {
                        this.njNibPNp.awwDYus(false);
                        FragmentActivity fragmentActivityRequireActivity = this.njNibPNp.requireActivity();
                        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity");
                        UpiPluginFetchBankDataViewModel.AAnYcst.RFQ3AA8 rfq3aa8 = (UpiPluginFetchBankDataViewModel.AAnYcst.RFQ3AA8) aAnYcst;
                        ((SingleBankLinkingActivity) fragmentActivityRequireActivity).vo5p9AUA(rfq3aa8.eLbhX59K());
                        if (rfq3aa8.aXYSYCVY()) {
                            UpiPluginBankLAPActivity.Companion companion = UpiPluginBankLAPActivity.INSTANCE;
                            FragmentActivity fragmentActivityRequireActivity2 = this.njNibPNp.requireActivity();
                            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                            UpiPluginBankLAPActivity.Companion.ivfTYNl(companion, fragmentActivityRequireActivity2, 101, null, "source_ifsc_not_found_while_auto_link", null, null, false, null, false, false, false, null, 4080, null);
                        } else {
                            FragmentActivity fragmentActivityRequireActivity3 = this.njNibPNp.requireActivity();
                            Intrinsics.checkNotNull(fragmentActivityRequireActivity3, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity");
                            ((SingleBankLinkingActivity) fragmentActivityRequireActivity3).sRtu3PUY(rfq3aa8.eszJ2B0a());
                        }
                    } else if (aAnYcst instanceof UpiPluginFetchBankDataViewModel.AAnYcst.LNd998w) {
                        IMpOqqn.yhZm6(this.njNibPNp, 2, null, ((UpiPluginFetchBankDataViewModel.AAnYcst.LNd998w) aAnYcst).eszJ2B0a(), 2, null);
                    } else {
                        if (!(aAnYcst instanceof UpiPluginFetchBankDataViewModel.AAnYcst.MY3jR)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        UpiPluginFetchBankDataViewModel.AAnYcst.MY3jR mY3jR = (UpiPluginFetchBankDataViewModel.AAnYcst.MY3jR) aAnYcst;
                        this.njNibPNp.zQo6G(2, mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(IMpOqqn iMpOqqn, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = iMpOqqn;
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
                    CWlPQz9u profileDataState = this.this$0.tGEOvI2().getProfileDataState();
                    C1865MY3jR c1865MY3jR = new C1865MY3jR(this.this$0);
                    this.label = 1;
                    if (profileDataState.collect(c1865MY3jR, this) == coroutine_suspended) {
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

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMpOqqn.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IMpOqqn iMpOqqn = IMpOqqn.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(iMpOqqn, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(iMpOqqn, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
    public static final class W7Cnq5 extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (mY3jR = (giothpj5.MY3jR) function0.invoke()) != null) {
                return mY3jR;
            }
            VaiTyLF vaiTyLFELbhX59K = BgOcqi.eLbhX59K(this.$owner$delegate);
            androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
            return sFMiYa != null ? sFMiYa.getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return BgOcqi.eLbhX59K(this.$owner$delegate).getViewModelStore();
        }
    }

    public IMpOqqn() {
        Function0 function0 = new Function0() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IMpOqqn.zECWbFJ(this.njNibPNp);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new N1vNRFSd(new LNd998w(this)));
        this.fetchBankDataViewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(UpiPluginFetchBankDataViewModel.class), new XbU7b(lazy), new W7Cnq5(null, lazy), function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void awwDYus(boolean showLoader) {
        p394mp.GU39Hcg gU39Hcg = null;
        if (showLoader) {
            p394mp.GU39Hcg gU39Hcg2 = this.binding;
            if (gU39Hcg2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                gU39Hcg = gU39Hcg2;
            }
            net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(gU39Hcg.xINpNt2d);
            return;
        }
        p394mp.GU39Hcg gU39Hcg3 = this.binding;
        if (gU39Hcg3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gU39Hcg = gU39Hcg3;
        }
        net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(gU39Hcg.xINpNt2d);
    }

    public static final void eKMa02P(IMpOqqn iMpOqqn, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        O0DWnU.eszJ2B0a("UPI_IFSC_D", "[resultForDeB : " + result + "]");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1) {
            FragmentActivity fragmentActivityRequireActivity = iMpOqqn.requireActivity();
            fragmentActivityRequireActivity.setResult(result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), result.getData());
            fragmentActivityRequireActivity.finish();
        } else {
            String str = iMpOqqn.ifsc;
            if (str != null) {
                iMpOqqn.tGEOvI2().mdZSo(str);
            }
        }
    }

    private final void kizXFy() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        if (fragmentActivityRequireActivity instanceof SingleBankLinkingActivity) {
            ((SingleBankLinkingActivity) fragmentActivityRequireActivity).njNibPNp();
        }
    }

    public static final void nZA6mbkU(IMpOqqn iMpOqqn, View view) {
        iMpOqqn.requireActivity().finish();
    }

    public static final void ncaY0ovd(IMpOqqn iMpOqqn, int i10, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, View view) {
        p394mp.GU39Hcg gU39Hcg = iMpOqqn.binding;
        if (gU39Hcg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gU39Hcg = null;
        }
        gU39Hcg.zYD7SXW6.setVisibility(8);
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            iMpOqqn.awwDYus(true);
            iMpOqqn.tGEOvI2().n40GqHTQ(c1889MY3jR, false);
            return;
        }
        iMpOqqn.awwDYus(true);
        String str = iMpOqqn.ifsc;
        if (str != null) {
            iMpOqqn.tGEOvI2().mdZSo(str);
        }
    }

    public static /* synthetic */ void yhZm6(IMpOqqn iMpOqqn, int i10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            n1vNRFSd = null;
        }
        if ((i11 & 4) != 0) {
            c1889MY3jR = null;
        }
        iMpOqqn.zQo6G(i10, n1vNRFSd, c1889MY3jR);
    }

    public static final KpPYc30.RFQ3AA8 zECWbFJ(IMpOqqn iMpOqqn) {
        Context contextRequireContext = iMpOqqn.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Ak.MY3jR.C0004MY3jR c0004MY3jR = Ak.MY3jR.eLbhX59K;
        Context contextRequireContext2 = iMpOqqn.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        Ak.MY3jR mY3jREszJ2B0a = c0004MY3jR.eszJ2B0a(contextRequireContext2);
        String localClassName = iMpOqqn.requireActivity().getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 rfq3aa8 = new net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8(contextRequireContext, mY3jREszJ2B0a, localClassName);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        Context contextRequireContext3 = iMpOqqn.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        return new p659vj.MY3jR(rfq3aa8, net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(mY3jR, contextRequireContext3, null, 2, null));
    }

    public final void oBgel(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider, boolean showLap) {
        awwDYus(false);
        tGEOvI2().n40GqHTQ(accountProvider, showLap);
    }

    public final void oXxpXY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.ifsc = arguments.getString("ifsc_code");
        }
        this.resultForDeB = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.LksRT6
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                IMpOqqn.eKMa02P(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(p363lp.XbU7b.fragment_upi_plugin_fetch_bank_data, container, false);
        this.binding = p394mp.GU39Hcg.eszJ2B0a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        kizXFy();
        oXxpXY();
        p394mp.GU39Hcg gU39Hcg = this.binding;
        if (gU39Hcg != null) {
            if (gU39Hcg == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gU39Hcg = null;
            }
            gU39Hcg.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.H8UuVVi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    IMpOqqn.nZA6mbkU(this.njNibPNp, view2);
                }
            });
        }
        net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (!gyx10a.m7KrVcu(fragmentActivityRequireActivity) || (str = this.ifsc) == null) {
            return;
        }
        tGEOvI2().mdZSo(str);
    }

    public final UpiPluginFetchBankDataViewModel tGEOvI2() {
        return (UpiPluginFetchBankDataViewModel) this.fetchBankDataViewModel.getValue();
    }

    public final void zQo6G(final int errorAPI, net.one97.paytm.pluginupi.common.network.N1vNRFSd error, final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
        String string;
        if (this.binding == null) {
            return;
        }
        awwDYus(false);
        if (error == null || (string = error.getAlertMessage()) == null) {
            string = getString(p363lp.GU39Hcg.upi_ifsc_link_bank_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (string.length() == 0) {
            string = getString(p363lp.GU39Hcg.upi_ifsc_link_bank_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        p394mp.GU39Hcg gU39Hcg = this.binding;
        p394mp.GU39Hcg gU39Hcg2 = null;
        if (gU39Hcg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gU39Hcg = null;
        }
        ImageView backArrow = gU39Hcg.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(backArrow, "backArrow");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(backArrow);
        p394mp.GU39Hcg gU39Hcg3 = this.binding;
        if (gU39Hcg3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gU39Hcg3 = null;
        }
        gU39Hcg3.zYD7SXW6.setVisibility(0);
        p394mp.GU39Hcg gU39Hcg4 = this.binding;
        if (gU39Hcg4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gU39Hcg4 = null;
        }
        gU39Hcg4.vskcqLTQ.setText(string);
        p394mp.GU39Hcg gU39Hcg5 = this.binding;
        if (gU39Hcg5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gU39Hcg2 = gU39Hcg5;
        }
        gU39Hcg2.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IMpOqqn.ncaY0ovd(this.njNibPNp, errorAPI, accountProvider, view);
            }
        });
    }
}
