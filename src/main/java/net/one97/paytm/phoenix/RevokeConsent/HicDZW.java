package net.one97.paytm.phoenix.RevokeConsent;

import Li.NUIvmoc;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.phoenix.H8UuVVi;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.ui.PhoenixActivity;
import net.one97.paytm.phoenix.util.AL02fFI;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lnet/one97/paytm/phoenix/RevokeConsent/HicDZW;", "Lsd/GU39Hcg;", "<init>", "()V", "", "tGEOvI2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroy", "onPause", "LLi/NUIvmoc;", "njNibPNp", "LLi/NUIvmoc;", "binding", "", "kotlin.jvm.PlatformType", "vo5p9AUA", "Ljava/lang/String;", "logTag", "Lnet/one97/paytm/phoenix/ui/PhoenixActivity$AAnYcst;", "gmzPK", "Lnet/one97/paytm/phoenix/ui/PhoenixActivity$AAnYcst;", "callback", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "zYD7SXW6", "Lkotlin/Lazy;", "oBgel", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "xINpNt2d", "oXxpXY", "()Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "data", "fdmP9GD", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HicDZW extends p562sd.GU39Hcg {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PhoenixActivity.AAnYcst callback;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public NUIvmoc binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String logTag = HicDZW.class.getSimpleName();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy phoenixViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.RevokeConsent.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.zECWbFJ(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy data = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.RevokeConsent.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.dxmdhl6(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.RevokeConsent.HicDZW$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a(PhoenixActivity.AAnYcst aAnYcst) {
            HicDZW hicDZW = new HicDZW();
            hicDZW.callback = aAnYcst;
            return hicDZW;
        }

        public Companion() {
        }
    }

    public static final net.one97.paytm.phoenix.analytics.W7Cnq5 dxmdhl6(HicDZW hicDZW) {
        return new net.one97.paytm.phoenix.analytics.W7Cnq5("Consent Revoke Analytics", hicDZW.oBgel().getPhoenixContainerData().fk0tr(), hicDZW.oBgel().getPhoenixContainerData().aNB31q()).eLbhX59K(hicDZW.oBgel().getPhoenixContainerData().wtGiK9b()).osx7Pl0E(hicDZW.oBgel().getPhoenixContainerData().eTQUrp()).dUI84(hicDZW.oBgel().getPhoenixContainerData().jdF33N()).oZ7qYn(String.valueOf(hicDZW.oBgel().getPhoenixContainerData().nZaGFW()));
    }

    private final PhoenixViewModel oBgel() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    private final void tGEOvI2() {
        String string;
        Resources resources;
        Resources resources2;
        String string2;
        Resources resources3;
        Resources resources4;
        String string3;
        Resources resources5;
        String string4;
        Resources resources6;
        String str = "";
        NUIvmoc nUIvmoc = null;
        if (TextUtils.isEmpty(oBgel().getPhoenixContainerData().wtGiK9b())) {
            FragmentActivity activity = getActivity();
            if (activity == null || (resources4 = activity.getResources()) == null || (string = resources4.getString(XR9Xco.jr_mini_apps_logout_from_app)) == null) {
                string = "";
            }
            NUIvmoc nUIvmoc2 = this.binding;
            if (nUIvmoc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc2 = null;
            }
            PaytmTextView paytmTextView = nUIvmoc2.gmzPK;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            FragmentActivity activity2 = getActivity();
            String str2 = String.format(string, Arrays.copyOf(new Object[]{(activity2 == null || (resources3 = activity2.getResources()) == null) ? null : resources3.getString(XR9Xco.jr_mini_apps_this_app)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            paytmTextView.setText(str2);
            FragmentActivity activity3 = getActivity();
            if (activity3 != null && (resources2 = activity3.getResources()) != null && (string2 = resources2.getString(XR9Xco.jr_mini_apps_stop_sharing_details)) != null) {
                str = string2;
            }
            NUIvmoc nUIvmoc3 = this.binding;
            if (nUIvmoc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc3 = null;
            }
            PaytmTextView paytmTextView2 = nUIvmoc3.zYD7SXW6;
            FragmentActivity activity4 = getActivity();
            String str3 = String.format(str, Arrays.copyOf(new Object[]{(activity4 == null || (resources = activity4.getResources()) == null) ? null : resources.getString(XR9Xco.jr_mini_apps_this_app)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            paytmTextView2.setText(str3);
        } else {
            FragmentActivity activity5 = getActivity();
            if (activity5 == null || (resources6 = activity5.getResources()) == null || (string3 = resources6.getString(XR9Xco.jr_mini_apps_logout_from_app)) == null) {
                string3 = "";
            }
            NUIvmoc nUIvmoc4 = this.binding;
            if (nUIvmoc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc4 = null;
            }
            PaytmTextView paytmTextView3 = nUIvmoc4.gmzPK;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str4 = String.format(string3, Arrays.copyOf(new Object[]{oBgel().getPhoenixContainerData().wtGiK9b()}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            paytmTextView3.setText(str4);
            FragmentActivity activity6 = getActivity();
            if (activity6 != null && (resources5 = activity6.getResources()) != null && (string4 = resources5.getString(XR9Xco.jr_mini_apps_stop_sharing_details)) != null) {
                str = string4;
            }
            NUIvmoc nUIvmoc5 = this.binding;
            if (nUIvmoc5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc5 = null;
            }
            PaytmTextView paytmTextView4 = nUIvmoc5.zYD7SXW6;
            String str5 = String.format(str, Arrays.copyOf(new Object[]{oBgel().getPhoenixContainerData().wtGiK9b()}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            paytmTextView4.setText(str5);
        }
        NUIvmoc nUIvmoc6 = this.binding;
        if (nUIvmoc6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmoc6 = null;
        }
        nUIvmoc6.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.RevokeConsent.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HicDZW.zQo6G(this.njNibPNp, view);
            }
        });
        NUIvmoc nUIvmoc7 = this.binding;
        if (nUIvmoc7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            nUIvmoc = nUIvmoc7;
        }
        nUIvmoc.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.RevokeConsent.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HicDZW.yhZm6(this.njNibPNp, view);
            }
        });
    }

    public static final void yhZm6(HicDZW hicDZW, View view) {
        PhoenixActivity.AAnYcst aAnYcst = hicDZW.callback;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
        Dialog dialog = hicDZW.getDialog();
        if (dialog != null) {
            Si.MY3jR.aXYSYCVY(dialog, hicDZW.getActivity());
        }
        hicDZW.oXxpXY().aXYSYCVY("Cancel Tapped");
        hicDZW.oBgel().getPhoenixContainerAnalytics$phoenix_release().dUI84(hicDZW.oXxpXY());
    }

    public static final PhoenixViewModel zECWbFJ(HicDZW hicDZW) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(hicDZW));
    }

    public static final void zQo6G(HicDZW hicDZW, View view) {
        Resources resources;
        if (!PhoenixCommonUtils.eszJ2B0a.gbFHS2(hicDZW.getActivity())) {
            FragmentActivity activity = hicDZW.getActivity();
            FragmentActivity activity2 = hicDZW.getActivity();
            Toast.makeText(activity, (activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(XR9Xco.jr_mini_apps_no_internet_connectivity), 1).show();
            return;
        }
        PhoenixActivity.AAnYcst aAnYcst = hicDZW.callback;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
        }
        Dialog dialog = hicDZW.getDialog();
        if (dialog != null) {
            Si.MY3jR.aXYSYCVY(dialog, hicDZW.getActivity());
        }
        hicDZW.oXxpXY().aXYSYCVY("Logout Tapped");
        hicDZW.oBgel().getPhoenixContainerAnalytics$phoenix_release().dUI84(hicDZW.oXxpXY());
    }

    public final net.one97.paytm.phoenix.analytics.W7Cnq5 oXxpXY() {
        return (net.one97.paytm.phoenix.analytics.W7Cnq5) this.data.getValue();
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
        tGEOvI2();
    }
}
