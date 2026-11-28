package net.one97.paytm.phoenix.MenuDialog;

import Fi.JQAVH;
import Li.Gyx10a;
import Si.O5Z56VT6;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.H8UuVVi;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixMenuDialogItems;
import net.one97.paytm.phoenix.data.PhoenixMiniAppDialogItems;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProvider;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProviderCallback;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J\u0017\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R/\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u000108j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`98BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00106R\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010;\u001a\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lnet/one97/paytm/phoenix/MenuDialog/HicDZW;", "Lsd/GU39Hcg;", "Lnet/one97/paytm/phoenix/MenuDialog/AAnYcst$MY3jR;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "zECWbFJ", "(Landroid/view/View;)V", "Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;", "bottomSheetItem", "", "newDeepLink", "oBgel", "(Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;Ljava/lang/String;)V", "Lnet/one97/paytm/phoenix/data/PhoenixMiniAppDialogItems;", "miniAppDialogData", "eKMa02P", "(Lnet/one97/paytm/phoenix/data/PhoenixMiniAppDialogItems;Ljava/lang/String;)V", "kizXFy", "tGEOvI2", "deeplink", "Lorg/json/JSONObject;", "awwDYus", "(Ljava/lang/String;)Lorg/json/JSONObject;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "lMYBjm1Z", "(Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;)V", "wPmIc", "()Ljava/lang/String;", "onDestroy", "onDetach", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "eventPubSubManager", "nZA6mbkU", "(Lnet/one97/paytm/phoenix/manager/EventPubSubManager;)V", "LLi/Gyx10a;", "njNibPNp", "LLi/Gyx10a;", "binding", "vo5p9AUA", "Ljava/lang/String;", "logTag", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gmzPK", "Lkotlin/Lazy;", "dxmdhl6", "()Ljava/util/ArrayList;", "menuItemsList", "Lnet/one97/paytm/phoenix/MenuDialog/AAnYcst;", "zYD7SXW6", "Lnet/one97/paytm/phoenix/MenuDialog/AAnYcst;", "dialogSheetAdapter", "xINpNt2d", "Lnet/one97/paytm/phoenix/data/PhoenixMiniAppDialogItems;", "fdmP9GD", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "vskcqLTQ", "oXxpXY", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "pz7TsV", "Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;", "logoutModel", "dNE3s", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "i2VlO", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HicDZW extends p562sd.GU39Hcg implements net.one97.paytm.phoenix.MenuDialog.AAnYcst.MY3jR {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public EventPubSubManager eventPubSubManager;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String newDeepLink;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy menuItemsList;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Gyx10a binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public PhoenixMenuDialogItems logoutModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String logTag;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy phoenixViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public PhoenixMiniAppDialogItems miniAppDialogData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.MenuDialog.AAnYcst dialogSheetAdapter;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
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

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.MenuDialog.HicDZW$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a(PhoenixMiniAppDialogItems miniDialogData, ArrayList menuItemsList) {
            Intrinsics.checkNotNullParameter(miniDialogData, "miniDialogData");
            Intrinsics.checkNotNullParameter(menuItemsList, "menuItemsList");
            HicDZW hicDZW = new HicDZW();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", miniDialogData);
            bundle.putParcelableArrayList("MENU_ITEMS_LIST", menuItemsList);
            hicDZW.setArguments(bundle);
            return hicDZW;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PhoenixGenerateShortLinkProviderCallback {
        public final /* synthetic */ FragmentActivity aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public RFQ3AA8(FragmentActivity fragmentActivity, String str) {
            this.aXYSYCVY = fragmentActivity;
            this.eLbhX59K = str;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProviderCallback
        public void onResult(Object shortLink) {
            Intrinsics.checkNotNullParameter(shortLink, "shortLink");
            YcaGN.eszJ2B0a.eszJ2B0a(HicDZW.this.logTag, "shortLink: " + shortLink);
            if (!(shortLink instanceof String) || TextUtils.isEmpty((CharSequence) shortLink)) {
                return;
            }
            Intent intent = new Intent();
            String str = this.eLbhX59K;
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", "Try " + str + " on Paytm Mini Apps: " + shortLink);
            intent.setType("text/plain");
            this.aXYSYCVY.startActivity(Intent.createChooser(intent, null));
        }
    }

    public HicDZW() {
        String simpleName = HicDZW.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logTag = simpleName;
        this.menuItemsList = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.MenuDialog.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.zQo6G(this.njNibPNp);
            }
        });
        this.phoenixViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.MenuDialog.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.ncaY0ovd(this.njNibPNp);
            }
        });
    }

    private final JSONObject awwDYus(String deeplink) throws JSONException {
        String str;
        List listSplit$default;
        JSONObject jSONObject = new JSONObject();
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.logTag, "splitDeeplink: " + deeplink);
        JSONObject jSONObject2 = new JSONObject();
        if (deeplink != null) {
            str = deeplink;
            listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null);
        } else {
            str = deeplink;
            listSplit$default = null;
        }
        Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        jSONObject.put("af_scheme", TypeIntrinsics.asMutableList(listSplit$default).get(0));
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("aId");
        String queryParameter2 = uri.getQueryParameter("data");
        jSONObject2.put("aId", queryParameter);
        jSONObject2.put("data", queryParameter2);
        jSONObject2.put("source", "Title_Bar_Share");
        ycaGN.eszJ2B0a(this.logTag, "splitDeeplink af_scheme_parameter: " + jSONObject2);
        jSONObject.put("af_scheme_parameter", jSONObject2.toString());
        jSONObject.put("af_url_parameter", "");
        jSONObject.put("af_dp", str);
        jSONObject.put("af_url", "");
        ycaGN.eszJ2B0a(this.logTag, "splitDeeplink jsonObject: " + jSONObject);
        return jSONObject;
    }

    private final ArrayList dxmdhl6() {
        return (ArrayList) this.menuItemsList.getValue();
    }

    private final void eKMa02P(PhoenixMiniAppDialogItems miniAppDialogData, String newDeepLink) throws JSONException {
        JSONObject jSONObjectAwwDYus = awwDYus(newDeepLink);
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObjectAwwDYus.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObjectAwwDYus.optString(next));
        }
        String appName = miniAppDialogData != null ? miniAppDialogData.getAppName() : null;
        JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixGenerateShortLinkProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixGenerateShortLinkProvider phoenixGenerateShortLinkProvider = (PhoenixGenerateShortLinkProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        FragmentActivity activity = getActivity();
        if (activity != null && phoenixGenerateShortLinkProvider != null) {
            phoenixGenerateShortLinkProvider.generateShortLink(activity, map, new RFQ3AA8(activity, appName));
        }
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    private final void kizXFy(PhoenixMiniAppDialogItems miniAppDialogData, String newDeepLink) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String shortlable = miniAppDialogData != null ? miniAppDialogData.getShortlable() : null;
        String longLable = miniAppDialogData != null ? miniAppDialogData.getLongLable() : null;
        if (TextUtils.isEmpty(null)) {
            shortlable = longLable;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        jSONObject.put("shortLabel", shortlable);
        jSONObject.put("longLabel", longLable);
        jSONObject.put("image", miniAppDialogData != null ? miniAppDialogData.getIcon() : null);
        jSONObject.put("uniqueId", strValueOf);
        jSONObject.put("disabledMessage", "disabled");
        jSONObject.put("deeplink", newDeepLink);
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "add to homescreen " + jSONObject);
        H5Event h5Event = new H5Event("createAppShortcut", SFMiYa.CST_CTA_CALL_ACTION, jSONObject, null, false, 24, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            h5Event.setActivity(activity);
        }
        oXxpXY().invokeBridgeInternally(h5Event);
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    public static final PhoenixViewModel ncaY0ovd(HicDZW hicDZW) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(hicDZW));
    }

    private final void oBgel(PhoenixMenuDialogItems bottomSheetItem, String newDeepLink) throws JSONException {
        Resources resources;
        Resources resources2;
        Resources resources3;
        String description = bottomSheetItem.getDescription();
        FragmentActivity activity = getActivity();
        String string = null;
        if (StringsKt.equals(description, (activity == null || (resources3 = activity.getResources()) == null) ? null : resources3.getString(XR9Xco.invite_friends), true)) {
            eKMa02P(this.miniAppDialogData, newDeepLink);
            return;
        }
        String description2 = bottomSheetItem.getDescription();
        FragmentActivity activity2 = getActivity();
        if (StringsKt.equals(description2, (activity2 == null || (resources2 = activity2.getResources()) == null) ? null : resources2.getString(XR9Xco.add_to_homescreen), true)) {
            kizXFy(this.miniAppDialogData, newDeepLink + "&source=Homescreen_Shortcut");
            return;
        }
        String description3 = bottomSheetItem.getDescription();
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (resources = activity3.getResources()) != null) {
            string = resources.getString(XR9Xco.jr_mini_apps_logout);
        }
        if (StringsKt.equals(description3, string, true)) {
            tGEOvI2();
        }
    }

    private final PhoenixViewModel oXxpXY() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    private final void tGEOvI2() {
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "invokeRevokeConsentFlow activity : " + getActivity());
        PhoenixViewModel phoenixViewModelOXxpXY = oXxpXY();
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems = this.miniAppDialogData;
        phoenixViewModelOXxpXY.getConsentDataForMerchant(new O5Z56VT6(phoenixMiniAppDialogItems != null ? phoenixMiniAppDialogItems.getClientId() : null, null, 2, null));
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    public static final Unit yhZm6(HicDZW hicDZW, Boolean bool) {
        ArrayList arrayListDxmdhl6;
        Resources resources;
        net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ArrayList<PhoenixMenuDialogItems> arrayListDxmdhl7 = hicDZW.dxmdhl6();
            if (arrayListDxmdhl7 != null) {
                for (PhoenixMenuDialogItems phoenixMenuDialogItems : arrayListDxmdhl7) {
                    String description = phoenixMenuDialogItems.getDescription();
                    FragmentActivity activity = hicDZW.getActivity();
                    if (StringsKt.equals(description, (activity == null || (resources = activity.getResources()) == null) ? null : resources.getString(XR9Xco.jr_mini_apps_logout), true)) {
                        ArrayList arrayListDxmdhl8 = hicDZW.dxmdhl6();
                        if (arrayListDxmdhl8 != null) {
                            arrayListDxmdhl8.remove(phoenixMenuDialogItems);
                        }
                        hicDZW.logoutModel = phoenixMenuDialogItems;
                    }
                }
            }
            net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst2 = hicDZW.dialogSheetAdapter;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSheetAdapter");
            } else {
                aAnYcst = aAnYcst2;
            }
            aAnYcst.notifyDataSetChanged();
        } else {
            ArrayList arrayListDxmdhl9 = hicDZW.dxmdhl6();
            if (arrayListDxmdhl9 != null && !CollectionsKt.contains(arrayListDxmdhl9, hicDZW.logoutModel)) {
                PhoenixMenuDialogItems phoenixMenuDialogItems2 = hicDZW.logoutModel;
                if (phoenixMenuDialogItems2 != null && (arrayListDxmdhl6 = hicDZW.dxmdhl6()) != null) {
                    arrayListDxmdhl6.add(phoenixMenuDialogItems2);
                }
                net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst3 = hicDZW.dialogSheetAdapter;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialogSheetAdapter");
                } else {
                    aAnYcst = aAnYcst3;
                }
                aAnYcst.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    private final void zECWbFJ(View view) {
        this.dialogSheetAdapter = new net.one97.paytm.phoenix.MenuDialog.AAnYcst(dxmdhl6(), this);
        Gyx10a gyx10a = this.binding;
        net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst = null;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a = null;
        }
        RecyclerView recyclerView = gyx10a.vo5p9AUA;
        net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst2 = this.dialogSheetAdapter;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogSheetAdapter");
        } else {
            aAnYcst = aAnYcst2;
        }
        recyclerView.setAdapter(aAnYcst);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        this.newDeepLink = wPmIc();
    }

    public static final ArrayList zQo6G(HicDZW hicDZW) {
        Bundle arguments = hicDZW.getArguments();
        if (arguments == null) {
            return null;
        }
        try {
            return Build.VERSION.SDK_INT >= 33 ? arguments.getParcelableArrayList("MENU_ITEMS_LIST", PhoenixMenuDialogItems.class) : arguments.getParcelableArrayList("MENU_ITEMS_LIST");
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
            return null;
        }
    }

    @Override // net.one97.paytm.phoenix.MenuDialog.AAnYcst.MY3jR
    public void lMYBjm1Z(PhoenixMenuDialogItems bottomSheetItem) throws JSONException {
        Resources resources;
        Intrinsics.checkNotNullParameter(bottomSheetItem, "bottomSheetItem");
        if (PhoenixCommonUtils.eszJ2B0a.gbFHS2(getActivity())) {
            oBgel(bottomSheetItem, this.newDeepLink);
            return;
        }
        FragmentActivity activity = getActivity();
        FragmentActivity activity2 = getActivity();
        Toast.makeText(activity, (activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(XR9Xco.jr_mini_apps_no_internet_connectivity), 1).show();
    }

    public final void nZA6mbkU(EventPubSubManager eventPubSubManager) {
        this.eventPubSubManager = eventPubSubManager;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
        this.miniAppDialogData = serializable instanceof PhoenixMiniAppDialogItems ? (PhoenixMiniAppDialogItems) serializable : null;
        setStyle(0, H8UuVVi.CustomBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Gyx10a gyx10aELbhX59K = Gyx10a.eLbhX59K(inflater, container, false);
        this.binding = gyx10aELbhX59K;
        if (gyx10aELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10aELbhX59K = null;
        }
        ConstraintLayout root = gyx10aELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(8388661);
        }
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "ondestroy");
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onDetach");
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(500, -2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        zECWbFJ(view);
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window2 = dialog.getWindow()) == null) ? null : window2.getAttributes();
        if (attributes != null) {
            attributes.y = 60;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
        oXxpXY().getHideLogoutButton().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: net.one97.paytm.phoenix.MenuDialog.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.yhZm6(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final String wPmIc() throws JSONException {
        String deeplink;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String str = this.logTag;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems = this.miniAppDialogData;
        String shortlable = phoenixMiniAppDialogItems != null ? phoenixMiniAppDialogItems.getShortlable() : null;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems2 = this.miniAppDialogData;
        String longLable = phoenixMiniAppDialogItems2 != null ? phoenixMiniAppDialogItems2.getLongLable() : null;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems3 = this.miniAppDialogData;
        String deeplink2 = phoenixMiniAppDialogItems3 != null ? phoenixMiniAppDialogItems3.getDeeplink() : null;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems4 = this.miniAppDialogData;
        String icon = phoenixMiniAppDialogItems4 != null ? phoenixMiniAppDialogItems4.getIcon() : null;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems5 = this.miniAppDialogData;
        String path = phoenixMiniAppDialogItems5 != null ? phoenixMiniAppDialogItems5.getPath() : null;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems6 = this.miniAppDialogData;
        ycaGN.eszJ2B0a(str, "data: " + shortlable + " " + longLable + " " + deeplink2 + " " + icon + " " + path + " " + (phoenixMiniAppDialogItems6 != null ? phoenixMiniAppDialogItems6.getQParam() : null));
        Bundle bundle = new Bundle();
        Bundle sParamsBundle = PhoenixManager.INSTANCE.getSParamsBundle();
        if (sParamsBundle != null && !sParamsBundle.isEmpty() && (bundle = oXxpXY().getStartUpParamBundle()) == null) {
            bundle = new Bundle();
        }
        ycaGN.eszJ2B0a(this.logTag, "key-value pair " + bundle);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.zDWsfFRp(bundle, jSONObject2);
        jSONObject.put("sparams", jSONObject2);
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems7 = this.miniAppDialogData;
        if (!TextUtils.isEmpty(phoenixMiniAppDialogItems7 != null ? phoenixMiniAppDialogItems7.getQParam() : null)) {
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems8 = this.miniAppDialogData;
            jSONObject.put("params", phoenixMiniAppDialogItems8 != null ? phoenixMiniAppDialogItems8.getQParam() : null);
        }
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems9 = this.miniAppDialogData;
        if (!TextUtils.isEmpty(phoenixMiniAppDialogItems9 != null ? phoenixMiniAppDialogItems9.getPath() : null)) {
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems10 = this.miniAppDialogData;
            jSONObject.put("path", phoenixMiniAppDialogItems10 != null ? phoenixMiniAppDialogItems10.getPath() : null);
        }
        ycaGN.eszJ2B0a(this.logTag, "sparams json " + jSONObject);
        String strQLLw0g = phoenixCommonUtils.qLLw0g(jSONObject);
        ycaGN.eszJ2B0a(this.logTag, "encodeToString " + strQLLw0g);
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems11 = this.miniAppDialogData;
        if (phoenixMiniAppDialogItems11 == null || (deeplink = phoenixMiniAppDialogItems11.getDeeplink()) == null) {
            deeplink = "";
        } else if (StringsKt.contains$default((CharSequence) deeplink, (CharSequence) "&", false, 2, (Object) null)) {
            List listAsMutableList = TypeIntrinsics.asMutableList(StringsKt.split$default((CharSequence) deeplink, new String[]{"&"}, false, 0, 6, (Object) null));
            deeplink = listAsMutableList != null ? (String) listAsMutableList.get(0) : null;
            String str2 = listAsMutableList != null ? (String) listAsMutableList.get(1) : null;
            ycaGN.eszJ2B0a(this.logTag, "get " + deeplink);
            ycaGN.eszJ2B0a(this.logTag, "get1 " + str2);
            if (str2 == null || !StringsKt.contains$default((CharSequence) str2, (CharSequence) "data=", false, 2, (Object) null)) {
                ycaGN.eszJ2B0a(this.logTag, "get else " + deeplink);
            } else {
                deeplink = deeplink + "&data=" + strQLLw0g;
            }
        } else if (bundle.size() > 0 || !bundle.isEmpty()) {
            ycaGN.eszJ2B0a(this.logTag, "else if");
            deeplink = deeplink + "&data=" + strQLLw0g;
        } else {
            ycaGN.eszJ2B0a(this.logTag, "else");
        }
        ycaGN.eszJ2B0a(this.logTag, "newdeepLink " + ((Object) deeplink));
        return deeplink;
    }
}
