package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.PEHS84h;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QLaNltKD {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.layout.Jg4Z0Io9 $innerTextFieldCoordinates;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
                super(1);
                this.$innerTextFieldCoordinates = jg4Z0Io9;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m114invoke58bKbWc(((EcP69) obj).jAM6dcNA());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
            public final void m114invoke58bKbWc(float[] fArr) {
                if (this.$innerTextFieldCoordinates.oyaOvpOs()) {
                    androidx.compose.ui.layout.XR9Xco.zDWsfFRp(this.$innerTextFieldCoordinates).baBvqf(this.$innerTextFieldCoordinates, fArr);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.QLaNltKD$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0399MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.text.input.Lx1jI $editProcessor;
            final /* synthetic */ Function1<androidx.compose.ui.text.input.CWlPQz9u, Unit> $onValueChange;
            final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.text.input.VX4rr> $session;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0399MY3jR(androidx.compose.ui.text.input.Lx1jI lx1jI, Function1<? super androidx.compose.ui.text.input.CWlPQz9u, Unit> function1, Ref.ObjectRef<androidx.compose.ui.text.input.VX4rr> objectRef) {
                super(1);
                this.$editProcessor = lx1jI;
                this.$onValueChange = function1;
                this.$session = objectRef;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends androidx.compose.ui.text.input.HicDZW>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends androidx.compose.ui.text.input.HicDZW> list) {
                QLaNltKD.eszJ2B0a.dUI84(list, this.$editProcessor, this.$onValueChange, this.$session.element);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, long j10, long j11, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, PEHS84h pEHS84h, long j12) throws Throwable {
            if (!androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(j10)) {
                pEHS84h.rtsRj(j12);
                eLbhX59K(wg91SLQ, j10, afGFIA, qLaNltKD, pEHS84h);
            } else if (!androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(j11)) {
                ANa7XE aNa7XERjljd6i = ANa7XE.rjljd6i(qLaNltKD.q1ORKN().rjljd6i().zPJpxWz());
                if (aNa7XERjljd6i.sMxPLer() == 16) {
                    aNa7XERjljd6i = null;
                }
                long jSMxPLer = aNa7XERjljd6i != null ? aNa7XERjljd6i.sMxPLer() : ANa7XE.aXYSYCVY.eszJ2B0a();
                pEHS84h.rtsRj(ANa7XE.uTIfLNK0(jSMxPLer, ANa7XE.mTWLV(jSMxPLer) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                eLbhX59K(wg91SLQ, j11, afGFIA, qLaNltKD, pEHS84h);
            } else if (!androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(cWlPQz9u.dUI84())) {
                pEHS84h.rtsRj(j12);
                eLbhX59K(wg91SLQ, cWlPQz9u.dUI84(), afGFIA, qLaNltKD, pEHS84h);
            }
            androidx.compose.ui.text.FsJiNjAN.eszJ2B0a.eszJ2B0a(wg91SLQ, qLaNltKD);
        }

        public final void dUI84(List list, androidx.compose.ui.text.input.Lx1jI lx1jI, Function1 function1, androidx.compose.ui.text.input.VX4rr vX4rr) {
            androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uAXYSYCVY = lx1jI.aXYSYCVY(list);
            if (vX4rr != null) {
                vX4rr.zDWsfFRp(null, cWlPQz9uAXYSYCVY);
            }
            function1.invoke(cWlPQz9uAXYSYCVY);
        }

        public final void eLbhX59K(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, long j10, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.QLaNltKD qLaNltKD, PEHS84h pEHS84h) {
            int iAXYSYCVY = afGFIA.aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j10));
            int iAXYSYCVY2 = afGFIA.aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.qLLw0g(j10));
            if (iAXYSYCVY != iAXYSYCVY2) {
                wg91SLQ.mK94T(qLaNltKD.mK94T(iAXYSYCVY, iAXYSYCVY2), pEHS84h);
            }
        }

        public final androidx.compose.ui.text.input.ZnYtB8l eszJ2B0a(long j10, androidx.compose.ui.text.input.ZnYtB8l znYtB8l) {
            int iAXYSYCVY = znYtB8l.eszJ2B0a().aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10));
            int iAXYSYCVY2 = znYtB8l.eszJ2B0a().aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10));
            int iMin = Math.min(iAXYSYCVY, iAXYSYCVY2);
            int iMax = Math.max(iAXYSYCVY, iAXYSYCVY2);
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(znYtB8l.aXYSYCVY());
            mY3jR.zDWsfFRp(new androidx.compose.ui.text.EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 61439, (DefaultConstructorMarker) null), iMin, iMax);
            return new androidx.compose.ui.text.input.ZnYtB8l(mY3jR.rJCQt16(), znYtB8l.eszJ2B0a());
        }

        public final void ivfTYNl(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, UjGBKKw ujGBKKw, androidx.compose.ui.text.QLaNltKD qLaNltKD, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, androidx.compose.ui.text.input.VX4rr vX4rr, boolean z10, androidx.compose.ui.text.input.AfGFIA afGFIA) {
            fu36n3.HicDZW hicDZWZDWsfFRp;
            if (z10) {
                int iAXYSYCVY = afGFIA.aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.dUI84()));
                if (iAXYSYCVY < qLaNltKD.q1ORKN().zPJpxWz().length()) {
                    hicDZWZDWsfFRp = qLaNltKD.zDWsfFRp(iAXYSYCVY);
                } else {
                    hicDZWZDWsfFRp = iAXYSYCVY != 0 ? qLaNltKD.zDWsfFRp(iAXYSYCVY - 1) : new fu36n3.HicDZW(0.0f, 0.0f, 1.0f, fxz8mb.NUIvmoc.osx7Pl0E(YcaGN.aXYSYCVY(ujGBKKw.zPJpxWz(), ujGBKKw.eszJ2B0a(), ujGBKKw.aXYSYCVY(), null, 0, 24, null)));
                }
                long jSVizei = jg4Z0Io9.sVizei(fu36n3.GU39Hcg.eszJ2B0a(hicDZWZDWsfFRp.rjljd6i(), hicDZWZDWsfFRp.q1ORKN()));
                vX4rr.eLbhX59K(fu36n3.JQAVH.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(jSVizei), fu36n3.W7Cnq5.uYRSwDm(jSVizei)), fu36n3.SFMiYa.eszJ2B0a(hicDZWZDWsfFRp.uYRSwDm(), hicDZWZDWsfFRp.oZ7qYn())));
            }
        }

        public final androidx.compose.ui.text.input.VX4rr oZ7qYn(androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.Lx1jI lx1jI, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2) {
            return rjljd6i(fsJiNjAN, cWlPQz9u, lx1jI, o5z56vt6, function1, function2);
        }

        public final void osx7Pl0E(androidx.compose.ui.text.input.VX4rr vX4rr, androidx.compose.ui.text.input.Lx1jI lx1jI, Function1 function1) {
            function1.invoke(androidx.compose.ui.text.input.CWlPQz9u.eLbhX59K(lx1jI.osx7Pl0E(), null, 0L, null, 3, null));
            vX4rr.eszJ2B0a();
        }

        public final void qLLw0g(androidx.compose.ui.text.input.VX4rr vX4rr, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, B7egvu b7egvu) {
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9AXYSYCVY;
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ELbhX59K = b7egvu.eLbhX59K();
            if (jg4Z0Io9ELbhX59K == null || !jg4Z0Io9ELbhX59K.oyaOvpOs() || (jg4Z0Io9AXYSYCVY = b7egvu.aXYSYCVY()) == null) {
                return;
            }
            vX4rr.ivfTYNl(cWlPQz9u, afGFIA, b7egvu.osx7Pl0E(), new AAnYcst(jg4Z0Io9ELbhX59K), androidx.compose.foundation.text.selection.RkdvoZ.aXYSYCVY(jg4Z0Io9ELbhX59K), jg4Z0Io9ELbhX59K.f4bPf(jg4Z0Io9AXYSYCVY, false));
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, androidx.compose.ui.text.input.VX4rr] */
        public final androidx.compose.ui.text.input.VX4rr rjljd6i(androidx.compose.ui.text.input.FsJiNjAN fsJiNjAN, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.Lx1jI lx1jI, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? ZDWsfFRp = fsJiNjAN.zDWsfFRp(cWlPQz9u, o5z56vt6, new C0399MY3jR(lx1jI, function1, objectRef), function2);
            objectRef.element = ZDWsfFRp;
            return ZDWsfFRp;
        }

        public final Triple zDWsfFRp(UjGBKKw ujGBKKw, long j10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.text.QLaNltKD qLaNltKD) {
            androidx.compose.ui.text.QLaNltKD qLaNltKDQ1ORKN = ujGBKKw.q1ORKN(j10, aXWzg4r, qLaNltKD);
            return new Triple(Integer.valueOf(fxz8mb.NUIvmoc.dUI84(qLaNltKDQ1ORKN.nyeBEo())), Integer.valueOf(fxz8mb.NUIvmoc.osx7Pl0E(qLaNltKDQ1ORKN.nyeBEo())), qLaNltKDQ1ORKN);
        }

        public final void zPJpxWz(long j10, B7egvu b7egvu, androidx.compose.ui.text.input.Lx1jI lx1jI, androidx.compose.ui.text.input.AfGFIA afGFIA, Function1 function1) {
            function1.invoke(androidx.compose.ui.text.input.CWlPQz9u.eLbhX59K(lx1jI.osx7Pl0E(), null, androidx.compose.ui.text.ECK8f.eszJ2B0a(afGFIA.eszJ2B0a(B7egvu.ivfTYNl(b7egvu, j10, false, 2, null))), null, 5, null));
        }

        public MY3jR() {
        }
    }
}
