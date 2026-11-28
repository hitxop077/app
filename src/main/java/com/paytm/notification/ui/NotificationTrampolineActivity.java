package com.paytm.notification.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.IMpOqqn;
import com.paytm.notification.XR9Xco;
import com.paytm.notification.models.Buttons;
import com.paytm.notification.service.TimerService;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.taskpilot.JQAVH;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p282j6.Bv3FS;
import ypmo8tp.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/paytm/notification/ui/NotificationTrampolineActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "gSaZIdj", "(Landroid/content/Intent;)V", "dalcauvV", "dPwO8aR", "vX83xAS8", "Lcom/paytm/notification/XR9Xco;", "iu8f9oI", "()Lcom/paytm/notification/XR9Xco;", "pushManager", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationTrampolineActivity extends AppCompatActivity {
    public static final void gQqCm(String str, NotificationTrampolineActivity notificationTrampolineActivity, int i10, String str2) {
        Buttons buttons;
        try {
            buttons = (Buttons) new Gson().fromJson(str, Buttons.class);
        } catch (Throwable th2) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(th2);
            buttons = new Buttons();
        }
        notificationTrampolineActivity.iu8f9oI().myMyVU(i10, str2, buttons.getDisplay(), buttons.getType(), buttons.getValue());
    }

    public static final void jeZdGEk(Integer num, Integer num2, NotificationTrampolineActivity notificationTrampolineActivity, boolean z10) {
        notificationTrampolineActivity.iu8f9oI().eszJ2B0a(num, z10, num2);
    }

    public final void dPwO8aR(Intent intent) {
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString("sticky_notification_type") : null;
        TimerService.Companion mY3jR = TimerService.INSTANCE;
        if (Intrinsics.areEqual(string, mY3jR.zDWsfFRp())) {
            mY3jR.uYRSwDm(this);
        }
    }

    public final void dalcauvV(Intent intent) {
        Bundle extras;
        try {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Opened", new Object[0]);
            Bundle extras2 = intent.getExtras();
            final Integer numValueOf = extras2 != null ? Integer.valueOf(extras2.getInt("NOTIFICATION_ID")) : null;
            Bundle extras3 = intent.getExtras();
            final boolean z10 = extras3 != null ? extras3.getBoolean("SHOULD_CANCEL_ON_CLICK") : true;
            final Integer numValueOf2 = (!intent.hasExtra("item_pos") || (extras = intent.getExtras()) == null) ? null : Integer.valueOf(extras.getInt("item_pos"));
            dPwO8aR(intent);
            vX83xAS8(intent);
            if (numValueOf != null && z10) {
                Jg4Z0Io9.osx7Pl0E(getApplicationContext()).aXYSYCVY(numValueOf.intValue());
            }
            JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.notification.ui.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationTrampolineActivity.jeZdGEk(numValueOf, numValueOf2, this, z10);
                }
            });
            Intent intent2 = new Intent("com.paytm.notification.OPENED");
            Bundle extras4 = intent.getExtras();
            Intrinsics.checkNotNull(extras4);
            Intent intent3 = intent2.putExtras(extras4).addCategory(getApplicationContext().getPackageName()).setPackage(getApplicationContext().getPackageName());
            Intrinsics.checkNotNullExpressionValue(intent3, "setPackage(...)");
            sendOrderedBroadcast(intent3, null);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    public final void gSaZIdj(Intent intent) {
        final String string;
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Action Button Clicked", new Object[0]);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            final int i10 = extras.getInt("NOTIFICATION_ID");
            Bundle extras2 = intent.getExtras();
            if (extras2 == null || (string = extras2.getString("EXTRA_NOTIFICATION_ACTION_BUTTON_GROUP_ID")) == null) {
                string = "";
            }
            Bundle extras3 = intent.getExtras();
            final String string2 = extras3 != null ? extras3.getString("EXTRA_PUSH_SERIALIZED") : null;
            JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.notification.ui.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationTrampolineActivity.gQqCm(string2, this, i10, string);
                }
            });
            Intent intent2 = new Intent("com.paytm.notification.ACTION_BUTTON");
            Bundle extras4 = intent.getExtras();
            Intrinsics.checkNotNull(extras4);
            Intent intent3 = intent2.putExtras(extras4).addCategory(getApplicationContext().getPackageName()).setPackage(getApplicationContext().getPackageName());
            Intrinsics.checkNotNullExpressionValue(intent3, "setPackage(...)");
            sendOrderedBroadcast(intent3, null);
            dPwO8aR(intent);
            vX83xAS8(intent);
            Jg4Z0Io9.osx7Pl0E(getApplicationContext()).aXYSYCVY(i10);
        }
    }

    public final XR9Xco iu8f9oI() {
        return GU39Hcg.aXYSYCVY.uYRSwDm().zDWsfFRp();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(IMpOqqn.activity_notification_trampoline_activity);
        String action = getIntent().getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -294797558) {
                if (iHashCode == 731387914 && action.equals("com.paytm.notification.OPENED_INTERNAL")) {
                    Intent intent = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                    dalcauvV(intent);
                }
            } else if (action.equals("com.paytm.notification.ACTION_BUTTON_INTERNAL")) {
                Intent intent2 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                gSaZIdj(intent2);
            }
        }
        finish();
    }

    public final void vX83xAS8(Intent intent) {
        Bundle extras;
        Bundle extras2 = intent.getExtras();
        if (!Intrinsics.areEqual(extras2 != null ? extras2.getString("sticky_notification_type") : null, "PaytmCarouselNotification") || (extras = intent.getExtras()) == null) {
            return;
        }
        int i10 = extras.getInt("NOTIFICATION_ID");
        try {
            com.paytm.notification.carousel.MY3jR mY3jR = com.paytm.notification.carousel.MY3jR.eszJ2B0a;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            mY3jR.eszJ2B0a(applicationContext, i10);
            JQAVH.MY3jR mY3jR2 = JQAVH.eszJ2B0a;
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            mY3jR2.eszJ2B0a(applicationContext2).eLbhX59K("carousel_prefetch_" + i10);
            com.paytm.notification.carousel.XbU7b.eszJ2B0a.aXYSYCVY(i10);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
