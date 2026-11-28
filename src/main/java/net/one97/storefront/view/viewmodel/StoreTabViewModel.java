package net.one97.storefront.view.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.stores.CJRStores;
import net.one97.storefront.network.SFNetworkService;
import net.one97.storefront.repositories.SFResponseRepository;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.UrlUtils;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@ExcludeFromJacocoGeneratedReport
public class StoreTabViewModel extends BaseViewModel {
    private SFResponseRepository mRepository;
    private AfGFIA mStoreData;

    public StoreTabViewModel(Application application) {
        super(application);
        this.mRepository = new SFResponseRepository();
    }

    private String getLatLongFromUrl(String str, String str2) {
        try {
            return !TextUtils.isEmpty(str) ? UrlUtils.getQueryParameter(str, str2) : "";
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return "";
        }
    }

    public ZKBAd fetchStoreResponse(String str) {
        this.mStoreData = new AfGFIA();
        this.mRepository.getStoreResponse(getApplication(), str, getStoreHeaders(str), null, new SFNetworkService.IResponseListener() { // from class: net.one97.storefront.view.viewmodel.StoreTabViewModel.1
            @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
            @ExcludeFromJacocoGeneratedReport
            public void onError(VolleyError volleyError) {
                StoreTabViewModel.this.mStoreData.postValue(null);
            }

            @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
            @ExcludeFromJacocoGeneratedReport
            public void onSuccess(String str2, JsonObject jsonObject) {
                StoreTabViewModel.this.mStoreData.postValue((CJRStores) new Gson().fromJson(str2, CJRStores.class));
            }
        });
        return this.mStoreData;
    }

    private HashMap<String, String> getStoreHeaders(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-Type", "application/json");
        map.put("sso_token", SFArtifact.getInstance().getCommunicationListener().getSSOToken(getApplication()));
        map.put("X-client-secret", "kybid_brand_fe@123");
        map.put("X-client-name", pJAFbdR.lKqaRgWYOHu);
        map.put(SDKConstants.LATITUDE, getLatLongFromUrl(str, "hr_lat"));
        map.put("lon", getLatLongFromUrl(str, "hr_lon"));
        return map;
    }
}
