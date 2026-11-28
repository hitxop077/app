package net.one97.paytm.phoenix.RevokeConsent;

import Li.NUIvmoc;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.H8UuVVi;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.ui.PhoenixContainerActivity;
import net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel;
import net.one97.paytm.phoenix.util.AL02fFI;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00062"}, d2 = {"Lnet/one97/paytm/phoenix/RevokeConsent/AAnYcst;", "Lsd/GU39Hcg;", "<init>", "()V", "", "oXxpXY", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroy", "onPause", "LLi/NUIvmoc;", "njNibPNp", "LLi/NUIvmoc;", "binding", "", "kotlin.jvm.PlatformType", "vo5p9AUA", "Ljava/lang/String;", "logTag", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivity$AAnYcst;", "gmzPK", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivity$AAnYcst;", "callback", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "zYD7SXW6", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "phoenixContainerActivityViewModel", "Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "xINpNt2d", "Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "dxmdhl6", "()Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "setData", "(Lnet/one97/paytm/phoenix/analytics/W7Cnq5;)V", "data", "fdmP9GD", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends p562sd.GU39Hcg {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PhoenixContainerActivity.AAnYcst callback;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public NUIvmoc binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String logTag = AAnYcst.class.getSimpleName();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.analytics.W7Cnq5 data;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.RevokeConsent.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1818AAnYcst extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C1818AAnYcst(Continuation<? super C1818AAnYcst> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(AAnYcst aAnYcst, View view) {
            Resources resources;
            if (!PhoenixCommonUtils.eszJ2B0a.gbFHS2(aAnYcst.getActivity())) {
                FragmentActivity activity = aAnYcst.getActivity();
                FragmentActivity activity2 = aAnYcst.getActivity();
                Toast.makeText(activity, (activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(XR9Xco.jr_mini_apps_no_internet_connectivity), 1).show();
                return;
            }
            PhoenixContainerActivity.AAnYcst aAnYcst2 = aAnYcst.callback;
            if (aAnYcst2 != null) {
                aAnYcst2.aXYSYCVY();
            }
            Dialog dialog = aAnYcst.getDialog();
            if (dialog != null) {
                Si.MY3jR.aXYSYCVY(dialog, aAnYcst.getActivity());
            }
            net.one97.paytm.phoenix.analytics.W7Cnq5 data = aAnYcst.getData();
            if (data != null) {
                data.aXYSYCVY("Logout Tapped");
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = aAnYcst.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel != null) {
                phoenixContainerActivityViewModel.rOicYIrx(aAnYcst.getData());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(AAnYcst aAnYcst, View view) {
            PhoenixContainerActivity.AAnYcst aAnYcst2 = aAnYcst.callback;
            if (aAnYcst2 != null) {
                aAnYcst2.eszJ2B0a();
            }
            Dialog dialog = aAnYcst.getDialog();
            if (dialog != null) {
                Si.MY3jR.aXYSYCVY(dialog, aAnYcst.getActivity());
            }
            net.one97.paytm.phoenix.analytics.W7Cnq5 data = aAnYcst.getData();
            if (data != null) {
                data.aXYSYCVY("Cancel Tapped");
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = aAnYcst.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel != null) {
                phoenixContainerActivityViewModel.rOicYIrx(aAnYcst.getData());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1818AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:104:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:107:0x0205  */
        /* JADX WARN: Code duplicated, block: B:110:0x020b  */
        /* JADX WARN: Code duplicated, block: B:111:0x0210  */
        /* JADX WARN: Code duplicated, block: B:112:0x0212 A[PHI: r1 r8 r9 r10 r11
  0x0212: PHI (r1v57 int) = (r1v53 int), (r1v61 int) binds: [B:111:0x0210, B:109:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0212: PHI (r8v16 java.lang.Object[]) = (r8v15 java.lang.Object[]), (r8v19 java.lang.Object[]) binds: [B:111:0x0210, B:109:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0212: PHI (r9v6 net.one97.paytm.design.element.PaytmTextView) = (r9v5 net.one97.paytm.design.element.PaytmTextView), (r9v8 net.one97.paytm.design.element.PaytmTextView) binds: [B:111:0x0210, B:109:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0212: PHI (r10v2 java.lang.Object[]) = (r10v0 java.lang.Object[]), (r10v4 java.lang.Object[]) binds: [B:111:0x0210, B:109:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0212: PHI (r11v3 java.lang.String) = (r11v1 java.lang.String), (r11v5 java.lang.String) binds: [B:111:0x0210, B:109:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:115:0x022c  */
        /* JADX WARN: Code duplicated, block: B:123:0x0244  */
        /* JADX WARN: Code duplicated, block: B:126:0x0256  */
        /* JADX WARN: Code duplicated, block: B:129:0x026b  */
        /* JADX WARN: Code duplicated, block: B:132:0x0272  */
        /* JADX WARN: Code duplicated, block: B:133:0x0277  */
        /* JADX WARN: Code duplicated, block: B:134:0x0279  */
        /* JADX WARN: Code duplicated, block: B:137:0x028f  */
        /* JADX WARN: Code duplicated, block: B:139:0x0297  */
        /* JADX WARN: Code duplicated, block: B:143:0x02a5  */
        /* JADX WARN: Code duplicated, block: B:146:0x02ae  */
        /* JADX WARN: Code duplicated, block: B:149:0x02be  */
        /* JADX WARN: Code duplicated, block: B:152:0x02cb  */
        /* JADX WARN: Code duplicated, block: B:155:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:163:0x02fe  */
        /* JADX WARN: Code duplicated, block: B:166:0x030c  */
        /* JADX WARN: Code duplicated, block: B:169:0x0319  */
        /* JADX WARN: Code duplicated, block: B:173:0x0334  */
        /* JADX WARN: Code duplicated, block: B:176:0x034c  */
        /* JADX WARN: Code duplicated, block: B:177:0x0350  */
        /* JADX WARN: Code duplicated, block: B:25:0x00cc A[PHI: r1
  0x00cc: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v8 java.lang.String), (r1v8 java.lang.String) binds: [B:16:0x00b1, B:21:0x00c1, B:23:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:28:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ee A[PHI: r1 r8
  0x00ee: PHI (r1v12 java.lang.String) = (r1v7 java.lang.String), (r1v16 java.lang.String) binds: [B:27:0x00d4, B:32:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x00ee: PHI (r8v7 java.lang.String) = (r8v5 java.lang.String), (r8v9 java.lang.String) binds: [B:27:0x00d4, B:32:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:40:0x010b  */
        /* JADX WARN: Code duplicated, block: B:43:0x0110  */
        /* JADX WARN: Code duplicated, block: B:47:0x0118 A[PHI: r9
  0x0118: PHI (r9v3 net.one97.paytm.phoenix.analytics.W7Cnq5) = (r9v2 net.one97.paytm.phoenix.analytics.W7Cnq5), (r9v4 net.one97.paytm.phoenix.analytics.W7Cnq5) binds: [B:36:0x00fa, B:46:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:50:0x0126  */
        /* JADX WARN: Code duplicated, block: B:58:0x0140 A[PHI: r1
  0x0140: PHI (r1v25 net.one97.paytm.phoenix.analytics.W7Cnq5) = 
  (r1v21 net.one97.paytm.phoenix.analytics.W7Cnq5)
  (r1v28 net.one97.paytm.phoenix.analytics.W7Cnq5)
  (r1v28 net.one97.paytm.phoenix.analytics.W7Cnq5)
 binds: [B:49:0x0124, B:54:0x0137, B:56:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:61:0x014d  */
        /* JADX WARN: Code duplicated, block: B:69:0x0167 A[PHI: r1
  0x0167: PHI (r1v31 net.one97.paytm.phoenix.analytics.W7Cnq5) = 
  (r1v27 net.one97.paytm.phoenix.analytics.W7Cnq5)
  (r1v34 net.one97.paytm.phoenix.analytics.W7Cnq5)
  (r1v34 net.one97.paytm.phoenix.analytics.W7Cnq5)
 binds: [B:60:0x014b, B:65:0x015e, B:67:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:72:0x0174  */
        /* JADX WARN: Code duplicated, block: B:78:0x018c A[PHI: r1
  0x018c: PHI (r1v37 net.one97.paytm.phoenix.analytics.W7Cnq5) = (r1v33 net.one97.paytm.phoenix.analytics.W7Cnq5), (r1v40 net.one97.paytm.phoenix.analytics.W7Cnq5) binds: [B:71:0x0172, B:76:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:81:0x019c  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:90:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:92:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:98:0x01d4  */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x00bb, code lost:
        
            if (r13 == r0) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00e1, code lost:
        
            if (r13 == r0) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0131, code lost:
        
            if (r13 == r0) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0158, code lost:
        
            if (r13 == r0) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x017f, code lost:
        
            if (r13 == r0) goto L128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x01a7, code lost:
        
            if (r13 == r0) goto L128;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 888
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.RevokeConsent.AAnYcst.C1818AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1818AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.RevokeConsent.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(PhoenixContainerActivity.AAnYcst aAnYcst) {
            AAnYcst aAnYcst2 = new AAnYcst();
            aAnYcst2.callback = aAnYcst;
            return aAnYcst2;
        }

        public Companion() {
        }
    }

    private final void oXxpXY() {
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new C1818AAnYcst(null), 3, null);
    }

    /* JADX INFO: renamed from: dxmdhl6, reason: from getter */
    public final net.one97.paytm.phoenix.analytics.W7Cnq5 getData() {
        return this.data;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, H8UuVVi.DialogTheme_transparent);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String logTag = this.logTag;
        Intrinsics.checkNotNullExpressionValue(logTag, "logTag");
        ycaGN.eszJ2B0a(logTag, "onCreateView");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        NUIvmoc nUIvmocELbhX59K = NUIvmoc.eLbhX59K(inflater.cloneInContext(AL02fFI.eszJ2B0a(contextRequireContext, Uc.AAnYcst.osx7Pl0E(contextRequireContext2))), container, false);
        this.binding = nUIvmocELbhX59K;
        if (nUIvmocELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmocELbhX59K = null;
        }
        return nUIvmocELbhX59K.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String logTag = this.logTag;
        Intrinsics.checkNotNullExpressionValue(logTag, "logTag");
        ycaGN.eszJ2B0a(logTag, "onDestroy");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String logTag = this.logTag;
        Intrinsics.checkNotNullExpressionValue(logTag, "logTag");
        ycaGN.eszJ2B0a(logTag, "onPause");
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String logTag = this.logTag;
        Intrinsics.checkNotNullExpressionValue(logTag, "logTag");
        ycaGN.eszJ2B0a(logTag, "onResume");
        super.onResume();
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float fWidth = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels).width() * (90 / 100);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout((int) fWidth, -2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String logTag = this.logTag;
        Intrinsics.checkNotNullExpressionValue(logTag, "logTag");
        ycaGN.eszJ2B0a(logTag, "onViewCreated");
        oXxpXY();
    }
}
