package androidx.mediarouter.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jjxrs.BcXKTU;
import jjxrs.CPitRVD;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MediaRouteProviderService extends Service {
    public static final boolean vskcqLTQ = Log.isLoggable("MediaRouteProviderSrv", 3);
    public final MY3jR fdmP9GD;
    public final LNd998w gmzPK;
    public final N1vNRFSd njNibPNp;
    public final Messenger vo5p9AUA;
    public androidx.mediarouter.media.LNd998w xINpNt2d;
    public final androidx.mediarouter.media.LNd998w.MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends RFQ3AA8 {
        public androidx.mediarouter.media.AAnYcst ivfTYNl;
        public final androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w osx7Pl0E;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends RFQ3AA8.AAnYcst {
            public final Map oZ7qYn;
            public final Handler rjljd6i;
            public final Map zPJpxWz;

            public MY3jR(Messenger messenger, int i10, String str) {
                super(messenger, i10, str);
                this.oZ7qYn = new androidx.collection.MY3jR();
                this.rjljd6i = new Handler(Looper.getMainLooper());
                if (i10 < 4) {
                    this.zPJpxWz = new androidx.collection.MY3jR();
                } else {
                    this.zPJpxWz = Collections.EMPTY_MAP;
                }
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8.AAnYcst
            public Bundle aXYSYCVY(String str, int i10) {
                Bundle bundleAXYSYCVY = super.aXYSYCVY(str, i10);
                if (bundleAXYSYCVY != null && this.eLbhX59K != null) {
                    AAnYcst.this.ivfTYNl.qLLw0g(this, (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.ivfTYNl.get(i10), i10, this.eLbhX59K, str);
                }
                return bundleAXYSYCVY;
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8.AAnYcst
            public boolean eLbhX59K(String str, String str2, int i10) {
                MY3jR mY3jR;
                String str3;
                int i11;
                androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.oZ7qYn.get(str);
                if (n1vNRFSd != null) {
                    this.ivfTYNl.put(i10, n1vNRFSd);
                    return true;
                }
                boolean zELbhX59K = super.eLbhX59K(str, str2, i10);
                if (str2 == null && zELbhX59K && this.eLbhX59K != null) {
                    mY3jR = this;
                    str3 = str;
                    i11 = i10;
                    AAnYcst.this.ivfTYNl.qLLw0g(mY3jR, (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.ivfTYNl.get(i10), i11, this.eLbhX59K, str3);
                } else {
                    mY3jR = this;
                    str3 = str;
                    i11 = i10;
                }
                if (zELbhX59K) {
                    mY3jR.oZ7qYn.put(str3, (androidx.mediarouter.media.LNd998w.N1vNRFSd) mY3jR.ivfTYNl.get(i11));
                }
                return zELbhX59K;
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8.AAnYcst
            public Bundle eszJ2B0a(androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
                if (this.zPJpxWz.isEmpty()) {
                    return super.eszJ2B0a(n1vNRFSd);
                }
                ArrayList arrayList = new ArrayList();
                for (androidx.mediarouter.media.RFQ3AA8 rfq3aa8 : n1vNRFSd.eLbhX59K()) {
                    if (this.zPJpxWz.containsKey(rfq3aa8.uTIfLNK0())) {
                        arrayList.add(new androidx.mediarouter.media.RFQ3AA8.MY3jR(rfq3aa8).zPJpxWz(false).ivfTYNl());
                    } else {
                        arrayList.add(rfq3aa8);
                    }
                }
                return super.eszJ2B0a(new androidx.mediarouter.media.N1vNRFSd.MY3jR(n1vNRFSd).zDWsfFRp(arrayList).eLbhX59K());
            }

            public void mTWLV(androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd, String str) {
                int iYxejkub = yxejkub(n1vNRFSd);
                oZ7qYn(iYxejkub);
                if (this.aXYSYCVY < 4) {
                    q1ORKN(str, iYxejkub);
                } else {
                    if (iYxejkub < 0) {
                        return;
                    }
                    MediaRouteProviderService.oZ7qYn(this.eszJ2B0a, 8, 0, iYxejkub, null, null);
                }
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8.AAnYcst
            public boolean oZ7qYn(int i10) {
                AAnYcst.this.ivfTYNl.q1ORKN(i10);
                androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.ivfTYNl.get(i10);
                if (n1vNRFSd != null) {
                    for (Map.Entry entry : this.oZ7qYn.entrySet()) {
                        if (entry.getValue() == n1vNRFSd) {
                            this.oZ7qYn.remove(entry.getKey());
                            break;
                        }
                    }
                }
                for (Map.Entry entry2 : this.zPJpxWz.entrySet()) {
                    if (((Integer) entry2.getValue()).intValue() == i10) {
                        uTIfLNK0((String) entry2.getKey());
                        break;
                    }
                }
                return super.oZ7qYn(i10);
            }

            public final void q1ORKN(final String str, int i10) {
                this.zPJpxWz.put(str, Integer.valueOf(i10));
                this.rjljd6i.postDelayed(new Runnable() { // from class: jjxrs.ZIAa4n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.uTIfLNK0(str);
                    }
                }, SprintConfig.DEFAULT_CACHE_TIMEOUT);
                rJCQt16();
            }

            public void rJCQt16() {
                androidx.mediarouter.media.N1vNRFSd n1vNRFSdYxejkub = AAnYcst.this.n84TFkA9().zDWsfFRp().yxejkub();
                if (n1vNRFSdYxejkub != null) {
                    MediaRouteProviderService.oZ7qYn(this.eszJ2B0a, 5, 0, 0, eszJ2B0a(n1vNRFSdYxejkub), null);
                }
            }

            @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8.AAnYcst
            public void rjljd6i(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
                super.rjljd6i(aAnYcst, rfq3aa8, collection);
                androidx.mediarouter.media.AAnYcst aAnYcst2 = AAnYcst.this.ivfTYNl;
                if (aAnYcst2 != null) {
                    aAnYcst2.uYRSwDm(aAnYcst, rfq3aa8, collection);
                }
            }

            public final void uTIfLNK0(String str) {
                if (this.zPJpxWz.remove(str) == null) {
                    return;
                }
                rJCQt16();
            }

            public androidx.mediarouter.media.LNd998w.N1vNRFSd uYRSwDm(String str) {
                return (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.oZ7qYn.get(str);
            }

            public int yxejkub(androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd) {
                int iIndexOfValue = this.ivfTYNl.indexOfValue(n1vNRFSd);
                if (iIndexOfValue < 0) {
                    return -1;
                }
                return this.ivfTYNl.keyAt(iIndexOfValue);
            }
        }

        public AAnYcst(MediaRouteProviderService mediaRouteProviderService) {
            super(mediaRouteProviderService);
            this.osx7Pl0E = new androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w() { // from class: jjxrs.Wg91SLQ
                @Override // androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w
                public final void eszJ2B0a(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
                    this.eszJ2B0a.ivfTYNl.uYRSwDm(aAnYcst, rfq3aa8, collection);
                }
            };
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8, androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public void attachBaseContext(Context context) {
            androidx.mediarouter.media.AAnYcst aAnYcst = this.ivfTYNl;
            if (aAnYcst != null) {
                aAnYcst.attachBaseContext(context);
            }
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8
        public void bsO5Vo(androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
            super.bsO5Vo(n1vNRFSd);
            this.ivfTYNl.yxejkub(n1vNRFSd);
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8, androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public IBinder eszJ2B0a(Intent intent) {
            this.eszJ2B0a.aXYSYCVY();
            if (this.ivfTYNl == null) {
                this.ivfTYNl = new androidx.mediarouter.media.AAnYcst(this);
                if (this.eszJ2B0a.getBaseContext() != null) {
                    this.ivfTYNl.attachBaseContext(this.eszJ2B0a);
                }
            }
            IBinder iBinderEszJ2B0a = super.eszJ2B0a(intent);
            return iBinderEszJ2B0a != null ? iBinderEszJ2B0a : this.ivfTYNl.onBind(intent);
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.RFQ3AA8
        public RFQ3AA8.AAnYcst jAM6dcNA(Messenger messenger, int i10, String str) {
            return new MY3jR(messenger, i10, str);
        }

        public void mK94T(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst) {
            aAnYcst.rJCQt16(fc6oya3h.RFQ3AA8.rjljd6i(this.eszJ2B0a.getApplicationContext()), this.osx7Pl0E);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends Handler {
        public LNd998w() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            MediaRouteProviderService.this.fdmP9GD.eLbhX59K((Messenger) message.obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        boolean aXYSYCVY(Messenger messenger, int i10, int i11);

        void attachBaseContext(Context context);

        boolean dUI84(Messenger messenger, int i10, int i11, int i12);

        void eLbhX59K(Messenger messenger);

        IBinder eszJ2B0a(Intent intent);

        boolean ivfTYNl(Messenger messenger, int i10, int i11, String str);

        boolean mTWLV(Messenger messenger, int i10, int i11, List list);

        boolean oZ7qYn(Messenger messenger, int i10, int i11, String str);

        boolean osx7Pl0E(Messenger messenger, int i10, int i11, String str);

        boolean q1ORKN(Messenger messenger, int i10, int i11);

        boolean qLLw0g(Messenger messenger, int i10, int i11, String str);

        boolean rJCQt16(Messenger messenger, int i10);

        boolean rjljd6i(Messenger messenger, int i10, int i11, int i12);

        boolean uTIfLNK0(Messenger messenger, int i10, int i11, Intent intent);

        boolean uYRSwDm(Messenger messenger, int i10, CPitRVD cPitRVD);

        androidx.mediarouter.media.LNd998w.MY3jR yxejkub();

        boolean zDWsfFRp(Messenger messenger, int i10, int i11, int i12);

        boolean zPJpxWz(Messenger messenger, int i10, int i11, String str, String str2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Handler {
        public final WeakReference eszJ2B0a;

        public N1vNRFSd(MediaRouteProviderService mediaRouteProviderService) {
            this.eszJ2B0a = new WeakReference(mediaRouteProviderService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String[] packagesForUid;
            Messenger messenger = message.replyTo;
            if (!BcXKTU.eszJ2B0a(messenger)) {
                boolean z10 = MediaRouteProviderService.vskcqLTQ;
                return;
            }
            int i10 = message.what;
            int i11 = message.arg1;
            int i12 = message.arg2;
            Object obj = message.obj;
            Bundle bundlePeekData = message.peekData();
            if (eszJ2B0a(i10, messenger, i11, i12, obj, bundlePeekData, (i10 != 1 || (packagesForUid = ((MediaRouteProviderService) this.eszJ2B0a.get()).getPackageManager().getPackagesForUid(message.sendingUid)) == null || packagesForUid.length <= 0) ? null : packagesForUid[0])) {
                return;
            }
            if (MediaRouteProviderService.vskcqLTQ) {
                MediaRouteProviderService.eLbhX59K(messenger);
                Objects.toString(obj);
                Objects.toString(bundlePeekData);
            }
            MediaRouteProviderService.osx7Pl0E(messenger, i11);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final boolean eszJ2B0a(int i10, Messenger messenger, int i11, int i12, Object obj, Bundle bundle, String str) {
            MediaRouteProviderService mediaRouteProviderService = (MediaRouteProviderService) this.eszJ2B0a.get();
            if (mediaRouteProviderService != null) {
                switch (i10) {
                    case 1:
                        return mediaRouteProviderService.fdmP9GD.oZ7qYn(messenger, i11, i12, str);
                    case 2:
                        return mediaRouteProviderService.fdmP9GD.rJCQt16(messenger, i11);
                    case 3:
                        String string = bundle.getString("routeId");
                        String string2 = bundle.getString(HKdYpEQOaC.JDPpUfhwsezO);
                        if (string != null) {
                            return mediaRouteProviderService.fdmP9GD.zPJpxWz(messenger, i11, i12, string, string2);
                        }
                        break;
                    case 4:
                        return mediaRouteProviderService.fdmP9GD.q1ORKN(messenger, i11, i12);
                    case 5:
                        return mediaRouteProviderService.fdmP9GD.aXYSYCVY(messenger, i11, i12);
                    case 6:
                        return mediaRouteProviderService.fdmP9GD.dUI84(messenger, i11, i12, bundle != null ? bundle.getInt("unselectReason", 0) : 0);
                    case 7:
                        int i13 = bundle.getInt("volume", -1);
                        if (i13 >= 0) {
                            return mediaRouteProviderService.fdmP9GD.zDWsfFRp(messenger, i11, i12, i13);
                        }
                        break;
                    case 8:
                        int i14 = bundle.getInt("volume", 0);
                        if (i14 != 0) {
                            return mediaRouteProviderService.fdmP9GD.rjljd6i(messenger, i11, i12, i14);
                        }
                        break;
                    case 9:
                        if (obj instanceof Intent) {
                            return mediaRouteProviderService.fdmP9GD.uTIfLNK0(messenger, i11, i12, (Intent) obj);
                        }
                        break;
                    case 10:
                        if (obj == null || (obj instanceof Bundle)) {
                            CPitRVD cPitRVDELbhX59K = CPitRVD.eLbhX59K((Bundle) obj);
                            MY3jR mY3jR = mediaRouteProviderService.fdmP9GD;
                            if (cPitRVDELbhX59K == null || !cPitRVDELbhX59K.osx7Pl0E()) {
                                cPitRVDELbhX59K = null;
                            }
                            return mY3jR.uYRSwDm(messenger, i11, cPitRVDELbhX59K);
                        }
                        break;
                    case 11:
                        String string3 = bundle.getString("memberRouteId");
                        if (string3 != null) {
                            return mediaRouteProviderService.fdmP9GD.osx7Pl0E(messenger, i11, i12, string3);
                        }
                        break;
                    case 12:
                        String string4 = bundle.getString("memberRouteId");
                        if (string4 != null) {
                            return mediaRouteProviderService.fdmP9GD.qLLw0g(messenger, i11, i12, string4);
                        }
                        break;
                    case 13:
                        String string5 = bundle.getString("memberRouteId");
                        if (string5 != null) {
                            return mediaRouteProviderService.fdmP9GD.ivfTYNl(messenger, i11, i12, string5);
                        }
                        break;
                    case 14:
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("memberRouteIds");
                        if (stringArrayList != null) {
                            return mediaRouteProviderService.fdmP9GD.mTWLV(messenger, i11, i12, stringArrayList);
                        }
                        break;
                }
            }
            return false;
        }
    }

    public MediaRouteProviderService() {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this);
        this.njNibPNp = n1vNRFSd;
        this.vo5p9AUA = new Messenger(n1vNRFSd);
        this.gmzPK = new LNd998w();
        if (Build.VERSION.SDK_INT >= 30) {
            this.fdmP9GD = new AAnYcst(this);
        } else {
            this.fdmP9GD = new RFQ3AA8(this);
        }
        this.zYD7SXW6 = this.fdmP9GD.yxejkub();
    }

    public static void dUI84(Messenger messenger, int i10) {
        if (i10 != 0) {
            oZ7qYn(messenger, 1, i10, 0, null, null);
        }
    }

    public static String eLbhX59K(Messenger messenger) {
        return "Client connection " + messenger.getBinder().toString();
    }

    public static Bundle eszJ2B0a(androidx.mediarouter.media.N1vNRFSd n1vNRFSd, int i10) {
        if (n1vNRFSd == null) {
            return null;
        }
        androidx.mediarouter.media.N1vNRFSd.MY3jR mY3jR = new androidx.mediarouter.media.N1vNRFSd.MY3jR(n1vNRFSd);
        mY3jR.zDWsfFRp(null);
        if (i10 < 4) {
            mY3jR.ivfTYNl(false);
        }
        for (androidx.mediarouter.media.RFQ3AA8 rfq3aa8 : n1vNRFSd.eLbhX59K()) {
            if (i10 >= rfq3aa8.yxejkub() && i10 <= rfq3aa8.uYRSwDm()) {
                mY3jR.eszJ2B0a(rfq3aa8);
            }
        }
        return mY3jR.eLbhX59K().eszJ2B0a();
    }

    public static void oZ7qYn(Messenger messenger, int i10, int i11, int i12, Object obj, Bundle bundle) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i10;
        messageObtain.arg1 = i11;
        messageObtain.arg2 = i12;
        messageObtain.obj = obj;
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException unused) {
        } catch (RemoteException unused2) {
            eLbhX59K(messenger);
        }
    }

    public static void osx7Pl0E(Messenger messenger, int i10) {
        if (i10 != 0) {
            oZ7qYn(messenger, 0, i10, 0, null, null);
        }
    }

    public void aXYSYCVY() {
        androidx.mediarouter.media.LNd998w lNd998wIvfTYNl;
        if (this.xINpNt2d != null || (lNd998wIvfTYNl = ivfTYNl()) == null) {
            return;
        }
        String strAXYSYCVY = lNd998wIvfTYNl.rJCQt16().aXYSYCVY();
        if (strAXYSYCVY.equals(getPackageName())) {
            this.xINpNt2d = lNd998wIvfTYNl;
            lNd998wIvfTYNl.bsO5Vo(this.zYD7SXW6);
            return;
        }
        throw new IllegalStateException("onCreateMediaRouteProvider() returned a provider whose package name does not match the package name of the service.  A media route provider service can only export its own media route providers.  Provider package name: " + strAXYSYCVY + ".  Service package name: " + getPackageName() + ".");
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        this.fdmP9GD.attachBaseContext(context);
    }

    public abstract androidx.mediarouter.media.LNd998w ivfTYNl();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.fdmP9GD.eszJ2B0a(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        androidx.mediarouter.media.LNd998w lNd998w = this.xINpNt2d;
        if (lNd998w != null) {
            lNd998w.bsO5Vo(null);
        }
        super.onDestroy();
    }

    public androidx.mediarouter.media.LNd998w zDWsfFRp() {
        return this.xINpNt2d;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements MY3jR {
        public final ArrayList aXYSYCVY = new ArrayList();
        public CPitRVD eLbhX59K;
        public final MediaRouteProviderService eszJ2B0a;
        public CPitRVD zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements IBinder.DeathRecipient {
            public final int aXYSYCVY;
            public final String eLbhX59K;
            public final Messenger eszJ2B0a;
            public final SparseArray ivfTYNl = new SparseArray();
            public final androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w osx7Pl0E = new MY3jR();
            public CPitRVD zDWsfFRp;

            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w {
                public MY3jR() {
                }

                @Override // androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w
                public void eszJ2B0a(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
                    AAnYcst.this.rjljd6i(aAnYcst, rfq3aa8, collection);
                }
            }

            public AAnYcst(Messenger messenger, int i10, String str) {
                this.eszJ2B0a = messenger;
                this.aXYSYCVY = i10;
                this.eLbhX59K = str;
            }

            public Bundle aXYSYCVY(String str, int i10) {
                androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstJAM6dcNA;
                if (this.ivfTYNl.indexOfKey(i10) >= 0 || (aAnYcstJAM6dcNA = RFQ3AA8.this.eszJ2B0a.zDWsfFRp().jAM6dcNA(str)) == null) {
                    return null;
                }
                aAnYcstJAM6dcNA.rJCQt16(fc6oya3h.RFQ3AA8.rjljd6i(RFQ3AA8.this.eszJ2B0a.getApplicationContext()), this.osx7Pl0E);
                this.ivfTYNl.put(i10, aAnYcstJAM6dcNA);
                Bundle bundle = new Bundle();
                bundle.putString("groupableTitle", aAnYcstJAM6dcNA.qLLw0g());
                bundle.putString("transferableTitle", aAnYcstJAM6dcNA.q1ORKN());
                return bundle;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                RFQ3AA8.this.eszJ2B0a.gmzPK.obtainMessage(1, this.eszJ2B0a).sendToTarget();
            }

            public boolean dUI84() {
                try {
                    this.eszJ2B0a.getBinder().linkToDeath(this, 0);
                    return true;
                } catch (RemoteException unused) {
                    binderDied();
                    return false;
                }
            }

            public boolean eLbhX59K(String str, String str2, int i10) {
                if (this.ivfTYNl.indexOfKey(i10) >= 0) {
                    return false;
                }
                androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdRtsRj = str2 == null ? RFQ3AA8.this.eszJ2B0a.zDWsfFRp().rtsRj(str) : RFQ3AA8.this.eszJ2B0a.zDWsfFRp().oyaOvpOs(str, str2);
                if (n1vNRFSdRtsRj == null) {
                    return false;
                }
                this.ivfTYNl.put(i10, n1vNRFSdRtsRj);
                return true;
            }

            public Bundle eszJ2B0a(androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
                return MediaRouteProviderService.eszJ2B0a(n1vNRFSd, this.aXYSYCVY);
            }

            public androidx.mediarouter.media.LNd998w.N1vNRFSd ivfTYNl(int i10) {
                return (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.ivfTYNl.get(i10);
            }

            public boolean oZ7qYn(int i10) {
                androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.ivfTYNl.get(i10);
                if (n1vNRFSd == null) {
                    return false;
                }
                this.ivfTYNl.remove(i10);
                n1vNRFSd.ivfTYNl();
                return true;
            }

            public boolean osx7Pl0E(Messenger messenger) {
                return this.eszJ2B0a.getBinder() == messenger.getBinder();
            }

            public void rjljd6i(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
                int iIndexOfValue = this.ivfTYNl.indexOfValue(aAnYcst);
                if (iIndexOfValue < 0) {
                    Objects.toString(aAnYcst);
                    return;
                }
                int iKeyAt = this.ivfTYNl.keyAt(iIndexOfValue);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8) it2.next()).dUI84());
                }
                Bundle bundle = new Bundle();
                if (rfq3aa8 != null) {
                    bundle.putParcelable("groupRoute", rfq3aa8.eszJ2B0a());
                }
                bundle.putParcelableArrayList("dynamicRoutes", arrayList);
                MediaRouteProviderService.oZ7qYn(this.eszJ2B0a, 7, 0, iKeyAt, bundle, null);
            }

            public String toString() {
                return MediaRouteProviderService.eLbhX59K(this.eszJ2B0a);
            }

            public void zDWsfFRp() {
                int size = this.ivfTYNl.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((androidx.mediarouter.media.LNd998w.N1vNRFSd) this.ivfTYNl.valueAt(i10)).ivfTYNl();
                }
                this.ivfTYNl.clear();
                this.eszJ2B0a.getBinder().unlinkToDeath(this, 0);
                zPJpxWz(null);
            }

            public boolean zPJpxWz(CPitRVD cPitRVD) {
                if (wodoxfe.LNd998w.eszJ2B0a(this.zDWsfFRp, cPitRVD)) {
                    return false;
                }
                this.zDWsfFRp = cPitRVD;
                return RFQ3AA8.this.c1pvtY();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends W7Cnq5.LNd998w {
            public final /* synthetic */ int aXYSYCVY;
            public final /* synthetic */ Intent eLbhX59K;
            public final /* synthetic */ AAnYcst eszJ2B0a;
            public final /* synthetic */ int ivfTYNl;
            public final /* synthetic */ Messenger zDWsfFRp;

            public MY3jR(AAnYcst aAnYcst, int i10, Intent intent, Messenger messenger, int i11) {
                this.eszJ2B0a = aAnYcst;
                this.aXYSYCVY = i10;
                this.eLbhX59K = intent;
                this.zDWsfFRp = messenger;
                this.ivfTYNl = i11;
            }

            @Override // androidx.mediarouter.media.W7Cnq5.LNd998w
            public void aXYSYCVY(Bundle bundle) {
                if (MediaRouteProviderService.vskcqLTQ) {
                    Objects.toString(this.eszJ2B0a);
                    Objects.toString(this.eLbhX59K);
                    Objects.toString(bundle);
                }
                if (RFQ3AA8.this.rtsRj(this.zDWsfFRp) >= 0) {
                    MediaRouteProviderService.oZ7qYn(this.zDWsfFRp, 3, this.ivfTYNl, 0, bundle, null);
                }
            }

            @Override // androidx.mediarouter.media.W7Cnq5.LNd998w
            public void eszJ2B0a(String str, Bundle bundle) {
                if (MediaRouteProviderService.vskcqLTQ) {
                    Objects.toString(this.eszJ2B0a);
                    Objects.toString(this.eLbhX59K);
                    Objects.toString(bundle);
                }
                if (RFQ3AA8.this.rtsRj(this.zDWsfFRp) >= 0) {
                    if (str == null) {
                        MediaRouteProviderService.oZ7qYn(this.zDWsfFRp, 4, this.ivfTYNl, 0, bundle, null);
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(AddMoneyConstants.THIRD_PARTY_ERROR, str);
                    MediaRouteProviderService.oZ7qYn(this.zDWsfFRp, 4, this.ivfTYNl, 0, bundle, bundle2);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.MediaRouteProviderService$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0629RFQ3AA8 extends androidx.mediarouter.media.LNd998w.MY3jR {
            public C0629RFQ3AA8() {
            }

            @Override // androidx.mediarouter.media.LNd998w.MY3jR
            public void eszJ2B0a(androidx.mediarouter.media.LNd998w lNd998w, androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
                RFQ3AA8.this.bsO5Vo(n1vNRFSd);
            }
        }

        public RFQ3AA8(MediaRouteProviderService mediaRouteProviderService) {
            this.eszJ2B0a = mediaRouteProviderService;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean aXYSYCVY(Messenger messenger, int i10, int i11) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl;
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || (n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11)) == null) {
                return false;
            }
            n1vNRFSdIvfTYNl.osx7Pl0E();
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        public void bsO5Vo(androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(i10);
                MediaRouteProviderService.oZ7qYn(aAnYcst.eszJ2B0a, 5, 0, 0, aAnYcst.eszJ2B0a(n1vNRFSd), null);
                if (MediaRouteProviderService.vskcqLTQ) {
                    aAnYcst.toString();
                    Objects.toString(n1vNRFSd);
                }
            }
        }

        public boolean c1pvtY() {
            XbU7b.MY3jR mY3jR;
            boolean zIvfTYNl;
            CPitRVD cPitRVD = this.zDWsfFRp;
            if (cPitRVD != null) {
                zIvfTYNl = cPitRVD.ivfTYNl();
                mY3jR = new XbU7b.MY3jR(this.zDWsfFRp.zDWsfFRp());
            } else {
                mY3jR = null;
                zIvfTYNl = false;
            }
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                CPitRVD cPitRVD2 = ((AAnYcst) this.aXYSYCVY.get(i10)).zDWsfFRp;
                if (cPitRVD2 != null && (!cPitRVD2.zDWsfFRp().osx7Pl0E() || cPitRVD2.ivfTYNl())) {
                    zIvfTYNl |= cPitRVD2.ivfTYNl();
                    if (mY3jR == null) {
                        mY3jR = new XbU7b.MY3jR(cPitRVD2.zDWsfFRp());
                    } else {
                        mY3jR.eLbhX59K(cPitRVD2.zDWsfFRp());
                    }
                }
            }
            CPitRVD cPitRVD3 = mY3jR != null ? new CPitRVD(mY3jR.zDWsfFRp(), zIvfTYNl) : null;
            if (wodoxfe.LNd998w.eszJ2B0a(this.eLbhX59K, cPitRVD3)) {
                return false;
            }
            this.eLbhX59K = cPitRVD3;
            this.eszJ2B0a.zDWsfFRp().c1pvtY(cPitRVD3);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean dUI84(Messenger messenger, int i10, int i11, int i12) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl;
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || (n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11)) == null) {
                return false;
            }
            n1vNRFSdIvfTYNl.rjljd6i(i12);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public void eLbhX59K(Messenger messenger) {
            int iRtsRj = rtsRj(messenger);
            if (iRtsRj >= 0) {
                AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.remove(iRtsRj);
                if (MediaRouteProviderService.vskcqLTQ) {
                    Objects.toString(aAnYcst);
                }
                aAnYcst.zDWsfFRp();
            }
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public IBinder eszJ2B0a(Intent intent) {
            if (!intent.getAction().equals("android.media.MediaRouteProviderService")) {
                return null;
            }
            this.eszJ2B0a.aXYSYCVY();
            if (this.eszJ2B0a.zDWsfFRp() != null) {
                return this.eszJ2B0a.vo5p9AUA.getBinder();
            }
            return null;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean ivfTYNl(Messenger messenger, int i10, int i11, String str) {
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null) {
                return false;
            }
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11);
            if (!(n1vNRFSdIvfTYNl instanceof androidx.mediarouter.media.LNd998w.AAnYcst)) {
                return false;
            }
            ((androidx.mediarouter.media.LNd998w.AAnYcst) n1vNRFSdIvfTYNl).yxejkub(str);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        public AAnYcst jAM6dcNA(Messenger messenger, int i10, String str) {
            return new AAnYcst(messenger, i10, str);
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean mTWLV(Messenger messenger, int i10, int i11, List list) {
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null) {
                return false;
            }
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11);
            if (!(n1vNRFSdIvfTYNl instanceof androidx.mediarouter.media.LNd998w.AAnYcst)) {
                return false;
            }
            ((androidx.mediarouter.media.LNd998w.AAnYcst) n1vNRFSdIvfTYNl).mTWLV(list);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
                Objects.toString(list);
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        public MediaRouteProviderService n84TFkA9() {
            return this.eszJ2B0a;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean oZ7qYn(Messenger messenger, int i10, int i11, String str) {
            if (i11 < 1 || rtsRj(messenger) >= 0) {
                return false;
            }
            AAnYcst aAnYcstJAM6dcNA = jAM6dcNA(messenger, i11, str);
            if (!aAnYcstJAM6dcNA.dUI84()) {
                return false;
            }
            this.aXYSYCVY.add(aAnYcstJAM6dcNA);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstJAM6dcNA.toString();
            }
            if (i10 != 0) {
                MediaRouteProviderService.oZ7qYn(messenger, 2, i10, 3, MediaRouteProviderService.eszJ2B0a(this.eszJ2B0a.zDWsfFRp().yxejkub(), aAnYcstJAM6dcNA.aXYSYCVY), null);
            }
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean osx7Pl0E(Messenger messenger, int i10, int i11, String str) {
            Bundle bundleAXYSYCVY;
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || (bundleAXYSYCVY = aAnYcstOyaOvpOs.aXYSYCVY(str, i11)) == null) {
                return false;
            }
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.oZ7qYn(messenger, 6, i10, 3, bundleAXYSYCVY, null);
            return true;
        }

        public final AAnYcst oyaOvpOs(Messenger messenger) {
            int iRtsRj = rtsRj(messenger);
            if (iRtsRj >= 0) {
                return (AAnYcst) this.aXYSYCVY.get(iRtsRj);
            }
            return null;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean q1ORKN(Messenger messenger, int i10, int i11) {
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || !aAnYcstOyaOvpOs.oZ7qYn(i11)) {
                return false;
            }
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean qLLw0g(Messenger messenger, int i10, int i11, String str) {
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null) {
                return false;
            }
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11);
            if (!(n1vNRFSdIvfTYNl instanceof androidx.mediarouter.media.LNd998w.AAnYcst)) {
                return false;
            }
            ((androidx.mediarouter.media.LNd998w.AAnYcst) n1vNRFSdIvfTYNl).uYRSwDm(str);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean rJCQt16(Messenger messenger, int i10) {
            int iRtsRj = rtsRj(messenger);
            if (iRtsRj < 0) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.remove(iRtsRj);
            if (MediaRouteProviderService.vskcqLTQ) {
                Objects.toString(aAnYcst);
            }
            aAnYcst.zDWsfFRp();
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean rjljd6i(Messenger messenger, int i10, int i11, int i12) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl;
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || (n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11)) == null) {
                return false;
            }
            n1vNRFSdIvfTYNl.zPJpxWz(i12);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        public int rtsRj(Messenger messenger) {
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((AAnYcst) this.aXYSYCVY.get(i10)).osx7Pl0E(messenger)) {
                    return i10;
                }
            }
            return -1;
        }

        public boolean sMxPLer(CPitRVD cPitRVD) {
            if (wodoxfe.LNd998w.eszJ2B0a(this.zDWsfFRp, cPitRVD)) {
                return false;
            }
            this.zDWsfFRp = cPitRVD;
            return c1pvtY();
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean uTIfLNK0(Messenger messenger, int i10, int i11, Intent intent) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl;
            Intent intent2;
            MY3jR mY3jR;
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || (n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11)) == null) {
                return false;
            }
            if (i10 != 0) {
                intent2 = intent;
                mY3jR = new MY3jR(aAnYcstOyaOvpOs, i11, intent2, messenger, i10);
            } else {
                intent2 = intent;
                mY3jR = null;
            }
            if (!n1vNRFSdIvfTYNl.zDWsfFRp(intent2, mY3jR)) {
                return false;
            }
            if (!MediaRouteProviderService.vskcqLTQ) {
                return true;
            }
            aAnYcstOyaOvpOs.toString();
            Objects.toString(intent2);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean uYRSwDm(Messenger messenger, int i10, CPitRVD cPitRVD) {
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null) {
                return false;
            }
            aAnYcstOyaOvpOs.zPJpxWz(cPitRVD);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
                Objects.toString(cPitRVD);
                Objects.toString(this.eLbhX59K);
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public androidx.mediarouter.media.LNd998w.MY3jR yxejkub() {
            return new C0629RFQ3AA8();
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean zDWsfFRp(Messenger messenger, int i10, int i11, int i12) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdIvfTYNl;
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || (n1vNRFSdIvfTYNl = aAnYcstOyaOvpOs.ivfTYNl(i11)) == null) {
                return false;
            }
            n1vNRFSdIvfTYNl.dUI84(i12);
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public boolean zPJpxWz(Messenger messenger, int i10, int i11, String str, String str2) {
            AAnYcst aAnYcstOyaOvpOs = oyaOvpOs(messenger);
            if (aAnYcstOyaOvpOs == null || !aAnYcstOyaOvpOs.eLbhX59K(str, str2, i11)) {
                return false;
            }
            if (MediaRouteProviderService.vskcqLTQ) {
                aAnYcstOyaOvpOs.toString();
            }
            MediaRouteProviderService.dUI84(messenger, i10);
            return true;
        }

        @Override // androidx.mediarouter.media.MediaRouteProviderService.MY3jR
        public void attachBaseContext(Context context) {
        }
    }
}
