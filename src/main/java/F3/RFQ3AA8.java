package F3;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import g13xi.W7Cnq5;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.menusheet.fragment.SFMenuFragment;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p760z3.Bv3FS;
import p760z3.HicDZW;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0003()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"LF3/RFQ3AA8;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "selectedAction", "oBgel", "(Lnet/one97/storefront/client/menusheet/model/SFActionModel;)V", "", "oXxpXY", "()Z", "Landroidx/lifecycle/AfGFIA;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "menuActionListener", "LF3/RFQ3AA8$AAnYcst;", "vo5p9AUA", "LF3/RFQ3AA8$AAnYcst;", "listener", "gmzPK", "MY3jR", "AAnYcst", "RFQ3AA8", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA menuActionListener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AAnYcst listener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(G3.LNd998w lNd998w, String str);

        void eszJ2B0a(String str);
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

    /* JADX INFO: renamed from: F3.RFQ3AA8$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(SFMenuModel sfMenuModel, AAnYcst listener) {
            Intrinsics.checkNotNullParameter(sfMenuModel, "sfMenuModel");
            Intrinsics.checkNotNullParameter(listener, "listener");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg_menu_model", sfMenuModel);
            rfq3aa8.setArguments(bundle);
            rfq3aa8.listener = listener;
            return rfq3aa8;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: F3.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\bJ(\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u001a"}, d2 = {"LF3/RFQ3AA8$RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)LF3/RFQ3AA8$RFQ3AA8;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrlType", "getDeeplink", "Companion", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class C0043RFQ3AA8 implements IJRDataModel {
        public static final int $stable = 0;
        public static final String ACTION_TAG_CANCEL = "tag_button_cancel";
        public static final String ACTION_TAG_EMBED = "embed";

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("deeplink")
        private final String deeplink;

        @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)
        private final String urlType;

        /* JADX INFO: renamed from: F3.RFQ3AA8$RFQ3AA8$MY3jR, reason: from kotlin metadata */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final C0043RFQ3AA8 eszJ2B0a(String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                JSONObject jSONObject = new JSONObject(jsonString);
                return new C0043RFQ3AA8(jSONObject.optString(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE), jSONObject.optString("deeplink"));
            }

            public Companion() {
            }
        }

        public C0043RFQ3AA8() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ C0043RFQ3AA8 copy$default(C0043RFQ3AA8 c0043rfq3aa8, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = c0043rfq3aa8.urlType;
            }
            if ((i10 & 2) != 0) {
                str2 = c0043rfq3aa8.deeplink;
            }
            return c0043rfq3aa8.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrlType() {
            return this.urlType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        public final C0043RFQ3AA8 copy(String urlType, String deeplink) {
            return new C0043RFQ3AA8(urlType, deeplink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0043RFQ3AA8)) {
                return false;
            }
            C0043RFQ3AA8 c0043rfq3aa8 = (C0043RFQ3AA8) other;
            return Intrinsics.areEqual(this.urlType, c0043rfq3aa8.urlType) && Intrinsics.areEqual(this.deeplink, c0043rfq3aa8.deeplink);
        }

        public final String getDeeplink() {
            return this.deeplink;
        }

        public final String getUrlType() {
            return this.urlType;
        }

        public int hashCode() {
            String str = this.urlType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.deeplink;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, this.urlType);
            jSONObject.put("deeplink", this.deeplink);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public C0043RFQ3AA8(String str, String str2) {
            this.urlType = str;
            this.deeplink = str2;
        }

        public /* synthetic */ C0043RFQ3AA8(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
        }
    }

    public static final Unit tGEOvI2(RFQ3AA8 rfq3aa8, SFActionModel sFActionModel) {
        Intrinsics.checkNotNull(sFActionModel);
        rfq3aa8.oBgel(sFActionModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zECWbFJ(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
    }

    public final void oBgel(SFActionModel selectedAction) {
        C0043RFQ3AA8 c0043rfq3aa8EszJ2B0a;
        AAnYcst aAnYcst;
        Objects.toString(selectedAction);
        AAnYcst aAnYcst2 = this.listener;
        if (aAnYcst2 != null) {
            aAnYcst2.aXYSYCVY(G3.LNd998w.TO_BANK_MENU_ACTION_CLICKED, selectedAction.getText());
        }
        String meta = selectedAction.getMeta();
        if (meta != null) {
            try {
                c0043rfq3aa8EszJ2B0a = C0043RFQ3AA8.INSTANCE.eszJ2B0a(meta);
            } catch (Exception e10) {
                e10.getMessage();
                c0043rfq3aa8EszJ2B0a = null;
            }
        } else {
            c0043rfq3aa8EszJ2B0a = null;
        }
        String urlType = c0043rfq3aa8EszJ2B0a != null ? c0043rfq3aa8EszJ2B0a.getUrlType() : null;
        if (!Intrinsics.areEqual(urlType, C0043RFQ3AA8.ACTION_TAG_CANCEL) && Intrinsics.areEqual(urlType, "embed") && (aAnYcst = this.listener) != null) {
            String deeplink = c0043rfq3aa8EszJ2B0a.getDeeplink();
            if (deeplink == null) {
                deeplink = "";
            }
            aAnYcst.eszJ2B0a(deeplink);
        }
        dismiss();
    }

    public final boolean oXxpXY() {
        SFMenuFragment.Companion companion = SFMenuFragment.INSTANCE;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        boolean zDismissMenuFragment = companion.dismissMenuFragment(childFragmentManager, "menu_fragment");
        AfGFIA afGFIA = this.menuActionListener;
        if (afGFIA != null) {
            afGFIA.removeObservers(this);
        }
        this.menuActionListener = null;
        return zDismissMenuFragment;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: F3.AAnYcst
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                RFQ3AA8.zECWbFJ(dialogInterface);
            }
        });
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setNavigationBarColor(requireContext().getColor(HicDZW.transparent));
        }
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(VVpVRy.layout_bottom_sheet_container, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        oXxpXY();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        SFMenuModel sFMenuModel = arguments != null ? (SFMenuModel) arguments.getParcelable("arg_menu_model") : null;
        if (sFMenuModel != null) {
            SFMenuFragment.Companion companion = SFMenuFragment.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            AfGFIA afGFIAOpenMenuFragment = companion.openMenuFragment(fragmentActivityRequireActivity, childFragmentManager, Bv3FS.bottom_sheet_container, SFMenuModel.copy$default(sFMenuModel, null, null, "menu_fragment", "#00FFFFFF", 3, null));
            this.menuActionListener = afGFIAOpenMenuFragment;
            if (afGFIAOpenMenuFragment != null) {
                afGFIAOpenMenuFragment.observe(this, new LNd998w(new Function1() { // from class: F3.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RFQ3AA8.tGEOvI2(this.njNibPNp, (SFActionModel) obj);
                    }
                }));
            }
        }
    }
}
