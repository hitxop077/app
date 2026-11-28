package com.paytmbank.contactDiscovery.contact.communicator;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J&\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J2\u0010\u0017\u001a\u00020\u00182\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bH&JN\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0007H&J\\\u0010#\u001a\u00020\u00182\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010$\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010\u00072\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00070'j\b\u0012\u0004\u0012\u00020\u0007`(2\b\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010*\u001a\u0004\u0018\u00010\u0007H&J&\u0010+\u001a\u00020\u00182\b\u0010,\u001a\u0004\u0018\u00010\u00072\b\u0010-\u001a\u0004\u0018\u00010\u00072\b\u0010.\u001a\u0004\u0018\u00010/H&J$\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u0002022\n\u00103\u001a\u000604j\u0002`52\u0006\u00106\u001a\u000207H&J0\u00108\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00072\u0006\u0010*\u001a\u00020;H&J\u0010\u0010<\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H&J\u0018\u0010<\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0007H&J\u0018\u0010>\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u000fH&J\u0010\u0010?\u001a\u0002072\u0006\u0010\u0019\u001a\u00020\u0007H&J\u001a\u0010?\u001a\u0002072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010@\u001a\u000207H&J>\u0010A\u001a\u00020\u00182\u0006\u00101\u001a\u0002022\n\u0010B\u001a\u00060Cj\u0002`D2\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020\u00162\u0006\u0010H\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u000fH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006J"}, d2 = {"Lcom/paytmbank/contactDiscovery/contact/communicator/ContactInterface;", "", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "deeplinkSchemeID", "", "getDeeplinkSchemeID", "()Ljava/lang/String;", "application", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "isStagingEnvironment", "", "()Z", "wrapContextByRestring", "newBase", "handleDeepLink", "deepLink", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "sendCustomGTMEvent", "", "key", Item.CTA_URL_TYPE_MAP, "", "sendCustomGTMEvents", TxnTagBottomSheetV3.EVENT_CATEGORY, "event_action", "event_label", "event_value", "screenName", "verticalName", "sendNewCustomGTMEventsWithMultipleLabel", "category", "action", "labels", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "value", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "pushCrashEventToCrashlytics", "className", "label", "throwable", "", "startMoneyTransferActivityForResult", "activity", "Landroid/app/Activity;", "dataBean", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/contactDiscovery/p2plibalias/P2PIJRDataModel;", "launchedFrom", "", "sendHawkeyeCustomMessage", "flow", "customMessage", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "getStringFromGTM", "defValue", "getBooleanFromGTM", "getIntegerFromGTM", "defaultValue", "handleSessionTimeout", "networkCustomError", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/contactDiscovery/p2plibalias/P2PNetworkCustomError;", "nothing", "", "data", "b", "b1", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ContactInterface {
    Application getApplication();

    boolean getBooleanFromGTM(String key, boolean defValue);

    Context getContext();

    String getDeeplinkSchemeID();

    int getIntegerFromGTM(String key);

    int getIntegerFromGTM(String key, int defaultValue);

    String getStringFromGTM(String key);

    String getStringFromGTM(String key, String defValue);

    boolean handleDeepLink(Context context, String deepLink, Bundle bundle);

    void handleSessionTimeout(Activity activity, PBNetworkCustomError networkCustomError, Void nothing, Bundle data, boolean b10, boolean b11);

    boolean isStagingEnvironment();

    void pushCrashEventToCrashlytics(String className, String label, Throwable throwable);

    void sendCustomGTMEvent(Context context, String key, Map<String, Object> map);

    void sendCustomGTMEvents(String eventCategory, String event_action, String event_label, String event_value, Context context, String screenName, String verticalName);

    void sendHawkeyeCustomMessage(Context context, String flow, String screenName, String customMessage, PBCommonNetworkCall.VerticalId verticalId);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId);

    void startMoneyTransferActivityForResult(Activity activity, IJRDataModel dataBean, int launchedFrom);

    Context wrapContextByRestring(Context newBase);
}
