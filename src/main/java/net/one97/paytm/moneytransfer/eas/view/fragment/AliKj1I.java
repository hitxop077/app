package net.one97.paytm.moneytransfer.eas.view.fragment;

import Tm.Ulw.WLAGPlVMjw;
import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.databinding.FragmentEasFailureBottomsheetBinding;
import net.one97.paytm.moneytransfer.eas.model.EasSurfaceErrors;
import net.one97.paytm.moneytransfer.eas.model.ErrorActionType;
import net.one97.paytm.moneytransfer.eas.model.ErrorOnEasGTM;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J/\u0010$\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cH\u0002¢\u0006\u0004\b$\u0010%J3\u0010+\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010\u001a2\b\u0010*\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b+\u0010,R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u00109\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R\u001b\u0010<\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u00105R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010M¨\u0006S"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/view/fragment/AliKj1I;", "Lsd/W7Cnq5;", "<init>", "()V", "", "verQq", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "", "action", "Lkotlin/Function0;", "eYV4OT", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function0;", "cHqesYC", "(Ljava/lang/String;)Ljava/lang/String;", "buttonType", "btnText", "callback", "eKMa02P", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "errorCode", "", "numberOfAccount", Constants.EVENTS_BANK_NAME, "category", "l67YuttP", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/moneytransfer/databinding/FragmentEasFailureBottomsheetBinding;", "njNibPNp", "Lnet/one97/paytm/moneytransfer/databinding/FragmentEasFailureBottomsheetBinding;", "binding", "Landroid/widget/TextView;", "vo5p9AUA", "Lkotlin/Lazy;", "getRedStripTitle", "()Landroid/widget/TextView;", "redStripTitle", "gmzPK", "bPMWP", "title", "zYD7SXW6", "y2LsG", "message", "Landroid/widget/LinearLayout;", "xINpNt2d", "sxFvHXY", "()Landroid/widget/LinearLayout;", "buttonContainer", "", "fdmP9GD", "Z", "isButtonAdded", "vskcqLTQ", "isClickHandleUsingCTA", "Lkotlinx/coroutines/IDClkQ0;", "pz7TsV", "Lkotlinx/coroutines/IDClkQ0;", "btnClickDebounceJob", "dNE3s", "Ljava/lang/String;", "primaryCtaText", "i2VlO", "secondaryCtaText", "zigsCJW", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AliKj1I extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String primaryCtaText;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isButtonAdded;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String secondaryCtaText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public FragmentEasFailureBottomsheetBinding binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public IDClkQ0 btnClickDebounceJob;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isClickHandleUsingCTA;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ca3iT = 8;
    public static final String bBHqyf = "MTEAS";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy redStripTitle = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AliKj1I.oTNo2(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy title = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AliKj1I.aDAs2Wj(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy message = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.H8UuVVi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AliKj1I.rVUZ0kT(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy buttonContainer = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.LksRT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AliKj1I.awwDYus(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$action = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AliKj1I.this.new AAnYcst(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AliKj1I.this.isClickHandleUsingCTA = true;
            androidx.fragment.app.H8UuVVi.eszJ2B0a(AliKj1I.this, "failureEasBottomSheetResultApi", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", this.$action), TuplesKt.to("ctaLabel", AliKj1I.this.cHqesYC(this.$action))));
            AliKj1I.this.dismissNow();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.view.fragment.AliKj1I$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AliKj1I aXYSYCVY(String errorCode, int i10, String str, String str2) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            AliKj1I aliKj1I = new AliKj1I();
            Bundle bundle = new Bundle();
            bundle.putString("TXN_ERROR_CODE", errorCode);
            bundle.putString(AddMoneyConstants.PAYER_BANK_NAME, str);
            bundle.putInt("NUMBER_OF_INSTRUMENTS", i10);
            bundle.putString("category", str2);
            aliKj1I.setArguments(bundle);
            return aliKj1I;
        }

        public final String eLbhX59K() {
            return AliKj1I.bBHqyf;
        }

        public final void zDWsfFRp(String str) {
            O0DWnU.eszJ2B0a(eLbhX59K(), str);
        }

        public Companion() {
        }
    }

    public static final TextView aDAs2Wj(AliKj1I aliKj1I) {
        FragmentEasFailureBottomsheetBinding fragmentEasFailureBottomsheetBinding = aliKj1I.binding;
        if (fragmentEasFailureBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEasFailureBottomsheetBinding = null;
        }
        return fragmentEasFailureBottomsheetBinding.title;
    }

    public static final LinearLayout awwDYus(AliKj1I aliKj1I) {
        FragmentEasFailureBottomsheetBinding fragmentEasFailureBottomsheetBinding = aliKj1I.binding;
        if (fragmentEasFailureBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEasFailureBottomsheetBinding = null;
        }
        return fragmentEasFailureBottomsheetBinding.buttonContainer;
    }

    private final TextView bPMWP() {
        return (TextView) this.title.getValue();
    }

    public static final Unit dtqdTx(String str, String str2, AliKj1I aliKj1I, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        O0DWnU.eszJ2B0a("html_text_link", "link clicked");
        new AnalyticsEventBuilder("User clicks on CTA on error bottom sheet").action(ZbNvtLI.eszJ2B0a.mlp5Ez()).category(str).screenName(GlDZha1l.eszJ2B0a.rrOpSI()).label(1, it2).label(2, str2).logMoneyTransferEvent(aliKj1I.getContext());
        return Unit.INSTANCE;
    }

    public static final void k5jtefQd(AliKj1I aliKj1I, DialogInterface dialogInterface) {
        if (aliKj1I.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                frameLayout.setBackgroundColor(aliKj1I.getResources().getColor(net.one97.paytm.moneytransfer.VI3TfJlk.transparent));
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setPeekHeight(200);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
            }
        }
    }

    public static final void nZA6mbkU(Function0 function0, View view) {
        function0.invoke();
    }

    public static final TextView oTNo2(AliKj1I aliKj1I) {
        FragmentEasFailureBottomsheetBinding fragmentEasFailureBottomsheetBinding = aliKj1I.binding;
        if (fragmentEasFailureBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEasFailureBottomsheetBinding = null;
        }
        return fragmentEasFailureBottomsheetBinding.redStripTitle;
    }

    public static final TextView rVUZ0kT(AliKj1I aliKj1I) {
        FragmentEasFailureBottomsheetBinding fragmentEasFailureBottomsheetBinding = aliKj1I.binding;
        if (fragmentEasFailureBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEasFailureBottomsheetBinding = null;
        }
        return fragmentEasFailureBottomsheetBinding.message;
    }

    private final void verQq() {
        Bundle arguments = getArguments();
        List<ErrorActionType> ctaListMultiple = null;
        String string = arguments != null ? arguments.getString("TXN_ERROR_CODE") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(AddMoneyConstants.PAYER_BANK_NAME) : null;
        Bundle arguments3 = getArguments();
        Integer numValueOf = arguments3 != null ? Integer.valueOf(arguments3.getInt("NUMBER_OF_INSTRUMENTS", -1)) : null;
        String strTsmgBj0M = UhFXwfhx.pOWyalWZ.q1ORKN().tsmgBj0M();
        Bundle arguments4 = getArguments();
        String string3 = arguments4 != null ? arguments4.getString("category") : null;
        if (string3 == null) {
            string3 = "";
        }
        if (string == null || string.length() == 0 || numValueOf == null || numValueOf.intValue() <= 0 || strTsmgBj0M == null || strTsmgBj0M.length() == 0 || !Je.GU39Hcg.ivfTYNl(strTsmgBj0M, string).booleanValue()) {
            INSTANCE.zDWsfFRp("validation error : errorCode.isNullOrEmpty()\n            || numberOfInstruments == null\n            || numberOfInstruments <= 0\n            || errorCodeJsonString.isNullOrEmpty()\n            ||!MoneyTransferUtils.errorOnEASCodeJsonContainErrorCode(errorCodeJsonString, errorCode)");
            dismiss();
            return;
        }
        l67YuttP(string, numValueOf.intValue(), string2, string3);
        try {
            ErrorOnEasGTM errorOnEasGTM = (ErrorOnEasGTM) new Gson().fromJson(strTsmgBj0M, ErrorOnEasGTM.class);
            if ((errorOnEasGTM != null ? errorOnEasGTM.getEasSurfaceErrors() : null) == null) {
                INSTANCE.zDWsfFRp("error on eas - errorOnEasGTM?.easSurfaceErrors == null");
                dismiss();
                return;
            }
            List<EasSurfaceErrors> easSurfaceErrors = errorOnEasGTM.getEasSurfaceErrors();
            Intrinsics.checkNotNull(easSurfaceErrors);
            for (EasSurfaceErrors easSurfaceErrors2 : easSurfaceErrors) {
                if (Intrinsics.areEqual(easSurfaceErrors2.getErrorCode(), string)) {
                    if (numValueOf.intValue() > 1 || Intrinsics.areEqual(string, "-1")) {
                        ctaListMultiple = easSurfaceErrors2.getCtaListMultiple();
                        break;
                    } else {
                        ctaListMultiple = easSurfaceErrors2.getCtaListSingle();
                        break;
                    }
                }
            }
            List<ErrorActionType> list = ctaListMultiple;
            if (list != null && !list.isEmpty()) {
                for (ErrorActionType errorActionType : ctaListMultiple) {
                    String strCHqesYC = cHqesYC(errorActionType.getAction());
                    if (strCHqesYC != null && strCHqesYC.length() != 0 && errorActionType.getType() != null) {
                        if (Intrinsics.areEqual(errorActionType.getType(), "primary")) {
                            this.primaryCtaText = strCHqesYC;
                        } else {
                            this.secondaryCtaText = strCHqesYC;
                        }
                        String type = errorActionType.getType();
                        String action = errorActionType.getAction();
                        Intrinsics.checkNotNull(action);
                        eKMa02P(type, strCHqesYC, eYV4OT(action));
                    }
                }
                new AnalyticsEventBuilder("User lands on EAS with error bottom sheet").action(ZbNvtLI.eszJ2B0a.rx4HzuJv()).category(string3).screenName(GlDZha1l.eszJ2B0a.rrOpSI()).label(1, string).label(3, bPMWP().getText().toString()).label(4, y2LsG().getText().toString()).label(5, this.primaryCtaText).label(6, this.secondaryCtaText).logMoneyTransferEvent(getContext());
                return;
            }
            INSTANCE.zDWsfFRp("error on eas errorActionTypeList.isNullOrEmpty()");
            dismiss();
        } catch (Exception e10) {
            INSTANCE.zDWsfFRp("exception error on eas : " + e10.getMessage());
            dismiss();
        }
    }

    public static final Unit xdu68(AliKj1I aliKj1I, String str) {
        IDClkQ0 iDClkQ0 = aliKj1I.btnClickDebounceJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        aliKj1I.btnClickDebounceJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(aliKj1I), null, null, aliKj1I.new AAnYcst(str, null), 3, null);
        return Unit.INSTANCE;
    }

    private final TextView y2LsG() {
        return (TextView) this.message.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    public final String cHqesYC(String action) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        if (action != null) {
            switch (action.hashCode()) {
                case -1581452740:
                    if (action.equals(WLAGPlVMjw.vAk)) {
                        context4 = getContext();
                        if (context4 != null) {
                            return context4.getString(net.one97.paytm.moneytransfer.XR9Xco.error_on_eas_cta_done);
                        }
                    }
                    break;
                case -1156331923:
                    if (action.equals("try_another_account") && (context = getContext()) != null) {
                        return context.getString(net.one97.paytm.moneytransfer.XR9Xco.error_on_eas_cta_try_from_another_account);
                    }
                    return null;
                case -386891942:
                    if (action.equals("try_lower_amount") && (context2 = getContext()) != null) {
                        return context2.getString(net.one97.paytm.moneytransfer.XR9Xco.error_on_eas_cta_try_with_lower_amount);
                    }
                    return null;
                case 108405416:
                    if (action.equals("retry") && (context3 = getContext()) != null) {
                        return context3.getString(net.one97.paytm.moneytransfer.XR9Xco.error_on_eas_cta_retry);
                    }
                    return null;
                case 1488744711:
                    if (action.equals("back_to_source")) {
                        context4 = getContext();
                        if (context4 != null) {
                            return context4.getString(net.one97.paytm.moneytransfer.XR9Xco.error_on_eas_cta_done);
                        }
                    }
                    break;
                case 1671672458:
                    if (action.equals("dismiss")) {
                        context4 = getContext();
                        if (context4 != null) {
                            return context4.getString(net.one97.paytm.moneytransfer.XR9Xco.error_on_eas_cta_done);
                        }
                    }
                    break;
                case 2024128165:
                    if (action.equals("reset_pin") && (context5 = getContext()) != null) {
                        return context5.getString(net.one97.paytm.moneytransfer.XR9Xco.error_on_eas_cta_reset_upi_pin);
                    }
                    return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    public final void eKMa02P(String buttonType, String btnText, final Function0 callback) {
        int i10;
        Context context = getContext();
        if (context != null) {
            PaytmButtonV3 paytmButtonV3 = new PaytmButtonV3(context, null, 0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) paytmButtonV3.getResources().getDimension(net.one97.paytm.moneytransfer.Gyx10a.dimen_52dp));
            if (buttonType == null) {
                i10 = 0;
            } else {
                int iHashCode = buttonType.hashCode();
                if (iHashCode != -1174796206) {
                    if (iHashCode != -817598092) {
                        if (iHashCode == -314765822) {
                            buttonType.equals("primary");
                        }
                    } else if (buttonType.equals(Ac.RFQ3AA8.GTM_EVENT_LABEL_ACCOUNT_TYPE_SECONDARY)) {
                        i10 = 1;
                    }
                    i10 = 0;
                } else if (buttonType.equals("tertiary")) {
                    i10 = 2;
                } else {
                    i10 = 0;
                }
            }
            PaytmButtonV3.setButtonStyle$default(paytmButtonV3, i10, 0, 0, false, 14, null);
            paytmButtonV3.setText(btnText);
            if (this.isButtonAdded) {
                layoutParams.setMargins(0, (int) paytmButtonV3.getResources().getDimension(net.one97.paytm.moneytransfer.Gyx10a.dimen_8dp), 0, 0);
            }
            paytmButtonV3.setLayoutParams(layoutParams);
            paytmButtonV3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.IMpOqqn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AliKj1I.nZA6mbkU(callback, view);
                }
            });
            this.isButtonAdded = true;
            sxFvHXY().addView(paytmButtonV3);
        }
    }

    public final Function0 eYV4OT(final String action) {
        return new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AliKj1I.xdu68(this.njNibPNp, action);
            }
        };
    }

    public final void l67YuttP(final String errorCode, int numberOfAccount, String bankName, final String category) {
        String string;
        String string2;
        if (bankName == null) {
            bankName = "";
        }
        String strKEFka3 = UpiGTMLoader.pv6OM().kEFka3();
        Intrinsics.checkNotNullExpressionValue(strKEFka3, "networkErrorCode(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) strKEFka3, new String[]{","}, false, 0, 6, (Object) null);
        if (Intrinsics.areEqual(errorCode, "U30-Z9")) {
            if (numberOfAccount > 1) {
                string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z9_account_greater_then_1_title, bankName);
                string2 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z9_account_greater_then_1_message_html, bankName);
            } else {
                string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z9_title, bankName);
                string2 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z9_message_html, bankName);
            }
        } else if (Intrinsics.areEqual(errorCode, "U30-ZM")) {
            string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_zm_title, bankName);
            string2 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_zm_message_html, bankName);
        } else if (Intrinsics.areEqual(errorCode, "U30-Z6")) {
            if (numberOfAccount > 1) {
                string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z6_account_greater_then_1_title, bankName);
                string2 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z6_account_greater_then_1_message_html, bankName);
            } else {
                string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z6_title, bankName);
                string2 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.u30_z6_message_html, bankName);
            }
        } else if (listSplit$default.contains(errorCode)) {
            string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.eas_error_network_error_title);
            string2 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.eas_error_network_error_message);
        } else {
            string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.eas_error_default_title);
            string2 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.eas_error_default_message);
        }
        ExtensionsKt.mK94T(bPMWP(), string);
        Je.AAnYcst.eLbhX59K(y2LsG(), string2, getContext(), new Function1() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.dtqdTx(category, errorCode, this, (String) obj);
            }
        });
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            Uc.AAnYcst.qLLw0g(activity, boolAkPTh9t.booleanValue());
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.JmXmcSi
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AliKj1I.k5jtefQd(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.fragment_eas_failure_bottomsheet, container, false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(3);
        }
        this.binding = FragmentEasFailureBottomsheetBinding.bind(viewInflate);
        verQq();
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isClickHandleUsingCTA) {
            return;
        }
        INSTANCE.zDWsfFRp("error on eas - onDismiss");
        androidx.fragment.app.H8UuVVi.eszJ2B0a(this, "failureEasBottomSheetResultApi", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "failure_eas_dismissed")));
    }

    public final LinearLayout sxFvHXY() {
        return (LinearLayout) this.buttonContainer.getValue();
    }
}
