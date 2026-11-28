package com.paytm.notification.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.Html;
import android.text.Spanned;
import androidx.navigation.internal.BX.meAnPBps;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.H8UuVVi;
import com.paytm.notification.PGzD6265;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PaytmCarouselData;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.receivers.ActionReceiver;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JQAVH;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p282j6.Bv3FS;
import t3jmd7k.AliKj1I;
import y2bg43qq.W7Cnq5;
import ypmo8tp.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class LNd998w {
    public static long eLbhX59K;
    public static long zDWsfFRp;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final int aXYSYCVY = 2;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return com.paytm.notification.utils.MY3jR.eszJ2B0a.eszJ2B0a(this.$context, this.$url);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void eLbhX59K(String str, String str2, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.jAM6dcNA()) {
            String str3 = (String) task.uYRSwDm();
            String strZDWsfFRp = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K().zDWsfFRp(str);
            if (str.equals(str3)) {
                com.paytm.paicommon.util.LNd998w.eszJ2B0a.aXYSYCVY(strZDWsfFRp + "Default" + str2, p6.LNd998w.MY3jR.HAWKEYE, null);
                return;
            }
            com.paytm.paicommon.util.LNd998w.eszJ2B0a.aXYSYCVY(strZDWsfFRp + SFConstants.NOTIFICATION_NAME + str2, p6.LNd998w.MY3jR.HAWKEYE, null);
        }
    }

    public final void aXYSYCVY(final String token, final String callForm) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callForm, "callForm");
        FirebaseMessaging.yxejkub().jAM6dcNA().addOnCompleteListener(new OnCompleteListener() { // from class: com.paytm.notification.utils.RFQ3AA8
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                LNd998w.eLbhX59K(token, callForm, task);
            }
        });
    }

    public final String bsO5Vo(PushMessage pushMessage, String key) {
        HashMap<String, Object> extras;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(key, "key");
        Notification notification = pushMessage.getNotification();
        if (notification != null && (extras = notification.getExtras()) != null) {
            Object obj = extras.get(key);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    public final Spanned c1pvtY(String str) {
        String strReplace$default = str != null ? StringsKt.replace$default(str, "\n", "<br>", false, 4, (Object) null) : null;
        if (strReplace$default == null) {
            strReplace$default = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(strReplace$default, 0);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    public final long dUI84(long j10, long j11) {
        return Math.max(j10 - ((new Date().getTime() - j11) / ((long) 1000)), 0L);
    }

    public final void eImdmIyv(Context context, Z5.LNd998w lNd998w, O5Z56VT6.N1vNRFSd notificationBuilder) {
        Integer notificationAccentColor;
        PaytmNotificationConfig config;
        Integer notificationAccentColorFromResource;
        PaytmNotificationConfig config2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationBuilder, "notificationBuilder");
        Integer notificationAccentColor2 = null;
        if (((lNd998w == null || (config2 = lNd998w.getConfig()) == null) ? null : config2.getNotificationAccentColorFromResource()) != null && ((notificationAccentColorFromResource = lNd998w.getConfig().getNotificationAccentColorFromResource()) == null || notificationAccentColorFromResource.intValue() != 0)) {
            Integer notificationAccentColorFromResource2 = lNd998w.getConfig().getNotificationAccentColorFromResource();
            if (notificationAccentColorFromResource2 != null) {
                notificationBuilder.zPJpxWz(fc6oya3h.RFQ3AA8.eLbhX59K(context, notificationAccentColorFromResource2.intValue()));
                return;
            }
            return;
        }
        if (lNd998w != null && (config = lNd998w.getConfig()) != null) {
            notificationAccentColor2 = config.getNotificationAccentColor();
        }
        if (notificationAccentColor2 == null || ((notificationAccentColor = lNd998w.getConfig().getNotificationAccentColor()) != null && notificationAccentColor.intValue() == 0)) {
            notificationBuilder.zPJpxWz(fc6oya3h.RFQ3AA8.eLbhX59K(context, H8UuVVi.pai_pushsdk_notification_color));
            return;
        }
        Integer notificationAccentColor3 = lNd998w.getConfig().getNotificationAccentColor();
        if (notificationAccentColor3 != null) {
            notificationBuilder.zPJpxWz(notificationAccentColor3.intValue());
        }
    }

    public final String ivfTYNl(PushMessage pushMessage) {
        HashMap<String, Object> extras;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Notification notification = pushMessage.getNotification();
        if (notification != null && (extras = notification.getExtras()) != null) {
            Object obj = extras.get("timerType");
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    public final boolean jAM6dcNA() {
        boolean z10 = SystemClock.elapsedRealtime() - eLbhX59K < 1000;
        eLbhX59K = SystemClock.elapsedRealtime();
        return z10;
    }

    public final boolean mTWLV(PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        return (pushMessage.isLiveActivityNotification() && rJCQt16(pushMessage)) ? false : true;
    }

    public final int n84TFkA9() {
        return 201326592;
    }

    public final long oZ7qYn(String str) {
        if (str == null) {
            return 0L;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.parse(str).getTime();
    }

    public final String osx7Pl0E(PushMessage pushMessage) {
        HashMap<String, Object> extras;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Notification notification = pushMessage.getNotification();
        String str = null;
        if (notification != null && (extras = notification.getExtras()) != null) {
            Object obj = extras.get("campaignStartTime");
            str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return "0";
            }
        }
        return str;
    }

    public final boolean oyaOvpOs(PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        HashMap<String, Object> extras = pushMessage.getExtras();
        if (extras != null) {
            Object obj = extras.get("allowDuplicate");
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                return StringsKt.toBooleanStrict(str);
            }
        }
        return false;
    }

    public final PaytmCarouselData q1ORKN(PushMessage pushMessage) {
        PaytmCarouselData paytmCarouselData;
        HashMap<String, Object> extras;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        try {
            Objects.toString(pushMessage.getNotification());
            Notification notification = pushMessage.getNotification();
            Objects.toString(notification != null ? notification.getExtras() : null);
            Notification notification2 = pushMessage.getNotification();
            Object obj = (notification2 == null || (extras = notification2.getExtras()) == null) ? null : extras.get("carousel");
            if (obj == null) {
                return null;
            }
            if (obj instanceof String) {
                obj.toString();
                if (((CharSequence) obj).length() == 0) {
                    return null;
                }
                paytmCarouselData = (PaytmCarouselData) new Gson().fromJson((String) obj, PaytmCarouselData.class);
            } else {
                if (!(obj instanceof Map)) {
                    obj.getClass().toString();
                    return null;
                }
                obj.toString();
                paytmCarouselData = (PaytmCarouselData) new Gson().fromJson(new Gson().toJson(obj), PaytmCarouselData.class);
            }
            Objects.toString(paytmCarouselData);
            if (paytmCarouselData != null) {
                paytmCarouselData.isValid();
            }
            if (paytmCarouselData == null || !paytmCarouselData.isValid()) {
                return null;
            }
            return paytmCarouselData;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final String qLLw0g(long j10) {
        long j11 = 60;
        long j12 = j11 * 1000;
        long j13 = j11 * j12;
        long j14 = ((long) 24) * j13;
        try {
            long j15 = j10 / j14;
            long j16 = j10 % j14;
            long j17 = j16 / j13;
            long j18 = j16 % j13;
            return j15 + " d, " + j17 + " h, " + (j18 / j12) + " m, " + ((j18 % j12) / 1000) + " s";
        } catch (Exception e10) {
            e10.getMessage();
            return SDKConstants.UNKNOWN;
        }
    }

    public final boolean rJCQt16(PushMessage pushMessage) {
        HashMap<String, Object> extras;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Notification notification = pushMessage.getNotification();
        if (notification != null && (extras = notification.getExtras()) != null) {
            Object obj = extras.get("isOngoing");
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    return StringsKt.toBooleanStrict(lowerCase);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    public final NotificationManager rjljd6i(Context context, Uri uri, String str, String channelId, String str2, O5Z56VT6.N1vNRFSd notificationBuilder) {
        int i10;
        String str3;
        String string;
        NotificationChannel notificationChannelEszJ2B0a;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(notificationBuilder, "notificationBuilder");
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT < 26) {
            PushMessage.Companion companion = PushMessage.INSTANCE;
            if (Intrinsics.areEqual(str2, companion.getIMPORTANCE_HIGH())) {
                notificationBuilder.jdF33N(1);
                return notificationManager;
            }
            if (Intrinsics.areEqual(str2, companion.getIMPORTANCE_NORMAL())) {
                notificationBuilder.jdF33N(0);
                return notificationManager;
            }
            if (Intrinsics.areEqual(str2, companion.getIMPORTANCE_MIN())) {
                notificationBuilder.jdF33N(-2);
                return notificationManager;
            }
            if (Intrinsics.areEqual(str2, companion.getIMPORTANCE_LOW())) {
                notificationBuilder.jdF33N(-1);
            }
            return notificationManager;
        }
        PushMessage.Companion companion2 = PushMessage.INSTANCE;
        if (Intrinsics.areEqual(str2, companion2.getIMPORTANCE_HIGH())) {
            str3 = "Important";
            i10 = 4;
        } else {
            i10 = 3;
            if (Intrinsics.areEqual(str2, companion2.getIMPORTANCE_NORMAL())) {
                str3 = "Default";
            } else if (Intrinsics.areEqual(str2, companion2.getIMPORTANCE_LOW())) {
                i10 = 2;
                str3 = "Silent Notification";
            } else if (Intrinsics.areEqual(str2, companion2.getIMPORTANCE_MIN())) {
                str3 = "Silent Invisible Notification";
                i10 = 1;
            } else {
                str3 = "Default";
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(str2, companion2.getIMPORTANCE_HIGH());
        if ((uri != null ? uri.toString() : null) != null) {
            String str4 = str + ": " + str3;
            if (zAreEqual) {
                string2 = context.getString(PGzD6265.default_notification_channel_description_custom_heads_up);
                Intrinsics.checkNotNull(string2);
            } else {
                string2 = context.getString(PGzD6265.default_notification_channel_description_custom);
                Intrinsics.checkNotNull(string2);
            }
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
            AliKj1I.eszJ2B0a();
            notificationChannelEszJ2B0a = W7Cnq5.eszJ2B0a(channelId, str4, i10);
            notificationChannelEszJ2B0a.setDescription(string2);
            notificationChannelEszJ2B0a.setShowBadge(false);
            notificationChannelEszJ2B0a.setSound(uri, audioAttributesBuild);
        } else {
            if (zAreEqual) {
                string = context.getString(PGzD6265.headsup_notification_channel_description);
                Intrinsics.checkNotNull(string);
            } else {
                string = context.getString(PGzD6265.default_notification_channel_description);
                Intrinsics.checkNotNull(string);
            }
            AliKj1I.eszJ2B0a();
            notificationChannelEszJ2B0a = W7Cnq5.eszJ2B0a(channelId, str3, i10);
            notificationChannelEszJ2B0a.setDescription(string);
            notificationChannelEszJ2B0a.setShowBadge(false);
        }
        notificationManager.createNotificationChannel(notificationChannelEszJ2B0a);
        return notificationManager;
    }

    public final boolean rtsRj() {
        boolean z10 = SystemClock.elapsedRealtime() - zDWsfFRp < 1000;
        zDWsfFRp = SystemClock.elapsedRealtime();
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final Uri sMxPLer(String str, Context context) {
        String string;
        Resources resources;
        if (str != null) {
            try {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = str.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    string = StringsKt.trim((CharSequence) lowerCase).toString();
                } else {
                    string = null;
                }
                if (string != null || string.length() == 0 || Intrinsics.areEqual(string, "default")) {
                    return null;
                }
                if (StringsKt.contains$default((CharSequence) string, (CharSequence) ".mp3", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) ".ogg", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) ".wav", false, 2, (Object) null)) {
                    string = string.substring(0, string.length() - 4);
                    Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                }
                Integer numValueOf = (context == null || (resources = context.getResources()) == null) ? null : Integer.valueOf(resources.getIdentifier(string, "raw", context.getPackageName()));
                if (numValueOf == null || numValueOf.intValue() != 0) {
                    if (numValueOf != null) {
                        return Uri.parse("android.resource://" + (context != null ? context.getPackageName() : null) + "/raw/" + string);
                    }
                }
                return null;
            } catch (Exception e10) {
                e10.getMessage();
            }
        } else {
            string = null;
            if (string != null) {
            }
        }
        return null;
    }

    public final PendingIntent uTIfLNK0(Context context, PushMessage pushMessage, android.app.Notification notification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            notification.deleteIntent = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) ActionReceiver.class).setAction("com.paytm.notification.DISMISSED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", pushMessage != null ? pushMessage.getNotificationId() : null).addCategory(UUID.randomUUID().toString()).addFlags(268435456), n84TFkA9());
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
        PendingIntent deleteIntent = notification.deleteIntent;
        Intrinsics.checkNotNullExpressionValue(deleteIntent, "deleteIntent");
        return deleteIntent;
    }

    public final Bitmap uYRSwDm(Context context, String str) throws InterruptedException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return null;
        }
        Bitmap bitmap = null;
        int i10 = 0;
        boolean z10 = true;
        while (z10) {
            try {
                bitmap = (Bitmap) JQAVH.aXYSYCVY(null, new MY3jR(context, str, null), 1, null);
            } catch (Exception unused) {
            }
            if (bitmap != null || i10 >= aXYSYCVY) {
                z10 = false;
            } else {
                i10++;
                Thread.sleep(1000L);
            }
        }
        return bitmap;
    }

    public final String yxejkub(PushMessage pushMessage) {
        HashMap<String, Object> extras;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Notification notification = pushMessage.getNotification();
        String str = null;
        if (notification != null && (extras = notification.getExtras()) != null) {
            Object obj = extras.get("push_group_id");
            str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return "0";
            }
        }
        return str;
    }

    public final String zDWsfFRp(PushMessage pushMessage) {
        HashMap<String, Object> extras;
        String string;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Notification notification = pushMessage.getNotification();
        if (notification == null || (extras = notification.getExtras()) == null) {
            return null;
        }
        Object obj = extras.get("campaignTimer");
        return (obj == null || (string = obj.toString()) == null) ? "" : string;
    }

    public final String zPJpxWz(Object obj) {
        String json = new Gson().toJson(obj);
        Intrinsics.checkNotNullExpressionValue(json, meAnPBps.MOEP);
        return json;
    }
}
