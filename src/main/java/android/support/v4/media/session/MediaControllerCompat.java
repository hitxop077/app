package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ypmo8tp.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MediaControllerCompat {
    public final MediaSessionCompat.Token aXYSYCVY;
    public final ConcurrentHashMap eLbhX59K = new ConcurrentHashMap();
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        boolean dUI84(KeyEvent keyEvent);

        MediaMetadataCompat eLbhX59K();

        PendingIntent ivfTYNl();

        PlaybackStateCompat oZ7qYn();

        LNd998w osx7Pl0E();

        void rjljd6i(MY3jR mY3jR, Handler handler);

        void zDWsfFRp(MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg extends W7Cnq5 {
        public GU39Hcg(MediaController.TransportControls transportControls) {
            super(transportControls);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w {
        public abstract void aXYSYCVY();

        public abstract void eLbhX59K();

        public abstract void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MediaControllerImplApi21 implements AAnYcst {
        public final MediaController eszJ2B0a;
        public final MediaSessionCompat.Token ivfTYNl;
        public final Object aXYSYCVY = new Object();
        public final List eLbhX59K = new ArrayList();
        public HashMap zDWsfFRp = new HashMap();

        /* JADX INFO: compiled from: Obfuscated */
        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            public WeakReference njNibPNp;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.njNibPNp = new WeakReference(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i10, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = (MediaControllerImplApi21) this.njNibPNp.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.aXYSYCVY) {
                    mediaControllerImplApi21.ivfTYNl.ivfTYNl(android.support.v4.media.session.AAnYcst.MY3jR.m8rcW6(HicDZW.eszJ2B0a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.ivfTYNl.osx7Pl0E(oa53b.MY3jR.aXYSYCVY(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.eszJ2B0a();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR extends MY3jR.RFQ3AA8 {
            public MY3jR(MY3jR mY3jR) {
                super(mY3jR);
            }

            @Override // android.support.v4.media.session.MY3jR
            public void egsKh(List list) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MY3jR
            public void gOqrBax() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MY3jR
            public void hk3cm(Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MY3jR
            public void iH2Sq1o7(ParcelableVolumeInfo parcelableVolumeInfo) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MY3jR
            public void kuaYnerb(MediaMetadataCompat mediaMetadataCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MY3jR
            public void vtWRdB6(CharSequence charSequence) {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.ivfTYNl = token;
            this.eszJ2B0a = new MediaController(context, (MediaSession.Token) token.zDWsfFRp());
            if (token.eLbhX59K() == null) {
                aXYSYCVY();
            }
        }

        public final void aXYSYCVY() {
            zPJpxWz("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AAnYcst
        public boolean dUI84(KeyEvent keyEvent) {
            return this.eszJ2B0a.dispatchMediaButtonEvent(keyEvent);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AAnYcst
        public MediaMetadataCompat eLbhX59K() {
            MediaMetadata metadata = this.eszJ2B0a.getMetadata();
            if (metadata != null) {
                return MediaMetadataCompat.eszJ2B0a(metadata);
            }
            return null;
        }

        public void eszJ2B0a() {
            if (this.ivfTYNl.eLbhX59K() == null) {
                return;
            }
            for (MY3jR mY3jR : this.eLbhX59K) {
                MY3jR mY3jR2 = new MY3jR(mY3jR);
                this.zDWsfFRp.put(mY3jR, mY3jR2);
                mY3jR.eLbhX59K = mY3jR2;
                try {
                    this.ivfTYNl.eLbhX59K().dhljW(mY3jR2);
                    mY3jR.uTIfLNK0(13, null, null);
                } catch (RemoteException unused) {
                }
            }
            this.eLbhX59K.clear();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AAnYcst
        public PendingIntent ivfTYNl() {
            return this.eszJ2B0a.getSessionActivity();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AAnYcst
        public PlaybackStateCompat oZ7qYn() {
            if (this.ivfTYNl.eLbhX59K() != null) {
                try {
                    return this.ivfTYNl.eLbhX59K().oZ7qYn();
                } catch (RemoteException unused) {
                }
            }
            PlaybackState playbackState = this.eszJ2B0a.getPlaybackState();
            if (playbackState != null) {
                return PlaybackStateCompat.eszJ2B0a(playbackState);
            }
            return null;
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AAnYcst
        public LNd998w osx7Pl0E() {
            MediaController.TransportControls transportControls = this.eszJ2B0a.getTransportControls();
            return Build.VERSION.SDK_INT >= 29 ? new GU39Hcg(transportControls) : new W7Cnq5(transportControls);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AAnYcst
        public final void rjljd6i(MY3jR mY3jR, Handler handler) {
            this.eszJ2B0a.registerCallback(mY3jR.eszJ2B0a, handler);
            synchronized (this.aXYSYCVY) {
                if (this.ivfTYNl.eLbhX59K() != null) {
                    MY3jR mY3jR2 = new MY3jR(mY3jR);
                    this.zDWsfFRp.put(mY3jR, mY3jR2);
                    mY3jR.eLbhX59K = mY3jR2;
                    try {
                        this.ivfTYNl.eLbhX59K().dhljW(mY3jR2);
                        mY3jR.uTIfLNK0(13, null, null);
                    } catch (RemoteException unused) {
                    }
                } else {
                    mY3jR.eLbhX59K = null;
                    this.eLbhX59K.add(mY3jR);
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AAnYcst
        public final void zDWsfFRp(MY3jR mY3jR) {
            this.eszJ2B0a.unregisterCallback(mY3jR.eszJ2B0a);
            synchronized (this.aXYSYCVY) {
                if (this.ivfTYNl.eLbhX59K() != null) {
                    try {
                        MY3jR mY3jR2 = (MY3jR) this.zDWsfFRp.remove(mY3jR);
                        if (mY3jR2 != null) {
                            mY3jR.eLbhX59K = null;
                            this.ivfTYNl.eLbhX59K().supclA(mY3jR2);
                        }
                    } catch (RemoteException unused) {
                    }
                } else {
                    this.eLbhX59K.remove(mY3jR);
                }
            }
        }

        public void zPJpxWz(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.eszJ2B0a.sendCommand(str, bundle, resultReceiver);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends LNd998w {
        public final MediaController.TransportControls eszJ2B0a;

        public N1vNRFSd(MediaController.TransportControls transportControls) {
            this.eszJ2B0a = transportControls;
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.LNd998w
        public void aXYSYCVY() {
            this.eszJ2B0a.play();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.LNd998w
        public void eLbhX59K() {
            this.eszJ2B0a.stop();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.LNd998w
        public void eszJ2B0a() {
            this.eszJ2B0a.pause();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final AudioAttributesCompat aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public final int zDWsfFRp;

        public RFQ3AA8(int i10, AudioAttributesCompat audioAttributesCompat, int i11, int i12, int i13) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = audioAttributesCompat;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = i13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends XbU7b {
        public W7Cnq5(MediaController.TransportControls transportControls) {
            super(transportControls);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends N1vNRFSd {
        public XbU7b(MediaController.TransportControls transportControls) {
            super(transportControls);
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.aXYSYCVY = token;
        this.eszJ2B0a = new MediaControllerImplApi21(context, token);
    }

    public MediaMetadataCompat aXYSYCVY() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public void dUI84(MY3jR mY3jR, Handler handler) {
        if (mY3jR == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.eLbhX59K.putIfAbsent(mY3jR, Boolean.TRUE) != null) {
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        mY3jR.uYRSwDm(handler);
        this.eszJ2B0a.rjljd6i(mY3jR, handler);
    }

    public PlaybackStateCompat eLbhX59K() {
        return this.eszJ2B0a.oZ7qYn();
    }

    public boolean eszJ2B0a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.eszJ2B0a.dUI84(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    public LNd998w ivfTYNl() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    public void oZ7qYn(MY3jR mY3jR) {
        if (mY3jR == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.eLbhX59K.remove(mY3jR) == null) {
            return;
        }
        try {
            this.eszJ2B0a.zDWsfFRp(mY3jR);
        } finally {
            mY3jR.uYRSwDm(null);
        }
    }

    public void osx7Pl0E(MY3jR mY3jR) {
        dUI84(mY3jR, null);
    }

    public PendingIntent zDWsfFRp() {
        return this.eszJ2B0a.ivfTYNl();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR implements IBinder.DeathRecipient {
        public AAnYcst aXYSYCVY;
        public android.support.v4.media.session.MY3jR eLbhX59K;
        public final MediaController.Callback eszJ2B0a = new C0280MY3jR(this);

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends Handler {
            public boolean eszJ2B0a;

            public AAnYcst(Looper looper) {
                super(looper);
                this.eszJ2B0a = false;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (this.eszJ2B0a) {
                    switch (message.what) {
                        case 1:
                            Bundle data = message.getData();
                            MediaSessionCompat.eszJ2B0a(data);
                            MY3jR.this.zPJpxWz((String) message.obj, data);
                            break;
                        case 2:
                            MY3jR.this.ivfTYNl((PlaybackStateCompat) message.obj);
                            break;
                        case 3:
                            MY3jR.this.zDWsfFRp((MediaMetadataCompat) message.obj);
                            break;
                        case 4:
                            MY3jR.this.eszJ2B0a((RFQ3AA8) message.obj);
                            break;
                        case 5:
                            MY3jR.this.osx7Pl0E((List) message.obj);
                            break;
                        case 6:
                            MY3jR.this.dUI84((CharSequence) message.obj);
                            break;
                        case 7:
                            Bundle bundle = (Bundle) message.obj;
                            MediaSessionCompat.eszJ2B0a(bundle);
                            MY3jR.this.eLbhX59K(bundle);
                            break;
                        case 8:
                            MY3jR.this.rjljd6i();
                            break;
                        case 9:
                            MY3jR.this.oZ7qYn(((Integer) message.obj).intValue());
                            break;
                        case 11:
                            MY3jR.this.aXYSYCVY(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            MY3jR.this.q1ORKN(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            MY3jR.this.qLLw0g();
                            break;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0280MY3jR extends MediaController.Callback {
            public final WeakReference eszJ2B0a;

            public C0280MY3jR(MY3jR mY3jR) {
                this.eszJ2B0a = new WeakReference(mY3jR);
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR != null) {
                    mY3jR.eszJ2B0a(new RFQ3AA8(playbackInfo.getPlaybackType(), AudioAttributesCompat.eLbhX59K(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.eszJ2B0a(bundle);
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR != null) {
                    mY3jR.eLbhX59K(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR != null) {
                    mY3jR.zDWsfFRp(MediaMetadataCompat.eszJ2B0a(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR == null || mY3jR.eLbhX59K != null) {
                    return;
                }
                mY3jR.ivfTYNl(PlaybackStateCompat.eszJ2B0a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List list) {
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR != null) {
                    mY3jR.osx7Pl0E(MediaSessionCompat.QueueItem.aXYSYCVY(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR != null) {
                    mY3jR.dUI84(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR != null) {
                    mY3jR.rjljd6i();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.eszJ2B0a(bundle);
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
                if (mY3jR != null) {
                    mY3jR.zPJpxWz(str, bundle);
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            uTIfLNK0(8, null, null);
        }

        public abstract void rjljd6i();

        public void uTIfLNK0(int i10, Object obj, Bundle bundle) {
            AAnYcst aAnYcst = this.aXYSYCVY;
            if (aAnYcst != null) {
                Message messageObtainMessage = aAnYcst.obtainMessage(i10, obj);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        }

        public void uYRSwDm(Handler handler) {
            if (handler != null) {
                AAnYcst aAnYcst = new AAnYcst(handler.getLooper());
                this.aXYSYCVY = aAnYcst;
                aAnYcst.eszJ2B0a = true;
            } else {
                AAnYcst aAnYcst2 = this.aXYSYCVY;
                if (aAnYcst2 != null) {
                    aAnYcst2.eszJ2B0a = false;
                    aAnYcst2.removeCallbacksAndMessages(null);
                    this.aXYSYCVY = null;
                }
            }
        }

        public abstract void zDWsfFRp(MediaMetadataCompat mediaMetadataCompat);

        public void qLLw0g() {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class RFQ3AA8 extends android.support.v4.media.session.MY3jR.AbstractBinderC0279MY3jR {
            public final WeakReference njNibPNp;

            public RFQ3AA8(MY3jR mY3jR) {
                this.njNibPNp = new WeakReference(mY3jR);
            }

            @Override // android.support.v4.media.session.MY3jR
            public void gA0EO() {
                MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
                if (mY3jR != null) {
                    mY3jR.uTIfLNK0(13, null, null);
                }
            }

            @Override // android.support.v4.media.session.MY3jR
            public void jAM6dcNA(String str, Bundle bundle) {
                MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
                if (mY3jR != null) {
                    mY3jR.uTIfLNK0(1, str, bundle);
                }
            }

            @Override // android.support.v4.media.session.MY3jR
            public void leZeY(int i10) {
                MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
                if (mY3jR != null) {
                    mY3jR.uTIfLNK0(12, Integer.valueOf(i10), null);
                }
            }

            @Override // android.support.v4.media.session.MY3jR
            public void onRepeatModeChanged(int i10) {
                MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
                if (mY3jR != null) {
                    mY3jR.uTIfLNK0(9, Integer.valueOf(i10), null);
                }
            }

            @Override // android.support.v4.media.session.MY3jR
            public void znIff(boolean z10) {
                MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
                if (mY3jR != null) {
                    mY3jR.uTIfLNK0(11, Boolean.valueOf(z10), null);
                }
            }

            @Override // android.support.v4.media.session.MY3jR
            public void zqwV0(PlaybackStateCompat playbackStateCompat) {
                MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
                if (mY3jR != null) {
                    mY3jR.uTIfLNK0(2, playbackStateCompat, null);
                }
            }

            @Override // android.support.v4.media.session.MY3jR
            public void lRish(boolean z10) {
            }
        }

        public void aXYSYCVY(boolean z10) {
        }

        public void dUI84(CharSequence charSequence) {
        }

        public void eLbhX59K(Bundle bundle) {
        }

        public void eszJ2B0a(RFQ3AA8 rfq3aa8) {
        }

        public void ivfTYNl(PlaybackStateCompat playbackStateCompat) {
        }

        public void oZ7qYn(int i10) {
        }

        public void osx7Pl0E(List list) {
        }

        public void q1ORKN(int i10) {
        }

        public void zPJpxWz(String str, Bundle bundle) {
        }
    }
}
