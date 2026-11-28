package Di;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.AddressDialog.PhoenixSaveAddressActivity;
import net.one97.paytm.phoenix.H8UuVVi;
import net.one97.paytm.phoenix.util.AL02fFI;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"LDi/SFMiYa;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "", "onActivityResult", "(IILandroid/content/Intent;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "getTheme", "()I", "LLi/Bv3FS;", "njNibPNp", "LLi/Bv3FS;", "binding", "Ljava/util/ArrayList;", "LDi/JQAVH;", "Lkotlin/collections/ArrayList;", "vo5p9AUA", "Ljava/util/ArrayList;", "list", "", "gmzPK", "Lkotlin/Lazy;", "oXxpXY", "()Z", "supportForDarkMode", "zYD7SXW6", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMiYa extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.Bv3FS binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ArrayList list = new ArrayList();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy supportForDarkMode = LazyKt.lazy(new Function0() { // from class: Di.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SFMiYa.tGEOvI2(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: Di.SFMiYa$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMiYa eszJ2B0a(boolean z10) {
            SFMiYa sFMiYa = new SFMiYa();
            Bundle bundle = new Bundle();
            bundle.putBoolean(OAuthDataProviderImpl.IS_DARK_MODE, z10);
            sFMiYa.setArguments(bundle);
            return sFMiYa;
        }

        public Companion() {
        }
    }

    public static final void oBgel(SFMiYa sFMiYa, View view) {
        Intent intent = new Intent(sFMiYa.getContext(), (Class<?>) PhoenixSaveAddressActivity.class);
        intent.putExtra("isRedirectionToSaveAddress", false);
        intent.putExtra(OAuthDataProviderImpl.IS_DARK_MODE, sFMiYa.oXxpXY());
        sFMiYa.startActivityForResult(intent, 2113);
    }

    private final boolean oXxpXY() {
        return ((Boolean) this.supportForDarkMode.getValue()).booleanValue();
    }

    public static final boolean tGEOvI2(SFMiYa sFMiYa) {
        Bundle arguments = sFMiYa.getArguments();
        return arguments != null ? arguments.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE, Xi.AAnYcst.eszJ2B0a.eLbhX59K()) : Xi.AAnYcst.eszJ2B0a.eLbhX59K();
    }

    public static final void zECWbFJ(SFMiYa sFMiYa, View view) {
        Si.MY3jR.zDWsfFRp(sFMiYa, sFMiYa.getActivity());
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt != null) {
            PhoenixCommonUtils.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8FIz14cTt, p497q7.SFMiYa.CST_MINIWIDGET_CANCELED, null, 2, null);
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return H8UuVVi.AppBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 2113 && resultCode == -1) {
            Si.MY3jR.zDWsfFRp(this, getActivity());
            this.list.add(new JQAVH(data != null ? data.getStringExtra("name") : null, data != null ? data.getStringExtra(p497q7.SFMiYa.KEY_ADDRESS_1) : null, data != null ? data.getStringExtra(p497q7.SFMiYa.KEY_ADDRESS_2) : null, data != null ? data.getStringExtra("city") : null, data != null ? data.getStringExtra("state") : null, data != null ? data.getStringExtra(p497q7.SFMiYa.KEY_PIN) : null, data != null ? data.getStringExtra("mobile") : null, data != null ? data.getStringExtra("id_str") : null));
            HicDZW hicDZWEszJ2B0a = HicDZW.INSTANCE.eszJ2B0a(this.list, oXxpXY());
            FragmentActivity activity = getActivity();
            if (activity != null) {
                hicDZWEszJ2B0a.show(activity.getSupportFragmentManager(), hicDZWEszJ2B0a.getTag());
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt != null) {
            PhoenixCommonUtils.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8FIz14cTt, p497q7.SFMiYa.CST_MINIWIDGET_CANCELED, null, 2, null);
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        if (Build.VERSION.SDK_INT >= 27) {
            PhoenixCommonUtils.eszJ2B0a.pfHToxF(bottomSheetDialog);
        }
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        Li.Bv3FS bv3FSELbhX59K = Li.Bv3FS.eLbhX59K(inflater.cloneInContext(AL02fFI.eszJ2B0a(contextRequireContext, Uc.AAnYcst.osx7Pl0E(contextRequireContext2))), container, false);
        this.binding = bv3FSELbhX59K;
        Li.Bv3FS bv3FS = null;
        if (bv3FSELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bv3FSELbhX59K = null;
        }
        ConstraintLayout root = bv3FSELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Li.Bv3FS bv3FS2 = this.binding;
        if (bv3FS2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bv3FS2 = null;
        }
        bv3FS2.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Di.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.oBgel(this.njNibPNp, view);
            }
        });
        Li.Bv3FS bv3FS3 = this.binding;
        if (bv3FS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bv3FS = bv3FS3;
        }
        bv3FS.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Di.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFMiYa.zECWbFJ(this.njNibPNp, view);
            }
        });
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        BottomSheetBehavior<FrameLayout> behavior;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog == null || (behavior = bottomSheetDialog.getBehavior()) == null) {
            return;
        }
        behavior.setState(3);
    }
}
