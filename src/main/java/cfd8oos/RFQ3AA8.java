package cfd8oos;

import androidx.camera.core.impl.UjGBKKw;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import nuw20tz.AXWzg4r;
import nuw20tz.Bv3FS;
import nuw20tz.CPitRVD;
import nuw20tz.IGmZk;
import nuw20tz.Sk4GIh;
import nuw20tz.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements LksRT6, Bv3FS {
    public final o6e1e5.XbU7b gmzPK;
    public final RkdvoZ vo5p9AUA;
    public final Object njNibPNp = new Object();
    public volatile boolean zYD7SXW6 = false;
    public boolean xINpNt2d = false;
    public boolean fdmP9GD = false;
    public IGmZk vskcqLTQ = null;

    public RFQ3AA8(RkdvoZ rkdvoZ, o6e1e5.XbU7b xbU7b) {
        this.vo5p9AUA = rkdvoZ;
        this.gmzPK = xbU7b;
        if (rkdvoZ.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
            xbU7b.bsO5Vo();
        } else {
            xbU7b.z3luKc();
        }
        rkdvoZ.getLifecycle().eszJ2B0a(this);
    }

    public static /* synthetic */ void zDWsfFRp(knkelhif.AAnYcst aAnYcst, IGmZk iGmZk) {
        HashSet hashSet = new HashSet();
        if (aAnYcst != null) {
            hashSet.addAll(aAnYcst.eszJ2B0a());
        }
        iGmZk.zDWsfFRp().accept(hashSet);
    }

    @Override // nuw20tz.Bv3FS
    public AXWzg4r aXYSYCVY() {
        return this.gmzPK.aXYSYCVY();
    }

    public boolean bsO5Vo() {
        boolean zUTIfLNK0;
        synchronized (this.njNibPNp) {
            IGmZk iGmZk = this.vskcqLTQ;
            zUTIfLNK0 = iGmZk == null ? false : iGmZk.uTIfLNK0();
        }
        return zUTIfLNK0;
    }

    public void c1pvtY(IGmZk iGmZk) {
        synchronized (this.njNibPNp) {
            try {
                IGmZk iGmZk2 = this.vskcqLTQ;
                if (iGmZk2 != null && iGmZk2.uTIfLNK0() == iGmZk.uTIfLNK0()) {
                    CPitRVD cPitRVD = null;
                    if (this.vskcqLTQ.uTIfLNK0() || iGmZk.uTIfLNK0()) {
                        if (this.vskcqLTQ.uTIfLNK0() && iGmZk.uTIfLNK0()) {
                            ArrayList arrayList = new ArrayList(this.vskcqLTQ.qLLw0g());
                            arrayList.removeAll(iGmZk.qLLw0g());
                            if (!arrayList.isEmpty()) {
                                cPitRVD = new CPitRVD(arrayList, this.vskcqLTQ.q1ORKN(), this.vskcqLTQ.eLbhX59K());
                            }
                            this.vskcqLTQ = cPitRVD;
                        }
                    } else if (this.vskcqLTQ != iGmZk) {
                        return;
                    } else {
                        this.vskcqLTQ = null;
                    }
                    ArrayList arrayList2 = new ArrayList(iGmZk.qLLw0g());
                    arrayList2.retainAll(this.gmzPK.ydGaB1bU());
                    this.gmzPK.pXVfQS(arrayList2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eImdmIyv() {
        synchronized (this.njNibPNp) {
            o6e1e5.XbU7b xbU7b = this.gmzPK;
            xbU7b.pXVfQS(xbU7b.ydGaB1bU());
            this.vskcqLTQ = null;
        }
    }

    @Override // nuw20tz.Bv3FS
    public VVpVRy eszJ2B0a() {
        return this.gmzPK.eszJ2B0a();
    }

    public void mK94T() {
        synchronized (this.njNibPNp) {
            try {
                if (this.xINpNt2d) {
                    this.xINpNt2d = false;
                    if (this.vo5p9AUA.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
                        onStart(this.vo5p9AUA);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void mTWLV(final IGmZk iGmZk) {
        synchronized (this.njNibPNp) {
            try {
                if (this.vskcqLTQ == null) {
                    this.vskcqLTQ = iGmZk;
                } else if (iGmZk.uTIfLNK0()) {
                    if (!this.vskcqLTQ.uTIfLNK0()) {
                        throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                    }
                    ArrayList arrayList = new ArrayList(this.vskcqLTQ.qLLw0g());
                    arrayList.addAll(iGmZk.qLLw0g());
                    this.vskcqLTQ = new CPitRVD(arrayList, iGmZk.q1ORKN(), iGmZk.eLbhX59K());
                } else {
                    if (this.vskcqLTQ.uTIfLNK0()) {
                        throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                    }
                    this.vskcqLTQ = iGmZk;
                    o6e1e5.XbU7b xbU7b = this.gmzPK;
                    xbU7b.pXVfQS(xbU7b.ydGaB1bU());
                }
                this.gmzPK.qCP0O(iGmZk.q1ORKN());
                this.gmzPK.oFBLnx7(iGmZk.eLbhX59K());
                this.gmzPK.cn2fu(iGmZk.rjljd6i());
                this.gmzPK.supclA(iGmZk.osx7Pl0E());
                final knkelhif.AAnYcst aAnYcstAXYSYCVY = knkelhif.AAnYcst.aXYSYCVY(iGmZk, (UjGBKKw) aXYSYCVY());
                iGmZk.ivfTYNl().execute(new Runnable() { // from class: cfd8oos.AAnYcst
                    @Override // java.lang.Runnable
                    public final void run() {
                        RFQ3AA8.zDWsfFRp(aAnYcstAXYSYCVY, iGmZk);
                    }
                });
                this.gmzPK.mTWLV(iGmZk.qLLw0g(), aAnYcstAXYSYCVY);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean n84TFkA9(Sk4GIh sk4GIh) {
        boolean zContains;
        synchronized (this.njNibPNp) {
            zContains = this.gmzPK.ydGaB1bU().contains(sk4GIh);
        }
        return zContains;
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
    public void onDestroy(RkdvoZ rkdvoZ) {
        synchronized (this.njNibPNp) {
            o6e1e5.XbU7b xbU7b = this.gmzPK;
            xbU7b.pXVfQS(xbU7b.ydGaB1bU());
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_PAUSE)
    public void onPause(RkdvoZ rkdvoZ) {
        this.gmzPK.uTIfLNK0(false);
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_RESUME)
    public void onResume(RkdvoZ rkdvoZ) {
        this.gmzPK.uTIfLNK0(true);
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_START)
    public void onStart(RkdvoZ rkdvoZ) {
        synchronized (this.njNibPNp) {
            try {
                if (!this.xINpNt2d && !this.fdmP9GD) {
                    this.gmzPK.bsO5Vo();
                    this.zYD7SXW6 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_STOP)
    public void onStop(RkdvoZ rkdvoZ) {
        synchronized (this.njNibPNp) {
            try {
                if (!this.xINpNt2d && !this.fdmP9GD) {
                    this.gmzPK.z3luKc();
                    this.zYD7SXW6 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public List oyaOvpOs() {
        List listUnmodifiableList;
        synchronized (this.njNibPNp) {
            listUnmodifiableList = Collections.unmodifiableList(this.gmzPK.ydGaB1bU());
        }
        return listUnmodifiableList;
    }

    public o6e1e5.XbU7b rJCQt16() {
        return this.gmzPK;
    }

    public RkdvoZ rtsRj() {
        RkdvoZ rkdvoZ;
        synchronized (this.njNibPNp) {
            rkdvoZ = this.vo5p9AUA;
        }
        return rkdvoZ;
    }

    public void sMxPLer() {
        synchronized (this.njNibPNp) {
            try {
                if (this.xINpNt2d) {
                    return;
                }
                onStop(this.vo5p9AUA);
                this.xINpNt2d = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
