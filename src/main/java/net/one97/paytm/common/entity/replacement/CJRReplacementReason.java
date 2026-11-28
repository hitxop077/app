package net.one97.paytm.common.entity.replacement;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.CJRTransaction;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJROrderList;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRReplacementReason implements IJRDataModel, Cloneable {
    private static final long serialVersionUID = 1;

    @SerializedName("allTransaction")
    private ArrayList<CJRTransaction> allTransaction;

    @SerializedName("cancellation_allowed")
    private int cancellationAllowed;

    @SerializedName("category_id")
    private int categoryId;

    @SerializedName("child")
    private ArrayList<CJRReplacementReason> childList;

    @SerializedName("comments")
    private String comments;

    @SerializedName("display_text")
    private String displayText;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private int f3914id;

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

    @SerializedName(SFMiYa.IS_MERCHANT_USER)
    private int isMerchantUser;

    @SerializedName("is_paytm_owner")
    private int isPaytmOwner;

    @SerializedName("is_replaced_order")
    private int isReplacedOrder;

    @SerializedName("children")
    private ArrayList<CJRReplacementReason> issueReasonsList;

    @SerializedName("issue_text")
    private String issueText;

    @SerializedName("message")
    private String message;

    @SerializedName("meta_data")
    private CSTReasonsMetaData metaData;

    @SerializedName("orderLists")
    private ArrayList<CJROrderList> orderLists;

    @SerializedName("order_state")
    private int orderState;

    @SerializedName("out_of_stock")
    private int outOfStock;

    @SerializedName("pageType")
    private ReplacementPageType pageType;

    @SerializedName("parent_issue_id")
    private int parentIssueId;

    @SerializedName("paymentBankTransactions")
    private ArrayList<Object> paymentBankTransactions;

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

    public ArrayList<CJRTransaction> getAllTransaction() {
        return this.allTransaction;
    }

    public int getCancellationAllowed() {
        return this.cancellationAllowed;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public ArrayList<CJRReplacementReason> getChildList() {
        ArrayList<CJRReplacementReason> arrayList = this.childList;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<CJRReplacementReason> arrayList2 = this.issueReasonsList;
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

    public String getDisplayText() {
        return this.displayText;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f3914id;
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

    public ArrayList<CJRReplacementReason> getIssueReasonsList() {
        return this.issueReasonsList;
    }

    public String getIssueText() {
        return this.issueText;
    }

    public String getMessage() {
        return this.message;
    }

    public CSTReasonsMetaData getMetaData() {
        return this.metaData;
    }

    public ArrayList<CJROrderList> getOrderLists() {
        return this.orderLists;
    }

    public int getOrderState() {
        return this.orderState;
    }

    public int getOutOfStock() {
        return this.outOfStock;
    }

    public ReplacementPageType getPageType() {
        return this.pageType;
    }

    public int getParentIssueId() {
        return this.parentIssueId;
    }

    public int getParentPos() {
        return this.parentPos;
    }

    public ArrayList<Object> getPaymentBankTransactions() {
        return this.paymentBankTransactions;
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

    public void setAllTransaction(ArrayList<CJRTransaction> arrayList) {
        this.allTransaction = arrayList;
    }

    public void setCancellationAllowed(int i10) {
        this.cancellationAllowed = i10;
    }

    public void setCategoryId(int i10) {
        this.categoryId = i10;
    }

    public void setChildList(ArrayList<CJRReplacementReason> arrayList) {
        this.childList = arrayList;
    }

    public void setChildPos(int i10) {
        this.childPos = i10;
    }

    public void setComments(String str) {
        this.comments = str;
    }

    public void setDisplayText(String str) {
        this.displayText = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(int i10) {
        this.f3914id = i10;
    }

    public void setIsActive(int i10) {
        this.isActive = i10;
    }

    public void setIsAdminUser(int i10) {
        this.isAdminUser = i10;
    }

    public void setIsCallAllowed(boolean z10) {
        this.isCallAllowed = !z10 ? 0 : 1;
    }

    public void setIsCustomerUser(int i10) {
        this.isCustomerUser = i10;
    }

    public void setIsEmailAllowed(boolean z10) {
        this.isEmailAllowed = !z10 ? 0 : 1;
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

    public void setIssueReasonsList(ArrayList<CJRReplacementReason> arrayList) {
        this.issueReasonsList = arrayList;
    }

    public void setIssueText(String str) {
        this.issueText = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMetaData(CSTReasonsMetaData cSTReasonsMetaData) {
        this.metaData = cSTReasonsMetaData;
    }

    public void setOrderLists(ArrayList<CJROrderList> arrayList) {
        this.orderLists = arrayList;
    }

    public void setOrderState(int i10) {
        this.orderState = i10;
    }

    public void setOutOfStock(int i10) {
        this.outOfStock = i10;
    }

    public void setPageType(ReplacementPageType replacementPageType) {
        this.pageType = replacementPageType;
    }

    public void setParentIssueId(int i10) {
        this.parentIssueId = i10;
    }

    public void setParentPos(int i10) {
        this.parentPos = i10;
    }

    public void setPaymentBankTransactions(ArrayList<Object> arrayList) {
        this.paymentBankTransactions = arrayList;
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

    public CJRReplacementReason clone() throws CloneNotSupportedException {
        return (CJRReplacementReason) super.clone();
    }

    public void setIsCallAllowed(int i10) {
        this.isCallAllowed = i10;
    }

    public void setIsEmailAllowed(int i10) {
        this.isEmailAllowed = i10;
    }
}
