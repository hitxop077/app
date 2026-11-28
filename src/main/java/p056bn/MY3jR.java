package p056bn;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.smssdk.consent.LNd998w;
import net.one97.paytm.smssdk.consent.N1vNRFSd;
import p086cn.TaskSummaryEventModel;
import p452on.FraudSmsNotification;
import p452on.FraudSmsWidget;
import p482pn.JmXmcSi;
import p482pn.SmsNotificationData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {
    void deleteFraudReminderWidget();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanFromGTM(String str, boolean z10);

    boolean getBooleanFromLaunchPref(String str, boolean z10);

    Object getConsentFromUps(List list, Continuation continuation);

    String getContactName(Context context, String str);

    Context getContext();

    int getIntFromGTM(String str, int i10);

    long getLongFromGTM(String str, long j10);

    long getLongFromLaunchPref(String str, long j10);

    String getMerchantId();

    String getPhoneNo();

    String getSSOToken();

    String getStringFromGTM(String str, String str2);

    int getSubscriberId();

    String getUserId();

    void handleDeeplink(Context context, String str);

    void handleSessionExpired(LNd998w lNd998w);

    boolean isMLDynamicModuleAvailable();

    boolean isMLParserEnabled();

    N1vNRFSd provideSmsSdkConfig();

    void pushEvent(JmXmcSi jmXmcSi);

    void pushTaskSummaryEvent(TaskSummaryEventModel taskSummaryEventModel);

    void putLongFromLaunchPref(String str, long j10);

    void sendPulseEvent(String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

    void sendPulseEvent(p572sn.MY3jR mY3jR);

    void showNotification(FraudSmsNotification fraudSmsNotification);

    void showNotification(SmsNotificationData smsNotificationData);

    void updateConsentInUps(String str, boolean z10, boolean z11, LNd998w lNd998w, Function0 function0);

    void updateConsentInUps(Map map, boolean z10, N1vNRFSd n1vNRFSd, Function0 function0);

    void upsertFraudReminderWidget(FraudSmsWidget fraudSmsWidget);
}
