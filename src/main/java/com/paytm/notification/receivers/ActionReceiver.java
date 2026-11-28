package com.paytm.notification.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.XR9Xco;
import com.paytm.notification.carousel.MY3jR;
import com.paytm.notification.carousel.XbU7b;
import com.paytm.notification.models.Buttons;
import com.paytm.notification.receivers.ActionReceiver;
import com.paytm.notification.service.TimerService;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.taskpilot.JQAVH;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p282j6.Bv3FS;
import p466p6.LNd998w;
import p618u7.AAnYcst;
import ypmo8tp.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\fJ)\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\fJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/paytm/notification/receivers/ActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "oZ7qYn", "(Landroid/content/Intent;Landroid/content/Context;)V", "zPJpxWz", "ctx", "", "notifyId", "", "shouldCancel", "ivfTYNl", "(Landroid/content/Context;Ljava/lang/Integer;Z)V", "osx7Pl0E", "q1ORKN", "notificationId", "zDWsfFRp", "(Landroid/content/Context;I)V", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionReceiver extends BroadcastReceiver {
    public static final void dUI84(Intent intent, Buttons buttons) {
        String value;
        String type;
        String display;
        String string;
        XR9Xco xR9XcoZDWsfFRp = GU39Hcg.aXYSYCVY.uYRSwDm().zDWsfFRp();
        Bundle extras = intent.getExtras();
        int i10 = extras != null ? extras.getInt("NOTIFICATION_ID") : 0;
        Bundle extras2 = intent.getExtras();
        xR9XcoZDWsfFRp.myMyVU(i10, (extras2 == null || (string = extras2.getString("EXTRA_NOTIFICATION_ACTION_BUTTON_GROUP_ID")) == null) ? "" : string, (buttons == null || (display = buttons.getDisplay()) == null) ? "" : display, (buttons == null || (type = buttons.getType()) == null) ? "" : type, (buttons == null || (value = buttons.getValue()) == null) ? "" : value);
    }

    public static final void qLLw0g(Intent intent) {
        XR9Xco xR9XcoZDWsfFRp = GU39Hcg.aXYSYCVY.uYRSwDm().zDWsfFRp();
        Bundle extras = intent.getExtras();
        xR9XcoZDWsfFRp.ydGaB1bU(extras != null ? Integer.valueOf(extras.getInt("NOTIFICATION_ID")) : null);
    }

    public static final void rjljd6i(Integer num, Integer num2, Intent intent, boolean z10) {
        XR9Xco xR9XcoZDWsfFRp = GU39Hcg.aXYSYCVY.uYRSwDm().zDWsfFRp();
        Bundle extras = intent.getExtras();
        xR9XcoZDWsfFRp.eszJ2B0a(extras != null ? Integer.valueOf(extras.getInt("NOTIFICATION_ID")) : null, z10, num2);
    }

    public final void ivfTYNl(Context ctx, Integer notifyId, boolean shouldCancel) {
        if (notifyId == null || !shouldCancel) {
            return;
        }
        Jg4Z0Io9.osx7Pl0E(ctx).aXYSYCVY(notifyId.intValue());
    }

    public final void oZ7qYn(final Intent intent, Context context) {
        Bundle extras;
        try {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Opened", new Object[0]);
            Bundle extras2 = intent.getExtras();
            final Integer numValueOf = extras2 != null ? Integer.valueOf(extras2.getInt("NOTIFICATION_ID")) : null;
            if (numValueOf != null) {
                zDWsfFRp(context, numValueOf.intValue());
            }
            q1ORKN(intent, context);
            Bundle extras3 = intent.getExtras();
            final boolean z10 = extras3 != null ? extras3.getBoolean("SHOULD_CANCEL_ON_CLICK") : true;
            final Integer numValueOf2 = (!intent.hasExtra("item_pos") || (extras = intent.getExtras()) == null) ? null : Integer.valueOf(extras.getInt("item_pos"));
            Bundle extras4 = intent.getExtras();
            ivfTYNl(context, extras4 != null ? Integer.valueOf(extras4.getInt("NOTIFICATION_ID")) : null, z10);
            JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: e6.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    ActionReceiver.rjljd6i(numValueOf, numValueOf2, intent, z10);
                }
            });
            Intent intent2 = new Intent("com.paytm.notification.OPENED");
            Bundle extras5 = intent.getExtras();
            Intrinsics.checkNotNull(extras5);
            Intent intent3 = intent2.putExtras(extras5).addCategory(context.getApplicationContext().getPackageName()).setPackage(context.getApplicationContext().getPackageName());
            Intrinsics.checkNotNullExpressionValue(intent3, "setPackage(...)");
            context.sendOrderedBroadcast(intent3, null);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null || intent.getAction() == null || (action = intent.getAction()) == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode == -381691876) {
            if (action.equals("com.paytm.notification.DISMISSED_INTERNAL")) {
                zPJpxWz(intent, context);
            }
        } else if (iHashCode == -294797558) {
            if (action.equals("com.paytm.notification.ACTION_BUTTON_INTERNAL")) {
                osx7Pl0E(intent, context);
            }
        } else if (iHashCode == 731387914 && action.equals("com.paytm.notification.OPENED_INTERNAL")) {
            oZ7qYn(intent, context);
        }
    }

    public final void osx7Pl0E(final Intent intent, Context context) {
        final Buttons buttons;
        try {
            Bundle extras = intent.getExtras();
            buttons = (Buttons) new Gson().fromJson(extras != null ? extras.getString("EXTRA_PUSH_SERIALIZED") : null, Buttons.class);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            buttons = new Buttons();
        }
        JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: e6.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                ActionReceiver.dUI84(intent, buttons);
            }
        });
        Bundle extras2 = intent.getExtras();
        Integer numValueOf = extras2 != null ? Integer.valueOf(extras2.getInt("NOTIFICATION_ID")) : null;
        Bundle extras3 = intent.getExtras();
        ivfTYNl(context, numValueOf, extras3 != null ? extras3.getBoolean("SHOULD_CANCEL_ON_CLICK") : true);
        Intent intent2 = new Intent("com.paytm.notification.ACTION_BUTTON");
        Bundle extras4 = intent.getExtras();
        Intrinsics.checkNotNull(extras4);
        Intent intent3 = intent2.putExtras(extras4).addCategory(context.getApplicationContext().getPackageName()).setPackage(context.getApplicationContext().getPackageName());
        Intrinsics.checkNotNullExpressionValue(intent3, "setPackage(...)");
        context.sendOrderedBroadcast(intent3, null);
    }

    public final void q1ORKN(Intent intent, Context context) {
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString("sticky_notification_type") : null;
        TimerService.Companion mY3jR = TimerService.INSTANCE;
        if (Intrinsics.areEqual(string, mY3jR.zDWsfFRp())) {
            mY3jR.uYRSwDm(context);
        }
    }

    public final void zDWsfFRp(Context context, int notificationId) {
        try {
            MY3jR.eszJ2B0a.eszJ2B0a(context, notificationId);
            JQAVH.eszJ2B0a.eszJ2B0a(context).eLbhX59K("carousel_prefetch_" + notificationId);
            XbU7b.eszJ2B0a.aXYSYCVY(notificationId);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).aXYSYCVY("Error cancelling carousel tasks: " + e10.getMessage(), e10);
        }
    }

    public final void zPJpxWz(final Intent intent, Context context) {
        try {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Dismissed intent : " + AAnYcst.aXYSYCVY(intent), new Object[0]);
            Bundle extras = intent.getExtras();
            Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("NOTIFICATION_ID")) : null;
            if (numValueOf != null) {
                zDWsfFRp(context, numValueOf.intValue());
            }
            Bundle extras2 = intent.getExtras();
            ivfTYNl(context, extras2 != null ? Integer.valueOf(extras2.getInt("NOTIFICATION_ID")) : null, true);
            q1ORKN(intent, context);
            JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: e6.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    ActionReceiver.qLLw0g(intent);
                }
            });
            Intent intent2 = new Intent("com.paytm.notification.DISMISSED");
            Bundle extras3 = intent.getExtras();
            Intrinsics.checkNotNull(extras3);
            Intent intent3 = intent2.putExtras(extras3).addCategory(context.getApplicationContext().getPackageName()).setPackage(context.getApplicationContext().getPackageName());
            Intrinsics.checkNotNullExpressionValue(intent3, "setPackage(...)");
            context.sendOrderedBroadcast(intent3, null);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }
}
