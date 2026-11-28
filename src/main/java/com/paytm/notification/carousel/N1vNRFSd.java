package com.paytm.notification.carousel;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.notification.IMpOqqn;
import com.paytm.notification.LksRT6;
import com.paytm.notification.RkdvoZ;
import com.paytm.notification.models.Buttons;
import com.paytm.notification.models.Content;
import com.paytm.notification.models.Interactive;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PaytmCarouselData;
import com.paytm.notification.models.PaytmCarouselImage;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.receivers.ActionReceiver;
import com.paytm.notification.ui.NotificationTrampolineActivity;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p282j6.Bv3FS;
import ypmo8tp.Jg4Z0Io9;
import ypmo8tp.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final void aXYSYCVY(RemoteViews remoteViews, int i10, int i11) {
        Integer[] numArr = {Integer.valueOf(RkdvoZ.dot_0), Integer.valueOf(RkdvoZ.dot_1), Integer.valueOf(RkdvoZ.dot_2), Integer.valueOf(RkdvoZ.dot_3), Integer.valueOf(RkdvoZ.dot_4)};
        int i12 = 0;
        while (i12 < 5) {
            if (i12 < i11) {
                remoteViews.setViewVisibility(numArr[i12].intValue(), 0);
                remoteViews.setImageViewResource(numArr[i12].intValue(), i12 == i10 ? LksRT6.carousel_dot_active : LksRT6.carousel_dot_inactive);
            } else {
                remoteViews.setViewVisibility(numArr[i12].intValue(), 8);
            }
            i12++;
        }
    }

    public final void dUI84(Context context, PushMessage pushMessage, int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13) {
        String title;
        String body;
        int i13;
        int i14;
        int i15;
        PushMessage pushMessage2;
        String title2;
        int i16;
        String body2;
        String imageUrl;
        com.paytm.notification.models.Context context2;
        Notification notification;
        Content content;
        Notification notification2;
        Content content2;
        Notification notification3;
        Content content3;
        String title3;
        Notification notification4;
        Content content4;
        Notification notification5;
        Content content5;
        Notification notification6;
        Content content6;
        Notification notification7;
        Content content7;
        Notification notification8;
        Content content8;
        Context context3 = context;
        int i17 = i12;
        Intrinsics.checkNotNullParameter(context3, "context");
        try {
            File fileAXYSYCVY = PaytmCarouselPrefetchWorker.INSTANCE.aXYSYCVY(context3, i10, i11);
            if (!fileAXYSYCVY.exists()) {
                fileAXYSYCVY.getAbsolutePath();
                rjljd6i(context, pushMessage, i10);
                return;
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileAXYSYCVY.getAbsolutePath());
            if (bitmapDecodeFile == null) {
                fileAXYSYCVY.getAbsolutePath();
                rjljd6i(context, pushMessage, i10);
                return;
            }
            long length = fileAXYSYCVY.length() / ((long) RedirectTrail.MAX_SERIALIZED_LEN);
            com.paytm.notification.ui.LNd998w.MY3jR mY3jR = com.paytm.notification.ui.LNd998w.eLbhX59K;
            String strEszJ2B0a = mY3jR.eszJ2B0a();
            String str = (i11 + 1) + " / " + i17;
            int notificationIcon = ((pushMessage != null ? Integer.valueOf(pushMessage.getNotificationIcon()) : null) == null || pushMessage.getNotificationIcon() == -1) ? LksRT6.logo : pushMessage.getNotificationIcon();
            RemoteViews remoteViews = new RemoteViews(context3.getPackageName(), IMpOqqn.timer_push_expand_layout);
            int i18 = RkdvoZ.tv_title;
            com.paytm.notification.utils.LNd998w lNd998w = com.paytm.notification.utils.LNd998w.eszJ2B0a;
            String str2 = "Carousel";
            if (pushMessage == null || (notification8 = pushMessage.getNotification()) == null || (content8 = notification8.getContent()) == null || (title = content8.getTitle()) == null) {
                title = "Carousel";
            }
            remoteViews.setTextViewText(i18, lNd998w.c1pvtY(title));
            int i19 = RkdvoZ.sub_title;
            if (pushMessage == null || (notification7 = pushMessage.getNotification()) == null || (content7 = notification7.getContent()) == null || (body = content7.getBody()) == null) {
                body = "";
            }
            remoteViews.setTextViewText(i19, lNd998w.c1pvtY(body));
            remoteViews.setImageViewBitmap(RkdvoZ.push_image, bitmapDecodeFile);
            remoteViews.setViewVisibility(RkdvoZ.carousel_image_container, 0);
            remoteViews.setViewVisibility(RkdvoZ.tv_timer_text, 8);
            int i20 = RkdvoZ.push_progress_bar;
            remoteViews.setViewVisibility(i20, 8);
            remoteViews.setViewVisibility(RkdvoZ.carousel_dots_container, 0);
            aXYSYCVY(remoteViews, i11, i17);
            if (i17 <= 1 || z10) {
                i13 = i20;
                i19 = i19;
                i14 = i10;
                i15 = i11;
                mY3jR = mY3jR;
                pushMessage2 = pushMessage;
                remoteViews.setViewVisibility(RkdvoZ.carousel_prev_btn, 8);
                remoteViews.setViewVisibility(RkdvoZ.carousel_next_btn, 8);
            } else {
                boolean z14 = i11 == 0;
                boolean z15 = i11 == i17 + (-1);
                if (z14) {
                    remoteViews.setViewVisibility(RkdvoZ.carousel_prev_btn, 8);
                    i13 = i20;
                } else {
                    int i21 = RkdvoZ.carousel_prev_btn;
                    remoteViews.setViewVisibility(i21, 0);
                    i13 = i20;
                    remoteViews.setOnClickPendingIntent(i21, osx7Pl0E(context3, pushMessage, i10, i11, i17, true));
                }
                if (z15) {
                    remoteViews.setViewVisibility(RkdvoZ.carousel_next_btn, 8);
                    context3 = context;
                    pushMessage2 = pushMessage;
                    i14 = i10;
                    i15 = i11;
                    i17 = i12;
                } else {
                    int i22 = RkdvoZ.carousel_next_btn;
                    remoteViews.setViewVisibility(i22, 0);
                    context3 = context;
                    i17 = i12;
                    pushMessage2 = pushMessage;
                    i14 = i10;
                    i15 = i11;
                    remoteViews.setOnClickPendingIntent(i22, osx7Pl0E(context3, pushMessage, i10, i11, i17, false));
                }
            }
            RemoteViews remoteViews2 = new RemoteViews(context3.getPackageName(), IMpOqqn.timer_push_layout);
            if (pushMessage2 == null || (notification6 = pushMessage2.getNotification()) == null || (content6 = notification6.getContent()) == null || (title2 = content6.getTitle()) == null) {
                title2 = "Carousel";
            }
            remoteViews2.setTextViewText(i18, lNd998w.c1pvtY(title2));
            String body3 = (pushMessage2 == null || (notification5 = pushMessage2.getNotification()) == null || (content5 = notification5.getContent()) == null) ? null : content5.getBody();
            if (body3 == null || body3.length() == 0) {
                remoteViews2.setViewVisibility(i19, 8);
            } else {
                remoteViews2.setTextViewText(i19, lNd998w.c1pvtY(body3));
                remoteViews2.setViewVisibility(i19, 0);
            }
            if (i17 > 1) {
                int i23 = RkdvoZ.carousel_position_collapsed;
                remoteViews2.setViewVisibility(i23, 0);
                remoteViews2.setTextViewText(i23, str);
            } else {
                remoteViews2.setViewVisibility(RkdvoZ.carousel_position_collapsed, 8);
            }
            if (z11) {
                remoteViews2.setViewVisibility(RkdvoZ.timer_clock_container, 0);
                i16 = 8;
            } else {
                i16 = 8;
                remoteViews2.setViewVisibility(RkdvoZ.timer_clock_container, 8);
            }
            remoteViews2.setViewVisibility(i13, i16);
            String sound = (!z13 || pushMessage2 == null || (notification4 = pushMessage2.getNotification()) == null || (content4 = notification4.getContent()) == null) ? null : content4.getSound();
            Uri uriSMxPLer = z13 ? lNd998w.sMxPLer(sound, context3) : null;
            O5Z56VT6.N1vNRFSd n1vNRFSdCeTXybVl = new O5Z56VT6.N1vNRFSd(context3, strEszJ2B0a).z3luKc(notificationIcon).bsO5Vo("Sticky").ceTXybVl(new O5Z56VT6.XbU7b());
            if (pushMessage2 != null && (notification3 = pushMessage2.getNotification()) != null && (content3 = notification3.getContent()) != null && (title3 = content3.getTitle()) != null) {
                str2 = title3;
            }
            O5Z56VT6.N1vNRFSd n1vNRFSdYxejkub = n1vNRFSdCeTXybVl.yxejkub(str2);
            if (pushMessage2 == null || (notification2 = pushMessage2.getNotification()) == null || (content2 = notification2.getContent()) == null || (body2 = content2.getBody()) == null) {
                body2 = "";
            }
            O5Z56VT6.N1vNRFSd n1vNRFSdDUI84 = n1vNRFSdYxejkub.uYRSwDm(body2).rJCQt16(remoteViews2).mTWLV(remoteViews).f4bPf((pushMessage2 == null || (notification = pushMessage2.getNotification()) == null || (content = notification.getContent()) == null) ? null : content.getTitle()).jdF33N(1).dUI84(true);
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdDUI84, "setAutoCancel(...)");
            if (z13) {
                n1vNRFSdDUI84.wtGiK9b(false);
                if (Build.VERSION.SDK_INT < 26) {
                    n1vNRFSdDUI84.egsKh(uriSMxPLer == null ? RingtoneManager.getDefaultUri(2) : uriSMxPLer);
                }
                n1vNRFSdDUI84.egsKh(uriSMxPLer);
            } else {
                n1vNRFSdDUI84.wtGiK9b(true);
                n1vNRFSdDUI84.fk0tr(true);
            }
            if (pushMessage2 != null) {
                N1vNRFSd n1vNRFSd = eszJ2B0a;
                PendingIntent pendingIntentELbhX59K = n1vNRFSd.eLbhX59K(context3, pushMessage2, i14, i15);
                PendingIntent pendingIntentZDWsfFRp = n1vNRFSd.zDWsfFRp(context3, pushMessage2, i14);
                if (pendingIntentELbhX59K != null) {
                    n1vNRFSdDUI84.uTIfLNK0(pendingIntentELbhX59K);
                }
                if (pendingIntentZDWsfFRp != null) {
                    n1vNRFSdDUI84.oyaOvpOs(pendingIntentZDWsfFRp);
                }
            }
            if (pushMessage2 != null) {
                if (lNd998w.rJCQt16(pushMessage2)) {
                    n1vNRFSdDUI84.nyeBEo(true).eszJ2B0a(0, "Dismiss", eszJ2B0a.ivfTYNl(context3, pushMessage2, i14));
                }
                eszJ2B0a.eszJ2B0a(context3, n1vNRFSdDUI84, pushMessage2);
            }
            int i24 = i15;
            lNd998w.rjljd6i(context3, uriSMxPLer, sound, strEszJ2B0a, (pushMessage2 == null || (context2 = pushMessage2.getContext()) == null) ? null : context2.getDisplay_importance(), n1vNRFSdDUI84);
            Context context4 = context3;
            lNd998w.eImdmIyv(context4, mY3jR.aXYSYCVY(), n1vNRFSdDUI84);
            Jg4Z0Io9.osx7Pl0E(context4).rjljd6i(i14, n1vNRFSdDUI84.eLbhX59K());
            PaytmCarouselData paytmCarouselDataQ1ORKN = pushMessage2 != 0 ? lNd998w.q1ORKN(pushMessage2) : null;
            List<PaytmCarouselImage> validImages = paytmCarouselDataQ1ORKN != null ? paytmCarouselDataQ1ORKN.getValidImages() : null;
            PaytmCarouselImage paytmCarouselImage = validImages != null ? (PaytmCarouselImage) CollectionsKt.getOrNull(validImages, i24) : null;
            if (paytmCarouselImage != null) {
                paytmCarouselImage.getImageDeeplink();
            }
            if (paytmCarouselImage == null || (imageUrl = paytmCarouselImage.getImageUrl()) == null) {
                return;
            }
            StringsKt.take(imageUrl, 60);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final PendingIntent eLbhX59K(Context context, PushMessage pushMessage, int i10, int i11) {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Intent intentAddFlags = new Intent(context, (Class<?>) NotificationTrampolineActivity.class).setAction("com.paytm.notification.OPENED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", i10).putExtra("sticky_notification_type", "PaytmCarouselNotification").putExtra("SHOULD_CANCEL_ON_CLICK", true).putExtra("item_pos", i11).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
                Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                return PendingIntent.getActivity(context, i10, intentAddFlags, p618u7.MY3jR.aXYSYCVY(context));
            }
            Intent intentAddFlags2 = new Intent(context, (Class<?>) ActionReceiver.class).setAction("com.paytm.notification.OPENED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", i10).putExtra("sticky_notification_type", "PaytmCarouselNotification").putExtra("SHOULD_CANCEL_ON_CLICK", true).putExtra("item_pos", i11).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags2, "addFlags(...)");
            return PendingIntent.getBroadcast(context, i10, intentAddFlags2, p618u7.MY3jR.aXYSYCVY(context));
        } catch (Exception e10) {
            e10.getMessage();
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return null;
        }
    }

    public final void eszJ2B0a(Context context, O5Z56VT6.N1vNRFSd n1vNRFSd, PushMessage pushMessage) {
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
                Intent intentAddFlags = intentPutExtra.putExtra("EXTRA_NOTIFICATION_ACTION_BUTTON_GROUP_ID", group_id).putExtra("SHOULD_CANCEL_ON_CLICK", com.paytm.notification.utils.LNd998w.eszJ2B0a.mTWLV(pushMessage)).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
                Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                n1vNRFSd.eszJ2B0a(0, buttons2.getDisplay(), PendingIntent.getBroadcast(context, 0, intentAddFlags, p618u7.MY3jR.aXYSYCVY(context)));
            } else {
                Intent intentPutExtra2 = new Intent(context, (Class<?>) NotificationTrampolineActivity.class).putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(buttons2)).putExtra("NOTIFICATION_ID", pushMessage.getNotificationId());
                Notification notification3 = pushMessage.getNotification();
                if (notification3 != null && (interactive3 = notification3.getInteractive()) != null) {
                    group_id = interactive3.getGroup_id();
                }
                Intent action = intentPutExtra2.putExtra("EXTRA_NOTIFICATION_ACTION_BUTTON_GROUP_ID", group_id).addCategory(UUID.randomUUID().toString()).addFlags(268435456).setAction("com.paytm.notification.ACTION_BUTTON_INTERNAL");
                Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
                n1vNRFSd.eszJ2B0a(0, buttons2.getDisplay(), PendingIntent.getActivity(context, 0, action, p618u7.MY3jR.aXYSYCVY(context)));
            }
        }
    }

    public final PendingIntent ivfTYNl(Context context, PushMessage pushMessage, int i10) {
        Intent intentAddFlags = new Intent(context, (Class<?>) ActionReceiver.class).setAction("com.paytm.notification.DISMISSED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", i10).putExtra("sticky_notification_type", "PaytmCarouselNotification").addCategory(UUID.randomUUID().toString()).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i10 + ModuleDescriptor.MODULE_VERSION, intentAddFlags, p618u7.MY3jR.aXYSYCVY(context));
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final PendingIntent osx7Pl0E(Context context, PushMessage pushMessage, int i10, int i11, int i12, boolean z10) {
        Intent intent = new Intent(context, (Class<?>) PaytmCarouselNavigationReceiver.class);
        intent.setAction(z10 ? "com.paytm.notification.CAROUSEL_PREV" : "com.paytm.notification.CAROUSEL_NEXT");
        intent.putExtra("notification_id", i10);
        intent.putExtra("current_index", i11);
        intent.putExtra("total_images", i12);
        if (pushMessage != null) {
            intent.putExtra("push_message", new Gson().toJson(pushMessage));
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (i10 * 100) + (z10 ? 1 : 2), intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final void rjljd6i(Context context, PushMessage pushMessage, int i10) {
        String title;
        String body;
        com.paytm.notification.models.Context context2;
        Notification notification;
        Content content;
        Notification notification2;
        Content content2;
        Resources resources = context.getResources();
        int notificationIcon = LksRT6.logo;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, notificationIcon);
        String strEszJ2B0a = com.paytm.notification.ui.LNd998w.eLbhX59K.eszJ2B0a();
        String display_importance = null;
        if ((pushMessage != null ? Integer.valueOf(pushMessage.getNotificationIcon()) : null) != null && pushMessage.getNotificationIcon() != -1) {
            notificationIcon = pushMessage.getNotificationIcon();
        }
        O5Z56VT6.N1vNRFSd n1vNRFSdZ3luKc = new O5Z56VT6.N1vNRFSd(context, strEszJ2B0a).z3luKc(notificationIcon);
        if (pushMessage == null || (notification2 = pushMessage.getNotification()) == null || (content2 = notification2.getContent()) == null || (title = content2.getTitle()) == null) {
            title = SFConstants.NOTIFICATION_NAME;
        }
        O5Z56VT6.N1vNRFSd n1vNRFSdYxejkub = n1vNRFSdZ3luKc.yxejkub(title);
        if (pushMessage == null || (notification = pushMessage.getNotification()) == null || (content = notification.getContent()) == null || (body = content.getBody()) == null) {
            body = "";
        }
        O5Z56VT6.N1vNRFSd n1vNRFSdWtGiK9b = n1vNRFSdYxejkub.uYRSwDm(body).ceTXybVl(new O5Z56VT6.AAnYcst().zPJpxWz(bitmapDecodeResource)).wtGiK9b(true);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdWtGiK9b, "setOnlyAlertOnce(...)");
        com.paytm.notification.utils.LNd998w lNd998w = com.paytm.notification.utils.LNd998w.eszJ2B0a;
        if (pushMessage != null && (context2 = pushMessage.getContext()) != null) {
            display_importance = context2.getDisplay_importance();
        }
        lNd998w.rjljd6i(context, null, null, strEszJ2B0a, display_importance, n1vNRFSdWtGiK9b);
        Jg4Z0Io9.osx7Pl0E(context).rjljd6i(i10, n1vNRFSdWtGiK9b.eLbhX59K());
    }

    public final PendingIntent zDWsfFRp(Context context, PushMessage pushMessage, int i10) {
        try {
            Intent intentAddFlags = new Intent(context, (Class<?>) ActionReceiver.class).setAction("com.paytm.notification.DISMISSED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", i10).putExtra("sticky_notification_type", "PaytmCarouselNotification").addCategory(UUID.randomUUID().toString()).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            return PendingIntent.getBroadcast(context, i10, intentAddFlags, p618u7.MY3jR.aXYSYCVY(context));
        } catch (Exception e10) {
            e10.getMessage();
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return null;
        }
    }
}
