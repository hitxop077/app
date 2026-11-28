package p100d6;

import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.GzipUtils;
import com.paytm.notification.models.ExtraInfo;
import com.paytm.notification.models.PushMessage;
import java.io.Reader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import p282j6.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ld6/LNd998w$MY3jR;", "", "", "display", "url", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "Lcom/paytm/notification/models/ExtraInfo;", "extraInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/notification/models/ExtraInfo;)V", "eszJ2B0a", "Ljava/lang/String;", "getDisplay", "()Ljava/lang/String;", "setDisplay", "(Ljava/lang/String;)V", "aXYSYCVY", "getUrl", "setUrl", "eLbhX59K", "getUrlType", "setUrlType", "zDWsfFRp", "Lcom/paytm/notification/models/ExtraInfo;", "getExtraInfo", "()Lcom/paytm/notification/models/ExtraInfo;", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MY3jR {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
        @SerializedName("url")
        private String url;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
        @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)
        private String urlType;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
        @SerializedName("display")
        private String display;

        /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
        @SerializedName("httpRequest")
        private final ExtraInfo extraInfo;

        public MY3jR(String display, String str, String str2, ExtraInfo extraInfo) {
            Intrinsics.checkNotNullParameter(display, "display");
            this.display = display;
            this.url = str;
            this.urlType = str2;
            this.extraInfo = extraInfo;
        }
    }

    public final PushMessage eszJ2B0a(Map map) {
        PushMessage pushMessage;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(map, "map");
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("compressedPayload : " + map.get("payload"), new Object[0]);
        String str = (String) map.get("isCompressionEnabled");
        boolean z10 = str != null ? Boolean.parseBoolean(str) : false;
        if (z10) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Reader readerConvertReader = GzipUtils.convertReader(Base64.decode(String.valueOf(map.get("payload")), 0));
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            pushMessage = (PushMessage) new Gson().fromJson(readerConvertReader, PushMessage.class);
            if (pushMessage == null) {
                pushMessage = new PushMessage();
            }
        } else {
            pushMessage = (PushMessage) new Gson().fromJson(String.valueOf(map.get("payload")), PushMessage.class);
            jCurrentTimeMillis = 0;
            if (pushMessage == null) {
                pushMessage = new PushMessage();
            }
        }
        com.paytm.paicommon.util.LNd998w.eszJ2B0a.aXYSYCVY("Parsed PushPayload with isCompressionEnabled : " + z10, mY3jR, pushMessage.getPushId());
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("isCompressionEnabled : " + z10 + " , time take to decompress : " + jCurrentTimeMillis + " , pushMessage : " + pushMessage, new Object[0]);
        pushMessage.setBadge((String) map.get("badge"));
        pushMessage.setAudience((String) map.get("audience"));
        pushMessage.setAudience_type((String) map.get("audience_type"));
        PushMessage pushMessageAXYSYCVY = AAnYcst.aXYSYCVY(pushMessage);
        pushMessage.setMap(map);
        return pushMessageAXYSYCVY;
    }
}
