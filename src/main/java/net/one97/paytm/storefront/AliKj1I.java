package net.one97.paytm.storefront;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.NetworkManagerUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I {
    public static Map dUI84;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final String eszJ2B0a = AliKj1I.class.getSimpleName();
    public final String aXYSYCVY = "ACTIVEBALANCE";
    public final String eLbhX59K = "EXPIRYPOINTS";
    public final String zDWsfFRp = "loyaltyUrl";
    public final String ivfTYNl = "https://loyalty-service.paytm.com/api/fund-service/fundproxy/public/loyaltypoints/v4/checkbalance";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ List fdmP9GD;
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ IVerticalCallbackListener xINpNt2d;
        public final /* synthetic */ View zYD7SXW6;

        public AAnYcst(boolean z10, Context context, View view, IVerticalCallbackListener iVerticalCallbackListener, List list) {
            this.vo5p9AUA = z10;
            this.gmzPK = context;
            this.zYD7SXW6 = view;
            this.xINpNt2d = iVerticalCallbackListener;
            this.fdmP9GD = list;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            String unused = AliKj1I.this.eszJ2B0a;
            networkCustomError.getLocalizedMessage();
            AliKj1I.this.uTIfLNK0(null, this.gmzPK, this.zYD7SXW6);
            this.xINpNt2d.onError(new SFVerticalErrorModel(null, null, null, null, 15, null));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            String rawResponse;
            List<Result> result;
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            String unused = AliKj1I.this.eszJ2B0a;
            Objects.toString(ijrPaytmDataModel);
            try {
                if ((ijrPaytmDataModel instanceof StringResponseModel) && (rawResponse = ((StringResponseModel) ijrPaytmDataModel).getRawResponse()) != null && rawResponse.length() != 0) {
                    Object objFromJson = new Gson().fromJson(((StringResponseModel) ijrPaytmDataModel).getRawResponse(), (Class<Object>) LoyaltyBalanceModel.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    LoyaltyBalanceModel loyaltyBalanceModel = (LoyaltyBalanceModel) objFromJson;
                    if (this.vo5p9AUA || AliKj1I.dUI84 == null) {
                        AliKj1I.dUI84 = new LinkedHashMap();
                    }
                    Map map = AliKj1I.dUI84;
                    if (map != null) {
                        AliKj1I aliKj1I = AliKj1I.this;
                        Context context = this.gmzPK;
                        View view = this.zYD7SXW6;
                        IVerticalCallbackListener iVerticalCallbackListener = this.xINpNt2d;
                        List list = this.fdmP9GD;
                        Response response = loyaltyBalanceModel.getResponse();
                        if (response != null && (result = response.getResult()) != null) {
                            for (Result result2 : result) {
                                map.put(result2.getType(), result2.getPoints());
                            }
                        }
                        aliKj1I.uTIfLNK0(map, context, view);
                        iVerticalCallbackListener.onSuccess(aliKj1I.q1ORKN(list, map));
                        return;
                    }
                    return;
                }
                AliKj1I.this.uTIfLNK0(null, this.gmzPK, this.zYD7SXW6);
                this.xINpNt2d.onError(new SFVerticalErrorModel(null, null, null, null, 15, null));
            } catch (Exception e10) {
                String unused2 = AliKj1I.this.eszJ2B0a;
                e10.getLocalizedMessage();
                AliKj1I.this.uTIfLNK0(null, this.gmzPK, this.zYD7SXW6);
                this.xINpNt2d.onError(new SFVerticalErrorModel(null, null, null, null, 15, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void dUI84(Context context, View view, String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", GAUtil.API_FAILURE);
        map.put("vertical_name", view.getVerticalName());
        map.put("view_id", view.getId());
        map.put("screenName", view.getGaKey());
        map.put("event_category", view.getType());
        map.put("event_label", str);
        map.put("event_label2", SFConstants.LOYALTY_INFO);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public final String oZ7qYn(View view, ArrayList items) {
        String userTier;
        String string;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(items, "items");
        Objects.toString(view);
        if (view == null) {
            return null;
        }
        Object userTier2 = SFArtifact.getInstance().getCommunicationListener().getUserTier(SFArtifact.getInstance().getContext());
        if (items.isEmpty()) {
            userTier = "-1";
        } else {
            Item item = (Item) items.get(0);
            if ((item != null ? item.getUserTier() : null) != null) {
                userTier = ((Item) items.get(0)).getUserTier();
            } else {
                userTier = "-1";
            }
        }
        Objects.toString(userTier2);
        String string2 = view.getPropertiesMap().getString("auth_tier");
        if (string2 == null || string2.length() == 0) {
            string = null;
        } else if (Boolean.parseBoolean(string2)) {
            if (userTier2 != null) {
                Object obj3 = view.getPropertiesMap().get((Object) userTier2.toString());
                if (obj3 != null) {
                    string = obj3.toString();
                } else {
                    string = null;
                }
            } else if (userTier == null || Intrinsics.areEqual("-1", userTier) || (obj2 = view.getPropertiesMap().get((Object) userTier)) == null) {
                string = null;
            } else {
                string = obj2.toString();
            }
        } else if (userTier != null && !Intrinsics.areEqual("-1", userTier)) {
            Object obj4 = view.getPropertiesMap().get((Object) userTier);
            if (obj4 != null) {
                string = obj4.toString();
            } else {
                string = null;
            }
        } else if (userTier2 == null || (obj = view.getPropertiesMap().get((Object) userTier2.toString())) == null) {
            string = null;
        } else {
            string = obj.toString();
        }
        if (string != null) {
            return string;
        }
        Object obj5 = view.getPropertiesMap().get("0");
        return obj5 != null ? obj5.toString() : null;
    }

    public final String osx7Pl0E(List list) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            Item item = (Item) it2.next();
            if (item.getTag() != null && ((str = item.getmTitle()) == null || str.length() == 0)) {
                String tag = item.getTag();
                Intrinsics.checkNotNullExpressionValue(tag, "getTag(...)");
                sb2.append(StringsKt.trim((CharSequence) tag).toString());
                i10++;
                if (i10 > 1) {
                    break;
                }
            }
        }
        if (i10 > 1) {
            return null;
        }
        if (sb2.length() == 0) {
            return null;
        }
        return sb2.toString();
    }

    public final List q1ORKN(List list, Map map) {
        Objects.toString(list);
        Objects.toString(map);
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Item item = (Item) it2.next();
                String tag = item.getTag();
                String string = tag != null ? StringsKt.trim((CharSequence) tag).toString() : null;
                item.toString();
                if (item.getTag() == null) {
                    arrayList.add(item);
                    item.toString();
                } else if ("PAYTM_FIRST_COINS".equals(string)) {
                    item.setmTitle((String) map.get(this.aXYSYCVY));
                    arrayList.add(item);
                    Object obj = map.get(string);
                    item.toString();
                    Objects.toString(obj);
                } else if ("PAYTM_FIRST_COINS".equals(string)) {
                    item.setmTitle("");
                    arrayList.add(item);
                    item.toString();
                } else {
                    String str = (String) map.get(string);
                    if (str == null || !str.equals("0") || !StringsKt.equals$default(string, this.eLbhX59K, false, 2, null)) {
                        item.setmTitle(str);
                        arrayList.add(item);
                        item.toString();
                    }
                }
            }
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
        arrayList.toString();
        return arrayList;
    }

    public final void qLLw0g(Context context, String str, List list, IVerticalCallbackListener iVerticalCallbackListener, boolean z10, View view) {
        String sSOToken;
        CJRCommonNetworkCallBuilder paytmCommonApiListener = NetworkManagerUtil.getNetworkBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(str).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("/").setModel(new StringResponseModel()).setPaytmCommonApiListener(new AAnYcst(z10, context, view, iVerticalCallbackListener, list));
        if (!p497q7.LNd998w.dhljW(context) || (sSOToken = SFArtifact.getInstance().getCommunicationListener().getSSOToken(context)) == null || sSOToken.length() == 0) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel(null, null, null, null, 15, null));
            return;
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", SFArtifact.getInstance().getCommunicationListener().getSSOToken(context));
        paytmCommonApiListener.setRequestHeaders(map);
        paytmCommonApiListener.setRequestBody("empty body");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = paytmCommonApiListener.build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    public final String rjljd6i() {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(this.zDWsfFRp, "");
        return (strKHUok5hr == null || strKHUok5hr.length() == 0) ? this.ivfTYNl : strKHUok5hr;
    }

    public final void uTIfLNK0(Map map, Context context, View view) {
        if (map == null) {
            dUI84(context, view, this.aXYSYCVY);
            dUI84(context, view, this.eLbhX59K);
            return;
        }
        String str = (String) map.get(this.aXYSYCVY);
        if (str == null || str.length() == 0) {
            dUI84(context, view, this.aXYSYCVY);
        }
        String str2 = (String) map.get(this.eLbhX59K);
        if (str2 == null || str2.length() == 0) {
            dUI84(context, view, this.eLbhX59K);
        }
    }

    public final void zPJpxWz(List items, IVerticalCallbackListener callbackListener, Context context, View view) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Objects.toString(items);
        if (items.isEmpty()) {
            callbackListener.onSuccess(new ArrayList());
            return;
        }
        Object obj = view.getStateMap().get(SFConstants.IS_REFRESH);
        boolean zBooleanValue = obj != null ? ((Boolean) obj).booleanValue() : false;
        Map map = dUI84;
        if (map == null && !zBooleanValue) {
            qLLw0g(context, rjljd6i(), items, callbackListener, true, view);
            return;
        }
        if (!zBooleanValue) {
            if (map == null || zBooleanValue || map == null) {
                return;
            }
            callbackListener.onSuccess(q1ORKN(items, map));
            return;
        }
        String strOsx7Pl0E = osx7Pl0E(items);
        if (strOsx7Pl0E != null) {
            strRjljd6i = rjljd6i() + "?pointsType=" + strOsx7Pl0E;
        } else {
            strRjljd6i = rjljd6i();
        }
        qLLw0g(context, strRjljd6i, items, callbackListener, false, view);
    }
}
