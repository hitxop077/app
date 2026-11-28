package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRNextStepSubtitle implements IJRDataModel {

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getHeading() {
        return this.heading;
    }
}
