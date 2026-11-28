package ce98vs;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.ANa7XE;
import com.google.android.exoplayer2.GAJbYy;
import com.google.android.exoplayer2.LzHtV;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.XR9Xco;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F extends com.google.android.exoplayer2.U080F implements Handler.Callback {
    public GU39Hcg aunfN;
    public VVpVRy c7YX1WU9;
    public final SFMiYa cOkM2;
    public long egwiL;
    public LzHtV gzG2nSGx;
    public int jac3rpKK;
    public boolean kEFka3;
    public boolean lw3QOa;
    public Bv3FS lxTJQA;
    public int nhkrxQ;
    public boolean qLTwSRg;
    public final JQAVH sRtu3PUY;
    public VVpVRy unpHX;
    public final Handler xnFvJEz;
    public final ANa7XE ytgMq;

    public U080F(SFMiYa sFMiYa, Looper looper) {
        this(sFMiYa, looper, JQAVH.eszJ2B0a);
    }

    @Override // com.google.android.exoplayer2.U080F
    public void aNB31q() {
        this.gzG2nSGx = null;
        this.egwiL = -9223372036854775807L;
        kOOHmYh();
        pXVfQS();
    }

    @Override // com.google.android.exoplayer2.GAJbYy
    public int aXYSYCVY(LzHtV lzHtV) {
        if (this.sRtu3PUY.aXYSYCVY(lzHtV)) {
            return GAJbYy.oZ7qYn(lzHtV.vzUOf == 0 ? 4 : 2);
        }
        return XR9Xco.uYRSwDm(lzHtV.ca3iT) ? GAJbYy.oZ7qYn(1) : GAJbYy.oZ7qYn(0);
    }

    public final void akPTh9t(HicDZW hicDZW) {
        String strValueOf = String.valueOf(this.gzG2nSGx);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Subtitle decoding failed. streamFormat=");
        sb2.append(strValueOf);
        O5Z56VT6.zDWsfFRp("TextRenderer", sb2.toString(), hicDZW);
        kOOHmYh();
        baBvqf();
    }

    public final void baBvqf() {
        pXVfQS();
        oqgjooY();
    }

    public final void dhljW() {
        this.lxTJQA = null;
        this.jac3rpKK = -1;
        VVpVRy vVpVRy = this.c7YX1WU9;
        if (vVpVRy != null) {
            vVpVRy.rtsRj();
            this.c7YX1WU9 = null;
        }
        VVpVRy vVpVRy2 = this.unpHX;
        if (vVpVRy2 != null) {
            vVpVRy2.rtsRj();
            this.unpHX = null;
        }
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eLbhX59K() {
        return this.qLTwSRg;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eszJ2B0a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ, com.google.android.exoplayer2.GAJbYy
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        htsFy((List) message.obj);
        return true;
    }

    public final void htsFy(List list) {
        this.cOkM2.onCues(list);
    }

    public final void kOOHmYh() {
        oFBLnx7(Collections.EMPTY_LIST);
    }

    public final void oFBLnx7(List list) {
        Handler handler = this.xnFvJEz;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            htsFy(list);
        }
    }

    public final void oqgjooY() {
        this.kEFka3 = true;
        this.aunfN = this.sRtu3PUY.eLbhX59K((LzHtV) t3jmd7k.MY3jR.ivfTYNl(this.gzG2nSGx));
    }

    public final void pXVfQS() {
        dhljW();
        ((GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aunfN)).release();
        this.aunfN = null;
        this.nhkrxQ = 0;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public void rJCQt16(long j10, long j11) {
        boolean z10;
        if (uTIfLNK0()) {
            long j12 = this.egwiL;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                dhljW();
                this.qLTwSRg = true;
            }
        }
        if (this.qLTwSRg) {
            return;
        }
        if (this.unpHX == null) {
            ((GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aunfN)).aXYSYCVY(j10);
            try {
                this.unpHX = (VVpVRy) ((GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aunfN)).eLbhX59K();
            } catch (HicDZW e10) {
                akPTh9t(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.c7YX1WU9 != null) {
            long jWZvYQ = wZvYQ();
            z10 = false;
            while (jWZvYQ <= j10) {
                this.jac3rpKK++;
                jWZvYQ = wZvYQ();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        VVpVRy vVpVRy = this.unpHX;
        if (vVpVRy != null) {
            if (vVpVRy.yxejkub()) {
                if (!z10 && wZvYQ() == LongCompanionObject.MAX_VALUE) {
                    if (this.nhkrxQ == 2) {
                        baBvqf();
                    } else {
                        dhljW();
                        this.qLTwSRg = true;
                    }
                }
            } else if (vVpVRy.vo5p9AUA <= j10) {
                VVpVRy vVpVRy2 = this.c7YX1WU9;
                if (vVpVRy2 != null) {
                    vVpVRy2.rtsRj();
                }
                this.jac3rpKK = vVpVRy.dUI84(j10);
                this.c7YX1WU9 = vVpVRy;
                this.unpHX = null;
                z10 = true;
            }
        }
        if (z10) {
            t3jmd7k.MY3jR.ivfTYNl(this.c7YX1WU9);
            oFBLnx7(this.c7YX1WU9.oZ7qYn(j10));
        }
        if (this.nhkrxQ == 2) {
            return;
        }
        while (!this.lw3QOa) {
            try {
                Bv3FS bv3FS = this.lxTJQA;
                if (bv3FS == null) {
                    bv3FS = (Bv3FS) ((GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aunfN)).eszJ2B0a();
                    if (bv3FS == null) {
                        return;
                    } else {
                        this.lxTJQA = bv3FS;
                    }
                }
                if (this.nhkrxQ == 1) {
                    bv3FS.jAM6dcNA(4);
                    ((GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aunfN)).zDWsfFRp(bv3FS);
                    this.lxTJQA = null;
                    this.nhkrxQ = 2;
                    return;
                }
                int iGOqrBax = gOqrBax(this.ytgMq, bv3FS, 0);
                if (iGOqrBax == -4) {
                    if (bv3FS.yxejkub()) {
                        this.lw3QOa = true;
                        this.kEFka3 = false;
                    } else {
                        LzHtV lzHtV = this.ytgMq.aXYSYCVY;
                        if (lzHtV == null) {
                            return;
                        }
                        bv3FS.dNE3s = lzHtV.sRtu3PUY;
                        bv3FS.n84TFkA9();
                        this.kEFka3 &= !bv3FS.rJCQt16();
                    }
                    if (!this.kEFka3) {
                        ((GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aunfN)).zDWsfFRp(bv3FS);
                        this.lxTJQA = null;
                    }
                } else if (iGOqrBax == -3) {
                    return;
                }
            } catch (HicDZW e11) {
                akPTh9t(e11);
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.U080F
    public void sVizei(long j10, boolean z10) {
        kOOHmYh();
        this.lw3QOa = false;
        this.qLTwSRg = false;
        this.egwiL = -9223372036854775807L;
        if (this.nhkrxQ != 0) {
            baBvqf();
        } else {
            dhljW();
            ((GU39Hcg) t3jmd7k.MY3jR.ivfTYNl(this.aunfN)).flush();
        }
    }

    public final long wZvYQ() {
        if (this.jac3rpKK == -1) {
            return LongCompanionObject.MAX_VALUE;
        }
        t3jmd7k.MY3jR.ivfTYNl(this.c7YX1WU9);
        return this.jac3rpKK >= this.c7YX1WU9.osx7Pl0E() ? LongCompanionObject.MAX_VALUE : this.c7YX1WU9.eszJ2B0a(this.jac3rpKK);
    }

    @Override // com.google.android.exoplayer2.U080F
    public void yiLiUsMh(LzHtV[] lzHtVArr, long j10, long j11) {
        this.gzG2nSGx = lzHtVArr[0];
        if (this.aunfN != null) {
            this.nhkrxQ = 1;
        } else {
            oqgjooY();
        }
    }

    public void zlPyDfl(long j10) {
        t3jmd7k.MY3jR.osx7Pl0E(uTIfLNK0());
        this.egwiL = j10;
    }

    public U080F(SFMiYa sFMiYa, Looper looper, JQAVH jqavh) {
        super(3);
        this.cOkM2 = (SFMiYa) t3jmd7k.MY3jR.ivfTYNl(sFMiYa);
        this.xnFvJEz = looper == null ? null : YcaGN.oyaOvpOs(looper, this);
        this.sRtu3PUY = jqavh;
        this.ytgMq = new ANa7XE();
        this.egwiL = -9223372036854775807L;
    }
}
