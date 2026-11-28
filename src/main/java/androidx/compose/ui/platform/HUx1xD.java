package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.OKFkKs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUx1xD {
    public final Outline aXYSYCVY;
    public boolean dUI84;
    public OKFkKs eLbhX59K;
    public boolean eszJ2B0a = true;
    public FjpcyPCD ivfTYNl;
    public FjpcyPCD oZ7qYn;
    public boolean osx7Pl0E;
    public long q1ORKN;
    public long qLLw0g;
    public fu36n3.Lx1jI rjljd6i;
    public boolean uTIfLNK0;
    public FjpcyPCD uYRSwDm;
    public FjpcyPCD yxejkub;
    public FjpcyPCD zDWsfFRp;
    public float zPJpxWz;

    public HUx1xD() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.aXYSYCVY = outline;
        this.qLLw0g = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        this.q1ORKN = fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
    }

    public final Outline aXYSYCVY() {
        rjljd6i();
        if (this.uTIfLNK0 && this.eszJ2B0a) {
            return this.aXYSYCVY;
        }
        return null;
    }

    public final boolean dUI84(fu36n3.Lx1jI lx1jI, long j10, long j11, float f10) {
        return lx1jI != null && fu36n3.Bv3FS.dUI84(lx1jI) && lx1jI.ivfTYNl() == fu36n3.W7Cnq5.uTIfLNK0(j10) && lx1jI.dUI84() == fu36n3.W7Cnq5.uYRSwDm(j10) && lx1jI.osx7Pl0E() == fu36n3.W7Cnq5.uTIfLNK0(j10) + fu36n3.VVpVRy.rjljd6i(j11) && lx1jI.eszJ2B0a() == fu36n3.W7Cnq5.uYRSwDm(j10) + fu36n3.VVpVRy.dUI84(j11) && fu36n3.MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == f10;
    }

    public final boolean eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final void eszJ2B0a(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ) {
        FjpcyPCD fjpcyPCDZDWsfFRp = zDWsfFRp();
        if (fjpcyPCDZDWsfFRp != null) {
            androidx.compose.ui.graphics.Wg91SLQ.rtsRj(wg91SLQ, fjpcyPCDZDWsfFRp, 0, 2, null);
            return;
        }
        float f10 = this.zPJpxWz;
        if (f10 <= 0.0f) {
            androidx.compose.ui.graphics.Wg91SLQ.n84TFkA9(wg91SLQ, fu36n3.W7Cnq5.uTIfLNK0(this.qLLw0g), fu36n3.W7Cnq5.uYRSwDm(this.qLLw0g), fu36n3.VVpVRy.rjljd6i(this.q1ORKN) + fu36n3.W7Cnq5.uTIfLNK0(this.qLLw0g), fu36n3.VVpVRy.dUI84(this.q1ORKN) + fu36n3.W7Cnq5.uYRSwDm(this.qLLw0g), 0, 16, null);
            return;
        }
        FjpcyPCD fjpcyPCDEszJ2B0a = this.oZ7qYn;
        fu36n3.Lx1jI lx1jI = this.rjljd6i;
        if (fjpcyPCDEszJ2B0a == null || !dUI84(lx1jI, this.qLLw0g, this.q1ORKN, f10)) {
            fu36n3.Lx1jI lx1jIZDWsfFRp = fu36n3.Bv3FS.zDWsfFRp(fu36n3.W7Cnq5.uTIfLNK0(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0059: INVOKE (r0v12 'lx1jIZDWsfFRp' fu36n3.Lx1jI) = 
                  (wrap float:0x002d: INVOKE 
                  (wrap long:0x002b: IGET (r0v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:44) androidx.compose.ui.platform.HUx1xD.qLLw0g long)
                 STATIC call: fu36n3.W7Cnq5.uTIfLNK0(long):float A[MD:(long):float (m), WRAPPED] (LINE:46))
                  (wrap float:0x0033: INVOKE 
                  (wrap long:0x0031: IGET (r0v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:50) androidx.compose.ui.platform.HUx1xD.qLLw0g long)
                 STATIC call: fu36n3.W7Cnq5.uYRSwDm(long):float A[MD:(long):float (m), WRAPPED] (LINE:52))
                  (wrap float:0x0043: ARITH (wrap float:0x0039: INVOKE 
                  (wrap long:0x0037: IGET (r0v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:56) androidx.compose.ui.platform.HUx1xD.qLLw0g long)
                 STATIC call: fu36n3.W7Cnq5.uTIfLNK0(long):float A[MD:(long):float (m), WRAPPED] (LINE:58)) + (wrap float:0x003f: INVOKE 
                  (wrap long:0x003d: IGET (r0v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:62) androidx.compose.ui.platform.HUx1xD.q1ORKN long)
                 STATIC call: fu36n3.VVpVRy.rjljd6i(long):float A[MD:(long):float (m), WRAPPED] (LINE:64)) A[WRAPPED] (LINE:68))
                  (wrap float:0x0051: ARITH (wrap float:0x0047: INVOKE 
                  (wrap long:0x0045: IGET (r0v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:70) androidx.compose.ui.platform.HUx1xD.qLLw0g long)
                 STATIC call: fu36n3.W7Cnq5.uYRSwDm(long):float A[MD:(long):float (m), WRAPPED] (LINE:72)) + (wrap float:0x004d: INVOKE 
                  (wrap long:0x004b: IGET (r0v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:76) androidx.compose.ui.platform.HUx1xD.q1ORKN long)
                 STATIC call: fu36n3.VVpVRy.dUI84(long):float A[MD:(long):float (m), WRAPPED] (LINE:78)) A[WRAPPED] (LINE:82))
                  (wrap long:0x0055: INVOKE 
                  (wrap float:0x0053: IGET (r0v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:84) androidx.compose.ui.platform.HUx1xD.zPJpxWz float)
                  (0.0f float)
                  (2 int)
                  (null java.lang.Object)
                 STATIC call: fu36n3.AAnYcst.aXYSYCVY(float, float, int, java.lang.Object):long A[MD:(float, float, int, java.lang.Object):long (m), WRAPPED] (LINE:86))
                 STATIC call: fu36n3.Bv3FS.zDWsfFRp(float, float, float, float, long):fu36n3.Lx1jI A[DECLARE_VAR, MD:(float, float, float, float, long):fu36n3.Lx1jI (m)] (LINE:90) in method: androidx.compose.ui.platform.HUx1xD.eszJ2B0a(androidx.compose.ui.graphics.Wg91SLQ):void, file: classes7.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                this = this;
                r0 = r20
                r7 = r21
                androidx.compose.ui.graphics.FjpcyPCD r1 = r0.zDWsfFRp()
                r8 = 0
                r9 = 2
                r10 = 0
                if (r1 == 0) goto L11
                androidx.compose.ui.graphics.Wg91SLQ.rtsRj(r7, r1, r8, r9, r10)
                return
            L11:
                float r6 = r0.zPJpxWz
                r11 = 0
                int r1 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r1 <= 0) goto L72
                androidx.compose.ui.graphics.FjpcyPCD r12 = r0.oZ7qYn
                fu36n3.Lx1jI r1 = r0.rjljd6i
                if (r12 == 0) goto L2a
                long r2 = r0.qLLw0g
                long r4 = r0.q1ORKN
                boolean r1 = r0.dUI84(r1, r2, r4, r6)
                r13 = r0
                if (r1 != 0) goto L6e
                goto L2b
            L2a:
                r13 = r0
            L2b:
                long r0 = r13.qLLw0g
                float r14 = fu36n3.W7Cnq5.uTIfLNK0(r0)
                long r0 = r13.qLLw0g
                float r15 = fu36n3.W7Cnq5.uYRSwDm(r0)
                long r0 = r13.qLLw0g
                float r0 = fu36n3.W7Cnq5.uTIfLNK0(r0)
                long r1 = r13.q1ORKN
                float r1 = fu36n3.VVpVRy.rjljd6i(r1)
                float r16 = r0 + r1
                long r0 = r13.qLLw0g
                float r0 = fu36n3.W7Cnq5.uYRSwDm(r0)
                long r1 = r13.q1ORKN
                float r1 = fu36n3.VVpVRy.dUI84(r1)
                float r17 = r0 + r1
                float r0 = r13.zPJpxWz
                long r18 = fu36n3.AAnYcst.aXYSYCVY(r0, r11, r9, r10)
                fu36n3.Lx1jI r0 = fu36n3.Bv3FS.zDWsfFRp(r14, r15, r16, r17, r18)
                if (r12 != 0) goto L64
                androidx.compose.ui.graphics.FjpcyPCD r12 = androidx.compose.ui.graphics.VX4rr.eszJ2B0a()
                goto L67
            L64:
                r12.reset()
            L67:
                androidx.compose.ui.graphics.FjpcyPCD.qLLw0g(r12, r0, r10, r9, r10)
                r13.rjljd6i = r0
                r13.oZ7qYn = r12
            L6e:
                androidx.compose.ui.graphics.Wg91SLQ.rtsRj(r7, r12, r8, r9, r10)
                return
            L72:
                r13 = r0
                long r0 = r13.qLLw0g
                float r1 = fu36n3.W7Cnq5.uTIfLNK0(r0)
                long r2 = r13.qLLw0g
                float r2 = fu36n3.W7Cnq5.uYRSwDm(r2)
                long r3 = r13.qLLw0g
                float r0 = fu36n3.W7Cnq5.uTIfLNK0(r3)
                long r3 = r13.q1ORKN
                float r3 = fu36n3.VVpVRy.rjljd6i(r3)
                float r3 = r3 + r0
                long r4 = r13.qLLw0g
                float r0 = fu36n3.W7Cnq5.uYRSwDm(r4)
                long r4 = r13.q1ORKN
                float r4 = fu36n3.VVpVRy.dUI84(r4)
                float r4 = r4 + r0
                r6 = 16
                r7 = 0
                r5 = 0
                r0 = r21
                androidx.compose.ui.graphics.Wg91SLQ.n84TFkA9(r0, r1, r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.HUx1xD.eszJ2B0a(androidx.compose.ui.graphics.Wg91SLQ):void");
        }

        public final boolean ivfTYNl() {
            return !this.dUI84;
        }

        public final boolean oZ7qYn(OKFkKs oKFkKs, float f10, boolean z10, float f11, long j10) {
            this.aXYSYCVY.setAlpha(f10);
            boolean zAreEqual = Intrinsics.areEqual(this.eLbhX59K, oKFkKs);
            boolean z11 = !zAreEqual;
            if (!zAreEqual) {
                this.eLbhX59K = oKFkKs;
                this.osx7Pl0E = true;
            }
            this.q1ORKN = j10;
            boolean z12 = oKFkKs != null && (z10 || f11 > 0.0f);
            if (this.uTIfLNK0 != z12) {
                this.uTIfLNK0 = z12;
                this.osx7Pl0E = true;
            }
            return z11;
        }

        public final boolean osx7Pl0E(long j10) {
            OKFkKs oKFkKs;
            if (this.uTIfLNK0 && (oKFkKs = this.eLbhX59K) != null) {
                return PxxW8Q1.aXYSYCVY(oKFkKs, fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), this.uYRSwDm, this.yxejkub);
            }
            return true;
        }

        public final void q1ORKN(fu36n3.Lx1jI lx1jI) {
            float fZDWsfFRp = fu36n3.MY3jR.zDWsfFRp(lx1jI.oZ7qYn());
            this.qLLw0g = fu36n3.GU39Hcg.eszJ2B0a(lx1jI.ivfTYNl(), lx1jI.dUI84());
            this.q1ORKN = fu36n3.SFMiYa.eszJ2B0a(lx1jI.zPJpxWz(), lx1jI.zDWsfFRp());
            if (fu36n3.Bv3FS.dUI84(lx1jI)) {
                this.aXYSYCVY.setRoundRect(Math.round(lx1jI.ivfTYNl()), Math.round(lx1jI.dUI84()), Math.round(lx1jI.osx7Pl0E()), Math.round(lx1jI.eszJ2B0a()), fZDWsfFRp);
                this.zPJpxWz = fZDWsfFRp;
                return;
            }
            FjpcyPCD fjpcyPCDEszJ2B0a = this.zDWsfFRp;
            if (fjpcyPCDEszJ2B0a == null) {
                fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
                this.zDWsfFRp = fjpcyPCDEszJ2B0a;
            }
            fjpcyPCDEszJ2B0a.reset();
            FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, lx1jI, null, 2, null);
            zPJpxWz(fjpcyPCDEszJ2B0a);
        }

        public final void qLLw0g(fu36n3.HicDZW hicDZW) {
            this.qLLw0g = fu36n3.GU39Hcg.eszJ2B0a(hicDZW.rjljd6i(), hicDZW.q1ORKN());
            this.q1ORKN = fu36n3.SFMiYa.eszJ2B0a(hicDZW.uYRSwDm(), hicDZW.oZ7qYn());
            this.aXYSYCVY.setRect(Math.round(hicDZW.rjljd6i()), Math.round(hicDZW.q1ORKN()), Math.round(hicDZW.zPJpxWz()), Math.round(hicDZW.ivfTYNl()));
        }

        public final void rjljd6i() {
            if (this.osx7Pl0E) {
                this.qLLw0g = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
                this.zPJpxWz = 0.0f;
                this.ivfTYNl = null;
                this.osx7Pl0E = false;
                this.dUI84 = false;
                OKFkKs oKFkKs = this.eLbhX59K;
                if (oKFkKs == null || !this.uTIfLNK0 || fu36n3.VVpVRy.rjljd6i(this.q1ORKN) <= 0.0f || fu36n3.VVpVRy.dUI84(this.q1ORKN) <= 0.0f) {
                    this.aXYSYCVY.setEmpty();
                    return;
                }
                this.eszJ2B0a = true;
                if (oKFkKs instanceof OKFkKs.AAnYcst) {
                    qLLw0g(((OKFkKs.AAnYcst) oKFkKs).aXYSYCVY());
                } else if (oKFkKs instanceof OKFkKs.RFQ3AA8) {
                    q1ORKN(((OKFkKs.RFQ3AA8) oKFkKs).aXYSYCVY());
                } else if (oKFkKs instanceof OKFkKs.MY3jR) {
                    zPJpxWz(((OKFkKs.MY3jR) oKFkKs).aXYSYCVY());
                }
            }
        }

        public final FjpcyPCD zDWsfFRp() {
            rjljd6i();
            return this.ivfTYNl;
        }

        public final void zPJpxWz(FjpcyPCD fjpcyPCD) {
            if (Build.VERSION.SDK_INT > 28 || fjpcyPCD.mTWLV()) {
                Outline outline = this.aXYSYCVY;
                if (!(fjpcyPCD instanceof androidx.compose.ui.graphics.Kuh1mAB7)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outline.setConvexPath(((androidx.compose.ui.graphics.Kuh1mAB7) fjpcyPCD).bsO5Vo());
                this.dUI84 = !this.aXYSYCVY.canClip();
            } else {
                this.eszJ2B0a = false;
                this.aXYSYCVY.setEmpty();
                this.dUI84 = true;
            }
            this.ivfTYNl = fjpcyPCD;
        }
    }
