package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.listeners.AppCallbacks;
import easypay.manager.PaytmAssist;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.h5sdk.PaytmH5GtmDataLoader;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J*\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u0011J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\fH\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010\u001f\u001a\u00020\fH\u0002J\u0016\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010!\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixReadOTPProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixReadOTPProvider;", "<init>", "()V", "bridgeVersion", "", "handleOTPRead", "", "activity", "Landroid/app/Activity;", "dataMap", "Ljava/util/HashMap;", "", "", "phoenixPhoenixReadOTPCallback", "Lnet/one97/paytm/phoenix/provider/PhoenixPhoenixReadOTPCallback;", "isWhiteListedForAccess", "", "appUniqueId", "unRegisterAssist", "sendGenericSuccessResponse", "context", "Landroid/content/Context;", "message", "sender", "successStatus", "sendErrorCallBack", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "unRegisterPaytmAssist", "getSenderIdAsList", "", "senderIdString", "isAppWhitelisted", "whitelisedAIDKey", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixReadOTPProviderImpl implements PhoenixReadOTPProvider {
    public static final int $stable = 8;
    private int bridgeVersion = 1;

    private final List<String> getSenderIdAsList(String senderIdString) {
        List listSplit$default = StringsKt.split$default((CharSequence) senderIdString, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return arrayList;
    }

    private final void sendErrorCallBack(Context context, String description) throws JSONException {
        unRegisterPaytmAssist();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, description);
        PhoenixManager.sendErrorOnSubscribeEvent$default("paytmReadOTPMessage", jSONObject, context, false, 8, null);
    }

    private final void unRegisterPaytmAssist() {
        PaytmAssist.removeAssist();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    @Override // net.one97.paytm.phoenix.provider.PhoenixReadOTPProvider
    public void handleOTPRead(Activity activity, HashMap<String, Object> dataMap, final PhoenixPhoenixReadOTPCallback phoenixPhoenixReadOTPCallback) {
        boolean z10;
        int i10;
        p712xd.RFQ3AA8 metaInfo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        Intrinsics.checkNotNullParameter(phoenixPhoenixReadOTPCallback, "phoenixPhoenixReadOTPCallback");
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixOTPBridge", "Version 1: " + dataMap);
        final CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
        boolean z11 = true;
        try {
            new PaytmAssist.Builder(activity, "", "").build();
            ArrayList arrayList = new ArrayList();
            int i11 = 2;
            if (dataMap.containsKey("bridgeVersion")) {
                try {
                    if (!Intrinsics.areEqual(dataMap.get("bridgeVersion"), (Object) 2) || TextUtils.isEmpty(String.valueOf(dataMap.get("aid")))) {
                        z10 = true;
                        i10 = 2;
                    } else {
                        Object obj = dataMap.get("bridgeVersion");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        this.bridgeVersion = ((Integer) obj).intValue();
                        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("oauthDebSenderIdAutoReadOtp", "");
                        Intrinsics.checkNotNull(strKHUok5hr);
                        String strSubstring = strKHUok5hr.substring(1, strKHUok5hr.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        int length = strSubstring.length() - 1;
                        int i12 = 0;
                        boolean z12 = false;
                        while (true) {
                            z10 = z11;
                            if (i12 > length) {
                                i10 = i11;
                                break;
                            }
                            i10 = i11;
                            boolean z13 = Intrinsics.compare((int) strSubstring.charAt(!z12 ? i12 : length), 32) <= 0 ? z10 : false;
                            if (!z12) {
                                if (z13) {
                                    i12++;
                                } else {
                                    z11 = z10;
                                    z12 = z11;
                                }
                                i11 = i10;
                            } else if (!z13) {
                                break;
                            } else {
                                length--;
                            }
                            z11 = z10;
                            i11 = i10;
                        }
                        String[] strArr = (String[]) StringsKt.split$default((CharSequence) strSubstring.subSequence(i12, length + 1).toString(), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                        ArrayList arrayList2 = new ArrayList(Arrays.asList(Arrays.copyOf(strArr, strArr.length)));
                        p712xd.MY3jR mY3jRRJCQt16 = net.one97.paytm.h5.provider.RFQ3AA8.rJCQt16(String.valueOf(dataMap.get("aid")));
                        List<String> senderId = (mY3jRRJCQt16 == null || (metaInfo = mY3jRRJCQt16.getMetaInfo()) == null) ? null : metaInfo.getSenderId();
                        Objects.toString(senderId);
                        if (senderId != null && senderId.size() > 0) {
                            Iterator<T> it2 = senderId.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((String) it2.next());
                            }
                        }
                        arrayList2.toString();
                        arrayList = arrayList2;
                    }
                } catch (Exception e10) {
                    e = e10;
                    phoenixPhoenixReadOTPCallback.unRegisterBridge(Fi.AAnYcst.UNKNOWN_ERROR, "Unable to read otp " + e.getLocalizedMessage(), new JSONObject(), true);
                    return;
                }
            } else {
                z10 = true;
                i10 = 2;
            }
            if (dataMap.containsKey("senderId") && !TextUtils.isEmpty(String.valueOf(dataMap.get("senderId"))) && !Intrinsics.areEqual(dataMap.get("bridgeVersion"), Integer.valueOf(i10))) {
                String strValueOf = String.valueOf(dataMap.get("senderId"));
                if (StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) ",", false, i10, (Object) null)) {
                    arrayList = new ArrayList(getSenderIdAsList(strValueOf));
                } else if (!TextUtils.isEmpty(strValueOf)) {
                    arrayList.add(strValueOf);
                }
            }
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixOTPBridge", "Sender Id list passed to assist is: " + arrayList);
            PaytmAssist.initOTPAutoReading(Long.parseLong(String.valueOf(dataMap.get("duration"))) * ((long) 1000), arrayList);
            PaytmAssist.setSmsListener(new AppCallbacks() { // from class: net.one97.paytm.phoenix.provider.PhoenixReadOTPProviderImpl.handleOTPRead.2
                @Override // easypay.listeners.AppCallbacks
                public void onApiError(String p10) throws JSONException {
                    this.sendGenericSuccessResponse(cJRJarvisApplicationAXYSYCVY, String.valueOf(p10), "", false);
                }

                @Override // easypay.listeners.AppCallbacks
                public void onSmsReceived(String message, String senderId2) throws JSONException {
                    this.sendGenericSuccessResponse(cJRJarvisApplicationAXYSYCVY, message, senderId2, true);
                }

                @Override // easypay.listeners.AppCallbacks
                public void onTerminateAssistLib(String p10) {
                    phoenixPhoenixReadOTPCallback.unRegisterBridge(Fi.AAnYcst.UNKNOWN_ERROR, "sms listening stopped", new JSONObject(), true);
                }

                @Override // easypay.listeners.AppCallbacks
                public void smsNotDetected(String p10) {
                    phoenixPhoenixReadOTPCallback.unRegisterBridge(Fi.AAnYcst.UNKNOWN_ERROR, String.valueOf(p10), new JSONObject(), false);
                }

                @Override // easypay.listeners.AppCallbacks
                public void onNetworkError(String p10) {
                }

                @Override // easypay.listeners.AppCallbacks
                public void smsReceivedCallback(String p10, boolean p11) {
                }
            });
            sendGenericSuccessResponse(cJRJarvisApplicationAXYSYCVY, "sms listening started", "", z10);
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final boolean isAppWhitelisted(String appUniqueId, String whitelisedAIDKey) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(whitelisedAIDKey, "whitelisedAIDKey");
        List<String> whitelistAid = PaytmH5GtmDataLoader.getInstance().getWhitelistAid(whitelisedAIDKey);
        if (whitelistAid != null) {
            return whitelistAid.contains(appUniqueId);
        }
        return false;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixReadOTPProvider
    public boolean isWhiteListedForAccess(String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        isAppWhitelisted(appUniqueId, "whitelisted_aids_otp");
        return isAppWhitelisted(appUniqueId, "whitelisted_aids_otp");
    }

    public final void sendGenericSuccessResponse(Context context, String message, String sender, boolean successStatus) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", successStatus);
        jSONObject.put("message", message);
        int i10 = this.bridgeVersion;
        if (i10 > 1) {
            jSONObject.put("bridgeVersion", i10);
        }
        if (!TextUtils.isEmpty(sender)) {
            jSONObject.put("senderId", sender);
        }
        PhoenixManager.sendDataOnSubscribeEvent("paytmReadOTPMessage", jSONObject, context);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixReadOTPProvider
    public void unRegisterAssist() {
        unRegisterPaytmAssist();
    }
}
