package com.google.android.gms.cast.framework.media;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.common.images.WebImage;
import dklu2j7.AliKj1I;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mo6arccs.AAnYcst;
import n6gcj6.MY3jR;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import uted8rvi.AXWzg4r;
import uted8rvi.JmXmcSi;
import uted8rvi.NUIvmoc;
import uted8rvi.U080F;
import y2bg43qq.W7Cnq5;
import ypmo8tp.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaNotificationService extends Service {
    public static final AAnYcst sRtu3PUY = new AAnYcst("MediaNotificationService");
    public static Runnable ytgMq;
    public Notification bBHqyf;
    public NotificationManager ca3iT;
    public Resources dNE3s;
    public long fdmP9GD;
    public ComponentName gmzPK;
    public AXWzg4r i2VlO;
    public NotificationOptions njNibPNp;
    public ImageHints pz7TsV;
    public ComponentName vo5p9AUA;
    public tawlm.AAnYcst vskcqLTQ;
    public int[] xINpNt2d;
    public MY3jR xnFvJEz;
    public JmXmcSi zigsCJW;
    public List zYD7SXW6 = new ArrayList();
    public final BroadcastReceiver cOkM2 = new NUIvmoc(this);

    public static int[] zPJpxWz(U080F u080f) {
        try {
            return u080f.ivfTYNl();
        } catch (RemoteException e10) {
            sRtu3PUY.zDWsfFRp(e10, "Unable to call %s on %s.", "getCompactViewActionIndices", U080F.class.getSimpleName());
            return null;
        }
    }

    public final void dUI84(U080F u080f) {
        O5Z56VT6.MY3jR mY3jRIvfTYNl;
        int[] iArrZPJpxWz = zPJpxWz(u080f);
        this.xINpNt2d = iArrZPJpxWz == null ? null : (int[]) iArrZPJpxWz.clone();
        List<NotificationAction> listOsx7Pl0E = osx7Pl0E(u080f);
        this.zYD7SXW6 = new ArrayList();
        if (listOsx7Pl0E == null) {
            return;
        }
        for (NotificationAction notificationAction : listOsx7Pl0E) {
            String strQLLw0g = notificationAction.qLLw0g();
            if (strQLLw0g.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || strQLLw0g.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || strQLLw0g.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || strQLLw0g.equals(MediaIntentReceiver.ACTION_FORWARD) || strQLLw0g.equals(MediaIntentReceiver.ACTION_REWIND) || strQLLw0g.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || strQLLw0g.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                mY3jRIvfTYNl = ivfTYNl(notificationAction.qLLw0g());
            } else {
                Intent intent = new Intent(notificationAction.qLLw0g());
                intent.setComponent(this.vo5p9AUA);
                mY3jRIvfTYNl = new O5Z56VT6.MY3jR.C2369MY3jR(notificationAction.yxejkub(), notificationAction.q1ORKN(), AliKj1I.aXYSYCVY(this, 0, intent, AliKj1I.eszJ2B0a)).eszJ2B0a();
            }
            if (mY3jRIvfTYNl != null) {
                this.zYD7SXW6.add(mY3jRIvfTYNl);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    public final O5Z56VT6.MY3jR ivfTYNl(String str) {
        byte b10;
        int iVY04b;
        int iMVyDwN;
        switch (str) {
            case "com.google.android.gms.cast.framework.action.REWIND":
                b10 = 4;
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_NEXT":
                b10 = 1;
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_PREV":
                b10 = 2;
                break;
            case "com.google.android.gms.cast.framework.action.STOP_CASTING":
                b10 = 5;
                break;
            case "com.google.android.gms.cast.framework.action.DISCONNECT":
                b10 = 6;
                break;
            case "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK":
                b10 = 0;
                break;
            case "com.google.android.gms.cast.framework.action.FORWARD":
                b10 = 3;
                break;
            default:
                b10 = -1;
                break;
        }
        PendingIntent pendingIntentAXYSYCVY = null;
        switch (b10) {
            case 0:
                AXWzg4r aXWzg4r = this.i2VlO;
                int i10 = aXWzg4r.eLbhX59K;
                boolean z10 = aXWzg4r.aXYSYCVY;
                if (i10 == 2) {
                    iVY04b = this.njNibPNp.b1ka9();
                    iMVyDwN = this.njNibPNp.smw6jwGK();
                } else {
                    iVY04b = this.njNibPNp.vY04b();
                    iMVyDwN = this.njNibPNp.mVyDwN();
                }
                if (!z10) {
                    iVY04b = this.njNibPNp.mtvoSHYx();
                }
                if (!z10) {
                    iMVyDwN = this.njNibPNp.qIyFhFZs();
                }
                Intent intent = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                intent.setComponent(this.vo5p9AUA);
                return new O5Z56VT6.MY3jR.C2369MY3jR(iVY04b, this.dNE3s.getString(iMVyDwN), AliKj1I.aXYSYCVY(this, 0, intent, AliKj1I.eszJ2B0a)).eszJ2B0a();
            case 1:
                if (this.i2VlO.osx7Pl0E) {
                    Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                    intent2.setComponent(this.vo5p9AUA);
                    pendingIntentAXYSYCVY = AliKj1I.aXYSYCVY(this, 0, intent2, AliKj1I.eszJ2B0a);
                }
                return new O5Z56VT6.MY3jR.C2369MY3jR(this.njNibPNp.sjlceay(), this.dNE3s.getString(this.njNibPNp.ahGz5t()), pendingIntentAXYSYCVY).eszJ2B0a();
            case 2:
                if (this.i2VlO.dUI84) {
                    Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                    intent3.setComponent(this.vo5p9AUA);
                    pendingIntentAXYSYCVY = AliKj1I.aXYSYCVY(this, 0, intent3, AliKj1I.eszJ2B0a);
                }
                return new O5Z56VT6.MY3jR.C2369MY3jR(this.njNibPNp.c8t6q(), this.dNE3s.getString(this.njNibPNp.sisiEl()), pendingIntentAXYSYCVY).eszJ2B0a();
            case 3:
                long j10 = this.fdmP9GD;
                Intent intent4 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                intent4.setComponent(this.vo5p9AUA);
                intent4.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j10);
                PendingIntent pendingIntentAXYSYCVY2 = AliKj1I.aXYSYCVY(this, 0, intent4, AliKj1I.eszJ2B0a | 134217728);
                int iAB0u11 = this.njNibPNp.aB0u11();
                int iUm2Aw = this.njNibPNp.um2Aw();
                if (j10 == 10000) {
                    iAB0u11 = this.njNibPNp.fIz14cTt();
                    iUm2Aw = this.njNibPNp.sgsBv();
                } else if (j10 == 30000) {
                    iAB0u11 = this.njNibPNp.zlPyDfl();
                    iUm2Aw = this.njNibPNp.l7N8t();
                }
                return new O5Z56VT6.MY3jR.C2369MY3jR(iAB0u11, this.dNE3s.getString(iUm2Aw), pendingIntentAXYSYCVY2).eszJ2B0a();
            case 4:
                long j11 = this.fdmP9GD;
                Intent intent5 = new Intent(MediaIntentReceiver.ACTION_REWIND);
                intent5.setComponent(this.vo5p9AUA);
                intent5.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j11);
                PendingIntent pendingIntentAXYSYCVY3 = AliKj1I.aXYSYCVY(this, 0, intent5, AliKj1I.eszJ2B0a | 134217728);
                int iM9CVKvQy = this.njNibPNp.m9CVKvQy();
                int iCC1u7 = this.njNibPNp.cC1u7();
                if (j11 == 10000) {
                    iM9CVKvQy = this.njNibPNp.hLnhOuCL();
                    iCC1u7 = this.njNibPNp.bxY7oY();
                } else if (j11 == 30000) {
                    iM9CVKvQy = this.njNibPNp.kD6QDVn();
                    iCC1u7 = this.njNibPNp.vvJ24K();
                }
                return new O5Z56VT6.MY3jR.C2369MY3jR(iM9CVKvQy, this.dNE3s.getString(iCC1u7), pendingIntentAXYSYCVY3).eszJ2B0a();
            case 5:
                Intent intent6 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                intent6.setComponent(this.vo5p9AUA);
                return new O5Z56VT6.MY3jR.C2369MY3jR(this.njNibPNp.egsKh(), this.dNE3s.getString(this.njNibPNp.ewis9()), AliKj1I.aXYSYCVY(this, 0, intent6, AliKj1I.eszJ2B0a)).eszJ2B0a();
            case 6:
                Intent intent7 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                intent7.setComponent(this.vo5p9AUA);
                return new O5Z56VT6.MY3jR.C2369MY3jR(this.njNibPNp.egsKh(), this.dNE3s.getString(this.njNibPNp.ewis9(), ""), AliKj1I.aXYSYCVY(this, 0, intent7, AliKj1I.eszJ2B0a)).eszJ2B0a();
            default:
                sRtu3PUY.eLbhX59K("Action: %s is not a pre-defined action.", str);
                return null;
        }
    }

    public final void oZ7qYn() {
        this.zYD7SXW6 = new ArrayList();
        Iterator it2 = this.njNibPNp.qLLw0g().iterator();
        while (it2.hasNext()) {
            O5Z56VT6.MY3jR mY3jRIvfTYNl = ivfTYNl((String) it2.next());
            if (mY3jRIvfTYNl != null) {
                this.zYD7SXW6.add(mY3jRIvfTYNl);
            }
        }
        this.xINpNt2d = (int[]) this.njNibPNp.yxejkub().clone();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.ca3iT = (NotificationManager) getSystemService("notification");
        MY3jR mY3jRELbhX59K = MY3jR.eLbhX59K(this);
        this.xnFvJEz = mY3jRELbhX59K;
        CastMediaOptions castMediaOptions = (CastMediaOptions) VVpVRy.uTIfLNK0(mY3jRELbhX59K.eszJ2B0a().qLLw0g());
        this.njNibPNp = (NotificationOptions) VVpVRy.uTIfLNK0(castMediaOptions.fIz14cTt());
        castMediaOptions.q1ORKN();
        this.dNE3s = getResources();
        this.vo5p9AUA = new ComponentName(getApplicationContext(), castMediaOptions.yxejkub());
        if (TextUtils.isEmpty(this.njNibPNp.mVdmkF())) {
            this.gmzPK = null;
        } else {
            this.gmzPK = new ComponentName(getApplicationContext(), this.njNibPNp.mVdmkF());
        }
        this.fdmP9GD = this.njNibPNp.mam7B();
        int dimensionPixelSize = this.dNE3s.getDimensionPixelSize(this.njNibPNp.p9kPGd());
        this.pz7TsV = new ImageHints(1, dimensionPixelSize, dimensionPixelSize);
        this.vskcqLTQ = new tawlm.AAnYcst(getApplicationContext(), this.pz7TsV);
        ComponentName componentName = this.gmzPK;
        if (componentName != null) {
            registerReceiver(this.cOkM2, new IntentFilter(componentName.flattenToString()));
        }
        if (an89d.U080F.zPJpxWz()) {
            NotificationChannel notificationChannelEszJ2B0a = W7Cnq5.eszJ2B0a("cast_media_notification", "Cast", 2);
            notificationChannelEszJ2B0a.setShowBadge(false);
            this.ca3iT.createNotificationChannel(notificationChannelEszJ2B0a);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        tawlm.AAnYcst aAnYcst = this.vskcqLTQ;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
        if (this.gmzPK != null) {
            try {
                unregisterReceiver(this.cOkM2);
            } catch (IllegalArgumentException e10) {
                sRtu3PUY.zDWsfFRp(e10, "Unregistering trampoline BroadcastReceiver failed", new Object[0]);
            }
        }
        ytgMq = null;
        this.ca3iT.cancel(1);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, final int i11) {
        AXWzg4r aXWzg4r;
        MediaInfo mediaInfo = (MediaInfo) VVpVRy.uTIfLNK0((MediaInfo) intent.getParcelableExtra("extra_media_info"));
        MediaMetadata mediaMetadata = (MediaMetadata) VVpVRy.uTIfLNK0(mediaInfo.hLnhOuCL());
        AXWzg4r aXWzg4r2 = new AXWzg4r(intent.getIntExtra("extra_remote_media_client_player_state", 0) == 2, mediaInfo.sjlceay(), mediaMetadata.egsKh("com.google.android.gms.cast.metadata.TITLE"), ((CastDevice) VVpVRy.uTIfLNK0((CastDevice) intent.getParcelableExtra("extra_cast_device"))).yxejkub(), (MediaSessionCompat.Token) intent.getParcelableExtra("extra_media_session_token"), intent.getBooleanExtra("extra_can_skip_next", false), intent.getBooleanExtra("extra_can_skip_prev", false));
        if (intent.getBooleanExtra("extra_media_notification_force_update", false) || (aXWzg4r = this.i2VlO) == null || aXWzg4r2.aXYSYCVY != aXWzg4r.aXYSYCVY || aXWzg4r2.eLbhX59K != aXWzg4r.eLbhX59K || !mo6arccs.MY3jR.osx7Pl0E(aXWzg4r2.zDWsfFRp, aXWzg4r.zDWsfFRp) || !mo6arccs.MY3jR.osx7Pl0E(aXWzg4r2.ivfTYNl, aXWzg4r.ivfTYNl) || aXWzg4r2.osx7Pl0E != aXWzg4r.osx7Pl0E || aXWzg4r2.dUI84 != aXWzg4r.dUI84) {
            this.i2VlO = aXWzg4r2;
            rjljd6i();
        }
        JmXmcSi jmXmcSi = new JmXmcSi(mediaMetadata.zlPyDfl() ? (WebImage) mediaMetadata.q1ORKN().get(0) : null);
        JmXmcSi jmXmcSi2 = this.zigsCJW;
        if (jmXmcSi2 == null || !mo6arccs.MY3jR.osx7Pl0E(jmXmcSi.eszJ2B0a, jmXmcSi2.eszJ2B0a)) {
            this.vskcqLTQ.eLbhX59K(new uted8rvi.O5Z56VT6(this, jmXmcSi));
            this.vskcqLTQ.zDWsfFRp(jmXmcSi.eszJ2B0a);
        }
        startForeground(1, this.bBHqyf);
        ytgMq = new Runnable() { // from class: uted8rvi.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.stopSelf(i11);
            }
        };
        return 2;
    }

    public final void rjljd6i() {
        if (this.i2VlO == null) {
            return;
        }
        JmXmcSi jmXmcSi = this.zigsCJW;
        PendingIntent pendingIntentAXYSYCVY = null;
        O5Z56VT6.N1vNRFSd n1vNRFSdYdGaB1bU = new O5Z56VT6.N1vNRFSd(this, "cast_media_notification").c1pvtY(jmXmcSi == null ? null : jmXmcSi.aXYSYCVY).z3luKc(this.njNibPNp.rJf1uA1G()).yxejkub(this.i2VlO.zDWsfFRp).uYRSwDm(this.dNE3s.getString(this.njNibPNp.q1ORKN(), this.i2VlO.ivfTYNl)).nyeBEo(true).gA0EO(false).ydGaB1bU(1);
        ComponentName componentName = this.gmzPK;
        if (componentName != null) {
            Intent intent = new Intent();
            intent.putExtra("targetActivity", componentName);
            intent.setAction(componentName.flattenToString());
            pendingIntentAXYSYCVY = AliKj1I.aXYSYCVY(this, 1, intent, AliKj1I.eszJ2B0a | 134217728);
        }
        if (pendingIntentAXYSYCVY != null) {
            n1vNRFSdYdGaB1bU.uTIfLNK0(pendingIntentAXYSYCVY);
        }
        U080F u080fZiEMq = this.njNibPNp.ziEMq();
        if (u080fZiEMq != null) {
            sRtu3PUY.ivfTYNl("actionsProvider != null", new Object[0]);
            dUI84(u080fZiEMq);
        } else {
            sRtu3PUY.ivfTYNl("actionsProvider == null", new Object[0]);
            oZ7qYn();
        }
        Iterator it2 = this.zYD7SXW6.iterator();
        while (it2.hasNext()) {
            n1vNRFSdYdGaB1bU.aXYSYCVY((O5Z56VT6.MY3jR) it2.next());
        }
        qyrl36.AAnYcst aAnYcst = new qyrl36.AAnYcst();
        int[] iArr = this.xINpNt2d;
        if (iArr != null) {
            aAnYcst.rjljd6i(iArr);
        }
        MediaSessionCompat.Token token = this.i2VlO.eszJ2B0a;
        if (token != null) {
            aAnYcst.oZ7qYn(token);
        }
        n1vNRFSdYdGaB1bU.ceTXybVl(aAnYcst);
        Notification notificationELbhX59K = n1vNRFSdYdGaB1bU.eLbhX59K();
        this.bBHqyf = notificationELbhX59K;
        startForeground(1, notificationELbhX59K);
    }

    public static List osx7Pl0E(U080F u080f) {
        try {
            return u080f.zDWsfFRp();
        } catch (RemoteException e10) {
            sRtu3PUY.zDWsfFRp(e10, "Unable to call %s on %s.", lkIInf.WHcrMH, U080F.class.getSimpleName());
            return null;
        }
    }
}
