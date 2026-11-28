package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class ZKBAd extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("collectTxnSnackbarMsg")
    private String collectTxnSnackbarMsg;

    @SerializedName("collectTxnSnackbarMsgHeader")
    private String collectTxnSnackbarMsgHeader;

    @SerializedName("displayCollectTxnSnackbar")
    private String displayCollectTxnSnackbar;

    public String getCollectTxnSnackbarMsg() {
        return this.collectTxnSnackbarMsg;
    }

    public String getCollectTxnSnackbarMsgHeader() {
        return this.collectTxnSnackbarMsgHeader;
    }

    public String getDisplayCollectTxnSnackbar() {
        return this.displayCollectTxnSnackbar;
    }

    public void setCollectTxnSnackbarMsg(String str) {
        this.collectTxnSnackbarMsg = str;
    }

    public void setCollectTxnSnackbarMsgHeader(String str) {
        this.collectTxnSnackbarMsgHeader = str;
    }

    public void setDisplayCollectTxnSnackbar(String str) {
        this.displayCollectTxnSnackbar = str;
    }
}
