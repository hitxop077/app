package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.recharge.model.utility.CJRUtilityPrefetchV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityButtonObjectV4 implements IJRDataModel {

    @SerializedName("prefetch")
    private List<CJRUtilityPrefetchV2> prefetch;

    @SerializedName("prefetchMap")
    private Map<String, CJRUtilityPrefetchV2> prefetchMap;

    public Map<String, CJRUtilityPrefetchV2> getPrefetchMap() {
        List<CJRUtilityPrefetchV2> list = this.prefetch;
        if (list != null && !list.isEmpty() && this.prefetchMap == null) {
            this.prefetchMap = new HashMap(this.prefetch.size());
            for (int i10 = 0; i10 < this.prefetch.size(); i10++) {
                this.prefetchMap.put(String.valueOf(i10), this.prefetch.get(i10));
            }
        }
        return this.prefetchMap;
    }

    public void setPrefetchMap(Map<String, CJRUtilityPrefetchV2> map) {
        this.prefetchMap = map;
    }
}
