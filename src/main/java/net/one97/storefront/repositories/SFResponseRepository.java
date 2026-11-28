package net.one97.storefront.repositories;

import an89d.W7Cnq5;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.JQAVH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.storefront.common.CartUtils;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.cart.CJRCartResponse;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.network.SFNetworkService;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFClientUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.utils.ValidateViewResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFResponseRepository implements JQAVH {
    private static final String ACTION = "action";
    private static final String APPLICATION_JSON = "application/json";
    private static final String CONTENT_TYPE = "Content-Type";
    private static final String OBJECT = "object";
    private static final String PRODUCT_ID = "product_id";
    private static final String SSO_TOKEN = "sso_token";
    private static final String TAG = "SFResponseRepository";
    private List pubEventTypes = W7Cnq5.aXYSYCVY(EventType.STOREFRONT_EVENT);
    private final SFNetworkService networkService = new SFNetworkService();
    private final Context context = SFArtifact.getInstance().getContext();

    /* JADX INFO: renamed from: net.one97.storefront.repositories.SFResponseRepository$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass2 implements SFNetworkService.IResponseListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ ISFCommunicationListener val$listener;

        public AnonymousClass2(Context context, ISFCommunicationListener iSFCommunicationListener) {
            this.val$context = context;
            this.val$listener = iSFCommunicationListener;
        }

        public static /* synthetic */ void eszJ2B0a(final String str, final Context context, final ISFCommunicationListener iSFCommunicationListener) {
            try {
                CJRCartResponse cJRCartResponse = (CJRCartResponse) SFClientUtils.getGson().fromJson(str, CJRCartResponse.class);
                if (cJRCartResponse != null) {
                    if (cJRCartResponse.getCart() != null) {
                        SFArtifact.getInstance().getCommunicationListener().setCartId(context, cJRCartResponse.getCart().getCartId());
                    }
                    CartUtils.getInstance().setCartItem(str);
                    Task.runOnMainThread(new Runnable() { // from class: net.one97.storefront.repositories.AAnYcst
                        @Override // java.lang.Runnable
                        public final void run() {
                            iSFCommunicationListener.onCartChanged(context, str);
                        }
                    });
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }

        @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
        public void onError(VolleyError volleyError) {
            LogUtils.d(SFResponseRepository.TAG, "OnCartLoaded Failed");
        }

        @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
        public void onSuccess(final String str, JsonObject jsonObject) {
            final Context context = this.val$context;
            final ISFCommunicationListener iSFCommunicationListener = this.val$listener;
            Task.runOnComputation(new Runnable() { // from class: net.one97.storefront.repositories.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    SFResponseRepository.AnonymousClass2.eszJ2B0a(str, context, iSFCommunicationListener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.repositories.SFResponseRepository$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass3 implements SFNetworkService.IResponseListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ ISFCommunicationListener val$listener;
        final /* synthetic */ String val$s;
        final /* synthetic */ String val$s2;

        public AnonymousClass3(String str, Context context, ISFCommunicationListener iSFCommunicationListener, String str2) {
            this.val$s = str;
            this.val$context = context;
            this.val$listener = iSFCommunicationListener;
            this.val$s2 = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(ISFCommunicationListener iSFCommunicationListener, Context context, String str) {
            iSFCommunicationListener.onCartChanged(context, str);
            SFResponseRepository.this.postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_ONSUCCESS_CART_UPDATE.INSTANCE, "", "", "", "", ""));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$1(final String str, final Context context, final ISFCommunicationListener iSFCommunicationListener) {
            SFArtifact.getInstance().getCommunicationListener().setCartId(context, ((CJRCartResponse) new Gson().fromJson(str, CJRCartResponse.class)).getCart().getCartId());
            CartUtils.getInstance().setCartItem(str);
            Task.runOnMainThread(new Runnable() { // from class: net.one97.storefront.repositories.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$onSuccess$0(iSFCommunicationListener, context, str);
                }
            });
        }

        @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
        public void onError(VolleyError volleyError) {
            LogUtils.d(SFResponseRepository.TAG, this.val$s2);
            SFResponseRepository.this.postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_ONFAILED_CART_UPDATE.INSTANCE, "", "", "", "", ""));
        }

        @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
        public void onSuccess(final String str, JsonObject jsonObject) {
            LogUtils.d(SFResponseRepository.TAG, this.val$s);
            final Context context = this.val$context;
            final ISFCommunicationListener iSFCommunicationListener = this.val$listener;
            Task.runOnComputation(new Runnable() { // from class: net.one97.storefront.repositories.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$onSuccess$1(str, context, iSFCommunicationListener);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface IErrorResponseListener {
        void onError(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface ISuccessResponseListener {
        void onSuccess(String str, JsonObject jsonObject);
    }

    private void cartNetworkService(Context context, ISFCommunicationListener iSFCommunicationListener, HashMap<String, String> map, JsonObject jsonObject, String str, String str2) {
        this.networkService.fetch(SFArtifact.getInstance().getContext(), UrlUtils.getCartUrl(context), 1, jsonObject.toString(), map, new AnonymousClass3(str, context, iSFCommunicationListener, str2));
    }

    private String getBodyForSF() {
        return SFArtifact.getInstance().getCommunicationListener().postRequestBodyForV2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject getErrorJsonObject(VolleyError volleyError) {
        byte[] bArr;
        if (volleyError != null) {
            try {
                NetworkResponse networkResponse = volleyError.networkResponse;
                if (networkResponse != null && (bArr = networkResponse.data) != null && bArr.length > 0) {
                    return new JSONObject(Arrays.toString(volleyError.networkResponse.data));
                }
            } catch (JSONException e10) {
                LogUtils.printStackTrace(e10);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getErrorMessage(JSONObject jSONObject) {
        return jSONObject != null ? jSONObject.optString("message") : "";
    }

    private HashMap<String, String> getHeadersForSF() {
        HashMap<String, String> map = new HashMap<>();
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            map.put("sso_token", communicationListener.getSSOToken(this.context));
        }
        map.put("Content-Type", "application/json");
        return map;
    }

    private int postMethodForSF() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ExcludeFromJacocoGeneratedReport
    public void setActiveOrderItem(String str, Integer num, String str2, String str3, ArrayList<Item> arrayList) {
        Item item = new Item();
        item.setmName(str);
        item.setmImageUrl(str3);
        item.setmUrl(str2);
        item.setUrlType("my_orders");
        item.setStatusCode(num);
        arrayList.add(item);
    }

    public void addItemToCart(Context context, long j10, int i10) {
        try {
            postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_ONSTART_CART_UPDATE.INSTANCE, "", "", "", "", ""));
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            HashMap<String, String> map = new HashMap<>();
            map.put("sso_token", communicationListener.getSSOToken(context));
            map.put("Content-Type", "application/json");
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("product_id", Long.valueOf(j10));
            jsonObject2.addProperty("quantity", Integer.valueOf(i10));
            jsonArray.add(jsonObject2);
            jsonObject.add("object", jsonArray);
            jsonObject.addProperty("action", "bulkadd");
            cartNetworkService(context, communicationListener, map, jsonObject, "onItem Add Success", "onItem Added Failed");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @ExcludeFromJacocoGeneratedReport
    public void fetchActiveOrder(FragmentActivity fragmentActivity, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("sso_token", SFArtifact.getInstance().getCommunicationListener().getSSOToken(this.context));
        map.put("Content-Type", "application/json");
        final ArrayList arrayList = new ArrayList();
        this.networkService.fetch(fragmentActivity, str, 0, null, map, new SFNetworkService.IResponseListener() { // from class: net.one97.storefront.repositories.SFResponseRepository.4
            @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
            @ExcludeFromJacocoGeneratedReport
            public void onSuccess(String str2, JsonObject jsonObject) {
                LogUtils.d("activeOrder Response", str2);
                if (str2 != null) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(str2).optJSONArray("orders");
                        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i10).optJSONArray("items");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i11);
                                    SFResponseRepository.this.setActiveOrderItem(jSONObjectOptJSONObject.optString("status_text2"), Integer.valueOf(jSONObjectOptJSONObject.optInt("item_status", 0)), jSONObjectOptJSONObject.optString("item_detail_url"), jSONObjectOptJSONObject.optJSONObject("product").optString("thumbnail"), arrayList);
                                }
                            }
                        }
                    } catch (JSONException e10) {
                        LogUtils.printStackTrace(e10);
                        return;
                    }
                }
                ValidateViewResponse.sanitizeInvalidOrder(arrayList);
                SFArtifact.getInstance().getCommunicationListener().setActiveOrderCache(arrayList);
            }

            @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
            public void onError(VolleyError volleyError) {
            }
        });
    }

    public void getGridResponse(Context context, String str, Map<String, String> map, String str2, SFNetworkService.IResponseListener iResponseListener) {
        SFArtifact.getInstance().getCommunicationListener();
        this.networkService.fetch(context, str, 1, str2, map, iResponseListener);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_PREFIX + getClass().getSimpleName();
    }

    public void getStoreResponse(Context context, String str, Map<String, String> map, String str2, SFNetworkService.IResponseListener iResponseListener) {
        this.networkService.fetch(context, str, 0, str2, map, iResponseListener);
    }

    @ExcludeFromJacocoGeneratedReport
    public void loadCartDetails(Context context) {
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        HashMap map = new HashMap();
        map.put("sso_token", communicationListener.getSSOToken(context));
        this.networkService.fetch(SFArtifact.getInstance().getContext(), UrlUtils.getCartUrl(context), 0, null, map, new AnonymousClass2(context, communicationListener));
    }

    public void loadInitial(String str, SFNetworkService.IResponseListener iResponseListener) {
        try {
            String strAppendChildSiteId = UrlUtils.appendChildSiteId(str);
            SFArtifact.getInstance().getCommunicationListener();
            this.networkService.fetch(this.context, strAppendChildSiteId, postMethodForSF(), getBodyForSF(), getHeadersForSF(), iResponseListener);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public void networkCall(String str, String str2, Map<String, String> map, int i10, final ISuccessResponseListener iSuccessResponseListener, final IErrorResponseListener iErrorResponseListener) {
        try {
            this.networkService.fetch(this.context, str, i10, str2, map, new SFNetworkService.IResponseListener() { // from class: net.one97.storefront.repositories.SFResponseRepository.1
                @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
                public void onError(VolleyError volleyError) {
                    IErrorResponseListener iErrorResponseListener2 = iErrorResponseListener;
                    if (iErrorResponseListener2 != null) {
                        SFResponseRepository sFResponseRepository = SFResponseRepository.this;
                        iErrorResponseListener2.onError(sFResponseRepository.getErrorMessage(sFResponseRepository.getErrorJsonObject(volleyError)));
                    }
                }

                @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
                public void onSuccess(String str3, JsonObject jsonObject) {
                    ISuccessResponseListener iSuccessResponseListener2 = iSuccessResponseListener;
                    if (iSuccessResponseListener2 != null) {
                        iSuccessResponseListener2.onSuccess(str3, jsonObject);
                    }
                }
            });
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public void postEvent(HicDZW hicDZW, SFEventModel sFEventModel) {
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, hicDZW, sFEventModel);
        unRegisterPublisher();
    }

    public void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, this.pubEventTypes);
    }

    public void removeItemFromCart(Context context, long j10) {
        try {
            postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_ONSTART_CART_UPDATE.INSTANCE, "", "", "", "", ""));
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            HashMap<String, String> map = new HashMap<>();
            map.put("sso_token", communicationListener.getSSOToken(context));
            map.put("Content-Type", "application/json");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", "remove");
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("product_id", Long.valueOf(j10));
            jsonObject2.addProperty("item_id", CartUtils.getItemId(j10));
            jsonObject.add("object", jsonObject2);
            cartNetworkService(context, communicationListener, map, jsonObject, "onItem Removed Success", "onItem Remove Failed");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    public void updateCart(Context context, long j10, int i10) {
        try {
            postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_ONSTART_CART_UPDATE.INSTANCE, "", "", "", "", ""));
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            HashMap<String, String> map = new HashMap<>();
            map.put("sso_token", communicationListener.getSSOToken(context));
            map.put("Content-Type", "application/json");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("action", SFMiYa.PARAM_TYPE_UPDATE);
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("item_id", CartUtils.getItemId(j10));
            jsonObject2.addProperty("product_id", Long.valueOf(j10));
            jsonObject2.addProperty("quantity", Integer.valueOf(i10));
            jsonObject.add("object", jsonObject2);
            cartNetworkService(context, communicationListener, map, jsonObject, "onCart Update Success", "on Cart Update failed");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
