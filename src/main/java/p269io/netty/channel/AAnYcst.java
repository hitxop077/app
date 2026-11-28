package p269io.netty.channel;

import Ia.RkdvoZ;
import com.paytm.network.utils.RedirectTrail;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.GAUtil;
import p269io.netty.util.H8UuVVi;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.O5Z56VT6;
import p269io.netty.util.internal.PGzD6265;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst implements p269io.netty.channel.VVpVRy, H8UuVVi {
    public static final p269io.netty.util.internal.logging.LNd998w i2VlO = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(AAnYcst.class);
    public static final AtomicIntegerFieldUpdater zigsCJW = AtomicIntegerFieldUpdater.newUpdater(AAnYcst.class, "dNE3s");
    public volatile int dNE3s = 0;
    public final int fdmP9GD;
    public final Qq2TyU2J gmzPK;
    public volatile AAnYcst njNibPNp;
    public VVpVRy pz7TsV;
    public volatile AAnYcst vo5p9AUA;
    public final Ia.VVpVRy vskcqLTQ;
    public final boolean xINpNt2d;
    public final String zYD7SXW6;

    /* JADX INFO: renamed from: io.netty.channel.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC1434AAnYcst implements Runnable {
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ IMpOqqn vo5p9AUA;

        public RunnableC1434AAnYcst(AAnYcst aAnYcst, IMpOqqn iMpOqqn) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = iMpOqqn;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.cNOKsX(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements Runnable {
        public final /* synthetic */ SocketAddress gmzPK;
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ SocketAddress vo5p9AUA;
        public final /* synthetic */ IMpOqqn zYD7SXW6;

        public Bv3FS(AAnYcst aAnYcst, SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = socketAddress;
            this.gmzPK = socketAddress2;
            this.zYD7SXW6 = iMpOqqn;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.u4hrVG5i(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg implements Runnable {
        public final /* synthetic */ Throwable vo5p9AUA;

        public GU39Hcg(Throwable th2) {
            this.vo5p9AUA = th2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.nZaGFW(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW implements Runnable {
        public final /* synthetic */ Object vo5p9AUA;

        public HicDZW(Object obj) {
            this.vo5p9AUA = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.pfHToxF(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JQAVH implements Runnable {
        public final /* synthetic */ Object vo5p9AUA;

        public JQAVH(Object obj) {
            this.vo5p9AUA = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.ajI4U(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements Runnable {
        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.pGHyP();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements Runnable {
        public final /* synthetic */ IMpOqqn gmzPK;
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ SocketAddress vo5p9AUA;

        public Lx1jI(AAnYcst aAnYcst, SocketAddress socketAddress, IMpOqqn iMpOqqn) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = socketAddress;
            this.gmzPK = iMpOqqn;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.oFBLnx7(this.vo5p9AUA, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ IMpOqqn vo5p9AUA;

        public MY3jR(AAnYcst aAnYcst, IMpOqqn iMpOqqn) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = iMpOqqn;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.sgCXktTD(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd implements Runnable {
        public N1vNRFSd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.ax4dV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ AAnYcst njNibPNp;
        public final /* synthetic */ IMpOqqn vo5p9AUA;

        public RFQ3AA8(AAnYcst aAnYcst, IMpOqqn iMpOqqn) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = iMpOqqn;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.aB0u11(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements Runnable {
        public Object gmzPK;
        public final io.netty.util.internal.Bv3FS.MY3jR njNibPNp;
        public AAnYcst vo5p9AUA;
        public int xINpNt2d;
        public IMpOqqn zYD7SXW6;
        public static final p269io.netty.util.internal.Bv3FS fdmP9GD = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());
        public static final boolean vskcqLTQ = LksRT6.zDWsfFRp("io.netty.transport.estimateSizeOnSubmit", true);
        public static final int pz7TsV = LksRT6.ivfTYNl("io.netty.transport.writeTaskSizeOverhead", 32);

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
            @Override // io.netty.util.internal.Bv3FS.AAnYcst
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SFMiYa eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
                return new SFMiYa(mY3jR, null);
            }
        }

        public /* synthetic */ SFMiYa(io.netty.util.internal.Bv3FS.MY3jR mY3jR, LNd998w lNd998w) {
            this(mY3jR);
        }

        public static void eLbhX59K(SFMiYa sFMiYa, AAnYcst aAnYcst, Object obj, IMpOqqn iMpOqqn, boolean z10) {
            sFMiYa.vo5p9AUA = aAnYcst;
            sFMiYa.gmzPK = obj;
            sFMiYa.zYD7SXW6 = iMpOqqn;
            if (vskcqLTQ) {
                sFMiYa.xINpNt2d = aAnYcst.gmzPK.rCZ0V().eszJ2B0a(obj) + pz7TsV;
                aAnYcst.gmzPK.pv6OM(sFMiYa.xINpNt2d);
            } else {
                sFMiYa.xINpNt2d = 0;
            }
            if (z10) {
                sFMiYa.xINpNt2d |= Integer.MIN_VALUE;
            }
        }

        public static SFMiYa zDWsfFRp(AAnYcst aAnYcst, Object obj, IMpOqqn iMpOqqn, boolean z10) {
            SFMiYa sFMiYa = (SFMiYa) fdmP9GD.eszJ2B0a();
            eLbhX59K(sFMiYa, aAnYcst, obj, iMpOqqn, z10);
            return sFMiYa;
        }

        public final void aXYSYCVY() {
            if (vskcqLTQ) {
                this.vo5p9AUA.gmzPK.gbFHS2(this.xINpNt2d & IntCompanionObject.MAX_VALUE);
            }
        }

        public void eszJ2B0a() {
            try {
                aXYSYCVY();
            } finally {
                ivfTYNl();
            }
        }

        public final void ivfTYNl() {
            this.vo5p9AUA = null;
            this.gmzPK = null;
            this.zYD7SXW6 = null;
            this.njNibPNp.nyeBEo(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                aXYSYCVY();
                if (this.xINpNt2d >= 0) {
                    this.vo5p9AUA.o2Yc6s8(this.gmzPK, this.zYD7SXW6);
                } else {
                    this.vo5p9AUA.bJd1xA(this.gmzPK, this.zYD7SXW6);
                }
            } finally {
                ivfTYNl();
            }
        }

        public SFMiYa(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy {
        public final AAnYcst eszJ2B0a;
        public final Runnable aXYSYCVY = new MY3jR();
        public final Runnable eLbhX59K = new RunnableC1435AAnYcst();
        public final Runnable zDWsfFRp = new RFQ3AA8();
        public final Runnable ivfTYNl = new LNd998w();

        /* JADX INFO: renamed from: io.netty.channel.AAnYcst$VVpVRy$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1435AAnYcst implements Runnable {
            public RunnableC1435AAnYcst() {
            }

            @Override // java.lang.Runnable
            public void run() {
                VVpVRy.this.eszJ2B0a.jwHWK();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w implements Runnable {
            public LNd998w() {
            }

            @Override // java.lang.Runnable
            public void run() {
                VVpVRy.this.eszJ2B0a.rE2D9ww();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                VVpVRy.this.eszJ2B0a.yRhi0ouT();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements Runnable {
            public RFQ3AA8() {
            }

            @Override // java.lang.Runnable
            public void run() {
                VVpVRy.this.eszJ2B0a.k1RnCK1W();
            }
        }

        public VVpVRy(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 implements Runnable {
        public W7Cnq5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.cn2fu();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b implements Runnable {
        public XbU7b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.gbFHS2();
        }
    }

    public AAnYcst(Qq2TyU2J qq2TyU2J, Ia.VVpVRy vVpVRy, String str, Class cls) {
        this.zYD7SXW6 = (String) p269io.netty.util.internal.VVpVRy.eLbhX59K(str, "name");
        this.gmzPK = qq2TyU2J;
        this.vskcqLTQ = vVpVRy;
        this.fdmP9GD = p269io.netty.channel.SFMiYa.eLbhX59K(cls);
        this.xINpNt2d = vVpVRy == null || (vVpVRy instanceof RkdvoZ);
    }

    public static void asrpyB(AAnYcst aAnYcst) {
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.ax4dV();
        } else {
            vVpVRyANB31q.execute(aAnYcst.new N1vNRFSd());
        }
    }

    public static void e13FQ6(AAnYcst aAnYcst, Object obj) {
        Object objPjLCAo = aAnYcst.gmzPK.pjLCAo(p269io.netty.util.internal.VVpVRy.eLbhX59K(obj, "msg"), aAnYcst);
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.ajI4U(objPjLCAo);
        } else {
            vVpVRyANB31q.execute(aAnYcst.new JQAVH(objPjLCAo));
        }
    }

    public static boolean elpzZmY(AAnYcst aAnYcst, Ia.VVpVRy vVpVRy, int i10, int i11) {
        if (((i11 | i10) & aAnYcst.fdmP9GD) != 0) {
            return aAnYcst.aNB31q() == vVpVRy && (aAnYcst.fdmP9GD & i10) == 0;
        }
        return true;
    }

    public static void h50zL1N(Throwable th2, IMpOqqn iMpOqqn) {
        O5Z56VT6.aXYSYCVY(iMpOqqn, th2, iMpOqqn instanceof TPlO3 ? null : i2VlO);
    }

    public static void pIeOLUO0(AAnYcst aAnYcst) {
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.k1RnCK1W();
            return;
        }
        VVpVRy vVpVRy = aAnYcst.pz7TsV;
        if (vVpVRy == null) {
            vVpVRy = new VVpVRy(aAnYcst);
            aAnYcst.pz7TsV = vVpVRy;
        }
        vVpVRyANB31q.execute(vVpVRy.zDWsfFRp);
    }

    public static void qCP0O(AAnYcst aAnYcst) {
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.cn2fu();
        } else {
            vVpVRyANB31q.execute(aAnYcst.new W7Cnq5());
        }
    }

    public static void r5PETn(AAnYcst aAnYcst, Object obj) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(obj, GAUtil.EVENT);
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.pfHToxF(obj);
        } else {
            vVpVRyANB31q.execute(aAnYcst.new HicDZW(obj));
        }
    }

    public static void rCZ0V(AAnYcst aAnYcst) {
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.yRhi0ouT();
            return;
        }
        VVpVRy vVpVRy = aAnYcst.pz7TsV;
        if (vVpVRy == null) {
            vVpVRy = new VVpVRy(aAnYcst);
            aAnYcst.pz7TsV = vVpVRy;
        }
        vVpVRyANB31q.execute(vVpVRy.aXYSYCVY);
    }

    public static void supclA(AAnYcst aAnYcst) {
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.gbFHS2();
        } else {
            vVpVRyANB31q.execute(aAnYcst.new XbU7b());
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean xAepMXB(Ia.VVpVRy r0, java.lang.Runnable r1, p269io.netty.channel.IMpOqqn r2, java.lang.Object r3, boolean r4) {
        /*
            if (r4 == 0) goto Le
            boolean r4 = r0 instanceof Ia.MY3jR     // Catch: java.lang.Throwable -> Lc
            if (r4 == 0) goto Le
            Ia.MY3jR r0 = (Ia.MY3jR) r0     // Catch: java.lang.Throwable -> Lc
            r0.ivfTYNl(r1)     // Catch: java.lang.Throwable -> Lc
            goto L11
        Lc:
            r0 = move-exception
            goto L13
        Le:
            r0.execute(r1)     // Catch: java.lang.Throwable -> Lc
        L11:
            r0 = 1
            return r0
        L13:
            if (r3 == 0) goto L1e
            p269io.netty.util.ReferenceCountUtil.release(r3)     // Catch: java.lang.Throwable -> L19
            goto L1e
        L19:
            r1 = move-exception
            r2.oZ7qYn(r0)
            throw r1
        L1e:
            r2.oZ7qYn(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.netty.channel.AAnYcst.xAepMXB(Ia.VVpVRy, java.lang.Runnable, io.netty.channel.IMpOqqn, java.lang.Object, boolean):boolean");
    }

    public static void zgyCN88q(AAnYcst aAnYcst) {
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.pGHyP();
        } else {
            vVpVRyANB31q.execute(aAnYcst.new LNd998w());
        }
    }

    public final void aB0u11(IMpOqqn iMpOqqn) {
        if (!gGesuy64()) {
            deregister(iMpOqqn);
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.eszJ2B0a(this, iMpOqqn);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).eszJ2B0a(this, iMpOqqn);
            } else {
                ((JmXmcSi) lx1jISgXstV).eszJ2B0a(this, iMpOqqn);
            }
        } catch (Throwable th2) {
            h50zL1N(th2, iMpOqqn);
        }
    }

    @Override // p269io.netty.channel.VVpVRy
    public Ia.VVpVRy aNB31q() {
        Ia.VVpVRy vVpVRy = this.vskcqLTQ;
        return vVpVRy == null ? dUI84().eventLoop() : vVpVRy;
    }

    public final void ajI4U(Object obj) {
        if (!gGesuy64()) {
            bsO5Vo(obj);
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.osx7Pl0E(this, obj);
            } else {
                ((VI3TfJlk) lx1jISgXstV).osx7Pl0E(this, obj);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    public final void akPTh9t() {
        try {
            if (this.dNE3s == 2) {
                sgXstV().q1ORKN(this);
            }
        } finally {
            hFmLjv();
        }
    }

    @Override // p269io.netty.channel.VVpVRy
    public Aa.VVpVRy alloc() {
        return dUI84().config().eszJ2B0a();
    }

    public final void ax4dV() {
        if (!gGesuy64()) {
            myMyVU();
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.qLLw0g(this);
            } else if (lx1jISgXstV instanceof Gyx10a) {
                ((Gyx10a) lx1jISgXstV).qLLw0g(this);
            } else {
                ((VI3TfJlk) lx1jISgXstV).qLLw0g(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    public void bJd1xA(Object obj, IMpOqqn iMpOqqn) {
        if (!gGesuy64()) {
            writeAndFlush(obj, iMpOqqn);
        } else {
            cSo0B(obj, iMpOqqn);
            oG3PNj();
        }
    }

    public final AAnYcst baBvqf(int i10) {
        Ia.VVpVRy vVpVRyANB31q = aNB31q();
        AAnYcst aAnYcst = this;
        do {
            aAnYcst = aAnYcst.njNibPNp;
        } while (elpzZmY(aAnYcst, vVpVRyANB31q, i10, 510));
        return aAnYcst;
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW bind(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(socketAddress, "localAddress");
        if (oZuW0(iMpOqqn, false)) {
            return iMpOqqn;
        }
        AAnYcst aAnYcstZlPyDfl = zlPyDfl(ConstantsKt.MINIMUM_BLOCK_SIZE);
        Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcstZlPyDfl.oFBLnx7(socketAddress, iMpOqqn);
            return iMpOqqn;
        }
        xAepMXB(vVpVRyANB31q, new Lx1jI(aAnYcstZlPyDfl, socketAddress, iMpOqqn), iMpOqqn, null, false);
        return iMpOqqn;
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy bsO5Vo(Object obj) {
        e13FQ6(baBvqf(32), obj);
        return this;
    }

    public final void cNOKsX(IMpOqqn iMpOqqn) {
        if (!gGesuy64()) {
            close(iMpOqqn);
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.rtsRj(this, iMpOqqn);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).rtsRj(this, iMpOqqn);
            } else {
                ((JmXmcSi) lx1jISgXstV).rtsRj(this, iMpOqqn);
            }
        } catch (Throwable th2) {
            h50zL1N(th2, iMpOqqn);
        }
    }

    public final void cSo0B(Object obj, IMpOqqn iMpOqqn) {
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.rjljd6i(this, obj, iMpOqqn);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).rjljd6i(this, obj, iMpOqqn);
            } else {
                ((JmXmcSi) lx1jISgXstV).rjljd6i(this, obj, iMpOqqn);
            }
        } catch (Throwable th2) {
            h50zL1N(th2, iMpOqqn);
        }
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW close() {
        return close(newPromise());
    }

    public final void cn2fu() {
        if (!gGesuy64()) {
            fIz14cTt();
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.mTWLV(this);
            } else if (lx1jISgXstV instanceof Gyx10a) {
                ((Gyx10a) lx1jISgXstV).mTWLV(this);
            } else {
                ((VI3TfJlk) lx1jISgXstV).mTWLV(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW connect(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        return connect(socketAddress, null, iMpOqqn);
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.N1vNRFSd dUI84() {
        return this.gmzPK.dUI84();
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW deregister(IMpOqqn iMpOqqn) {
        if (oZuW0(iMpOqqn, false)) {
            return iMpOqqn;
        }
        AAnYcst aAnYcstZlPyDfl = zlPyDfl(8192);
        Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcstZlPyDfl.aB0u11(iMpOqqn);
            return iMpOqqn;
        }
        xAepMXB(vVpVRyANB31q, new RFQ3AA8(aAnYcstZlPyDfl, iMpOqqn), iMpOqqn, null, false);
        return iMpOqqn;
    }

    public p269io.netty.channel.HicDZW dhljW() {
        return deregister(newPromise());
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW disconnect(IMpOqqn iMpOqqn) {
        if (!dUI84().metadata().aXYSYCVY()) {
            return close(iMpOqqn);
        }
        if (oZuW0(iMpOqqn, false)) {
            return iMpOqqn;
        }
        AAnYcst aAnYcstZlPyDfl = zlPyDfl(EmiUtil.EMI_PLAN_REQUEST_CODE);
        Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcstZlPyDfl.sgCXktTD(iMpOqqn);
            return iMpOqqn;
        }
        xAepMXB(vVpVRyANB31q, new MY3jR(aAnYcstZlPyDfl, iMpOqqn), iMpOqqn, null, false);
        return iMpOqqn;
    }

    @Override // p269io.netty.util.H8UuVVi
    public String eLbhX59K() {
        return '\'' + this.zYD7SXW6 + "' will handle the message from this point.";
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy eTQUrp(Throwable th2) {
        pv6OM(baBvqf(1), th2);
        return this;
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy f4bPf(Object obj) {
        r5PETn(baBvqf(128), obj);
        return this;
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy fIz14cTt() {
        qCP0O(baBvqf(16));
        return this;
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy flush() {
        AAnYcst aAnYcstZlPyDfl = zlPyDfl(65536);
        Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcstZlPyDfl.rE2D9ww();
            return this;
        }
        VVpVRy vVpVRy = aAnYcstZlPyDfl.pz7TsV;
        if (vVpVRy == null) {
            vVpVRy = new VVpVRy(aAnYcstZlPyDfl);
            aAnYcstZlPyDfl.pz7TsV = vVpVRy;
        }
        xAepMXB(vVpVRyANB31q, vVpVRy.ivfTYNl, dUI84().voidPromise(), null, false);
        return this;
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy gA0EO() {
        rCZ0V(baBvqf(64));
        return this;
    }

    public final boolean gGesuy64() {
        int i10 = this.dNE3s;
        return i10 == 2 || (!this.xINpNt2d && i10 == 1);
    }

    public final void gbFHS2() {
        if (!gGesuy64()) {
            z3luKc();
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.zDWsfFRp(this);
            } else if (lx1jISgXstV instanceof Gyx10a) {
                ((Gyx10a) lx1jISgXstV).zDWsfFRp(this);
            } else {
                ((VI3TfJlk) lx1jISgXstV).zDWsfFRp(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    public final void hFmLjv() {
        this.dNE3s = 3;
    }

    public p269io.netty.channel.HicDZW htsFy(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return connect(socketAddress, socketAddress2, newPromise());
    }

    public p269io.netty.channel.HicDZW jQ1un5PA(Object obj) {
        return writeAndFlush(obj, newPromise());
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy jdF33N() {
        pIeOLUO0(baBvqf(256));
        return this;
    }

    public final void jwHWK() {
        if (!gGesuy64()) {
            read();
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.jAM6dcNA(this);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).jAM6dcNA(this);
            } else {
                ((JmXmcSi) lx1jISgXstV).jAM6dcNA(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    public final void k1RnCK1W() {
        if (!gGesuy64()) {
            jdF33N();
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.n84TFkA9(this);
            } else if (lx1jISgXstV instanceof Gyx10a) {
                ((Gyx10a) lx1jISgXstV).n84TFkA9(this);
            } else {
                ((VI3TfJlk) lx1jISgXstV).n84TFkA9(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    public p269io.netty.channel.HicDZW kOOHmYh(SocketAddress socketAddress) {
        return bind(socketAddress, newPromise());
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy myMyVU() {
        asrpyB(baBvqf(4));
        return this;
    }

    public final void nZaGFW(Throwable th2) {
        if (!gGesuy64()) {
            eTQUrp(th2);
            return;
        }
        try {
            sgXstV().uTIfLNK0(this, th2);
        } catch (Throwable th3) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = i2VlO;
            if (lNd998w.isDebugEnabled()) {
                lNd998w.debug("An exception {}was thrown by a user handler's exceptionCaught() method while handling the following exception:", PGzD6265.eLbhX59K(th3), th2);
            } else if (lNd998w.isWarnEnabled()) {
                lNd998w.warn("An exception '{}' [enable DEBUG level for full stacktrace] was thrown by a user handler's exceptionCaught() method while handling the following exception:", th3, th2);
            }
        }
    }

    @Override // p269io.netty.channel.XR9Xco
    public IMpOqqn newPromise() {
        return new RNKsLmd(dUI84(), aNB31q());
    }

    public void o2Yc6s8(Object obj, IMpOqqn iMpOqqn) {
        if (gGesuy64()) {
            cSo0B(obj, iMpOqqn);
        } else {
            write(obj, iMpOqqn);
        }
    }

    public final void oFBLnx7(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        if (!gGesuy64()) {
            bind(socketAddress, iMpOqqn);
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.oZ7qYn(this, socketAddress, iMpOqqn);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).oZ7qYn(this, socketAddress, iMpOqqn);
            } else {
                ((JmXmcSi) lx1jISgXstV).oZ7qYn(this, socketAddress, iMpOqqn);
            }
        } catch (Throwable th2) {
            h50zL1N(th2, iMpOqqn);
        }
    }

    public final void oG3PNj() {
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.zPJpxWz(this);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).zPJpxWz(this);
            } else {
                ((JmXmcSi) lx1jISgXstV).zPJpxWz(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    public final boolean oZuW0(IMpOqqn iMpOqqn, boolean z10) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(iMpOqqn, "promise");
        if (iMpOqqn.isDone()) {
            if (iMpOqqn.isCancelled()) {
                return true;
            }
            throw new IllegalArgumentException("promise already done: " + iMpOqqn);
        }
        if (iMpOqqn.dUI84() != dUI84()) {
            throw new IllegalArgumentException(String.format("promise.channel does not match: %s (expected: %s)", iMpOqqn.dUI84(), dUI84()));
        }
        if (iMpOqqn.getClass() == RNKsLmd.class) {
            return false;
        }
        if (!z10 && (iMpOqqn instanceof TPlO3)) {
            throw new IllegalArgumentException(p269io.netty.util.internal.H8UuVVi.oZ7qYn(TPlO3.class) + " not allowed for this operation");
        }
        if (!(iMpOqqn instanceof io.netty.channel.MY3jR.N1vNRFSd)) {
            return false;
        }
        throw new IllegalArgumentException(p269io.netty.util.internal.H8UuVVi.oZ7qYn(io.netty.channel.MY3jR.N1vNRFSd.class) + " not allowed in a pipeline");
    }

    public p269io.netty.channel.HicDZW oqgjooY(SocketAddress socketAddress) {
        return connect(socketAddress, newPromise());
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy oyaOvpOs() {
        zgyCN88q(baBvqf(2));
        return this;
    }

    public final void pGHyP() {
        if (!gGesuy64()) {
            oyaOvpOs();
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.yxejkub(this);
            } else if (lx1jISgXstV instanceof Gyx10a) {
                ((Gyx10a) lx1jISgXstV).yxejkub(this);
            } else {
                ((VI3TfJlk) lx1jISgXstV).yxejkub(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    public p269io.netty.channel.HicDZW pXVfQS() {
        return disconnect(newPromise());
    }

    public final void pfHToxF(Object obj) {
        if (!gGesuy64()) {
            f4bPf(obj);
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.sMxPLer(this, obj);
            } else if (lx1jISgXstV instanceof Gyx10a) {
                ((Gyx10a) lx1jISgXstV).sMxPLer(this, obj);
            } else {
                ((VI3TfJlk) lx1jISgXstV).sMxPLer(this, obj);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    @Override // p269io.netty.channel.VVpVRy
    public H8UuVVi pipeline() {
        return this.gmzPK;
    }

    public String rD35B() {
        return this.zYD7SXW6;
    }

    public final void rE2D9ww() {
        if (gGesuy64()) {
            oG3PNj();
        } else {
            flush();
        }
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy read() {
        AAnYcst aAnYcstZlPyDfl = zlPyDfl(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcstZlPyDfl.jwHWK();
            return this;
        }
        VVpVRy vVpVRy = aAnYcstZlPyDfl.pz7TsV;
        if (vVpVRy == null) {
            vVpVRy = new VVpVRy(aAnYcstZlPyDfl);
            aAnYcstZlPyDfl.pz7TsV = vVpVRy;
        }
        vVpVRyANB31q.execute(vVpVRy.eLbhX59K);
        return this;
    }

    public final void rxiMtKDl(Object obj, boolean z10, IMpOqqn iMpOqqn) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(obj, "msg");
        try {
            if (oZuW0(iMpOqqn, true)) {
                ReferenceCountUtil.release(obj);
                return;
            }
            AAnYcst aAnYcstZlPyDfl = zlPyDfl(z10 ? 98304 : p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
            Object objPjLCAo = this.gmzPK.pjLCAo(obj, aAnYcstZlPyDfl);
            Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
            if (vVpVRyANB31q.jNLC3lHE()) {
                if (z10) {
                    aAnYcstZlPyDfl.bJd1xA(objPjLCAo, iMpOqqn);
                    return;
                } else {
                    aAnYcstZlPyDfl.o2Yc6s8(objPjLCAo, iMpOqqn);
                    return;
                }
            }
            SFMiYa sFMiYaZDWsfFRp = SFMiYa.zDWsfFRp(aAnYcstZlPyDfl, objPjLCAo, iMpOqqn, z10);
            if (xAepMXB(vVpVRyANB31q, sFMiYaZDWsfFRp, iMpOqqn, objPjLCAo, !z10)) {
                return;
            }
            sFMiYaZDWsfFRp.eszJ2B0a();
        } catch (RuntimeException e10) {
            ReferenceCountUtil.release(obj);
            throw e10;
        }
    }

    public final void sgCXktTD(IMpOqqn iMpOqqn) {
        if (!gGesuy64()) {
            disconnect(iMpOqqn);
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.ivfTYNl(this, iMpOqqn);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).ivfTYNl(this, iMpOqqn);
            } else {
                ((JmXmcSi) lx1jISgXstV).ivfTYNl(this, iMpOqqn);
            }
        } catch (Throwable th2) {
            h50zL1N(th2, iMpOqqn);
        }
    }

    public final void sxIF4R1() {
        zigsCJW.compareAndSet(this, 0, 1);
    }

    public final boolean tV9jQB5() {
        int i10;
        do {
            i10 = this.dNE3s;
            if (i10 == 3) {
                return false;
            }
        } while (!zigsCJW.compareAndSet(this, i10, 2));
        return true;
    }

    public String toString() {
        return p269io.netty.util.internal.H8UuVVi.oZ7qYn(p269io.netty.channel.VVpVRy.class) + '(' + this.zYD7SXW6 + ", " + dUI84() + ')';
    }

    public final void u4hrVG5i(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
        if (!gGesuy64()) {
            connect(socketAddress, socketAddress2, iMpOqqn);
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.rJCQt16(this, socketAddress, socketAddress2, iMpOqqn);
            } else if (lx1jISgXstV instanceof Jg4Z0Io9) {
                ((Jg4Z0Io9) lx1jISgXstV).rJCQt16(this, socketAddress, socketAddress2, iMpOqqn);
            } else {
                ((JmXmcSi) lx1jISgXstV).rJCQt16(this, socketAddress, socketAddress2, iMpOqqn);
            }
        } catch (Throwable th2) {
            h50zL1N(th2, iMpOqqn);
        }
    }

    @Override // p269io.netty.channel.XR9Xco
    public IMpOqqn voidPromise() {
        return dUI84().voidPromise();
    }

    public final void wZvYQ() {
        if (tV9jQB5()) {
            sgXstV().uYRSwDm(this);
        }
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW write(Object obj) {
        return write(obj, newPromise());
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW writeAndFlush(Object obj, IMpOqqn iMpOqqn) {
        rxiMtKDl(obj, true, iMpOqqn);
        return iMpOqqn;
    }

    public final void yRhi0ouT() {
        if (!gGesuy64()) {
            gA0EO();
            return;
        }
        try {
            p269io.netty.channel.Lx1jI lx1jISgXstV = sgXstV();
            Qq2TyU2J.GU39Hcg gU39Hcg = this.gmzPK.njNibPNp;
            if (lx1jISgXstV == gU39Hcg) {
                gU39Hcg.aXYSYCVY(this);
            } else {
                ((VI3TfJlk) lx1jISgXstV).aXYSYCVY(this);
            }
        } catch (Throwable th2) {
            nZaGFW(th2);
        }
    }

    @Override // p269io.netty.channel.VVpVRy
    public boolean ydGaB1bU() {
        return this.dNE3s == 3;
    }

    @Override // p269io.netty.channel.VVpVRy
    public p269io.netty.channel.VVpVRy z3luKc() {
        supclA(baBvqf(8));
        return this;
    }

    public final AAnYcst zlPyDfl(int i10) {
        Ia.VVpVRy vVpVRyANB31q = aNB31q();
        AAnYcst aAnYcst = this;
        do {
            aAnYcst = aAnYcst.vo5p9AUA;
        } while (elpzZmY(aAnYcst, vVpVRyANB31q, i10, 130560));
        return aAnYcst;
    }

    public static void pv6OM(AAnYcst aAnYcst, Throwable th2) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(th2, "cause");
        Ia.VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcst.nZaGFW(th2);
            return;
        }
        try {
            vVpVRyANB31q.execute(aAnYcst.new GU39Hcg(th2));
        } catch (Throwable th3) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = i2VlO;
            if (lNd998w.isWarnEnabled()) {
                lNd998w.warn(LwAUqfUpxBRxY.ook, th3);
                lNd998w.warn("The exceptionCaught() event that was failed to submit was:", th2);
            }
        }
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW close(IMpOqqn iMpOqqn) {
        if (oZuW0(iMpOqqn, false)) {
            return iMpOqqn;
        }
        AAnYcst aAnYcstZlPyDfl = zlPyDfl(4096);
        Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcstZlPyDfl.cNOKsX(iMpOqqn);
            return iMpOqqn;
        }
        xAepMXB(vVpVRyANB31q, new RunnableC1434AAnYcst(aAnYcstZlPyDfl, iMpOqqn), iMpOqqn, null, false);
        return iMpOqqn;
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW connect(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(socketAddress, "remoteAddress");
        if (oZuW0(iMpOqqn, false)) {
            return iMpOqqn;
        }
        AAnYcst aAnYcstZlPyDfl = zlPyDfl(RedirectTrail.MAX_SERIALIZED_LEN);
        Ia.VVpVRy vVpVRyANB31q = aAnYcstZlPyDfl.aNB31q();
        if (vVpVRyANB31q.jNLC3lHE()) {
            aAnYcstZlPyDfl.u4hrVG5i(socketAddress, socketAddress2, iMpOqqn);
            return iMpOqqn;
        }
        xAepMXB(vVpVRyANB31q, new Bv3FS(aAnYcstZlPyDfl, socketAddress, socketAddress2, iMpOqqn), iMpOqqn, null, false);
        return iMpOqqn;
    }

    @Override // p269io.netty.channel.XR9Xco
    public p269io.netty.channel.HicDZW write(Object obj, IMpOqqn iMpOqqn) {
        rxiMtKDl(obj, false, iMpOqqn);
        return iMpOqqn;
    }
}
