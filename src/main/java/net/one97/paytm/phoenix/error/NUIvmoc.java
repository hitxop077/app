package net.one97.paytm.phoenix.error;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.H8UuVVi;
import net.one97.paytm.phoenix.util.AL02fFI;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010 \u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lnet/one97/paytm/phoenix/error/NUIvmoc;", "Lsd/W7Cnq5;", "<init>", "()V", "", "zQo6G", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "LLi/XbU7b;", "njNibPNp", "LLi/XbU7b;", "oXxpXY", "()LLi/XbU7b;", "tGEOvI2", "(LLi/XbU7b;)V", "getBinding$phoenix_release$annotations", "binding", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "vo5p9AUA", "Lkotlin/Lazy;", "oBgel", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "gmzPK", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NUIvmoc extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.XbU7b binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy phoenixViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.zECWbFJ(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.error.NUIvmoc$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NUIvmoc eszJ2B0a(Integer num, String str, String str2) {
            NUIvmoc nUIvmoc = new NUIvmoc();
            Bundle bundle = new Bundle();
            if (num != null) {
                bundle.putInt("webViewErrorCode", num.intValue());
            }
            if (str != null) {
                bundle.putString("webViewErrorDescription", str);
            }
            if (str2 != null) {
                bundle.putString("errorOccurredOnWhichUrl", str2);
            }
            nUIvmoc.setArguments(bundle);
            return nUIvmoc;
        }

        public Companion() {
        }
    }

    public static final void ncaY0ovd(NUIvmoc nUIvmoc, View view) {
        nUIvmoc.dismiss();
        nUIvmoc.oBgel().allowToProceedAfterErrorBottomSheet(true);
        PhoenixViewModel phoenixViewModelOBgel = nUIvmoc.oBgel();
        net.one97.paytm.phoenix.analytics.RFQ3AA8 rfq3aa8 = new net.one97.paytm.phoenix.analytics.RFQ3AA8("Ssl_Error");
        Bundle arguments = nUIvmoc.getArguments();
        rfq3aa8.q1ORKN(arguments != null ? Integer.valueOf(arguments.getInt("webViewErrorCode")) : null);
        Bundle arguments2 = nUIvmoc.getArguments();
        rfq3aa8.uTIfLNK0(arguments2 != null ? arguments2.getString("webViewErrorDescription") : null);
        Bundle arguments3 = nUIvmoc.getArguments();
        rfq3aa8.zPJpxWz(arguments3 != null ? arguments3.getString("errorOccurredOnWhichUrl") : null);
        phoenixViewModelOBgel.proceedToErrorBottomSheetYesSelectedPulseEvent(rfq3aa8);
    }

    private final PhoenixViewModel oBgel() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    public static final void yhZm6(NUIvmoc nUIvmoc, View view) {
        nUIvmoc.dismiss();
        nUIvmoc.oBgel().allowToProceedAfterErrorBottomSheet(false);
        PhoenixViewModel phoenixViewModelOBgel = nUIvmoc.oBgel();
        net.one97.paytm.phoenix.analytics.RFQ3AA8 rfq3aa8 = new net.one97.paytm.phoenix.analytics.RFQ3AA8("Ssl_Error");
        Bundle arguments = nUIvmoc.getArguments();
        rfq3aa8.q1ORKN(arguments != null ? Integer.valueOf(arguments.getInt("webViewErrorCode")) : null);
        Bundle arguments2 = nUIvmoc.getArguments();
        rfq3aa8.uTIfLNK0(arguments2 != null ? arguments2.getString("webViewErrorDescription") : null);
        Bundle arguments3 = nUIvmoc.getArguments();
        rfq3aa8.zPJpxWz(arguments3 != null ? arguments3.getString("errorOccurredOnWhichUrl") : null);
        phoenixViewModelOBgel.proceedToErrorBottomSheetNoSelectedPulseEvent(rfq3aa8);
    }

    public static final PhoenixViewModel zECWbFJ(NUIvmoc nUIvmoc) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(nUIvmoc));
    }

    private final void zQo6G() {
        oXxpXY().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.error.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.yhZm6(this.njNibPNp, view);
            }
        });
        oXxpXY().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.error.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.ncaY0ovd(this.njNibPNp, view);
            }
        });
    }

    public final Li.XbU7b oXxpXY() {
        Li.XbU7b xbU7b = this.binding;
        if (xbU7b != null) {
            return xbU7b;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixProceedToErrorBottomSheet", "onCancel");
        Si.MY3jR.eLbhX59K(dialog, getActivity());
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixProceedToErrorBottomSheet", "onCreate");
        setCancelable(false);
        setStyle(0, H8UuVVi.AppBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixProceedToErrorBottomSheet", "onCreateView");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        tGEOvI2(Li.XbU7b.eLbhX59K(inflater.cloneInContext(AL02fFI.eszJ2B0a(contextRequireContext, oBgel().getPhoenixContainerData().oG3PNj())), container, false));
        return oXxpXY().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixProceedToErrorBottomSheet", "onViewCreated");
        zQo6G();
        PhoenixViewModel phoenixViewModelOBgel = oBgel();
        net.one97.paytm.phoenix.analytics.RFQ3AA8 rfq3aa8 = new net.one97.paytm.phoenix.analytics.RFQ3AA8("Ssl_Error");
        Bundle arguments = getArguments();
        rfq3aa8.q1ORKN(arguments != null ? Integer.valueOf(arguments.getInt("webViewErrorCode")) : null);
        Bundle arguments2 = getArguments();
        rfq3aa8.uTIfLNK0(arguments2 != null ? arguments2.getString("webViewErrorDescription") : null);
        Bundle arguments3 = getArguments();
        rfq3aa8.zPJpxWz(arguments3 != null ? arguments3.getString("errorOccurredOnWhichUrl") : null);
        phoenixViewModelOBgel.proceedToErrorBottomSheetPulseEvent(rfq3aa8);
    }

    public final void tGEOvI2(Li.XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<set-?>");
        this.binding = xbU7b;
    }
}
