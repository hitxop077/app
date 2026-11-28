package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MinKycDetails implements IJRDataModel {

    @SerializedName("isMinKyc")
    private boolean mIsMinKyc;

    @SerializedName(SFMiYa.KEY_KYC_STATE)
    private String mKycState;

    public boolean getmIsMinKyc() {
        return this.mIsMinKyc;
    }

    public String getmKycState() {
        return this.mKycState;
    }

    public void setmIsMinKyc(boolean z10) {
        this.mIsMinKyc = z10;
    }

    public void setmKycState(String str) {
        this.mKycState = str;
    }
}
