package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRZeroEMIItemInfo implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("zero_emi_cashback")
    private int zeroEMICashback;

    @SerializedName("zero_emi_cashback_text")
    private String zeroEMICashbackText;

    @SerializedName("zero_emi_cashback_title")
    private String zeroEMICashbackTitle;

    public int getZeroEMICashback() {
        return this.zeroEMICashback;
    }

    public String getZeroEMICashbackText() {
        return this.zeroEMICashbackText;
    }

    public String getZeroEMICashbackTitle() {
        return this.zeroEMICashbackTitle;
    }
}
