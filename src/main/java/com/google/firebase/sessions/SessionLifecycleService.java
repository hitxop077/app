package com.google.firebase.sessions;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/google/firebase/sessions/SessionLifecycleService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Landroid/os/Messenger;", "eszJ2B0a", "(Landroid/content/Intent;)Landroid/os/Messenger;", "Landroid/os/HandlerThread;", "njNibPNp", "Landroid/os/HandlerThread;", "getHandlerThread$com_google_firebase_firebase_sessions", "()Landroid/os/HandlerThread;", "handlerThread", "Lcom/google/firebase/sessions/SessionLifecycleService$AAnYcst;", "vo5p9AUA", "Lcom/google/firebase/sessions/SessionLifecycleService$AAnYcst;", "messageHandler", "gmzPK", "Landroid/os/Messenger;", "messenger", "zYD7SXW6", "MY3jR", "AAnYcst", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SessionLifecycleService extends Service {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Messenger messenger;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final HandlerThread handlerThread = new HandlerThread("FirebaseSessions_HandlerThread");

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AAnYcst messageHandler;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Handler {
        public long aXYSYCVY;
        public final ArrayList eLbhX59K;
        public boolean eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.eLbhX59K = new ArrayList();
        }

        public final void aXYSYCVY(Message message) {
            message.getWhen();
            this.aXYSYCVY = message.getWhen();
        }

        public final void dUI84() {
            GMtmhHQ.AAnYcst aAnYcst = GMtmhHQ.osx7Pl0E;
            aAnYcst.eszJ2B0a().eszJ2B0a();
            aAnYcst.eszJ2B0a().eLbhX59K().aXYSYCVY();
            eszJ2B0a();
            H8UuVVi.eszJ2B0a.eszJ2B0a().eszJ2B0a(aAnYcst.eszJ2B0a().eLbhX59K().aXYSYCVY());
        }

        public final void eLbhX59K(Message message) {
            this.eLbhX59K.add(message.replyTo);
            Messenger messenger = message.replyTo;
            Intrinsics.checkNotNullExpressionValue(messenger, "msg.replyTo");
            osx7Pl0E(messenger);
            Objects.toString(message.replyTo);
            message.getWhen();
            this.eLbhX59K.size();
        }

        public final void eszJ2B0a() {
            GMtmhHQ.AAnYcst aAnYcst = GMtmhHQ.osx7Pl0E;
            Objects.toString(aAnYcst.eszJ2B0a().eLbhX59K());
            AliKj1I.eszJ2B0a.eszJ2B0a().eszJ2B0a(aAnYcst.eszJ2B0a().eLbhX59K());
            for (Messenger it2 : new ArrayList(this.eLbhX59K)) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                osx7Pl0E(it2);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (this.aXYSYCVY > msg.getWhen()) {
                msg.getWhen();
                return;
            }
            int i10 = msg.what;
            if (i10 == 1) {
                zDWsfFRp(msg);
                return;
            }
            if (i10 == 2) {
                aXYSYCVY(msg);
            } else if (i10 == 4) {
                eLbhX59K(msg);
            } else {
                msg.toString();
                super.handleMessage(msg);
            }
        }

        public final boolean ivfTYNl(long j10) {
            return j10 - this.aXYSYCVY > Duration.m1820getInWholeMillisecondsimpl(com.google.firebase.sessions.settings.XbU7b.eLbhX59K.eLbhX59K().eLbhX59K());
        }

        public final void oZ7qYn(Messenger messenger, String str) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("SessionUpdateExtra", str);
                Message messageObtain = Message.obtain(null, 3, 0, 0);
                messageObtain.setData(bundle);
                messenger.send(messageObtain);
            } catch (DeadObjectException unused) {
                Objects.toString(messenger);
                this.eLbhX59K.remove(messenger);
            } catch (Exception unused2) {
                Objects.toString(messenger);
            }
        }

        public final void osx7Pl0E(Messenger messenger) {
            if (this.eszJ2B0a) {
                oZ7qYn(messenger, GMtmhHQ.osx7Pl0E.eszJ2B0a().eLbhX59K().aXYSYCVY());
                return;
            }
            String strAXYSYCVY = H8UuVVi.eszJ2B0a.eszJ2B0a().aXYSYCVY();
            if (strAXYSYCVY != null) {
                oZ7qYn(messenger, strAXYSYCVY);
            }
        }

        public final void zDWsfFRp(Message message) {
            message.getWhen();
            if (!this.eszJ2B0a) {
                this.eszJ2B0a = true;
                dUI84();
            } else if (ivfTYNl(message.getWhen())) {
                dUI84();
            }
            this.aXYSYCVY = message.getWhen();
        }
    }

    public final Messenger eszJ2B0a(Intent intent) {
        return Build.VERSION.SDK_INT >= 33 ? (Messenger) intent.getParcelableExtra("ClientCallbackMessenger", Messenger.class) : (Messenger) intent.getParcelableExtra("ClientCallbackMessenger");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent == null) {
            return null;
        }
        intent.getAction();
        Messenger messengerEszJ2B0a = eszJ2B0a(intent);
        if (messengerEszJ2B0a != null) {
            Message messageObtain = Message.obtain(null, 4, 0, 0);
            messageObtain.replyTo = messengerEszJ2B0a;
            AAnYcst aAnYcst = this.messageHandler;
            if (aAnYcst != null) {
                aAnYcst.sendMessage(messageObtain);
            }
        }
        Messenger messenger = this.messenger;
        if (messenger != null) {
            return messenger.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.handlerThread.start();
        Looper looper = this.handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "handlerThread.looper");
        this.messageHandler = new AAnYcst(looper);
        this.messenger = new Messenger(this.messageHandler);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.handlerThread.quit();
    }
}
