package net.one97.paytm.common.entity.shopping;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRActionResponse extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("post_actions")
    private List<CJRActiveMetroTicketModel> activeMetroTickets;

    @SerializedName("cancelType")
    private String cancelType;

    @SerializedName("actions")
    private ArrayList<CJROrderSummaryAction> mActions;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("message")
    private String mMessage;

    @SerializedName("status")
    private int mStatus;

    @SerializedName("title ")
    private String mTitle;

    @SerializedName("passes")
    private List<CJRActiveMetroTicketModel> passes;

    @SerializedName("requestUrl")
    private String requestUrl;

    @SerializedName("tickets")
    private List<CJRActiveMetroTicketModel> tickets;

    public ArrayList<CJROrderSummaryAction> getActions() {
        return this.mActions;
    }

    public List<CJRActiveMetroTicketModel> getActiveMetroTickets() {
        return this.activeMetroTickets;
    }

    public String getCancelType() {
        return this.cancelType;
    }

    public String getError() {
        return this.mError;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public List<CJRActiveMetroTicketModel> getPasses() {
        return this.passes;
    }

    public String getRequestUrl() {
        return this.requestUrl;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public List<CJRActiveMetroTicketModel> getTickets() {
        return this.tickets;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        CJRActionResponse cJRActionResponse = (CJRActionResponse) gson.fromJson(str, (Class) getClass());
        cJRActionResponse.setRequestUrl(getRequestUrl());
        return cJRActionResponse;
    }

    public void setActiveMetroTickets(List<CJRActiveMetroTicketModel> list) {
        this.activeMetroTickets = list;
    }

    public void setCancelType(String str) {
        this.cancelType = str;
    }

    public void setRequestUrl(String str) {
        this.requestUrl = str;
    }
}
