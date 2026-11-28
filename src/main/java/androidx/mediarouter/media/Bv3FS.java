package androidx.mediarouter.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jjxrs.BcXKTU;
import jjxrs.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends androidx.mediarouter.media.LNd998w implements ServiceConnection {
    public static final boolean ytgMq = Log.isLoggable("MediaRouteProviderProxy", 3);
    public boolean bBHqyf;
    public boolean cOkM2;
    public boolean ca3iT;
    public final ComponentName dNE3s;
    public final LNd998w i2VlO;
    public AAnYcst sRtu3PUY;
    public MY3jR xnFvJEz;
    public final ArrayList zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Handler {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements IBinder.DeathRecipient {
        public final N1vNRFSd aXYSYCVY;
        public int dUI84;
        public final Messenger eLbhX59K;
        public final Messenger eszJ2B0a;
        public int osx7Pl0E;
        public int zDWsfFRp = 1;
        public int ivfTYNl = 1;
        public final SparseArray oZ7qYn = new SparseArray();

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Runnable {
            public AAnYcst() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR mY3jR = MY3jR.this;
                Bv3FS.this.d3penA(mY3jR);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC0623MY3jR implements Runnable {
            public RunnableC0623MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.ivfTYNl();
            }
        }

        public MY3jR(Messenger messenger) {
            this.eszJ2B0a = messenger;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this);
            this.aXYSYCVY = n1vNRFSd;
            this.eLbhX59K = new Messenger(n1vNRFSd);
        }

        public int aXYSYCVY(String str, androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w) {
            int i10 = this.ivfTYNl;
            this.ivfTYNl = i10 + 1;
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            oyaOvpOs(11, i11, i10, null, bundle);
            this.oZ7qYn.put(i11, lNd998w);
            return i10;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Bv3FS.this.i2VlO.post(new AAnYcst());
        }

        public void bsO5Vo(int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i11);
            int i12 = this.zDWsfFRp;
            this.zDWsfFRp = i12 + 1;
            oyaOvpOs(7, i12, i10, null, bundle);
        }

        public void c1pvtY(int i10, List list) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            oyaOvpOs(14, i11, i10, null, bundle);
        }

        public boolean dUI84(int i10, Bundle bundle) {
            androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w = (androidx.mediarouter.media.W7Cnq5.LNd998w) this.oZ7qYn.get(i10);
            if (lNd998w == null) {
                return false;
            }
            this.oZ7qYn.remove(i10);
            lNd998w.aXYSYCVY(bundle);
            return true;
        }

        public void eImdmIyv(int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i11);
            int i12 = this.zDWsfFRp;
            this.zDWsfFRp = i12 + 1;
            oyaOvpOs(8, i12, i10, null, bundle);
        }

        public int eLbhX59K(String str, String str2) {
            int i10 = this.ivfTYNl;
            this.ivfTYNl = i10 + 1;
            Bundle bundle = new Bundle();
            bundle.putString("routeId", str);
            bundle.putString("routeGroupId", str2);
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            oyaOvpOs(3, i11, i10, null, bundle);
            return i10;
        }

        public void eszJ2B0a(int i10, String str) {
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            oyaOvpOs(12, i11, i10, null, bundle);
        }

        public void ivfTYNl() {
            int size = this.oZ7qYn.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.mediarouter.media.W7Cnq5.LNd998w) this.oZ7qYn.valueAt(i10)).eszJ2B0a(null, null);
            }
            this.oZ7qYn.clear();
        }

        public void jAM6dcNA(int i10) {
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            oyaOvpOs(5, i11, i10, null, null);
        }

        public void mTWLV(int i10) {
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            oyaOvpOs(4, i11, i10, null, null);
        }

        public void n84TFkA9(CPitRVD cPitRVD) {
            int i10 = this.zDWsfFRp;
            this.zDWsfFRp = i10 + 1;
            oyaOvpOs(10, i10, 0, cPitRVD != null ? cPitRVD.eszJ2B0a() : null, null);
        }

        public void oZ7qYn(int i10) {
            Bv3FS.this.egsKh(this, i10);
        }

        public boolean osx7Pl0E(int i10, String str, Bundle bundle) {
            androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w = (androidx.mediarouter.media.W7Cnq5.LNd998w) this.oZ7qYn.get(i10);
            if (lNd998w == null) {
                return false;
            }
            this.oZ7qYn.remove(i10);
            lNd998w.eszJ2B0a(str, bundle);
            return true;
        }

        public final boolean oyaOvpOs(int i10, int i11, int i12, Object obj, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = i11;
            messageObtain.arg2 = i12;
            messageObtain.obj = obj;
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.eLbhX59K;
            try {
                this.eszJ2B0a.send(messageObtain);
                return true;
            } catch (DeadObjectException | RemoteException unused) {
                return false;
            }
        }

        public boolean q1ORKN(int i10) {
            if (i10 == this.dUI84) {
                this.dUI84 = 0;
                Bv3FS.this.f4bPf(this, "Registration failed");
            }
            androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w = (androidx.mediarouter.media.W7Cnq5.LNd998w) this.oZ7qYn.get(i10);
            if (lNd998w == null) {
                return true;
            }
            this.oZ7qYn.remove(i10);
            lNd998w.eszJ2B0a(null, null);
            return true;
        }

        public boolean qLLw0g(int i10, Bundle bundle) {
            if (this.osx7Pl0E == 0) {
                return false;
            }
            Bundle bundle2 = (Bundle) bundle.getParcelable("groupRoute");
            androidx.mediarouter.media.RFQ3AA8 rfq3aa8IvfTYNl = bundle2 != null ? androidx.mediarouter.media.RFQ3AA8.ivfTYNl(bundle2) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("dynamicRoutes");
            ArrayList arrayList = new ArrayList();
            Iterator it2 = parcelableArrayList.iterator();
            while (it2.hasNext()) {
                arrayList.add(androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8.eszJ2B0a((Bundle) it2.next()));
            }
            Bv3FS.this.ydGaB1bU(this, i10, rfq3aa8IvfTYNl, arrayList);
            return true;
        }

        public void rJCQt16(int i10, String str) {
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            oyaOvpOs(13, i11, i10, null, bundle);
        }

        public boolean rjljd6i(Bundle bundle) {
            if (this.osx7Pl0E == 0) {
                return false;
            }
            Bv3FS.this.ceTXybVl(this, androidx.mediarouter.media.N1vNRFSd.aXYSYCVY(bundle));
            return true;
        }

        public boolean rtsRj(int i10, Intent intent, androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w) {
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            if (!oyaOvpOs(9, i11, i10, intent, null)) {
                return false;
            }
            if (lNd998w == null) {
                return true;
            }
            this.oZ7qYn.put(i11, lNd998w);
            return true;
        }

        public void sMxPLer(int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i11);
            int i12 = this.zDWsfFRp;
            this.zDWsfFRp = i12 + 1;
            oyaOvpOs(6, i12, i10, null, bundle);
        }

        public boolean uTIfLNK0(int i10) {
            return true;
        }

        public boolean uYRSwDm(int i10, int i11, Bundle bundle) {
            if (this.osx7Pl0E != 0 || i10 != this.dUI84 || i11 < 1) {
                return false;
            }
            this.dUI84 = 0;
            this.osx7Pl0E = i11;
            Bv3FS.this.ceTXybVl(this, androidx.mediarouter.media.N1vNRFSd.aXYSYCVY(bundle));
            Bv3FS.this.myMyVU(this);
            return true;
        }

        public boolean yxejkub() {
            int i10 = this.zDWsfFRp;
            this.zDWsfFRp = i10 + 1;
            this.dUI84 = i10;
            if (!oyaOvpOs(1, i10, 4, null, null)) {
                return false;
            }
            try {
                this.eszJ2B0a.getBinder().linkToDeath(this, 0);
                return true;
            } catch (RemoteException unused) {
                binderDied();
                return false;
            }
        }

        public void zDWsfFRp() {
            oyaOvpOs(2, 0, 0, null, null);
            this.aXYSYCVY.eszJ2B0a();
            this.eszJ2B0a.getBinder().unlinkToDeath(this, 0);
            Bv3FS.this.i2VlO.post(new RunnableC0623MY3jR());
        }

        public void zPJpxWz(int i10, Bundle bundle) {
            androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w = (androidx.mediarouter.media.W7Cnq5.LNd998w) this.oZ7qYn.get(i10);
            if (bundle == null || !bundle.containsKey("routeId")) {
                lNd998w.eszJ2B0a("DynamicGroupRouteController is created without valid route id.", bundle);
            } else {
                this.oZ7qYn.remove(i10);
                lNd998w.aXYSYCVY(bundle);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Handler {
        public final WeakReference eszJ2B0a;

        public N1vNRFSd(MY3jR mY3jR) {
            this.eszJ2B0a = new WeakReference(mY3jR);
        }

        public final boolean aXYSYCVY(MY3jR mY3jR, int i10, int i11, int i12, Object obj, Bundle bundle) {
            switch (i10) {
                case 0:
                    mY3jR.q1ORKN(i11);
                    return true;
                case 1:
                    mY3jR.uTIfLNK0(i11);
                    return true;
                case 2:
                    if (obj == null || (obj instanceof Bundle)) {
                        return mY3jR.uYRSwDm(i11, i12, (Bundle) obj);
                    }
                    return false;
                case 3:
                    if (obj == null || (obj instanceof Bundle)) {
                        return mY3jR.dUI84(i11, (Bundle) obj);
                    }
                    return false;
                case 4:
                    if (obj == null || (obj instanceof Bundle)) {
                        return mY3jR.osx7Pl0E(i11, bundle == null ? null : bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR), (Bundle) obj);
                    }
                    return false;
                case 5:
                    if (obj == null || (obj instanceof Bundle)) {
                        return mY3jR.rjljd6i((Bundle) obj);
                    }
                    return false;
                case 6:
                    if (!(obj instanceof Bundle)) {
                        return false;
                    }
                    mY3jR.zPJpxWz(i11, (Bundle) obj);
                    return false;
                case 7:
                    if (obj == null || (obj instanceof Bundle)) {
                        return mY3jR.qLLw0g(i12, (Bundle) obj);
                    }
                    return false;
                case 8:
                    mY3jR.oZ7qYn(i12);
                    return false;
                default:
                    return false;
            }
        }

        public void eszJ2B0a() {
            this.eszJ2B0a.clear();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
            if (mY3jR == null || aXYSYCVY(mY3jR, message.what, message.arg1, message.arg2, message.obj, message.peekData()) || !Bv3FS.ytgMq) {
                return;
            }
            message.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY();

        void eLbhX59K(MY3jR mY3jR);

        int eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends androidx.mediarouter.media.LNd998w.N1vNRFSd implements RFQ3AA8 {
        public final String aXYSYCVY;
        public int dUI84;
        public boolean eLbhX59K;
        public final String eszJ2B0a;
        public int ivfTYNl;
        public MY3jR osx7Pl0E;
        public int zDWsfFRp = -1;

        public W7Cnq5(String str, String str2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
        }

        @Override // androidx.mediarouter.media.Bv3FS.RFQ3AA8
        public void aXYSYCVY() {
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR != null) {
                mY3jR.mTWLV(this.dUI84);
                this.osx7Pl0E = null;
                this.dUI84 = 0;
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void dUI84(int i10) {
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR != null) {
                mY3jR.bsO5Vo(this.dUI84, i10);
            } else {
                this.zDWsfFRp = i10;
                this.ivfTYNl = 0;
            }
        }

        @Override // androidx.mediarouter.media.Bv3FS.RFQ3AA8
        public void eLbhX59K(MY3jR mY3jR) {
            this.osx7Pl0E = mY3jR;
            int iELbhX59K = mY3jR.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY);
            this.dUI84 = iELbhX59K;
            if (this.eLbhX59K) {
                mY3jR.jAM6dcNA(iELbhX59K);
                int i10 = this.zDWsfFRp;
                if (i10 >= 0) {
                    mY3jR.bsO5Vo(this.dUI84, i10);
                    this.zDWsfFRp = -1;
                }
                int i11 = this.ivfTYNl;
                if (i11 != 0) {
                    mY3jR.eImdmIyv(this.dUI84, i11);
                    this.ivfTYNl = 0;
                }
            }
        }

        @Override // androidx.mediarouter.media.Bv3FS.RFQ3AA8
        public int eszJ2B0a() {
            return this.dUI84;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void ivfTYNl() {
            Bv3FS.this.sgXstV(this);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void oZ7qYn() {
            rjljd6i(0);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void osx7Pl0E() {
            this.eLbhX59K = true;
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR != null) {
                mY3jR.jAM6dcNA(this.dUI84);
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void rjljd6i(int i10) {
            this.eLbhX59K = false;
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR != null) {
                mY3jR.sMxPLer(this.dUI84, i10);
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public boolean zDWsfFRp(Intent intent, androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w) {
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR != null) {
                return mY3jR.rtsRj(this.dUI84, intent, lNd998w);
            }
            return false;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void zPJpxWz(int i10) {
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR != null) {
                mY3jR.eImdmIyv(this.dUI84, i10);
            } else {
                this.ivfTYNl += i10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends androidx.mediarouter.media.LNd998w.AAnYcst implements RFQ3AA8 {
        public String dUI84;
        public String oZ7qYn;
        public final String osx7Pl0E;
        public MY3jR q1ORKN;
        public int qLLw0g;
        public boolean rjljd6i;
        public int zPJpxWz = -1;
        public int uTIfLNK0 = -1;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends androidx.mediarouter.media.W7Cnq5.LNd998w {
            public MY3jR() {
            }

            @Override // androidx.mediarouter.media.W7Cnq5.LNd998w
            public void aXYSYCVY(Bundle bundle) {
                XbU7b.this.dUI84 = bundle.getString("groupableTitle");
                XbU7b.this.oZ7qYn = bundle.getString("transferableTitle");
            }

            @Override // androidx.mediarouter.media.W7Cnq5.LNd998w
            public void eszJ2B0a(String str, Bundle bundle) {
                Objects.toString(bundle);
            }
        }

        public XbU7b(String str) {
            this.osx7Pl0E = str;
        }

        @Override // androidx.mediarouter.media.Bv3FS.RFQ3AA8
        public void aXYSYCVY() {
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.mTWLV(this.uTIfLNK0);
                this.q1ORKN = null;
                this.uTIfLNK0 = 0;
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void dUI84(int i10) {
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.bsO5Vo(this.uTIfLNK0, i10);
            } else {
                this.zPJpxWz = i10;
                this.qLLw0g = 0;
            }
        }

        @Override // androidx.mediarouter.media.Bv3FS.RFQ3AA8
        public void eLbhX59K(MY3jR mY3jR) {
            MY3jR mY3jR2 = new MY3jR();
            this.q1ORKN = mY3jR;
            int iAXYSYCVY = mY3jR.aXYSYCVY(this.osx7Pl0E, mY3jR2);
            this.uTIfLNK0 = iAXYSYCVY;
            if (this.rjljd6i) {
                mY3jR.jAM6dcNA(iAXYSYCVY);
                int i10 = this.zPJpxWz;
                if (i10 >= 0) {
                    mY3jR.bsO5Vo(this.uTIfLNK0, i10);
                    this.zPJpxWz = -1;
                }
                int i11 = this.qLLw0g;
                if (i11 != 0) {
                    mY3jR.eImdmIyv(this.uTIfLNK0, i11);
                    this.qLLw0g = 0;
                }
            }
        }

        @Override // androidx.mediarouter.media.Bv3FS.RFQ3AA8
        public int eszJ2B0a() {
            return this.uTIfLNK0;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void ivfTYNl() {
            Bv3FS.this.sgXstV(this);
        }

        public void jAM6dcNA(androidx.mediarouter.media.RFQ3AA8 rfq3aa8, List list) {
            uTIfLNK0(rfq3aa8, list);
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void mTWLV(List list) {
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.c1pvtY(this.uTIfLNK0, list);
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void oZ7qYn() {
            rjljd6i(0);
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void osx7Pl0E() {
            this.rjljd6i = true;
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.jAM6dcNA(this.uTIfLNK0);
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public String q1ORKN() {
            return this.oZ7qYn;
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public String qLLw0g() {
            return this.dUI84;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void rjljd6i(int i10) {
            this.rjljd6i = false;
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.sMxPLer(this.uTIfLNK0, i10);
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void uYRSwDm(String str) {
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(this.uTIfLNK0, str);
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.AAnYcst
        public void yxejkub(String str) {
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.rJCQt16(this.uTIfLNK0, str);
            }
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public boolean zDWsfFRp(Intent intent, androidx.mediarouter.media.W7Cnq5.LNd998w lNd998w) {
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                return mY3jR.rtsRj(this.uTIfLNK0, intent, lNd998w);
            }
            return false;
        }

        @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
        public void zPJpxWz(int i10) {
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                mY3jR.eImdmIyv(this.uTIfLNK0, i10);
            } else {
                this.qLLw0g += i10;
            }
        }
    }

    public Bv3FS(Context context, ComponentName componentName) {
        super(context, new androidx.mediarouter.media.LNd998w.C0626LNd998w(componentName));
        this.zigsCJW = new ArrayList();
        this.dNE3s = componentName;
        this.i2VlO = new LNd998w();
    }

    public void aNB31q() {
        if (this.xnFvJEz == null && sVizei()) {
            hOK23P5();
            eTQUrp();
        }
    }

    public void ceTXybVl(MY3jR mY3jR, androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
        if (this.xnFvJEz == mY3jR) {
            if (ytgMq) {
                toString();
                Objects.toString(n1vNRFSd);
            }
            sMxPLer(n1vNRFSd);
        }
    }

    public void d3penA(MY3jR mY3jR) {
        if (this.xnFvJEz == mY3jR) {
            if (ytgMq) {
                toString();
            }
            gA0EO();
        }
    }

    public final void eTQUrp() {
        if (this.bBHqyf) {
            return;
        }
        boolean z10 = ytgMq;
        if (z10) {
            toString();
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.dNE3s);
        try {
            boolean zBindService = uYRSwDm().bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
            this.bBHqyf = zBindService;
            if (zBindService || !z10) {
                return;
            }
            toString();
        } catch (SecurityException unused) {
            if (ytgMq) {
                toString();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void egsKh(MY3jR mY3jR, int i10) {
        if (this.xnFvJEz == mY3jR) {
            RFQ3AA8 rfq3aa8Fk0tr = fk0tr(i10);
            AAnYcst aAnYcst = this.sRtu3PUY;
            if (aAnYcst != null && (rfq3aa8Fk0tr instanceof androidx.mediarouter.media.LNd998w.N1vNRFSd)) {
                aAnYcst.eszJ2B0a((androidx.mediarouter.media.LNd998w.N1vNRFSd) rfq3aa8Fk0tr);
            }
            sgXstV(rfq3aa8Fk0tr);
        }
    }

    public void f4bPf(MY3jR mY3jR, String str) {
        if (this.xnFvJEz == mY3jR) {
            if (ytgMq) {
                toString();
            }
            hOK23P5();
        }
    }

    public void fIz14cTt(AAnYcst aAnYcst) {
        this.sRtu3PUY = aAnYcst;
    }

    public final RFQ3AA8 fk0tr(int i10) {
        for (RFQ3AA8 rfq3aa8 : this.zigsCJW) {
            if (rfq3aa8.eszJ2B0a() == i10) {
                return rfq3aa8;
            }
        }
        return null;
    }

    public final void gA0EO() {
        if (this.xnFvJEz != null) {
            sMxPLer(null);
            this.cOkM2 = false;
            jdF33N();
            this.xnFvJEz.zDWsfFRp();
            this.xnFvJEz = null;
        }
    }

    public final void hOK23P5() {
        if (this.bBHqyf) {
            if (ytgMq) {
                toString();
            }
            this.bBHqyf = false;
            gA0EO();
            try {
                uYRSwDm().unbindService(this);
            } catch (IllegalArgumentException unused) {
                toString();
            }
        }
    }

    @Override // androidx.mediarouter.media.LNd998w
    public androidx.mediarouter.media.LNd998w.AAnYcst jAM6dcNA(String str) {
        if (str != null) {
            return nyeBEo(str);
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    public final void jdF33N() {
        int size = this.zigsCJW.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((RFQ3AA8) this.zigsCJW.get(i10)).aXYSYCVY();
        }
    }

    public void m7KrVcu() {
        if (this.ca3iT) {
            return;
        }
        if (ytgMq) {
            toString();
        }
        this.ca3iT = true;
        yiLiUsMh();
    }

    public final void mK94T() {
        int size = this.zigsCJW.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((RFQ3AA8) this.zigsCJW.get(i10)).eLbhX59K(this.xnFvJEz);
        }
    }

    public void myMyVU(MY3jR mY3jR) {
        if (this.xnFvJEz == mY3jR) {
            this.cOkM2 = true;
            mK94T();
            CPitRVD cPitRVDMTWLV = mTWLV();
            if (cPitRVDMTWLV != null) {
                this.xnFvJEz.n84TFkA9(cPitRVDMTWLV);
            }
        }
    }

    @Override // androidx.mediarouter.media.LNd998w
    public void n84TFkA9(CPitRVD cPitRVD) {
        if (this.cOkM2) {
            this.xnFvJEz.n84TFkA9(cPitRVD);
        }
        yiLiUsMh();
    }

    public final androidx.mediarouter.media.LNd998w.AAnYcst nyeBEo(String str) {
        androidx.mediarouter.media.N1vNRFSd n1vNRFSdYxejkub = yxejkub();
        if (n1vNRFSdYxejkub == null) {
            return null;
        }
        List listELbhX59K = n1vNRFSdYxejkub.eLbhX59K();
        int size = listELbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((androidx.mediarouter.media.RFQ3AA8) listELbhX59K.get(i10)).uTIfLNK0().equals(str)) {
                XbU7b xbU7b = new XbU7b(str);
                this.zigsCJW.add(xbU7b);
                if (this.cOkM2) {
                    xbU7b.eLbhX59K(this.xnFvJEz);
                }
                yiLiUsMh();
                return xbU7b;
            }
        }
        return null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z10 = ytgMq;
        if (z10) {
            toString();
        }
        if (this.bBHqyf) {
            gA0EO();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (!BcXKTU.eszJ2B0a(messenger)) {
                toString();
                return;
            }
            MY3jR mY3jR = new MY3jR(messenger);
            if (mY3jR.yxejkub()) {
                this.xnFvJEz = mY3jR;
            } else if (z10) {
                toString();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (ytgMq) {
            toString();
        }
        gA0EO();
    }

    @Override // androidx.mediarouter.media.LNd998w
    public androidx.mediarouter.media.LNd998w.N1vNRFSd oyaOvpOs(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return wtGiK9b(str, str2);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    public void rrOpSI() {
        if (this.ca3iT) {
            if (ytgMq) {
                toString();
            }
            this.ca3iT = false;
            yiLiUsMh();
        }
    }

    @Override // androidx.mediarouter.media.LNd998w
    public androidx.mediarouter.media.LNd998w.N1vNRFSd rtsRj(String str) {
        if (str != null) {
            return wtGiK9b(str, null);
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    public final boolean sVizei() {
        if (this.ca3iT) {
            return (mTWLV() == null && this.zigsCJW.isEmpty()) ? false : true;
        }
        return false;
    }

    public void sgXstV(RFQ3AA8 rfq3aa8) {
        this.zigsCJW.remove(rfq3aa8);
        rfq3aa8.aXYSYCVY();
        yiLiUsMh();
    }

    public String toString() {
        return "Service connection " + this.dNE3s.flattenToShortString();
    }

    public final androidx.mediarouter.media.LNd998w.N1vNRFSd wtGiK9b(String str, String str2) {
        androidx.mediarouter.media.N1vNRFSd n1vNRFSdYxejkub = yxejkub();
        if (n1vNRFSdYxejkub == null) {
            return null;
        }
        List listELbhX59K = n1vNRFSdYxejkub.eLbhX59K();
        int size = listELbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((androidx.mediarouter.media.RFQ3AA8) listELbhX59K.get(i10)).uTIfLNK0().equals(str)) {
                W7Cnq5 w7Cnq5 = new W7Cnq5(str, str2);
                this.zigsCJW.add(w7Cnq5);
                if (this.cOkM2) {
                    w7Cnq5.eLbhX59K(this.xnFvJEz);
                }
                yiLiUsMh();
                return w7Cnq5;
            }
        }
        return null;
    }

    public void ydGaB1bU(MY3jR mY3jR, int i10, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, List list) {
        if (this.xnFvJEz == mY3jR) {
            if (ytgMq) {
                toString();
                Objects.toString(list);
            }
            RFQ3AA8 rfq3aa8Fk0tr = fk0tr(i10);
            if (rfq3aa8Fk0tr instanceof XbU7b) {
                ((XbU7b) rfq3aa8Fk0tr).jAM6dcNA(rfq3aa8, list);
            }
        }
    }

    public final void yiLiUsMh() {
        if (sVizei()) {
            eTQUrp();
        } else {
            hOK23P5();
        }
    }

    public boolean z3luKc(String str, String str2) {
        return this.dNE3s.getPackageName().equals(str) && this.dNE3s.getClassName().equals(str2);
    }
}
