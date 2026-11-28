package net.one97.paytm.common.entity.prime.userofferdetail;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ContentShowCase implements IJRDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3910id;

    @SerializedName("layout")
    private String layout;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_VIEWS)
    private ArrayList<CJRHomePageLayoutV2> views;

    public String getId() {
        return this.f3910id;
    }

    public String getLayout() {
        return this.layout;
    }

    public ArrayList<CJRHomePageLayoutV2> getViews() {
        return this.views;
    }
}
