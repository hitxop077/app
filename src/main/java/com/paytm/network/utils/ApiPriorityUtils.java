package com.paytm.network.utils;

import com.google.gson.Gson;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.model.ApiPriority;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J$\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R8\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b`\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/paytm/network/utils/ApiPriorityUtils;", "", "<init>", "()V", "HAWK_EYE_URL", "", "HOME_PAGE_URL", "HOME_PAGE_URL_2", "HOME_PAGE_URL_3", "apiPriorityMap", "Ljava/util/HashMap;", "Lcom/paytm/network/ApiRequestPriority;", "Lkotlin/collections/HashMap;", "getApiPriorityMap", "()Ljava/util/HashMap;", "setApiPriorityMap", "(Ljava/util/HashMap;)V", "createApiPriorityMap", "", "apiPriorityJson", "getApiPriority", "url", "requestVerticalId", "priority", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApiPriorityUtils {
    public static final String HAWK_EYE_URL = "https://accounts-analyticsapp.paytm.com/appdebuganalytics/triggers/save";
    public static final String HOME_PAGE_URL = "https://storefront.paytm.com/v2/h/paytm-homepage";
    public static final String HOME_PAGE_URL_2 = "https://api.paytm.com/storefront/v2/h/paytm-homepage";
    public static final String HOME_PAGE_URL_3 = "https://api.paytm.com/storefront/v2/h/paytm-homepage-bottom-tabs";
    public static final ApiPriorityUtils INSTANCE;
    private static HashMap<String, ApiRequestPriority> apiPriorityMap;

    static {
        ApiPriorityUtils apiPriorityUtils = new ApiPriorityUtils();
        INSTANCE = apiPriorityUtils;
        apiPriorityMap = new HashMap<>(10);
        apiPriorityUtils.getApiPriorityMap().put(HAWK_EYE_URL, ApiRequestPriority.LOW);
        HashMap<String, ApiRequestPriority> apiPriorityMap2 = apiPriorityUtils.getApiPriorityMap();
        ApiRequestPriority apiRequestPriority = ApiRequestPriority.HIGH;
        apiPriorityMap2.put("https://storefront.paytm.com/v2/h/paytm-homepage", apiRequestPriority);
        apiPriorityUtils.getApiPriorityMap().put(HOME_PAGE_URL_2, apiRequestPriority);
        apiPriorityUtils.getApiPriorityMap().put(HOME_PAGE_URL_3, apiRequestPriority);
    }

    private ApiPriorityUtils() {
    }

    @JvmStatic
    public static final void createApiPriorityMap(String apiPriorityJson) {
        if (apiPriorityJson != null) {
            try {
                Object objFromJson = new Gson().fromJson(apiPriorityJson, (Class<Object>) ApiPriority.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                ApiPriority apiPriority = (ApiPriority) objFromJson;
                if (apiPriority.getLow() != null) {
                    Iterator<String> it2 = apiPriority.getLow().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        INSTANCE.getApiPriorityMap().put(it2.next(), ApiRequestPriority.LOW);
                    }
                }
                if (apiPriority.getNormal() != null) {
                    Iterator<String> it3 = apiPriority.getNormal().iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        INSTANCE.getApiPriorityMap().put(it3.next(), ApiRequestPriority.NORMAL);
                    }
                }
                if (apiPriority.getHigh() != null) {
                    Iterator<String> it4 = apiPriority.getHigh().iterator();
                    Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        INSTANCE.getApiPriorityMap().put(it4.next(), ApiRequestPriority.HIGH);
                    }
                }
                if (apiPriority.getImmediate() != null) {
                    Iterator<String> it5 = apiPriority.getImmediate().iterator();
                    Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                    while (it5.hasNext()) {
                        INSTANCE.getApiPriorityMap().put(it5.next(), ApiRequestPriority.IMMEDIATE);
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    @JvmStatic
    public static final ApiRequestPriority getApiPriority(String url, String requestVerticalId, ApiRequestPriority priority) {
        Intrinsics.checkNotNullParameter(url, "url");
        ApiRequestPriority apiRequestPriority = INSTANCE.getApiPriorityMap().get(url);
        if (apiRequestPriority != null) {
            priority = apiRequestPriority;
        } else if (requestVerticalId == null || priority == null) {
            priority = ApiRequestPriority.NORMAL;
        } else if (priority.name().contentEquals("IMMEDIATE")) {
            priority = ApiRequestPriority.HIGH;
        }
        return priority;
    }

    public final HashMap<String, ApiRequestPriority> getApiPriorityMap() {
        return apiPriorityMap;
    }

    public final void setApiPriorityMap(HashMap<String, ApiRequestPriority> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        apiPriorityMap = map;
    }
}
