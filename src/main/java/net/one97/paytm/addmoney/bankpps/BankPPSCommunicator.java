package net.one97.paytm.addmoney.bankpps;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.helper.BankPPSIPPSListener;
import com.paytmbank.ppssdk.helper.BankPpsAppCommunicator;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u001aJQ\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lnet/one97/paytm/addmoney/bankpps/BankPPSCommunicator;", "Lcom/paytmbank/ppssdk/helper/BankPPSIPPSListener;", "<init>", "()V", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "context", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "", "key", "", "defaultValue", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "", "getIntFromGTM", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "flow", "screenName", "customMessage", "sender", "receiver", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "dataModel", "", "sendHawkeyeCustomMessage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "Companion", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSCommunicator implements BankPPSIPPSListener {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static BankPPSCommunicator mInstance;

    /* JADX INFO: renamed from: net.one97.paytm.addmoney.bankpps.BankPPSCommunicator$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            if (BankPPSCommunicator.mInstance == null) {
                BankPPSCommunicator.mInstance = new BankPPSCommunicator();
            }
            BankPPSCommunicator bankPPSCommunicator = BankPPSCommunicator.mInstance;
            if (bankPPSCommunicator != null) {
                BankPpsAppCommunicator.INSTANCE.init(bankPPSCommunicator);
            }
        }

        public Companion() {
        }
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public Application getApplication() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public ContextWrapper getBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextWrapper(context);
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public boolean getBooleanFromGTM(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, defaultValue);
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public int getIntFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getInteger$default(BankAppManager.INSTANCE.aXYSYCVY(), key, 0, 2, null);
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public String getStringFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), key, null, 2, null);
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public void sendHawkeyeCustomMessage(Context context, String flow, String screenName, String customMessage, String sender, String receiver, PBCommonNetworkCall.VerticalId verticalId, BankPPSPostTransactionUIDataModel dataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (BankAppManager.INSTANCE.aXYSYCVY().getBoolean("isBankPPSHawkEyeEnabled", true)) {
            PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
            pBHawkEyePayload.setVerticalName("PB_POST_PAYMENT");
            pBHawkEyePayload.setScreenName(screenName);
            pBHawkEyePayload.setFlownName(flow);
            pBHawkEyePayload.setCustomMessage(customMessage);
            pBHawkEyePayload.setUserFacing("None");
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, "LocalError", context, true);
        }
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public int getIntFromGTM(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getInteger(key, defaultValue);
    }

    @Override // com.paytmbank.ppssdk.helper.BankPPSIPPSListener
    public String getStringFromGTM(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return BankAppManager.INSTANCE.aXYSYCVY().getString(key, defaultValue);
    }
}
