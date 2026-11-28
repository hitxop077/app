package androidx.mediarouter.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.view.Display;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jjxrs.CPitRVD;
import jjxrs.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F extends androidx.mediarouter.media.LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends RFQ3AA8 {
        public LNd998w(Context context, N1vNRFSd n1vNRFSd) {
            super(context, n1vNRFSd);
        }

        @Override // androidx.mediarouter.media.U080F.RFQ3AA8, androidx.mediarouter.media.U080F.AAnYcst
        public void aNB31q(AAnYcst.C0630AAnYcst c0630AAnYcst, androidx.mediarouter.media.RFQ3AA8.MY3jR mY3jR) {
            super.aNB31q(c0630AAnYcst, mY3jR);
            CharSequence charSequenceEszJ2B0a = Lx1jI.MY3jR.eszJ2B0a(c0630AAnYcst.eszJ2B0a);
            if (charSequenceEszJ2B0a != null) {
                mY3jR.oZ7qYn(charSequenceEszJ2B0a.toString());
            }
        }

        @Override // androidx.mediarouter.media.U080F.RFQ3AA8
        public boolean gOqrBax(AAnYcst.C0630AAnYcst c0630AAnYcst) {
            return Lx1jI.MY3jR.aXYSYCVY(c0630AAnYcst.eszJ2B0a);
        }

        @Override // androidx.mediarouter.media.U080F.AAnYcst
        public void m7KrVcu() {
            if (this.sRtu3PUY) {
                HicDZW.oZ7qYn(this.i2VlO, this.zigsCJW);
            }
            this.sRtu3PUY = true;
            Lx1jI.eszJ2B0a(this.i2VlO, this.xnFvJEz, this.zigsCJW, (this.cOkM2 ? 1 : 0) | 2);
        }

        @Override // androidx.mediarouter.media.U080F.AAnYcst
        public Object myMyVU() {
            return Lx1jI.aXYSYCVY(this.i2VlO);
        }

        @Override // androidx.mediarouter.media.U080F.AAnYcst
        public void sVizei(Object obj) {
            HicDZW.zPJpxWz(this.i2VlO, 8388611, obj);
        }

        @Override // androidx.mediarouter.media.U080F.AAnYcst
        public void yiLiUsMh(AAnYcst.RFQ3AA8 rfq3aa8) {
            super.yiLiUsMh(rfq3aa8);
            Lx1jI.AAnYcst.eszJ2B0a(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.zDWsfFRp());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends LNd998w {
        public MY3jR(Context context, N1vNRFSd n1vNRFSd) {
            super(context, n1vNRFSd);
        }

        @Override // androidx.mediarouter.media.U080F.LNd998w, androidx.mediarouter.media.U080F.RFQ3AA8, androidx.mediarouter.media.U080F.AAnYcst
        public void aNB31q(AAnYcst.C0630AAnYcst c0630AAnYcst, androidx.mediarouter.media.RFQ3AA8.MY3jR mY3jR) {
            super.aNB31q(c0630AAnYcst, mY3jR);
            mY3jR.rjljd6i(Sk4GIh.eszJ2B0a(c0630AAnYcst.eszJ2B0a));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void eLbhX59K(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends AAnYcst implements JQAVH.MY3jR {
        public RFQ3AA8(Context context, N1vNRFSd n1vNRFSd) {
            super(context, n1vNRFSd);
        }

        @Override // androidx.mediarouter.media.U080F.AAnYcst
        public void aNB31q(AAnYcst.C0630AAnYcst c0630AAnYcst, androidx.mediarouter.media.RFQ3AA8.MY3jR mY3jR) {
            super.aNB31q(c0630AAnYcst, mY3jR);
            if (!JQAVH.RFQ3AA8.aXYSYCVY(c0630AAnYcst.eszJ2B0a)) {
                mY3jR.zPJpxWz(false);
            }
            if (gOqrBax(c0630AAnYcst)) {
                mY3jR.dUI84(1);
            }
            Display displayEszJ2B0a = JQAVH.RFQ3AA8.eszJ2B0a(c0630AAnYcst.eszJ2B0a);
            if (displayEszJ2B0a != null) {
                mY3jR.rJCQt16(displayEszJ2B0a.getDisplayId());
            }
        }

        @Override // androidx.mediarouter.media.JQAVH.MY3jR
        public void eLbhX59K(Object obj) {
            int iCeTXybVl = ceTXybVl(obj);
            if (iCeTXybVl >= 0) {
                AAnYcst.C0630AAnYcst c0630AAnYcst = (AAnYcst.C0630AAnYcst) this.ytgMq.get(iCeTXybVl);
                Display displayEszJ2B0a = JQAVH.RFQ3AA8.eszJ2B0a(obj);
                int displayId = displayEszJ2B0a != null ? displayEszJ2B0a.getDisplayId() : -1;
                if (displayId != c0630AAnYcst.eLbhX59K.rtsRj()) {
                    c0630AAnYcst.eLbhX59K = new androidx.mediarouter.media.RFQ3AA8.MY3jR(c0630AAnYcst.eLbhX59K).rJCQt16(displayId).ivfTYNl();
                    fIz14cTt();
                }
            }
        }

        public abstract boolean gOqrBax(AAnYcst.C0630AAnYcst c0630AAnYcst);

        @Override // androidx.mediarouter.media.U080F.AAnYcst
        public Object z3luKc() {
            return JQAVH.eszJ2B0a(this);
        }
    }

    public U080F(Context context) {
        super(context, new androidx.mediarouter.media.LNd998w.C0626LNd998w(new ComponentName("android", U080F.class.getName())));
    }

    public static U080F mK94T(Context context, N1vNRFSd n1vNRFSd) {
        return new MY3jR(context, n1vNRFSd);
    }

    public abstract void eTQUrp(W7Cnq5.HicDZW hicDZW);

    public abstract void jdF33N(W7Cnq5.HicDZW hicDZW);

    public abstract void nyeBEo(W7Cnq5.HicDZW hicDZW);

    public abstract void wtGiK9b(W7Cnq5.HicDZW hicDZW);

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends U080F implements HicDZW.MY3jR, HicDZW.N1vNRFSd {
        public static final ArrayList kEFka3;
        public static final ArrayList qLTwSRg;
        public final Object bBHqyf;
        public boolean cOkM2;
        public final Object ca3iT;
        public final N1vNRFSd dNE3s;
        public final Object i2VlO;
        public final ArrayList lw3QOa;
        public boolean sRtu3PUY;
        public int xnFvJEz;
        public final ArrayList ytgMq;
        public final Object zigsCJW;

        /* JADX INFO: renamed from: androidx.mediarouter.media.U080F$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0630AAnYcst {
            public final String aXYSYCVY;
            public androidx.mediarouter.media.RFQ3AA8 eLbhX59K;
            public final Object eszJ2B0a;

            public C0630AAnYcst(Object obj, String str) {
                this.eszJ2B0a = obj;
                this.aXYSYCVY = str;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends androidx.mediarouter.media.LNd998w.N1vNRFSd {
            public final Object eszJ2B0a;

            public MY3jR(Object obj) {
                this.eszJ2B0a = obj;
            }

            @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
            public void dUI84(int i10) {
                HicDZW.RFQ3AA8.rjljd6i(this.eszJ2B0a, i10);
            }

            @Override // androidx.mediarouter.media.LNd998w.N1vNRFSd
            public void zPJpxWz(int i10) {
                HicDZW.RFQ3AA8.zPJpxWz(this.eszJ2B0a, i10);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 {
            public final Object aXYSYCVY;
            public final W7Cnq5.HicDZW eszJ2B0a;

            public RFQ3AA8(W7Cnq5.HicDZW hicDZW, Object obj) {
                this.eszJ2B0a = hicDZW;
                this.aXYSYCVY = obj;
            }
        }

        static {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
            ArrayList arrayList = new ArrayList();
            qLTwSRg = arrayList;
            arrayList.add(intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
            ArrayList arrayList2 = new ArrayList();
            kEFka3 = arrayList2;
            arrayList2.add(intentFilter2);
        }

        public AAnYcst(Context context, N1vNRFSd n1vNRFSd) {
            super(context);
            this.ytgMq = new ArrayList();
            this.lw3QOa = new ArrayList();
            this.dNE3s = n1vNRFSd;
            Object objIvfTYNl = HicDZW.ivfTYNl(context);
            this.i2VlO = objIvfTYNl;
            this.zigsCJW = z3luKc();
            this.ca3iT = egsKh();
            this.bBHqyf = HicDZW.aXYSYCVY(objIvfTYNl, context.getResources().getString(o27dfwyf.JQAVH.mr_user_route_category_name), false);
            hOK23P5();
        }

        public void aNB31q(C0630AAnYcst c0630AAnYcst, androidx.mediarouter.media.RFQ3AA8.MY3jR mY3jR) {
            int iZDWsfFRp = HicDZW.RFQ3AA8.zDWsfFRp(c0630AAnYcst.eszJ2B0a);
            if ((iZDWsfFRp & 1) != 0) {
                mY3jR.aXYSYCVY(qLTwSRg);
            }
            if ((iZDWsfFRp & 2) != 0) {
                mY3jR.aXYSYCVY(kEFka3);
            }
            mY3jR.mTWLV(HicDZW.RFQ3AA8.eLbhX59K(c0630AAnYcst.eszJ2B0a));
            mY3jR.yxejkub(HicDZW.RFQ3AA8.aXYSYCVY(c0630AAnYcst.eszJ2B0a));
            mY3jR.jAM6dcNA(HicDZW.RFQ3AA8.osx7Pl0E(c0630AAnYcst.eszJ2B0a));
            mY3jR.oyaOvpOs(HicDZW.RFQ3AA8.oZ7qYn(c0630AAnYcst.eszJ2B0a));
            mY3jR.rtsRj(HicDZW.RFQ3AA8.dUI84(c0630AAnYcst.eszJ2B0a));
        }

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void aXYSYCVY(int i10, Object obj) {
            if (obj != HicDZW.dUI84(this.i2VlO, 8388611)) {
                return;
            }
            RFQ3AA8 rfq3aa8YdGaB1bU = ydGaB1bU(obj);
            if (rfq3aa8YdGaB1bU != null) {
                rfq3aa8YdGaB1bU.eszJ2B0a.ceTXybVl();
                return;
            }
            int iCeTXybVl = ceTXybVl(obj);
            if (iCeTXybVl >= 0) {
                this.dNE3s.eLbhX59K(((C0630AAnYcst) this.ytgMq.get(iCeTXybVl)).aXYSYCVY);
            }
        }

        public int ceTXybVl(Object obj) {
            int size = this.ytgMq.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((C0630AAnYcst) this.ytgMq.get(i10)).eszJ2B0a == obj) {
                    return i10;
                }
            }
            return -1;
        }

        public int d3penA(String str) {
            int size = this.ytgMq.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((C0630AAnYcst) this.ytgMq.get(i10)).aXYSYCVY.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // androidx.mediarouter.media.U080F
        public void eTQUrp(W7Cnq5.HicDZW hicDZW) {
            if (hicDZW.jAM6dcNA() == this) {
                int iCeTXybVl = ceTXybVl(HicDZW.dUI84(this.i2VlO, 8388611));
                if (iCeTXybVl < 0 || !((C0630AAnYcst) this.ytgMq.get(iCeTXybVl)).aXYSYCVY.equals(hicDZW.ivfTYNl())) {
                    return;
                }
                hicDZW.ceTXybVl();
                return;
            }
            Object objELbhX59K = HicDZW.eLbhX59K(this.i2VlO, this.bBHqyf);
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(hicDZW, objELbhX59K);
            HicDZW.RFQ3AA8.qLLw0g(objELbhX59K, rfq3aa8);
            HicDZW.LNd998w.ivfTYNl(objELbhX59K, this.ca3iT);
            yiLiUsMh(rfq3aa8);
            this.lw3QOa.add(rfq3aa8);
            HicDZW.eszJ2B0a(this.i2VlO, objELbhX59K);
        }

        public Object egsKh() {
            return HicDZW.zDWsfFRp(this);
        }

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void eszJ2B0a(Object obj) {
            int iCeTXybVl;
            if (ydGaB1bU(obj) != null || (iCeTXybVl = ceTXybVl(obj)) < 0) {
                return;
            }
            rrOpSI((C0630AAnYcst) this.ytgMq.get(iCeTXybVl));
            fIz14cTt();
        }

        public int f4bPf(W7Cnq5.HicDZW hicDZW) {
            int size = this.lw3QOa.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((RFQ3AA8) this.lw3QOa.get(i10)).eszJ2B0a == hicDZW) {
                    return i10;
                }
            }
            return -1;
        }

        public void fIz14cTt() {
            androidx.mediarouter.media.N1vNRFSd.MY3jR mY3jR = new androidx.mediarouter.media.N1vNRFSd.MY3jR();
            int size = this.ytgMq.size();
            for (int i10 = 0; i10 < size; i10++) {
                mY3jR.eszJ2B0a(((C0630AAnYcst) this.ytgMq.get(i10)).eLbhX59K);
            }
            sMxPLer(mY3jR.eLbhX59K());
        }

        public final String fk0tr(Object obj) {
            String str = myMyVU() == obj ? "DEFAULT_ROUTE" : String.format(Locale.US, "ROUTE_%08x", Integer.valueOf(sgXstV(obj).hashCode()));
            if (d3penA(str) < 0) {
                return str;
            }
            int i10 = 2;
            while (true) {
                String str2 = String.format(Locale.US, "%s_%d", str, Integer.valueOf(i10));
                if (d3penA(str2) < 0) {
                    return str2;
                }
                i10++;
            }
        }

        public final boolean gA0EO(Object obj) {
            if (ydGaB1bU(obj) != null || ceTXybVl(obj) >= 0) {
                return false;
            }
            C0630AAnYcst c0630AAnYcst = new C0630AAnYcst(obj, fk0tr(obj));
            rrOpSI(c0630AAnYcst);
            this.ytgMq.add(c0630AAnYcst);
            return true;
        }

        public final void hOK23P5() {
            m7KrVcu();
            Iterator it2 = HicDZW.osx7Pl0E(this.i2VlO).iterator();
            boolean zGA0EO = false;
            while (it2.hasNext()) {
                zGA0EO |= gA0EO(it2.next());
            }
            if (zGA0EO) {
                fIz14cTt();
            }
        }

        @Override // androidx.mediarouter.media.HicDZW.N1vNRFSd
        public void ivfTYNl(Object obj, int i10) {
            RFQ3AA8 rfq3aa8YdGaB1bU = ydGaB1bU(obj);
            if (rfq3aa8YdGaB1bU != null) {
                rfq3aa8YdGaB1bU.eszJ2B0a.egsKh(i10);
            }
        }

        @Override // androidx.mediarouter.media.U080F
        public void jdF33N(W7Cnq5.HicDZW hicDZW) {
            if (hicDZW.wtGiK9b()) {
                if (hicDZW.jAM6dcNA() != this) {
                    int iF4bPf = f4bPf(hicDZW);
                    if (iF4bPf >= 0) {
                        sVizei(((RFQ3AA8) this.lw3QOa.get(iF4bPf)).aXYSYCVY);
                        return;
                    }
                    return;
                }
                int iD3penA = d3penA(hicDZW.ivfTYNl());
                if (iD3penA >= 0) {
                    sVizei(((C0630AAnYcst) this.ytgMq.get(iD3penA)).eszJ2B0a);
                }
            }
        }

        public abstract void m7KrVcu();

        public abstract Object myMyVU();

        @Override // androidx.mediarouter.media.LNd998w
        public void n84TFkA9(CPitRVD cPitRVD) {
            boolean zIvfTYNl;
            int i10 = 0;
            if (cPitRVD != null) {
                List listIvfTYNl = cPitRVD.zDWsfFRp().ivfTYNl();
                int size = listIvfTYNl.size();
                int i11 = 0;
                while (i10 < size) {
                    String str = (String) listIvfTYNl.get(i10);
                    if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                        i11 |= 1;
                    } else {
                        i11 = str.equals("android.media.intent.category.LIVE_VIDEO") ? i11 | 2 : i11 | 8388608;
                    }
                    i10++;
                }
                zIvfTYNl = cPitRVD.ivfTYNl();
                i10 = i11;
            } else {
                zIvfTYNl = false;
            }
            if (this.xnFvJEz == i10 && this.cOkM2 == zIvfTYNl) {
                return;
            }
            this.xnFvJEz = i10;
            this.cOkM2 = zIvfTYNl;
            hOK23P5();
        }

        @Override // androidx.mediarouter.media.U080F
        public void nyeBEo(W7Cnq5.HicDZW hicDZW) {
            int iF4bPf;
            if (hicDZW.jAM6dcNA() == this || (iF4bPf = f4bPf(hicDZW)) < 0) {
                return;
            }
            yiLiUsMh((RFQ3AA8) this.lw3QOa.get(iF4bPf));
        }

        @Override // androidx.mediarouter.media.HicDZW.N1vNRFSd
        public void oZ7qYn(Object obj, int i10) {
            RFQ3AA8 rfq3aa8YdGaB1bU = ydGaB1bU(obj);
            if (rfq3aa8YdGaB1bU != null) {
                rfq3aa8YdGaB1bU.eszJ2B0a.z3luKc(i10);
            }
        }

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void qLLw0g(Object obj) {
            int iCeTXybVl;
            if (ydGaB1bU(obj) != null || (iCeTXybVl = ceTXybVl(obj)) < 0) {
                return;
            }
            C0630AAnYcst c0630AAnYcst = (C0630AAnYcst) this.ytgMq.get(iCeTXybVl);
            int iOsx7Pl0E = HicDZW.RFQ3AA8.osx7Pl0E(obj);
            if (iOsx7Pl0E != c0630AAnYcst.eLbhX59K.n84TFkA9()) {
                c0630AAnYcst.eLbhX59K = new androidx.mediarouter.media.RFQ3AA8.MY3jR(c0630AAnYcst.eLbhX59K).jAM6dcNA(iOsx7Pl0E).ivfTYNl();
                fIz14cTt();
            }
        }

        public void rrOpSI(C0630AAnYcst c0630AAnYcst) {
            androidx.mediarouter.media.RFQ3AA8.MY3jR mY3jR = new androidx.mediarouter.media.RFQ3AA8.MY3jR(c0630AAnYcst.aXYSYCVY, sgXstV(c0630AAnYcst.eszJ2B0a));
            aNB31q(c0630AAnYcst, mY3jR);
            c0630AAnYcst.eLbhX59K = mY3jR.ivfTYNl();
        }

        @Override // androidx.mediarouter.media.LNd998w
        public androidx.mediarouter.media.LNd998w.N1vNRFSd rtsRj(String str) {
            int iD3penA = d3penA(str);
            if (iD3penA >= 0) {
                return new MY3jR(((C0630AAnYcst) this.ytgMq.get(iD3penA)).eszJ2B0a);
            }
            return null;
        }

        public abstract void sVizei(Object obj);

        public String sgXstV(Object obj) {
            CharSequence charSequenceEszJ2B0a = HicDZW.RFQ3AA8.eszJ2B0a(obj, uYRSwDm());
            return charSequenceEszJ2B0a != null ? charSequenceEszJ2B0a.toString() : "";
        }

        @Override // androidx.mediarouter.media.U080F
        public void wtGiK9b(W7Cnq5.HicDZW hicDZW) {
            int iF4bPf;
            if (hicDZW.jAM6dcNA() == this || (iF4bPf = f4bPf(hicDZW)) < 0) {
                return;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.lw3QOa.remove(iF4bPf);
            HicDZW.RFQ3AA8.qLLw0g(rfq3aa8.aXYSYCVY, null);
            HicDZW.LNd998w.ivfTYNl(rfq3aa8.aXYSYCVY, null);
            HicDZW.rjljd6i(this.i2VlO, rfq3aa8.aXYSYCVY);
        }

        public RFQ3AA8 ydGaB1bU(Object obj) {
            Object objIvfTYNl = HicDZW.RFQ3AA8.ivfTYNl(obj);
            if (objIvfTYNl instanceof RFQ3AA8) {
                return (RFQ3AA8) objIvfTYNl;
            }
            return null;
        }

        public void yiLiUsMh(RFQ3AA8 rfq3aa8) {
            HicDZW.LNd998w.eszJ2B0a(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.uTIfLNK0());
            HicDZW.LNd998w.eLbhX59K(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.yxejkub());
            HicDZW.LNd998w.aXYSYCVY(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.uYRSwDm());
            HicDZW.LNd998w.zDWsfFRp(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.rtsRj());
            HicDZW.LNd998w.dUI84(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.n84TFkA9());
            HicDZW.LNd998w.osx7Pl0E(rfq3aa8.aXYSYCVY, rfq3aa8.eszJ2B0a.oyaOvpOs());
        }

        public abstract Object z3luKc();

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void zDWsfFRp(Object obj) {
            if (gA0EO(obj)) {
                fIz14cTt();
            }
        }

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void zPJpxWz(Object obj) {
            int iCeTXybVl;
            if (ydGaB1bU(obj) != null || (iCeTXybVl = ceTXybVl(obj)) < 0) {
                return;
            }
            this.ytgMq.remove(iCeTXybVl);
            fIz14cTt();
        }

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void osx7Pl0E(Object obj, Object obj2) {
        }

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void rjljd6i(int i10, Object obj) {
        }

        @Override // androidx.mediarouter.media.HicDZW.MY3jR
        public void dUI84(Object obj, Object obj2, int i10) {
        }
    }
}
