package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import ay2txtgj.ItX6BnZf;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.LongCompanionObject;
import muq3905x.H8UuVVi;
import muq3905x.JmXmcSi;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import w071tq0.CPitRVD;
import zy642j.LksRT6;
import zy642j.PGzD6265;
import zy642j.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements com.google.android.exoplayer2.drm.LNd998w {
    public final JQAVH aXYSYCVY;
    public byte[] bsO5Vo;
    public JQAVH.LNd998w c1pvtY;
    public final boolean dUI84;
    public final InterfaceC0842MY3jR eLbhX59K;
    public final List eszJ2B0a;
    public final int ivfTYNl;
    public RFQ3AA8 jAM6dcNA;
    public int mTWLV;
    public byte[] n84TFkA9;
    public final HashMap oZ7qYn;
    public final boolean osx7Pl0E;
    public com.google.android.exoplayer2.drm.LNd998w.MY3jR oyaOvpOs;
    public final VVpVRy q1ORKN;
    public final CPitRVD qLLw0g;
    public HandlerThread rJCQt16;
    public final t3jmd7k.HicDZW rjljd6i;
    public btej7.AAnYcst rtsRj;
    public JQAVH.MY3jR sMxPLer;
    public final UUID uTIfLNK0;
    public final N1vNRFSd uYRSwDm;
    public int yxejkub;
    public final AAnYcst zDWsfFRp;
    public final ItX6BnZf zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(MY3jR mY3jR, int i10);

        void eszJ2B0a(MY3jR mY3jR, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final boolean aXYSYCVY;
        public final long eLbhX59K;
        public final long eszJ2B0a;
        public int ivfTYNl;
        public final Object zDWsfFRp;

        public LNd998w(long j10, boolean z10, long j11, Object obj) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = j11;
            this.zDWsfFRp = obj;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0842MY3jR {
        void aXYSYCVY(MY3jR mY3jR);

        void eLbhX59K();

        void eszJ2B0a(Exception exc, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends Handler {
        public N1vNRFSd(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 0) {
                MY3jR.this.eTQUrp(obj, obj2);
            } else {
                if (i10 != 1) {
                    return;
                }
                MY3jR.this.n84TFkA9(obj, obj2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends Handler {
        public boolean eszJ2B0a;

        public RFQ3AA8(Looper looper) {
            super(looper);
        }

        public void aXYSYCVY(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new LNd998w(JmXmcSi.eszJ2B0a(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void eLbhX59K() {
            removeCallbacksAndMessages(null);
            this.eszJ2B0a = true;
        }

        public final boolean eszJ2B0a(Message message, RkdvoZ rkdvoZ) {
            LNd998w lNd998w = (LNd998w) message.obj;
            if (!lNd998w.aXYSYCVY) {
                return false;
            }
            int i10 = lNd998w.ivfTYNl + 1;
            lNd998w.ivfTYNl = i10;
            if (i10 > MY3jR.this.zPJpxWz.aXYSYCVY(3)) {
                return false;
            }
            long jELbhX59K = MY3jR.this.zPJpxWz.eLbhX59K(new ItX6BnZf.MY3jR(new JmXmcSi(lNd998w.eszJ2B0a, rkdvoZ.dataSpec, rkdvoZ.uriAfterRedirects, rkdvoZ.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - lNd998w.eLbhX59K, rkdvoZ.bytesLoaded), new H8UuVVi(3), rkdvoZ.getCause() instanceof IOException ? (IOException) rkdvoZ.getCause() : new XbU7b(rkdvoZ.getCause()), lNd998w.ivfTYNl));
            if (jELbhX59K == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.eszJ2B0a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jELbhX59K);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objAXYSYCVY;
            LNd998w lNd998w = (LNd998w) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 0) {
                    MY3jR mY3jR = MY3jR.this;
                    objAXYSYCVY = mY3jR.q1ORKN.aXYSYCVY(mY3jR.uTIfLNK0, (JQAVH.LNd998w) lNd998w.zDWsfFRp);
                } else {
                    if (i10 != 1) {
                        throw new RuntimeException();
                    }
                    MY3jR mY3jR2 = MY3jR.this;
                    objAXYSYCVY = mY3jR2.q1ORKN.eszJ2B0a(mY3jR2.uTIfLNK0, (JQAVH.MY3jR) lNd998w.zDWsfFRp);
                }
            } catch (RkdvoZ e10) {
                boolean zEszJ2B0a = eszJ2B0a(message, e10);
                objAXYSYCVY = e10;
                if (zEszJ2B0a) {
                    return;
                }
            } catch (Exception e11) {
                O5Z56VT6.zPJpxWz("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objAXYSYCVY = e11;
            }
            MY3jR.this.zPJpxWz.eszJ2B0a(lNd998w.eszJ2B0a);
            synchronized (this) {
                try {
                    if (!this.eszJ2B0a) {
                        MY3jR.this.uYRSwDm.obtainMessage(message.what, Pair.create(lNd998w.zDWsfFRp, objAXYSYCVY)).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends IOException {
        public XbU7b(Throwable th2) {
            super(th2);
        }
    }

    public MY3jR(UUID uuid, JQAVH jqavh, InterfaceC0842MY3jR interfaceC0842MY3jR, AAnYcst aAnYcst, List list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap map, VVpVRy vVpVRy, Looper looper, ItX6BnZf itX6BnZf, CPitRVD cPitRVD) {
        if (i10 == 1 || i10 == 3) {
            t3jmd7k.MY3jR.ivfTYNl(bArr);
        }
        this.uTIfLNK0 = uuid;
        this.eLbhX59K = interfaceC0842MY3jR;
        this.zDWsfFRp = aAnYcst;
        this.aXYSYCVY = jqavh;
        this.ivfTYNl = i10;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
        if (bArr != null) {
            this.bsO5Vo = bArr;
            this.eszJ2B0a = null;
        } else {
            this.eszJ2B0a = Collections.unmodifiableList((List) t3jmd7k.MY3jR.ivfTYNl(list));
        }
        this.oZ7qYn = map;
        this.q1ORKN = vVpVRy;
        this.rjljd6i = new t3jmd7k.HicDZW();
        this.zPJpxWz = itX6BnZf;
        this.qLLw0g = cPitRVD;
        this.yxejkub = 2;
        this.uYRSwDm = new N1vNRFSd(looper);
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public final com.google.android.exoplayer2.drm.LNd998w.MY3jR aXYSYCVY() {
        if (this.yxejkub == 1) {
            return this.oyaOvpOs;
        }
        return null;
    }

    public final void bsO5Vo(Exception exc, boolean z10) {
        if (exc instanceof NotProvisionedException) {
            this.eLbhX59K.aXYSYCVY(this);
        } else {
            oyaOvpOs(exc, z10 ? 1 : 2);
        }
    }

    public void c1pvtY(int i10) {
        if (i10 != 2) {
            return;
        }
        sMxPLer();
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public void dUI84(com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR) {
        int i10 = this.mTWLV;
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(51);
            sb2.append("Session reference count less than zero: ");
            sb2.append(i10);
            O5Z56VT6.eLbhX59K("DefaultDrmSession", sb2.toString());
            this.mTWLV = 0;
        }
        if (mY3jR != null) {
            this.rjljd6i.aXYSYCVY(mY3jR);
        }
        int i11 = this.mTWLV + 1;
        this.mTWLV = i11;
        if (i11 == 1) {
            t3jmd7k.MY3jR.osx7Pl0E(this.yxejkub == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.rJCQt16 = handlerThread;
            handlerThread.start();
            this.jAM6dcNA = new RFQ3AA8(this.rJCQt16.getLooper());
            if (nyeBEo()) {
                mTWLV(true);
            }
        } else if (mY3jR != null && rtsRj() && this.rjljd6i.count(mY3jR) == 1) {
            mY3jR.qLLw0g(this.yxejkub);
        }
        this.zDWsfFRp.aXYSYCVY(this, this.mTWLV);
    }

    public void eImdmIyv() {
        if (nyeBEo()) {
            mTWLV(true);
        }
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public boolean eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final void eTQUrp(Object obj, Object obj2) {
        if (obj == this.c1pvtY) {
            if (this.yxejkub == 2 || rtsRj()) {
                this.c1pvtY = null;
                if (obj2 instanceof Exception) {
                    this.eLbhX59K.eszJ2B0a((Exception) obj2, false);
                    return;
                }
                try {
                    this.aXYSYCVY.oZ7qYn((byte[]) obj2);
                    this.eLbhX59K.eLbhX59K();
                } catch (Exception e10) {
                    this.eLbhX59K.eszJ2B0a(e10, true);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public void eszJ2B0a(com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR) {
        int i10 = this.mTWLV;
        if (i10 <= 0) {
            O5Z56VT6.eLbhX59K("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.mTWLV = i11;
        if (i11 == 0) {
            this.yxejkub = 0;
            ((N1vNRFSd) YcaGN.zPJpxWz(this.uYRSwDm)).removeCallbacksAndMessages(null);
            ((RFQ3AA8) YcaGN.zPJpxWz(this.jAM6dcNA)).eLbhX59K();
            this.jAM6dcNA = null;
            ((HandlerThread) YcaGN.zPJpxWz(this.rJCQt16)).quit();
            this.rJCQt16 = null;
            this.rtsRj = null;
            this.oyaOvpOs = null;
            this.sMxPLer = null;
            this.c1pvtY = null;
            byte[] bArr = this.n84TFkA9;
            if (bArr != null) {
                this.aXYSYCVY.q1ORKN(bArr);
                this.n84TFkA9 = null;
            }
        }
        if (mY3jR != null) {
            this.rjljd6i.eLbhX59K(mY3jR);
            if (this.rjljd6i.count(mY3jR) == 0) {
                mY3jR.uTIfLNK0();
            }
        }
        this.zDWsfFRp.eszJ2B0a(this, this.mTWLV);
    }

    public final boolean gA0EO() {
        try {
            this.aXYSYCVY.zDWsfFRp(this.n84TFkA9, this.bsO5Vo);
            return true;
        } catch (Exception e10) {
            oyaOvpOs(e10, 1);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public final int getState() {
        return this.yxejkub;
    }

    public boolean jAM6dcNA(byte[] bArr) {
        return Arrays.equals(this.n84TFkA9, bArr);
    }

    public void jdF33N() {
        this.c1pvtY = this.aXYSYCVY.aXYSYCVY();
        ((RFQ3AA8) YcaGN.zPJpxWz(this.jAM6dcNA)).aXYSYCVY(0, t3jmd7k.MY3jR.ivfTYNl(this.c1pvtY), true);
    }

    public void mK94T(Exception exc, boolean z10) {
        oyaOvpOs(exc, z10 ? 1 : 3);
    }

    public final void mTWLV(boolean z10) {
        if (this.dUI84) {
            return;
        }
        byte[] bArr = (byte[]) YcaGN.zPJpxWz(this.n84TFkA9);
        int i10 = this.ivfTYNl;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.bsO5Vo == null || gA0EO()) {
                    wtGiK9b(bArr, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            t3jmd7k.MY3jR.ivfTYNl(this.bsO5Vo);
            t3jmd7k.MY3jR.ivfTYNl(this.n84TFkA9);
            wtGiK9b(this.bsO5Vo, 3, z10);
            return;
        }
        if (this.bsO5Vo == null) {
            wtGiK9b(bArr, 1, z10);
            return;
        }
        if (this.yxejkub == 4 || gA0EO()) {
            long jRJCQt16 = rJCQt16();
            if (this.ivfTYNl != 0 || jRJCQt16 > 60) {
                if (jRJCQt16 <= 0) {
                    oyaOvpOs(new LksRT6(), 2);
                    return;
                } else {
                    this.yxejkub = 4;
                    yxejkub(new t3jmd7k.GU39Hcg() { // from class: zy642j.RFQ3AA8
                        @Override // t3jmd7k.GU39Hcg
                        public final void accept(Object obj) {
                            ((com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR) obj).zPJpxWz();
                        }
                    });
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder(88);
            sb2.append("Offline license has expired or will expire soon. Remaining seconds: ");
            sb2.append(jRJCQt16);
            O5Z56VT6.aXYSYCVY("DefaultDrmSession", sb2.toString());
            wtGiK9b(bArr, 2, z10);
        }
    }

    public final void n84TFkA9(Object obj, Object obj2) {
        if (obj == this.sMxPLer && rtsRj()) {
            this.sMxPLer = null;
            if (obj2 instanceof Exception) {
                bsO5Vo((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.ivfTYNl == 3) {
                    this.aXYSYCVY.dUI84((byte[]) YcaGN.zPJpxWz(this.bsO5Vo), bArr);
                    yxejkub(new t3jmd7k.GU39Hcg() { // from class: zy642j.N1vNRFSd
                        @Override // t3jmd7k.GU39Hcg
                        public final void accept(Object obj3) {
                            ((com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR) obj3).rjljd6i();
                        }
                    });
                    return;
                }
                byte[] bArrDUI84 = this.aXYSYCVY.dUI84(this.n84TFkA9, bArr);
                int i10 = this.ivfTYNl;
                if ((i10 == 2 || (i10 == 0 && this.bsO5Vo != null)) && bArrDUI84 != null && bArrDUI84.length != 0) {
                    this.bsO5Vo = bArrDUI84;
                }
                this.yxejkub = 4;
                yxejkub(new t3jmd7k.GU39Hcg() { // from class: zy642j.XbU7b
                    @Override // t3jmd7k.GU39Hcg
                    public final void accept(Object obj3) {
                        ((com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR) obj3).oZ7qYn();
                    }
                });
            } catch (Exception e10) {
                bsO5Vo(e10, true);
            }
        }
    }

    public final boolean nyeBEo() {
        if (rtsRj()) {
            return true;
        }
        try {
            byte[] bArrELbhX59K = this.aXYSYCVY.eLbhX59K();
            this.n84TFkA9 = bArrELbhX59K;
            this.aXYSYCVY.osx7Pl0E(bArrELbhX59K, this.qLLw0g);
            this.rtsRj = this.aXYSYCVY.zPJpxWz(this.n84TFkA9);
            final int i10 = 3;
            this.yxejkub = 3;
            yxejkub(new t3jmd7k.GU39Hcg() { // from class: zy642j.AAnYcst
                @Override // t3jmd7k.GU39Hcg
                public final void accept(Object obj) {
                    ((com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR) obj).qLLw0g(i10);
                }
            });
            t3jmd7k.MY3jR.ivfTYNl(this.n84TFkA9);
            return true;
        } catch (NotProvisionedException unused) {
            this.eLbhX59K.aXYSYCVY(this);
            return false;
        } catch (Exception e10) {
            oyaOvpOs(e10, 1);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public final UUID oZ7qYn() {
        return this.uTIfLNK0;
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public Map osx7Pl0E() {
        byte[] bArr = this.n84TFkA9;
        if (bArr == null) {
            return null;
        }
        return this.aXYSYCVY.eszJ2B0a(bArr);
    }

    public final void oyaOvpOs(final Exception exc, int i10) {
        this.oyaOvpOs = new com.google.android.exoplayer2.drm.LNd998w.MY3jR(exc, W7Cnq5.eszJ2B0a(exc, i10));
        O5Z56VT6.zDWsfFRp("DefaultDrmSession", "DRM session error", exc);
        yxejkub(new t3jmd7k.GU39Hcg() { // from class: zy642j.LNd998w
            @Override // t3jmd7k.GU39Hcg
            public final void accept(Object obj) {
                ((com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR) obj).q1ORKN(exc);
            }
        });
        if (this.yxejkub != 4) {
            this.yxejkub = 1;
        }
    }

    public final long rJCQt16() {
        if (!com.google.android.exoplayer2.O5Z56VT6.zDWsfFRp.equals(this.uTIfLNK0)) {
            return LongCompanionObject.MAX_VALUE;
        }
        Pair pair = (Pair) t3jmd7k.MY3jR.ivfTYNl(PGzD6265.aXYSYCVY(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public boolean rjljd6i(String str) {
        return this.aXYSYCVY.qLLw0g((byte[]) t3jmd7k.MY3jR.oZ7qYn(this.n84TFkA9), str);
    }

    public final boolean rtsRj() {
        int i10 = this.yxejkub;
        return i10 == 3 || i10 == 4;
    }

    public final void sMxPLer() {
        if (this.ivfTYNl == 0 && this.yxejkub == 4) {
            YcaGN.zPJpxWz(this.n84TFkA9);
            mTWLV(false);
        }
    }

    public final void wtGiK9b(byte[] bArr, int i10, boolean z10) {
        try {
            this.sMxPLer = this.aXYSYCVY.uTIfLNK0(bArr, this.eszJ2B0a, i10, this.oZ7qYn);
            ((RFQ3AA8) YcaGN.zPJpxWz(this.jAM6dcNA)).aXYSYCVY(1, t3jmd7k.MY3jR.ivfTYNl(this.sMxPLer), z10);
        } catch (Exception e10) {
            bsO5Vo(e10, true);
        }
    }

    public final void yxejkub(t3jmd7k.GU39Hcg gU39Hcg) {
        Iterator it2 = this.rjljd6i.elementSet().iterator();
        while (it2.hasNext()) {
            gU39Hcg.accept((com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR) it2.next());
        }
    }

    @Override // com.google.android.exoplayer2.drm.LNd998w
    public final btej7.AAnYcst zDWsfFRp() {
        return this.rtsRj;
    }
}
