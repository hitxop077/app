package net.one97.paytm.pluginupi.selectbank.view.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.YcaGN;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.paytm.pluginupi.selectbank.viewmodel.UpiPluginBankLAPViewModel;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J!\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010$J\u0019\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b-\u0010.J+\u00104\u001a\u0002032\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u0002032\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/view/fragment/JQAVH;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initView", "rVUZ0kT", "initViewModel", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;", "backState", "", "typeBack", "y2LsG", "(Lnet/one97/paytm/pluginupi/selectbank/viewmodel/MY3jR;I)V", "nZA6mbkU", "(I)V", "awwDYus", "sxFvHXY", "finishBottomSheet", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;", "uiStates", "eLTtT", "(Lnet/one97/paytm/pluginupi/selectbank/viewmodel/AAnYcst;)V", "", "willUpdateHeaderTitle", "egPsQi", "(Z)V", "aDAs2Wj", "eYV4OT", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "ii763sXT", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "", "closingAction", "xdu68", "(Ljava/lang/String;)V", "dtqdTx", "trace", "k5jtefQd", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lmp/AliKj1I;", "njNibPNp", "Lmp/AliKj1I;", "binding", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginBankLAPViewModel;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginBankLAPViewModel;", "bankViewModel", "gmzPK", "Ljava/lang/String;", "dismissReason", "zYD7SXW6", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQAVH extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String dismissReason;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p394mp.AliKj1I binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public UpiPluginBankLAPViewModel bankViewModel;
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ JQAVH this$0;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.fragment.JQAVH$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1892MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ JQAVH njNibPNp;

                public C1892MY3jR(JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst aAnYcst, Continuation continuation) {
                    this.njNibPNp.eLTtT(aAnYcst);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(JQAVH jqavh, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = jqavh;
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
                    C1892MY3jR c1892MY3jR = new C1892MY3jR(this.this$0);
                    this.label = 1;
                    if (state.collect(c1892MY3jR, this) == coroutine_suspended) {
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
            return JQAVH.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = JQAVH.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(JQAVH.this, null);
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

    public static final void bPMWP(JQAVH jqavh, View view) {
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = jqavh.bankViewModel;
        jqavh.y2LsG(upiPluginBankLAPViewModel != null ? upiPluginBankLAPViewModel.getUiScreenType() : null, 1);
    }

    public static final void cHqesYC(JQAVH jqavh) {
        jqavh.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eYV4OT() {
        p394mp.RkdvoZ rkdvoZ;
        p394mp.AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (rkdvoZ = aliKj1I.pz7TsV) == null) {
            return;
        }
        if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a(getContext(), "to_bank", "search_cleared", Dk.AAnYcst.eszJ2B0a.eszJ2B0a(), "", "/mt_p2p_bank_ifsc", "");
        }
        rkdvoZ.zYD7SXW6.getText().clear();
    }

    private final void finishBottomSheet() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivityRequireActivity);
        aAnYcst.zDWsfFRp(fragmentActivityRequireActivity, "event : device back button pressed || action: finishingActivity");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        aAnYcst.ivfTYNl(contextRequireContext, "back_clicked");
        xdu68("os_back");
    }

    public static final void iQdQxA(JQAVH jqavh, View view) {
        jqavh.eYV4OT();
    }

    private final void initView() {
        rVUZ0kT();
        p394mp.AliKj1I aliKj1I = this.binding;
        if (aliKj1I != null) {
            TextView sliderLapTitleTop = aliKj1I.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(sliderLapTitleTop, "sliderLapTitleTop");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(sliderLapTitleTop);
            RelativeLayout root = aliKj1I.pz7TsV.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
            aliKj1I.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JQAVH.bPMWP(this.njNibPNp, view);
                }
            });
        }
    }

    private final void initViewModel() {
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.bankViewModel;
        if (upiPluginBankLAPViewModel == null) {
            return;
        }
        if (upiPluginBankLAPViewModel != null) {
            upiPluginBankLAPViewModel.lAA5v0F();
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new AAnYcst(null), 3, null);
    }

    public static final boolean l67YuttP(JQAVH jqavh, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 4) {
            return false;
        }
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = jqavh.bankViewModel;
        jqavh.y2LsG(upiPluginBankLAPViewModel != null ? upiPluginBankLAPViewModel.getUiScreenType() : null, 2);
        return true;
    }

    public static final void oTNo2(JQAVH jqavh, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(p363lp.N1vNRFSd.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            if (jqavh.isAdded()) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(jqavh.requireActivity(), p363lp.AAnYcst.transparent));
            }
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(200);
            bottomSheetBehaviorFrom.setHideable(true);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    private final void rVUZ0kT() {
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo;
        Object objSupclA;
        try {
            List listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1();
            if (listMHsPVeZ1 == null) {
                listMHsPVeZ1 = null;
            }
            String displayName = Rj.RFQ3AA8.EBD_LAP_BOTTOM.getDisplayName();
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
            p394mp.AliKj1I aliKj1I = this.binding;
            if (aliKj1I != null) {
                if (upiPluginLogoDisplayInfo != null) {
                    if (upiPluginLogoDisplayInfo.getEnabled()) {
                        AppCompatImageView logoUpiPowered = aliKj1I.gmzPK;
                        Intrinsics.checkNotNullExpressionValue(logoUpiPowered, "logoUpiPowered");
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(logoUpiPowered);
                        Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
                        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
                        boolean zBooleanValue = boolE13FQ6.booleanValue();
                        String ultraThemeUrl = zBooleanValue ? upiPluginLogoDisplayInfo.getUltraThemeUrl() : upiPluginLogoDisplayInfo.getImageLogoUrl();
                        int i10 = zBooleanValue ? p363lp.LNd998w.ic_upi_powered_by_dark : p363lp.LNd998w.plugin_logo_powered_by_upi;
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context = aliKj1I.gmzPK.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        objSupclA = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null), ultraThemeUrl, null, 2, null).aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), aliKj1I.gmzPK, null, 2, null);
                    } else {
                        AppCompatImageView logoUpiPowered2 = aliKj1I.gmzPK;
                        Intrinsics.checkNotNullExpressionValue(logoUpiPowered2, "logoUpiPowered");
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(logoUpiPowered2);
                        objSupclA = Unit.INSTANCE;
                    }
                    if (objSupclA != null) {
                        return;
                    }
                }
                AppCompatImageView logoUpiPowered3 = aliKj1I.gmzPK;
                Intrinsics.checkNotNullExpressionValue(logoUpiPowered3, "logoUpiPowered");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(logoUpiPowered3);
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void ujRx4Hw0(JQAVH jqavh, p394mp.AliKj1I aliKj1I, View view) {
        if (jqavh.bankViewModel == null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = jqavh.requireActivity();
        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivityRequireActivity);
        aAnYcst.zDWsfFRp(fragmentActivityRequireActivity, "event: error screen retry cta clicked");
        RelativeLayout root = aliKj1I.vo5p9AUA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
        FrameLayout sliderLapContainer = aliKj1I.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(sliderLapContainer, "sliderLapContainer");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(sliderLapContainer);
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = jqavh.bankViewModel;
        if (upiPluginBankLAPViewModel != null) {
            upiPluginBankLAPViewModel.lAA5v0F();
        }
    }

    public static final void verQq(JQAVH jqavh, DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    public static final void wfoNLtWI(JQAVH jqavh, View view, boolean z10) {
        if (z10) {
            Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
            Context contextRequireContext = jqavh.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            aAnYcst.zDWsfFRp(contextRequireContext, "event: search clicked");
            Context contextRequireContext2 = jqavh.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            aAnYcst.ivfTYNl(contextRequireContext2, "search_clicked");
            return;
        }
        Dk.AAnYcst aAnYcst2 = Dk.AAnYcst.eszJ2B0a;
        Context contextRequireContext3 = jqavh.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        aAnYcst2.zDWsfFRp(contextRequireContext3, "event: search exited on device back press");
        Context contextRequireContext4 = jqavh.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        aAnYcst2.ivfTYNl(contextRequireContext4, "search_exited");
    }

    public static final boolean zHXKq7(p394mp.RkdvoZ rkdvoZ, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            rkdvoZ.zYD7SXW6.requestFocus();
        }
        return false;
    }

    public final void aDAs2Wj() {
        final p394mp.RkdvoZ rkdvoZ;
        p394mp.AliKj1I aliKj1I = this.binding;
        if (aliKj1I == null || (rkdvoZ = aliKj1I.pz7TsV) == null) {
            return;
        }
        RelativeLayout root = rkdvoZ.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
        CharSequence text = Dk.MY3jR.eszJ2B0a.q1ORKN() ? getText(p363lp.GU39Hcg.upi_enable_ifsc_search_lap_search_hint) : getString(p363lp.GU39Hcg.upi_enter_bank_name_search);
        Intrinsics.checkNotNull(text);
        rkdvoZ.zYD7SXW6.setHint(text);
        rkdvoZ.zYD7SXW6.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.XbU7b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return JQAVH.zHXKq7(rkdvoZ, view, motionEvent);
            }
        });
        EditText lapSearchBox = rkdvoZ.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(lapSearchBox, "lapSearchBox");
        lapSearchBox.addTextChangedListener(new RFQ3AA8(rkdvoZ, this));
        rkdvoZ.zYD7SXW6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.W7Cnq5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                JQAVH.wfoNLtWI(this.njNibPNp, view, z10);
            }
        });
        rkdvoZ.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.iQdQxA(this.njNibPNp, view);
            }
        });
    }

    public final void awwDYus() {
        finishBottomSheet();
    }

    public final void dtqdTx() {
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        if (mY3jR.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a.osx7Pl0E(getContext(), "upi_bank_selection_new", "new_lap_loaded", new ArrayList(), "", "/to_bank_lap_landing_new", "");
        } else {
            Qq2TyU2J.eszJ2B0a.osx7Pl0E(getContext(), "upi_bank_linking_new", "new_lap_loaded", CollectionsKt.arrayListOf(mY3jR.zPJpxWz(), mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no"), "", "/lap_landing_new", "");
        }
    }

    public final void eLTtT(net.one97.paytm.pluginupi.selectbank.viewmodel.AAnYcst uiStates) {
        if (this.binding == null) {
            return;
        }
        ArrayList arrayListOZ7qYn = uiStates.oZ7qYn();
        boolean z10 = arrayListOZ7qYn == null || arrayListOZ7qYn.isEmpty();
        ArrayList arrayListEszJ2B0a = uiStates.eszJ2B0a();
        egPsQi(!(z10 & (arrayListEszJ2B0a == null || arrayListEszJ2B0a.isEmpty())));
        ii763sXT(uiStates.aXYSYCVY());
    }

    public final void egPsQi(boolean willUpdateHeaderTitle) {
        int identifier;
        String string;
        if (this.binding == null || !willUpdateHeaderTitle) {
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
        p394mp.AliKj1I aliKj1I = this.binding;
        if (aliKj1I != null) {
            FrameLayout sliderLapContainer = aliKj1I.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(sliderLapContainer, "sliderLapContainer");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(sliderLapContainer);
            if ((!TextUtils.isEmpty(string)) & (true ^ StringsKt.equals(StringsKt.trim((CharSequence) string).toString(), p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, true))) {
                TextView sliderLapTitleTop = aliKj1I.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(sliderLapTitleTop, "sliderLapTitleTop");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(sliderLapTitleTop);
                aliKj1I.vskcqLTQ.setText(string);
            }
            aDAs2Wj();
        }
    }

    public final void ii763sXT(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        if (this.binding == null) {
            return;
        }
        Objects.toString(error);
        if (error == null) {
            p394mp.AliKj1I aliKj1I = this.binding;
            if (aliKj1I != null) {
                RelativeLayout root = aliKj1I.vo5p9AUA.getRoot();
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
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivityRequireActivity);
        aAnYcst.zDWsfFRp(fragmentActivityRequireActivity, "event: state changed to error || errorCode: " + error.getmErrorCode() + " || errorMessage: " + alertMessage);
        if (Intrinsics.areEqual(error.getmErrorCode(), p497q7.SFMiYa.NETWORK_ERROR_CODE)) {
            Toast.makeText(requireContext(), getString(p363lp.GU39Hcg.check_your_network), 0).show();
        }
        final p394mp.AliKj1I aliKj1I2 = this.binding;
        if (aliKj1I2 != null) {
            TextView sliderLapTitleTop = aliKj1I2.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(sliderLapTitleTop, "sliderLapTitleTop");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(sliderLapTitleTop);
            FrameLayout sliderLapContainer = aliKj1I2.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(sliderLapContainer, "sliderLapContainer");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(sliderLapContainer);
            RelativeLayout root2 = aliKj1I2.vo5p9AUA.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root2);
            TextView textView = aliKj1I2.vo5p9AUA.gmzPK;
            if (alertMessage.length() == 0) {
                alertMessage = getString(p363lp.GU39Hcg.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(alertMessage, "getString(...)");
            }
            textView.setText(alertMessage);
            aliKj1I2.vo5p9AUA.zYD7SXW6.setText(getString(p363lp.GU39Hcg.retry));
            aliKj1I2.vo5p9AUA.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JQAVH.ujRx4Hw0(this.njNibPNp, aliKj1I2, view);
                }
            });
        }
    }

    public final void k5jtefQd(String trace) {
        Context context = getContext();
        if (context != null) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(context, "UpiBankLinking", "LAP", "BankLinking_BankLAPFullScreenFragment_Trace", trace);
        }
    }

    public final void nZA6mbkU(int typeBack) {
        if (typeBack != 1) {
            finishBottomSheet();
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivityRequireActivity);
        aAnYcst.zDWsfFRp(fragmentActivityRequireActivity, "event : error screen back button pressed || action: finishingActivity");
        xdu68("cross_clicked");
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, p363lp.HicDZW.BottomSheetDialogStyle);
        NUIvmoc nUIvmocEszJ2B0a = NUIvmoc.INSTANCE.eszJ2B0a();
        nUIvmocEszJ2B0a.setArguments(getArguments());
        getChildFragmentManager().rtsRj().eLbhX59K(p363lp.N1vNRFSd.sliderLapContainer, nUIvmocEszJ2B0a, NUIvmoc.class.getName()).zPJpxWz();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.AAnYcst
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                JQAVH.oTNo2(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(final DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
            FragmentActivity activity = getActivity();
            String strEszJ2B0a = Dk.AAnYcst.eszJ2B0a.eszJ2B0a();
            String str = this.dismissReason;
            if (str == null) {
                str = "slide_down";
            }
            Qq2TyU2J.aXYSYCVY(activity, "to_bank", "bank_ifsc_closed", strEszJ2B0a, str, "", "/mt_p2p_bank_ifsc", "");
        }
        if (getActivity() != null && getView() != null) {
            net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.myMyVU(getActivity(), getView());
        }
        try {
            requireActivity().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    JQAVH.verQq(this.njNibPNp, dialog);
                }
            });
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("UPI", "Exception is " + e10.getMessage());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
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
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.RFQ3AA8
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                    return JQAVH.l67YuttP(this.njNibPNp, dialogInterface, i10, keyEvent);
                }
            });
        }
        initView();
        initViewModel();
    }

    public final void sxFvHXY(int typeBack) {
        if (this.binding == null || this.bankViewModel == null) {
            return;
        }
        if (typeBack == 2) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Dk.AAnYcst aAnYcst = Dk.AAnYcst.eszJ2B0a;
            Intrinsics.checkNotNull(fragmentActivityRequireActivity);
            aAnYcst.ivfTYNl(fragmentActivityRequireActivity, "back_clicked");
            if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
                xdu68("os_back");
                return;
            }
            UpiPluginBankLAPViewModel upiPluginBankLAPViewModel = this.bankViewModel;
            if (upiPluginBankLAPViewModel != null) {
                UpiPluginBankLAPViewModel.vZ7b2(upiPluginBankLAPViewModel, false, 1, null);
                return;
            }
            return;
        }
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        if (mY3jR.qLLw0g()) {
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Dk.AAnYcst aAnYcst2 = Dk.AAnYcst.eszJ2B0a;
            Intrinsics.checkNotNull(fragmentActivityRequireActivity2);
            aAnYcst2.zDWsfFRp(fragmentActivityRequireActivity2, "event: bank screen toolbar close button pressed || action: dismissingBottomSheet || data:: isBankTransferFlow: " + mY3jR.qLLw0g());
            xdu68("cross_clicked");
            return;
        }
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Dk.AAnYcst aAnYcst3 = Dk.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivityRequireActivity3);
        aAnYcst3.zDWsfFRp(fragmentActivityRequireActivity3, "event: bank screen toolbar button pressed || action: checkForNoAccountCaution || data:: isBankTransferFlow: " + mY3jR.qLLw0g());
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel2 = this.bankViewModel;
        if (upiPluginBankLAPViewModel2 != null) {
            UpiPluginBankLAPViewModel.vZ7b2(upiPluginBankLAPViewModel2, false, 1, null);
        }
    }

    public final void xdu68(String closingAction) {
        this.dismissReason = closingAction;
        try {
            requireActivity().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    JQAVH.cHqesYC(this.njNibPNp);
                }
            });
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("UPI", "Exception is " + e10.getMessage());
        }
    }

    public final void y2LsG(net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR backState, int typeBack) {
        Objects.toString(backState);
        if (Intrinsics.areEqual(backState, net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR.RFQ3AA8.eszJ2B0a)) {
            awwDYus();
        } else if (Intrinsics.areEqual(backState, net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR.AAnYcst.eszJ2B0a)) {
            nZA6mbkU(typeBack);
        } else if (Intrinsics.areEqual(backState, net.one97.paytm.pluginupi.selectbank.viewmodel.MY3jR.LNd998w.eszJ2B0a)) {
            sxFvHXY(typeBack);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        p394mp.RkdvoZ rkdvoZ;
        RelativeLayout relativeLayout;
        RelativeLayout root;
        UpiPluginBankLAPViewModel upiPluginBankLAPViewModel;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        p688wj.O5Z56VT6 o5z56vt6 = p688wj.O5Z56VT6.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivityRequireActivity);
        p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
        p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.OpenScreen;
        p688wj.SFMiYa sFMiYa = p688wj.SFMiYa.ACCOUNT_PROVIDER;
        o5z56vt6.eLbhX59K(fragmentActivityRequireActivity, hicDZW, gU39Hcg, sFMiYa.getScreenName() + "#BankLAPBottomSheetFragment", p688wj.N1vNRFSd.SUCCESS, new p688wj.VVpVRy(sFMiYa, "BankLAPBottomSheetFragment#onCreateView"), null);
        Ak.MY3jR mY3jREszJ2B0a = Ak.MY3jR.eLbhX59K.eszJ2B0a(fragmentActivityRequireActivity);
        String localClassName = fragmentActivityRequireActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8 rfq3aa8 = new net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8(fragmentActivityRequireActivity, mY3jREszJ2B0a, localClassName);
        String localClassName2 = fragmentActivityRequireActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
        this.bankViewModel = (UpiPluginBankLAPViewModel) new KpPYc30(fragmentActivityRequireActivity, new Hk.MY3jR(rfq3aa8, new net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd(fragmentActivityRequireActivity, mY3jREszJ2B0a, localClassName2), mY3jREszJ2B0a)).eszJ2B0a(UpiPluginBankLAPViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null && (upiPluginBankLAPViewModel = this.bankViewModel) != null) {
            upiPluginBankLAPViewModel.rGuJugJ(arguments);
        }
        if (Dk.MY3jR.eszJ2B0a.qLLw0g()) {
            Qq2TyU2J.eszJ2B0a(getActivity(), "to_bank", "bank_ifsc_loaded", p497q7.SFMiYa.FILTER_TYPE_SLIDER, fsCaRAQgJwKsm.rzxgsoOTRYWtiKv, "/mt_p2p_bank_ifsc", fsCaRAQgJwKsm.rzxgsoOTRYWtiKv);
        }
        View viewInflate = inflater.inflate(p363lp.XbU7b.upi_plugin_bank_lap_bottomsheet_fragment, container, false);
        p394mp.AliKj1I aliKj1IEszJ2B0a = p394mp.AliKj1I.eszJ2B0a(viewInflate);
        this.binding = aliKj1IEszJ2B0a;
        if (aliKj1IEszJ2B0a != null && (root = aliKj1IEszJ2B0a.getRoot()) != null) {
            root.setBackgroundResource(p363lp.LNd998w.bg_rounded_top_ultra_radius_16dp);
        }
        p394mp.AliKj1I aliKj1I = this.binding;
        if (aliKj1I != null && (rkdvoZ = aliKj1I.pz7TsV) != null && (relativeLayout = rkdvoZ.xINpNt2d) != null) {
            relativeLayout.setBackgroundResource(p363lp.LNd998w.upi_lap_search_round_corner_grey_border_surface_2);
        }
        dtqdTx();
        k5jtefQd("event: fragment loaded");
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public final /* synthetic */ p394mp.RkdvoZ njNibPNp;
        public final /* synthetic */ JQAVH vo5p9AUA;

        public RFQ3AA8(p394mp.RkdvoZ rkdvoZ, JQAVH jqavh) {
            this.njNibPNp = rkdvoZ;
            this.vo5p9AUA = jqavh;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            String string;
            if (charSequence == null || charSequence.length() == 0) {
                ImageView ivSearchClearIcon = this.njNibPNp.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(ivSearchClearIcon, "ivSearchClearIcon");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(ivSearchClearIcon);
                this.vo5p9AUA.eYV4OT();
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
