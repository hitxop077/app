package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryMerchant implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.KEY_COMPANHY_NAME)
    private String mCompanyName;

    @SerializedName("display_name")
    private String mDisplayName;

    @SerializedName("email_id")
    private String mEmailId;

    public String getCompanyName() {
        return this.mCompanyName;
    }

    public String getDisplayName() {
        return this.mDisplayName;
    }

    public String getEmailId() {
        return this.mEmailId;
    }
}
