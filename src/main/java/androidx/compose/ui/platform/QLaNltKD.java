package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD implements SvaBAkIt {
    public ActionMode aXYSYCVY;
    public final View eszJ2B0a;
    public final sgvpon.RFQ3AA8 eLbhX59K = new sgvpon.RFQ3AA8(new MY3jR(), null, null, null, null, null, 62, null);
    public DfHk7 zDWsfFRp = DfHk7.Hidden;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m240invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m240invoke() {
            QLaNltKD.this.aXYSYCVY = null;
        }
    }

    public QLaNltKD(View view) {
        this.eszJ2B0a = view;
    }

    @Override // androidx.compose.ui.platform.SvaBAkIt
    public void hide() {
        this.zDWsfFRp = DfHk7.Hidden;
        ActionMode actionMode = this.aXYSYCVY;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.aXYSYCVY = null;
    }

    @Override // androidx.compose.ui.platform.SvaBAkIt
    public DfHk7 ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.ui.platform.SvaBAkIt
    public void osx7Pl0E(fu36n3.HicDZW hicDZW, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        this.eLbhX59K.q1ORKN(hicDZW);
        this.eLbhX59K.oZ7qYn(function0);
        this.eLbhX59K.rjljd6i(function2);
        this.eLbhX59K.zPJpxWz(function1);
        this.eLbhX59K.qLLw0g(function3);
        ActionMode actionMode = this.aXYSYCVY;
        if (actionMode == null) {
            this.zDWsfFRp = DfHk7.Shown;
            this.aXYSYCVY = JnxaAci.eszJ2B0a.aXYSYCVY(this.eszJ2B0a, new sgvpon.MY3jR(this.eLbhX59K), 1);
        } else if (actionMode != null) {
            actionMode.invalidate();
        }
    }
}
