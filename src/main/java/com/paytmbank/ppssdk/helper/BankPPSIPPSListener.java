package com.paytmbank.ppssdk.helper;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH&J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH&J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0010H&JJ\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&¨\u0006\u001c"}, d2 = {"Lcom/paytmbank/ppssdk/helper/BankPPSIPPSListener;", "", "getApplicationContext", "Landroid/content/Context;", "getApplication", "Landroid/app/Application;", "getBaseContext", "Landroid/content/ContextWrapper;", "context", "getStringFromGTM", "", "key", "defaultValue", "getBooleanFromGTM", "", "getIntFromGTM", "", "sendHawkeyeCustomMessage", "", "flow", "screenName", "customMessage", "sender", "receiver", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "dataModel", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BankPPSIPPSListener {
    Application getApplication();

    Context getApplicationContext();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanFromGTM(String key, boolean defaultValue);

    int getIntFromGTM(String key);

    int getIntFromGTM(String key, int defaultValue);

    String getStringFromGTM(String key);

    String getStringFromGTM(String key, String defaultValue);

    void sendHawkeyeCustomMessage(Context context, String flow, String screenName, String customMessage, String sender, String receiver, PBCommonNetworkCall.VerticalId verticalId, BankPPSPostTransactionUIDataModel dataModel);
}
