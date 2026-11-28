package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR$\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR$\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR0\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR0\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR$\u0010\u001f\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000fR$\u0010!\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00008\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R0\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00188\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR \u0010'\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010#\"\u0004\b)\u0010*R \u0010+\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R&\u00101\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u00104R0\u00105\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00188\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001cR\u0018\u00107\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000fR\u0018\u00109\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u000f¨\u0006;"}, d2 = {"Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "value", "", "status", "getStatus", "()I", "statusCode", "getStatusCode", "", "title", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "categoryMassage", "getCategoryMassage", "operatorReferenceNumber", "getOperatorReferenceNumber", AddMoneyConstants.THIRD_PARTY_ERROR, "getError", "", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "tickets", "getTickets", "()Ljava/util/List;", "passes", "getPasses", "generateTicketUrl", "getGenerateTicketUrl", "orderLevelActions", "getOrderLevelActions", "()Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "orderLevelWidgets", "getOrderLevelWidgets", "itemLevelActions", "getItemLevelActions", "setItemLevelActions", "(Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;)V", "metroSmartCard", "Lnet/one97/paytm/recharge/model/CJROSMetroSmartCard;", "getMetroSmartCard", "()Lnet/one97/paytm/recharge/model/CJROSMetroSmartCard;", "setMetroSmartCard", "(Lnet/one97/paytm/recharge/model/CJROSMetroSmartCard;)V", "actions", "getActions", "setActions", "(Ljava/util/List;)V", "verticalActions", "getVerticalActions", "turnAroundTimeMessage", "getTurnAroundTimeMessage", "operatorContactMessage", "getOperatorContactMessage", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJROSActionResponseV2 extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("actions")
    private List<CJROSActionItemV2> actions;

    @SerializedName("category_message")
    private String categoryMassage;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String error;

    @SerializedName("generate_ticket_url")
    private String generateTicketUrl;

    @SerializedName("item_level_actions")
    private CJROSActionResponseV2 itemLevelActions;

    @SerializedName("message")
    private String message;

    @SerializedName("metro_smart_card")
    private CJROSMetroSmartCard metroSmartCard;

    @SerializedName("operator_contact_message")
    private final String operatorContactMessage;

    @SerializedName("operator_reference_number")
    private String operatorReferenceNumber;

    @SerializedName("order_level_actions")
    private CJROSActionResponseV2 orderLevelActions;

    @SerializedName("order_level_widgets")
    private List<CJROSActionItemV2> orderLevelWidgets;

    @SerializedName("passes")
    private List<? extends CJRActiveMetroTicketModel> passes;

    @SerializedName("status")
    private int status;

    @SerializedName("statusCode")
    private int statusCode = -1;

    @SerializedName("tickets")
    private List<? extends CJRActiveMetroTicketModel> tickets;

    @SerializedName("title ")
    private String title;

    @SerializedName(alternate = {"TAT_message"}, value = "tat_message")
    private final String turnAroundTimeMessage;

    @SerializedName("verticalActions")
    private List<CJROSActionItemV2> verticalActions;

    public final List<CJROSActionItemV2> getActions() {
        return this.actions;
    }

    public final String getCategoryMassage() {
        return this.categoryMassage;
    }

    public final String getError() {
        return this.error;
    }

    public final String getGenerateTicketUrl() {
        return this.generateTicketUrl;
    }

    public final CJROSActionResponseV2 getItemLevelActions() {
        return this.itemLevelActions;
    }

    public final String getMessage() {
        return this.message;
    }

    public final CJROSMetroSmartCard getMetroSmartCard() {
        return this.metroSmartCard;
    }

    public final String getOperatorContactMessage() {
        return this.operatorContactMessage;
    }

    public final String getOperatorReferenceNumber() {
        return this.operatorReferenceNumber;
    }

    public final CJROSActionResponseV2 getOrderLevelActions() {
        return this.orderLevelActions;
    }

    public final List<CJROSActionItemV2> getOrderLevelWidgets() {
        return this.orderLevelWidgets;
    }

    public final List<CJRActiveMetroTicketModel> getPasses() {
        return this.passes;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final List<CJRActiveMetroTicketModel> getTickets() {
        return this.tickets;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTurnAroundTimeMessage() {
        return this.turnAroundTimeMessage;
    }

    public final List<CJROSActionItemV2> getVerticalActions() {
        return this.verticalActions;
    }

    public final void setActions(List<CJROSActionItemV2> list) {
        this.actions = list;
    }

    public final void setItemLevelActions(CJROSActionResponseV2 cJROSActionResponseV2) {
        this.itemLevelActions = cJROSActionResponseV2;
    }

    public final void setMetroSmartCard(CJROSMetroSmartCard cJROSMetroSmartCard) {
        this.metroSmartCard = cJROSMetroSmartCard;
    }
}
