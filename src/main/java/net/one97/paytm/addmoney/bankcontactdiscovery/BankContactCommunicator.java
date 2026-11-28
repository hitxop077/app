package net.one97.paytm.addmoney.bankcontactdiscovery;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import com.paytmbank.bankmt.moneytransfer.BankMtNavigator;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p480pl.MY3jR;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0011J-\u0010\u0017\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00042\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J9\u0010.\u001a\u00020\"2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010,0+H\u0016¢\u0006\u0004\b.\u0010/JU\u00106\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u00010\u00042\b\u00101\u001a\u0004\u0018\u00010\u00042\b\u00102\u001a\u0004\u0018\u00010\u00042\b\u00103\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u00104\u001a\u0004\u0018\u00010\u00042\b\u00105\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b6\u00107J7\u0010<\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=Jc\u0010D\u001a\u00020\"2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00042\u0016\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u00040@j\b\u0012\u0004\u0012\u00020\u0004`A2\b\u0010C\u001a\u0004\u0018\u00010\u00042\b\u00104\u001a\u0004\u0018\u00010\u00042\b\u0010;\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010EJ'\u0010I\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010JJ\u001b\u0010L\u001a\u0004\u0018\u00010\u00122\b\u0010K\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0016\u0010V\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"Lnet/one97/paytm/addmoney/bankcontactdiscovery/BankContactCommunicator;", "Lcom/paytmbank/contactDiscovery/contact/communicator/ContactInterface;", "<init>", "()V", "", "key", "", "defValue", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "", "getIntegerFromGTM", "(Ljava/lang/String;)I", "defaultValue", "(Ljava/lang/String;I)I", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "deepLink", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "handleDeepLink", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Z", "Landroid/app/Activity;", "activity", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "networkCustomError", "", "nothing", "data", "b", "b1", "", "handleSessionTimeout", "(Landroid/app/Activity;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;Ljava/lang/Void;Landroid/os/Bundle;ZZ)V", "className", "label", "", "throwable", "pushCrashEventToCrashlytics", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "", Item.CTA_URL_TYPE_MAP, "sendCustomGTMEvent", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V", TxnTagBottomSheetV3.EVENT_CATEGORY, "event_action", "event_label", "event_value", "screenName", "verticalName", "sendCustomGTMEvents", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "flow", "customMessage", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendHawkeyeCustomMessage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;)V", "category", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "value", "sendNewCustomGTMEventsWithMultipleLabel", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/IJRDataModel;", "dataBean", "launchedFrom", "startMoneyTransferActivityForResult", "(Landroid/app/Activity;Lnet/one97/paytm/common/entity/IJRDataModel;I)V", "newBase", "wrapContextByRestring", "(Landroid/content/Context;)Landroid/content/Context;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "application", "getContext", "()Landroid/content/Context;", "getDeeplinkSchemeID", "()Ljava/lang/String;", "deeplinkSchemeID", "isStagingEnvironment", "()Z", "Companion", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankContactCommunicator implements ContactInterface {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.addmoney.bankcontactdiscovery.BankContactCommunicator$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            ContactCommManager.INSTANCE.initData();
        }

        public Companion() {
        }
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public Application getApplication() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public boolean getBooleanFromGTM(String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, defValue);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public Context getContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public String getDeeplinkSchemeID() {
        return "";
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public int getIntegerFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getInteger$default(BankAppManager.INSTANCE.aXYSYCVY(), key, 0, 2, null);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public String getStringFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), key, null, 2, null);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public boolean handleDeepLink(Context context, String deepLink, Bundle bundle) {
        return Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, deepLink, null, null, 8, null);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public void handleSessionTimeout(Activity activity, PBNetworkCustomError networkCustomError, Void nothing, Bundle data, boolean b10, boolean b11) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public boolean isStagingEnvironment() {
        return MY3jR.mTWLV();
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public void sendCustomGTMEvent(Context context, String key, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public void sendHawkeyeCustomMessage(Context context, String flow, String screenName, String customMessage, PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (BankAppManager.INSTANCE.aXYSYCVY().getBoolean("isBankContactHawkEyeEnabled", true)) {
            PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
            pBHawkEyePayload.setVerticalName("PB_CONTACT_DISCOVERY");
            pBHawkEyePayload.setScreenName(screenName);
            pBHawkEyePayload.setFlownName(flow);
            pBHawkEyePayload.setCustomMessage(customMessage);
            pBHawkEyePayload.setUserFacing("None");
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, "LocalError", context, true);
        }
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(labels, "labels");
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public void startMoneyTransferActivityForResult(Activity activity, IJRDataModel dataBean, int launchedFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        BankMtNavigator.INSTANCE.startMoneyTransferActivityForResult(activity, launchedFrom, dataBean);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public Context wrapContextByRestring(Context newBase) {
        return new ContextWrapper(newBase);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public int getIntegerFromGTM(String key, int defaultValue) {
        BankAppManager bankAppManagerAXYSYCVY = BankAppManager.INSTANCE.aXYSYCVY();
        if (key == null) {
            key = "";
        }
        return bankAppManagerAXYSYCVY.getInteger(key, defaultValue);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public String getStringFromGTM(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return BankAppManager.INSTANCE.aXYSYCVY().getString(key, defaultValue);
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public void pushCrashEventToCrashlytics(String className, String label, Throwable throwable) {
    }

    @Override // com.paytmbank.contactDiscovery.contact.communicator.ContactInterface
    public void sendCustomGTMEvents(String eventCategory, String event_action, String event_label, String event_value, Context context, String screenName, String verticalName) {
    }
}
