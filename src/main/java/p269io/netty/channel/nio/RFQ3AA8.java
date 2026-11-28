package p269io.netty.channel.nio;

import Ia.ZKBAd;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.LongCompanionObject;
import p269io.netty.channel.CWlPQz9u;
import p269io.netty.channel.DrXCNOo9;
import p269io.netty.channel.VX4rr;
import p269io.netty.channel.W7Cnq5;
import p269io.netty.util.VI3TfJlk;
import p269io.netty.util.internal.Jg4Z0Io9;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends DrXCNOo9 {
    public static final int qIFPdAS;
    public Selector gWHlGdCk;
    public p269io.netty.channel.nio.XbU7b iAc5tE;
    public int iKLSkMU1;
    public final SelectorProvider jjhZYMmG;
    public final VX4rr kTQyJgB;
    public Selector mmRtg;
    public boolean pl7gz;
    public volatile int qfNLGfG;
    public final VI3TfJlk rNBr2J6;
    public final AtomicLong xDFeab8G;
    public static final p269io.netty.util.internal.logging.LNd998w dUMDR3 = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(RFQ3AA8.class);
    public static final boolean utI2b6 = LksRT6.zDWsfFRp("io.netty.noKeySetOptimization", false);

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void run() {
            System.setProperty("sun.nio.ch.bugLevel", "");
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements PrivilegedAction {
        public final /* synthetic */ Selector aXYSYCVY;
        public final /* synthetic */ p269io.netty.channel.nio.XbU7b eLbhX59K;
        public final /* synthetic */ Class eszJ2B0a;

        public LNd998w(Class cls, Selector selector, p269io.netty.channel.nio.XbU7b xbU7b) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = selector;
            this.eLbhX59K = xbU7b;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                Field declaredField = this.eszJ2B0a.getDeclaredField("selectedKeys");
                Field declaredField2 = this.eszJ2B0a.getDeclaredField("publicSelectedKeys");
                if (U080F.gbFHS2() >= 9 && U080F.sVizei()) {
                    long jCNOKsX = U080F.cNOKsX(declaredField);
                    long jCNOKsX2 = U080F.cNOKsX(declaredField2);
                    if (jCNOKsX != -1 && jCNOKsX2 != -1) {
                        U080F.rE2D9ww(this.aXYSYCVY, jCNOKsX, this.eLbhX59K);
                        U080F.rE2D9ww(this.aXYSYCVY, jCNOKsX2, this.eLbhX59K);
                        return null;
                    }
                }
                Throwable thAXYSYCVY = Jg4Z0Io9.aXYSYCVY(declaredField, true);
                if (thAXYSYCVY != null) {
                    return thAXYSYCVY;
                }
                Throwable thAXYSYCVY2 = Jg4Z0Io9.aXYSYCVY(declaredField2, true);
                if (thAXYSYCVY2 != null) {
                    return thAXYSYCVY2;
                }
                declaredField.set(this.aXYSYCVY, this.eLbhX59K);
                declaredField2.set(this.aXYSYCVY, this.eLbhX59K);
                return null;
            } catch (IllegalAccessException e10) {
                e = e10;
                return e;
            } catch (NoSuchFieldException e11) {
                e = e11;
                return e;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements VI3TfJlk {
        public MY3jR() {
        }

        @Override // p269io.netty.util.VI3TfJlk
        public int get() {
            return RFQ3AA8.this.jeZdGEk();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Runnable {
        public N1vNRFSd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.dalcauvV();
        }
    }

    /* JADX INFO: renamed from: io.netty.channel.nio.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1443RFQ3AA8 implements PrivilegedAction {
        public C1443RFQ3AA8() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName("sun.nio.ch.SelectorImpl", false, U080F.ydGaB1bU());
            } catch (Throwable th2) {
                return th2;
            }
        }
    }

    static {
        if (U080F.gbFHS2() < 7 && LksRT6.aXYSYCVY("sun.nio.ch.bugLevel") == null) {
            try {
                AccessController.doPrivileged(new AAnYcst());
            } catch (SecurityException e10) {
                dUMDR3.debug("Unable to get/set System Property: sun.nio.ch.bugLevel", (Throwable) e10);
            }
        }
        int iIvfTYNl = LksRT6.ivfTYNl("io.netty.selectorAutoRebuildThreshold", ConstantsKt.MINIMUM_BLOCK_SIZE);
        int i10 = iIvfTYNl >= 3 ? iIvfTYNl : 0;
        qIFPdAS = i10;
        p269io.netty.util.internal.logging.LNd998w lNd998w = dUMDR3;
        if (lNd998w.isDebugEnabled()) {
            lNd998w.debug("-Dio.netty.noKeySetOptimization: {}", Boolean.valueOf(utI2b6));
            lNd998w.debug("-Dio.netty.selectorAutoRebuildThreshold: {}", Integer.valueOf(i10));
        }
    }

    public RFQ3AA8(p269io.netty.channel.nio.LNd998w lNd998w, Executor executor, SelectorProvider selectorProvider, VX4rr vX4rr, ZKBAd zKBAd, CWlPQz9u cWlPQz9u, CWlPQz9u cWlPQz9u2) {
        super(lNd998w, executor, false, jHZuq(cWlPQz9u), jHZuq(cWlPQz9u2), zKBAd);
        this.rNBr2J6 = new MY3jR();
        this.xDFeab8G = new AtomicLong(-1L);
        this.qfNLGfG = 50;
        this.jjhZYMmG = (SelectorProvider) VVpVRy.eLbhX59K(selectorProvider, "selectorProvider");
        this.kTQyJgB = (VX4rr) VVpVRy.eLbhX59K(vX4rr, "selectStrategy");
        XbU7b xbU7bUahdTd = uahdTd();
        this.gWHlGdCk = xbU7bUahdTd.aXYSYCVY;
        this.mmRtg = xbU7bUahdTd.eszJ2B0a;
    }

    public static Queue aVvcBYIN(int i10) {
        return i10 == Integer.MAX_VALUE ? U080F.rCZ0V() : U080F.pGHyP(i10);
    }

    public static void iu8f9oI(SelectionKey selectionKey, p269io.netty.channel.nio.N1vNRFSd n1vNRFSd) {
        try {
            try {
                n1vNRFSd.eszJ2B0a(selectionKey.channel(), selectionKey);
                if (!selectionKey.isValid()) {
                    vOPeUOp(n1vNRFSd, selectionKey, null);
                }
            } catch (Exception e10) {
                selectionKey.cancel();
                vOPeUOp(n1vNRFSd, selectionKey, e10);
            }
        } catch (Throwable th2) {
            selectionKey.cancel();
            vOPeUOp(n1vNRFSd, selectionKey, null);
            throw th2;
        }
    }

    public static Queue jHZuq(CWlPQz9u cWlPQz9u) {
        return cWlPQz9u == null ? aVvcBYIN(DrXCNOo9.tsE7SX) : cWlPQz9u.eszJ2B0a(DrXCNOo9.tsE7SX);
    }

    public static void vOPeUOp(p269io.netty.channel.nio.N1vNRFSd n1vNRFSd, SelectionKey selectionKey, Throwable th2) {
        try {
            n1vNRFSd.aXYSYCVY(selectionKey.channel(), th2);
        } catch (Exception e10) {
            dUMDR3.warn("Unexpected exception while running NioTask.channelUnregistered()", (Throwable) e10);
        }
    }

    public static void ziEMq(Throwable th2) {
        dUMDR3.warn("Unexpected exception in the selector loop.", th2);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
    }

    public void ahGz5t(SelectionKey selectionKey) {
        selectionKey.cancel();
        int i10 = this.iKLSkMU1 + 1;
        this.iKLSkMU1 = i10;
        if (i10 >= 256) {
            this.iKLSkMU1 = 0;
            this.pl7gz = true;
        }
    }

    public final void bJqVw() {
        int i10 = 0;
        while (true) {
            p269io.netty.channel.nio.XbU7b xbU7b = this.iAc5tE;
            if (i10 >= xbU7b.vo5p9AUA) {
                return;
            }
            SelectionKey[] selectionKeyArr = xbU7b.njNibPNp;
            SelectionKey selectionKey = selectionKeyArr[i10];
            selectionKeyArr[i10] = null;
            Object objAttachment = selectionKey.attachment();
            if (objAttachment instanceof p269io.netty.channel.nio.MY3jR) {
                mHsPVeZ1(selectionKey, (p269io.netty.channel.nio.MY3jR) objAttachment);
            } else {
                android.support.v4.media.MY3jR.eszJ2B0a(objAttachment);
                iu8f9oI(selectionKey, null);
            }
            if (this.pl7gz) {
                this.iAc5tE.ivfTYNl(i10 + 1);
                eexffCIX();
                i10 = -1;
            }
            i10++;
        }
    }

    public final boolean bx8pGa(int i10, boolean z10, int i11) {
        if (!z10 && i11 <= 0) {
            return false;
        }
        if (i10 > 3) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = dUMDR3;
            if (lNd998w.isDebugEnabled()) {
                lNd998w.debug("Selector.select() returned prematurely {} times in a row for Selector {}.", Integer.valueOf(i10 - 1), this.gWHlGdCk);
            }
        }
        return true;
    }

    @Override // Ia.RNKsLmd
    public void bxY7oY(boolean z10) {
        if (z10 || this.xDFeab8G.getAndSet(-1L) == -1) {
            return;
        }
        this.gWHlGdCk.wakeup();
    }

    public final boolean dPwO8aR(int i10) {
        if (Thread.interrupted()) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = dUMDR3;
            if (lNd998w.isDebugEnabled()) {
                lNd998w.debug("Selector.select() returned prematurely because Thread.currentThread().interrupt() was called. Use NioEventLoop.shutdownGracefully() to shutdown the NioEventLoop.");
            }
            return true;
        }
        int i11 = qIFPdAS;
        if (i11 <= 0 || i10 < i11) {
            return false;
        }
        dUMDR3.warn("Selector.select() returned prematurely {} times in a row; rebuilding Selector {}.", Integer.valueOf(i10), this.gWHlGdCk);
        vX83xAS8();
        return true;
    }

    public final void dalcauvV() {
        Selector selector = this.gWHlGdCk;
        if (selector == null) {
            return;
        }
        try {
            XbU7b xbU7bUahdTd = uahdTd();
            int i10 = 0;
            for (SelectionKey selectionKey : selector.keys()) {
                Object objAttachment = selectionKey.attachment();
                try {
                    if (selectionKey.isValid() && selectionKey.channel().keyFor(xbU7bUahdTd.eszJ2B0a) == null) {
                        int iInterestOps = selectionKey.interestOps();
                        selectionKey.cancel();
                        SelectionKey selectionKeyRegister = selectionKey.channel().register(xbU7bUahdTd.eszJ2B0a, iInterestOps, objAttachment);
                        if (objAttachment instanceof p269io.netty.channel.nio.MY3jR) {
                            ((p269io.netty.channel.nio.MY3jR) objAttachment).selectionKey = selectionKeyRegister;
                        }
                        i10++;
                    }
                } catch (Exception e10) {
                    dUMDR3.warn("Failed to re-register a Channel to the new Selector.", (Throwable) e10);
                    if (objAttachment instanceof p269io.netty.channel.nio.MY3jR) {
                        p269io.netty.channel.nio.MY3jR mY3jR = (p269io.netty.channel.nio.MY3jR) objAttachment;
                        mY3jR.unsafe().close(mY3jR.unsafe().voidPromise());
                    } else {
                        android.support.v4.media.MY3jR.eszJ2B0a(objAttachment);
                        vOPeUOp(null, selectionKey, e10);
                    }
                }
            }
            this.gWHlGdCk = xbU7bUahdTd.aXYSYCVY;
            this.mmRtg = xbU7bUahdTd.eszJ2B0a;
            try {
                selector.close();
            } catch (Throwable th2) {
                if (dUMDR3.isWarnEnabled()) {
                    dUMDR3.warn("Failed to close the old Selector.", th2);
                }
            }
            p269io.netty.util.internal.logging.LNd998w lNd998w = dUMDR3;
            if (lNd998w.isInfoEnabled()) {
                lNd998w.info("Migrated " + i10 + " channel(s) to the new Selector.");
            }
        } catch (Exception e11) {
            dUMDR3.warn("Failed to create a new Selector.", (Throwable) e11);
        }
    }

    public final void eexffCIX() {
        this.pl7gz = false;
        try {
            this.gWHlGdCk.selectNow();
        } catch (Throwable th2) {
            dUMDR3.warn("Failed to update SelectionKeys.", th2);
        }
    }

    public Selector f65E22u() {
        return this.mmRtg;
    }

    public final void gQqCm(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator<SelectionKey> it2 = set.iterator();
        while (true) {
            SelectionKey next = it2.next();
            Object objAttachment = next.attachment();
            it2.remove();
            if (objAttachment instanceof p269io.netty.channel.nio.MY3jR) {
                mHsPVeZ1(next, (p269io.netty.channel.nio.MY3jR) objAttachment);
            } else {
                android.support.v4.media.MY3jR.eszJ2B0a(objAttachment);
                iu8f9oI(next, null);
            }
            if (!it2.hasNext()) {
                return;
            }
            if (this.pl7gz) {
                eexffCIX();
                Set<SelectionKey> setSelectedKeys = this.gWHlGdCk.selectedKeys();
                if (setSelectedKeys.isEmpty()) {
                    return;
                } else {
                    it2 = setSelectedKeys.iterator();
                }
            }
        }
    }

    public final void gSaZIdj() {
        if (this.iAc5tE != null) {
            bJqVw();
        } else {
            gQqCm(this.gWHlGdCk.selectedKeys());
        }
    }

    public final int jU0WYe(long j10) {
        if (j10 == LongCompanionObject.MAX_VALUE) {
            return this.gWHlGdCk.select();
        }
        long jCn2fu = Ia.LNd998w.cn2fu(j10 + 995000) / 1000000;
        return jCn2fu <= 0 ? this.gWHlGdCk.selectNow() : this.gWHlGdCk.select(jCn2fu);
    }

    public int jeZdGEk() {
        return this.gWHlGdCk.selectNow();
    }

    public final void mHsPVeZ1(SelectionKey selectionKey, p269io.netty.channel.nio.MY3jR mY3jR) {
        io.netty.channel.nio.MY3jR.LNd998w lNd998wUnsafe = mY3jR.unsafe();
        if (!selectionKey.isValid()) {
            try {
                if (mY3jR.eventLoop() == this) {
                    lNd998wUnsafe.close(lNd998wUnsafe.voidPromise());
                    return;
                }
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        try {
            int i10 = selectionKey.readyOps();
            if ((i10 & 8) != 0) {
                selectionKey.interestOps(selectionKey.interestOps() & (-9));
                lNd998wUnsafe.zDWsfFRp();
            }
            if ((i10 & 4) != 0) {
                lNd998wUnsafe.ivfTYNl();
            }
            if ((i10 & 17) != 0 || i10 == 0) {
                lNd998wUnsafe.read();
            }
        } catch (CancelledKeyException unused2) {
            lNd998wUnsafe.close(lNd998wUnsafe.voidPromise());
        }
    }

    @Override // Ia.LNd998w
    public boolean q1ORKN(long j10) {
        return j10 < this.xDFeab8G.get();
    }

    public final void sisiEl() {
        eexffCIX();
        Set<SelectionKey> setKeys = this.gWHlGdCk.keys();
        ArrayList<p269io.netty.channel.nio.MY3jR> arrayList = new ArrayList(setKeys.size());
        for (SelectionKey selectionKey : setKeys) {
            Object objAttachment = selectionKey.attachment();
            if (objAttachment instanceof p269io.netty.channel.nio.MY3jR) {
                arrayList.add((p269io.netty.channel.nio.MY3jR) objAttachment);
            } else {
                selectionKey.cancel();
                android.support.v4.media.MY3jR.eszJ2B0a(objAttachment);
                vOPeUOp(null, selectionKey, null);
            }
        }
        for (p269io.netty.channel.nio.MY3jR mY3jR : arrayList) {
            mY3jR.unsafe().close(mY3jR.unsafe().voidPromise());
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x011e A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #13 {all -> 0x0113, blocks: (B:93:0x00fe, B:103:0x0115, B:104:0x0116, B:106:0x011e, B:4:0x0002, B:35:0x005b, B:50:0x0079, B:59:0x00ad, B:62:0x00b5, B:42:0x006c, B:43:0x006f, B:52:0x0080, B:54:0x0087, B:56:0x0098, B:57:0x00a6, B:58:0x00a7, B:23:0x0032, B:26:0x0041, B:33:0x0054, B:74:0x00d1, B:75:0x00d6, B:76:0x00d7, B:77:0x00da), top: B:141:0x00fe, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0001 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0001 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0080 A[Catch: all -> 0x0070, Error -> 0x0073, CancelledKeyException -> 0x0076, TRY_LEAVE, TryCatch #18 {Error -> 0x0073, blocks: (B:4:0x0002, B:35:0x005b, B:50:0x0079, B:59:0x00ad, B:62:0x00b5, B:42:0x006c, B:43:0x006f, B:52:0x0080, B:54:0x0087, B:56:0x0098, B:57:0x00a6, B:58:0x00a7, B:23:0x0032, B:26:0x0041, B:33:0x0054, B:74:0x00d1, B:75:0x00d6, B:76:0x00d7, B:77:0x00da), top: B:135:0x0002, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7 A[Catch: all -> 0x0070, Error -> 0x0073, CancelledKeyException -> 0x0076, TryCatch #18 {Error -> 0x0073, blocks: (B:4:0x0002, B:35:0x005b, B:50:0x0079, B:59:0x00ad, B:62:0x00b5, B:42:0x006c, B:43:0x006f, B:52:0x0080, B:54:0x0087, B:56:0x0098, B:57:0x00a6, B:58:0x00a7, B:23:0x0032, B:26:0x0041, B:33:0x0054, B:74:0x00d1, B:75:0x00d6, B:76:0x00d7, B:77:0x00da), top: B:135:0x0002, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x011e, please report this as an issue */
    @Override // Ia.RNKsLmd
    public void smw6jwGK() {
        p269io.netty.util.internal.logging.LNd998w lNd998w;
        int i10;
        boolean zEwis9;
        long jNanoTime;
        long jTV9jQB5;
        while (true) {
            int i11 = 0;
            while (true) {
                try {
                    try {
                        try {
                            int iEszJ2B0a = this.kTQyJgB.eszJ2B0a(this.rNBr2J6, hLnhOuCL());
                            try {
                                try {
                                    try {
                                        if (iEszJ2B0a != -3) {
                                            if (iEszJ2B0a != -2) {
                                                if (iEszJ2B0a != -1) {
                                                }
                                                i11++;
                                                this.iKLSkMU1 = 0;
                                                this.pl7gz = false;
                                                i10 = this.qfNLGfG;
                                                if (i10 == 100) {
                                                    if (iEszJ2B0a > 0) {
                                                        try {
                                                            gSaZIdj();
                                                        } catch (Throwable th2) {
                                                            mVdmkF();
                                                            throw th2;
                                                        }
                                                    }
                                                    zEwis9 = mVdmkF();
                                                } else if (iEszJ2B0a > 0) {
                                                    jNanoTime = System.nanoTime();
                                                    try {
                                                        gSaZIdj();
                                                        zEwis9 = ewis9(((System.nanoTime() - jNanoTime) * ((long) (100 - i10))) / ((long) i10));
                                                    } catch (Throwable th3) {
                                                        ewis9(((System.nanoTime() - jNanoTime) * ((long) (100 - i10))) / ((long) i10));
                                                        throw th3;
                                                    }
                                                } else {
                                                    zEwis9 = ewis9(0L);
                                                }
                                                if (bx8pGa(i11, zEwis9, iEszJ2B0a) || dPwO8aR(i11)) {
                                                    i11 = 0;
                                                }
                                                if (jwHWK()) {
                                                    sisiEl();
                                                    if (ouycaSm()) {
                                                        return;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else {
                                                try {
                                                    if (jwHWK()) {
                                                        sisiEl();
                                                        if (ouycaSm()) {
                                                            return;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                } catch (Error e10) {
                                                    throw e10;
                                                }
                                            }
                                        }
                                        if (jwHWK()) {
                                            sisiEl();
                                            if (ouycaSm()) {
                                                return;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } catch (Throwable th4) {
                                        ziEMq(th4);
                                    }
                                } catch (Error e11) {
                                    throw e11;
                                }
                                if (!hLnhOuCL()) {
                                    iEszJ2B0a = jU0WYe(jTV9jQB5);
                                }
                                this.xDFeab8G.lazySet(-1L);
                                i11++;
                                this.iKLSkMU1 = 0;
                                this.pl7gz = false;
                                i10 = this.qfNLGfG;
                                if (i10 == 100) {
                                    if (iEszJ2B0a > 0) {
                                        gSaZIdj();
                                    }
                                    zEwis9 = mVdmkF();
                                } else if (iEszJ2B0a > 0) {
                                    jNanoTime = System.nanoTime();
                                    gSaZIdj();
                                    zEwis9 = ewis9(((System.nanoTime() - jNanoTime) * ((long) (100 - i10))) / ((long) i10));
                                } else {
                                    zEwis9 = ewis9(0L);
                                }
                                if (bx8pGa(i11, zEwis9, iEszJ2B0a)) {
                                    i11 = 0;
                                } else {
                                    i11 = 0;
                                }
                            } catch (Throwable th5) {
                                this.xDFeab8G.lazySet(-1L);
                                throw th5;
                            }
                            jTV9jQB5 = tV9jQB5();
                            if (jTV9jQB5 == -1) {
                                jTV9jQB5 = LongCompanionObject.MAX_VALUE;
                            }
                            this.xDFeab8G.set(jTV9jQB5);
                        } catch (CancelledKeyException e12) {
                            e = e12;
                            lNd998w = dUMDR3;
                            if (lNd998w.isDebugEnabled()) {
                                lNd998w.debug(CancelledKeyException.class.getSimpleName() + " raised by a Selector {} - JDK bug?", this.gWHlGdCk, e);
                            }
                            try {
                                if (jwHWK()) {
                                    sisiEl();
                                    if (ouycaSm()) {
                                        return;
                                    }
                                } else {
                                    continue;
                                }
                            } catch (Error e13) {
                                throw e13;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            try {
                                ziEMq(th);
                                try {
                                    if (jwHWK()) {
                                        sisiEl();
                                        if (ouycaSm()) {
                                            return;
                                        }
                                    } else {
                                        continue;
                                    }
                                } catch (Error e14) {
                                    throw e14;
                                }
                            } catch (Throwable th7) {
                                try {
                                    if (jwHWK()) {
                                        sisiEl();
                                        if (ouycaSm()) {
                                            return;
                                        }
                                    }
                                } catch (Error e15) {
                                    throw e15;
                                } catch (Throwable th8) {
                                    ziEMq(th8);
                                }
                                throw th7;
                            }
                        }
                    } catch (Error e16) {
                        throw e16;
                    }
                } catch (IOException e17) {
                    dalcauvV();
                    try {
                        ziEMq(e17);
                        if (jwHWK()) {
                            sisiEl();
                            if (ouycaSm()) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    } catch (CancelledKeyException e18) {
                        e = e18;
                        i11 = 0;
                        lNd998w = dUMDR3;
                        if (lNd998w.isDebugEnabled()) {
                            lNd998w.debug(CancelledKeyException.class.getSimpleName() + " raised by a Selector {} - JDK bug?", this.gWHlGdCk, e);
                        }
                        if (jwHWK()) {
                            sisiEl();
                            if (ouycaSm()) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        i11 = 0;
                        ziEMq(th);
                        if (jwHWK()) {
                            sisiEl();
                            if (ouycaSm()) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            try {
                if (jwHWK()) {
                    sisiEl();
                    if (ouycaSm()) {
                        return;
                    }
                } else {
                    continue;
                }
            } catch (Error e19) {
                throw e19;
            } catch (Throwable th10) {
                ziEMq(th10);
            }
        }
    }

    public final XbU7b uahdTd() {
        try {
            AbstractSelector abstractSelectorOpenSelector = this.jjhZYMmG.openSelector();
            if (utI2b6) {
                return new XbU7b(abstractSelectorOpenSelector);
            }
            Object objDoPrivileged = AccessController.doPrivileged(new C1443RFQ3AA8());
            if (objDoPrivileged instanceof Class) {
                Class cls = (Class) objDoPrivileged;
                if (cls.isAssignableFrom(abstractSelectorOpenSelector.getClass())) {
                    p269io.netty.channel.nio.XbU7b xbU7b = new p269io.netty.channel.nio.XbU7b();
                    Object objDoPrivileged2 = AccessController.doPrivileged(new LNd998w(cls, abstractSelectorOpenSelector, xbU7b));
                    if (!(objDoPrivileged2 instanceof Exception)) {
                        this.iAc5tE = xbU7b;
                        dUMDR3.trace("instrumented a special java.util.Set into: {}", abstractSelectorOpenSelector);
                        return new XbU7b(abstractSelectorOpenSelector, new W7Cnq5(abstractSelectorOpenSelector, xbU7b));
                    }
                    this.iAc5tE = null;
                    dUMDR3.trace("failed to instrument a special java.util.Set into: {}", abstractSelectorOpenSelector, (Exception) objDoPrivileged2);
                    return new XbU7b(abstractSelectorOpenSelector);
                }
            }
            if (objDoPrivileged instanceof Throwable) {
                dUMDR3.trace("failed to instrument a special java.util.Set into: {}", abstractSelectorOpenSelector, (Throwable) objDoPrivileged);
            }
            return new XbU7b(abstractSelectorOpenSelector);
        } catch (IOException e10) {
            throw new W7Cnq5("failed to open a new selector", e10);
        }
    }

    public void vX83xAS8() {
        if (jNLC3lHE()) {
            dalcauvV();
        } else {
            execute(new N1vNRFSd());
        }
    }

    @Override // Ia.LNd998w
    public boolean yxejkub(long j10) {
        return j10 < this.xDFeab8G.get();
    }

    @Override // Ia.RNKsLmd
    public void zqwV0() {
        try {
            this.gWHlGdCk.close();
        } catch (IOException e10) {
            dUMDR3.warn("Failed to close a selector.", (Throwable) e10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public final Selector aXYSYCVY;
        public final Selector eszJ2B0a;

        public XbU7b(Selector selector) {
            this.eszJ2B0a = selector;
            this.aXYSYCVY = selector;
        }

        public XbU7b(Selector selector, Selector selector2) {
            this.eszJ2B0a = selector;
            this.aXYSYCVY = selector2;
        }
    }
}
