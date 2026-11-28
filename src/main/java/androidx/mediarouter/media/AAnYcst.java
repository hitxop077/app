package androidx.mediarouter.media;

import android.content.Context;
import android.content.Intent;
import android.media.MediaRoute2ProviderService;
import android.media.RouteDiscoveryPreference;
import android.media.RoutingSessionInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import jjxrs.AfGFIA;
import jjxrs.CPitRVD;
import jjxrs.LksRT6;
import jjxrs.VX4rr;
import jjxrs.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends MediaRoute2ProviderService {
    public static final boolean fdmP9GD = Log.isLoggable("MR2ProviderService", 3);
    public final MediaRouteProviderService.AAnYcst vo5p9AUA;
    public volatile N1vNRFSd xINpNt2d;
    public final Object njNibPNp = new Object();
    public final Map gmzPK = new androidx.collection.MY3jR();
    public final SparseArray zYD7SXW6 = new SparseArray();

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w {
        public final androidx.mediarouter.media.LNd998w.AAnYcst aXYSYCVY;
        public boolean dUI84;
        public final long eLbhX59K;
        public final Map eszJ2B0a;
        public final WeakReference ivfTYNl;
        public RoutingSessionInfo oZ7qYn;
        public boolean osx7Pl0E;
        public String rjljd6i;
        public final int zDWsfFRp;
        public String zPJpxWz;

        public LNd998w(AAnYcst aAnYcst, androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst2, long j10, int i10) {
            this(aAnYcst2, j10, i10, null);
        }

        public int aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final boolean dUI84(String str) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.eszJ2B0a.remove(str);
            if (n1vNRFSd == null) {
                return false;
            }
            n1vNRFSd.rjljd6i(0);
            n1vNRFSd.ivfTYNl();
            return true;
        }

        public androidx.mediarouter.media.LNd998w.AAnYcst eLbhX59K() {
            return this.aXYSYCVY;
        }

        public androidx.mediarouter.media.LNd998w.N1vNRFSd eszJ2B0a(String str) {
            MediaRouteProviderService.AAnYcst.MY3jR mY3jR = (MediaRouteProviderService.AAnYcst.MY3jR) this.ivfTYNl.get();
            return mY3jR != null ? mY3jR.uYRSwDm(str) : (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.eszJ2B0a.get(str);
        }

        public final void ivfTYNl() {
            if (this.osx7Pl0E) {
                return;
            }
            this.osx7Pl0E = true;
            AAnYcst.this.notifySessionCreated(this.eLbhX59K, this.oZ7qYn);
        }

        public void oZ7qYn(RoutingSessionInfo routingSessionInfo) {
            if (this.oZ7qYn != null) {
                return;
            }
            Messenger messenger = new Messenger(new RFQ3AA8(AAnYcst.this, this.rjljd6i));
            RoutingSessionInfo.Builder builderEszJ2B0a = VX4rr.eszJ2B0a(routingSessionInfo);
            Bundle bundle = new Bundle();
            bundle.putParcelable("androidx.mediarouter.media.KEY_MESSENGER", messenger);
            bundle.putString("androidx.mediarouter.media.KEY_SESSION_NAME", routingSessionInfo.getName() != null ? routingSessionInfo.getName().toString() : null);
            this.oZ7qYn = builderEszJ2B0a.setControlHints(bundle).build();
        }

        public void osx7Pl0E(boolean z10) {
            MediaRouteProviderService.AAnYcst.MY3jR mY3jR;
            if (this.dUI84) {
                return;
            }
            if ((this.zDWsfFRp & 3) == 3) {
                rjljd6i(null, this.oZ7qYn, null);
            }
            if (z10) {
                this.aXYSYCVY.rjljd6i(2);
                this.aXYSYCVY.ivfTYNl();
                if ((this.zDWsfFRp & 1) == 0 && (mY3jR = (MediaRouteProviderService.AAnYcst.MY3jR) this.ivfTYNl.get()) != null) {
                    androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
                    if (n1vNRFSd instanceof C0622AAnYcst) {
                        n1vNRFSd = ((C0622AAnYcst) n1vNRFSd).dUI84;
                    }
                    mY3jR.mTWLV(n1vNRFSd, this.zPJpxWz);
                }
            }
            this.dUI84 = true;
            AAnYcst.this.notifySessionReleased(this.rjljd6i);
        }

        public void rjljd6i(String str, RoutingSessionInfo routingSessionInfo, RoutingSessionInfo routingSessionInfo2) {
            List<String> selectedRoutes = routingSessionInfo == null ? Collections.EMPTY_LIST : routingSessionInfo.getSelectedRoutes();
            List<String> selectedRoutes2 = routingSessionInfo2 == null ? Collections.EMPTY_LIST : routingSessionInfo2.getSelectedRoutes();
            for (String str2 : selectedRoutes2) {
                if (eszJ2B0a(str2) == null) {
                    zDWsfFRp(str2, str).osx7Pl0E();
                }
            }
            for (String str3 : selectedRoutes) {
                if (!selectedRoutes2.contains(str3)) {
                    dUI84(str3);
                }
            }
        }

        public final androidx.mediarouter.media.LNd998w.N1vNRFSd zDWsfFRp(String str, String str2) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.eszJ2B0a.get(str);
            if (n1vNRFSd != null) {
                return n1vNRFSd;
            }
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdRtsRj = str2 == null ? AAnYcst.this.rjljd6i().rtsRj(str) : AAnYcst.this.rjljd6i().oyaOvpOs(str, str2);
            if (n1vNRFSdRtsRj != null) {
                this.eszJ2B0a.put(str, n1vNRFSdRtsRj);
            }
            return n1vNRFSdRtsRj;
        }

        public void zPJpxWz(androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
            RoutingSessionInfo routingSessionInfo = this.oZ7qYn;
            if (routingSessionInfo == null) {
                return;
            }
            if (rfq3aa8 != null && !rfq3aa8.c1pvtY()) {
                AAnYcst.this.onReleaseSession(0L, this.rjljd6i);
                return;
            }
            RoutingSessionInfo.Builder builderEszJ2B0a = VX4rr.eszJ2B0a(routingSessionInfo);
            if (rfq3aa8 != null) {
                this.zPJpxWz = rfq3aa8.uTIfLNK0();
                builderEszJ2B0a.setName(rfq3aa8.mTWLV()).setVolume(rfq3aa8.n84TFkA9()).setVolumeMax(rfq3aa8.sMxPLer()).setVolumeHandling(rfq3aa8.bsO5Vo());
                Bundle controlHints = routingSessionInfo.getControlHints();
                if (controlHints == null) {
                    controlHints = new Bundle();
                }
                controlHints.putString("androidx.mediarouter.media.KEY_SESSION_NAME", rfq3aa8.mTWLV());
                controlHints.putBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE", rfq3aa8.eszJ2B0a());
                builderEszJ2B0a.setControlHints(controlHints);
            }
            this.oZ7qYn = builderEszJ2B0a.build();
            if (collection != null && !collection.isEmpty()) {
                builderEszJ2B0a.clearSelectedRoutes();
                builderEszJ2B0a.clearSelectableRoutes();
                builderEszJ2B0a.clearDeselectableRoutes();
                builderEszJ2B0a.clearTransferableRoutes();
                Iterator it2 = collection.iterator();
                boolean z10 = false;
                while (it2.hasNext()) {
                    androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa9 = (androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8) it2.next();
                    String strUTIfLNK0 = rfq3aa9.aXYSYCVY().uTIfLNK0();
                    int i10 = rfq3aa9.aXYSYCVY;
                    if (i10 == 2 || i10 == 3) {
                        builderEszJ2B0a.addSelectedRoute(strUTIfLNK0);
                        z10 = true;
                    }
                    if (rfq3aa9.zDWsfFRp()) {
                        builderEszJ2B0a.addSelectableRoute(strUTIfLNK0);
                    }
                    if (rfq3aa9.osx7Pl0E()) {
                        builderEszJ2B0a.addDeselectableRoute(strUTIfLNK0);
                    }
                    if (rfq3aa9.ivfTYNl()) {
                        builderEszJ2B0a.addTransferableRoute(strUTIfLNK0);
                    }
                }
                if (z10) {
                    this.oZ7qYn = builderEszJ2B0a.build();
                }
            }
            if ((this.zDWsfFRp & 5) == 5 && rfq3aa8 != null) {
                rjljd6i(rfq3aa8.uTIfLNK0(), routingSessionInfo, this.oZ7qYn);
            }
            if (this.osx7Pl0E) {
                AAnYcst.this.notifySessionUpdated(this.oZ7qYn);
            } else {
                ivfTYNl();
            }
        }

        public LNd998w(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst, long j10, int i10, MediaRouteProviderService.AAnYcst.MY3jR mY3jR) {
            this.eszJ2B0a = new androidx.collection.MY3jR();
            this.osx7Pl0E = false;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = j10;
            this.zDWsfFRp = i10;
            this.ivfTYNl = new WeakReference(mY3jR);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends W7Cnq5.LNd998w {
        public final /* synthetic */ Intent aXYSYCVY;
        public final /* synthetic */ Messenger eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ int zDWsfFRp;

        public MY3jR(String str, Intent intent, Messenger messenger, int i10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = intent;
            this.eLbhX59K = messenger;
            this.zDWsfFRp = i10;
        }

        @Override // androidx.mediarouter.media.W7Cnq5.LNd998w
        public void aXYSYCVY(Bundle bundle) {
            if (AAnYcst.fdmP9GD) {
                Objects.toString(this.aXYSYCVY);
                Objects.toString(bundle);
            }
            eLbhX59K(this.eLbhX59K, 3, this.zDWsfFRp, 0, bundle, null);
        }

        public void eLbhX59K(Messenger messenger, int i10, int i11, int i12, Object obj, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = i11;
            messageObtain.arg2 = i12;
            messageObtain.obj = obj;
            messageObtain.setData(bundle);
            try {
                messenger.send(messageObtain);
            } catch (DeadObjectException | RemoteException unused) {
            }
        }

        @Override // androidx.mediarouter.media.W7Cnq5.LNd998w
        public void eszJ2B0a(String str, Bundle bundle) {
            if (AAnYcst.fdmP9GD) {
                Objects.toString(this.aXYSYCVY);
                Objects.toString(bundle);
            }
            if (str == null) {
                eLbhX59K(this.eLbhX59K, 4, this.zDWsfFRp, 0, bundle, null);
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString(AddMoneyConstants.THIRD_PARTY_ERROR, str);
            eLbhX59K(this.eLbhX59K, 4, this.zDWsfFRp, 0, bundle, bundle2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends Handler {
        public final String aXYSYCVY;
        public final AAnYcst eszJ2B0a;

        public RFQ3AA8(AAnYcst aAnYcst, String str) {
            super(Looper.myLooper());
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = str;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Messenger messenger = message.replyTo;
            int i10 = message.what;
            int i11 = message.arg1;
            Object obj = message.obj;
            Bundle data = message.getData();
            if (i10 == 7) {
                int i12 = data.getInt("volume", -1);
                String string = data.getString("routeId");
                if (i12 < 0 || string == null) {
                    return;
                }
                this.eszJ2B0a.mTWLV(string, i12);
                return;
            }
            if (i10 != 8) {
                if (i10 == 9 && (obj instanceof Intent)) {
                    this.eszJ2B0a.uTIfLNK0(messenger, i11, this.aXYSYCVY, (Intent) obj);
                    return;
                }
                return;
            }
            int i13 = data.getInt("volume", 0);
            String string2 = data.getString("routeId");
            if (i13 == 0 || string2 == null) {
                return;
            }
            this.eszJ2B0a.rJCQt16(string2, i13);
        }
    }

    public AAnYcst(MediaRouteProviderService.AAnYcst aAnYcst) {
        this.vo5p9AUA = aAnYcst;
    }

    public static /* synthetic */ boolean eLbhX59K(LNd998w lNd998w) {
        return (lNd998w.aXYSYCVY() & 4) == 0;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final androidx.mediarouter.media.LNd998w.AAnYcst dUI84(String str) {
        androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstELbhX59K;
        synchronized (this.njNibPNp) {
            LNd998w lNd998w = (LNd998w) this.gmzPK.get(str);
            aAnYcstELbhX59K = lNd998w == null ? null : lNd998w.eLbhX59K();
        }
        return aAnYcstELbhX59K;
    }

    public final String ivfTYNl(LNd998w lNd998w) {
        String string;
        synchronized (this.njNibPNp) {
            do {
                string = UUID.randomUUID().toString();
            } while (this.gmzPK.containsKey(string));
            lNd998w.rjljd6i = string;
            this.gmzPK.put(string, lNd998w);
        }
        return string;
    }

    public void jAM6dcNA(Map map) {
        List<LNd998w> list;
        synchronized (this.njNibPNp) {
            list = (List) this.gmzPK.values().stream().filter(new Predicate() { // from class: jjxrs.AL02fFI
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return androidx.mediarouter.media.AAnYcst.eLbhX59K((androidx.mediarouter.media.AAnYcst.LNd998w) obj);
                }
            }).collect(Collectors.toList());
        }
        for (LNd998w lNd998w : list) {
            C0622AAnYcst c0622AAnYcst = (C0622AAnYcst) lNd998w.eLbhX59K();
            if (map.containsKey(c0622AAnYcst.jAM6dcNA())) {
                lNd998w.zPJpxWz((androidx.mediarouter.media.RFQ3AA8) map.get(c0622AAnYcst.jAM6dcNA()), null);
            }
        }
    }

    public void mTWLV(String str, int i10) {
        androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(str);
        if (n1vNRFSdOsx7Pl0E == null) {
            return;
        }
        n1vNRFSdOsx7Pl0E.dUI84(i10);
    }

    public final LNd998w oZ7qYn(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst) {
        synchronized (this.njNibPNp) {
            try {
                Iterator it2 = this.gmzPK.entrySet().iterator();
                while (it2.hasNext()) {
                    LNd998w lNd998w = (LNd998w) ((Map.Entry) it2.next()).getValue();
                    if (lNd998w.eLbhX59K() == aAnYcst) {
                        return lNd998w;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onCreateSession(long j10, String str, String str2, Bundle bundle) {
        int i10;
        androidx.mediarouter.media.LNd998w.AAnYcst c0622AAnYcst;
        androidx.mediarouter.media.LNd998w lNd998wRjljd6i = rjljd6i();
        androidx.mediarouter.media.RFQ3AA8 rfq3aa8ZPJpxWz = zPJpxWz(str2, "onCreateSession");
        if (rfq3aa8ZPJpxWz == null) {
            notifyRequestFailed(j10, 3);
            return;
        }
        if (this.xINpNt2d.ivfTYNl()) {
            androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstJAM6dcNA = lNd998wRjljd6i.jAM6dcNA(str2);
            if (aAnYcstJAM6dcNA == null) {
                notifyRequestFailed(j10, 1);
                return;
            } else {
                i10 = 7;
                c0622AAnYcst = aAnYcstJAM6dcNA;
            }
        } else {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdRtsRj = lNd998wRjljd6i.rtsRj(str2);
            if (n1vNRFSdRtsRj == null) {
                notifyRequestFailed(j10, 1);
                return;
            } else {
                i10 = rfq3aa8ZPJpxWz.qLLw0g().isEmpty() ? 1 : 3;
                c0622AAnYcst = new C0622AAnYcst(str2, n1vNRFSdRtsRj);
            }
        }
        int i11 = i10;
        c0622AAnYcst.osx7Pl0E();
        LNd998w lNd998w = new LNd998w(this, c0622AAnYcst, j10, i11);
        RoutingSessionInfo.Builder volumeMax = AfGFIA.eszJ2B0a(ivfTYNl(lNd998w), str).setName(rfq3aa8ZPJpxWz.mTWLV()).setVolumeHandling(rfq3aa8ZPJpxWz.bsO5Vo()).setVolume(rfq3aa8ZPJpxWz.n84TFkA9()).setVolumeMax(rfq3aa8ZPJpxWz.sMxPLer());
        if (rfq3aa8ZPJpxWz.qLLw0g().isEmpty()) {
            volumeMax.addSelectedRoute(str2);
        } else {
            Iterator it2 = rfq3aa8ZPJpxWz.qLLw0g().iterator();
            while (it2.hasNext()) {
                volumeMax.addSelectedRoute((String) it2.next());
            }
        }
        RoutingSessionInfo routingSessionInfoBuild = volumeMax.build();
        lNd998w.oZ7qYn(routingSessionInfoBuild);
        if ((i11 & 6) == 2) {
            lNd998w.rjljd6i(str2, null, routingSessionInfoBuild);
        }
        this.vo5p9AUA.mK94T(c0622AAnYcst);
    }

    public void onDeselectRoute(long j10, String str, String str2) {
        if (getSessionInfo(str) == null) {
            notifyRequestFailed(j10, 4);
            return;
        }
        if (zPJpxWz(str2, "onDeselectRoute") == null) {
            notifyRequestFailed(j10, 3);
            return;
        }
        androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstDUI84 = dUI84(str);
        if (aAnYcstDUI84 == null) {
            notifyRequestFailed(j10, 3);
        } else {
            aAnYcstDUI84.yxejkub(str2);
        }
    }

    public void onDiscoveryPreferenceChanged(RouteDiscoveryPreference routeDiscoveryPreference) {
        this.vo5p9AUA.sMxPLer(new CPitRVD(new XbU7b.MY3jR().eszJ2B0a((Collection) routeDiscoveryPreference.getPreferredFeatures().stream().map(new Function() { // from class: jjxrs.BgOcqi
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return androidx.mediarouter.media.GU39Hcg.aXYSYCVY((String) obj);
            }
        }).collect(Collectors.toList())).zDWsfFRp(), routeDiscoveryPreference.shouldPerformActiveScan()));
    }

    public void onReleaseSession(long j10, String str) {
        LNd998w lNd998w;
        if (getSessionInfo(str) == null) {
            return;
        }
        synchronized (this.njNibPNp) {
            lNd998w = (LNd998w) this.gmzPK.remove(str);
        }
        if (lNd998w == null) {
            notifyRequestFailed(j10, 4);
        } else {
            lNd998w.osx7Pl0E(true);
        }
    }

    public void onSelectRoute(long j10, String str, String str2) {
        if (getSessionInfo(str) == null) {
            notifyRequestFailed(j10, 4);
            return;
        }
        if (zPJpxWz(str2, "onSelectRoute") == null) {
            notifyRequestFailed(j10, 3);
            return;
        }
        androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstDUI84 = dUI84(str);
        if (aAnYcstDUI84 == null) {
            notifyRequestFailed(j10, 3);
        } else {
            aAnYcstDUI84.uYRSwDm(str2);
        }
    }

    public void onSetRouteVolume(long j10, String str, int i10) {
        androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(str);
        if (n1vNRFSdOsx7Pl0E == null) {
            notifyRequestFailed(j10, 3);
        } else {
            n1vNRFSdOsx7Pl0E.dUI84(i10);
        }
    }

    public void onSetSessionVolume(long j10, String str, int i10) {
        if (getSessionInfo(str) == null) {
            notifyRequestFailed(j10, 4);
            return;
        }
        androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstDUI84 = dUI84(str);
        if (aAnYcstDUI84 == null) {
            notifyRequestFailed(j10, 3);
        } else {
            aAnYcstDUI84.dUI84(i10);
        }
    }

    public void onTransferToRoute(long j10, String str, String str2) {
        if (getSessionInfo(str) == null) {
            notifyRequestFailed(j10, 4);
            return;
        }
        if (zPJpxWz(str2, "onTransferToRoute") == null) {
            notifyRequestFailed(j10, 3);
            return;
        }
        androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstDUI84 = dUI84(str);
        if (aAnYcstDUI84 == null) {
            notifyRequestFailed(j10, 3);
        } else {
            aAnYcstDUI84.mTWLV(Collections.singletonList(str2));
        }
    }

    public final androidx.mediarouter.media.LNd998w.N1vNRFSd osx7Pl0E(String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.njNibPNp) {
            arrayList.addAll(this.gmzPK.values());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdEszJ2B0a = ((LNd998w) it2.next()).eszJ2B0a(str);
            if (n1vNRFSdEszJ2B0a != null) {
                return n1vNRFSdEszJ2B0a;
            }
        }
        return null;
    }

    public void q1ORKN(int i10) {
        LNd998w lNd998w;
        String str = (String) this.zYD7SXW6.get(i10);
        if (str == null) {
            return;
        }
        this.zYD7SXW6.remove(i10);
        synchronized (this.njNibPNp) {
            lNd998w = (LNd998w) this.gmzPK.remove(str);
        }
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(false);
        }
    }

    public void qLLw0g(MediaRouteProviderService.AAnYcst.MY3jR mY3jR, androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd, int i10, String str, String str2) {
        int i11;
        androidx.mediarouter.media.LNd998w.AAnYcst c0622AAnYcst;
        androidx.mediarouter.media.RFQ3AA8 rfq3aa8ZPJpxWz = zPJpxWz(str2, "notifyRouteControllerAdded");
        if (rfq3aa8ZPJpxWz == null) {
            return;
        }
        if (n1vNRFSd instanceof androidx.mediarouter.media.LNd998w.AAnYcst) {
            i11 = 6;
            c0622AAnYcst = (androidx.mediarouter.media.LNd998w.AAnYcst) n1vNRFSd;
        } else {
            i11 = !rfq3aa8ZPJpxWz.qLLw0g().isEmpty() ? 2 : 0;
            c0622AAnYcst = new C0622AAnYcst(str2, n1vNRFSd);
        }
        LNd998w lNd998w = new LNd998w(c0622AAnYcst, 0L, i11, mY3jR);
        lNd998w.zPJpxWz = str2;
        String strIvfTYNl = ivfTYNl(lNd998w);
        this.zYD7SXW6.put(i10, strIvfTYNl);
        lNd998w.oZ7qYn(AfGFIA.eszJ2B0a(strIvfTYNl, str).addSelectedRoute(str2).setName(rfq3aa8ZPJpxWz.mTWLV()).setVolumeHandling(rfq3aa8ZPJpxWz.bsO5Vo()).setVolume(rfq3aa8ZPJpxWz.n84TFkA9()).setVolumeMax(rfq3aa8ZPJpxWz.sMxPLer()).build());
    }

    public void rJCQt16(String str, int i10) {
        androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(str);
        if (n1vNRFSdOsx7Pl0E == null) {
            return;
        }
        n1vNRFSdOsx7Pl0E.zPJpxWz(i10);
    }

    public androidx.mediarouter.media.LNd998w rjljd6i() {
        MediaRouteProviderService mediaRouteProviderServiceN84TFkA9 = this.vo5p9AUA.n84TFkA9();
        if (mediaRouteProviderServiceN84TFkA9 == null) {
            return null;
        }
        return mediaRouteProviderServiceN84TFkA9.zDWsfFRp();
    }

    public void uTIfLNK0(Messenger messenger, int i10, String str, Intent intent) {
        if (getSessionInfo(str) == null) {
            return;
        }
        androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstDUI84 = dUI84(str);
        if (aAnYcstDUI84 == null) {
            notifyRequestFailed(i10, 3);
        } else {
            aAnYcstDUI84.zDWsfFRp(intent, new MY3jR(str, intent, messenger, i10));
        }
    }

    public void uYRSwDm(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
        LNd998w lNd998wOZ7qYn = oZ7qYn(aAnYcst);
        if (lNd998wOZ7qYn == null) {
            return;
        }
        lNd998wOZ7qYn.zPJpxWz(rfq3aa8, collection);
    }

    public void yxejkub(N1vNRFSd n1vNRFSd) {
        this.xINpNt2d = n1vNRFSd;
        Map map = (Map) (n1vNRFSd == null ? Collections.EMPTY_LIST : n1vNRFSd.eLbhX59K()).stream().filter(new LksRT6()).collect(Collectors.toMap(new Function() { // from class: jjxrs.FsJiNjAN
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((androidx.mediarouter.media.RFQ3AA8) obj).uTIfLNK0();
            }
        }, new Function() { // from class: jjxrs.Kuh1mAB7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return androidx.mediarouter.media.AAnYcst.eszJ2B0a((androidx.mediarouter.media.RFQ3AA8) obj);
            }
        }, new BinaryOperator() { // from class: jjxrs.ECK8f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return androidx.mediarouter.media.AAnYcst.aXYSYCVY((androidx.mediarouter.media.RFQ3AA8) obj, (androidx.mediarouter.media.RFQ3AA8) obj2);
            }
        }));
        jAM6dcNA(map);
        notifyRoutes((Collection) map.values().stream().map(new Function() { // from class: jjxrs.ZTkvew3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return androidx.mediarouter.media.GU39Hcg.ivfTYNl((androidx.mediarouter.media.RFQ3AA8) obj);
            }
        }).filter(new ZQB7k()).collect(Collectors.toList()));
    }

    public final androidx.mediarouter.media.RFQ3AA8 zPJpxWz(String str, String str2) {
        if (rjljd6i() != null && this.xINpNt2d != null) {
            for (androidx.mediarouter.media.RFQ3AA8 rfq3aa8 : this.xINpNt2d.eLbhX59K()) {
                if (TextUtils.equals(rfq3aa8.uTIfLNK0(), str)) {
                    return rfq3aa8;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.mediarouter.media.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0622AAnYcst extends androidx.mediarouter.media.LNd998w.AAnYcst {
        public final androidx.mediarouter.media.LNd998w.N1vNRFSd dUI84;
        public final String osx7Pl0E;

        public C0622AAnYcst(String str, androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd) {
            this.osx7Pl0E = str;
            this.dUI84 = n1vNRFSd;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void dUI84(int i10) {
            this.dUI84.dUI84(i10);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void ivfTYNl() {
            this.dUI84.ivfTYNl();
        }

        public String jAM6dcNA() {
            return this.osx7Pl0E;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void osx7Pl0E() {
            this.dUI84.osx7Pl0E();
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void rjljd6i(int i10) {
            this.dUI84.rjljd6i(i10);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public boolean zDWsfFRp(Intent intent, W7Cnq5.LNd998w lNd998w) {
            return this.dUI84.zDWsfFRp(intent, lNd998w);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void zPJpxWz(int i10) {
            this.dUI84.zPJpxWz(i10);
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void mTWLV(List list) {
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void uYRSwDm(String str) {
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void yxejkub(String str) {
        }
    }

    public static /* synthetic */ androidx.mediarouter.media.RFQ3AA8 eszJ2B0a(androidx.mediarouter.media.RFQ3AA8 rfq3aa8) {
        return rfq3aa8;
    }

    public static /* synthetic */ androidx.mediarouter.media.RFQ3AA8 aXYSYCVY(androidx.mediarouter.media.RFQ3AA8 rfq3aa8, androidx.mediarouter.media.RFQ3AA8 rfq3aa9) {
        return rfq3aa8;
    }
}
