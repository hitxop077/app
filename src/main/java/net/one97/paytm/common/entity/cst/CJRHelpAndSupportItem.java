package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHelpAndSupportItem implements IJRDataModel {

    @SerializedName("cancellation_allowed")
    int cancellationAllowed;

    @SerializedName("category_id")
    int categoryId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    int f3892id;

    @SerializedName("is_active")
    int isActive;

    @SerializedName("is_admin_user")
    int isAdminUser;

    @SerializedName("is_call_allowed")
    int isCallAllowed;

    @SerializedName("is_customer_user")
    int isCustomerUser;

    @SerializedName("is_email_allowed")
    int isEmailAllowed;

    @SerializedName("is_fc_owner")
    int isFcOwner;

    @SerializedName("is_merchant_owner")
    int isMerchantOwner;

    @SerializedName(SFMiYa.IS_MERCHANT_USER)
    int isMerchantUser;

    @SerializedName("is_paytm_owner")
    int isPaytmOwner;

    @SerializedName("is_replaced_order")
    int isReplacedOrder;

    @SerializedName("is_version")
    int isVersion;

    @SerializedName("level")
    int level;

    @SerializedName("meta_data")
    CJRHelpAndSupportMetaItem metaData;

    @SerializedName("order_state")
    int orderState;

    @SerializedName("out_of_stock")
    int outOfStock;

    @SerializedName("parent_issue_id")
    int parentIssueId;

    @SerializedName("raise_ticket_allowed")
    int raise_ticketAllowed;

    @SerializedName("replacement_allowed")
    int replacementAllowed;

    @SerializedName("return_allowed")
    int returnAllowed;

    @SerializedName("vertical_id")
    int verticalId;

    @SerializedName("serialVersionUID")
    private final Long serialVersionUID = 1L;

    @SerializedName("message")
    String message = null;

    @SerializedName("comments")
    String comments = null;

    @SerializedName("issue_text")
    String issueText = null;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    String icon = null;

    @SerializedName("order_flag")
    String orderFlag = null;

    @SerializedName("priority")
    String priority = null;

    @SerializedName("is_bank")
    String isBank = null;

    /* JADX INFO: compiled from: Obfuscated */
    public enum ItemType {
        RECHARGE(SFMiYa.CST_RECHARGE_VERTICAL_ID),
        SHOPPING(SFMiYa.SHOPPING_ID),
        ADD_MONEY_TO_WALLET(SFMiYa.ADDING_MONEY_TO_WALLET),
        WALLET(SFMiYa.PAYMENTS_USING_WALLET),
        BANK(1000505),
        TRAVEL(1000506),
        TICKETS(1000507),
        GOLD(SFMiYa.CST_PAYTM_GOLD_VERTICAL_ID),
        FINANCIAL_SERVICES(SFMiYa.CST_INSURANCE_VERTICAL_ID),
        LOGIN_SIGN_UP(SFMiYa.MANAGING_PAYTM_ACCOUNT),
        UPGRADE_YOUR_WALLET(1000511),
        SAVING_BANK_ACCOUNT(1000512),
        PRIVACY_AND_SECURITY(1000513),
        FOR_MERCHANTS(1000514),
        FAQ(1000515),
        ARCHIVED_ITEMS(1000516),
        UPI(1000517);

        private int code;

        ItemType(int i10) {
            this.code = i10;
        }

        public int getCode() {
            return this.code;
        }
    }

    public int getCancellationAllowed() {
        return this.cancellationAllowed;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public String getComments() {
        return this.comments;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f3892id;
    }

    public int getIsActive() {
        return this.isActive;
    }

    public int getIsAdminUser() {
        return this.isAdminUser;
    }

    public String getIsBank() {
        return this.isBank;
    }

    public int getIsCallAllowed() {
        return this.isCallAllowed;
    }

    public int getIsCustomerUser() {
        return this.isCustomerUser;
    }

    public int getIsEmailAllowed() {
        return this.isEmailAllowed;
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

    public int getIsVersion() {
        return this.isVersion;
    }

    public String getIssueText() {
        return this.issueText;
    }

    public ItemType getItemType() {
        for (ItemType itemType : ItemType.values()) {
            if (itemType.getCode() == this.f3892id) {
                return itemType;
            }
        }
        return null;
    }

    public int getLevel() {
        return this.level;
    }

    public String getMessage() {
        return this.message;
    }

    public CJRHelpAndSupportMetaItem getMetaData() {
        return this.metaData;
    }

    public String getOrderFlag() {
        return this.orderFlag;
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

    public String getPriority() {
        return this.priority;
    }

    public int getRaise_ticketAllowed() {
        return this.raise_ticketAllowed;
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

    public boolean isArchivedIssue() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getArchivedIssues() == null) ? false : true;
    }

    public boolean isBankItem() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getBankHomepage() == null) ? false : true;
    }

    public boolean isFastTagItem() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getFasttagHomePage() == null) ? false : true;
    }

    public boolean isGvItem() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getGvHomePage() == null) ? false : true;
    }

    public boolean isLevel1Item() {
        return (isUpiItem() || isBankItem() || isWalletItem() || isRecentOrdersItem() || isRecentOrdersMallItem() || isWebviewHomepage() || isArchivedIssue()) ? false : true;
    }

    public boolean isRecentOrdersItem() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getRecentOrdersHomepage() == null) ? false : true;
    }

    public boolean isRecentOrdersMallItem() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getRecentOrdersHomepageMall() == null) ? false : true;
    }

    public boolean isUpiItem() {
        return this.f3892id == 1000517;
    }

    public boolean isWalletItem() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getWalletHomepage() == null) ? false : true;
    }

    public boolean isWebviewHomepage() {
        CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem = this.metaData;
        return (cJRHelpAndSupportMetaItem == null || cJRHelpAndSupportMetaItem.getWebviewHomepage() == null) ? false : true;
    }

    public void setCancellationAllowed(int i10) {
        this.cancellationAllowed = i10;
    }

    public void setCategoryId(int i10) {
        this.categoryId = i10;
    }

    public void setComments(String str) {
        this.comments = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(int i10) {
        this.f3892id = i10;
    }

    public void setIsActive(int i10) {
        this.isActive = i10;
    }

    public void setIsAdminUser(int i10) {
        this.isAdminUser = i10;
    }

    public void setIsBank(String str) {
        this.isBank = str;
    }

    public void setIsCallAllowed(int i10) {
        this.isCallAllowed = i10;
    }

    public void setIsCustomerUser(int i10) {
        this.isCustomerUser = i10;
    }

    public void setIsEmailAllowed(int i10) {
        this.isEmailAllowed = i10;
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

    public void setIsVersion(int i10) {
        this.isVersion = i10;
    }

    public void setIssueText(String str) {
        this.issueText = str;
    }

    public void setLevel(int i10) {
        this.level = i10;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMetaData(CJRHelpAndSupportMetaItem cJRHelpAndSupportMetaItem) {
        this.metaData = cJRHelpAndSupportMetaItem;
    }

    public void setOrderFlag(String str) {
        this.orderFlag = str;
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

    public void setPriority(String str) {
        this.priority = str;
    }

    public void setRaise_ticketAllowed(int i10) {
        this.raise_ticketAllowed = i10;
    }

    public void setReplacementAllowed(int i10) {
        this.replacementAllowed = i10;
    }

    public void setReturnAllowed(int i10) {
        this.returnAllowed = i10;
    }

    public void setVerticalId(int i10) {
        this.verticalId = i10;
    }
}
