package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S implements Qq2TyU2J {
    public final EY5bX dUI84 = new AAnYcst();
    public CWlPQz9u ivfTYNl;
    public boolean osx7Pl0E;
    public Function1 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends EY5bX {
        public MY3jR aXYSYCVY = MY3jR.Unknown;

        /* JADX INFO: renamed from: androidx.compose.ui.input.pointer.I1KGSb0S$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0515AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ I1KGSb0S this$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0515AAnYcst(I1KGSb0S i1KGSb0S) {
                super(1);
                this.this$1 = i1KGSb0S;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MotionEvent) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    this.this$1.qLLw0g().invoke(motionEvent);
                } else {
                    AAnYcst.this.aXYSYCVY = ((Boolean) this.this$1.qLLw0g().invoke(motionEvent)).booleanValue() ? MY3jR.Dispatching : MY3jR.NotDispatching;
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ I1KGSb0S this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(I1KGSb0S i1KGSb0S) {
                super(1);
                this.this$0 = i1KGSb0S;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MotionEvent) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(MotionEvent motionEvent) {
                this.this$0.qLLw0g().invoke(motionEvent);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function1 {
            final /* synthetic */ I1KGSb0S this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(I1KGSb0S i1KGSb0S) {
                super(1);
                this.this$0 = i1KGSb0S;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MotionEvent) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(MotionEvent motionEvent) {
                this.this$0.qLLw0g().invoke(motionEvent);
            }
        }

        public AAnYcst() {
        }

        @Override // androidx.compose.ui.input.pointer.EY5bX
        public boolean eLbhX59K() {
            return true;
        }

        @Override // androidx.compose.ui.input.pointer.EY5bX
        public void ivfTYNl(U080F u080f, Gyx10a gyx10a, long j10) {
            boolean z10;
            List listELbhX59K = u080f.eLbhX59K();
            if (I1KGSb0S.this.zDWsfFRp()) {
                z10 = true;
                break;
            }
            int size = listELbhX59K.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z10 = false;
                    break;
                }
                IMpOqqn iMpOqqn = (IMpOqqn) listELbhX59K.get(i10);
                if (VI3TfJlk.aXYSYCVY(iMpOqqn) || VI3TfJlk.zDWsfFRp(iMpOqqn)) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            if (this.aXYSYCVY != MY3jR.NotDispatching) {
                if (gyx10a == Gyx10a.Initial && z10) {
                    oZ7qYn(u080f);
                }
                if (gyx10a == Gyx10a.Final && !z10) {
                    oZ7qYn(u080f);
                }
            }
            if (gyx10a == Gyx10a.Final) {
                int size2 = listELbhX59K.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    if (!VI3TfJlk.zDWsfFRp((IMpOqqn) listELbhX59K.get(i11))) {
                        return;
                    }
                }
                rjljd6i();
            }
        }

        public final void oZ7qYn(U080F u080f) {
            List listELbhX59K = u080f.eLbhX59K();
            int size = listELbhX59K.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((IMpOqqn) listELbhX59K.get(i10)).mTWLV()) {
                    if (this.aXYSYCVY == MY3jR.Dispatching) {
                        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9AXYSYCVY = aXYSYCVY();
                        if (jg4Z0Io9AXYSYCVY == null) {
                            throw new IllegalStateException("layoutCoordinates not set");
                        }
                        QChIE25g.aXYSYCVY(u080f, jg4Z0Io9AXYSYCVY.sVizei(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K()), new MY3jR(I1KGSb0S.this));
                    }
                    this.aXYSYCVY = MY3jR.NotDispatching;
                    return;
                }
            }
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9AXYSYCVY2 = aXYSYCVY();
            if (jg4Z0Io9AXYSYCVY2 == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            QChIE25g.eLbhX59K(u080f, jg4Z0Io9AXYSYCVY2.sVizei(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K()), new C0515AAnYcst(I1KGSb0S.this));
            if (this.aXYSYCVY == MY3jR.Dispatching) {
                int size2 = listELbhX59K.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    ((IMpOqqn) listELbhX59K.get(i11)).eszJ2B0a();
                }
                W7Cnq5 w7Cnq5ZDWsfFRp = u080f.zDWsfFRp();
                if (w7Cnq5ZDWsfFRp == null) {
                    return;
                }
                w7Cnq5ZDWsfFRp.ivfTYNl(!I1KGSb0S.this.zDWsfFRp());
            }
        }

        public final void rjljd6i() {
            this.aXYSYCVY = MY3jR.Unknown;
            I1KGSb0S.this.q1ORKN(false);
        }

        @Override // androidx.compose.ui.input.pointer.EY5bX
        public void zDWsfFRp() {
            if (this.aXYSYCVY == MY3jR.Dispatching) {
                QChIE25g.eszJ2B0a(SystemClock.uptimeMillis(), new RFQ3AA8(I1KGSb0S.this));
                rjljd6i();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        Unknown,
        Dispatching,
        NotDispatching
    }

    public final void q1ORKN(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final Function1 qLLw0g() {
        Function1 function1 = this.zDWsfFRp;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onTouchEvent");
        return null;
    }

    @Override // androidx.compose.ui.input.pointer.Qq2TyU2J
    public EY5bX rjljd6i() {
        return this.dUI84;
    }

    public final void uTIfLNK0(Function1 function1) {
        this.zDWsfFRp = function1;
    }

    public final void uYRSwDm(CWlPQz9u cWlPQz9u) {
        CWlPQz9u cWlPQz9u2 = this.ivfTYNl;
        if (cWlPQz9u2 != null) {
            cWlPQz9u2.aXYSYCVY(null);
        }
        this.ivfTYNl = cWlPQz9u;
        if (cWlPQz9u == null) {
            return;
        }
        cWlPQz9u.aXYSYCVY(this);
    }

    public final boolean zDWsfFRp() {
        return this.osx7Pl0E;
    }
}
