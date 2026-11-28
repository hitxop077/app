package net.one97.paytm.recharge.model.v4;

import Ac.RFQ3AA8;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRGroupDisplay;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;
import net.one97.paytm.recharge.model.rechargeutility.UnsubscribeApiResponse;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:&\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001&*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNO¨\u0006P"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "", "<init>", "()V", "startOperatorListActivity", "startLocationActivity", "removeBbpsLogo", "addBBPSLogo", "getLocalLocation", "setText", "removeExtraFilteredGroup", "removeAllInputFields", "resetUI", "clearProduct", "updateSelectedItem", "showAlertDialog", "showNotMandatoryFields", "openAutomaticAddNewBill", "openPostOrderSummaryActivity", "openRechargePaymentActivity", "openCouponsActivity", "proceedToVerify", "openUpdateAppVersionScreen", "saveRechargeCart", "saveRechargePayment", "openSetupAutomaticSelectDurationActivity", "openManageAutomaticActivity", "updateUnsubscribeBillResponse", "resetRadioButton", "updateProductResponseOnDTH", "onRecentClickCheckRcChange", "checkAndHandlePreFillForm", "openSubscriberBottomSheet", "setIsBillConsentSetSuccessfully", "showMyBill", "updateAmountField", "errorInFetchAmountField", "onContainsError", "sendProductNotSelectedHawkEyeEvent", "sendBillFetchSuccessfullEvent", "sendBillFetchFailEvent", "nextGroupingDataLoaded", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$addBBPSLogo;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$checkAndHandlePreFillForm;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$clearProduct;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$errorInFetchAmountField;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$getLocalLocation;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$nextGroupingDataLoaded;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$onContainsError;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$onRecentClickCheckRcChange;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openAutomaticAddNewBill;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openCouponsActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openManageAutomaticActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openPostOrderSummaryActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openRechargePaymentActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openSetupAutomaticSelectDurationActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openSubscriberBottomSheet;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openUpdateAppVersionScreen;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$proceedToVerify;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$removeAllInputFields;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$removeBbpsLogo;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$removeExtraFilteredGroup;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$resetRadioButton;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$resetUI;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$saveRechargeCart;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$saveRechargePayment;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$sendBillFetchFailEvent;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$sendBillFetchSuccessfullEvent;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$sendProductNotSelectedHawkEyeEvent;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$setIsBillConsentSetSuccessfully;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$setText;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$showAlertDialog;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$showMyBill;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$showNotMandatoryFields;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$startLocationActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$startOperatorListActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateAmountField;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateProductResponseOnDTH;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateSelectedItem;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateUnsubscribeBillResponse;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CJRInstruct {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$addBBPSLogo;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "bbpsLogoUrl", "", "<init>", "(Ljava/lang/String;)V", "getBbpsLogoUrl", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class addBBPSLogo extends CJRInstruct {
        private final String bbpsLogoUrl;

        public addBBPSLogo(String str) {
            super(null);
            this.bbpsLogoUrl = str;
        }

        public final String getBbpsLogoUrl() {
            return this.bbpsLogoUrl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$checkAndHandlePreFillForm;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class checkAndHandlePreFillForm extends CJRInstruct {
        public checkAndHandlePreFillForm() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$clearProduct;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class clearProduct extends CJRInstruct {
        public clearProduct() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$errorInFetchAmountField;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class errorInFetchAmountField extends CJRInstruct {
        public errorInFetchAmountField() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$getLocalLocation;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "groupLevel", "", "groupName", "", "<init>", "(ILjava/lang/String;)V", "getGroupLevel", "()I", "getGroupName", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class getLocalLocation extends CJRInstruct {
        private final int groupLevel;
        private final String groupName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public getLocalLocation(int i10, String groupName) {
            super(null);
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            this.groupLevel = i10;
            this.groupName = groupName;
        }

        public final int getGroupLevel() {
            return this.groupLevel;
        }

        public final String getGroupName() {
            return this.groupName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$nextGroupingDataLoaded;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class nextGroupingDataLoaded extends CJRInstruct {
        public nextGroupingDataLoaded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$onContainsError;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "message", "", Item.KEY_TAG, "hawkEyeModel", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getMessage", "()Ljava/lang/String;", "getTag", "getHawkEyeModel", "()Ljava/lang/Object;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class onContainsError extends CJRInstruct {
        private final Object hawkEyeModel;
        private final String message;
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public onContainsError(String str, String tag, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.message = str;
            this.tag = tag;
            this.hawkEyeModel = obj;
        }

        public final Object getHawkEyeModel() {
            return this.hawkEyeModel;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTag() {
            return this.tag;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$onRecentClickCheckRcChange;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class onRecentClickCheckRcChange extends CJRInstruct {
        public onRecentClickCheckRcChange() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openAutomaticAddNewBill;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "cjrRechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "<init>", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;)V", "getCjrRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openAutomaticAddNewBill extends CJRInstruct {
        private final CJRRechargeCart cjrRechargeCart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public openAutomaticAddNewBill(CJRRechargeCart cjrRechargeCart) {
            super(null);
            Intrinsics.checkNotNullParameter(cjrRechargeCart, "cjrRechargeCart");
            this.cjrRechargeCart = cjrRechargeCart;
        }

        public final CJRRechargeCart getCjrRechargeCart() {
            return this.cjrRechargeCart;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openCouponsActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "categoryName", "", "rechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "protectionUrl", SFMiYa.RECHARGE_DEALS_FAST_FORWARD, "", "groupFieldValues", "dealsMessage", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/CJRRechargeCart;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryName", "()Ljava/lang/String;", "getRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getProtectionUrl", "getDealsFastForward", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGroupFieldValues", "getDealsMessage", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openCouponsActivity extends CJRInstruct {
        private final String categoryName;
        private final Boolean dealsFastForward;
        private final String dealsMessage;
        private final String groupFieldValues;
        private final String protectionUrl;
        private final CJRRechargeCart rechargeCart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public openCouponsActivity(String categoryName, CJRRechargeCart cJRRechargeCart, String str, Boolean bool, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            this.categoryName = categoryName;
            this.rechargeCart = cJRRechargeCart;
            this.protectionUrl = str;
            this.dealsFastForward = bool;
            this.groupFieldValues = str2;
            this.dealsMessage = str3;
        }

        public final String getCategoryName() {
            return this.categoryName;
        }

        public final Boolean getDealsFastForward() {
            return this.dealsFastForward;
        }

        public final String getDealsMessage() {
            return this.dealsMessage;
        }

        public final String getGroupFieldValues() {
            return this.groupFieldValues;
        }

        public final String getProtectionUrl() {
            return this.protectionUrl;
        }

        public final CJRRechargeCart getRechargeCart() {
            return this.rechargeCart;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openManageAutomaticActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "fragment", "Landroidx/fragment/app/Fragment;", "activity", "Landroidx/fragment/app/FragmentActivity;", RFQ3AA8.GTM_KEY_PDP_RECENTLY_VIEWED_SIMILAR_PRODUCT, "Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrder;", "subscriptionModel", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionItemModel;", SFMiYa.EXTRAS, "Landroid/os/Bundle;", "<init>", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrder;Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionItemModel;Landroid/os/Bundle;)V", "getFragment", "()Landroidx/fragment/app/Fragment;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getRecent", "()Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrder;", "getSubscriptionModel", "()Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionItemModel;", "getExtras", "()Landroid/os/Bundle;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openManageAutomaticActivity extends CJRInstruct {
        private final FragmentActivity activity;
        private final Bundle extras;
        private final Fragment fragment;
        private final CJRFrequentOrder recent;
        private final CJRAutomaticSubscriptionItemModel subscriptionModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public openManageAutomaticActivity(Fragment fragment, FragmentActivity fragmentActivity, CJRFrequentOrder recent, CJRAutomaticSubscriptionItemModel subscriptionModel, Bundle bundle) {
            super(null);
            Intrinsics.checkNotNullParameter(recent, "recent");
            Intrinsics.checkNotNullParameter(subscriptionModel, "subscriptionModel");
            this.fragment = fragment;
            this.activity = fragmentActivity;
            this.recent = recent;
            this.subscriptionModel = subscriptionModel;
            this.extras = bundle;
        }

        public final FragmentActivity getActivity() {
            return this.activity;
        }

        public final Bundle getExtras() {
            return this.extras;
        }

        public final Fragment getFragment() {
            return this.fragment;
        }

        public final CJRFrequentOrder getRecent() {
            return this.recent;
        }

        public final CJRAutomaticSubscriptionItemModel getSubscriptionModel() {
            return this.subscriptionModel;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openPostOrderSummaryActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "rechargePayment", "Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;", "rechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "hawkEyeEvent", "", "<init>", "(Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;Lnet/one97/paytm/common/entity/CJRRechargeCart;Ljava/lang/Object;)V", "getRechargePayment", "()Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;", "getRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getHawkEyeEvent", "()Ljava/lang/Object;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openPostOrderSummaryActivity extends CJRInstruct {
        private final Object hawkEyeEvent;
        private final CJRRechargeCart rechargeCart;
        private final CJRRechargePayment rechargePayment;

        public openPostOrderSummaryActivity(CJRRechargePayment cJRRechargePayment, CJRRechargeCart cJRRechargeCart, Object obj) {
            super(null);
            this.rechargePayment = cJRRechargePayment;
            this.rechargeCart = cJRRechargeCart;
            this.hawkEyeEvent = obj;
        }

        public final Object getHawkEyeEvent() {
            return this.hawkEyeEvent;
        }

        public final CJRRechargeCart getRechargeCart() {
            return this.rechargeCart;
        }

        public final CJRRechargePayment getRechargePayment() {
            return this.rechargePayment;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openRechargePaymentActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "categoryName", "", "rechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "rechargePayment", "Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;", "hawkEyeEvent", "", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/CJRRechargeCart;Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;Ljava/lang/Object;)V", "getCategoryName", "()Ljava/lang/String;", "getRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getRechargePayment", "()Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;", "getHawkEyeEvent", "()Ljava/lang/Object;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openRechargePaymentActivity extends CJRInstruct {
        private final String categoryName;
        private final Object hawkEyeEvent;
        private final CJRRechargeCart rechargeCart;
        private final CJRRechargePayment rechargePayment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public openRechargePaymentActivity(String categoryName, CJRRechargeCart cJRRechargeCart, CJRRechargePayment cJRRechargePayment, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            this.categoryName = categoryName;
            this.rechargeCart = cJRRechargeCart;
            this.rechargePayment = cJRRechargePayment;
            this.hawkEyeEvent = obj;
        }

        public final String getCategoryName() {
            return this.categoryName;
        }

        public final Object getHawkEyeEvent() {
            return this.hawkEyeEvent;
        }

        public final CJRRechargeCart getRechargeCart() {
            return this.rechargeCart;
        }

        public final CJRRechargePayment getRechargePayment() {
            return this.rechargePayment;
        }

        public /* synthetic */ openRechargePaymentActivity(String str, CJRRechargeCart cJRRechargeCart, CJRRechargePayment cJRRechargePayment, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : cJRRechargeCart, (i10 & 4) != 0 ? null : cJRRechargePayment, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openSetupAutomaticSelectDurationActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "fragment", "Landroidx/fragment/app/Fragment;", "activity", "Landroidx/fragment/app/FragmentActivity;", RFQ3AA8.GTM_KEY_PDP_RECENTLY_VIEWED_SIMILAR_PRODUCT, "Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrder;", SFMiYa.EXTRAS, "Landroid/os/Bundle;", "<init>", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrder;Landroid/os/Bundle;)V", "getFragment", "()Landroidx/fragment/app/Fragment;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getRecent", "()Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrder;", "getExtras", "()Landroid/os/Bundle;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openSetupAutomaticSelectDurationActivity extends CJRInstruct {
        private final FragmentActivity activity;
        private final Bundle extras;
        private final Fragment fragment;
        private final CJRFrequentOrder recent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public openSetupAutomaticSelectDurationActivity(Fragment fragment, FragmentActivity fragmentActivity, CJRFrequentOrder recent, Bundle bundle) {
            super(null);
            Intrinsics.checkNotNullParameter(recent, "recent");
            this.fragment = fragment;
            this.activity = fragmentActivity;
            this.recent = recent;
            this.extras = bundle;
        }

        public final FragmentActivity getActivity() {
            return this.activity;
        }

        public final Bundle getExtras() {
            return this.extras;
        }

        public final Fragment getFragment() {
            return this.fragment;
        }

        public final CJRFrequentOrder getRecent() {
            return this.recent;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openSubscriberBottomSheet;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "rechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "cjrGroupDisplay", "Lnet/one97/paytm/common/entity/shopping/CJRGroupDisplay;", "<init>", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;Lnet/one97/paytm/common/entity/shopping/CJRGroupDisplay;)V", "getRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getCjrGroupDisplay", "()Lnet/one97/paytm/common/entity/shopping/CJRGroupDisplay;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openSubscriberBottomSheet extends CJRInstruct {
        private final CJRGroupDisplay cjrGroupDisplay;
        private final CJRRechargeCart rechargeCart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public openSubscriberBottomSheet(CJRRechargeCart cJRRechargeCart, CJRGroupDisplay cjrGroupDisplay) {
            super(null);
            Intrinsics.checkNotNullParameter(cjrGroupDisplay, "cjrGroupDisplay");
            this.rechargeCart = cJRRechargeCart;
            this.cjrGroupDisplay = cjrGroupDisplay;
        }

        public final CJRGroupDisplay getCjrGroupDisplay() {
            return this.cjrGroupDisplay;
        }

        public final CJRRechargeCart getRechargeCart() {
            return this.rechargeCart;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$openUpdateAppVersionScreen;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "appMinVersion", "", "<init>", "(Ljava/lang/String;)V", "getAppMinVersion", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class openUpdateAppVersionScreen extends CJRInstruct {
        private final String appMinVersion;

        public openUpdateAppVersionScreen(String str) {
            super(null);
            this.appMinVersion = str;
        }

        public final String getAppMinVersion() {
            return this.appMinVersion;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$proceedToVerify;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class proceedToVerify extends CJRInstruct {
        public proceedToVerify() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$removeAllInputFields;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class removeAllInputFields extends CJRInstruct {
        public removeAllInputFields() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$removeBbpsLogo;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "groupName", "", "<init>", "(Ljava/lang/String;)V", "getGroupName", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class removeBbpsLogo extends CJRInstruct {
        private final String groupName;

        public removeBbpsLogo(String str) {
            super(null);
            this.groupName = str;
        }

        public final String getGroupName() {
            return this.groupName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$removeExtraFilteredGroup;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "groupLevel", "", "groupName", "", "<init>", "(ILjava/lang/String;)V", "getGroupLevel", "()I", "getGroupName", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class removeExtraFilteredGroup extends CJRInstruct {
        private final int groupLevel;
        private final String groupName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public removeExtraFilteredGroup(int i10, String groupName) {
            super(null);
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            this.groupLevel = i10;
            this.groupName = groupName;
        }

        public final int getGroupLevel() {
            return this.groupLevel;
        }

        public final String getGroupName() {
            return this.groupName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$resetRadioButton;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class resetRadioButton extends CJRInstruct {
        public resetRadioButton() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$resetUI;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class resetUI extends CJRInstruct {
        public resetUI() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$saveRechargeCart;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "rechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", Item.KEY_TAG, "", "<init>", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;Ljava/lang/String;)V", "getRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getTag", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class saveRechargeCart extends CJRInstruct {
        private final CJRRechargeCart rechargeCart;
        private final String tag;

        public saveRechargeCart(CJRRechargeCart cJRRechargeCart, String str) {
            super(null);
            this.rechargeCart = cJRRechargeCart;
            this.tag = str;
        }

        public final CJRRechargeCart getRechargeCart() {
            return this.rechargeCart;
        }

        public final String getTag() {
            return this.tag;
        }

        public /* synthetic */ saveRechargeCart(CJRRechargeCart cJRRechargeCart, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(cJRRechargeCart, (i10 & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$saveRechargePayment;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "rechargePayment", "Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;", "<init>", "(Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;)V", "getRechargePayment", "()Lnet/one97/paytm/common/entity/recharge/CJRRechargePayment;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class saveRechargePayment extends CJRInstruct {
        private final CJRRechargePayment rechargePayment;

        public saveRechargePayment(CJRRechargePayment cJRRechargePayment) {
            super(null);
            this.rechargePayment = cJRRechargePayment;
        }

        public final CJRRechargePayment getRechargePayment() {
            return this.rechargePayment;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$sendBillFetchFailEvent;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class sendBillFetchFailEvent extends CJRInstruct {
        private final String label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public sendBillFetchFailEvent(String label) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$sendBillFetchSuccessfullEvent;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class sendBillFetchSuccessfullEvent extends CJRInstruct {
        private final String label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public sendBillFetchSuccessfullEvent(String label) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$sendProductNotSelectedHawkEyeEvent;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", SDKConstants.KEY_BANK_CODE, "", "<init>", "(Ljava/lang/String;)V", "getBankCode", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class sendProductNotSelectedHawkEyeEvent extends CJRInstruct {
        private final String bankCode;

        public sendProductNotSelectedHawkEyeEvent(String str) {
            super(null);
            this.bankCode = str;
        }

        public final String getBankCode() {
            return this.bankCode;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$setIsBillConsentSetSuccessfully;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "isBillConsentSetSuccessfully", "", "<init>", "(Z)V", "()Z", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class setIsBillConsentSetSuccessfully extends CJRInstruct {
        private final boolean isBillConsentSetSuccessfully;

        public setIsBillConsentSetSuccessfully(boolean z10) {
            super(null);
            this.isBillConsentSetSuccessfully = z10;
        }

        /* JADX INFO: renamed from: isBillConsentSetSuccessfully, reason: from getter */
        public final boolean getIsBillConsentSetSuccessfully() {
            return this.isBillConsentSetSuccessfully;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$setText;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "groupLevel", "", "groupName", "", "text", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getGroupLevel", "()I", "getGroupName", "()Ljava/lang/String;", "getText", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class setText extends CJRInstruct {
        private final int groupLevel;
        private final String groupName;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public setText(int i10, String groupName, String text) {
            super(null);
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            Intrinsics.checkNotNullParameter(text, "text");
            this.groupLevel = i10;
            this.groupName = groupName;
            this.text = text;
        }

        public final int getGroupLevel() {
            return this.groupLevel;
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0012\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$showAlertDialog;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "title", "", "message", "actionButtonLabel", "action", "Lnet/one97/paytm/recharge/model/v4/ErrorAction;", "errorInfoDialog", "", "errorMessageCode", "", "hawkEyeEvent", "", "isCancellable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/ErrorAction;Ljava/lang/Boolean;ILjava/lang/Object;Z)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getActionButtonLabel", "getAction", "()Lnet/one97/paytm/recharge/model/v4/ErrorAction;", "getErrorInfoDialog", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getErrorMessageCode", "()I", "getHawkEyeEvent", "()Ljava/lang/Object;", "()Z", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class showAlertDialog extends CJRInstruct {
        private final ErrorAction action;
        private final String actionButtonLabel;
        private final Boolean errorInfoDialog;
        private final int errorMessageCode;
        private final Object hawkEyeEvent;
        private final boolean isCancellable;
        private final String message;
        private final String title;

        public /* synthetic */ showAlertDialog(String str, String str2, String str3, ErrorAction errorAction, Boolean bool, int i10, Object obj, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : errorAction, (i11 & 16) != 0 ? null : bool, (i11 & 32) != 0 ? 0 : i10, obj, (i11 & 128) != 0 ? true : z10);
        }

        public final ErrorAction getAction() {
            return this.action;
        }

        public final String getActionButtonLabel() {
            return this.actionButtonLabel;
        }

        public final Boolean getErrorInfoDialog() {
            return this.errorInfoDialog;
        }

        public final int getErrorMessageCode() {
            return this.errorMessageCode;
        }

        public final Object getHawkEyeEvent() {
            return this.hawkEyeEvent;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: isCancellable, reason: from getter */
        public final boolean getIsCancellable() {
            return this.isCancellable;
        }

        public showAlertDialog(String str, String str2, String str3, ErrorAction errorAction, Boolean bool, int i10, Object obj, boolean z10) {
            super(null);
            this.title = str;
            this.message = str2;
            this.actionButtonLabel = str3;
            this.action = errorAction;
            this.errorInfoDialog = bool;
            this.errorMessageCode = i10;
            this.hawkEyeEvent = obj;
            this.isCancellable = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$showMyBill;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "myBillData", "Lnet/one97/paytm/recharge/model/v4/CJRMyBillData;", "<init>", "(Lnet/one97/paytm/recharge/model/v4/CJRMyBillData;)V", "getMyBillData", "()Lnet/one97/paytm/recharge/model/v4/CJRMyBillData;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class showMyBill extends CJRInstruct {
        private final CJRMyBillData myBillData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public showMyBill(CJRMyBillData myBillData) {
            super(null);
            Intrinsics.checkNotNullParameter(myBillData, "myBillData");
            this.myBillData = myBillData;
        }

        public final CJRMyBillData getMyBillData() {
            return this.myBillData;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$showNotMandatoryFields;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "cjrRechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "<init>", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;)V", "getCjrRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class showNotMandatoryFields extends CJRInstruct {
        private final CJRRechargeCart cjrRechargeCart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public showNotMandatoryFields(CJRRechargeCart cjrRechargeCart) {
            super(null);
            Intrinsics.checkNotNullParameter(cjrRechargeCart, "cjrRechargeCart");
            this.cjrRechargeCart = cjrRechargeCart;
        }

        public final CJRRechargeCart getCjrRechargeCart() {
            return this.cjrRechargeCart;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$startLocationActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "title", "", "listType", "searchHintView", "groupName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getListType", "getSearchHintView", "getGroupName", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class startLocationActivity extends CJRInstruct {
        private final String groupName;
        private final String listType;
        private final String searchHintView;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public startLocationActivity(String str, String str2, String str3, String groupName) {
            super(null);
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            this.title = str;
            this.listType = str2;
            this.searchHintView = str3;
            this.groupName = groupName;
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final String getListType() {
            return this.listType;
        }

        public final String getSearchHintView() {
            return this.searchHintView;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$startOperatorListActivity;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "title", "", "listType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getListType", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class startOperatorListActivity extends CJRInstruct {
        private final String listType;
        private final String title;

        public startOperatorListActivity(String str, String str2) {
            super(null);
            this.title = str;
            this.listType = str2;
        }

        public final String getListType() {
            return this.listType;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateAmountField;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "amount", "", "cjrRechargeCart", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/CJRRechargeCart;)V", "getAmount", "()Ljava/lang/String;", "getCjrRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class updateAmountField extends CJRInstruct {
        private final String amount;
        private final CJRRechargeCart cjrRechargeCart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public updateAmountField(String amount, CJRRechargeCart cjrRechargeCart) {
            super(null);
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(cjrRechargeCart, "cjrRechargeCart");
            this.amount = amount;
            this.cjrRechargeCart = cjrRechargeCart;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final CJRRechargeCart getCjrRechargeCart() {
            return this.cjrRechargeCart;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateProductResponseOnDTH;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "<init>", "()V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class updateProductResponseOnDTH extends CJRInstruct {
        public updateProductResponseOnDTH() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateSelectedItem;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "groupLevel", "", "groupName", "", "<init>", "(ILjava/lang/String;)V", "getGroupLevel", "()I", "getGroupName", "()Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class updateSelectedItem extends CJRInstruct {
        private final int groupLevel;
        private final String groupName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public updateSelectedItem(int i10, String groupName) {
            super(null);
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            this.groupLevel = i10;
            this.groupName = groupName;
        }

        public final int getGroupLevel() {
            return this.groupLevel;
        }

        public final String getGroupName() {
            return this.groupName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRInstruct$updateUnsubscribeBillResponse;", "Lnet/one97/paytm/recharge/model/v4/CJRInstruct;", "unsubscribeResponse", "Lnet/one97/paytm/recharge/model/rechargeutility/UnsubscribeApiResponse;", "<init>", "(Lnet/one97/paytm/recharge/model/rechargeutility/UnsubscribeApiResponse;)V", "getUnsubscribeResponse", "()Lnet/one97/paytm/recharge/model/rechargeutility/UnsubscribeApiResponse;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class updateUnsubscribeBillResponse extends CJRInstruct {
        private final UnsubscribeApiResponse unsubscribeResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public updateUnsubscribeBillResponse(UnsubscribeApiResponse unsubscribeResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(unsubscribeResponse, "unsubscribeResponse");
            this.unsubscribeResponse = unsubscribeResponse;
        }

        public final UnsubscribeApiResponse getUnsubscribeResponse() {
            return this.unsubscribeResponse;
        }
    }

    public /* synthetic */ CJRInstruct(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CJRInstruct() {
    }
}
