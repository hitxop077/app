package androidx.constraintlayout.compose;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.B7jyquGm;
import androidx.compose.ui.layout.QChIE25g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F implements SFMiYa, B7jyquGm {
    public final List fdmP9GD;
    public final androidx.compose.runtime.snapshots.RkdvoZ gmzPK;
    public final Bv3FS njNibPNp;
    public Handler vo5p9AUA;
    public final Function1 xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-1, reason: not valid java name */
        public static final void m290invoke$lambda1(Function0 tmp0) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            tmp0.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Function0<Unit>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(final Function0<Unit> it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                it2.invoke();
                return;
            }
            Handler handler = U080F.this.vo5p9AUA;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                U080F.this.vo5p9AUA = handler;
            }
            handler.post(new Runnable() { // from class: androidx.constraintlayout.compose.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    U080F.AAnYcst.m290invoke$lambda1(it2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ List<QChIE25g> $measurables;
        final /* synthetic */ H8UuVVi $state;
        final /* synthetic */ U080F this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(List<? extends QChIE25g> list, H8UuVVi h8UuVVi, U080F u080f) {
            super(0);
            this.$measurables = list;
            this.$state = h8UuVVi;
            this.this$0 = u080f;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m291invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m291invoke() {
            List<QChIE25g> list = this.$measurables;
            H8UuVVi h8UuVVi = this.$state;
            U080F u080f = this.this$0;
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                Object objOsx7Pl0E = list.get(i10).osx7Pl0E();
                Lx1jI lx1jI = objOsx7Pl0E instanceof Lx1jI ? (Lx1jI) objOsx7Pl0E : null;
                if (lx1jI != null) {
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(lx1jI.aXYSYCVY().eLbhX59K());
                    lx1jI.eszJ2B0a().invoke(n1vNRFSd);
                    n1vNRFSd.eszJ2B0a(h8UuVVi);
                }
                u080f.fdmP9GD.add(lx1jI);
                if (i11 > size) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Unit) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Unit noName_0) {
            Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
            U080F.this.osx7Pl0E(true);
        }
    }

    public U080F(Bv3FS scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.njNibPNp = scope;
        this.gmzPK = new androidx.compose.runtime.snapshots.RkdvoZ(new AAnYcst());
        this.zYD7SXW6 = true;
        this.xINpNt2d = new RFQ3AA8();
        this.fdmP9GD = new ArrayList();
    }

    @Override // androidx.constraintlayout.compose.SFMiYa
    public void aXYSYCVY(H8UuVVi state, List measurables) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        this.njNibPNp.eszJ2B0a(state);
        this.fdmP9GD.clear();
        this.gmzPK.yxejkub(Unit.INSTANCE, this.xINpNt2d, new MY3jR(measurables, state, this));
        this.zYD7SXW6 = false;
    }

    @Override // androidx.constraintlayout.compose.SFMiYa
    public boolean eszJ2B0a(List measurables) {
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        if (this.zYD7SXW6 || measurables.size() != this.fdmP9GD.size()) {
            return true;
        }
        int size = measurables.size() - 1;
        if (size >= 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                Object objOsx7Pl0E = ((QChIE25g) measurables.get(i10)).osx7Pl0E();
                if (!Intrinsics.areEqual(objOsx7Pl0E instanceof Lx1jI ? (Lx1jI) objOsx7Pl0E : null, this.fdmP9GD.get(i10))) {
                    return true;
                }
                if (i11 > size) {
                    break;
                }
                i10 = i11;
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        this.gmzPK.oyaOvpOs();
        this.gmzPK.zPJpxWz();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        this.gmzPK.rtsRj();
    }

    public final void osx7Pl0E(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
    }
}
