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
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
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
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.AL02fFI;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010!\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R!\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00170?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010G¨\u0006K"}, d2 = {"LDi/HicDZW;", "Lsd/W7Cnq5;", "LDi/RFQ3AA8$MY3jR;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "position", "LDi/JQAVH;", "selectedPositionData", "", "isRadioButtonClicked", "asrpyB", "(ILDi/JQAVH;Z)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "getTheme", "()I", "LLi/SFMiYa;", "njNibPNp", "LLi/SFMiYa;", "binding", "vo5p9AUA", "I", "selectedPosition", "Landroidx/recyclerview/widget/RecyclerView;", "gmzPK", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "zYD7SXW6", "LDi/JQAVH;", "mSelectedPositionData", "Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "xINpNt2d", "Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "getAnalyticsProvider", "()Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "setAnalyticsProvider", "(Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;)V", "analyticsProvider", "Ljava/util/ArrayList;", "fdmP9GD", "Lkotlin/Lazy;", "getList", "()Ljava/util/ArrayList;", "list", "vskcqLTQ", "zECWbFJ", "()Z", "supportForDarkMode", "pz7TsV", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HicDZW extends p562sd.W7Cnq5 implements RFQ3AA8.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.SFMiYa binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int selectedPosition;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public PhoenixAnalyticsEventProvider analyticsProvider;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public JQAVH mSelectedPositionData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int dNE3s = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy list = LazyKt.lazy(new Function0() { // from class: Di.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.tGEOvI2(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy supportForDarkMode = LazyKt.lazy(new Function0() { // from class: Di.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(HicDZW.kizXFy(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: Di.HicDZW$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a(ArrayList list, boolean z10) {
            Intrinsics.checkNotNullParameter(list, "list");
            HicDZW hicDZW = new HicDZW();
            Bundle bundle = new Bundle();
            bundle.putSerializable("phoenix_address_model", list);
            bundle.putBoolean(OAuthDataProviderImpl.IS_DARK_MODE, z10);
            hicDZW.setArguments(bundle);
            return hicDZW;
        }

        public Companion() {
        }
    }

    private final ArrayList getList() {
        return (ArrayList) this.list.getValue();
    }

    public static final boolean kizXFy(HicDZW hicDZW) {
        Bundle arguments = hicDZW.getArguments();
        return arguments != null ? arguments.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE, Xi.AAnYcst.eszJ2B0a.eLbhX59K()) : Xi.AAnYcst.eszJ2B0a.eLbhX59K();
    }

    public static final void ncaY0ovd(HicDZW hicDZW, View view) {
        Si.MY3jR.zDWsfFRp(hicDZW, hicDZW.getActivity());
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt != null) {
            PhoenixCommonUtils.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8FIz14cTt, p497q7.SFMiYa.CST_MINIWIDGET_CANCELED, null, 2, null);
        }
    }

    public static final ArrayList tGEOvI2(HicDZW hicDZW) {
        Bundle arguments = hicDZW.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("phoenix_address_model") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public static final void yhZm6(HicDZW hicDZW, View view) {
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        if (!phoenixCommonUtils.gbFHS2(hicDZW.getContext())) {
            Toast.makeText(hicDZW.getActivity(), XR9Xco.phoenix_no_internet_connectivity, 0).show();
            return;
        }
        Si.MY3jR.zDWsfFRp(hicDZW, hicDZW.getActivity());
        if (hicDZW.selectedPosition == 0) {
            PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = phoenixCommonUtils.fIz14cTt();
            if (rfq3aa8FIz14cTt != null) {
                rfq3aa8FIz14cTt.zDWsfFRp((JQAVH) hicDZW.getList().get(0));
                return;
            }
            return;
        }
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt2 = phoenixCommonUtils.fIz14cTt();
        if (rfq3aa8FIz14cTt2 != null) {
            rfq3aa8FIz14cTt2.zDWsfFRp(hicDZW.mSelectedPositionData);
        }
    }

    private final boolean zECWbFJ() {
        return ((Boolean) this.supportForDarkMode.getValue()).booleanValue();
    }

    public static final void zQo6G(HicDZW hicDZW, View view) {
        Intent intent = new Intent(hicDZW.getContext(), (Class<?>) PhoenixSaveAddressActivity.class);
        intent.putExtra("isRedirectionToSaveAddress", false);
        intent.putExtra(OAuthDataProviderImpl.IS_DARK_MODE, hicDZW.zECWbFJ());
        hicDZW.startActivityForResult(intent, 2113);
    }

    @Override // Di.RFQ3AA8.MY3jR
    public void asrpyB(int position, JQAVH selectedPositionData, boolean isRadioButtonClicked) {
        Intrinsics.checkNotNullParameter(selectedPositionData, "selectedPositionData");
        if (isRadioButtonClicked) {
            this.mSelectedPositionData = selectedPositionData;
        } else {
            Intent intent = new Intent(getActivity(), (Class<?>) PhoenixSaveAddressActivity.class);
            intent.putExtra("isRedirectionToSaveAddress", true);
            intent.putExtra("selectedPositionData", selectedPositionData);
            intent.putExtra(OAuthDataProviderImpl.IS_DARK_MODE, zECWbFJ());
            startActivityForResult(intent, 2114);
        }
        this.selectedPosition = position;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return H8UuVVi.AppBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        RecyclerView.GU39Hcg adapter;
        RecyclerView.GU39Hcg adapter2;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            JQAVH jqavh = new JQAVH(data != null ? data.getStringExtra("name") : null, data != null ? data.getStringExtra(p497q7.SFMiYa.KEY_ADDRESS_1) : null, data != null ? data.getStringExtra(p497q7.SFMiYa.KEY_ADDRESS_2) : null, data != null ? data.getStringExtra("city") : null, data != null ? data.getStringExtra("state") : null, data != null ? data.getStringExtra(p497q7.SFMiYa.KEY_PIN) : null, data != null ? data.getStringExtra("mobile") : null, data != null ? data.getStringExtra("id_str") : null);
            if (requestCode == 2114) {
                getList().set(this.selectedPosition, jqavh);
                RecyclerView recyclerView = this.recyclerView;
                if (recyclerView == null || (adapter2 = recyclerView.getAdapter()) == null) {
                    return;
                }
                adapter2.notifyDataSetChanged();
                return;
            }
            getList().add(0, jqavh);
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null || (adapter = recyclerView2.getAdapter()) == null) {
                return;
            }
            adapter.notifyDataSetChanged();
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
        Li.SFMiYa sFMiYaELbhX59K = Li.SFMiYa.eLbhX59K(inflater.cloneInContext(AL02fFI.eszJ2B0a(contextRequireContext, Uc.AAnYcst.osx7Pl0E(contextRequireContext2))), container, false);
        this.binding = sFMiYaELbhX59K;
        Li.SFMiYa sFMiYa = null;
        if (sFMiYaELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sFMiYaELbhX59K = null;
        }
        ConstraintLayout root = sFMiYaELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAnalyticsEventProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.analyticsProvider = (PhoenixAnalyticsEventProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        Li.SFMiYa sFMiYa2 = this.binding;
        if (sFMiYa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sFMiYa2 = null;
        }
        sFMiYa2.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: Di.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HicDZW.zQo6G(this.njNibPNp, view);
            }
        });
        Li.SFMiYa sFMiYa3 = this.binding;
        if (sFMiYa3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sFMiYa3 = null;
        }
        sFMiYa3.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Di.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HicDZW.yhZm6(this.njNibPNp, view);
            }
        });
        Li.SFMiYa sFMiYa4 = this.binding;
        if (sFMiYa4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sFMiYa4 = null;
        }
        sFMiYa4.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Di.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HicDZW.ncaY0ovd(this.njNibPNp, view);
            }
        });
        Li.SFMiYa sFMiYa5 = this.binding;
        if (sFMiYa5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            sFMiYa = sFMiYa5;
        }
        RecyclerView recyclerView = sFMiYa.zYD7SXW6;
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            recyclerView.setLayoutManager(new LinearLayoutManager(AL02fFI.eszJ2B0a(contextRequireContext3, Uc.AAnYcst.osx7Pl0E(contextRequireContext4))));
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(new RFQ3AA8(getList(), this));
        }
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
