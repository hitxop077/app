package com.paytm.notification.ui;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.H8UuVVi;
import com.paytm.notification.IMpOqqn;
import com.paytm.notification.LksRT6;
import com.paytm.notification.PGzD6265;
import com.paytm.notification.models.Buttons;
import com.paytm.notification.models.Content;
import com.paytm.notification.models.Interactive;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PaytmCarouselData;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.receivers.ActionReceiver;
import com.paytm.notification.service.TimerService;
import com.paytm.paicommon.JmXmcSi;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JQAVH;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p282j6.Bv3FS;
import t3jmd7k.AliKj1I;
import ypmo8tp.Jg4Z0Io9;
import ypmo8tp.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements com.paytm.notification.ui.MY3jR {
    public static Z5.LNd998w ivfTYNl;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static String zDWsfFRp = "";
    public final int eszJ2B0a = 2;
    public final int aXYSYCVY = 40;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$url, continuation);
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Z5.LNd998w aXYSYCVY() {
            return LNd998w.ivfTYNl;
        }

        public final String eszJ2B0a() {
            return LNd998w.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public static final void zPJpxWz(PushMessage pushMessage) {
        Integer notificationId = pushMessage.getNotificationId();
        if (notificationId != null) {
            GU39Hcg.aXYSYCVY.uYRSwDm().eszJ2B0a().eImdmIyv(notificationId.intValue());
        }
    }

    public final boolean dUI84(String str) {
        GU39Hcg.MY3jR mY3jR = GU39Hcg.aXYSYCVY;
        if (mY3jR.uYRSwDm().ivfTYNl().rjljd6i(str)) {
            return mY3jR.uYRSwDm().ivfTYNl().c1pvtY();
        }
        return true;
    }

    @Override // com.paytm.notification.ui.MY3jR
    public synchronized N1vNRFSd eszJ2B0a(Context context, PushMessage pushMessage, int i10, Z5.LNd998w pushConfigRepo) {
        Uri uriSMxPLer;
        String display_importance;
        Content content;
        Content content2;
        PaytmNotificationConfig config;
        Integer notificationAccentColor;
        Integer notificationAccentColor2;
        PaytmCarouselData paytmCarouselDataQ1ORKN;
        N1vNRFSd n1vNRFSd;
        Content content3;
        Content content4;
        Content content5;
        Content content6;
        PaytmNotificationConfig config2;
        Integer notificationAccentColorFromResource;
        Integer notificationAccentColorFromResource2;
        Content content7;
        Content content8;
        Content content9;
        String body;
        Content content10;
        Content content11;
        Content content12;
        Content content13;
        Content content14;
        Content content15;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
            Intrinsics.checkNotNullParameter(pushConfigRepo, "pushConfigRepo");
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            n1vNRFSd2.wtGiK9b(false);
            ivfTYNl = pushConfigRepo;
            Notification notification = pushMessage.getNotification();
            String sound = (notification == null || (content15 = notification.getContent()) == null) ? null : content15.getSound();
            if (dUI84(sound)) {
                uriSMxPLer = com.paytm.notification.utils.LNd998w.eszJ2B0a.sMxPLer(sound, context);
                if (sound != null && sound.length() != 0) {
                    String lowerCase = sound.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (!Intrinsics.areEqual(StringsKt.trim((CharSequence) lowerCase).toString(), "default")) {
                        n1vNRFSd2.jAM6dcNA(true);
                        n1vNRFSd2.oyaOvpOs(uriSMxPLer != null);
                    }
                }
            } else {
                n1vNRFSd2.rtsRj(true);
                uriSMxPLer = null;
            }
            boolean z10 = (uriSMxPLer != null ? uriSMxPLer.toString() : null) != null;
            com.paytm.notification.models.Context context2 = pushMessage.getContext();
            String display_importance2 = context2 != null ? context2.getDisplay_importance() : null;
            if (display_importance2 == null || display_importance2.length() == 0) {
                display_importance = "Default";
            } else {
                com.paytm.notification.models.Context context3 = pushMessage.getContext();
                if (Intrinsics.areEqual(context3 != null ? context3.getDisplay_importance() : null, PushMessage.INSTANCE.getIMPORTANCE_NORMAL())) {
                    display_importance = "Default";
                } else {
                    com.paytm.notification.models.Context context4 = pushMessage.getContext();
                    if (context4 == null || (display_importance = context4.getDisplay_importance()) == null) {
                        display_importance = "Default";
                    }
                }
            }
            zDWsfFRp = display_importance;
            if (z10) {
                zDWsfFRp = uriSMxPLer + "_" + display_importance;
            }
            Notification notification2 = pushMessage.getNotification();
            O5Z56VT6.N1vNRFSd n1vNRFSdYxejkub = new O5Z56VT6.N1vNRFSd(context, zDWsfFRp).yxejkub(yxejkub((notification2 == null || (content14 = notification2.getContent()) == null) ? null : content14.getTitle()));
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdYxejkub, "setContentTitle(...)");
            String str = zDWsfFRp;
            com.paytm.notification.models.Context context5 = pushMessage.getContext();
            NotificationManager notificationManagerOZ7qYn = oZ7qYn(context, uriSMxPLer, sound, str, context5 != null ? context5.getDisplay_importance() : null, n1vNRFSdYxejkub);
            String strUYRSwDm = uYRSwDm(context, zDWsfFRp);
            if (strUYRSwDm != null) {
                n1vNRFSd2.sMxPLer(true);
                n1vNRFSd2.c1pvtY(strUYRSwDm);
                return n1vNRFSd2;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (uriSMxPLer == null) {
                    uriSMxPLer = RingtoneManager.getDefaultUri(2);
                }
                n1vNRFSdYxejkub.egsKh(uriSMxPLer);
            }
            Notification notification3 = pushMessage.getNotification();
            Spanned spannedYxejkub = yxejkub((notification3 == null || (content13 = notification3.getContent()) == null) ? null : content13.getBody());
            Notification notification4 = pushMessage.getNotification();
            n1vNRFSdYxejkub.uYRSwDm(qLLw0g((notification4 == null || (content12 = notification4.getContent()) == null) ? null : content12.getBody()));
            Notification notification5 = pushMessage.getNotification();
            if (((notification5 == null || (content11 = notification5.getContent()) == null) ? null : content11.getSubText()) != null) {
                Notification notification6 = pushMessage.getNotification();
                n1vNRFSdYxejkub.d3penA(yxejkub((notification6 == null || (content10 = notification6.getContent()) == null) ? null : content10.getSubText()));
            }
            if (pushMessage.getNotificationIcon() != -1) {
                n1vNRFSdYxejkub.z3luKc(pushMessage.getNotificationIcon());
            } else {
                n1vNRFSdYxejkub.z3luKc(LksRT6.logo);
            }
            Notification notification7 = pushMessage.getNotification();
            if (((notification7 == null || (content9 = notification7.getContent()) == null || (body = content9.getBody()) == null) ? 0 : body.length()) > this.aXYSYCVY || StringsKt.contains$default((CharSequence) spannedYxejkub, (CharSequence) "\n", false, 2, (Object) null)) {
                n1vNRFSdYxejkub.ceTXybVl(new O5Z56VT6.RFQ3AA8().oZ7qYn(spannedYxejkub));
            }
            Notification notification8 = pushMessage.getNotification();
            Bitmap bitmapQ1ORKN = q1ORKN(context, (notification8 == null || (content8 = notification8.getContent()) == null) ? null : content8.getImageSource());
            Notification notification9 = pushMessage.getNotification();
            Bitmap bitmapQ1ORKN2 = q1ORKN(context, (notification9 == null || (content7 = notification9.getContent()) == null) ? null : content7.getLargeIcon());
            if (bitmapQ1ORKN != null || bitmapQ1ORKN2 != null) {
                if (bitmapQ1ORKN != null) {
                    Notification notification10 = pushMessage.getNotification();
                    String summary = (notification10 == null || (content2 = notification10.getContent()) == null) ? null : content2.getSummary();
                    if (summary != null && summary.length() != 0) {
                        Notification notification11 = pushMessage.getNotification();
                        spannedYxejkub = yxejkub((notification11 == null || (content = notification11.getContent()) == null) ? null : content.getSummary());
                    }
                    n1vNRFSdYxejkub.ceTXybVl(new O5Z56VT6.AAnYcst().zPJpxWz(bitmapQ1ORKN).rjljd6i(null).qLLw0g(spannedYxejkub));
                }
                n1vNRFSdYxejkub.c1pvtY(bitmapQ1ORKN2 == null ? bitmapQ1ORKN : bitmapQ1ORKN2);
            }
            PaytmNotificationConfig config3 = pushConfigRepo.getConfig();
            if ((config3 != null ? config3.getNotificationAccentColorFromResource() : null) == null || !((config2 = pushConfigRepo.getConfig()) == null || (notificationAccentColorFromResource2 = config2.getNotificationAccentColorFromResource()) == null || notificationAccentColorFromResource2.intValue() != 0)) {
                PaytmNotificationConfig config4 = pushConfigRepo.getConfig();
                if ((config4 != null ? config4.getNotificationAccentColor() : null) == null || !((config = pushConfigRepo.getConfig()) == null || (notificationAccentColor2 = config.getNotificationAccentColor()) == null || notificationAccentColor2.intValue() != 0)) {
                    n1vNRFSdYxejkub.zPJpxWz(fc6oya3h.RFQ3AA8.eLbhX59K(context, H8UuVVi.pai_pushsdk_notification_color));
                } else {
                    PaytmNotificationConfig config5 = pushConfigRepo.getConfig();
                    if (config5 != null && (notificationAccentColor = config5.getNotificationAccentColor()) != null) {
                        n1vNRFSdYxejkub.zPJpxWz(notificationAccentColor.intValue());
                    }
                }
            } else {
                PaytmNotificationConfig config6 = pushConfigRepo.getConfig();
                if (config6 != null && (notificationAccentColorFromResource = config6.getNotificationAccentColorFromResource()) != null) {
                    n1vNRFSdYxejkub.zPJpxWz(fc6oya3h.RFQ3AA8.eLbhX59K(context, notificationAccentColorFromResource.intValue()));
                }
            }
            com.paytm.notification.utils.LNd998w lNd998w = com.paytm.notification.utils.LNd998w.eszJ2B0a;
            if (lNd998w.mTWLV(pushMessage)) {
                n1vNRFSdYxejkub.dUI84(true);
            }
            boolean z11 = Intrinsics.areEqual(pushConfigRepo.getConfig().getIsStickyPushEnable(), "true") && Intrinsics.areEqual(pushConfigRepo.getConfig().getIsStickyTimerPush(), "true");
            if (lNd998w.rJCQt16(pushMessage) && z11) {
                n1vNRFSdYxejkub.nyeBEo(true);
                n1vNRFSd2.gA0EO(true);
                android.app.Notification notificationELbhX59K = n1vNRFSdYxejkub.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(notificationELbhX59K, "build(...)");
                n1vNRFSdYxejkub.eszJ2B0a(0, "Dismiss", lNd998w.uTIfLNK0(context, pushMessage, notificationELbhX59K));
            }
            ivfTYNl(context, n1vNRFSdYxejkub, pushMessage);
            android.app.Notification notificationELbhX59K2 = n1vNRFSdYxejkub.eLbhX59K();
            Intrinsics.checkNotNullExpressionValue(notificationELbhX59K2, "build(...)");
            osx7Pl0E(context, notificationELbhX59K2, pushMessage);
            n1vNRFSd2.eImdmIyv(true);
            Notification notification12 = pushMessage.getNotification();
            n1vNRFSd2.bsO5Vo(((notification12 == null || (content6 = notification12.getContent()) == null) ? null : content6.getImageSource()) != null);
            Notification notification13 = pushMessage.getNotification();
            n1vNRFSd2.n84TFkA9((((notification13 == null || (content5 = notification13.getContent()) == null) ? null : content5.getImageSource()) == null || bitmapQ1ORKN == null) ? false : true);
            Notification notification14 = pushMessage.getNotification();
            n1vNRFSd2.eTQUrp(((notification14 == null || (content4 = notification14.getContent()) == null) ? null : content4.getLargeIcon()) != null);
            Notification notification15 = pushMessage.getNotification();
            n1vNRFSd2.mK94T((((notification15 == null || (content3 = notification15.getContent()) == null) ? null : content3.getLargeIcon()) == null || bitmapQ1ORKN2 == null) ? false : true);
            if (lNd998w.rJCQt16(pushMessage) && z11 && lNd998w.jAM6dcNA()) {
                n1vNRFSd2.wtGiK9b(true);
                return n1vNRFSd2;
            }
            TimerService.Companion mY3jR = TimerService.INSTANCE;
            boolean zIvfTYNl = mY3jR.ivfTYNl();
            String strIvfTYNl = lNd998w.ivfTYNl(pushMessage);
            if ((strIvfTYNl == null || StringsKt.isBlank(strIvfTYNl)) && (paytmCarouselDataQ1ORKN = lNd998w.q1ORKN(pushMessage)) != null && paytmCarouselDataQ1ORKN.isValid()) {
                n1vNRFSd2.nyeBEo(true);
                n1vNRFSd2.ceTXybVl("true");
                com.paytm.notification.carousel.RFQ3AA8.eszJ2B0a.eLbhX59K(context, pushMessage, false, false);
                return n1vNRFSd2;
            }
            String strIvfTYNl2 = lNd998w.ivfTYNl(pushMessage);
            if (strIvfTYNl2 == null || StringsKt.isBlank(strIvfTYNl2) || zIvfTYNl || !z11) {
                n1vNRFSd = n1vNRFSd2;
                if (zIvfTYNl) {
                    n1vNRFSd.egsKh(true);
                }
                notificationManagerOZ7qYn.notify(i10, notificationELbhX59K2);
            } else {
                String strZDWsfFRp = lNd998w.zDWsfFRp(pushMessage);
                long j10 = strZDWsfFRp != null ? Long.parseLong(strZDWsfFRp) : 0L;
                String strOsx7Pl0E = lNd998w.osx7Pl0E(pushMessage);
                long jDUI84 = lNd998w.dUI84(j10, strOsx7Pl0E != null ? Long.parseLong(strOsx7Pl0E) : 0L);
                if (jDUI84 <= 0) {
                    n1vNRFSd = n1vNRFSd2;
                    n1vNRFSd.ceTXybVl(SDKConstants.FALSE);
                } else {
                    if (lNd998w.rtsRj()) {
                        n1vNRFSd2.wtGiK9b(true);
                        return n1vNRFSd2;
                    }
                    n1vNRFSd = n1vNRFSd2;
                    rjljd6i(context, pushMessage, jDUI84, n1vNRFSd);
                    if (mY3jR.ivfTYNl()) {
                        n1vNRFSd.ceTXybVl("true");
                    } else {
                        n1vNRFSd.egsKh(true);
                        n1vNRFSd.z3luKc(true);
                        n1vNRFSd.jdF33N(false);
                        n1vNRFSd.fk0tr(false);
                        notificationManagerOZ7qYn.notify(i10, notificationELbhX59K2);
                    }
                }
            }
            return n1vNRFSd;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void ivfTYNl(Context context, O5Z56VT6.N1vNRFSd n1vNRFSd, PushMessage pushMessage) {
        Interactive interactive;
        List<Buttons> buttons;
        Interactive interactive2;
        Interactive interactive3;
        Notification notification = pushMessage.getNotification();
        if (notification == null || (interactive = notification.getInteractive()) == null || (buttons = interactive.getButtons()) == null) {
            return;
        }
        for (Buttons buttons2 : buttons) {
            String group_id = null;
            if (buttons2.getExtraInfo() != null) {
                Intent intentPutExtra = new Intent(context, (Class<?>) ActionReceiver.class).setAction("com.paytm.notification.ACTION_BUTTON_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(buttons2)).putExtra("NOTIFICATION_ID", pushMessage.getNotificationId());
                Notification notification2 = pushMessage.getNotification();
                if (notification2 != null && (interactive2 = notification2.getInteractive()) != null) {
                    group_id = interactive2.getGroup_id();
                }
                Intent action = intentPutExtra.putExtra("EXTRA_NOTIFICATION_ACTION_BUTTON_GROUP_ID", group_id).putExtra("SHOULD_CANCEL_ON_CLICK", com.paytm.notification.utils.LNd998w.eszJ2B0a.mTWLV(pushMessage)).addCategory(UUID.randomUUID().toString()).addFlags(268435456).setAction("com.paytm.notification.ACTION_BUTTON_INTERNAL");
                Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
                n1vNRFSd.eszJ2B0a(0, buttons2.getDisplay(), PendingIntent.getBroadcast(context, 0, action, p618u7.MY3jR.aXYSYCVY(context)));
            } else {
                Intent intentPutExtra2 = new Intent(context, (Class<?>) NotificationTrampolineActivity.class).putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(buttons2)).putExtra("NOTIFICATION_ID", pushMessage.getNotificationId());
                Notification notification3 = pushMessage.getNotification();
                if (notification3 != null && (interactive3 = notification3.getInteractive()) != null) {
                    group_id = interactive3.getGroup_id();
                }
                Intent action2 = intentPutExtra2.putExtra("EXTRA_NOTIFICATION_ACTION_BUTTON_GROUP_ID", group_id).addCategory(UUID.randomUUID().toString()).addFlags(268435456).setAction("com.paytm.notification.ACTION_BUTTON_INTERNAL");
                Intrinsics.checkNotNullExpressionValue(action2, "setAction(...)");
                n1vNRFSd.eszJ2B0a(0, buttons2.getDisplay(), PendingIntent.getActivity(context, 0, action2, p618u7.MY3jR.aXYSYCVY(context)));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    public final NotificationManager oZ7qYn(Context context, Uri uri, String str, String str2, String str3, O5Z56VT6.N1vNRFSd n1vNRFSd) {
        int i10;
        String str4;
        String string;
        NotificationChannel notificationChannelEszJ2B0a;
        String string2;
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT < 26) {
            PushMessage.Companion companion = PushMessage.INSTANCE;
            if (Intrinsics.areEqual(str3, companion.getIMPORTANCE_HIGH())) {
                n1vNRFSd.jdF33N(1);
                return notificationManager;
            }
            if (Intrinsics.areEqual(str3, companion.getIMPORTANCE_NORMAL())) {
                n1vNRFSd.jdF33N(0);
                return notificationManager;
            }
            if (Intrinsics.areEqual(str3, companion.getIMPORTANCE_MIN())) {
                n1vNRFSd.jdF33N(-2);
                return notificationManager;
            }
            if (Intrinsics.areEqual(str3, companion.getIMPORTANCE_LOW())) {
                n1vNRFSd.jdF33N(-1);
            }
            return notificationManager;
        }
        PushMessage.Companion companion2 = PushMessage.INSTANCE;
        if (Intrinsics.areEqual(str3, companion2.getIMPORTANCE_HIGH())) {
            str4 = "Important";
            i10 = 4;
        } else {
            i10 = 3;
            if (Intrinsics.areEqual(str3, companion2.getIMPORTANCE_NORMAL())) {
                str4 = "Default";
            } else if (Intrinsics.areEqual(str3, companion2.getIMPORTANCE_LOW())) {
                i10 = 2;
                str4 = "Silent Notification";
            } else if (Intrinsics.areEqual(str3, companion2.getIMPORTANCE_MIN())) {
                str4 = "Silent Invisible Notification";
                i10 = 1;
            } else {
                str4 = "Default";
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(str3, companion2.getIMPORTANCE_HIGH());
        if ((uri != null ? uri.toString() : null) != null) {
            String str5 = str + ": " + str4;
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
            notificationChannelEszJ2B0a = y2bg43qq.W7Cnq5.eszJ2B0a(str2, str5, i10);
            notificationChannelEszJ2B0a.setDescription(string2);
            notificationChannelEszJ2B0a.setSound(uri, audioAttributesBuild);
            notificationChannelEszJ2B0a.setShowBadge(false);
        } else {
            if (zAreEqual) {
                string = context.getString(PGzD6265.headsup_notification_channel_description);
                Intrinsics.checkNotNull(string);
            } else {
                string = context.getString(PGzD6265.default_notification_channel_description);
                Intrinsics.checkNotNull(string);
            }
            AliKj1I.eszJ2B0a();
            notificationChannelEszJ2B0a = y2bg43qq.W7Cnq5.eszJ2B0a(str2, str4, i10);
            notificationChannelEszJ2B0a.setDescription(string);
            notificationChannelEszJ2B0a.setShowBadge(false);
        }
        notificationManager.createNotificationChannel(notificationChannelEszJ2B0a);
        return notificationManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class, java.lang.Class<com.paytm.notification.receivers.ActionReceiver>] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.app.PendingIntent] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.paytm.notification.models.PushMessage, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.paytm.notification.models.PushMessage, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.content.Intent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.gson.Gson] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x00a5 -> B:17:0x00b0). Please report as a decompilation issue!!! */
    public final void osx7Pl0E(Context context, android.app.Notification notification, PushMessage pushMessage) {
        ?? r13;
        ?? r11;
        ?? r10;
        ?? AXYSYCVY = ActionReceiver.class;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Intent intentAddFlags = new Intent((Context) context, (Class<?>) NotificationTrampolineActivity.class).setAction("com.paytm.notification.OPENED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson((Object) pushMessage)).putExtra("NOTIFICATION_ID", pushMessage.getNotificationId()).putExtra("SHOULD_CANCEL_ON_CLICK", com.paytm.notification.utils.LNd998w.eszJ2B0a.mTWLV(pushMessage)).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
                Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                notification.contentIntent = PendingIntent.getActivity(context, 0, intentAddFlags, p618u7.MY3jR.aXYSYCVY(context));
                r10 = AXYSYCVY;
                r11 = context;
                r13 = pushMessage;
            } else {
                Intent intentAddFlags2 = new Intent((Context) context, (Class<?>) AXYSYCVY).setAction("com.paytm.notification.OPENED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson((Object) pushMessage)).putExtra("NOTIFICATION_ID", pushMessage.getNotificationId()).putExtra("SHOULD_CANCEL_ON_CLICK", com.paytm.notification.utils.LNd998w.eszJ2B0a.mTWLV(pushMessage)).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
                Intrinsics.checkNotNullExpressionValue(intentAddFlags2, "addFlags(...)");
                notification.contentIntent = PendingIntent.getBroadcast(context, 0, intentAddFlags2, p618u7.MY3jR.aXYSYCVY(context));
                r10 = AXYSYCVY;
                r11 = context;
                r13 = pushMessage;
            }
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            r10 = AXYSYCVY;
            r11 = context;
            r13 = pushMessage;
        }
        try {
            pushMessage = new Intent((Context) r11, (Class<?>) r10).setAction("com.paytm.notification.DISMISSED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(r13)).putExtra("NOTIFICATION_ID", r13.getNotificationId()).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(pushMessage, "addFlags(...)");
            AXYSYCVY = p618u7.MY3jR.aXYSYCVY(r11);
            context = PendingIntent.getBroadcast(r11, 0, pushMessage, AXYSYCVY);
            notification.deleteIntent = context;
        } catch (Exception e11) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e11);
        }
    }

    public final Bitmap q1ORKN(Context context, String str) throws InterruptedException {
        if (str == null) {
            return null;
        }
        Bitmap bitmap = null;
        int i10 = 0;
        boolean z10 = true;
        while (z10) {
            try {
                bitmap = (Bitmap) JQAVH.aXYSYCVY(null, new AAnYcst(context, str, null), 1, null);
            } catch (Exception unused) {
            }
            if (bitmap != null || i10 >= this.eszJ2B0a) {
                z10 = false;
            } else {
                i10++;
                Thread.sleep(1000L);
            }
        }
        return bitmap;
    }

    public final Spanned qLLw0g(String str) {
        String strReplace$default;
        String strSubstringBefore$default = null;
        if (str != null && (strReplace$default = StringsKt.replace$default(str, "\n", "<br>", false, 4, (Object) null)) != null) {
            strSubstringBefore$default = StringsKt.substringBefore$default(strReplace$default, "<br>", (String) null, 2, (Object) null);
        }
        if (strSubstringBefore$default == null) {
            strSubstringBefore$default = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(strSubstringBefore$default, 0);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    public final void rjljd6i(Context context, final PushMessage pushMessage, long j10, N1vNRFSd n1vNRFSd) throws InterruptedException {
        Content content;
        Content content2;
        if (j10 <= 0) {
            JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.notification.ui.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.zPJpxWz(pushMessage);
                }
            });
            return;
        }
        com.paytm.notification.utils.LNd998w lNd998w = com.paytm.notification.utils.LNd998w.eszJ2B0a;
        boolean zAreEqual = Intrinsics.areEqual(lNd998w.ivfTYNl(pushMessage), "progressbar");
        Notification notification = pushMessage.getNotification();
        String largeIcon = null;
        Bitmap bitmapUYRSwDm = lNd998w.uYRSwDm(context, (notification == null || (content2 = notification.getContent()) == null) ? null : content2.getImageSource());
        Notification notification2 = pushMessage.getNotification();
        if (notification2 != null && (content = notification2.getContent()) != null) {
            largeIcon = content.getLargeIcon();
        }
        boolean z10 = (bitmapUYRSwDm == null && lNd998w.uYRSwDm(context, largeIcon) == null) ? false : true;
        Intent intent = new Intent(context, (Class<?>) TimerService.class);
        intent.putExtra("timer_duration", j10);
        if (z10 && zAreEqual) {
            n1vNRFSd.jdF33N(true);
            TimerService.Companion mY3jR = TimerService.INSTANCE;
            Intent action = intent.setAction("ACTION_PROGRESS_IMAGE");
            Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
            mY3jR.uTIfLNK0(context, pushMessage, action, IMpOqqn.timer_push_expand_layout, IMpOqqn.timer_push_layout);
            return;
        }
        if (zAreEqual && !z10) {
            n1vNRFSd.jdF33N(true);
            TimerService.Companion mY3jR2 = TimerService.INSTANCE;
            Intent action2 = intent.setAction("ACTION_PROGRESS");
            Intrinsics.checkNotNullExpressionValue(action2, "setAction(...)");
            mY3jR2.uTIfLNK0(context, pushMessage, action2, IMpOqqn.timer_push_expand_layout, IMpOqqn.timer_push_layout);
            return;
        }
        if (!z10 || zAreEqual) {
            n1vNRFSd.fk0tr(true);
            TimerService.Companion mY3jR3 = TimerService.INSTANCE;
            Intent action3 = intent.setAction("ACTION_TIMER");
            Intrinsics.checkNotNullExpressionValue(action3, "setAction(...)");
            mY3jR3.uTIfLNK0(context, pushMessage, action3, IMpOqqn.timer_push_expand_layout, IMpOqqn.timer_push_layout);
            return;
        }
        n1vNRFSd.fk0tr(true);
        TimerService.Companion mY3jR4 = TimerService.INSTANCE;
        Intent action4 = intent.setAction("ACTION_IMAGE");
        Intrinsics.checkNotNullExpressionValue(action4, "setAction(...)");
        mY3jR4.uTIfLNK0(context, pushMessage, action4, IMpOqqn.timer_push_expand_layout, IMpOqqn.timer_push_layout);
    }

    public final boolean uTIfLNK0(Context context, String str) {
        try {
            NotificationChannel notificationChannel = ((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationChannel(str);
            return notificationChannel != null && notificationChannel.getImportance() == 0;
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return false;
        }
    }

    public final String uYRSwDm(Context context, String str) {
        String str2 = null;
        try {
            str2 = Jg4Z0Io9.osx7Pl0E(context).eszJ2B0a() ? null : "notifications from the calling package are blocked";
            return (Build.VERSION.SDK_INT < 26 || !uTIfLNK0(context, str)) ? str2 : "isChannelBlocked(context, channelId) == true";
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return str2;
        }
    }

    public final Spanned yxejkub(String str) {
        String strReplace$default = str != null ? StringsKt.replace$default(str, "\n", "<br>", false, 4, (Object) null) : null;
        if (strReplace$default == null) {
            strReplace$default = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(strReplace$default, 0);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }
}
