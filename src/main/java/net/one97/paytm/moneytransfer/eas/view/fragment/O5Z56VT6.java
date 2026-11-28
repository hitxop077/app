package net.one97.paytm.moneytransfer.eas.view.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.navigation.internal.BX.meAnPBps;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.EasAlertBottomSheetUiModel;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.MetaData;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.StripData;
import net.one97.paytm.moneytransfer.eas.viewmodel.AlertBottomSheetViewModel;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class O5Z56VT6 extends p562sd.W7Cnq5 {
    public static final MY3jR cOkM2 = new MY3jR(null);
    public static final int sRtu3PUY = 8;
    public boolean bBHqyf;
    public final Lazy ca3iT;
    public final Lazy dNE3s;
    public final Lazy fdmP9GD;
    public final Lazy gmzPK;
    public final Lazy i2VlO;
    public net.one97.paytm.moneytransfer.databinding.XbU7b njNibPNp;
    public final Lazy pz7TsV;
    public final Lazy vo5p9AUA;
    public final Lazy vskcqLTQ;
    public final Lazy xINpNt2d;
    public boolean xnFvJEz;
    public final Lazy zYD7SXW6;
    public IDClkQ0 zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[We.AAnYcst.values().length];
            try {
                iArr[We.AAnYcst.YELLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[We.AAnYcst.BLUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 aXYSYCVY(EasAlertBottomSheetUiModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            O5Z56VT6 o5z56vt6 = new O5Z56VT6(null);
            Bundle bundle = new Bundle();
            bundle.putParcelable("alertBottomSheetData", data);
            o5z56vt6.setArguments(bundle);
            return o5z56vt6;
        }

        public MY3jR() {
        }

        public final void eLbhX59K(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ AlertBottomSheetButton $alertBottomSheetButtonData;
        final /* synthetic */ String $positionName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AlertBottomSheetButton alertBottomSheetButton, String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$alertBottomSheetButtonData = alertBottomSheetButton;
            this.$positionName = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(O5Z56VT6 o5z56vt6, Bundle bundle) {
            o5z56vt6.r3XKhbvb("alertBottomSheetResultApi", bundle, "cta_click");
            if (o5z56vt6.isAdded()) {
                o5z56vt6.dismissNow();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O5Z56VT6.this.new RFQ3AA8(this.$alertBottomSheetButtonData, this.$positionName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String action;
            String deeplink;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            O5Z56VT6.this.xnFvJEz = true;
            final Bundle bundle = new Bundle();
            AlertBottomSheetButton alertBottomSheetButton = this.$alertBottomSheetButtonData;
            String str = this.$positionName;
            if (!Intrinsics.areEqual(alertBottomSheetButton.getAction(), meAnPBps.YiKNqk) && (deeplink = alertBottomSheetButton.getDeeplink()) != null && deeplink.length() != 0) {
                action = "deeplink";
            } else {
                action = alertBottomSheetButton.getAction();
            }
            bundle.putString("clickedOn", action);
            bundle.putString("positionName", str);
            bundle.putSerializable("ctaItem", alertBottomSheetButton);
            View view = O5Z56VT6.this.getView();
            if (view != null) {
                final O5Z56VT6 o5z56vt6 = O5Z56VT6.this;
                Boxing.boxBoolean(view.post(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.AXWzg4r
                    @Override // java.lang.Runnable
                    public final void run() {
                        O5Z56VT6.RFQ3AA8.invokeSuspend$lambda$1(o5z56vt6, bundle);
                    }
                }));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    public /* synthetic */ O5Z56VT6(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void aIDER() {
        l67YuttP().pYrsb();
        Bundle arguments = getArguments();
        EasAlertBottomSheetUiModel easAlertBottomSheetUiModel = arguments != null ? (EasAlertBottomSheetUiModel) arguments.getParcelable("alertBottomSheetData") : null;
        if (easAlertBottomSheetUiModel == null) {
            verQq("EasAlertBottomSheetUiModel data is null");
            return;
        }
        hKDYFgjB(easAlertBottomSheetUiModel.getShowStrip(), easAlertBottomSheetUiModel.getStripData());
        ExtensionsKt.mK94T(b2Rm3GCi(), easAlertBottomSheetUiModel.getTitle());
        Context context = getContext();
        if (context != null) {
            yuVF0a(context, easAlertBottomSheetUiModel.getMessage(), easAlertBottomSheetUiModel.getMetaData());
        }
        zqnm7T(easAlertBottomSheetUiModel.getShowCloseBtn());
        o5jRF(easAlertBottomSheetUiModel.getShowTimer(), easAlertBottomSheetUiModel.getTimerEpoc());
        if (easAlertBottomSheetUiModel.getBtnCtas() == null || easAlertBottomSheetUiModel.getBtnCtas().isEmpty()) {
            return;
        }
        int i10 = 1;
        for (AlertBottomSheetButton alertBottomSheetButton : easAlertBottomSheetUiModel.getBtnCtas()) {
            bPMWP(alertBottomSheetButton, aDAs2Wj(alertBottomSheetButton, l67YuttP().ueK9oLv(i10)));
            i10++;
        }
    }

    private final TextView b2Rm3GCi() {
        return (TextView) this.vo5p9AUA.getValue();
    }

    public static final TextView bbm3Ae8Q(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.vo5p9AUA;
    }

    public static final Group bnJzqfq(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.vskcqLTQ;
    }

    public static final Unit eeNMl(O5Z56VT6 o5z56vt6, AlertBottomSheetButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        o5z56vt6.aDAs2Wj(button, o5z56vt6.l67YuttP().ueK9oLv(99)).invoke();
        return Unit.INSTANCE;
    }

    public static final void gPR8wSDL(final O5Z56VT6 o5z56vt6, View view) {
        cOkM2.eLbhX59K("close btn clicked");
        o5z56vt6.xnFvJEz = true;
        View view2 = o5z56vt6.getView();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    O5Z56VT6.kNsovV(this.njNibPNp);
                }
            });
        }
    }

    public static final void hTBFqFPh(O5Z56VT6 o5z56vt6) {
        o5z56vt6.r3XKhbvb("alertBottomSheetResultApi", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "alert_sheet_timer_finished")), "timer_finished");
        if (o5z56vt6.isAdded()) {
            o5z56vt6.dismissNow();
        }
    }

    private final TextView iQdQxA() {
        return (TextView) this.gmzPK.getValue();
    }

    public static final TextView jMuFaJ(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.xnFvJEz;
    }

    public static final LinearLayout k5jtefQd(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.zYD7SXW6;
    }

    public static final void kNsovV(O5Z56VT6 o5z56vt6) {
        o5z56vt6.r3XKhbvb("alertBottomSheetResultApi", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "alert_sheet_close_btn")), SFConstants.CLOSE_BUTTON);
        if (o5z56vt6.isAdded()) {
            o5z56vt6.dismissNow();
        }
    }

    public static final Unit l9JoL(final O5Z56VT6 o5z56vt6, Pair pair) {
        String str = (String) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        ExtensionsKt.mK94T(o5z56vt6.xUx1Ru(), str);
        if (zBooleanValue) {
            o5z56vt6.xnFvJEz = true;
            View view = o5z56vt6.getView();
            if (view != null) {
                view.post(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.GU39Hcg
                    @Override // java.lang.Runnable
                    public final void run() {
                        O5Z56VT6.hTBFqFPh(this.njNibPNp);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static final TextView lJbmTkk(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.sRtu3PUY;
    }

    public static final void nixfT0(O5Z56VT6 o5z56vt6, DialogInterface dialogInterface) {
        if (o5z56vt6.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                frameLayout.setBackgroundColor(o5z56vt6.getResources().getColor(net.one97.paytm.moneytransfer.VI3TfJlk.transparent));
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setHideable(false);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                bottomSheetBehaviorFrom.setDraggable(false);
            }
        }
    }

    public static final ImageView oTNo2(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.xINpNt2d;
    }

    public static final ConstraintLayout qCGxj(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.bBHqyf;
    }

    public static final void rVUZ0kT(Function0 function0, View view) {
        function0.invoke();
    }

    public static final TextView yx4qN1St(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.i2VlO;
    }

    public static final Unit zHXKq7(AlertBottomSheetButton alertBottomSheetButton, O5Z56VT6 o5z56vt6, String str) {
        cOkM2.eLbhX59K("Button clicked: " + alertBottomSheetButton.getText());
        IDClkQ0 iDClkQ0 = o5z56vt6.zigsCJW;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        o5z56vt6.zigsCJW = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(o5z56vt6), null, null, o5z56vt6.new RFQ3AA8(alertBottomSheetButton, str, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final ImageView zLvhw(O5Z56VT6 o5z56vt6) {
        net.one97.paytm.moneytransfer.databinding.XbU7b xbU7b = o5z56vt6.njNibPNp;
        if (xbU7b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7b = null;
        }
        return xbU7b.pz7TsV;
    }

    public final Function0 aDAs2Wj(final AlertBottomSheetButton alertBottomSheetButton, final String str) {
        return new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.zHXKq7(alertBottomSheetButton, this, str);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    public final void bPMWP(AlertBottomSheetButton alertBottomSheetButton, final Function0 function0) {
        Integer num;
        String text = alertBottomSheetButton.getText();
        if (text == null || StringsKt.isBlank(text)) {
            return;
        }
        String style = alertBottomSheetButton.getStyle();
        Integer numValueOf = null;
        if (style != null) {
            switch (style) {
                case "template_blue_with_secure_icon":
                    num = 0;
                    break;
                case "template_white":
                    num = 1;
                    break;
                case "template_blue_with_bell_icon":
                case "template_blue":
                case "template_blue_icon":
                    num = 0;
                    break;
                case "template_blue_text_only":
                    num = 2;
                    break;
                default:
                    num = null;
                    break;
            }
        } else {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            String style2 = alertBottomSheetButton.getStyle();
            if (Intrinsics.areEqual(style2, "template_blue_with_bell_icon")) {
                numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.icon_glyph_bell_main);
            } else if (Intrinsics.areEqual(style2, "template_blue_with_secure_icon")) {
                numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.security_shield);
            }
            Context context = getContext();
            if (context != null) {
                PaytmButtonV3 paytmButtonV3 = new PaytmButtonV3(context, null, 0, 6, null);
                paytmButtonV3.setButtonStyle(iIntValue, 0, numValueOf != null ? 0 : 2, true);
                if (numValueOf != null) {
                    paytmButtonV3.setIcon(z6zhp7pd.GU39Hcg.ivfTYNl(context.getResources(), numValueOf.intValue(), context.getTheme()));
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                paytmButtonV3.setText(alertBottomSheetButton.getText());
                if (this.bBHqyf) {
                    layoutParams.setMargins(0, (int) paytmButtonV3.getResources().getDimension(net.one97.paytm.moneytransfer.Gyx10a.dimen_12dp), 0, 0);
                }
                paytmButtonV3.setLayoutParams(layoutParams);
                paytmButtonV3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.W7Cnq5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        O5Z56VT6.rVUZ0kT(function0, view);
                    }
                });
                this.bBHqyf = true;
                dtqdTx().addView(paytmButtonV3);
            }
        }
    }

    public final LinearLayout dtqdTx() {
        return (LinearLayout) this.i2VlO.getValue();
    }

    public final ConstraintLayout eLTtT() {
        return (ConstraintLayout) this.pz7TsV.getValue();
    }

    public final Group egPsQi() {
        return (Group) this.fdmP9GD.getValue();
    }

    public final void hKDYFgjB(boolean z10, StripData stripData) {
        Pair pair;
        if (!z10 || stripData == null) {
            Je.LNd998w.eLbhX59K(egPsQi());
            cOkM2.eLbhX59K("Strip data is null or showStrip is false");
            return;
        }
        We.AAnYcst type = stripData.getType();
        int i10 = type == null ? -1 : AAnYcst.eszJ2B0a[type.ordinal()];
        if (i10 != 1) {
            pair = i10 != 2 ? new Pair(null, null) : new Pair(Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.blue_gradiant_strip), Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.icon_flat_paytm_assit));
        } else {
            pair = new Pair(Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.yellow_gradiant_strip), Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.icon_flat_exclamation_circle));
        }
        Integer num = (Integer) pair.component1();
        Integer num2 = (Integer) pair.component2();
        if (num == null || num2 == null) {
            Je.LNd998w.eLbhX59K(egPsQi());
            cOkM2.eLbhX59K("background or logo is null");
        } else {
            ii763sXT().setBackgroundResource(num.intValue());
            ExtensionsKt.rtsRj(ujRx4Hw0(), num2.intValue());
            ExtensionsKt.mK94T(ujRx4Hw0(), stripData.getText());
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(egPsQi());
        }
    }

    public final ImageView ii763sXT() {
        return (ImageView) this.xINpNt2d.getValue();
    }

    public final AlertBottomSheetViewModel l67YuttP() {
        return (AlertBottomSheetViewModel) this.ca3iT.getValue();
    }

    public final void o5jRF(boolean z10, Long l10) {
        if (!z10 || l10 == null) {
            Je.LNd998w.eLbhX59K(eLTtT());
            return;
        }
        long jLongValue = (l10.longValue() * ((long) 1000)) - System.currentTimeMillis();
        if (jLongValue <= 0) {
            Je.LNd998w.eLbhX59K(eLTtT());
            return;
        }
        l67YuttP().n40GqHTQ().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return O5Z56VT6.l9JoL(this.njNibPNp, (Pair) obj);
            }
        }));
        l67YuttP().hk3cm(jLongValue);
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(eLTtT());
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.VVpVRy
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                O5Z56VT6.nixfT0(this.eszJ2B0a, dialogInterface);
            }
        });
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        bottomSheetDialog.setCancelable(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.fragment_eas_alert_bottomsheet, viewGroup, false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(3);
        }
        this.njNibPNp = net.one97.paytm.moneytransfer.databinding.XbU7b.eszJ2B0a(viewInflate);
        aIDER();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        l67YuttP().p5ixf7A();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.xnFvJEz) {
            return;
        }
        cOkM2.eLbhX59K("alert bottom sheet - onDismiss");
        r3XKhbvb("alertBottomSheetResultApi", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "alert_sheet_dismissed")), "dismissed");
    }

    public final void r3XKhbvb(String str, Bundle bundle, String str2) {
        if (isAdded()) {
            androidx.fragment.app.H8UuVVi.eszJ2B0a(this, str, bundle);
            return;
        }
        cOkM2.eLbhX59K("Skip result (" + str2 + "): fragment not added");
    }

    public final TextView ujRx4Hw0() {
        return (TextView) this.zYD7SXW6.getValue();
    }

    public final void verQq(String str) {
        cOkM2.eLbhX59K(str);
        dismiss();
    }

    public final ImageView wfoNLtWI() {
        return (ImageView) this.vskcqLTQ.getValue();
    }

    public final TextView xUx1Ru() {
        return (TextView) this.dNE3s.getValue();
    }

    public final void yuVF0a(Context context, String str, MetaData metaData) {
        SpannableStringBuilder spannableStringBuilderI8UtiT = l67YuttP().i8UtiT(context, str, metaData != null ? metaData.getBalance() : null, metaData != null ? metaData.getEnterAmount() : null, new Function1() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return O5Z56VT6.eeNMl(this.njNibPNp, (AlertBottomSheetButton) obj);
            }
        });
        if (spannableStringBuilderI8UtiT == null) {
            Je.LNd998w.eLbhX59K(iQdQxA());
            return;
        }
        iQdQxA().setText(spannableStringBuilderI8UtiT);
        iQdQxA().setMovementMethod(LinkMovementMethod.getInstance());
        iQdQxA().setClickable(true);
        iQdQxA().setFocusable(true);
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(iQdQxA());
    }

    public final void zqnm7T(boolean z10) {
        if (!z10) {
            Je.LNd998w.eLbhX59K(wfoNLtWI());
        } else {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(wfoNLtWI());
            wfoNLtWI().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    O5Z56VT6.gPR8wSDL(this.njNibPNp, view);
                }
            });
        }
    }

    public O5Z56VT6() {
        this.vo5p9AUA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.lJbmTkk(this.njNibPNp);
            }
        });
        this.gmzPK = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.bbm3Ae8Q(this.njNibPNp);
            }
        });
        this.zYD7SXW6 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.yx4qN1St(this.njNibPNp);
            }
        });
        this.xINpNt2d = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.zLvhw(this.njNibPNp);
            }
        });
        this.fdmP9GD = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.bnJzqfq(this.njNibPNp);
            }
        });
        this.vskcqLTQ = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.oTNo2(this.njNibPNp);
            }
        });
        this.pz7TsV = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.qCGxj(this.njNibPNp);
            }
        });
        this.dNE3s = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.jMuFaJ(this.njNibPNp);
            }
        });
        this.i2VlO = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.k5jtefQd(this.njNibPNp);
            }
        });
        this.ca3iT = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(AlertBottomSheetViewModel.class), new N1vNRFSd(this), new XbU7b(null, this), new W7Cnq5(this));
    }
}
