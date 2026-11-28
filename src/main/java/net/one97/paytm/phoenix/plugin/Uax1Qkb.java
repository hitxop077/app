package net.one97.paytm.phoenix.plugin;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProviderCallback;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Uax1Qkb extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements FetchValuesForKeysProviderCallback {
        public final /* synthetic */ Object aXYSYCVY;

        public AAnYcst(Object obj) {
            this.aXYSYCVY = obj;
        }

        @Override // net.one97.paytm.phoenix.provider.FetchValuesForKeysProviderCallback
        public void onResult(Object obj) throws JSONException {
            Uax1Qkb.this.mTWLV((String) this.aXYSYCVY, Uax1Qkb.this.rJCQt16(obj, (String) this.aXYSYCVY));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements FetchValuesForKeysProviderCallback {
        public final /* synthetic */ Object aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public MY3jR(Object obj, H5Event h5Event) {
            this.aXYSYCVY = obj;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.FetchValuesForKeysProviderCallback
        public void onResult(Object obj) throws JSONException {
            Object objRJCQt16 = Uax1Qkb.this.rJCQt16(obj, (String) this.aXYSYCVY);
            Uax1Qkb uax1Qkb = Uax1Qkb.this;
            String str = (String) this.aXYSYCVY;
            if (objRJCQt16 == null) {
                objRJCQt16 = "";
            }
            uax1Qkb.addDataInResult(str, objRJCQt16);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(Uax1Qkb.this, this.eLbhX59K, null, false, 6, null);
        }
    }

    public Uax1Qkb() {
        super("paytmFetchValuesForKeys");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        FetchValuesForKeysProvider fetchValuesForKeysProviderBsO5Vo = (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) ? null : mY3jRDUI84.bsO5Vo();
        if (fetchValuesForKeysProviderBsO5Vo == null) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "dataProvider:" + fetchValuesForKeysProviderBsO5Vo);
            sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'FetchValuesForKeysProvider'");
            return false;
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "dataProvider:" + fetchValuesForKeysProviderBsO5Vo);
        JSONObject params = event.getParams();
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "params:" + params);
        JSONArray jSONArrayOptJSONArray = params != null ? params.optJSONArray(CJRConstants.KEY_KEYS) : null;
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "keysArray Size:" + (jSONArrayOptJSONArray != null ? Integer.valueOf(jSONArrayOptJSONArray.length()) : null));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 1) {
            Object obj = jSONArrayOptJSONArray.get(0);
            if (obj instanceof String) {
                fetchValuesForKeysProviderBsO5Vo.provideValuesForKeys((String) obj, new MY3jR(obj, event));
            }
        } else if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt instanceof String) {
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "key is String" + objOpt);
                    fetchValuesForKeysProviderBsO5Vo.provideValuesForKeys((String) objOpt, new AAnYcst(objOpt));
                }
            }
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "sendSuccessResult");
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
        }
        return true;
    }

    public final void mTWLV(String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Object dataInResult = getDataInResult(key);
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "addValueInResult key:" + key);
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "addValueInResult value:" + dataInResult);
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "addValueInResult valueToInsert:" + obj);
        if (dataInResult == null || Intrinsics.areEqual("", dataInResult)) {
            if (obj == null) {
                obj = "";
            }
            addDataInResult(key, obj);
        }
    }

    public final Object rJCQt16(Object obj, String str) {
        if ((obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof String) || (obj instanceof Double) || (obj instanceof Byte) || (obj instanceof Short) || obj == null || (obj instanceof Character)) {
            return obj;
        }
        JSONObject jSONObject = new JSONObject(new Gson().toJson(obj));
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "onResult key:" + str);
        ycaGN.eszJ2B0a("PhoenixFetchValuesForKeysPlugin", "onResult value:Object-" + jSONObject);
        return jSONObject;
    }
}
