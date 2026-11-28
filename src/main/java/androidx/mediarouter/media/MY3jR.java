package androidx.mediarouter.media;

import android.content.Context;
import android.content.Intent;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.MediaRouter2$TransferCallback;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import jjxrs.CPitRVD;
import jjxrs.Jg4Z0Io9;
import jjxrs.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends androidx.mediarouter.media.LNd998w {
    public static final boolean qLTwSRg = Log.isLoggable("MR2Provider", 3);
    public final MediaRouter2$TransferCallback bBHqyf;
    public final Handler cOkM2;
    public final MediaRouter2$RouteCallback ca3iT;
    public final MediaRouter2 dNE3s;
    public final AbstractC0627MY3jR i2VlO;
    public Map lw3QOa;
    public final Executor sRtu3PUY;
    public final MediaRouter2$ControllerCallback xnFvJEz;
    public List ytgMq;
    public final Map zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends MediaRouter2$ControllerCallback {
        public AAnYcst() {
        }

        public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
            MY3jR.this.gA0EO(routingController);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends androidx.mediarouter.media.LNd998w.N1vNRFSd {
        public final RFQ3AA8 aXYSYCVY;
        public final String eszJ2B0a;

        public LNd998w(String str, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void dUI84(int i10) {
            RFQ3AA8 rfq3aa8;
            String str = this.eszJ2B0a;
            if (str == null || (rfq3aa8 = this.aXYSYCVY) == null) {
                return;
            }
            rfq3aa8.oyaOvpOs(str, i10);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void zPJpxWz(int i10) {
            RFQ3AA8 rfq3aa8;
            String str = this.eszJ2B0a;
            if (str == null || (rfq3aa8 = this.aXYSYCVY) == null) {
                return;
            }
            rfq3aa8.n84TFkA9(str, i10);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.media.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC0627MY3jR {
        public abstract void aXYSYCVY(int i10);

        public abstract void eLbhX59K(String str, int i10);

        public abstract void eszJ2B0a(androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends MediaRouter2$RouteCallback {
        public N1vNRFSd() {
        }

        public void onRoutesAdded(List list) {
            MY3jR.this.jdF33N();
        }

        public void onRoutesChanged(List list) {
            MY3jR.this.jdF33N();
        }

        public void onRoutesRemoved(List list) {
            MY3jR.this.jdF33N();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends androidx.mediarouter.media.LNd998w.AAnYcst {
        public final MediaRouter2.RoutingController dUI84;
        public final Messenger oZ7qYn;
        public final String osx7Pl0E;
        public final Handler qLLw0g;
        public final Messenger rjljd6i;
        public final SparseArray zPJpxWz = new SparseArray();
        public AtomicInteger q1ORKN = new AtomicInteger(1);
        public final Runnable uTIfLNK0 = new Runnable() { // from class: jjxrs.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.uYRSwDm = -1;
            }
        };
        public int uYRSwDm = -1;

        /* JADX INFO: renamed from: androidx.mediarouter.media.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class HandlerC0628MY3jR extends Handler {
            public HandlerC0628MY3jR() {
                super(Looper.getMainLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i10 = message.what;
                int i11 = message.arg1;
                Object obj = message.obj;
                Bundle bundlePeekData = message.peekData();
                W7Cnq5.LNd998w lNd998w = (W7Cnq5.LNd998w) RFQ3AA8.this.zPJpxWz.get(i11);
                if (lNd998w == null) {
                    return;
                }
                RFQ3AA8.this.zPJpxWz.remove(i11);
                if (i10 == 3) {
                    lNd998w.aXYSYCVY((Bundle) obj);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    lNd998w.eszJ2B0a(bundlePeekData == null ? null : bundlePeekData.getString(AddMoneyConstants.THIRD_PARTY_ERROR), (Bundle) obj);
                }
            }
        }

        public RFQ3AA8(MediaRouter2.RoutingController routingController, String str) {
            this.dUI84 = routingController;
            this.osx7Pl0E = str;
            Messenger messengerETQUrp = MY3jR.eTQUrp(routingController);
            this.oZ7qYn = messengerETQUrp;
            this.rjljd6i = messengerETQUrp == null ? null : new Messenger(new HandlerC0628MY3jR());
            this.qLLw0g = new Handler(Looper.getMainLooper());
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void dUI84(int i10) {
            MediaRouter2.RoutingController routingController = this.dUI84;
            if (routingController == null) {
                return;
            }
            routingController.setVolume(i10);
            this.uYRSwDm = i10;
            rtsRj();
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void ivfTYNl() {
            this.dUI84.release();
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void mTWLV(List list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            MediaRoute2Info mediaRoute2InfoNyeBEo = MY3jR.this.nyeBEo((String) list.get(0));
            if (mediaRoute2InfoNyeBEo == null) {
                return;
            }
            MY3jR.this.dNE3s.transferTo(mediaRoute2InfoNyeBEo);
        }

        public void n84TFkA9(String str, int i10) {
            int andIncrement = this.q1ORKN.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 8;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i10);
            bundle.putString("routeId", str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.rjljd6i;
            try {
                this.oZ7qYn.send(messageObtain);
            } catch (DeadObjectException | RemoteException unused) {
            }
        }

        public void oyaOvpOs(String str, int i10) {
            int andIncrement = this.q1ORKN.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 7;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i10);
            bundle.putString("routeId", str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.rjljd6i;
            try {
                this.oZ7qYn.send(messageObtain);
            } catch (DeadObjectException | RemoteException unused) {
            }
        }

        public final void rtsRj() {
            this.qLLw0g.removeCallbacks(this.uTIfLNK0);
            this.qLLw0g.postDelayed(this.uTIfLNK0, 1000L);
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void uYRSwDm(String str) {
            MediaRoute2Info mediaRoute2InfoNyeBEo;
            if (str == null || str.isEmpty() || (mediaRoute2InfoNyeBEo = MY3jR.this.nyeBEo(str)) == null) {
                return;
            }
            this.dUI84.selectRoute(mediaRoute2InfoNyeBEo);
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void yxejkub(String str) {
            MediaRoute2Info mediaRoute2InfoNyeBEo;
            if (str == null || str.isEmpty() || (mediaRoute2InfoNyeBEo = MY3jR.this.nyeBEo(str)) == null) {
                return;
            }
            this.dUI84.deselectRoute(mediaRoute2InfoNyeBEo);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public boolean zDWsfFRp(Intent intent, W7Cnq5.LNd998w lNd998w) {
            MediaRouter2.RoutingController routingController = this.dUI84;
            if (routingController != null && !routingController.isReleased() && this.oZ7qYn != null) {
                int andIncrement = this.q1ORKN.getAndIncrement();
                Message messageObtain = Message.obtain();
                messageObtain.what = 9;
                messageObtain.arg1 = andIncrement;
                messageObtain.obj = intent;
                messageObtain.replyTo = this.rjljd6i;
                try {
                    this.oZ7qYn.send(messageObtain);
                    if (lNd998w == null) {
                        return true;
                    }
                    this.zPJpxWz.put(andIncrement, lNd998w);
                    return true;
                } catch (DeadObjectException | RemoteException unused) {
                }
            }
            return false;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void zPJpxWz(int i10) {
            MediaRouter2.RoutingController routingController = this.dUI84;
            if (routingController == null) {
                return;
            }
            int volume = this.uYRSwDm;
            if (volume < 0) {
                volume = routingController.getVolume();
            }
            int iMax = Math.max(0, Math.min(volume + i10, this.dUI84.getVolumeMax()));
            this.uYRSwDm = iMax;
            this.dUI84.setVolume(iMax);
            rtsRj();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends MediaRouter2$TransferCallback {
        public XbU7b() {
        }

        public void onStop(MediaRouter2.RoutingController routingController) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) MY3jR.this.zigsCJW.remove(routingController);
            if (n1vNRFSd != null) {
                MY3jR.this.i2VlO.eszJ2B0a(n1vNRFSd);
            } else {
                Objects.toString(routingController);
            }
        }

        public void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
            MY3jR.this.zigsCJW.remove(routingController);
            if (routingController2 == MY3jR.this.dNE3s.getSystemController()) {
                MY3jR.this.i2VlO.aXYSYCVY(3);
                return;
            }
            List selectedRoutes = routingController2.getSelectedRoutes();
            if (selectedRoutes.isEmpty()) {
                return;
            }
            String id2 = jjxrs.AAnYcst.eszJ2B0a(selectedRoutes.get(0)).getId();
            MY3jR.this.zigsCJW.put(routingController2, MY3jR.this.new RFQ3AA8(routingController2, id2));
            MY3jR.this.i2VlO.eLbhX59K(id2, 3);
            MY3jR.this.gA0EO(routingController2);
        }

        public void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
            Objects.toString(mediaRoute2Info);
        }
    }

    public MY3jR(Context context, AbstractC0627MY3jR abstractC0627MY3jR) {
        super(context);
        this.zigsCJW = new ArrayMap();
        this.ca3iT = new N1vNRFSd();
        this.bBHqyf = new XbU7b();
        this.xnFvJEz = new AAnYcst();
        this.ytgMq = new ArrayList();
        this.lw3QOa = new ArrayMap();
        this.dNE3s = MediaRouter2.getInstance(context);
        this.i2VlO = abstractC0627MY3jR;
        Handler handler = new Handler(Looper.getMainLooper());
        this.cOkM2 = handler;
        Objects.requireNonNull(handler);
        this.sRtu3PUY = new Jg4Z0Io9(handler);
    }

    public static Messenger eTQUrp(MediaRouter2.RoutingController routingController) {
        Bundle controlHints;
        if (routingController == null || (controlHints = routingController.getControlHints()) == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static /* synthetic */ boolean mK94T(MediaRoute2Info mediaRoute2Info) {
        return !mediaRoute2Info.isSystemRoute();
    }

    public static String wtGiK9b(androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd) {
        MediaRouter2.RoutingController routingController;
        if ((n1vNRFSd instanceof RFQ3AA8) && (routingController = ((RFQ3AA8) n1vNRFSd).dUI84) != null) {
            return routingController.getId();
        }
        return null;
    }

    public void fk0tr(String str) {
        MediaRoute2Info mediaRoute2InfoNyeBEo = nyeBEo(str);
        if (mediaRoute2InfoNyeBEo == null) {
            return;
        }
        this.dNE3s.transferTo(mediaRoute2InfoNyeBEo);
    }

    public void gA0EO(MediaRouter2.RoutingController routingController) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zigsCJW.get(routingController);
        if (rfq3aa8 == null) {
            Objects.toString(routingController);
            return;
        }
        List listEszJ2B0a = GU39Hcg.eszJ2B0a(routingController.getSelectedRoutes());
        androidx.mediarouter.media.RFQ3AA8 rfq3aa8Osx7Pl0E = GU39Hcg.osx7Pl0E(jjxrs.AAnYcst.eszJ2B0a(routingController.getSelectedRoutes().get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = uYRSwDm().getString(o27dfwyf.JQAVH.mr_dialog_default_group_name);
        androidx.mediarouter.media.RFQ3AA8 rfq3aa8IvfTYNl = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    rfq3aa8IvfTYNl = androidx.mediarouter.media.RFQ3AA8.ivfTYNl(bundle);
                }
            } catch (Exception unused) {
            }
        }
        if (rfq3aa8IvfTYNl == null) {
            rfq3aa8IvfTYNl = new androidx.mediarouter.media.RFQ3AA8.MY3jR(routingController.getId(), string).dUI84(2).mTWLV(1).jAM6dcNA(routingController.getVolume()).oyaOvpOs(routingController.getVolumeMax()).rtsRj(routingController.getVolumeHandling()).aXYSYCVY(rfq3aa8Osx7Pl0E.dUI84()).zDWsfFRp(listEszJ2B0a).ivfTYNl();
        }
        List listEszJ2B0a2 = GU39Hcg.eszJ2B0a(routingController.getSelectableRoutes());
        List listEszJ2B0a3 = GU39Hcg.eszJ2B0a(routingController.getDeselectableRoutes());
        androidx.mediarouter.media.N1vNRFSd n1vNRFSdYxejkub = yxejkub();
        if (n1vNRFSdYxejkub == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<androidx.mediarouter.media.RFQ3AA8> listELbhX59K = n1vNRFSdYxejkub.eLbhX59K();
        if (!listELbhX59K.isEmpty()) {
            for (androidx.mediarouter.media.RFQ3AA8 rfq3aa9 : listELbhX59K) {
                String strUTIfLNK0 = rfq3aa9.uTIfLNK0();
                arrayList.add(new androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8.MY3jR(rfq3aa9).ivfTYNl(listEszJ2B0a.contains(strUTIfLNK0) ? 3 : 1).aXYSYCVY(listEszJ2B0a2.contains(strUTIfLNK0)).zDWsfFRp(listEszJ2B0a3.contains(strUTIfLNK0)).eLbhX59K(true).eszJ2B0a());
            }
        }
        rfq3aa8.uTIfLNK0(rfq3aa8IvfTYNl, arrayList);
    }

    @Override // androidx.mediarouter.media.LNd998w
    public androidx.mediarouter.media.LNd998w.AAnYcst jAM6dcNA(String str) {
        Iterator it2 = this.zigsCJW.entrySet().iterator();
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) ((Map.Entry) it2.next()).getValue();
            if (TextUtils.equals(str, rfq3aa8.osx7Pl0E)) {
                return rfq3aa8;
            }
        }
        return null;
    }

    public void jdF33N() {
        List list = (List) this.dNE3s.getRoutes().stream().distinct().filter(new Predicate() { // from class: jjxrs.XR9Xco
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return androidx.mediarouter.media.MY3jR.mK94T((MediaRoute2Info) obj);
            }
        }).collect(Collectors.toList());
        if (list.equals(this.ytgMq)) {
            return;
        }
        this.ytgMq = list;
        this.lw3QOa.clear();
        Iterator it2 = this.ytgMq.iterator();
        while (it2.hasNext()) {
            MediaRoute2Info mediaRoute2InfoEszJ2B0a = jjxrs.AAnYcst.eszJ2B0a(it2.next());
            Bundle extras = mediaRoute2InfoEszJ2B0a.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Objects.toString(mediaRoute2InfoEszJ2B0a);
            } else {
                this.lw3QOa.put(mediaRoute2InfoEszJ2B0a.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        sMxPLer(new androidx.mediarouter.media.N1vNRFSd.MY3jR().ivfTYNl(true).aXYSYCVY((List) this.ytgMq.stream().map(new Function() { // from class: jjxrs.H8UuVVi
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return androidx.mediarouter.media.GU39Hcg.osx7Pl0E((MediaRoute2Info) obj);
            }
        }).filter(new LksRT6()).collect(Collectors.toList())).eLbhX59K());
    }

    @Override // androidx.mediarouter.media.LNd998w
    public void n84TFkA9(CPitRVD cPitRVD) {
        if (W7Cnq5.dUI84() <= 0) {
            this.dNE3s.unregisterRouteCallback(this.ca3iT);
            this.dNE3s.unregisterTransferCallback(this.bBHqyf);
            this.dNE3s.unregisterControllerCallback(this.xnFvJEz);
        } else {
            this.dNE3s.registerRouteCallback(this.sRtu3PUY, this.ca3iT, GU39Hcg.eLbhX59K(z3luKc(cPitRVD, W7Cnq5.yxejkub())));
            this.dNE3s.registerTransferCallback(this.sRtu3PUY, this.bBHqyf);
            this.dNE3s.registerControllerCallback(this.sRtu3PUY, this.xnFvJEz);
        }
    }

    public MediaRoute2Info nyeBEo(String str) {
        if (str == null) {
            return null;
        }
        Iterator it2 = this.ytgMq.iterator();
        while (it2.hasNext()) {
            MediaRoute2Info mediaRoute2InfoEszJ2B0a = jjxrs.AAnYcst.eszJ2B0a(it2.next());
            if (TextUtils.equals(mediaRoute2InfoEszJ2B0a.getId(), str)) {
                return mediaRoute2InfoEszJ2B0a;
            }
        }
        return null;
    }

    @Override // androidx.mediarouter.media.LNd998w
    public androidx.mediarouter.media.LNd998w.N1vNRFSd oyaOvpOs(String str, String str2) {
        String str3 = (String) this.lw3QOa.get(str);
        for (RFQ3AA8 rfq3aa8 : this.zigsCJW.values()) {
            if (TextUtils.equals(str2, rfq3aa8.dUI84.getId())) {
                return new LNd998w(str3, rfq3aa8);
            }
        }
        return new LNd998w(str3, null);
    }

    @Override // androidx.mediarouter.media.LNd998w
    public androidx.mediarouter.media.LNd998w.N1vNRFSd rtsRj(String str) {
        return new LNd998w((String) this.lw3QOa.get(str), null);
    }

    public final CPitRVD z3luKc(CPitRVD cPitRVD, boolean z10) {
        if (cPitRVD == null) {
            cPitRVD = new CPitRVD(androidx.mediarouter.media.XbU7b.eLbhX59K, false);
        }
        List listIvfTYNl = cPitRVD.zDWsfFRp().ivfTYNl();
        if (!z10) {
            listIvfTYNl.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!listIvfTYNl.contains("android.media.intent.category.LIVE_AUDIO")) {
            listIvfTYNl.add("android.media.intent.category.LIVE_AUDIO");
        }
        return new CPitRVD(new androidx.mediarouter.media.XbU7b.MY3jR().eszJ2B0a(listIvfTYNl).zDWsfFRp(), cPitRVD.ivfTYNl());
    }
}
