package N3;

import F3.RFQ3AA8;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import org.json.JSONException;
import org.json.JSONObject;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(FragmentActivity activity, SFMenuModel sfMenuModel, RFQ3AA8.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sfMenuModel, "sfMenuModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RFQ3AA8.INSTANCE.eszJ2B0a(sfMenuModel, listener).show(activity.getSupportFragmentManager(), "sf_menu_bottom_sheet");
    }

    public final SFMenuModel eszJ2B0a(com.paytm.android.pd.common.manager.utility.MY3jR utility, LinkedHashMap sfWidgetsList) throws JSONException {
        View view;
        ArrayList<View> subViews;
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(sfWidgetsList, "sfWidgetsList");
        Collection<IWidgetProvider> collectionValues = sfWidgetsList.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (IWidgetProvider iWidgetProvider : collectionValues) {
            BaseWidgetProvider baseWidgetProvider = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
            if (baseWidgetProvider != null && (view = baseWidgetProvider.getView()) != null && (subViews = view.getSubViews()) != null) {
                for (View view2 : subViews) {
                    if (Intrinsics.areEqual(view2.getType(), ViewHolderFactory.TYPE_ACTON_WIDGET)) {
                        List<Item> items = view2.getItems();
                        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                        List<Item> list = items;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (Item item : list) {
                            String str = item.getmImageUrl();
                            Intrinsics.checkNotNullExpressionValue(str, "getmImageUrl(...)");
                            String str2 = item.getmName();
                            Intrinsics.checkNotNullExpressionValue(str2, "getmName(...)");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, item.getUrlType());
                            if (Intrinsics.areEqual(item.getUrlType(), "embed")) {
                                String url = item.getUrl();
                                jSONObject.put("deeplink", (url == null || StringsKt.isBlank(url)) ? item.getmSeourl() : item.getUrl());
                            }
                            Unit unit = Unit.INSTANCE;
                            arrayList.add(new SFActionModel(str, str2, jSONObject.toString()));
                        }
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        if (arrayList2.isEmpty()) {
                            return null;
                        }
                        String string = utility.getString(VI3TfJlk.pd_menu_cancel);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, RFQ3AA8.C0043RFQ3AA8.ACTION_TAG_CANCEL);
                        Unit unit2 = Unit.INSTANCE;
                        return new SFMenuModel(arrayList2, new SFActionModel("", string, jSONObject2.toString()), null, null, 12, null);
                    }
                }
            }
        }
        return null;
    }
}
