package androidx.compose.ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZIAa4n {
    public final Function0 aXYSYCVY;
    public final GJpNs6 eszJ2B0a;
    public boolean ivfTYNl;
    public final Object eLbhX59K = new Object();
    public androidx.compose.runtime.collection.AAnYcst zDWsfFRp = new androidx.compose.runtime.collection.AAnYcst(new WeakReference[16], 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.text.input.RkdvoZ) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.text.input.RkdvoZ rkdvoZ) {
            int i10;
            rkdvoZ.eszJ2B0a();
            androidx.compose.runtime.collection.AAnYcst aAnYcst = ZIAa4n.this.zDWsfFRp;
            int iBsO5Vo = aAnYcst.bsO5Vo();
            if (iBsO5Vo <= 0) {
                i10 = -1;
                break;
            }
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            i10 = 0;
            while (!Intrinsics.areEqual((WeakReference) objArrOyaOvpOs[i10], rkdvoZ)) {
                i10++;
                if (i10 >= iBsO5Vo) {
                    i10 = -1;
                    break;
                }
            }
            if (i10 >= 0) {
                ZIAa4n.this.zDWsfFRp.jdF33N(i10);
            }
            if (ZIAa4n.this.zDWsfFRp.c1pvtY()) {
                ZIAa4n.this.aXYSYCVY.invoke();
            }
        }
    }

    public ZIAa4n(GJpNs6 gJpNs6, Function0 function0) {
        this.eszJ2B0a = gJpNs6;
        this.aXYSYCVY = function0;
    }

    public final InputConnection eLbhX59K(EditorInfo editorInfo) {
        synchronized (this.eLbhX59K) {
            if (this.ivfTYNl) {
                return null;
            }
            androidx.compose.ui.text.input.RkdvoZ rkdvoZEszJ2B0a = androidx.compose.ui.text.input.Qq2TyU2J.eszJ2B0a(this.eszJ2B0a.eszJ2B0a(editorInfo), new MY3jR());
            this.zDWsfFRp.eLbhX59K(new WeakReference(rkdvoZEszJ2B0a));
            return rkdvoZEszJ2B0a;
        }
    }

    public final boolean ivfTYNl() {
        return !this.ivfTYNl;
    }

    public final void zDWsfFRp() {
        synchronized (this.eLbhX59K) {
            try {
                this.ivfTYNl = true;
                androidx.compose.runtime.collection.AAnYcst aAnYcst = this.zDWsfFRp;
                int iBsO5Vo = aAnYcst.bsO5Vo();
                if (iBsO5Vo > 0) {
                    Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                    int i10 = 0;
                    do {
                        androidx.compose.ui.text.input.RkdvoZ rkdvoZ = (androidx.compose.ui.text.input.RkdvoZ) ((WeakReference) objArrOyaOvpOs[i10]).get();
                        if (rkdvoZ != null) {
                            rkdvoZ.eszJ2B0a();
                        }
                        i10++;
                    } while (i10 < iBsO5Vo);
                }
                this.zDWsfFRp.q1ORKN();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
