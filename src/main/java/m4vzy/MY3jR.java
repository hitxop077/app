package m4vzy;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.paytm.network.utils.RedirectTrail;
import java.util.Map;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;
import pswdyn.Gyx10a;
import pswdyn.JmXmcSi;
import pswdyn.O5Z56VT6;
import pswdyn.VVpVRy;
import wjvz9nzo.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements Cloneable {
    public boolean aunfN;
    public boolean bBHqyf;
    public Drawable cOkM2;
    public int fdmP9GD;
    public boolean gzG2nSGx;
    public boolean kEFka3;
    public boolean lxTJQA;
    public Resources.Theme nhkrxQ;
    public int njNibPNp;
    public int pz7TsV;
    public int sRtu3PUY;
    public boolean unpHX;
    public Drawable vskcqLTQ;
    public Drawable xINpNt2d;
    public float vo5p9AUA = 1.0f;
    public d14g6x.JQAVH gmzPK = d14g6x.JQAVH.ivfTYNl;
    public com.bumptech.glide.GU39Hcg zYD7SXW6 = com.bumptech.glide.GU39Hcg.NORMAL;
    public boolean dNE3s = true;
    public int i2VlO = -1;
    public int zigsCJW = -1;
    public wtq3v5k.XbU7b ca3iT = dyjja.MY3jR.eLbhX59K();
    public boolean xnFvJEz = true;
    public wtq3v5k.HicDZW ytgMq = new wtq3v5k.HicDZW();
    public Map lw3QOa = new wjvz9nzo.AAnYcst();
    public Class qLTwSRg = Object.class;
    public boolean c7YX1WU9 = true;

    public static boolean bzHsCEa(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final boolean aNB31q() {
        return this.aunfN;
    }

    public MY3jR aXYSYCVY() {
        if (this.kEFka3 && !this.gzG2nSGx) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.gzG2nSGx = true;
        return oqgjooY();
    }

    public final MY3jR ajI4U(VVpVRy vVpVRy, wtq3v5k.VVpVRy vVpVRy2) {
        return yRhi0ouT(vVpVRy, vVpVRy2, true);
    }

    public final boolean akPTh9t() {
        return Bv3FS.bsO5Vo(this.zigsCJW, this.i2VlO);
    }

    public MY3jR asrpyB(boolean z10) {
        if (this.gzG2nSGx) {
            return clone().asrpyB(true);
        }
        this.dNE3s = !z10;
        this.njNibPNp |= 256;
        return rCZ0V();
    }

    public MY3jR ax4dV(float f10) {
        if (this.gzG2nSGx) {
            return clone().ax4dV(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.vo5p9AUA = f10;
        this.njNibPNp |= 2;
        return rCZ0V();
    }

    public final MY3jR baBvqf(VVpVRy vVpVRy, wtq3v5k.VVpVRy vVpVRy2) {
        return yRhi0ouT(vVpVRy, vVpVRy2, false);
    }

    public final d14g6x.JQAVH bsO5Vo() {
        return this.gmzPK;
    }

    public final Drawable c1pvtY() {
        return this.xINpNt2d;
    }

    public MY3jR cNOKsX(wtq3v5k.VVpVRy vVpVRy) {
        return u4hrVG5i(vVpVRy, true);
    }

    public final Class ceTXybVl() {
        return this.qLTwSRg;
    }

    public MY3jR cn2fu(int i10) {
        if (this.gzG2nSGx) {
            return clone().cn2fu(i10);
        }
        this.pz7TsV = i10;
        int i11 = this.njNibPNp | 128;
        this.vskcqLTQ = null;
        this.njNibPNp = i11 & (-65);
        return rCZ0V();
    }

    public final wtq3v5k.XbU7b d3penA() {
        return this.ca3iT;
    }

    public MY3jR dhljW() {
        return baBvqf(VVpVRy.zDWsfFRp, new pswdyn.JQAVH());
    }

    public MY3jR e13FQ6(com.bumptech.glide.GU39Hcg gU39Hcg) {
        if (this.gzG2nSGx) {
            return clone().e13FQ6(gU39Hcg);
        }
        this.zYD7SXW6 = (com.bumptech.glide.GU39Hcg) wjvz9nzo.Lx1jI.zDWsfFRp(gU39Hcg);
        this.njNibPNp |= 8;
        return rCZ0V();
    }

    public final Drawable eImdmIyv() {
        return this.cOkM2;
    }

    public MY3jR eLbhX59K() {
        return pIeOLUO0(VVpVRy.ivfTYNl, new pswdyn.HicDZW());
    }

    public final boolean eTQUrp() {
        return this.lxTJQA;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MY3jR) {
            return m7KrVcu((MY3jR) obj);
        }
        return false;
    }

    public MY3jR eszJ2B0a(MY3jR mY3jR) {
        if (this.gzG2nSGx) {
            return clone().eszJ2B0a(mY3jR);
        }
        if (bzHsCEa(mY3jR.njNibPNp, 2)) {
            this.vo5p9AUA = mY3jR.vo5p9AUA;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 262144)) {
            this.aunfN = mY3jR.aunfN;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 1048576)) {
            this.unpHX = mY3jR.unpHX;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 4)) {
            this.gmzPK = mY3jR.gmzPK;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 8)) {
            this.zYD7SXW6 = mY3jR.zYD7SXW6;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 16)) {
            this.xINpNt2d = mY3jR.xINpNt2d;
            this.fdmP9GD = 0;
            this.njNibPNp &= -33;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 32)) {
            this.fdmP9GD = mY3jR.fdmP9GD;
            this.xINpNt2d = null;
            this.njNibPNp &= -17;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 64)) {
            this.vskcqLTQ = mY3jR.vskcqLTQ;
            this.pz7TsV = 0;
            this.njNibPNp &= -129;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 128)) {
            this.pz7TsV = mY3jR.pz7TsV;
            this.vskcqLTQ = null;
            this.njNibPNp &= -65;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 256)) {
            this.dNE3s = mY3jR.dNE3s;
        }
        if (bzHsCEa(mY3jR.njNibPNp, ConstantsKt.MINIMUM_BLOCK_SIZE)) {
            this.zigsCJW = mY3jR.zigsCJW;
            this.i2VlO = mY3jR.i2VlO;
        }
        if (bzHsCEa(mY3jR.njNibPNp, RedirectTrail.MAX_SERIALIZED_LEN)) {
            this.ca3iT = mY3jR.ca3iT;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 4096)) {
            this.qLTwSRg = mY3jR.qLTwSRg;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 8192)) {
            this.cOkM2 = mY3jR.cOkM2;
            this.sRtu3PUY = 0;
            this.njNibPNp &= -16385;
        }
        if (bzHsCEa(mY3jR.njNibPNp, SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE)) {
            this.sRtu3PUY = mY3jR.sRtu3PUY;
            this.cOkM2 = null;
            this.njNibPNp &= -8193;
        }
        if (bzHsCEa(mY3jR.njNibPNp, SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE)) {
            this.nhkrxQ = mY3jR.nhkrxQ;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 65536)) {
            this.xnFvJEz = mY3jR.xnFvJEz;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 131072)) {
            this.bBHqyf = mY3jR.bBHqyf;
        }
        if (bzHsCEa(mY3jR.njNibPNp, EmiUtil.EMI_PLAN_REQUEST_CODE)) {
            this.lw3QOa.putAll(mY3jR.lw3QOa);
            this.c7YX1WU9 = mY3jR.c7YX1WU9;
        }
        if (bzHsCEa(mY3jR.njNibPNp, 524288)) {
            this.lxTJQA = mY3jR.lxTJQA;
        }
        if (!this.xnFvJEz) {
            this.lw3QOa.clear();
            int i10 = this.njNibPNp;
            this.bBHqyf = false;
            this.njNibPNp = i10 & (-133121);
            this.c7YX1WU9 = true;
        }
        this.njNibPNp |= mY3jR.njNibPNp;
        this.ytgMq.zDWsfFRp(mY3jR.ytgMq);
        return rCZ0V();
    }

    public final float f4bPf() {
        return this.vo5p9AUA;
    }

    public final int fk0tr() {
        return this.pz7TsV;
    }

    public final Drawable gA0EO() {
        return this.vskcqLTQ;
    }

    public final boolean gOqrBax(int i10) {
        return bzHsCEa(this.njNibPNp, i10);
    }

    public final MY3jR gbFHS2(VVpVRy vVpVRy, wtq3v5k.VVpVRy vVpVRy2) {
        if (this.gzG2nSGx) {
            return clone().gbFHS2(vVpVRy, vVpVRy2);
        }
        uYRSwDm(vVpVRy);
        return u4hrVG5i(vVpVRy2, false);
    }

    public final boolean hOK23P5() {
        return gOqrBax(8);
    }

    public int hashCode() {
        return Bv3FS.rJCQt16(this.nhkrxQ, Bv3FS.rJCQt16(this.ca3iT, Bv3FS.rJCQt16(this.qLTwSRg, Bv3FS.rJCQt16(this.lw3QOa, Bv3FS.rJCQt16(this.ytgMq, Bv3FS.rJCQt16(this.zYD7SXW6, Bv3FS.rJCQt16(this.gmzPK, Bv3FS.jAM6dcNA(this.lxTJQA, Bv3FS.jAM6dcNA(this.aunfN, Bv3FS.jAM6dcNA(this.xnFvJEz, Bv3FS.jAM6dcNA(this.bBHqyf, Bv3FS.mTWLV(this.zigsCJW, Bv3FS.mTWLV(this.i2VlO, Bv3FS.jAM6dcNA(this.dNE3s, Bv3FS.rJCQt16(this.cOkM2, Bv3FS.mTWLV(this.sRtu3PUY, Bv3FS.rJCQt16(this.vskcqLTQ, Bv3FS.mTWLV(this.pz7TsV, Bv3FS.rJCQt16(this.xINpNt2d, Bv3FS.mTWLV(this.fdmP9GD, Bv3FS.uTIfLNK0(this.vo5p9AUA)))))))))))))))))))));
    }

    public MY3jR htsFy() {
        return gbFHS2(VVpVRy.ivfTYNl, new pswdyn.HicDZW());
    }

    public MY3jR ivfTYNl() {
        return pIeOLUO0(VVpVRy.zDWsfFRp, new pswdyn.Lx1jI());
    }

    public MY3jR jAM6dcNA(int i10) {
        if (this.gzG2nSGx) {
            return clone().jAM6dcNA(i10);
        }
        this.sRtu3PUY = i10;
        int i11 = this.njNibPNp | SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
        this.cOkM2 = null;
        this.njNibPNp = i11 & (-8193);
        return rCZ0V();
    }

    public final boolean jNLC3lHE() {
        return this.xnFvJEz;
    }

    public final int jdF33N() {
        return this.zigsCJW;
    }

    public MY3jR k1RnCK1W(Class cls, wtq3v5k.VVpVRy vVpVRy, boolean z10) {
        if (this.gzG2nSGx) {
            return clone().k1RnCK1W(cls, vVpVRy, z10);
        }
        wjvz9nzo.Lx1jI.zDWsfFRp(cls);
        wjvz9nzo.Lx1jI.zDWsfFRp(vVpVRy);
        this.lw3QOa.put(cls, vVpVRy);
        int i10 = this.njNibPNp;
        this.xnFvJEz = true;
        this.njNibPNp = 67584 | i10;
        this.c7YX1WU9 = false;
        if (z10) {
            this.njNibPNp = i10 | 198656;
            this.bBHqyf = true;
        }
        return rCZ0V();
    }

    public final boolean kOOHmYh() {
        return this.bBHqyf;
    }

    public final boolean m7KrVcu(MY3jR mY3jR) {
        return Float.compare(mY3jR.vo5p9AUA, this.vo5p9AUA) == 0 && this.fdmP9GD == mY3jR.fdmP9GD && Bv3FS.ivfTYNl(this.xINpNt2d, mY3jR.xINpNt2d) && this.pz7TsV == mY3jR.pz7TsV && Bv3FS.ivfTYNl(this.vskcqLTQ, mY3jR.vskcqLTQ) && this.sRtu3PUY == mY3jR.sRtu3PUY && Bv3FS.ivfTYNl(this.cOkM2, mY3jR.cOkM2) && this.dNE3s == mY3jR.dNE3s && this.i2VlO == mY3jR.i2VlO && this.zigsCJW == mY3jR.zigsCJW && this.bBHqyf == mY3jR.bBHqyf && this.xnFvJEz == mY3jR.xnFvJEz && this.aunfN == mY3jR.aunfN && this.lxTJQA == mY3jR.lxTJQA && this.gmzPK.equals(mY3jR.gmzPK) && this.zYD7SXW6 == mY3jR.zYD7SXW6 && this.ytgMq.equals(mY3jR.ytgMq) && this.lw3QOa.equals(mY3jR.lw3QOa) && this.qLTwSRg.equals(mY3jR.qLTwSRg) && Bv3FS.ivfTYNl(this.ca3iT, mY3jR.ca3iT) && Bv3FS.ivfTYNl(this.nhkrxQ, mY3jR.nhkrxQ);
    }

    public final int mK94T() {
        return this.sRtu3PUY;
    }

    public MY3jR mTWLV(int i10) {
        if (this.gzG2nSGx) {
            return clone().mTWLV(i10);
        }
        this.fdmP9GD = i10;
        int i11 = this.njNibPNp | 32;
        this.xINpNt2d = null;
        this.njNibPNp = i11 & (-17);
        return rCZ0V();
    }

    public final Resources.Theme myMyVU() {
        return this.nhkrxQ;
    }

    public MY3jR n84TFkA9(wtq3v5k.AAnYcst aAnYcst) {
        wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst);
        return pGHyP(Gyx10a.osx7Pl0E, aAnYcst).pGHyP(ufnph8.GU39Hcg.eszJ2B0a, aAnYcst);
    }

    public final wtq3v5k.HicDZW nyeBEo() {
        return this.ytgMq;
    }

    public MY3jR oFBLnx7(Class cls, wtq3v5k.VVpVRy vVpVRy) {
        return k1RnCK1W(cls, vVpVRy, false);
    }

    public MY3jR oZ7qYn(Class cls) {
        if (this.gzG2nSGx) {
            return clone().oZ7qYn(cls);
        }
        this.qLTwSRg = (Class) wjvz9nzo.Lx1jI.zDWsfFRp(cls);
        this.njNibPNp |= 4096;
        return rCZ0V();
    }

    public MY3jR oqgjooY() {
        this.kEFka3 = true;
        return iQPti();
    }

    @Override // 
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public MY3jR clone() {
        try {
            MY3jR mY3jR = (MY3jR) super.clone();
            wtq3v5k.HicDZW hicDZW = new wtq3v5k.HicDZW();
            mY3jR.ytgMq = hicDZW;
            hicDZW.zDWsfFRp(this.ytgMq);
            wjvz9nzo.AAnYcst aAnYcst = new wjvz9nzo.AAnYcst();
            mY3jR.lw3QOa = aAnYcst;
            aAnYcst.putAll(this.lw3QOa);
            mY3jR.kEFka3 = false;
            mY3jR.gzG2nSGx = false;
            return mY3jR;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public MY3jR oyaOvpOs() {
        return ajI4U(VVpVRy.eLbhX59K, new JmXmcSi());
    }

    public MY3jR pGHyP(wtq3v5k.GU39Hcg gU39Hcg, Object obj) {
        if (this.gzG2nSGx) {
            return clone().pGHyP(gU39Hcg, obj);
        }
        wjvz9nzo.Lx1jI.zDWsfFRp(gU39Hcg);
        wjvz9nzo.Lx1jI.zDWsfFRp(obj);
        this.ytgMq.ivfTYNl(gU39Hcg, obj);
        return rCZ0V();
    }

    public final MY3jR pIeOLUO0(VVpVRy vVpVRy, wtq3v5k.VVpVRy vVpVRy2) {
        if (this.gzG2nSGx) {
            return clone().pIeOLUO0(vVpVRy, vVpVRy2);
        }
        uYRSwDm(vVpVRy);
        return cNOKsX(vVpVRy2);
    }

    public MY3jR pXVfQS() {
        return baBvqf(VVpVRy.eLbhX59K, new JmXmcSi());
    }

    public MY3jR qCP0O(Drawable drawable) {
        if (this.gzG2nSGx) {
            return clone().qCP0O(drawable);
        }
        this.vskcqLTQ = drawable;
        int i10 = this.njNibPNp | 64;
        this.pz7TsV = 0;
        this.njNibPNp = i10 & (-129);
        return rCZ0V();
    }

    public final MY3jR rCZ0V() {
        if (this.kEFka3) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return iQPti();
    }

    public MY3jR rJCQt16(Drawable drawable) {
        if (this.gzG2nSGx) {
            return clone().rJCQt16(drawable);
        }
        this.xINpNt2d = drawable;
        int i10 = this.njNibPNp | 16;
        this.fdmP9GD = 0;
        this.njNibPNp = i10 & (-33);
        return rCZ0V();
    }

    public MY3jR rjljd6i(d14g6x.JQAVH jqavh) {
        if (this.gzG2nSGx) {
            return clone().rjljd6i(jqavh);
        }
        this.gmzPK = (d14g6x.JQAVH) wjvz9nzo.Lx1jI.zDWsfFRp(jqavh);
        this.njNibPNp |= 4;
        return rCZ0V();
    }

    public final boolean rrOpSI() {
        return this.dNE3s;
    }

    public MY3jR rtsRj(Drawable drawable) {
        if (this.gzG2nSGx) {
            return clone().rtsRj(drawable);
        }
        this.cOkM2 = drawable;
        int i10 = this.njNibPNp | 8192;
        this.sRtu3PUY = 0;
        this.njNibPNp = i10 & (-16385);
        return rCZ0V();
    }

    public final int sMxPLer() {
        return this.fdmP9GD;
    }

    public final boolean sVizei() {
        return this.gzG2nSGx;
    }

    public MY3jR sgCXktTD(boolean z10) {
        if (this.gzG2nSGx) {
            return clone().sgCXktTD(z10);
        }
        this.unpHX = z10;
        this.njNibPNp |= 1048576;
        return rCZ0V();
    }

    public final Map sgXstV() {
        return this.lw3QOa;
    }

    public MY3jR supclA(int i10, int i11) {
        if (this.gzG2nSGx) {
            return clone().supclA(i10, i11);
        }
        this.zigsCJW = i10;
        this.i2VlO = i11;
        this.njNibPNp |= ConstantsKt.MINIMUM_BLOCK_SIZE;
        return rCZ0V();
    }

    public MY3jR u4hrVG5i(wtq3v5k.VVpVRy vVpVRy, boolean z10) {
        if (this.gzG2nSGx) {
            return clone().u4hrVG5i(vVpVRy, z10);
        }
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(vVpVRy, z10);
        k1RnCK1W(Bitmap.class, vVpVRy, z10);
        k1RnCK1W(Drawable.class, o5z56vt6, z10);
        k1RnCK1W(BitmapDrawable.class, o5z56vt6.eLbhX59K(), z10);
        k1RnCK1W(ufnph8.RFQ3AA8.class, new ufnph8.N1vNRFSd(vVpVRy), z10);
        return rCZ0V();
    }

    public MY3jR uTIfLNK0() {
        if (this.gzG2nSGx) {
            return clone().uTIfLNK0();
        }
        this.lw3QOa.clear();
        int i10 = this.njNibPNp;
        this.bBHqyf = false;
        this.xnFvJEz = false;
        this.njNibPNp = (i10 & (-133121)) | 65536;
        this.c7YX1WU9 = true;
        return rCZ0V();
    }

    public MY3jR uYRSwDm(VVpVRy vVpVRy) {
        return pGHyP(VVpVRy.oZ7qYn, wjvz9nzo.Lx1jI.zDWsfFRp(vVpVRy));
    }

    public final boolean wZvYQ() {
        return gOqrBax(EmiUtil.EMI_PLAN_REQUEST_CODE);
    }

    public final int wtGiK9b() {
        return this.i2VlO;
    }

    public final MY3jR yRhi0ouT(VVpVRy vVpVRy, wtq3v5k.VVpVRy vVpVRy2, boolean z10) {
        MY3jR mY3jRPIeOLUO0 = z10 ? pIeOLUO0(vVpVRy, vVpVRy2) : gbFHS2(vVpVRy, vVpVRy2);
        mY3jRPIeOLUO0.c7YX1WU9 = true;
        return mY3jRPIeOLUO0;
    }

    public final boolean ydGaB1bU() {
        return this.unpHX;
    }

    public boolean yiLiUsMh() {
        return this.c7YX1WU9;
    }

    public final com.bumptech.glide.GU39Hcg z3luKc() {
        return this.zYD7SXW6;
    }

    public MY3jR zDWsfFRp() {
        return ajI4U(VVpVRy.zDWsfFRp, new pswdyn.JQAVH());
    }

    public MY3jR zPJpxWz() {
        return pGHyP(ufnph8.GU39Hcg.aXYSYCVY, Boolean.TRUE);
    }

    public MY3jR zgyCN88q(wtq3v5k.XbU7b xbU7b) {
        if (this.gzG2nSGx) {
            return clone().zgyCN88q(xbU7b);
        }
        this.ca3iT = (wtq3v5k.XbU7b) wjvz9nzo.Lx1jI.zDWsfFRp(xbU7b);
        this.njNibPNp |= RedirectTrail.MAX_SERIALIZED_LEN;
        return rCZ0V();
    }

    public final MY3jR iQPti() {
        return this;
    }
}
