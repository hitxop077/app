package net.one97.paytm.postpaymentsdk.sprint;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.PlatformContextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/sprint/O5Z56VT6;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "fNlKEW8", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "njNibPNp", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "model", "vo5p9AUA", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O5Z56VT6 extends p562sd.HicDZW {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SprintModelParcelable model;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ KFunction vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ O5Z56VT6 njNibPNp;
            public final /* synthetic */ KFunction vo5p9AUA;

            public MY3jR(O5Z56VT6 o5z56vt6, KFunction kFunction) {
                this.njNibPNp = o5z56vt6;
                this.vo5p9AUA = kFunction;
            }

            public static final boolean eLbhX59K(KFunction kFunction, Action action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (!(action instanceof Action.GoBack)) {
                    return false;
                }
                ((Function0) kFunction).invoke();
                return true;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(773104484, i10, -1, "net.one97.paytm.postpaymentsdk.sprint.PostPaymentTransparentSprintEmbedFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (PostPaymentTransparentSprintEmbedFragment.kt:56)");
                }
                SprintModelParcelable sprintModelParcelable = this.njNibPNp.model;
                SprintModel sprintModel = sprintModelParcelable != null ? sprintModelParcelable.toSprintModel() : null;
                if (sprintModel != null) {
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    Function0 function0 = (Function0) this.vo5p9AUA;
                    sFMiYa.rJCQt16(2039455907);
                    boolean zMTWLV = sFMiYa.mTWLV(this.vo5p9AUA);
                    final KFunction kFunction = this.vo5p9AUA;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.sprint.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(O5Z56VT6.AAnYcst.MY3jR.eLbhX59K(kFunction, (Action) obj));
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    sFMiYa.uYRSwDm();
                    Bv3FS.yxejkub(sprintModel, jqavhOZ7qYn, function0, (Function1) objSgXstV, null, null, null, sFMiYa, SprintModel.$stable | 48, 112);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(KFunction kFunction) {
            this.vo5p9AUA = kFunction;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2007986212, i10, -1, "net.one97.paytm.postpaymentsdk.sprint.PostPaymentTransparentSprintEmbedFragment.onCreateView.<anonymous>.<anonymous> (PostPaymentTransparentSprintEmbedFragment.kt:54)");
            }
            FragmentActivity activity = O5Z56VT6.this.getActivity();
            if (activity == null) {
                activity = null;
            }
            LksRT6.eszJ2B0a(PlatformContextKt.getLocalFragmentActivity().zDWsfFRp(activity), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(773104484, true, new MY3jR(O5Z56VT6.this, this.vo5p9AUA), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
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

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.sprint.O5Z56VT6$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 eszJ2B0a(SprintModelParcelable model) {
            Intrinsics.checkNotNullParameter(model, "model");
            O5Z56VT6 o5z56vt6 = new O5Z56VT6();
            Bundle bundle = new Bundle();
            bundle.putParcelable("post_payment_sprint_model", model);
            o5z56vt6.setArguments(bundle);
            return o5z56vt6;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function0 {
        public RFQ3AA8(Object obj) {
            super(0, obj, O5Z56VT6.class, "dismissParentBottomSheet", "dismissParentBottomSheet()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1988invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1988invoke() {
            ((O5Z56VT6) this.receiver).fNlKEW8();
        }
    }

    public final void fNlKEW8() {
        Fragment parentFragment = getParentFragment();
        com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa8 = parentFragment instanceof com.google.android.material.bottomsheet.RFQ3AA8 ? (com.google.android.material.bottomsheet.RFQ3AA8) parentFragment : null;
        if (rfq3aa8 != null) {
            rfq3aa8.dismissAllowingStateLoss();
            return;
        }
        Function0 function0EszJ2B0a = NUIvmoc.eszJ2B0a.eszJ2B0a();
        if (function0EszJ2B0a != null) {
            function0EszJ2B0a.invoke();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!SprintSDK.INSTANCE.isInitialized()) {
            throw new IllegalArgumentException("SprintSDK must be initialized before using PostPaymentTransparentSprintEmbedFragment.");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.model = arguments != null ? (SprintModelParcelable) arguments.getParcelable("post_payment_sprint_model") : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setBackgroundColor(0);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(2007986212, true, new AAnYcst(rfq3aa8)));
        return composeView;
    }
}
