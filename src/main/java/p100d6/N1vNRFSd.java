package p100d6;

import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.request.DeviceDetails;
import com.paytm.notification.models.request.Messaging;
import com.paytm.notification.models.request.TokenRegisterRequest;
import com.paytm.notification.models.request.User;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public static /* synthetic */ TokenRegisterRequest aXYSYCVY(N1vNRFSd n1vNRFSd, String str, PaytmNotificationConfig paytmNotificationConfig, DeviceDetails deviceDetails, boolean z10, Boolean bool, boolean z11, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z11 = false;
        }
        return n1vNRFSd.eszJ2B0a(str, paytmNotificationConfig, deviceDetails, z10, bool, z11);
    }

    public final TokenRegisterRequest eszJ2B0a(String fcmToken, PaytmNotificationConfig config, DeviceDetails deviceDetails, boolean z10, Boolean bool, boolean z11) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(fcmToken, "fcmToken");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(deviceDetails, "deviceDetails");
        TokenRegisterRequest tokenRegisterRequest = new TokenRegisterRequest();
        tokenRegisterRequest.setDeviceDetails(deviceDetails);
        if (z10) {
            User user = new User();
            user.setId(config.getCustomerId());
            tokenRegisterRequest.setUser(user);
        }
        if (z11) {
            boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        } else {
            boolValueOf = null;
        }
        tokenRegisterRequest.setCompressionEnabled(boolValueOf);
        Messaging messaging = new Messaging();
        messaging.setFcmToken(fcmToken);
        tokenRegisterRequest.setMessaging(messaging);
        return tokenRegisterRequest;
    }
}
