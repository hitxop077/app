package com.google.android.exoplayer2.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import ay2txtgj.ItX6BnZf;
import ay2txtgj.RkdvoZ;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.O5Z56VT6;
import com.google.android.exoplayer2.OTtpwH;
import com.google.common.collect.Acgsei;
import com.google.common.collect.GAJbYy;
import com.google.common.collect.NrgHOGN;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import t3jmd7k.XR9Xco;
import t3jmd7k.YcaGN;
import w071tq0.CPitRVD;
import zy642j.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst implements com.google.android.exoplayer2.drm.XbU7b {
    public Handler bsO5Vo;
    public byte[] c1pvtY;
    public final boolean dUI84;
    public CPitRVD eImdmIyv;
    public final UUID eLbhX59K;
    public final VVpVRy ivfTYNl;
    public JQAVH jAM6dcNA;
    public volatile LNd998w mK94T;
    public final Set mTWLV;
    public Looper n84TFkA9;
    public final int[] oZ7qYn;
    public final HashMap osx7Pl0E;
    public com.google.android.exoplayer2.drm.MY3jR oyaOvpOs;
    public final GU39Hcg q1ORKN;
    public final ItX6BnZf qLLw0g;
    public int rJCQt16;
    public final boolean rjljd6i;
    public com.google.android.exoplayer2.drm.MY3jR rtsRj;
    public int sMxPLer;
    public final long uTIfLNK0;
    public final List uYRSwDm;
    public final Set yxejkub;
    public final JQAVH.RFQ3AA8 zDWsfFRp;
    public final W7Cnq5 zPJpxWz;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0841AAnYcst {
        public boolean osx7Pl0E;
        public boolean zDWsfFRp;
        public final HashMap eszJ2B0a = new HashMap();
        public UUID aXYSYCVY = O5Z56VT6.zDWsfFRp;
        public JQAVH.RFQ3AA8 eLbhX59K = Lx1jI.zDWsfFRp;
        public ItX6BnZf dUI84 = new RkdvoZ();
        public int[] ivfTYNl = new int[0];
        public long oZ7qYn = 300000;

        public C0841AAnYcst aXYSYCVY(boolean z10) {
            this.zDWsfFRp = z10;
            return this;
        }

        public C0841AAnYcst eLbhX59K(boolean z10) {
            this.osx7Pl0E = z10;
            return this;
        }

        public AAnYcst eszJ2B0a(VVpVRy vVpVRy) {
            return new AAnYcst(this.aXYSYCVY, this.eLbhX59K, vVpVRy, this.eszJ2B0a, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn);
        }

        public C0841AAnYcst ivfTYNl(UUID uuid, JQAVH.RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = (UUID) t3jmd7k.MY3jR.ivfTYNl(uuid);
            this.eLbhX59K = (JQAVH.RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl(rfq3aa8);
            return this;
        }

        public C0841AAnYcst zDWsfFRp(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                t3jmd7k.MY3jR.eszJ2B0a(z10);
            }
            this.ivfTYNl = (int[]) iArr.clone();
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements com.google.android.exoplayer2.drm.MY3jR.AAnYcst {
        public GU39Hcg() {
        }

        @Override // com.google.android.exoplayer2.drm.MY3jR.AAnYcst
        public void aXYSYCVY(com.google.android.exoplayer2.drm.MY3jR mY3jR, int i10) {
            if (AAnYcst.this.uTIfLNK0 != -9223372036854775807L) {
                AAnYcst.this.mTWLV.remove(mY3jR);
                ((Handler) t3jmd7k.MY3jR.ivfTYNl(AAnYcst.this.bsO5Vo)).removeCallbacksAndMessages(mY3jR);
            }
        }

        @Override // com.google.android.exoplayer2.drm.MY3jR.AAnYcst
        public void eszJ2B0a(final com.google.android.exoplayer2.drm.MY3jR mY3jR, int i10) {
            if (i10 == 1 && AAnYcst.this.rJCQt16 > 0 && AAnYcst.this.uTIfLNK0 != -9223372036854775807L) {
                AAnYcst.this.mTWLV.add(mY3jR);
                ((Handler) t3jmd7k.MY3jR.ivfTYNl(AAnYcst.this.bsO5Vo)).postAtTime(new Runnable() { // from class: zy642j.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        mY3jR.eszJ2B0a(null);
                    }
                }, mY3jR, SystemClock.uptimeMillis() + AAnYcst.this.uTIfLNK0);
            } else if (i10 == 0) {
                AAnYcst.this.uYRSwDm.remove(mY3jR);
                if (AAnYcst.this.rtsRj == mY3jR) {
                    AAnYcst.this.rtsRj = null;
                }
                if (AAnYcst.this.oyaOvpOs == mY3jR) {
                    AAnYcst.this.oyaOvpOs = null;
                }
                AAnYcst.this.zPJpxWz.zDWsfFRp(mY3jR);
                if (AAnYcst.this.uTIfLNK0 != -9223372036854775807L) {
                    ((Handler) t3jmd7k.MY3jR.ivfTYNl(AAnYcst.this.bsO5Vo)).removeCallbacksAndMessages(mY3jR);
                    AAnYcst.this.mTWLV.remove(mY3jR);
                }
            }
            AAnYcst.this.wtGiK9b();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends Handler {
        public LNd998w(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (com.google.android.exoplayer2.drm.MY3jR mY3jR : AAnYcst.this.uYRSwDm) {
                if (mY3jR.jAM6dcNA(bArr)) {
                    mY3jR.c1pvtY(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Exception {
        private N1vNRFSd(UUID uuid) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 29);
            sb2.append("Media does not support uuid: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements JQAVH.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // com.google.android.exoplayer2.drm.JQAVH.AAnYcst
        public void eszJ2B0a(JQAVH jqavh, byte[] bArr, int i10, int i11, byte[] bArr2) {
            ((LNd998w) t3jmd7k.MY3jR.ivfTYNl(AAnYcst.this.mK94T)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements com.google.android.exoplayer2.drm.MY3jR.InterfaceC0842MY3jR {
        public com.google.android.exoplayer2.drm.MY3jR aXYSYCVY;
        public final Set eszJ2B0a = new HashSet();

        public W7Cnq5(AAnYcst aAnYcst) {
        }

        @Override // com.google.android.exoplayer2.drm.MY3jR.InterfaceC0842MY3jR
        public void aXYSYCVY(com.google.android.exoplayer2.drm.MY3jR mY3jR) {
            this.eszJ2B0a.add(mY3jR);
            if (this.aXYSYCVY != null) {
                return;
            }
            this.aXYSYCVY = mY3jR;
            mY3jR.jdF33N();
        }

        @Override // com.google.android.exoplayer2.drm.MY3jR.InterfaceC0842MY3jR
        public void eLbhX59K() {
            this.aXYSYCVY = null;
            UhFXwfhx uhFXwfhxCopyOf = UhFXwfhx.copyOf((Collection) this.eszJ2B0a);
            this.eszJ2B0a.clear();
            Acgsei it2 = uhFXwfhxCopyOf.iterator();
            while (it2.hasNext()) {
                ((com.google.android.exoplayer2.drm.MY3jR) it2.next()).eImdmIyv();
            }
        }

        @Override // com.google.android.exoplayer2.drm.MY3jR.InterfaceC0842MY3jR
        public void eszJ2B0a(Exception exc, boolean z10) {
            this.aXYSYCVY = null;
            UhFXwfhx uhFXwfhxCopyOf = UhFXwfhx.copyOf((Collection) this.eszJ2B0a);
            this.eszJ2B0a.clear();
            Acgsei it2 = uhFXwfhxCopyOf.iterator();
            while (it2.hasNext()) {
                ((com.google.android.exoplayer2.drm.MY3jR) it2.next()).mK94T(exc, z10);
            }
        }

        public void zDWsfFRp(com.google.android.exoplayer2.drm.MY3jR mY3jR) {
            this.eszJ2B0a.remove(mY3jR);
            if (this.aXYSYCVY == mY3jR) {
                this.aXYSYCVY = null;
                if (this.eszJ2B0a.isEmpty()) {
                    return;
                }
                com.google.android.exoplayer2.drm.MY3jR mY3jR2 = (com.google.android.exoplayer2.drm.MY3jR) this.eszJ2B0a.iterator().next();
                this.aXYSYCVY = mY3jR2;
                mY3jR2.jdF33N();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements com.google.android.exoplayer2.drm.XbU7b.AAnYcst {
        public final com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR aXYSYCVY;
        public com.google.android.exoplayer2.drm.LNd998w eLbhX59K;
        public boolean zDWsfFRp;

        public XbU7b(com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR) {
            this.aXYSYCVY = mY3jR;
        }

        public static /* synthetic */ void aXYSYCVY(XbU7b xbU7b, LzHtV lzHtV) {
            if (AAnYcst.this.rJCQt16 == 0 || xbU7b.zDWsfFRp) {
                return;
            }
            AAnYcst aAnYcst = AAnYcst.this;
            xbU7b.eLbhX59K = aAnYcst.oyaOvpOs((Looper) t3jmd7k.MY3jR.ivfTYNl(aAnYcst.n84TFkA9), xbU7b.aXYSYCVY, lzHtV, false);
            AAnYcst.this.yxejkub.add(xbU7b);
        }

        public static /* synthetic */ void eLbhX59K(XbU7b xbU7b) {
            if (xbU7b.zDWsfFRp) {
                return;
            }
            com.google.android.exoplayer2.drm.LNd998w lNd998w = xbU7b.eLbhX59K;
            if (lNd998w != null) {
                lNd998w.eszJ2B0a(xbU7b.aXYSYCVY);
            }
            AAnYcst.this.yxejkub.remove(xbU7b);
            xbU7b.zDWsfFRp = true;
        }

        @Override // com.google.android.exoplayer2.drm.XbU7b.AAnYcst
        public void release() {
            YcaGN.sgCXktTD((Handler) t3jmd7k.MY3jR.ivfTYNl(AAnYcst.this.bsO5Vo), new Runnable() { // from class: zy642j.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.exoplayer2.drm.AAnYcst.XbU7b.eLbhX59K(this.njNibPNp);
                }
            });
        }

        public void zDWsfFRp(final LzHtV lzHtV) {
            ((Handler) t3jmd7k.MY3jR.ivfTYNl(AAnYcst.this.bsO5Vo)).post(new Runnable() { // from class: zy642j.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.exoplayer2.drm.AAnYcst.XbU7b.aXYSYCVY(this.njNibPNp, lzHtV);
                }
            });
        }
    }

    public static List eImdmIyv(DrmInitData drmInitData, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(drmInitData.zYD7SXW6);
        for (int i10 = 0; i10 < drmInitData.zYD7SXW6; i10++) {
            DrmInitData.SchemeData schemeDataELbhX59K = drmInitData.eLbhX59K(i10);
            if ((schemeDataELbhX59K.aXYSYCVY(uuid) || (O5Z56VT6.eLbhX59K.equals(uuid) && schemeDataELbhX59K.aXYSYCVY(O5Z56VT6.aXYSYCVY))) && (schemeDataELbhX59K.xINpNt2d != null || z10)) {
                arrayList.add(schemeDataELbhX59K);
            }
        }
        return arrayList;
    }

    public static boolean n84TFkA9(com.google.android.exoplayer2.drm.LNd998w lNd998w) {
        if (lNd998w.getState() == 1) {
            return YcaGN.eszJ2B0a < 19 || (((com.google.android.exoplayer2.drm.LNd998w.MY3jR) t3jmd7k.MY3jR.ivfTYNl(lNd998w.aXYSYCVY())).getCause() instanceof ResourceBusyException);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.XbU7b
    public com.google.android.exoplayer2.drm.LNd998w aXYSYCVY(com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR, LzHtV lzHtV) {
        t3jmd7k.MY3jR.osx7Pl0E(this.rJCQt16 > 0);
        t3jmd7k.MY3jR.oZ7qYn(this.n84TFkA9);
        return oyaOvpOs(this.n84TFkA9, mY3jR, lzHtV, true);
    }

    public final boolean bsO5Vo(DrmInitData drmInitData) {
        if (this.c1pvtY != null) {
            return true;
        }
        if (eImdmIyv(drmInitData, this.eLbhX59K, true).isEmpty()) {
            if (drmInitData.zYD7SXW6 != 1 || !drmInitData.eLbhX59K(0).aXYSYCVY(O5Z56VT6.aXYSYCVY)) {
                return false;
            }
            String strValueOf = String.valueOf(this.eLbhX59K);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 72);
            sb2.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb2.append(strValueOf);
            t3jmd7k.O5Z56VT6.rjljd6i("DefaultDrmSessionMgr", sb2.toString());
        }
        String str = drmInitData.gmzPK;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        if ("cbcs".equals(str)) {
            return YcaGN.eszJ2B0a >= 25;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    public final com.google.android.exoplayer2.drm.MY3jR c1pvtY(List list, boolean z10, com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR, boolean z11) {
        com.google.android.exoplayer2.drm.MY3jR mY3jRSMxPLer = sMxPLer(list, z10, mY3jR);
        if (n84TFkA9(mY3jRSMxPLer) && !this.mTWLV.isEmpty()) {
            jdF33N();
            z3luKc(mY3jRSMxPLer, mY3jR);
            mY3jRSMxPLer = sMxPLer(list, z10, mY3jR);
        }
        if (!n84TFkA9(mY3jRSMxPLer) || !z11 || this.yxejkub.isEmpty()) {
            return mY3jRSMxPLer;
        }
        gA0EO();
        if (!this.mTWLV.isEmpty()) {
            jdF33N();
        }
        z3luKc(mY3jRSMxPLer, mY3jR);
        return sMxPLer(list, z10, mY3jR);
    }

    @Override // com.google.android.exoplayer2.drm.XbU7b
    public final void dUI84() {
        int i10 = this.rJCQt16;
        this.rJCQt16 = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.jAM6dcNA == null) {
            JQAVH jqavhEszJ2B0a = this.zDWsfFRp.eszJ2B0a(this.eLbhX59K);
            this.jAM6dcNA = jqavhEszJ2B0a;
            jqavhEszJ2B0a.ivfTYNl(new RFQ3AA8());
        } else if (this.uTIfLNK0 != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.uYRSwDm.size(); i11++) {
                ((com.google.android.exoplayer2.drm.MY3jR) this.uYRSwDm.get(i11)).dUI84(null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.XbU7b
    public com.google.android.exoplayer2.drm.XbU7b.AAnYcst eLbhX59K(com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR, LzHtV lzHtV) {
        t3jmd7k.MY3jR.osx7Pl0E(this.rJCQt16 > 0);
        t3jmd7k.MY3jR.oZ7qYn(this.n84TFkA9);
        XbU7b xbU7b = new XbU7b(mY3jR);
        xbU7b.zDWsfFRp(lzHtV);
        return xbU7b;
    }

    public final com.google.android.exoplayer2.drm.LNd998w eTQUrp(int i10, boolean z10) {
        JQAVH jqavh = (JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.jAM6dcNA);
        if ((jqavh.rjljd6i() == 2 && NUIvmoc.zDWsfFRp) || YcaGN.zgyCN88q(this.oZ7qYn, i10) == -1 || jqavh.rjljd6i() == 1) {
            return null;
        }
        com.google.android.exoplayer2.drm.MY3jR mY3jR = this.rtsRj;
        if (mY3jR == null) {
            com.google.android.exoplayer2.drm.MY3jR mY3jRC1pvtY = c1pvtY(UhFXwfhx.of(), true, null, z10);
            this.uYRSwDm.add(mY3jRC1pvtY);
            this.rtsRj = mY3jRC1pvtY;
        } else {
            mY3jR.dUI84(null);
        }
        return this.rtsRj;
    }

    @Override // com.google.android.exoplayer2.drm.XbU7b
    public void eszJ2B0a(Looper looper, CPitRVD cPitRVD) {
        mK94T(looper);
        this.eImdmIyv = cPitRVD;
    }

    public void fk0tr(int i10, byte[] bArr) {
        t3jmd7k.MY3jR.osx7Pl0E(this.uYRSwDm.isEmpty());
        if (i10 == 1 || i10 == 3) {
            t3jmd7k.MY3jR.ivfTYNl(bArr);
        }
        this.sMxPLer = i10;
        this.c1pvtY = bArr;
    }

    public final void gA0EO() {
        Acgsei it2 = GAJbYy.copyOf((Collection) this.yxejkub).iterator();
        while (it2.hasNext()) {
            ((XbU7b) it2.next()).release();
        }
    }

    public final void jdF33N() {
        Acgsei it2 = GAJbYy.copyOf((Collection) this.mTWLV).iterator();
        while (it2.hasNext()) {
            ((com.google.android.exoplayer2.drm.LNd998w) it2.next()).eszJ2B0a(null);
        }
    }

    public final synchronized void mK94T(Looper looper) {
        try {
            Looper looper2 = this.n84TFkA9;
            if (looper2 == null) {
                this.n84TFkA9 = looper;
                this.bsO5Vo = new Handler(looper);
            } else {
                t3jmd7k.MY3jR.osx7Pl0E(looper2 == looper);
                t3jmd7k.MY3jR.ivfTYNl(this.bsO5Vo);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void nyeBEo(Looper looper) {
        if (this.mK94T == null) {
            this.mK94T = new LNd998w(looper);
        }
    }

    public final com.google.android.exoplayer2.drm.LNd998w oyaOvpOs(Looper looper, com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR, LzHtV lzHtV, boolean z10) {
        List listEImdmIyv;
        nyeBEo(looper);
        DrmInitData drmInitData = lzHtV.cOkM2;
        if (drmInitData == null) {
            return eTQUrp(XR9Xco.rjljd6i(lzHtV.ca3iT), z10);
        }
        com.google.android.exoplayer2.drm.MY3jR mY3jR2 = null;
        byte b10 = 0;
        if (this.c1pvtY == null) {
            listEImdmIyv = eImdmIyv((DrmInitData) t3jmd7k.MY3jR.ivfTYNl(drmInitData), this.eLbhX59K, false);
            if (listEImdmIyv.isEmpty()) {
                N1vNRFSd n1vNRFSd = new N1vNRFSd(this.eLbhX59K);
                t3jmd7k.O5Z56VT6.zDWsfFRp("DefaultDrmSessionMgr", "DRM error", n1vNRFSd);
                if (mY3jR != null) {
                    mY3jR.q1ORKN(n1vNRFSd);
                }
                return new HicDZW(new com.google.android.exoplayer2.drm.LNd998w.MY3jR(n1vNRFSd, OTtpwH.ERROR_CODE_DRM_CONTENT_ERROR));
            }
        } else {
            listEImdmIyv = null;
        }
        if (this.dUI84) {
            for (com.google.android.exoplayer2.drm.MY3jR mY3jR3 : this.uYRSwDm) {
                if (YcaGN.eLbhX59K(mY3jR3.eszJ2B0a, listEImdmIyv)) {
                    mY3jR2 = mY3jR3;
                    break;
                }
            }
        } else {
            mY3jR2 = this.oyaOvpOs;
        }
        if (mY3jR2 != null) {
            mY3jR2.dUI84(mY3jR);
            return mY3jR2;
        }
        com.google.android.exoplayer2.drm.MY3jR mY3jRC1pvtY = c1pvtY(listEImdmIyv, false, mY3jR, z10);
        if (!this.dUI84) {
            this.oyaOvpOs = mY3jRC1pvtY;
        }
        this.uYRSwDm.add(mY3jRC1pvtY);
        return mY3jRC1pvtY;
    }

    @Override // com.google.android.exoplayer2.drm.XbU7b
    public final void release() {
        int i10 = this.rJCQt16 - 1;
        this.rJCQt16 = i10;
        if (i10 != 0) {
            return;
        }
        if (this.uTIfLNK0 != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.uYRSwDm);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((com.google.android.exoplayer2.drm.MY3jR) arrayList.get(i11)).eszJ2B0a(null);
            }
        }
        gA0EO();
        wtGiK9b();
    }

    public final com.google.android.exoplayer2.drm.MY3jR sMxPLer(List list, boolean z10, com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR) {
        t3jmd7k.MY3jR.ivfTYNl(this.jAM6dcNA);
        com.google.android.exoplayer2.drm.MY3jR mY3jR2 = new com.google.android.exoplayer2.drm.MY3jR(this.eLbhX59K, this.jAM6dcNA, this.zPJpxWz, this.q1ORKN, list, this.sMxPLer, this.rjljd6i | z10, z10, this.c1pvtY, this.osx7Pl0E, this.ivfTYNl, (Looper) t3jmd7k.MY3jR.ivfTYNl(this.n84TFkA9), this.qLLw0g, (CPitRVD) t3jmd7k.MY3jR.ivfTYNl(this.eImdmIyv));
        mY3jR2.dUI84(mY3jR);
        if (this.uTIfLNK0 != -9223372036854775807L) {
            mY3jR2.dUI84(null);
        }
        return mY3jR2;
    }

    public final void wtGiK9b() {
        if (this.jAM6dcNA != null && this.rJCQt16 == 0 && this.uYRSwDm.isEmpty() && this.yxejkub.isEmpty()) {
            ((JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.jAM6dcNA)).release();
            this.jAM6dcNA = null;
        }
    }

    public final void z3luKc(com.google.android.exoplayer2.drm.LNd998w lNd998w, com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR) {
        lNd998w.eszJ2B0a(mY3jR);
        if (this.uTIfLNK0 != -9223372036854775807L) {
            lNd998w.eszJ2B0a(null);
        }
    }

    @Override // com.google.android.exoplayer2.drm.XbU7b
    public int zDWsfFRp(LzHtV lzHtV) {
        int iRjljd6i = ((JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.jAM6dcNA)).rjljd6i();
        DrmInitData drmInitData = lzHtV.cOkM2;
        if (drmInitData == null) {
            if (YcaGN.zgyCN88q(this.oZ7qYn, XR9Xco.rjljd6i(lzHtV.ca3iT)) == -1) {
                return 0;
            }
        } else if (!bsO5Vo(drmInitData)) {
            return 1;
        }
        return iRjljd6i;
    }

    public AAnYcst(UUID uuid, JQAVH.RFQ3AA8 rfq3aa8, VVpVRy vVpVRy, HashMap map, boolean z10, int[] iArr, boolean z11, ItX6BnZf itX6BnZf, long j10) {
        t3jmd7k.MY3jR.ivfTYNl(uuid);
        t3jmd7k.MY3jR.aXYSYCVY(!O5Z56VT6.aXYSYCVY.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.eLbhX59K = uuid;
        this.zDWsfFRp = rfq3aa8;
        this.ivfTYNl = vVpVRy;
        this.osx7Pl0E = map;
        this.dUI84 = z10;
        this.oZ7qYn = iArr;
        this.rjljd6i = z11;
        this.qLLw0g = itX6BnZf;
        this.zPJpxWz = new W7Cnq5(this);
        this.q1ORKN = new GU39Hcg();
        this.sMxPLer = 0;
        this.uYRSwDm = new ArrayList();
        this.yxejkub = NrgHOGN.oZ7qYn();
        this.mTWLV = NrgHOGN.oZ7qYn();
        this.uTIfLNK0 = j10;
    }
}
