package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class N1vNRFSd extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    private static final long serialVersionUID = 1;

    @SerializedName("cancellation_allowed")
    private int cancellationAllowed;

    @SerializedName("category_id")
    private int categoryId;

    @SerializedName("child")
    private ArrayList<N1vNRFSd> childList;

    @SerializedName("comments")
    private String comments;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private int f4074id;

    @SerializedName("is_active")
    private int isActive;

    @SerializedName("is_admin_user")
    private int isAdminUser;

    @SerializedName("is_call_allowed")
    private int isCallAllowed;

    @SerializedName("is_customer_user")
    private int isCustomerUser;

    @SerializedName("is_email_allowed")
    private int isEmailAllowed;

    @SerializedName("is_fc_owner")
    private int isFcOwner;

    @SerializedName("is_merchant_owner")
    private int isMerchantOwner;

    @SerializedName(p497q7.SFMiYa.IS_MERCHANT_USER)
    private int isMerchantUser;

    @SerializedName("is_paytm_owner")
    private int isPaytmOwner;

    @SerializedName("is_replaced_order")
    private int isReplacedOrder;

    @SerializedName("children")
    private ArrayList<N1vNRFSd> issueReasonsList;

    @SerializedName("issue_text")
    private String issueText;

    @SerializedName("message")
    private String message;

    @SerializedName("meta_data")
    private XbU7b metaData;

    @SerializedName("order_state")
    private int orderState;

    @SerializedName("out_of_stock")
    private int outOfStock;

    @SerializedName("parent_issue_id")
    private int parentIssueId;

    @SerializedName("raise_ticket_allowed")
    private int raiseTicketAllowed;

    @SerializedName("replacement_allowed")
    private int replacementAllowed;

    @SerializedName("return_allowed")
    private int returnAllowed;

    @SerializedName("vertical_id")
    private int verticalId;

    @SerializedName("parentPos")
    int parentPos = -1;

    @SerializedName("childPos")
    int childPos = -1;

    @SerializedName("isSelected")
    boolean isSelected = false;

    public int getCancellationAllowed() {
        return this.cancellationAllowed;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public ArrayList<N1vNRFSd> getChildList() {
        ArrayList<N1vNRFSd> arrayList = this.childList;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<N1vNRFSd> arrayList2 = this.issueReasonsList;
        if (arrayList2 == null) {
            return new ArrayList<>();
        }
        this.childList = arrayList2;
        return arrayList2;
    }

    public int getChildPos() {
        return this.childPos;
    }

    public String getComments() {
        return this.comments;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f4074id;
    }

    public int getIsActive() {
        return this.isActive;
    }

    public int getIsAdminUser() {
        return this.isAdminUser;
    }

    public boolean getIsCallAllowed() {
        return this.isCallAllowed == 1;
    }

    public int getIsCustomerUser() {
        return this.isCustomerUser;
    }

    public boolean getIsEmailAllowed() {
        return this.isEmailAllowed == 1;
    }

    public int getIsFcOwner() {
        return this.isFcOwner;
    }

    public int getIsMerchantOwner() {
        return this.isMerchantOwner;
    }

    public int getIsMerchantUser() {
        return this.isMerchantUser;
    }

    public int getIsPaytmOwner() {
        return this.isPaytmOwner;
    }

    public int getIsReplacedOrder() {
        return this.isReplacedOrder;
    }

    public ArrayList<N1vNRFSd> getIssueReasonsList() {
        return this.issueReasonsList;
    }

    public String getIssueText() {
        return this.issueText;
    }

    public String getMessage() {
        return this.message;
    }

    public XbU7b getMetaData() {
        return this.metaData;
    }

    public int getOrderState() {
        return this.orderState;
    }

    public int getOutOfStock() {
        return this.outOfStock;
    }

    public int getParentIssueId() {
        return this.parentIssueId;
    }

    public int getParentPos() {
        return this.parentPos;
    }

    public int getRaiseTicketAllowed() {
        return this.raiseTicketAllowed;
    }

    public int getReplacementAllowed() {
        return this.replacementAllowed;
    }

    public int getReturnAllowed() {
        return this.returnAllowed;
    }

    public int getVerticalId() {
        return this.verticalId;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setCancellationAllowed(int i10) {
        this.cancellationAllowed = i10;
    }

    public void setCategoryId(int i10) {
        this.categoryId = i10;
    }

    public void setChildList(ArrayList<N1vNRFSd> arrayList) {
        this.childList = arrayList;
    }

    public void setChildPos(int i10) {
        this.childPos = i10;
    }

    public void setComments(String str) {
        this.comments = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(int i10) {
        this.f4074id = i10;
    }

    public void setIsActive(int i10) {
        this.isActive = i10;
    }

    public void setIsAdminUser(int i10) {
        this.isAdminUser = i10;
    }

    public void setIsCallAllowed(boolean z10) {
        this.isCallAllowed = z10 ? 1 : 0;
    }

    public void setIsCustomerUser(int i10) {
        this.isCustomerUser = i10;
    }

    public void setIsEmailAllowed(boolean z10) {
        this.isEmailAllowed = z10 ? 1 : 0;
    }

    public void setIsFcOwner(int i10) {
        this.isFcOwner = i10;
    }

    public void setIsMerchantOwner(int i10) {
        this.isMerchantOwner = i10;
    }

    public void setIsMerchantUser(int i10) {
        this.isMerchantUser = i10;
    }

    public void setIsPaytmOwner(int i10) {
        this.isPaytmOwner = i10;
    }

    public void setIsReplacedOrder(int i10) {
        this.isReplacedOrder = i10;
    }

    public void setIssueReasonsList(ArrayList<N1vNRFSd> arrayList) {
        this.issueReasonsList = arrayList;
    }

    public void setIssueText(String str) {
        this.issueText = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMetaData(XbU7b xbU7b) {
        this.metaData = xbU7b;
    }

    public void setOrderState(int i10) {
        this.orderState = i10;
    }

    public void setOutOfStock(int i10) {
        this.outOfStock = i10;
    }

    public void setParentIssueId(int i10) {
        this.parentIssueId = i10;
    }

    public void setParentPos(int i10) {
        this.parentPos = i10;
    }

    public void setRaiseTicketAllowed(int i10) {
        this.raiseTicketAllowed = i10;
    }

    public void setReplacementAllowed(int i10) {
        this.replacementAllowed = i10;
    }

    public void setReturnAllowed(int i10) {
        this.returnAllowed = i10;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setVerticalId(int i10) {
        this.verticalId = i10;
    }

    public String toString() {
        return this.issueText;
    }

    public void setIsCallAllowed(int i10) {
        this.isCallAllowed = i10;
    }

    public void setIsEmailAllowed(int i10) {
        this.isEmailAllowed = i10;
    }
}
