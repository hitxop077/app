package ufnph8;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.Bv3FS;
import d14g6x.JQAVH;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import wjvz9nzo.Lx1jI;
import wtq3v5k.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final Handler aXYSYCVY;
    public boolean dUI84;
    public final List eLbhX59K;
    public final qxcom4.MY3jR eszJ2B0a;
    public final hw7y7j.LNd998w ivfTYNl;
    public int jAM6dcNA;
    public int mTWLV;
    public boolean oZ7qYn;
    public boolean osx7Pl0E;
    public MY3jR q1ORKN;
    public boolean qLLw0g;
    public int rJCQt16;
    public Bv3FS rjljd6i;
    public Bitmap uTIfLNK0;
    public VVpVRy uYRSwDm;
    public MY3jR yxejkub;
    public final com.bumptech.glide.VVpVRy zDWsfFRp;
    public MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends as0iydu.RFQ3AA8 {
        public final long gmzPK;
        public final Handler njNibPNp;
        public final int vo5p9AUA;
        public Bitmap zYD7SXW6;

        public MY3jR(Handler handler, int i10, long j10) {
            this.njNibPNp = handler;
            this.vo5p9AUA = i10;
            this.gmzPK = j10;
        }

        public Bitmap eszJ2B0a() {
            return this.zYD7SXW6;
        }

        @Override // as0iydu.JQAVH
        public void onLoadCleared(Drawable drawable) {
            this.zYD7SXW6 = null;
        }

        @Override // as0iydu.JQAVH
        public void onResourceReady(Bitmap bitmap, tef9i2.XbU7b xbU7b) {
            this.zYD7SXW6 = bitmap;
            this.njNibPNp.sendMessageAtTime(this.njNibPNp.obtainMessage(1, this), this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Handler.Callback {
        public RFQ3AA8() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                XbU7b.this.uYRSwDm((MY3jR) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            XbU7b.this.zDWsfFRp.osx7Pl0E((MY3jR) message.obj);
            return false;
        }
    }

    public XbU7b(com.bumptech.glide.RFQ3AA8 rfq3aa8, qxcom4.MY3jR mY3jR, int i10, int i11, VVpVRy vVpVRy, Bitmap bitmap) {
        this(rfq3aa8.osx7Pl0E(), com.bumptech.glide.RFQ3AA8.oyaOvpOs(rfq3aa8.oZ7qYn()), mY3jR, null, zPJpxWz(com.bumptech.glide.RFQ3AA8.oyaOvpOs(rfq3aa8.oZ7qYn()), i10, i11), vVpVRy, bitmap);
    }

    public static wtq3v5k.XbU7b dUI84() {
        return new dyjja.AAnYcst(Double.valueOf(Math.random()));
    }

    public static Bv3FS zPJpxWz(com.bumptech.glide.VVpVRy vVpVRy, int i10, int i11) {
        return vVpVRy.aXYSYCVY().eszJ2B0a(((m4vzy.GU39Hcg) ((m4vzy.GU39Hcg) m4vzy.GU39Hcg.nZaGFW(JQAVH.aXYSYCVY).sgCXktTD(true)).asrpyB(true)).supclA(i10, i11));
    }

    public ByteBuffer aXYSYCVY() {
        return this.eszJ2B0a.getData().asReadOnlyBuffer();
    }

    public Bitmap eLbhX59K() {
        MY3jR mY3jR = this.zPJpxWz;
        return mY3jR != null ? mY3jR.eszJ2B0a() : this.uTIfLNK0;
    }

    public void eszJ2B0a() {
        this.eLbhX59K.clear();
        yxejkub();
        rtsRj();
        MY3jR mY3jR = this.zPJpxWz;
        if (mY3jR != null) {
            this.zDWsfFRp.osx7Pl0E(mY3jR);
            this.zPJpxWz = null;
        }
        MY3jR mY3jR2 = this.q1ORKN;
        if (mY3jR2 != null) {
            this.zDWsfFRp.osx7Pl0E(mY3jR2);
            this.q1ORKN = null;
        }
        MY3jR mY3jR3 = this.yxejkub;
        if (mY3jR3 != null) {
            this.zDWsfFRp.osx7Pl0E(mY3jR3);
            this.yxejkub = null;
        }
        this.eszJ2B0a.clear();
        this.qLLw0g = true;
    }

    public Bitmap ivfTYNl() {
        return this.uTIfLNK0;
    }

    public final void jAM6dcNA() {
        if (this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = true;
        this.qLLw0g = false;
        uTIfLNK0();
    }

    public void mTWLV(VVpVRy vVpVRy, Bitmap bitmap) {
        this.uYRSwDm = (VVpVRy) Lx1jI.zDWsfFRp(vVpVRy);
        this.uTIfLNK0 = (Bitmap) Lx1jI.zDWsfFRp(bitmap);
        this.rjljd6i = this.rjljd6i.eszJ2B0a(new m4vzy.GU39Hcg().cNOKsX(vVpVRy));
        this.mTWLV = wjvz9nzo.Bv3FS.rjljd6i(bitmap);
        this.rJCQt16 = bitmap.getWidth();
        this.jAM6dcNA = bitmap.getHeight();
    }

    public void n84TFkA9(AAnYcst aAnYcst) {
        this.eLbhX59K.remove(aAnYcst);
        if (this.eLbhX59K.isEmpty()) {
            rtsRj();
        }
    }

    public int oZ7qYn() {
        return this.jAM6dcNA;
    }

    public int osx7Pl0E() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    public void oyaOvpOs(AAnYcst aAnYcst) {
        if (this.qLLw0g) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.eLbhX59K.contains(aAnYcst)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.eLbhX59K.isEmpty();
        this.eLbhX59K.add(aAnYcst);
        if (zIsEmpty) {
            jAM6dcNA();
        }
    }

    public int q1ORKN() {
        return this.rJCQt16;
    }

    public int qLLw0g() {
        return this.eszJ2B0a.zDWsfFRp() + this.mTWLV;
    }

    public void rJCQt16() {
        Lx1jI.eszJ2B0a(!this.osx7Pl0E, "Can't restart a running animation");
        this.oZ7qYn = true;
        MY3jR mY3jR = this.yxejkub;
        if (mY3jR != null) {
            this.zDWsfFRp.osx7Pl0E(mY3jR);
            this.yxejkub = null;
        }
    }

    public int rjljd6i() {
        return this.eszJ2B0a.dUI84();
    }

    public final void rtsRj() {
        this.osx7Pl0E = false;
    }

    public final void uTIfLNK0() {
        if (!this.osx7Pl0E || this.dUI84) {
            return;
        }
        if (this.oZ7qYn) {
            Lx1jI.eszJ2B0a(this.yxejkub == null, "Pending target must be null when starting from the first frame");
            this.eszJ2B0a.aXYSYCVY();
            this.oZ7qYn = false;
        }
        MY3jR mY3jR = this.yxejkub;
        if (mY3jR != null) {
            this.yxejkub = null;
            uYRSwDm(mY3jR);
            return;
        }
        this.dUI84 = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.eszJ2B0a.oZ7qYn());
        this.eszJ2B0a.ivfTYNl();
        this.q1ORKN = new MY3jR(this.aXYSYCVY, this.eszJ2B0a.eLbhX59K(), jUptimeMillis);
        this.rjljd6i.eszJ2B0a(m4vzy.GU39Hcg.rE2D9ww(dUI84())).h50zL1N(this.eszJ2B0a).o2Yc6s8(this.q1ORKN);
    }

    public void uYRSwDm(MY3jR mY3jR) {
        this.dUI84 = false;
        if (this.qLLw0g) {
            this.aXYSYCVY.obtainMessage(2, mY3jR).sendToTarget();
            return;
        }
        if (!this.osx7Pl0E) {
            if (this.oZ7qYn) {
                this.aXYSYCVY.obtainMessage(2, mY3jR).sendToTarget();
                return;
            } else {
                this.yxejkub = mY3jR;
                return;
            }
        }
        if (mY3jR.eszJ2B0a() != null) {
            yxejkub();
            MY3jR mY3jR2 = this.zPJpxWz;
            this.zPJpxWz = mY3jR;
            for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
                ((AAnYcst) this.eLbhX59K.get(size)).eszJ2B0a();
            }
            if (mY3jR2 != null) {
                this.aXYSYCVY.obtainMessage(2, mY3jR2).sendToTarget();
            }
        }
        uTIfLNK0();
    }

    public final void yxejkub() {
        Bitmap bitmap = this.uTIfLNK0;
        if (bitmap != null) {
            this.ivfTYNl.eLbhX59K(bitmap);
            this.uTIfLNK0 = null;
        }
    }

    public int zDWsfFRp() {
        MY3jR mY3jR = this.zPJpxWz;
        if (mY3jR != null) {
            return mY3jR.vo5p9AUA;
        }
        return -1;
    }

    public XbU7b(hw7y7j.LNd998w lNd998w, com.bumptech.glide.VVpVRy vVpVRy, qxcom4.MY3jR mY3jR, Handler handler, Bv3FS bv3FS, VVpVRy vVpVRy2, Bitmap bitmap) {
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = vVpVRy;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new RFQ3AA8()) : handler;
        this.ivfTYNl = lNd998w;
        this.aXYSYCVY = handler;
        this.rjljd6i = bv3FS;
        this.eszJ2B0a = mY3jR;
        mTWLV(vVpVRy2, bitmap);
    }
}
