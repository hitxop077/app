package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRButtonPrefetch implements IJRDataModel {

    @SerializedName("prefetchObjOne")
    private CJRPrefetchObj prefetchObjOne;

    @SerializedName("prefetchObjZero")
    private CJRPrefetchObj prefetchObjZero;

    public CJRPrefetchObj getPrefetchObjOne() {
        return this.prefetchObjOne;
    }

    public CJRPrefetchObj getPrefetchObjZero() {
        return this.prefetchObjZero;
    }

    public void setPrefetchObjOne(CJRPrefetchObj cJRPrefetchObj) {
        this.prefetchObjOne = cJRPrefetchObj;
    }

    public void setPrefetchObjZero(CJRPrefetchObj cJRPrefetchObj) {
        this.prefetchObjZero = cJRPrefetchObj;
    }
}
