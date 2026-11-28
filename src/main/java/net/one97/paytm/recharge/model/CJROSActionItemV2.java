package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00105\u001a\u00020\u001cH\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\u0013\u00107\u001a\u00020\"2\b\u00108\u001a\u0004\u0018\u000109H\u0096\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001e\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR0\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00172\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00178\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R \u0010&\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R \u0010)\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010 R \u0010,\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R \u0010/\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R \u00102\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u0010 ¨\u0006;"}, d2 = {"Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "<init>", "()V", "visibility", "", "getVisibility", "()I", "setVisibility", "(I)V", "toolbarVisibility", "getToolbarVisibility", "setToolbarVisibility", "visibilityMultiItem", "getVisibilityMultiItem", "setVisibilityMultiItem", "visibilityCategoryAction", "getVisibilityCategoryAction", "setVisibilityCategoryAction", "buttonType", "getButtonType", "setButtonType", "value", "", "actions", "getActions", "()Ljava/util/List;", "htmlMessage", "", "getHtmlMessage", "()Ljava/lang/String;", "setHtmlMessage", "(Ljava/lang/String;)V", "isEnabled", "", "()Z", "setEnabled", "(Z)V", Constants.EXTRA_BANK_PAYTYPE, "getPayType", "setPayType", "imageUrlGroupCare", "getImageUrlGroupCare", "setImageUrlGroupCare", "imageUrlShare", "getImageUrlShare", "setImageUrlShare", "smartlink", "getSmartlink", "setSmartlink", "filterId", "getFilterId", "setFilterId", "toString", "hashCode", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "Companion", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJROSActionItemV2 extends CJROrderSummaryAction {

    @SerializedName("actions")
    private List<CJROSActionItemV2> actions;

    @SerializedName("filter_id")
    private String filterId;

    @SerializedName("message_html")
    private String htmlMessage;

    @SerializedName("image_url_group_care")
    private String imageUrlGroupCare;

    @SerializedName("image_url_share")
    private String imageUrlShare;

    @SerializedName(SFMiYa.PAYTYPE_KEY_INSURANCE)
    private String payType;

    @SerializedName("smartlink")
    private String smartlink;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int BUTTON_TYPE_TEXT = 1;
    private static final int BUTTON_TYPE_BORDER = 2;
    private static final int BUTTON_TYPE_FILL = 3;
    private static final String ACTION_TYPE_AUTOMATIC = "automatic";
    private static final String ACTION_TYPE_SUBSCRIPTION = SDKConstants.GA_FLOWTYPE_SUBSCRIPTION;
    private static final String ACTION_TYPE_BILL_CONSENT = "billconsent";
    private static final String ACTION_TYPE_CANCEL_ORDER_ITEM = "cancelorderitem";
    private static final String ACTION_TYPE_PRE_SHIP_CANCEL = SFMiYa.WEEX_PRESHIP;
    private static final String ACTION_TYPE_CANCEL = DirectFormItemType.CANCEL;
    private static final String ACTION_TYPE_REPEAT = "repeat";
    private static final String ACTION_TYPE_REDIRECT_TO_CHAT = "redirectToChat";
    private static final String ACTION_TYPE_REPEAT_WITHOUT_AMOUNT = "repeatWithoutAmount";
    private static final String ACTION_TYPE_REDIRECT_TO_CATEGORY = "redirectToCategory";
    private static final String ACTION_TYPE_VIEW_DETAILS = "viewdetails";
    private static final String ACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS = "viewSubscriptionDetails";
    private static final String ACTION_TYPE_HELP = "help";
    private static final String ACTION_TYPE_PAYMENT_DETAILS = "paymentdetails";
    private static final String ACTION_TYPE_DOWNLOAD_INVOICE = SFMiYa.WEEX_DOWNLOAD_INVOICE;
    private static final String ACTION_TYPE_IMPS_REFUND = "impsRefund";
    private static final String ACTION_TYPE_STORE_FRONT = "storefront";
    private static final String ACTION_TYPE_PAYMENT_NOT_SHOWING = "paymentNotShowing";
    private static final String ACTION_TYPE_SHARE = "share";
    private static final String ACTION_TYPE_PRO_SHARE = "proShare";
    private static final String ACTION_TYPE_SHARE_VOUCHER_CODE = "shareVoucherCode";
    private static final String ACTION_TYPE_COPY_VOUCHER_CODE = "copyVoucherCode";
    private static final String ACTION_TYPE_HTML_BOTTOM_SHEET = "htmlBotttomSheet";
    private static final String ACTION_TYPE_TRACK_DELIVERY = "trackDelivery";
    private static final String ACTION_TYPE_DEEPLINK = "deeplink";
    private static final String ACTION_TYPE_SPLIT_BILL = "splitPayment";

    @SerializedName("visibility")
    private int visibility = -1;

    @SerializedName("toolbar_visibility")
    private int toolbarVisibility = -1;

    @SerializedName("visibility_multi_item")
    private int visibilityMultiItem = -1;

    @SerializedName("visibility_category_action")
    private int visibilityCategoryAction = -1;

    @SerializedName("button_type")
    private int buttonType = -1;

    @SerializedName("isEnabled")
    private boolean isEnabled = true;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b5\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000fR\u0014\u0010 \u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000fR\u0014\u0010\"\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000fR\u0014\u0010$\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000fR\u0014\u0010&\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000fR\u0014\u0010(\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000fR\u0014\u0010*\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000fR\u0014\u0010,\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u000fR\u0014\u0010.\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000fR\u0014\u00100\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u000fR\u0014\u00102\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u000fR\u0014\u00104\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000fR\u0014\u00106\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u000fR\u0014\u00108\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u000fR\u0014\u0010:\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u000fR\u0014\u0010<\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u000fR\u0014\u0010>\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u000fR\u0014\u0010@\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u000f¨\u0006B"}, d2 = {"Lnet/one97/paytm/recharge/model/CJROSActionItemV2$Companion;", "", "<init>", "()V", "BUTTON_TYPE_TEXT", "", "getBUTTON_TYPE_TEXT", "()I", "BUTTON_TYPE_BORDER", "getBUTTON_TYPE_BORDER", "BUTTON_TYPE_FILL", "getBUTTON_TYPE_FILL", "ACTION_TYPE_AUTOMATIC", "", "getACTION_TYPE_AUTOMATIC", "()Ljava/lang/String;", "ACTION_TYPE_SUBSCRIPTION", "getACTION_TYPE_SUBSCRIPTION", "ACTION_TYPE_BILL_CONSENT", "getACTION_TYPE_BILL_CONSENT", "ACTION_TYPE_CANCEL_ORDER_ITEM", "getACTION_TYPE_CANCEL_ORDER_ITEM", "ACTION_TYPE_PRE_SHIP_CANCEL", "getACTION_TYPE_PRE_SHIP_CANCEL", "ACTION_TYPE_CANCEL", "getACTION_TYPE_CANCEL", "ACTION_TYPE_REPEAT", "getACTION_TYPE_REPEAT", "ACTION_TYPE_REDIRECT_TO_CHAT", "getACTION_TYPE_REDIRECT_TO_CHAT", "ACTION_TYPE_REPEAT_WITHOUT_AMOUNT", "getACTION_TYPE_REPEAT_WITHOUT_AMOUNT", "ACTION_TYPE_REDIRECT_TO_CATEGORY", "getACTION_TYPE_REDIRECT_TO_CATEGORY", "ACTION_TYPE_VIEW_DETAILS", "getACTION_TYPE_VIEW_DETAILS", "ACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS", "getACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS", "ACTION_TYPE_HELP", "getACTION_TYPE_HELP", "ACTION_TYPE_PAYMENT_DETAILS", "getACTION_TYPE_PAYMENT_DETAILS", "ACTION_TYPE_DOWNLOAD_INVOICE", "getACTION_TYPE_DOWNLOAD_INVOICE", "ACTION_TYPE_IMPS_REFUND", "getACTION_TYPE_IMPS_REFUND", "ACTION_TYPE_STORE_FRONT", "getACTION_TYPE_STORE_FRONT", "ACTION_TYPE_PAYMENT_NOT_SHOWING", "getACTION_TYPE_PAYMENT_NOT_SHOWING", "ACTION_TYPE_SHARE", "getACTION_TYPE_SHARE", "ACTION_TYPE_PRO_SHARE", "getACTION_TYPE_PRO_SHARE", "ACTION_TYPE_SHARE_VOUCHER_CODE", "getACTION_TYPE_SHARE_VOUCHER_CODE", "ACTION_TYPE_COPY_VOUCHER_CODE", "getACTION_TYPE_COPY_VOUCHER_CODE", "ACTION_TYPE_HTML_BOTTOM_SHEET", "getACTION_TYPE_HTML_BOTTOM_SHEET", "ACTION_TYPE_TRACK_DELIVERY", "getACTION_TYPE_TRACK_DELIVERY", "ACTION_TYPE_DEEPLINK", "getACTION_TYPE_DEEPLINK", "ACTION_TYPE_SPLIT_BILL", "getACTION_TYPE_SPLIT_BILL", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getACTION_TYPE_AUTOMATIC() {
            return CJROSActionItemV2.ACTION_TYPE_AUTOMATIC;
        }

        public final String getACTION_TYPE_BILL_CONSENT() {
            return CJROSActionItemV2.ACTION_TYPE_BILL_CONSENT;
        }

        public final String getACTION_TYPE_CANCEL() {
            return CJROSActionItemV2.ACTION_TYPE_CANCEL;
        }

        public final String getACTION_TYPE_CANCEL_ORDER_ITEM() {
            return CJROSActionItemV2.ACTION_TYPE_CANCEL_ORDER_ITEM;
        }

        public final String getACTION_TYPE_COPY_VOUCHER_CODE() {
            return CJROSActionItemV2.ACTION_TYPE_COPY_VOUCHER_CODE;
        }

        public final String getACTION_TYPE_DEEPLINK() {
            return CJROSActionItemV2.ACTION_TYPE_DEEPLINK;
        }

        public final String getACTION_TYPE_DOWNLOAD_INVOICE() {
            return CJROSActionItemV2.ACTION_TYPE_DOWNLOAD_INVOICE;
        }

        public final String getACTION_TYPE_HELP() {
            return CJROSActionItemV2.ACTION_TYPE_HELP;
        }

        public final String getACTION_TYPE_HTML_BOTTOM_SHEET() {
            return CJROSActionItemV2.ACTION_TYPE_HTML_BOTTOM_SHEET;
        }

        public final String getACTION_TYPE_IMPS_REFUND() {
            return CJROSActionItemV2.ACTION_TYPE_IMPS_REFUND;
        }

        public final String getACTION_TYPE_PAYMENT_DETAILS() {
            return CJROSActionItemV2.ACTION_TYPE_PAYMENT_DETAILS;
        }

        public final String getACTION_TYPE_PAYMENT_NOT_SHOWING() {
            return CJROSActionItemV2.ACTION_TYPE_PAYMENT_NOT_SHOWING;
        }

        public final String getACTION_TYPE_PRE_SHIP_CANCEL() {
            return CJROSActionItemV2.ACTION_TYPE_PRE_SHIP_CANCEL;
        }

        public final String getACTION_TYPE_PRO_SHARE() {
            return CJROSActionItemV2.ACTION_TYPE_PRO_SHARE;
        }

        public final String getACTION_TYPE_REDIRECT_TO_CATEGORY() {
            return CJROSActionItemV2.ACTION_TYPE_REDIRECT_TO_CATEGORY;
        }

        public final String getACTION_TYPE_REDIRECT_TO_CHAT() {
            return CJROSActionItemV2.ACTION_TYPE_REDIRECT_TO_CHAT;
        }

        public final String getACTION_TYPE_REPEAT() {
            return CJROSActionItemV2.ACTION_TYPE_REPEAT;
        }

        public final String getACTION_TYPE_REPEAT_WITHOUT_AMOUNT() {
            return CJROSActionItemV2.ACTION_TYPE_REPEAT_WITHOUT_AMOUNT;
        }

        public final String getACTION_TYPE_SHARE() {
            return CJROSActionItemV2.ACTION_TYPE_SHARE;
        }

        public final String getACTION_TYPE_SHARE_VOUCHER_CODE() {
            return CJROSActionItemV2.ACTION_TYPE_SHARE_VOUCHER_CODE;
        }

        public final String getACTION_TYPE_SPLIT_BILL() {
            return CJROSActionItemV2.ACTION_TYPE_SPLIT_BILL;
        }

        public final String getACTION_TYPE_STORE_FRONT() {
            return CJROSActionItemV2.ACTION_TYPE_STORE_FRONT;
        }

        public final String getACTION_TYPE_SUBSCRIPTION() {
            return CJROSActionItemV2.ACTION_TYPE_SUBSCRIPTION;
        }

        public final String getACTION_TYPE_TRACK_DELIVERY() {
            return CJROSActionItemV2.ACTION_TYPE_TRACK_DELIVERY;
        }

        public final String getACTION_TYPE_VIEW_DETAILS() {
            return CJROSActionItemV2.ACTION_TYPE_VIEW_DETAILS;
        }

        public final String getACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS() {
            return CJROSActionItemV2.ACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS;
        }

        public final int getBUTTON_TYPE_BORDER() {
            return CJROSActionItemV2.BUTTON_TYPE_BORDER;
        }

        public final int getBUTTON_TYPE_FILL() {
            return CJROSActionItemV2.BUTTON_TYPE_FILL;
        }

        public final int getBUTTON_TYPE_TEXT() {
            return CJROSActionItemV2.BUTTON_TYPE_TEXT;
        }

        private Companion() {
        }
    }

    public boolean equals(Object other) {
        if (other instanceof CJROSActionItemV2) {
            return StringsKt.equals(getmType(), ((CJROSActionItemV2) other).getmType(), true);
        }
        return false;
    }

    public final List<CJROSActionItemV2> getActions() {
        return this.actions;
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final String getFilterId() {
        return this.filterId;
    }

    public final String getHtmlMessage() {
        return this.htmlMessage;
    }

    public final String getImageUrlGroupCare() {
        return this.imageUrlGroupCare;
    }

    public final String getImageUrlShare() {
        return this.imageUrlShare;
    }

    public final String getPayType() {
        return this.payType;
    }

    public final String getSmartlink() {
        return this.smartlink;
    }

    public final int getToolbarVisibility() {
        return this.toolbarVisibility;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public final int getVisibilityCategoryAction() {
        return this.visibilityCategoryAction;
    }

    public final int getVisibilityMultiItem() {
        return this.visibilityMultiItem;
    }

    public int hashCode() {
        String str = getmType();
        if (str != null) {
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                return lowerCase.hashCode();
            }
        }
        return super.hashCode();
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void setButtonType(int i10) {
        this.buttonType = i10;
    }

    public final void setEnabled(boolean z10) {
        this.isEnabled = z10;
    }

    public final void setFilterId(String str) {
        this.filterId = str;
    }

    public final void setHtmlMessage(String str) {
        this.htmlMessage = str;
    }

    public final void setImageUrlGroupCare(String str) {
        this.imageUrlGroupCare = str;
    }

    public final void setImageUrlShare(String str) {
        this.imageUrlShare = str;
    }

    public final void setPayType(String str) {
        this.payType = str;
    }

    public final void setSmartlink(String str) {
        this.smartlink = str;
    }

    public final void setToolbarVisibility(int i10) {
        this.toolbarVisibility = i10;
    }

    public final void setVisibility(int i10) {
        this.visibility = i10;
    }

    public final void setVisibilityCategoryAction(int i10) {
        this.visibilityCategoryAction = i10;
    }

    public final void setVisibilityMultiItem(int i10) {
        this.visibilityMultiItem = i10;
    }

    public String toString() {
        String str = getmType();
        if (str != null) {
            return str;
        }
        String label = getLabel();
        return label == null ? "" : label;
    }
}
