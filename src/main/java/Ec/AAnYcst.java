package Ec;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Q5YIo;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.scanner.QRHandler.XbU7b;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.models.AttributeModel;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.UserSpecific;
import net.one97.paytm.scanner.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.JQAVH;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface AAnYcst {
    void callLoginActivity(Activity activity);

    boolean canMiniAppHandleThisURL(Context context, String str);

    boolean checkErrorCode(Activity activity, NetworkCustomError networkCustomError);

    Class getAuthActivityClass();

    boolean getBooleanFromGTM(String str, boolean z10);

    Q5YIo getChatChannelViewModel(Activity activity);

    Context getContext();

    CJRHomePageItem getDeeplinkDataItem(Context context, String str);

    String getDeeplinkSchemeID();

    int getIntegerFromGTM(String str);

    int getIntegerFromGTM(String str, int i10);

    Intent getMainActivityClass(Context context);

    HicDZW getNewEASFragmentInstance(Uri uri, Boolean bool, Boolean bool2, Long l10, Long l11, Boolean bool3, String str, Boolean bool4, String str2);

    JQAVH getOnEASBackClickedFlow();

    String getPayDeeplink(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, String str8, String str9, boolean z12);

    kotlinx.coroutines.flow.HicDZW getScannerChatChannels(Q5YIo q5YIo, int i10);

    String getScannerCoreRevampPulseScreenName();

    String getSchema();

    String getStringFromGTM(String str);

    String getStringFromGTM(String str, String str2);

    String getVersionName();

    boolean handleDeepLink(Context context, String str, Bundle bundle);

    void handleError(Activity activity, Exception exc, String str, Bundle bundle, boolean z10);

    void handleSessionTimeout(Activity activity, Exception exc, String str, Bundle bundle, boolean z10, boolean z11);

    void invokeController(Activity activity, BaseScanViewModel baseScanViewModel, XbU7b xbU7b, AttributeModel attributeModel, UserSpecific userSpecific, String str, String str2);

    boolean isFromAppEvoke(Activity activity);

    boolean isInStoreUrl(String str);

    void isValidBharatQRCode(Context context, String str, boolean z10, Long l10, boolean z11, Long l11, int i10, String str2);

    void launchChat(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel mPCChatChannel, String str, MPCChatSourceTracker mPCChatSourceTracker);

    void launchH5Page(Context context, String str, String str2, Bundle bundle);

    boolean openEAS(Activity activity, String str, boolean z10, Long l10, boolean z11, Long l11, boolean z12, boolean z13, Long l12, boolean z14, String str2);

    void passURLToMiniApp(Context context, String str);

    void prefetchKeysForEASJourney();

    void pushClickOnPayHawkeyeEvent(Context context, String str, long j10);

    void pushHawkeyeEvent(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, CJRCommonNetworkCall.VerticalId verticalId);

    void pushScanCodeHawkeyeEvent(Context context, QrData qrData);

    void pushScanSessionHawkeyeEvent(Context context, QrData qrData);

    void sendCustomGTMEvent(Context context, String str, Map map);

    void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6);

    void sendCustomGTMEvents(String str, String str2, String str3, String str4, Context context, String str5, String str6);

    void sendDeeplinkOpen(String str, CJRHomePageItem cJRHomePageItem, Context context);

    void sendGTMOpenScreenWithDeviceInfo(Context context, String str, String str2);

    void sendHawkeyeCustomMessage(Context context, Bv3FS bv3FS, CJRCommonNetworkCall.VerticalId verticalId);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

    void sendNewCustomGTMEventsWithMultipleLabelAndCustomValues(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, Map map);

    void sendPaymentSessionEvent(Context context, QrData qrData);

    void sendScanPayGTMEvents(Context context, HashMap map);

    void showSessionTimeoutAlert(Activity activity);

    void showToolTipView(AppCompatActivity appCompatActivity, View view, int i10, String str, int i11, int i12, boolean z10);

    void startQRDisplayActivity(Context context, Double d10, String str);

    Context wrapContextByRestring(Context context);
}
