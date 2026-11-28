package p160f6;

import C6.AAnYcst;
import Z5.LNd998w;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.util.Base64;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.request.TokenRegisterRequest;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p176fn.XDu.zkhTrzmEWKTQ;
import p282j6.Bv3FS;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b2\u0018\u0000 12\u00020\u0001:\u0001ZB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\bJF\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0096@¢\u0006\u0004\b \u0010!J>\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0096@¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0013H\u0017¢\u0006\u0004\b1\u0010\u0016J,\u00102\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0096@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020$H\u0016¢\u0006\u0004\b5\u0010-J\u000f\u00106\u001a\u00020$H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0013H\u0017¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b=\u0010\u0012J\u000f\u0010>\u001a\u00020)H\u0017¢\u0006\u0004\b>\u0010+J\u000f\u0010?\u001a\u00020$H\u0017¢\u0006\u0004\b?\u00107J\u000f\u0010@\u001a\u00020$H\u0017¢\u0006\u0004\b@\u00107J\u0011\u0010A\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bA\u0010\u0012J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\bJ\u0019\u0010C\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\bC\u0010/J\u0011\u0010D\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bD\u0010\u0012J\u0017\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\fH\u0016¢\u0006\u0004\bF\u0010/J\u0011\u0010G\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u00020)H\u0016¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010SR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u0010OR\u0018\u0010V\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010OR\u0018\u0010W\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010QR\u0018\u0010Y\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010X¨\u0006["}, d2 = {"Lf6/MY3jR;", "LZ5/LNd998w;", "Lcom/paytm/notification/data/net/MY3jR;", "eventRestApi", "<init>", "(Lcom/paytm/notification/data/net/MY3jR;)V", "", "wtGiK9b", "()V", "LC6/AAnYcst;", "eTQUrp", "()LC6/AAnYcst;", "", "message", "mK94T", "(Ljava/lang/String;)Ljava/lang/String;", "eszJ2B0a", "ivfTYNl", "()Ljava/lang/String;", "Lcom/paytm/notification/models/PaytmNotificationConfig;", "config", "rJCQt16", "(Lcom/paytm/notification/models/PaytmNotificationConfig;)V", "aXYSYCVY", "Lcom/paytm/notification/models/request/TokenRegisterRequest;", "request", "endpoints", "channelId", "token", SFMiYa.KEY_SECRET, "clientId", "Lp6/MY3jR;", "bsO5Vo", "(Lcom/paytm/notification/models/request/TokenRegisterRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zDWsfFRp", "(Lcom/paytm/notification/models/request/TokenRegisterRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "statusWithCustomerId", "statusTokenOnly", "eImdmIyv", "(ZZ)V", "", "uTIfLNK0", "()J", "mTWLV", "(Z)V", "osx7Pl0E", "(Ljava/lang/String;)V", "paytmNotificationConfig", "qLLw0g", "eLbhX59K", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEnabled", "q1ORKN", "c1pvtY", "()Z", "key", "rjljd6i", "(Ljava/lang/String;)Z", "getConfig", "()Lcom/paytm/notification/models/PaytmNotificationConfig;", "dUI84", "sMxPLer", "oZ7qYn", "n84TFkA9", "oyaOvpOs", "nyeBEo", "zPJpxWz", "jAM6dcNA", "version", "uYRSwDm", "rtsRj", "()Ljava/lang/Long;", "uploadTime", "yxejkub", "(J)V", "Lcom/paytm/notification/data/net/MY3jR;", "Lcom/paytm/notification/models/PaytmNotificationConfig;", "notiConfig", "Ljava/lang/String;", "fcmToken", "Ljava/lang/Long;", "fcmTokenDateTime", "Ljava/lang/Boolean;", "tokenSyncStatus", "tokenSyncStatusWithCustomerId", "sdkVersion", "activityLogUploadTime", "LC6/AAnYcst;", "sharedPreferences", "MY3jR", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR implements LNd998w {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("notiConfig")
    private PaytmNotificationConfig notiConfig;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    @SerializedName("channelId")
    private volatile String channelId;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("fcmToken")
    private volatile String fcmToken;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final com.paytm.notification.data.net.MY3jR eventRestApi;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("tokenSyncStatus")
    private volatile Boolean tokenSyncStatus;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    @SerializedName("sdkVersion")
    private volatile String sdkVersion;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    @SerializedName("tokenSyncStatusWithCustomerId")
    private volatile Boolean tokenSyncStatusWithCustomerId;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    @SerializedName("activityLogUploadTime")
    private volatile Long activityLogUploadTime;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("fcmTokenDateTime")
    private volatile Long fcmTokenDateTime;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    @SerializedName("sharedPreferences")
    private AAnYcst sharedPreferences;

    public MY3jR(com.paytm.notification.data.net.MY3jR eventRestApi) {
        Intrinsics.checkNotNullParameter(eventRestApi, "eventRestApi");
        this.eventRestApi = eventRestApi;
        nyeBEo();
    }

    @Override // Z5.LNd998w
    public void aXYSYCVY() {
        PaytmNotificationConfig paytmNotificationConfig = this.notiConfig;
        if (paytmNotificationConfig != null) {
            paytmNotificationConfig.setCustomerId$paytmnotification_paytmRelease(null);
        }
        Boolean bool = Boolean.FALSE;
        this.tokenSyncStatus = bool;
        this.tokenSyncStatusWithCustomerId = bool;
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR);
        p466p6.LNd998w lNd998w = p466p6.LNd998w.eszJ2B0a;
        String strELbhX59K = lNd998w.eLbhX59K(mY3jR);
        PaytmNotificationConfig paytmNotificationConfig2 = this.notiConfig;
        String customerId = paytmNotificationConfig2 != null ? paytmNotificationConfig2.getCustomerId() : null;
        c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + strELbhX59K + ") configLogout() customerId=" + customerId + ", tokenSyncStatus=" + this.tokenSyncStatus + ", tokenSyncStatusWithCustomerId=" + this.tokenSyncStatusWithCustomerId, new Object[0]);
        AAnYcst aAnYcstETQUrp = eTQUrp();
        aAnYcstETQUrp.wtGiK9b("PUSH_customer_id_v4", null, false);
        aAnYcstETQUrp.eImdmIyv("PUSH_token_sync_status_v2", false, false);
        aAnYcstETQUrp.eImdmIyv("PUSH_token_sync_status_with_customer_id_v2", false, false);
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - logout() : [PUSH_customer_id_v4] null, [PUSH_token_sync_status_v2] false, [PUSH_token_sync_status_with_customer_id_v2] false", new Object[0]);
    }

    @Override // Z5.LNd998w
    public Object bsO5Vo(TokenRegisterRequest tokenRegisterRequest, String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        return this.eventRestApi.eszJ2B0a(tokenRegisterRequest, str, str2, str3, str4, str5, continuation);
    }

    @Override // Z5.LNd998w
    public boolean c1pvtY() {
        return AAnYcst.q1ORKN(eTQUrp(), "notification_sound_pref", true, false, 4, null);
    }

    @Override // Z5.LNd998w
    public String dUI84() {
        if (this.fcmToken != null) {
            return this.fcmToken;
        }
        this.fcmToken = AAnYcst.sMxPLer(eTQUrp(), "PUSH_fcm_token_v4", null, false, 4, null);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - getFcmToken() - [PUSH_fcm_token_v4] " + this.fcmToken, new Object[0]);
        return this.fcmToken;
    }

    @Override // Z5.LNd998w
    public void eImdmIyv(boolean statusWithCustomerId, boolean statusTokenOnly) {
        this.tokenSyncStatus = Boolean.valueOf(statusTokenOnly);
        if (Intrinsics.areEqual(this.tokenSyncStatus, Boolean.TRUE)) {
            wtGiK9b();
        }
        this.tokenSyncStatusWithCustomerId = Boolean.valueOf(statusWithCustomerId);
        AAnYcst aAnYcstETQUrp = eTQUrp();
        aAnYcstETQUrp.eImdmIyv("PUSH_token_sync_status_v2", statusTokenOnly, false);
        aAnYcstETQUrp.eImdmIyv("PUSH_token_sync_status_with_customer_id_v2", statusWithCustomerId, false);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - setSyncStatus() : [PUSH_token_sync_status_v2] " + statusTokenOnly + ", [PUSH_token_sync_status_with_customer_id_v2] " + statusWithCustomerId, new Object[0]);
    }

    @Override // Z5.LNd998w
    public Object eLbhX59K(String str, String str2, String str3, Continuation continuation) {
        return this.eventRestApi.eLbhX59K(str, str2, str3, continuation);
    }

    public final AAnYcst eTQUrp() {
        if (this.sharedPreferences == null) {
            synchronized (this) {
                try {
                    if (this.sharedPreferences == null) {
                        Context contextRjljd6i = GU39Hcg.aXYSYCVY.rjljd6i();
                        Intrinsics.checkNotNull(contextRjljd6i);
                        this.sharedPreferences = AAnYcst.aXYSYCVY.osx7Pl0E(contextRjljd6i, CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AAnYcst aAnYcst = this.sharedPreferences;
        Intrinsics.checkNotNull(aAnYcst);
        return aAnYcst;
    }

    public final String eszJ2B0a(String message) {
        if (message == null || message.length() == 0) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(message, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }

    @Override // Z5.LNd998w
    public synchronized PaytmNotificationConfig getConfig() {
        String strIvfTYNl;
        PaytmNotificationConfig paytmNotificationConfig;
        PaytmNotificationConfig paytmNotificationConfig2;
        PaytmNotificationConfig paytmNotificationConfig3;
        PaytmNotificationConfig paytmNotificationConfig4;
        PaytmNotificationConfig paytmNotificationConfig5 = this.notiConfig;
        if (paytmNotificationConfig5 != null) {
            Intrinsics.checkNotNull(paytmNotificationConfig5);
            return paytmNotificationConfig5;
        }
        GU39Hcg.MY3jR mY3jR = GU39Hcg.aXYSYCVY;
        if (mY3jR.rjljd6i() != null) {
            p100d6.MY3jR mY3jR2 = p100d6.MY3jR.eszJ2B0a;
            Context contextRjljd6i = mY3jR.rjljd6i();
            Intrinsics.checkNotNull(contextRjljd6i);
            strIvfTYNl = mY3jR2.ivfTYNl(contextRjljd6i);
        } else {
            strIvfTYNl = null;
        }
        String str = strIvfTYNl;
        AAnYcst aAnYcstETQUrp = eTQUrp();
        PaytmNotificationConfig paytmNotificationConfigBuild = new PaytmNotificationConfig.Builder().build();
        this.notiConfig = paytmNotificationConfigBuild;
        if (paytmNotificationConfigBuild != null) {
            paytmNotificationConfigBuild.setAppId$paytmnotification_paytmRelease(eszJ2B0a(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_app_id", null, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig6 = this.notiConfig;
        if (paytmNotificationConfig6 != null) {
            paytmNotificationConfig6.setSenderId$paytmnotification_paytmRelease(eszJ2B0a(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_sender_id", null, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig7 = this.notiConfig;
        if (paytmNotificationConfig7 != null) {
            paytmNotificationConfig7.setAppKey$paytmnotification_paytmRelease(eszJ2B0a(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_app_key", null, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig8 = this.notiConfig;
        if (paytmNotificationConfig8 != null) {
            paytmNotificationConfig8.setApiKey$paytmnotification_paytmRelease(eszJ2B0a(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_api_key", null, false, 4, null)));
        }
        int iJAM6dcNA = AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_flash_primary_color", -1, false, 4, null);
        if (iJAM6dcNA != -1) {
            PaytmNotificationConfig paytmNotificationConfig9 = this.notiConfig;
            if (paytmNotificationConfig9 != null) {
                paytmNotificationConfig9.setFlashPrimaryColor$paytmnotification_paytmRelease(Integer.valueOf(iJAM6dcNA));
            }
        } else {
            PaytmNotificationConfig paytmNotificationConfig10 = this.notiConfig;
            if (paytmNotificationConfig10 != null) {
                paytmNotificationConfig10.setFlashPrimaryColor$paytmnotification_paytmRelease(Integer.valueOf(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT)));
            }
        }
        int iJAM6dcNA2 = AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_flash_primary_color_from_resource", -1, false, 4, null);
        if (iJAM6dcNA2 != -1 && (paytmNotificationConfig4 = this.notiConfig) != null) {
            paytmNotificationConfig4.setFlashPrimaryColorFromResource$paytmnotification_paytmRelease(Integer.valueOf(iJAM6dcNA2));
        }
        int iJAM6dcNA3 = AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_flash_secondary_color", -1, false, 4, null);
        if (iJAM6dcNA3 != -1) {
            PaytmNotificationConfig paytmNotificationConfig11 = this.notiConfig;
            if (paytmNotificationConfig11 != null) {
                paytmNotificationConfig11.setFlashSecondaryColor$paytmnotification_paytmRelease(Integer.valueOf(iJAM6dcNA3));
            }
        } else {
            PaytmNotificationConfig paytmNotificationConfig12 = this.notiConfig;
            if (paytmNotificationConfig12 != null) {
                paytmNotificationConfig12.setFlashSecondaryColor$paytmnotification_paytmRelease(Integer.valueOf(Color.parseColor("#504efa")));
            }
        }
        int iJAM6dcNA4 = AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_flash_secondary_color_from_resource", -1, false, 4, null);
        if (iJAM6dcNA4 != -1 && (paytmNotificationConfig3 = this.notiConfig) != null) {
            paytmNotificationConfig3.setFlashSecondaryColorFromResource$paytmnotification_paytmRelease(Integer.valueOf(iJAM6dcNA4));
        }
        int iJAM6dcNA5 = AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_show_flash", -1, false, 4, null);
        if (iJAM6dcNA5 != -1 && (paytmNotificationConfig2 = this.notiConfig) != null) {
            boolean z10 = true;
            if (iJAM6dcNA5 != 1) {
                z10 = false;
            }
            paytmNotificationConfig2.setShowFlashFromPush$paytmnotification_paytmRelease(Boolean.valueOf(z10));
        }
        int iJAM6dcNA6 = AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_notification_accent_color", -1, false, 4, null);
        if (iJAM6dcNA6 != -1) {
            PaytmNotificationConfig paytmNotificationConfig13 = this.notiConfig;
            if (paytmNotificationConfig13 != null) {
                paytmNotificationConfig13.setNotificationAccentColor$paytmnotification_paytmRelease(Integer.valueOf(iJAM6dcNA6));
            }
        } else {
            PaytmNotificationConfig paytmNotificationConfig14 = this.notiConfig;
            if (paytmNotificationConfig14 != null) {
                paytmNotificationConfig14.setNotificationAccentColor$paytmnotification_paytmRelease(Integer.valueOf(Color.parseColor("#012b72")));
            }
        }
        int iJAM6dcNA7 = AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_notification_accent_color_from_resource", -1, false, 4, null);
        if (iJAM6dcNA7 != -1 && (paytmNotificationConfig = this.notiConfig) != null) {
            paytmNotificationConfig.setNotificationAccentColorFromResource$paytmnotification_paytmRelease(Integer.valueOf(iJAM6dcNA7));
        }
        PaytmNotificationConfig paytmNotificationConfig15 = this.notiConfig;
        if (paytmNotificationConfig15 != null) {
            paytmNotificationConfig15.setCustomerId$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_customer_id_v4", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig16 = this.notiConfig;
        if (paytmNotificationConfig16 != null) {
            String strSMxPLer = AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_device_id", str, false, 4, null);
            aAnYcstETQUrp = aAnYcstETQUrp;
            paytmNotificationConfig16.setDeviceId$paytmnotification_paytmRelease(strSMxPLer);
        }
        PaytmNotificationConfig paytmNotificationConfig17 = this.notiConfig;
        if (paytmNotificationConfig17 != null) {
            paytmNotificationConfig17.setServerEndPoints$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_server_end_points", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig18 = this.notiConfig;
        if (paytmNotificationConfig18 != null) {
            paytmNotificationConfig18.setAppLanguage$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_app_language", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig19 = this.notiConfig;
        if (paytmNotificationConfig19 != null) {
            paytmNotificationConfig19.setAppVersion$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_app_version", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig20 = this.notiConfig;
        if (paytmNotificationConfig20 != null) {
            paytmNotificationConfig20.setBuildFlavour$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_build_flavour", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig21 = this.notiConfig;
        if (paytmNotificationConfig21 != null) {
            paytmNotificationConfig21.setClientName$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_client_name", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig22 = this.notiConfig;
        if (paytmNotificationConfig22 != null) {
            paytmNotificationConfig22.setFlashEnabled$paytmnotification_paytmRelease(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstETQUrp, "PUSH_flash_enabled", true, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig23 = this.notiConfig;
        if (paytmNotificationConfig23 != null) {
            paytmNotificationConfig23.setPushEnabled$paytmnotification_paytmRelease(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstETQUrp, "PUSH_push_enabled", true, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig24 = this.notiConfig;
        if (paytmNotificationConfig24 != null) {
            paytmNotificationConfig24.setEventBatchEndPoint$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_eb_server_end_points", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig25 = this.notiConfig;
        if (paytmNotificationConfig25 != null) {
            paytmNotificationConfig25.setFlashEndPoint$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_flash_server_end_points", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig26 = this.notiConfig;
        if (paytmNotificationConfig26 != null) {
            paytmNotificationConfig26.setEventBatchFrequency$paytmnotification_paytmRelease(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_batch_freq", 0, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig27 = this.notiConfig;
        if (paytmNotificationConfig27 != null) {
            paytmNotificationConfig27.setEventBatchSize$paytmnotification_paytmRelease(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_batch_size", 0, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig28 = this.notiConfig;
        if (paytmNotificationConfig28 != null) {
            paytmNotificationConfig28.setSecret$paytmnotification_paytmRelease(eszJ2B0a(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_secret_encode", null, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig29 = this.notiConfig;
        if (paytmNotificationConfig29 != null) {
            paytmNotificationConfig29.setMsgIcon$paytmnotification_paytmRelease(Integer.valueOf(AAnYcst.jAM6dcNA(aAnYcstETQUrp, "PUSH_msg_icon", -1, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig30 = this.notiConfig;
        if (paytmNotificationConfig30 != null) {
            paytmNotificationConfig30.setLoginMode$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_login_state", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig31 = this.notiConfig;
        if (paytmNotificationConfig31 != null) {
            paytmNotificationConfig31.setConfigEndPoints$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_config_end_points", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig32 = this.notiConfig;
        if (paytmNotificationConfig32 != null) {
            paytmNotificationConfig32.setShowDebugLogs$paytmnotification_paytmRelease(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstETQUrp, "PUSH_is_enable_log", false, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig33 = this.notiConfig;
        if (paytmNotificationConfig33 != null) {
            paytmNotificationConfig33.setBankPushEndPoint$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_bank_server_end_points", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig34 = this.notiConfig;
        if (paytmNotificationConfig34 != null) {
            paytmNotificationConfig34.setBankPushEnabled$paytmnotification_paytmRelease(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstETQUrp, "PUSH_bank_push_enabled", false, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig35 = this.notiConfig;
        if (paytmNotificationConfig35 != null) {
            paytmNotificationConfig35.setBankPushSecret$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "PUSH_bank_push_secret", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig36 = this.notiConfig;
        if (paytmNotificationConfig36 != null) {
            paytmNotificationConfig36.setStickyPushEnable$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "sticky_push_enable", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig37 = this.notiConfig;
        if (paytmNotificationConfig37 != null) {
            paytmNotificationConfig37.setStickyTimerPush$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "sticky_timer_push_enable", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig38 = this.notiConfig;
        if (paytmNotificationConfig38 != null) {
            paytmNotificationConfig38.setPushCleanAge$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "pushCleanAge", null, false, 4, null));
        }
        PaytmNotificationConfig paytmNotificationConfig39 = this.notiConfig;
        if (paytmNotificationConfig39 != null) {
            paytmNotificationConfig39.setCompressionEnabled$paytmnotification_paytmRelease(Boolean.valueOf(AAnYcst.q1ORKN(aAnYcstETQUrp, "is_compression_enabled", false, false, 4, null)));
        }
        PaytmNotificationConfig paytmNotificationConfig40 = this.notiConfig;
        if (paytmNotificationConfig40 != null) {
            paytmNotificationConfig40.setServerEndPointFull$paytmnotification_paytmRelease(AAnYcst.sMxPLer(aAnYcstETQUrp, "server_end_points_full", null, false, 4, null));
        }
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR3 = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR3).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ")(SharedPref)(PushConfig) - getConfig() - " + this.notiConfig, new Object[0]);
        PaytmNotificationConfig paytmNotificationConfig41 = this.notiConfig;
        Intrinsics.checkNotNull(paytmNotificationConfig41);
        return paytmNotificationConfig41;
    }

    @Override // Z5.LNd998w
    public String ivfTYNl() {
        try {
            return getConfig().getSecret();
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).zDWsfFRp(e10, "Key secret not found", new Object[0]);
            return null;
        }
    }

    @Override // Z5.LNd998w
    public String jAM6dcNA() {
        if (this.sdkVersion != null) {
            return this.sdkVersion;
        }
        this.sdkVersion = AAnYcst.sMxPLer(eTQUrp(), "PUSH_sdk_version", null, false, 4, null);
        return this.sdkVersion;
    }

    public final String mK94T(String message) {
        if (message == null || message.length() == 0) {
            return null;
        }
        Charset charset = Charsets.UTF_8;
        byte[] bytes = message.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(bytes, 0);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
        return new String(bArrEncode, charset);
    }

    @Override // Z5.LNd998w
    public void mTWLV(boolean statusWithCustomerId) {
        this.tokenSyncStatusWithCustomerId = Boolean.valueOf(statusWithCustomerId);
        eTQUrp().eImdmIyv("PUSH_token_sync_status_with_customer_id_v2", statusWithCustomerId, false);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - setSyncStatusWithCustomerId() : [PUSH_token_sync_status_with_customer_id_v2] " + statusWithCustomerId, new Object[0]);
    }

    @Override // Z5.LNd998w
    public boolean n84TFkA9() {
        if (this.tokenSyncStatusWithCustomerId != null) {
            Boolean bool = this.tokenSyncStatusWithCustomerId;
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        this.tokenSyncStatusWithCustomerId = Boolean.valueOf(AAnYcst.q1ORKN(eTQUrp(), "PUSH_token_sync_status_with_customer_id_v2", false, false, 4, null));
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - getFcmSyncStatusWithCustomerId() - [PUSH_token_sync_status_with_customer_id_v2] " + this.tokenSyncStatusWithCustomerId, new Object[0]);
        Boolean bool2 = this.tokenSyncStatusWithCustomerId;
        Intrinsics.checkNotNull(bool2);
        return bool2.booleanValue();
    }

    public void nyeBEo() {
        com.paytm.paicommon.MY3jR mY3jR = new com.paytm.paicommon.MY3jR(p6.LNd998w.MY3jR.PUSH_SIGNAL);
        Context contextRjljd6i = GU39Hcg.aXYSYCVY.rjljd6i();
        boolean z10 = false;
        SharedPreferences sharedPreferences = contextRjljd6i != null ? contextRjljd6i.getSharedPreferences("com.paytm.android_notification", 0) : null;
        if (sharedPreferences != null && sharedPreferences.contains(mY3jR.eszJ2B0a("PUSH_sdk_version", "PUSH_")) && sharedPreferences.getString(mY3jR.eszJ2B0a("PUSH_sdk_version", "PUSH_"), null) != null) {
            z10 = true;
        }
        if (sharedPreferences == null || !z10) {
            return;
        }
        AAnYcst aAnYcstETQUrp = eTQUrp();
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_fcm_token_v4", "PUSH_");
        mY3jR.zDWsfFRp(sharedPreferences, aAnYcstETQUrp, "PUSH_fcm_token_datetime", "PUSH_");
        mY3jR.aXYSYCVY(sharedPreferences, aAnYcstETQUrp, "PUSH_token_sync_status_v2", "PUSH_");
        mY3jR.aXYSYCVY(sharedPreferences, aAnYcstETQUrp, "PUSH_token_sync_status_with_customer_id_v2", "PUSH_");
        mY3jR.zDWsfFRp(sharedPreferences, aAnYcstETQUrp, "PUSH_TOKEN_SYNC_SUCCESSFUL_TIME_STAMP", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_channel_id_v4", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_sdk_version", "PUSH_");
        mY3jR.zDWsfFRp(sharedPreferences, aAnYcstETQUrp, "PUSH_activityLogUploadTime", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_customer_id_v4", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_device_id", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_server_end_points", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_inbox_server_end_points", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_flash_server_end_points", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_eb_server_end_points", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_app_language", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_app_version", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_build_flavour", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_client_name", "PUSH_");
        mY3jR.aXYSYCVY(sharedPreferences, aAnYcstETQUrp, "PUSH_inbox_enabled", "PUSH_");
        mY3jR.aXYSYCVY(sharedPreferences, aAnYcstETQUrp, "PUSH_flash_enabled", "PUSH_");
        mY3jR.aXYSYCVY(sharedPreferences, aAnYcstETQUrp, "PUSH_push_enabled", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_batch_freq", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_batch_size", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_msg_icon", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_secret_encode", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_login_state", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_login_state", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_config_end_points", "PUSH_");
        mY3jR.aXYSYCVY(sharedPreferences, aAnYcstETQUrp, "PUSH_is_enable_log", "PUSH_");
        mY3jR.aXYSYCVY(sharedPreferences, aAnYcstETQUrp, "PUSH_msg_count_job_enable", "PUSH_");
        mY3jR.zDWsfFRp(sharedPreferences, aAnYcstETQUrp, "PUSH_msg_count_interval", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_app_id", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_sender_id", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_app_key", "PUSH_");
        mY3jR.ivfTYNl(sharedPreferences, aAnYcstETQUrp, "PUSH_api_key", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_flash_primary_color", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_flash_primary_color_from_resource", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_flash_secondary_color", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_flash_secondary_color_from_resource", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_show_flash", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_notification_accent_color", "PUSH_");
        mY3jR.eLbhX59K(sharedPreferences, aAnYcstETQUrp, "PUSH_notification_accent_color_from_resource", "PUSH_");
    }

    @Override // Z5.LNd998w
    public boolean oZ7qYn() {
        if (this.tokenSyncStatus != null) {
            Boolean bool = this.tokenSyncStatus;
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        this.tokenSyncStatus = Boolean.valueOf(AAnYcst.q1ORKN(eTQUrp(), "PUSH_token_sync_status_v2", false, false, 4, null));
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - getFcmSyncStatus() - [PUSH_token_sync_status_v2] " + this.tokenSyncStatus, new Object[0]);
        Boolean bool2 = this.tokenSyncStatus;
        Intrinsics.checkNotNull(bool2);
        return bool2.booleanValue();
    }

    @Override // Z5.LNd998w
    public void osx7Pl0E(String channelId) {
        this.channelId = channelId;
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("setChannelId() channelId=" + channelId, new Object[0]);
        eTQUrp().wtGiK9b("PUSH_channel_id_v4", channelId, false);
    }

    @Override // Z5.LNd998w
    public String oyaOvpOs() {
        if (this.channelId != null) {
            return this.channelId;
        }
        this.channelId = AAnYcst.sMxPLer(eTQUrp(), "PUSH_channel_id_v4", null, false, 4, null);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - getChannelId() - [PUSH_channel_id_v4] " + this.channelId, new Object[0]);
        return this.channelId;
    }

    @Override // Z5.LNd998w
    public void q1ORKN(boolean isEnabled) {
        eTQUrp().eImdmIyv("notification_sound_pref", isEnabled, false);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - setNotificationSoundPref - " + isEnabled + " ", new Object[0]);
    }

    @Override // Z5.LNd998w
    public synchronized void qLLw0g(PaytmNotificationConfig paytmNotificationConfig) {
        try {
            Intrinsics.checkNotNullParameter(paytmNotificationConfig, "paytmNotificationConfig");
            AAnYcst aAnYcstETQUrp = eTQUrp();
            getConfig();
            if (paytmNotificationConfig.getAppId() != null) {
                PaytmNotificationConfig paytmNotificationConfig2 = this.notiConfig;
                if (paytmNotificationConfig2 != null) {
                    paytmNotificationConfig2.setAppId$paytmnotification_paytmRelease(paytmNotificationConfig.getAppId());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_app_id", mK94T(paytmNotificationConfig.getAppId()), false);
            }
            if (paytmNotificationConfig.getSenderId() != null) {
                PaytmNotificationConfig paytmNotificationConfig3 = this.notiConfig;
                if (paytmNotificationConfig3 != null) {
                    paytmNotificationConfig3.setSenderId$paytmnotification_paytmRelease(paytmNotificationConfig.getSenderId());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_sender_id", mK94T(paytmNotificationConfig.getSenderId()), false);
            }
            if (paytmNotificationConfig.getAppKey() != null) {
                PaytmNotificationConfig paytmNotificationConfig4 = this.notiConfig;
                if (paytmNotificationConfig4 != null) {
                    paytmNotificationConfig4.setAppKey$paytmnotification_paytmRelease(paytmNotificationConfig.getAppKey());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_app_key", mK94T(paytmNotificationConfig.getAppKey()), false);
            }
            if (paytmNotificationConfig.getApiKey() != null) {
                PaytmNotificationConfig paytmNotificationConfig5 = this.notiConfig;
                if (paytmNotificationConfig5 != null) {
                    paytmNotificationConfig5.setApiKey$paytmnotification_paytmRelease(paytmNotificationConfig.getApiKey());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_api_key", mK94T(paytmNotificationConfig.getApiKey()), false);
            }
            if (paytmNotificationConfig.getFlashPrimaryColor() != null) {
                PaytmNotificationConfig paytmNotificationConfig6 = this.notiConfig;
                if (paytmNotificationConfig6 != null) {
                    paytmNotificationConfig6.setFlashPrimaryColor$paytmnotification_paytmRelease(paytmNotificationConfig.getFlashPrimaryColor());
                }
                Integer flashPrimaryColor = paytmNotificationConfig.getFlashPrimaryColor();
                Intrinsics.checkNotNull(flashPrimaryColor);
                aAnYcstETQUrp.eTQUrp("PUSH_flash_primary_color", flashPrimaryColor.intValue(), false);
            }
            if (paytmNotificationConfig.getFlashPrimaryColorFromResource() != null) {
                PaytmNotificationConfig paytmNotificationConfig7 = this.notiConfig;
                if (paytmNotificationConfig7 != null) {
                    paytmNotificationConfig7.setFlashPrimaryColorFromResource$paytmnotification_paytmRelease(paytmNotificationConfig.getFlashPrimaryColorFromResource());
                }
                Integer flashPrimaryColorFromResource = paytmNotificationConfig.getFlashPrimaryColorFromResource();
                Intrinsics.checkNotNull(flashPrimaryColorFromResource);
                aAnYcstETQUrp.eTQUrp("PUSH_flash_primary_color_from_resource", flashPrimaryColorFromResource.intValue(), false);
            }
            if (paytmNotificationConfig.getFlashSecondaryColor() != null) {
                PaytmNotificationConfig paytmNotificationConfig8 = this.notiConfig;
                if (paytmNotificationConfig8 != null) {
                    paytmNotificationConfig8.setFlashSecondaryColor$paytmnotification_paytmRelease(paytmNotificationConfig.getFlashSecondaryColor());
                }
                Integer flashSecondaryColor = paytmNotificationConfig.getFlashSecondaryColor();
                Intrinsics.checkNotNull(flashSecondaryColor);
                aAnYcstETQUrp.eTQUrp("PUSH_flash_secondary_color", flashSecondaryColor.intValue(), false);
            }
            if (paytmNotificationConfig.getFlashSecondaryColorFromResource() != null) {
                PaytmNotificationConfig paytmNotificationConfig9 = this.notiConfig;
                if (paytmNotificationConfig9 != null) {
                    paytmNotificationConfig9.setFlashSecondaryColorFromResource$paytmnotification_paytmRelease(paytmNotificationConfig.getFlashSecondaryColorFromResource());
                }
                Integer flashSecondaryColorFromResource = paytmNotificationConfig.getFlashSecondaryColorFromResource();
                Intrinsics.checkNotNull(flashSecondaryColorFromResource);
                aAnYcstETQUrp.eTQUrp("PUSH_flash_secondary_color_from_resource", flashSecondaryColorFromResource.intValue(), false);
            }
            if (paytmNotificationConfig.getShowFlashFromPush() != null) {
                PaytmNotificationConfig paytmNotificationConfig10 = this.notiConfig;
                if (paytmNotificationConfig10 != null) {
                    paytmNotificationConfig10.setShowFlashFromPush$paytmnotification_paytmRelease(paytmNotificationConfig.getShowFlashFromPush());
                }
                Boolean showFlashFromPush = paytmNotificationConfig.getShowFlashFromPush();
                Intrinsics.checkNotNull(showFlashFromPush);
                aAnYcstETQUrp.eTQUrp("PUSH_show_flash", showFlashFromPush.booleanValue() ? 1 : 0, false);
            }
            if (paytmNotificationConfig.getNotificationAccentColor() != null) {
                PaytmNotificationConfig paytmNotificationConfig11 = this.notiConfig;
                if (paytmNotificationConfig11 != null) {
                    paytmNotificationConfig11.setNotificationAccentColor$paytmnotification_paytmRelease(paytmNotificationConfig.getNotificationAccentColor());
                }
                Integer notificationAccentColor = paytmNotificationConfig.getNotificationAccentColor();
                Intrinsics.checkNotNull(notificationAccentColor);
                aAnYcstETQUrp.eTQUrp("PUSH_notification_accent_color", notificationAccentColor.intValue(), false);
            }
            if (paytmNotificationConfig.getNotificationAccentColorFromResource() != null) {
                PaytmNotificationConfig paytmNotificationConfig12 = this.notiConfig;
                if (paytmNotificationConfig12 != null) {
                    paytmNotificationConfig12.setNotificationAccentColorFromResource$paytmnotification_paytmRelease(paytmNotificationConfig.getNotificationAccentColorFromResource());
                }
                Integer notificationAccentColorFromResource = paytmNotificationConfig.getNotificationAccentColorFromResource();
                Intrinsics.checkNotNull(notificationAccentColorFromResource);
                aAnYcstETQUrp.eTQUrp("PUSH_notification_accent_color_from_resource", notificationAccentColorFromResource.intValue(), false);
            }
            if (paytmNotificationConfig.getAppVersion() != null) {
                PaytmNotificationConfig paytmNotificationConfig13 = this.notiConfig;
                if (paytmNotificationConfig13 != null) {
                    paytmNotificationConfig13.setAppVersion$paytmnotification_paytmRelease(paytmNotificationConfig.getAppVersion());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_app_version", paytmNotificationConfig.getAppVersion(), false);
            }
            if (paytmNotificationConfig.getClientName() != null) {
                PaytmNotificationConfig paytmNotificationConfig14 = this.notiConfig;
                if (paytmNotificationConfig14 != null) {
                    paytmNotificationConfig14.setClientName$paytmnotification_paytmRelease(paytmNotificationConfig.getClientName());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_client_name", paytmNotificationConfig.getClientName(), false);
            }
            if (paytmNotificationConfig.getSecret() != null) {
                PaytmNotificationConfig paytmNotificationConfig15 = this.notiConfig;
                if (paytmNotificationConfig15 != null) {
                    paytmNotificationConfig15.setSecret$paytmnotification_paytmRelease(paytmNotificationConfig.getSecret());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_secret_encode", mK94T(paytmNotificationConfig.getSecret()), false);
            }
            if (paytmNotificationConfig.getMsgIcon() != null) {
                PaytmNotificationConfig paytmNotificationConfig16 = this.notiConfig;
                if (paytmNotificationConfig16 != null) {
                    paytmNotificationConfig16.setMsgIcon$paytmnotification_paytmRelease(paytmNotificationConfig.getMsgIcon());
                }
                Integer msgIcon = paytmNotificationConfig.getMsgIcon();
                Intrinsics.checkNotNull(msgIcon);
                aAnYcstETQUrp.eTQUrp("PUSH_msg_icon", msgIcon.intValue(), false);
            }
            if (paytmNotificationConfig.getLoginMode() != null) {
                PaytmNotificationConfig paytmNotificationConfig17 = this.notiConfig;
                if (paytmNotificationConfig17 != null) {
                    paytmNotificationConfig17.setLoginMode$paytmnotification_paytmRelease(paytmNotificationConfig.getLoginMode());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_login_state", paytmNotificationConfig.getLoginMode(), false);
            }
            if (paytmNotificationConfig.getConfigEndPoints() != null) {
                PaytmNotificationConfig paytmNotificationConfig18 = this.notiConfig;
                if (paytmNotificationConfig18 != null) {
                    paytmNotificationConfig18.setConfigEndPoints$paytmnotification_paytmRelease(paytmNotificationConfig.getConfigEndPoints());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_config_end_points", paytmNotificationConfig.getConfigEndPoints(), false);
            }
            if (paytmNotificationConfig.getCustomerId() != null) {
                PaytmNotificationConfig paytmNotificationConfig19 = this.notiConfig;
                if (paytmNotificationConfig19 != null) {
                    paytmNotificationConfig19.setCustomerId$paytmnotification_paytmRelease(paytmNotificationConfig.getCustomerId());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_customer_id_v4", paytmNotificationConfig.getCustomerId(), false);
            }
            if (paytmNotificationConfig.getServerEndPoints() != null) {
                PaytmNotificationConfig paytmNotificationConfig20 = this.notiConfig;
                if (paytmNotificationConfig20 != null) {
                    paytmNotificationConfig20.setServerEndPoints$paytmnotification_paytmRelease(paytmNotificationConfig.getServerEndPoints());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_server_end_points", paytmNotificationConfig.getServerEndPoints(), false);
            }
            if (paytmNotificationConfig.getFlashEndPoint() != null) {
                PaytmNotificationConfig paytmNotificationConfig21 = this.notiConfig;
                if (paytmNotificationConfig21 != null) {
                    paytmNotificationConfig21.setFlashEndPoint$paytmnotification_paytmRelease(paytmNotificationConfig.getFlashEndPoint());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_flash_server_end_points", paytmNotificationConfig.getFlashEndPoint(), false);
            }
            if (paytmNotificationConfig.getEventBatchEndPoint() != null) {
                PaytmNotificationConfig paytmNotificationConfig22 = this.notiConfig;
                if (paytmNotificationConfig22 != null) {
                    paytmNotificationConfig22.setEventBatchEndPoint$paytmnotification_paytmRelease(paytmNotificationConfig.getEventBatchEndPoint());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_eb_server_end_points", paytmNotificationConfig.getEventBatchEndPoint(), false);
            }
            if (paytmNotificationConfig.getEventBatchFrequency() != null) {
                Integer eventBatchFrequency = paytmNotificationConfig.getEventBatchFrequency();
                if ((eventBatchFrequency != null ? eventBatchFrequency.intValue() : 0) > 0) {
                    PaytmNotificationConfig paytmNotificationConfig23 = this.notiConfig;
                    if (paytmNotificationConfig23 != null) {
                        paytmNotificationConfig23.setEventBatchFrequency$paytmnotification_paytmRelease(paytmNotificationConfig.getEventBatchFrequency());
                    }
                    Integer eventBatchFrequency2 = paytmNotificationConfig.getEventBatchFrequency();
                    aAnYcstETQUrp.eTQUrp("PUSH_batch_freq", eventBatchFrequency2 != null ? eventBatchFrequency2.intValue() : 0, false);
                }
            }
            if (paytmNotificationConfig.getEventBatchSize() != null) {
                Integer eventBatchSize = paytmNotificationConfig.getEventBatchSize();
                if ((eventBatchSize != null ? eventBatchSize.intValue() : 0) > 0) {
                    PaytmNotificationConfig paytmNotificationConfig24 = this.notiConfig;
                    if (paytmNotificationConfig24 != null) {
                        paytmNotificationConfig24.setEventBatchSize$paytmnotification_paytmRelease(paytmNotificationConfig.getEventBatchSize());
                    }
                    Integer eventBatchSize2 = paytmNotificationConfig.getEventBatchSize();
                    aAnYcstETQUrp.eTQUrp("PUSH_batch_size", eventBatchSize2 != null ? eventBatchSize2.intValue() : 0, false);
                }
            }
            if (paytmNotificationConfig.getIsFlashEnabled() != null) {
                PaytmNotificationConfig paytmNotificationConfig25 = this.notiConfig;
                if (paytmNotificationConfig25 != null) {
                    paytmNotificationConfig25.setFlashEnabled$paytmnotification_paytmRelease(paytmNotificationConfig.getIsFlashEnabled());
                }
                Boolean isFlashEnabled = paytmNotificationConfig.getIsFlashEnabled();
                Intrinsics.checkNotNull(isFlashEnabled);
                aAnYcstETQUrp.eImdmIyv("PUSH_flash_enabled", isFlashEnabled.booleanValue(), false);
            }
            if (paytmNotificationConfig.getIsPushEnabled() != null) {
                PaytmNotificationConfig paytmNotificationConfig26 = this.notiConfig;
                if (paytmNotificationConfig26 != null) {
                    paytmNotificationConfig26.setPushEnabled$paytmnotification_paytmRelease(paytmNotificationConfig.getIsPushEnabled());
                }
                Boolean isPushEnabled = paytmNotificationConfig.getIsPushEnabled();
                Intrinsics.checkNotNull(isPushEnabled);
                aAnYcstETQUrp.eImdmIyv("PUSH_push_enabled", isPushEnabled.booleanValue(), false);
            }
            if (paytmNotificationConfig.getDeviceId() != null) {
                PaytmNotificationConfig paytmNotificationConfig27 = this.notiConfig;
                if (paytmNotificationConfig27 != null) {
                    paytmNotificationConfig27.setDeviceId$paytmnotification_paytmRelease(paytmNotificationConfig.getDeviceId());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_device_id", paytmNotificationConfig.getDeviceId(), false);
            }
            if (paytmNotificationConfig.getAppLanguage() != null) {
                PaytmNotificationConfig paytmNotificationConfig28 = this.notiConfig;
                if (paytmNotificationConfig28 != null) {
                    paytmNotificationConfig28.setAppLanguage$paytmnotification_paytmRelease(paytmNotificationConfig.getAppLanguage());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_app_language", paytmNotificationConfig.getAppLanguage(), false);
            }
            if (paytmNotificationConfig.getBuildFlavour() != null) {
                PaytmNotificationConfig paytmNotificationConfig29 = this.notiConfig;
                if (paytmNotificationConfig29 != null) {
                    paytmNotificationConfig29.setBuildFlavour$paytmnotification_paytmRelease(paytmNotificationConfig.getBuildFlavour());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_build_flavour", paytmNotificationConfig.getBuildFlavour(), false);
            }
            if (paytmNotificationConfig.getShowDebugLogs() != null) {
                PaytmNotificationConfig paytmNotificationConfig30 = this.notiConfig;
                if (paytmNotificationConfig30 != null) {
                    paytmNotificationConfig30.setShowDebugLogs$paytmnotification_paytmRelease(paytmNotificationConfig.getShowDebugLogs());
                }
                Boolean showDebugLogs = paytmNotificationConfig.getShowDebugLogs();
                Intrinsics.checkNotNull(showDebugLogs);
                aAnYcstETQUrp.eImdmIyv("PUSH_is_enable_log", showDebugLogs.booleanValue(), false);
            }
            if (paytmNotificationConfig.getBankPushEndPoint() != null) {
                PaytmNotificationConfig paytmNotificationConfig31 = this.notiConfig;
                if (paytmNotificationConfig31 != null) {
                    paytmNotificationConfig31.setBankPushEndPoint$paytmnotification_paytmRelease(paytmNotificationConfig.getBankPushEndPoint());
                }
                aAnYcstETQUrp.wtGiK9b("PUSH_bank_server_end_points", paytmNotificationConfig.getBankPushEndPoint(), false);
            }
            if (paytmNotificationConfig.getIsBankPushEnabled() != null) {
                PaytmNotificationConfig paytmNotificationConfig32 = this.notiConfig;
                if (paytmNotificationConfig32 != null) {
                    paytmNotificationConfig32.setBankPushEnabled$paytmnotification_paytmRelease(paytmNotificationConfig.getIsBankPushEnabled());
                }
                Boolean isBankPushEnabled = paytmNotificationConfig.getIsBankPushEnabled();
                Intrinsics.checkNotNull(isBankPushEnabled);
                aAnYcstETQUrp.eImdmIyv("PUSH_bank_push_enabled", isBankPushEnabled.booleanValue(), false);
            }
            if (paytmNotificationConfig.getBankPushSecret() != null) {
                PaytmNotificationConfig paytmNotificationConfig33 = this.notiConfig;
                if (paytmNotificationConfig33 != null) {
                    paytmNotificationConfig33.setBankPushSecret$paytmnotification_paytmRelease(paytmNotificationConfig.getBankPushSecret());
                }
                String bankPushSecret = paytmNotificationConfig.getBankPushSecret();
                Intrinsics.checkNotNull(bankPushSecret);
                aAnYcstETQUrp.wtGiK9b("PUSH_bank_push_secret", bankPushSecret, false);
            }
            if (paytmNotificationConfig.getIsStickyPushEnable() != null) {
                PaytmNotificationConfig paytmNotificationConfig34 = this.notiConfig;
                if (paytmNotificationConfig34 != null) {
                    paytmNotificationConfig34.setStickyPushEnable$paytmnotification_paytmRelease(paytmNotificationConfig.getIsStickyPushEnable());
                }
                String isStickyPushEnable = paytmNotificationConfig.getIsStickyPushEnable();
                Intrinsics.checkNotNull(isStickyPushEnable);
                aAnYcstETQUrp.wtGiK9b("sticky_push_enable", isStickyPushEnable, false);
            }
            if (paytmNotificationConfig.getIsStickyTimerPush() != null) {
                PaytmNotificationConfig paytmNotificationConfig35 = this.notiConfig;
                if (paytmNotificationConfig35 != null) {
                    paytmNotificationConfig35.setStickyTimerPush$paytmnotification_paytmRelease(paytmNotificationConfig.getIsStickyTimerPush());
                }
                String isStickyTimerPush = paytmNotificationConfig.getIsStickyTimerPush();
                Intrinsics.checkNotNull(isStickyTimerPush);
                aAnYcstETQUrp.wtGiK9b("sticky_timer_push_enable", isStickyTimerPush, false);
            }
            if (paytmNotificationConfig.getPushCleanAge() != null) {
                PaytmNotificationConfig paytmNotificationConfig36 = this.notiConfig;
                if (paytmNotificationConfig36 != null) {
                    paytmNotificationConfig36.setPushCleanAge$paytmnotification_paytmRelease(paytmNotificationConfig.getPushCleanAge());
                }
                String pushCleanAge = paytmNotificationConfig.getPushCleanAge();
                Intrinsics.checkNotNull(pushCleanAge);
                aAnYcstETQUrp.wtGiK9b("pushCleanAge", pushCleanAge, false);
            }
            Boolean isCompressionEnabled = paytmNotificationConfig.getIsCompressionEnabled();
            if (isCompressionEnabled != null) {
                boolean zBooleanValue = isCompressionEnabled.booleanValue();
                PaytmNotificationConfig paytmNotificationConfig37 = this.notiConfig;
                if (paytmNotificationConfig37 != null) {
                    paytmNotificationConfig37.setCompressionEnabled$paytmnotification_paytmRelease(isCompressionEnabled);
                }
                aAnYcstETQUrp.eImdmIyv("is_compression_enabled", zBooleanValue, false);
            }
            if (paytmNotificationConfig.getServerEndPointFull() != null) {
                PaytmNotificationConfig paytmNotificationConfig38 = this.notiConfig;
                if (paytmNotificationConfig38 != null) {
                    paytmNotificationConfig38.setServerEndPointFull$paytmnotification_paytmRelease(paytmNotificationConfig.getServerEndPointFull());
                }
                aAnYcstETQUrp.wtGiK9b("server_end_points_full", paytmNotificationConfig.getServerEndPointFull(), false);
            }
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - updatePaytmNotificationConfig() " + paytmNotificationConfig, new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // Z5.LNd998w
    public void rJCQt16(PaytmNotificationConfig config) throws Exception {
        if (config == null) {
            throw new Exception("Initialization fail: config is null");
        }
        if (config.getAppId() == null) {
            throw new Exception("Initialization fail: FCM appId is null. Please initialize with NotificationProjectConfig.Builder().setAppId()");
        }
        if (config.getAppKey() == null) {
            throw new Exception("Initialization fail: FCM appKey is null. Please initialize with NotificationProjectConfig.Builder().setAppKey()");
        }
        if (config.getSenderId() == null) {
            throw new Exception("Initialization fail: FCM senderId is null. Please initialize with NotificationProjectConfig.Builder().setSenderId()");
        }
        if (config.getApiKey() == null) {
            throw new Exception("Initialization fail: FCM apiKey is null. Please initialize with NotificationProjectConfig.Builder().setApiKey()");
        }
    }

    @Override // Z5.LNd998w
    public boolean rjljd6i(String key) {
        return Intrinsics.areEqual(key, "received_p2p.mp3") || (key != null && StringsKt.startsWith$default(key, "receive_money_", false, 2, (Object) null));
    }

    @Override // Z5.LNd998w
    public Long rtsRj() {
        if (this.activityLogUploadTime != null) {
            return this.activityLogUploadTime;
        }
        this.activityLogUploadTime = Long.valueOf(AAnYcst.oyaOvpOs(eTQUrp(), "PUSH_activityLogUploadTime", 0L, false, 4, null));
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - getLastActivityLogUploadTime() - [PUSH_activityLogUploadTime] " + this.activityLogUploadTime, new Object[0]);
        return this.activityLogUploadTime;
    }

    @Override // Z5.LNd998w
    public long sMxPLer() {
        if (this.fcmTokenDateTime != null) {
            Long l10 = this.fcmTokenDateTime;
            Intrinsics.checkNotNull(l10);
            return l10.longValue();
        }
        this.fcmTokenDateTime = Long.valueOf(AAnYcst.oyaOvpOs(eTQUrp(), "PUSH_fcm_token_datetime", -1L, false, 4, null));
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - getFcmTokenDateTime() - [PUSH_fcm_token_v4] " + this.fcmTokenDateTime, new Object[0]);
        Long l11 = this.fcmTokenDateTime;
        if (l11 != null) {
            return l11.longValue();
        }
        return -1L;
    }

    @Override // Z5.LNd998w
    public long uTIfLNK0() {
        long jOyaOvpOs = AAnYcst.oyaOvpOs(eTQUrp(), "PUSH_TOKEN_SYNC_SUCCESSFUL_TIME_STAMP", -1L, false, 4, null);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - getSyncStatusSuccessfulTime() : [PUSH_TOKEN_SYNC_SUCCESSFUL_TIME_STAMP] " + jOyaOvpOs, new Object[0]);
        return jOyaOvpOs;
    }

    @Override // Z5.LNd998w
    public void uYRSwDm(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.sdkVersion = version;
        eTQUrp().wtGiK9b("PUSH_sdk_version", version, false);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - setSdkVersion() - [PUSH_sdk_version] " + version, new Object[0]);
    }

    public final void wtGiK9b() {
        AAnYcst aAnYcstETQUrp = eTQUrp();
        long jCurrentTimeMillis = System.currentTimeMillis();
        aAnYcstETQUrp.nyeBEo("PUSH_TOKEN_SYNC_SUCCESSFUL_TIME_STAMP", jCurrentTimeMillis, false);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - setSyncStatusSuccessfulTime() : [PUSH_TOKEN_SYNC_SUCCESSFUL_TIME_STAMP] " + jCurrentTimeMillis, new Object[0]);
    }

    @Override // Z5.LNd998w
    public void yxejkub(long uploadTime) {
        this.activityLogUploadTime = Long.valueOf(uploadTime);
        eTQUrp().nyeBEo("PUSH_activityLogUploadTime", uploadTime, false);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - setLastActivityLogUploadTime() - [PUSH_activityLogUploadTime] " + uploadTime, new Object[0]);
    }

    @Override // Z5.LNd998w
    public Object zDWsfFRp(TokenRegisterRequest tokenRegisterRequest, String str, String str2, String str3, String str4, Continuation continuation) {
        return this.eventRestApi.zDWsfFRp(tokenRegisterRequest, str, str2, str3, str4, continuation);
    }

    @Override // Z5.LNd998w
    public void zPJpxWz(String token) {
        this.fcmToken = token;
        this.fcmTokenDateTime = Long.valueOf(System.currentTimeMillis());
        Boolean bool = Boolean.FALSE;
        this.tokenSyncStatus = bool;
        this.tokenSyncStatusWithCustomerId = bool;
        AAnYcst aAnYcstETQUrp = eTQUrp();
        aAnYcstETQUrp.wtGiK9b("PUSH_fcm_token_v4", token, false);
        Long l10 = this.fcmTokenDateTime;
        Intrinsics.checkNotNull(l10);
        aAnYcstETQUrp.nyeBEo("PUSH_fcm_token_datetime", l10.longValue(), false);
        aAnYcstETQUrp.eImdmIyv("PUSH_token_sync_status_v2", false, false);
        aAnYcstETQUrp.eImdmIyv("PUSH_token_sync_status_with_customer_id_v2", false, false);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(PushConfig) - updateFCMToken() - [PUSH_fcm_token_v4] " + token + zkhTrzmEWKTQ.PaRAPFzrplKz + this.fcmTokenDateTime + ", [PUSH_token_sync_status_v2] false, [PUSH_token_sync_status_with_customer_id_v2] false", new Object[0]);
    }
}
