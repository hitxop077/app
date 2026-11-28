package net.one97.paytm.pluginupi.selectbank.view.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.YcaGN;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.paytm.pluginupi.selectbank.viewmodel.UpiPluginBankLAPViewModel;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J!\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J+\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u0002002\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/view/fragment/LksRT6;", "Lsd/HicDZW;", "<init>", "()V", "", "eYV4OT", "initView", "initViewModel", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;", "backState", "", "typeBack", "awwDYus", "(Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;I)V", "tGEOvI2", "zQo6G", "yhZm6", "(I)V", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;", "uiStates", "aDAs2Wj", "(Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;)V", "", "willUpdateHeaderTitle", "dtqdTx", "(Z)V", "y2LsG", "ncaY0ovd", "eKMa02P", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "oTNo2", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "l67YuttP", "kizXFy", "cHqesYC", "", "trace", "xdu68", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lmp/GMtmhHQ;", "njNibPNp", "Lmp/GMtmhHQ;", "binding", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginBankLAPViewModel;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginBankLAPViewModel;", "bankViewModel", "gmzPK", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LksRT6 extends p562sd.HicDZW {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p394mp.GMtmhHQ binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public UpiPluginBankLAPViewModel bankViewModel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ LksRT6 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LksRT6 lksRT6, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lksRT6;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CWlPQz9u searchString;
                String str;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.this$0.bankViewModel;
                if (upiPluginBankLAPViewModel != null && (searchString = upiPluginBankLAPViewModel.getSearchString()) != null && (str = (String) searchString.getValue()) != null && str.length() == 0) {
                    net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.myMyVU(this.this$0.requireActivity(), this.this$0.getView());
                }
                return Unit.INSTANCE;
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
            return LksRT6.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = LksRT6.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(LksRT6.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
    public static final class LNd998w extends androidx.activity.ZKBAd {
        public LNd998w() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            if (LksRT6.this.binding == null || LksRT6.this.bankViewModel == null) {
                return;
            }
            LksRT6 lksRT6 = LksRT6.this;
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = lksRT6.bankViewModel;
            lksRT6.awwDYus(upiPluginBankLAPViewModel != null ? upiPluginBankLAPViewModel.getUiScreenType() : null, 2);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.LksRT6$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LksRT6 eszJ2B0a() {
            return new LksRT6();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ LksRT6 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.LksRT6$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1893MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ LksRT6 njNibPNp;

                public C1893MY3jR(LksRT6 lksRT6) {
                    this.njNibPNp = lksRT6;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst aAnYcst, Continuation continuation) {
                    this.njNibPNp.aDAs2Wj(aAnYcst);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LksRT6 lksRT6, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lksRT6;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CWlPQz9u state;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.this$0.bankViewModel;
                    if (upiPluginBankLAPViewModel == null || (state = upiPluginBankLAPViewModel.getState()) == null) {
                        return Unit.INSTANCE;
                    }
                    C1893MY3jR c1893MY3jR = new C1893MY3jR(this.this$0);
                    this.label = 1;
                    if (state.collect(c1893MY3jR, this) == coroutine_suspended) {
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
            return LksRT6.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = LksRT6.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(LksRT6.this, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(viewLifecycleOwner, aAnYcst, mY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void aDAs2Wj(net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst uiStates) {
        if (this.binding == null) {
            return;
        }
        ArrayList arrayListOZ7qYn = uiStates.oZ7qYn();
        boolean z10 = arrayListOZ7qYn == null || arrayListOZ7qYn.isEmpty();
        ArrayList arrayListEszJ2B0a = uiStates.eszJ2B0a();
        dtqdTx(!(z10 & (arrayListEszJ2B0a == null || arrayListEszJ2B0a.isEmpty())));
        oTNo2(uiStates.aXYSYCVY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void awwDYus(net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR backState, int typeBack) {
        Objects.toString(backState);
        if (Intrinsics.areEqual(backState, net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR.RFQ3AA8.eszJ2B0a)) {
            zQo6G();
        } else if (Intrinsics.areEqual(backState, net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR.AAnYcst.eszJ2B0a)) {
            tGEOvI2();
        } else if (Intrinsics.areEqual(backState, net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR.LNd998w.eszJ2B0a)) {
            yhZm6(typeBack);
        }
    }

    public static final boolean bPMWP(p394mp.RkdvoZ rkdvoZ, LksRT6 lksRT6, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && !rkdvoZ.zYD7SXW6.hasFocus()) {
            rkdvoZ.zYD7SXW6.requestFocus();
            lksRT6.l67YuttP();
        }
        return false;
    }

    private final void cHqesYC() {
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        if (mY3jR.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a.osx7Pl0E(getContext(), "upi_bank_selection_new", "new_lap_loaded", new ArrayList(), "", "/to_bank_lap_landing_new", "");
        } else {
            Qq2TyU2J.eszJ2B0a.osx7Pl0E(getContext(), "upi_bank_linking_new", "new_lap_loaded", CollectionsKt.arrayListOf(mY3jR.zPJpxWz(), mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no"), "", "/lap_landing_new", "");
        }
    }

    private final void dtqdTx(boolean willUpdateHeaderTitle) {
        int identifier;
        String string;
        if (this.binding == null || !willUpdateHeaderTitle || !isAdded() || getContext() == null) {
            return;
        }
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        if (mY3jR.q1ORKN()) {
            string = getString(p363lp.GU39Hcg.upi_enable_ifsc_search_lap_heading);
        } else if (mY3jR.qLLw0g()) {
            string = getString(p363lp.GU39Hcg.upi_to_bank_transfer_lap_heading);
        } else {
            UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (!ujGBKKwRtsRj.mK94T(contextRequireContext)) {
                string = getString(p363lp.GU39Hcg.upi_new_user_lap_heading);
            } else if (Intrinsics.areEqual("", mY3jR.osx7Pl0E())) {
                string = getString(p363lp.GU39Hcg.upi_old_user_lap_heading);
            } else {
                try {
                    identifier = getResources().getIdentifier(mY3jR.osx7Pl0E(), "string", requireContext().getPackageName());
                } catch (Exception unused) {
                    identifier = 0;
                }
                if (identifier == 0) {
                    string = "";
                } else {
                    string = getString(identifier);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
        }
        Intrinsics.checkNotNull(string);
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ != null) {
            RelativeLayout fullLapTitleBarContainer = gMtmhHQ.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(fullLapTitleBarContainer, "fullLapTitleBarContainer");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(fullLapTitleBarContainer);
            FrameLayout fullLapContainer = gMtmhHQ.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(fullLapContainer, "fullLapContainer");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(fullLapContainer);
            if ((!TextUtils.isEmpty(string)) & (true ^ StringsKt.equals(StringsKt.trim((CharSequence) string).toString(), p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, true))) {
                TextView lapTitleTop = gMtmhHQ.dNE3s;
                Intrinsics.checkNotNullExpressionValue(lapTitleTop, "lapTitleTop");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(lapTitleTop);
                gMtmhHQ.dNE3s.setText(string);
            }
            eKMa02P();
            y2LsG();
        }
    }

    private final void eYV4OT() {
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo;
        try {
            List listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1();
            Object objSupclA = null;
            if (listMHsPVeZ1 == null) {
                listMHsPVeZ1 = null;
            }
            String displayName = Rj.RFQ3AA8.LAP_BOTTOM.getDisplayName();
            if (listMHsPVeZ1 == null) {
                upiPluginLogoDisplayInfo = null;
                break;
            }
            Iterator it2 = listMHsPVeZ1.iterator();
            do {
                if (!it2.hasNext()) {
                    upiPluginLogoDisplayInfo = null;
                    break;
                }
                upiPluginLogoDisplayInfo = (UpiPluginLogoDisplayInfo) it2.next();
            } while (!Intrinsics.areEqual(upiPluginLogoDisplayInfo.getScreen(), displayName));
            p394mp.GMtmhHQ gMtmhHQ = this.binding;
            if (gMtmhHQ != null) {
                if (upiPluginLogoDisplayInfo != null) {
                    if (upiPluginLogoDisplayInfo.getEnabled()) {
                        ConstraintLayout fullLapFooterLayout = gMtmhHQ.gmzPK;
                        Intrinsics.checkNotNullExpressionValue(fullLapFooterLayout, "fullLapFooterLayout");
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(fullLapFooterLayout);
                        AppCompatImageView logoUpiPowered = gMtmhHQ.i2VlO;
                        Intrinsics.checkNotNullExpressionValue(logoUpiPowered, "logoUpiPowered");
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(logoUpiPowered);
                        Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
                        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
                        boolean zBooleanValue = boolE13FQ6.booleanValue();
                        String ultraThemeUrl = zBooleanValue ? upiPluginLogoDisplayInfo.getUltraThemeUrl() : upiPluginLogoDisplayInfo.getImageLogoUrl();
                        int i10 = zBooleanValue ? p363lp.LNd998w.ic_upi_powered_by_dark : p363lp.LNd998w.plugin_logo_powered_by_upi;
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context = gMtmhHQ.i2VlO.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        objSupclA = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null), ultraThemeUrl, null, 2, null).aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), gMtmhHQ.i2VlO, null, 2, null);
                    } else {
                        ConstraintLayout constraintLayout = gMtmhHQ.gmzPK;
                        if (constraintLayout != null) {
                            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(constraintLayout);
                            objSupclA = Unit.INSTANCE;
                        }
                    }
                    if (objSupclA != null) {
                        return;
                    }
                }
                ConstraintLayout fullLapFooterLayout2 = gMtmhHQ.gmzPK;
                Intrinsics.checkNotNullExpressionValue(fullLapFooterLayout2, "fullLapFooterLayout");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(fullLapFooterLayout2);
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final void initView() {
        eYV4OT();
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ != null) {
            TextView lapTitleTop = gMtmhHQ.dNE3s;
            Intrinsics.checkNotNullExpressionValue(lapTitleTop, "lapTitleTop");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(lapTitleTop);
            RelativeLayout root = gMtmhHQ.zigsCJW.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
            gMtmhHQ.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LksRT6.sxFvHXY(this.njNibPNp, view);
                }
            });
        }
    }

    private final void initViewModel() {
        if (this.bankViewModel == null) {
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.bankViewModel;
        if (upiPluginBankLAPViewModel != null) {
            upiPluginBankLAPViewModel.lAA5v0F();
        }
    }

    public static final void k5jtefQd(LksRT6 lksRT6, View view) {
        lksRT6.ncaY0ovd();
    }

    public static final void nZA6mbkU(LksRT6 lksRT6, View view) {
        FragmentActivity activity = lksRT6.getActivity();
        if (activity != null) {
            Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
            Context contextRequireContext = lksRT6.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
            aAnYcst.zDWsfFRp(contextRequireContext, "event: skip button pressed || action: finishingActivity || data:: isBankTransferFlow: " + mY3jR.qLLw0g());
            if (mY3jR.qLLw0g()) {
                Intent intent = new Intent();
                intent.putExtra("status", 2);
                activity.setResult(0, intent);
                activity.finish();
                return;
            }
            aAnYcst.ivfTYNl(activity, "skip_clicked");
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = lksRT6.bankViewModel;
            if (upiPluginBankLAPViewModel != null) {
                upiPluginBankLAPViewModel.i8UtiT(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ncaY0ovd() {
        p394mp.RkdvoZ rkdvoZ;
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ == null || (rkdvoZ = gMtmhHQ.zigsCJW) == null) {
            return;
        }
        if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a(getContext(), "to_bank", "search_cleared", Dk.AAnYcst.eszJ2B0a.eszJ2B0a(), "", "/mt_p2p_bank_ifsc", "");
        }
        rkdvoZ.zYD7SXW6.getText().clear();
    }

    private final void oTNo2(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        if (this.binding == null) {
            return;
        }
        Objects.toString(error);
        if (error == null) {
            p394mp.GMtmhHQ gMtmhHQ = this.binding;
            if (gMtmhHQ != null) {
                RelativeLayout root = gMtmhHQ.vskcqLTQ.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
                return;
            }
            return;
        }
        String alertMessage = error.getAlertMessage();
        if (alertMessage == null) {
            alertMessage = getString(p363lp.GU39Hcg.upi_some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(alertMessage, "getString(...)");
        }
        if (isAdded() && getContext() != null) {
            Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            aAnYcst.zDWsfFRp(contextRequireContext, "event: state changed to error || errorCode: " + error.getmErrorCode() + " || errorMessage: " + alertMessage);
        }
        if (Intrinsics.areEqual(error.getmErrorCode(), p497q7.SFMiYa.NETWORK_ERROR_CODE) && isAdded() && getContext() != null) {
            Toast.makeText(requireContext(), getString(p363lp.GU39Hcg.check_your_network), 1).show();
        }
        final p394mp.GMtmhHQ gMtmhHQ2 = this.binding;
        if (gMtmhHQ2 != null) {
            FrameLayout fullLapContainer = gMtmhHQ2.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(fullLapContainer, "fullLapContainer");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(fullLapContainer);
            RelativeLayout root2 = gMtmhHQ2.vskcqLTQ.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root2);
            TextView textView = gMtmhHQ2.vskcqLTQ.gmzPK;
            if (alertMessage.length() == 0) {
                alertMessage = getString(p363lp.GU39Hcg.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(alertMessage, "getString(...)");
            }
            textView.setText(alertMessage);
            gMtmhHQ2.vskcqLTQ.zYD7SXW6.setText(getString(p363lp.GU39Hcg.retry));
            gMtmhHQ2.vskcqLTQ.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.AXWzg4r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LksRT6.verQq(this.njNibPNp, gMtmhHQ2, view);
                }
            });
        }
    }

    public static final void rVUZ0kT(LksRT6 lksRT6, View view, boolean z10) {
        if (z10) {
            if (!lksRT6.isAdded() || lksRT6.getContext() == null) {
                return;
            }
            Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
            Context contextRequireContext = lksRT6.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            aAnYcst.zDWsfFRp(contextRequireContext, "event: search clicked");
            Context contextRequireContext2 = lksRT6.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            aAnYcst.ivfTYNl(contextRequireContext2, "search_clicked");
            return;
        }
        if (!lksRT6.isAdded() || lksRT6.getContext() == null) {
            return;
        }
        Dk.AAnYcst aAnYcst2 = Dk.AAnYcst.eszJ2B0a;
        Context contextRequireContext3 = lksRT6.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        aAnYcst2.zDWsfFRp(contextRequireContext3, "event: search exited on device back press");
        Context contextRequireContext4 = lksRT6.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        aAnYcst2.ivfTYNl(contextRequireContext4, "search_exited");
    }

    public static final void sxFvHXY(LksRT6 lksRT6, View view) {
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = lksRT6.bankViewModel;
        lksRT6.awwDYus(upiPluginBankLAPViewModel != null ? upiPluginBankLAPViewModel.getUiScreenType() : null, 1);
    }

    public static final void verQq(LksRT6 lksRT6, p394mp.GMtmhHQ gMtmhHQ, View view) {
        if (lksRT6.bankViewModel == null) {
            return;
        }
        if (lksRT6.isAdded() && lksRT6.getContext() != null) {
            Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
            Context contextRequireContext = lksRT6.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            aAnYcst.zDWsfFRp(contextRequireContext, "event: error screen retry cta clicked");
        }
        RelativeLayout root = gMtmhHQ.vskcqLTQ.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
        FrameLayout fullLapContainer = gMtmhHQ.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(fullLapContainer, "fullLapContainer");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(fullLapContainer);
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = lksRT6.bankViewModel;
        if (upiPluginBankLAPViewModel != null) {
            upiPluginBankLAPViewModel.lAA5v0F();
        }
    }

    private final void xdu68(String trace) {
        Context context = getContext();
        if (context != null) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(context, "UpiBankLinking", "LAP", "BankLinking_BankLAPFullScreenFragment_Trace", trace);
        }
    }

    private final void y2LsG() {
        final p394mp.RkdvoZ rkdvoZ;
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ == null || (rkdvoZ = gMtmhHQ.zigsCJW) == null) {
            return;
        }
        RelativeLayout root = rkdvoZ.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
        CharSequence text = Dk.MY3jR.eszJ2B0a.q1ORKN() ? getText(p363lp.GU39Hcg.upi_enable_ifsc_search_lap_search_hint) : getString(p363lp.GU39Hcg.upi_enter_bank_name_search);
        Intrinsics.checkNotNull(text);
        rkdvoZ.zYD7SXW6.setHint(text);
        rkdvoZ.zYD7SXW6.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.JmXmcSi
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LksRT6.bPMWP(rkdvoZ, this, view, motionEvent);
            }
        });
        EditText lapSearchBox = rkdvoZ.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(lapSearchBox, "lapSearchBox");
        lapSearchBox.addTextChangedListener(new N1vNRFSd(rkdvoZ, this));
        rkdvoZ.zYD7SXW6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.Jg4Z0Io9
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                LksRT6.rVUZ0kT(this.njNibPNp, view, z10);
            }
        });
        rkdvoZ.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LksRT6.k5jtefQd(this.njNibPNp, view);
            }
        });
    }

    private final void yhZm6(int typeBack) {
        p394mp.RkdvoZ rkdvoZ;
        EditText editText;
        p394mp.RkdvoZ rkdvoZ2;
        EditText editText2;
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ == null || this.bankViewModel == null) {
            return;
        }
        if (gMtmhHQ != null && (rkdvoZ = gMtmhHQ.zigsCJW) != null && (editText = rkdvoZ.zYD7SXW6) != null && editText.hasFocus()) {
            kizXFy();
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.bankViewModel;
            if (upiPluginBankLAPViewModel != null) {
                if (((CharSequence) upiPluginBankLAPViewModel.getSearchString().getValue()).length() == 0) {
                    upiPluginBankLAPViewModel.rOicYIrx(true);
                } else {
                    ncaY0ovd();
                }
            }
            p394mp.GMtmhHQ gMtmhHQ2 = this.binding;
            if (gMtmhHQ2 != null && (rkdvoZ2 = gMtmhHQ2.zigsCJW) != null && (editText2 = rkdvoZ2.zYD7SXW6) != null) {
                editText2.clearFocus();
            }
            Dk.AAnYcst.eszJ2B0a.aXYSYCVY().setValue(Boolean.TRUE);
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new AAnYcst(null), 3, null);
            return;
        }
        if (typeBack == 2) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
                aAnYcst.ivfTYNl(activity, "back_clicked");
                if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
                    Qq2TyU2J.aXYSYCVY(activity, "to_bank", "bank_ifsc_closed", aAnYcst.eszJ2B0a(), "os_back", "", "/mt_p2p_bank_ifsc", "");
                    activity.finish();
                    return;
                } else {
                    UpiPluginBankLAPViewModel upiPluginBankLAPViewModel2 = this.bankViewModel;
                    if (upiPluginBankLAPViewModel2 != null) {
                        UpiPluginBankLAPViewModel.vZ7b2(upiPluginBankLAPViewModel2, false, 1, null);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        if (mY3jR.qLLw0g()) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                Dk.AAnYcst.eszJ2B0a.zDWsfFRp(activity2, "event: bank screen toolbar button pressed || action: finishingActivity || data:: isBankTransferFlow: " + mY3jR.qLLw0g());
                activity2.finish();
                return;
            }
            return;
        }
        if (isAdded() && getContext() != null) {
            Dk.AAnYcst aAnYcst2 = Dk.AAnYcst.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            aAnYcst2.zDWsfFRp(contextRequireContext, "event: bank screen toolbar button pressed || action: checkForNoAccountCaution || data:: isBankTransferFlow: " + mY3jR.qLLw0g());
        }
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel3 = this.bankViewModel;
        if (upiPluginBankLAPViewModel3 != null) {
            UpiPluginBankLAPViewModel.vZ7b2(upiPluginBankLAPViewModel3, false, 1, null);
        }
    }

    private final void zQo6G() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
                Qq2TyU2J.aXYSYCVY(activity, "to_bank", "bank_ifsc_closed", Dk.AAnYcst.eszJ2B0a.eszJ2B0a(), "os_back", "", "/mt_p2p_bank_ifsc", "");
            }
            Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
            aAnYcst.zDWsfFRp(activity, "event : device back button pressed || action: finishingActivity");
            aAnYcst.ivfTYNl(activity, "back_clicked");
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eLbhX59K(net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a, false, false, 2, null);
            activity.finish();
        }
    }

    public final void eKMa02P() {
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ != null) {
            Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
            if (!mY3jR.zDWsfFRp() && (!StringsKt.equals("auth", mY3jR.zPJpxWz(), true) || !StringsKt.equals("linkBank", mY3jR.eszJ2B0a(), true))) {
                TextView tvLapSkip = gMtmhHQ.ca3iT;
                Intrinsics.checkNotNullExpressionValue(tvLapSkip, "tvLapSkip");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(tvLapSkip);
            } else {
                TextView tvLapSkip2 = gMtmhHQ.ca3iT;
                Intrinsics.checkNotNullExpressionValue(tvLapSkip2, "tvLapSkip");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(tvLapSkip2);
                gMtmhHQ.ca3iT.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.H8UuVVi
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LksRT6.nZA6mbkU(this.njNibPNp, view);
                    }
                });
            }
        }
    }

    public final void kizXFy() {
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ != null) {
            gMtmhHQ.pz7TsV.cn2fu();
        }
    }

    public final void l67YuttP() {
        p394mp.GMtmhHQ gMtmhHQ = this.binding;
        if (gMtmhHQ != null) {
            gMtmhHQ.pz7TsV.gbFHS2();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        androidx.activity.EY5bX onBackPressedDispatcher;
        super.onCreate(savedInstanceState);
        NUIvmoc nUIvmocEszJ2B0a = NUIvmoc.INSTANCE.eszJ2B0a();
        nUIvmocEszJ2B0a.setArguments(getArguments());
        getChildFragmentManager().rtsRj().eLbhX59K(p363lp.N1vNRFSd.fullLapContainer, nUIvmocEszJ2B0a, NUIvmoc.class.getName()).zPJpxWz();
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.rjljd6i(this, new LNd998w());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        p394mp.RkdvoZ rkdvoZ;
        RelativeLayout relativeLayout;
        String string;
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Ak.MY3jR.C0004MY3jR c0004MY3jR = Ak.MY3jR.eLbhX59K;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Ak.MY3jR mY3jREszJ2B0a = c0004MY3jR.eszJ2B0a(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String localClassName = requireActivity().getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 rfq3aa8 = new net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8(contextRequireContext2, mY3jREszJ2B0a, localClassName);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        String localClassName2 = requireActivity().getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
        net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd(contextRequireContext3, mY3jREszJ2B0a, localClassName2);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.bankViewModel = (UpiPluginBankLAPViewModel) new KpPYc30(fragmentActivityRequireActivity, new Hk.MY3jR(rfq3aa8, n1vNRFSd, mY3jREszJ2B0a)).eszJ2B0a(UpiPluginBankLAPViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null && (upiPluginBankLAPViewModel = this.bankViewModel) != null) {
            upiPluginBankLAPViewModel.rGuJugJ(arguments);
        }
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel2 = this.bankViewModel;
        if (upiPluginBankLAPViewModel2 != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string = arguments2.getString("upi_plugin_extra_preferred_psp")) == null) {
                string = "";
            }
            upiPluginBankLAPViewModel2.aaT6EaG(string);
        }
        if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a(getActivity(), "to_bank", "bank_ifsc_loaded", "full_page", "", "/mt_p2p_bank_ifsc", "");
        }
        View viewInflate = inflater.inflate(p363lp.XbU7b.upi_plugin_bank_lap_full_screen_fragment, container, false);
        p394mp.GMtmhHQ gMtmhHQEszJ2B0a = p394mp.GMtmhHQ.eszJ2B0a(viewInflate);
        this.binding = gMtmhHQEszJ2B0a;
        if (gMtmhHQEszJ2B0a != null && (rkdvoZ = gMtmhHQEszJ2B0a.zigsCJW) != null && (relativeLayout = rkdvoZ.xINpNt2d) != null) {
            relativeLayout.setBackgroundResource(p363lp.LNd998w.upi_lap_search_round_corner_grey_border);
        }
        cHqesYC();
        xdu68("event: fragment loaded");
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.binding == null || this.bankViewModel == null) {
            return;
        }
        p688wj.Bv3FS bv3FS = p688wj.Bv3FS.eszJ2B0a;
        bv3FS.zDWsfFRp();
        bv3FS.eLbhX59K();
        initView();
        initViewModel();
    }

    public final void tGEOvI2() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
                Qq2TyU2J.aXYSYCVY(activity, "to_bank", "bank_ifsc_closed", Dk.AAnYcst.eszJ2B0a.eszJ2B0a(), Ac.RFQ3AA8.GTM_BACK_BUTTON, "", "/mt_p2p_bank_ifsc", "");
            }
            Dk.AAnYcst.eszJ2B0a.zDWsfFRp(activity, "event : error screen back button pressed || action: finishingActivity");
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eLbhX59K(net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a, false, false, 2, null);
            activity.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements TextWatcher {
        public final /* synthetic */ p394mp.RkdvoZ njNibPNp;
        public final /* synthetic */ LksRT6 vo5p9AUA;

        public N1vNRFSd(p394mp.RkdvoZ rkdvoZ, LksRT6 lksRT6) {
            this.njNibPNp = rkdvoZ;
            this.vo5p9AUA = lksRT6;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            String string;
            if (charSequence == null || charSequence.length() == 0) {
                ImageView ivSearchClearIcon = this.njNibPNp.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(ivSearchClearIcon, "ivSearchClearIcon");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(ivSearchClearIcon);
                this.vo5p9AUA.ncaY0ovd();
            } else {
                ImageView ivSearchClearIcon2 = this.njNibPNp.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(ivSearchClearIcon2, "ivSearchClearIcon");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(ivSearchClearIcon2);
            }
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.vo5p9AUA.bankViewModel;
            if (upiPluginBankLAPViewModel == null || charSequence == null || (string = charSequence.toString()) == null) {
                return;
            }
            upiPluginBankLAPViewModel.lRish(string);
            upiPluginBankLAPViewModel.rOicYIrx(true);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
