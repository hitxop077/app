package androidx.compose.foundation.lazy.layout;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import androidx.compose.runtime.B7jyquGm;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.InstantKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements ZQB7k, B7jyquGm, Runnable, Choreographer.FrameCallback {
    public static long dNE3s;
    public long fdmP9GD;
    public boolean gmzPK;
    public final View njNibPNp;
    public boolean xINpNt2d;
    public static final C0364MY3jR vskcqLTQ = new C0364MY3jR(null);
    public static final int pz7TsV = 8;
    public final androidx.compose.runtime.collection.AAnYcst vo5p9AUA = new androidx.compose.runtime.collection.AAnYcst(new ECK8f[16], 0);
    public final Choreographer zYD7SXW6 = Choreographer.getInstance();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ZTkvew3 {
        public final long eszJ2B0a;

        public AAnYcst(long j10) {
            this.eszJ2B0a = j10;
        }

        @Override // androidx.compose.foundation.lazy.layout.ZTkvew3
        public long eszJ2B0a() {
            return Math.max(0L, this.eszJ2B0a - System.nanoTime());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0364MY3jR {
        public /* synthetic */ C0364MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        public final void aXYSYCVY(View view) {
            float refreshRate;
            if (MY3jR.dNE3s == 0) {
                Display display = view.getDisplay();
                if (view.isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                MY3jR.dNE3s = (long) (InstantKt.NANOS_PER_SECOND / refreshRate);
            }
        }

        public C0364MY3jR() {
        }
    }

    public MY3jR(View view) {
        this.njNibPNp = view;
        vskcqLTQ.aXYSYCVY(view);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        if (this.xINpNt2d) {
            this.fdmP9GD = j10;
            this.njNibPNp.post(this);
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.ZQB7k
    public void eszJ2B0a(ECK8f eCK8f) {
        this.vo5p9AUA.eLbhX59K(eCK8f);
        if (this.gmzPK) {
            return;
        }
        this.gmzPK = true;
        this.njNibPNp.post(this);
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        this.xINpNt2d = false;
        this.njNibPNp.removeCallbacks(this);
        this.zYD7SXW6.removeFrameCallback(this);
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        this.xINpNt2d = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.vo5p9AUA.c1pvtY() || !this.gmzPK || !this.xINpNt2d || this.njNibPNp.getWindowVisibility() != 0) {
            this.gmzPK = false;
            return;
        }
        AAnYcst aAnYcst = new AAnYcst(this.fdmP9GD + dNE3s);
        boolean z10 = false;
        while (this.vo5p9AUA.eImdmIyv() && !z10) {
            if (aAnYcst.eszJ2B0a() <= 0 || ((ECK8f) this.vo5p9AUA.oyaOvpOs()[0]).aXYSYCVY(aAnYcst)) {
                z10 = true;
            } else {
                this.vo5p9AUA.jdF33N(0);
            }
        }
        if (z10) {
            this.zYD7SXW6.postFrameCallback(this);
        } else {
            this.gmzPK = false;
        }
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
    }
}
