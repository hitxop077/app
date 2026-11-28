package ap6shhu;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.ZQB7k;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static int oZ7qYn;
    public static PendingIntent rjljd6i;
    public final Context aXYSYCVY;
    public zzd dUI84;
    public final PGzD6265 eLbhX59K;
    public final ZQB7k eszJ2B0a = new ZQB7k();
    public final Messenger ivfTYNl = new Messenger(new W7Cnq5(this, Looper.getMainLooper()));
    public Messenger osx7Pl0E;
    public final ScheduledExecutorService zDWsfFRp;
    public static final Executor zPJpxWz = new Executor() { // from class: ap6shhu.ItX6BnZf
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    public static final Pattern qLLw0g = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    public MY3jR(Context context) {
        this.aXYSYCVY = context;
        this.eLbhX59K = new PGzD6265(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.zDWsfFRp = scheduledThreadPoolExecutor;
    }

    public static /* bridge */ /* synthetic */ void dUI84(MY3jR mY3jR, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new HicDZW());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzd) {
                        mY3jR.dUI84 = (zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        mY3jR.osx7Pl0E = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        "Unexpected response action: ".concat(String.valueOf(action));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = qLLw0g.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            "Unexpected response string: ".concat(stringExtra);
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        mY3jR.q1ORKN(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra(AddMoneyConstants.THIRD_PARTY_ERROR);
                if (stringExtra2 == null) {
                    "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras()));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    "Received InstanceID error ".concat(stringExtra2);
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (mY3jR.eszJ2B0a) {
                        for (int i10 = 0; i10 < mY3jR.eszJ2B0a.size(); i10++) {
                            try {
                                mY3jR.q1ORKN((String) mY3jR.eszJ2B0a.zPJpxWz(i10), intent2.getExtras());
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    "Unexpected structured response ".concat(stringExtra2);
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(p497q7.SFMiYa.COLON)) {
                    strSubstring = strSubstring.substring(1);
                }
                mY3jR.q1ORKN(str, intent2.putExtra(AddMoneyConstants.THIRD_PARTY_ERROR, strSubstring).getExtras());
            }
        }
    }

    public static /* synthetic */ Task ivfTYNl(Bundle bundle) {
        return uTIfLNK0(bundle) ? a4dh7ol.Lx1jI.osx7Pl0E(null) : a4dh7ol.Lx1jI.osx7Pl0E(bundle);
    }

    public static synchronized void qLLw0g(Context context, Intent intent) {
        try {
            if (rjljd6i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                rjljd6i = PendingIntent.getBroadcast(context, 0, intent2, scaupg1.MY3jR.eszJ2B0a);
            }
            intent.putExtra(CJRConstants.APP, rjljd6i);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean uTIfLNK0(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public static synchronized String zPJpxWz() {
        int i10;
        i10 = oZ7qYn;
        oZ7qYn = i10 + 1;
        return Integer.toString(i10);
    }

    public Task aXYSYCVY(CloudMessage cloudMessage) {
        if (this.eLbhX59K.eszJ2B0a() < 233700000) {
            return a4dh7ol.Lx1jI.ivfTYNl(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", cloudMessage.q1ORKN());
        Integer numYxejkub = cloudMessage.yxejkub();
        if (numYxejkub != null) {
            bundle.putInt("google.product_id", numYxejkub.intValue());
        }
        return IMpOqqn.aXYSYCVY(this.aXYSYCVY).eLbhX59K(3, bundle);
    }

    public Task eLbhX59K(final Bundle bundle) {
        if (this.eLbhX59K.eszJ2B0a() < 12000000) {
            return this.eLbhX59K.aXYSYCVY() != 0 ? rjljd6i(bundle).q1ORKN(zPJpxWz, new a4dh7ol.RFQ3AA8() { // from class: ap6shhu.GMtmhHQ
                @Override // a4dh7ol.RFQ3AA8
                public final Object eszJ2B0a(Task task) {
                    return this.eszJ2B0a.osx7Pl0E(bundle, task);
                }
            }) : a4dh7ol.Lx1jI.ivfTYNl(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return IMpOqqn.aXYSYCVY(this.aXYSYCVY).zDWsfFRp(1, bundle).qLLw0g(zPJpxWz, new a4dh7ol.RFQ3AA8() { // from class: ap6shhu.RFQ3AA8
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) throws IOException {
                if (task.jAM6dcNA()) {
                    return (Bundle) task.uYRSwDm();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    "Error making request: ".concat(String.valueOf(task.uTIfLNK0()));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.uTIfLNK0());
            }
        });
    }

    public Task eszJ2B0a() {
        return this.eLbhX59K.eszJ2B0a() >= 241100000 ? IMpOqqn.aXYSYCVY(this.aXYSYCVY).zDWsfFRp(5, Bundle.EMPTY).qLLw0g(zPJpxWz, new a4dh7ol.RFQ3AA8() { // from class: ap6shhu.LNd998w
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) {
                Intent intent = (Intent) ((Bundle) task.uYRSwDm()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
            }
        }) : a4dh7ol.Lx1jI.ivfTYNl(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public final /* synthetic */ void oZ7qYn(String str, ScheduledFuture scheduledFuture, Task task) {
        synchronized (this.eszJ2B0a) {
            this.eszJ2B0a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final /* synthetic */ Task osx7Pl0E(Bundle bundle, Task task) {
        return (task.jAM6dcNA() && uTIfLNK0((Bundle) task.uYRSwDm())) ? rjljd6i(bundle).oyaOvpOs(zPJpxWz, new a4dh7ol.GU39Hcg() { // from class: ap6shhu.AliKj1I
            @Override // a4dh7ol.GU39Hcg
            public final Task eszJ2B0a(Object obj) {
                return MY3jR.ivfTYNl((Bundle) obj);
            }
        }) : task;
    }

    public final void q1ORKN(String str, Bundle bundle) {
        synchronized (this.eszJ2B0a) {
            try {
                a4dh7ol.HicDZW hicDZW = (a4dh7ol.HicDZW) this.eszJ2B0a.remove(str);
                if (hicDZW == null) {
                    return;
                }
                hicDZW.eLbhX59K(bundle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0099  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    public final Task rjljd6i(Bundle bundle) {
        final String strZPJpxWz = zPJpxWz();
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        synchronized (this.eszJ2B0a) {
            this.eszJ2B0a.put(strZPJpxWz, hicDZW);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.eLbhX59K.aXYSYCVY() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        qLLw0g(this.aXYSYCVY, intent);
        intent.putExtra("kid", "|ID|" + strZPJpxWz + "|");
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.ivfTYNl);
        if (this.osx7Pl0E != null || this.dUI84 != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.osx7Pl0E;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.dUI84.aXYSYCVY(messageObtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
                if (this.eLbhX59K.aXYSYCVY() == 2) {
                    this.aXYSYCVY.sendBroadcast(intent);
                } else {
                    this.aXYSYCVY.startService(intent);
                }
            }
        } else if (this.eLbhX59K.aXYSYCVY() == 2) {
            this.aXYSYCVY.sendBroadcast(intent);
        } else {
            this.aXYSYCVY.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.zDWsfFRp.schedule(new Runnable() { // from class: ap6shhu.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                hicDZW.zDWsfFRp(new IOException("TIMEOUT"));
            }
        }, 30L, TimeUnit.SECONDS);
        hicDZW.eszJ2B0a().eLbhX59K(zPJpxWz, new OnCompleteListener() { // from class: ap6shhu.XbU7b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.njNibPNp.oZ7qYn(strZPJpxWz, scheduledFutureSchedule, task);
            }
        });
        return hicDZW.eszJ2B0a();
    }

    public Task zDWsfFRp(boolean z10) {
        if (this.eLbhX59K.eszJ2B0a() < 241100000) {
            return a4dh7ol.Lx1jI.ivfTYNl(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z10);
        return IMpOqqn.aXYSYCVY(this.aXYSYCVY).eLbhX59K(4, bundle);
    }
}
