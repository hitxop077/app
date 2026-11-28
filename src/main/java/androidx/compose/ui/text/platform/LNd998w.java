package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.B7egvu;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.ZKBAd;
import f5kfo1.QChIE25g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements androidx.compose.ui.text.Jg4Z0Io9 {
    public final ZTkvew3 aXYSYCVY;
    public final W7Cnq5 dUI84;
    public final List eLbhX59K;
    public final String eszJ2B0a;
    public final androidx.compose.ui.text.font.VI3TfJlk.AAnYcst ivfTYNl;
    public final CharSequence oZ7qYn;
    public final fxz8mb.LNd998w osx7Pl0E;
    public final int q1ORKN;
    public final boolean qLLw0g;
    public final QChIE25g rjljd6i;
    public final List zDWsfFRp;
    public JmXmcSi zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function4 {
        public MY3jR() {
            super(4);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return m258invokeDPcqOEQ((androidx.compose.ui.text.font.VI3TfJlk) obj, (ZKBAd) obj2, ((IMpOqqn) obj3).rjljd6i(), ((PGzD6265) obj4).uTIfLNK0());
        }

        /* JADX INFO: renamed from: invoke-DPcqOEQ, reason: not valid java name */
        public final Typeface m258invokeDPcqOEQ(androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11) {
            QwG7ExJ qwG7ExJEszJ2B0a = LNd998w.this.dUI84().eszJ2B0a(vI3TfJlk, zKBAd, i10, i11);
            if (qwG7ExJEszJ2B0a instanceof B7egvu.AAnYcst) {
                Object value = qwG7ExJEszJ2B0a.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) value;
            }
            JmXmcSi jmXmcSi = new JmXmcSi(qwG7ExJEszJ2B0a, LNd998w.this.zPJpxWz);
            LNd998w.this.zPJpxWz = jmXmcSi;
            return jmXmcSi.eszJ2B0a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public LNd998w(String str, ZTkvew3 zTkvew3, List list, List list2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, fxz8mb.LNd998w lNd998w) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = zTkvew3;
        this.eLbhX59K = list;
        this.zDWsfFRp = list2;
        this.ivfTYNl = aAnYcst;
        this.osx7Pl0E = lNd998w;
        W7Cnq5 w7Cnq5 = new W7Cnq5(1, lNd998w.getDensity());
        this.dUI84 = w7Cnq5;
        this.qLLw0g = !N1vNRFSd.eLbhX59K(zTkvew3) ? false : ((Boolean) U080F.eszJ2B0a.eszJ2B0a().getValue()).booleanValue();
        this.q1ORKN = N1vNRFSd.zDWsfFRp(zTkvew3.jdF33N(), zTkvew3.sMxPLer());
        MY3jR mY3jR = new MY3jR();
        androidx.compose.ui.text.platform.extensions.LNd998w.ivfTYNl(w7Cnq5, zTkvew3.z3luKc());
        EY5bX eY5bXEszJ2B0a = androidx.compose.ui.text.platform.extensions.LNd998w.eszJ2B0a(w7Cnq5, zTkvew3.fIz14cTt(), mY3jR, lNd998w, !((Collection) list).isEmpty());
        if (eY5bXEszJ2B0a != null) {
            int size = list.size() + 1;
            list = new ArrayList(size);
            int i10 = 0;
            while (i10 < size) {
                list.add(i10 == 0 ? new androidx.compose.ui.text.LNd998w.RFQ3AA8(eY5bXEszJ2B0a, 0, this.eszJ2B0a.length()) : (androidx.compose.ui.text.LNd998w.RFQ3AA8) this.eLbhX59K.get(i10 - 1));
                i10++;
            }
        }
        CharSequence charSequenceEszJ2B0a = RFQ3AA8.eszJ2B0a(this.eszJ2B0a, this.dUI84.getTextSize(), this.aXYSYCVY, list, this.zDWsfFRp, this.osx7Pl0E, mY3jR, this.qLLw0g);
        this.oZ7qYn = charSequenceEszJ2B0a;
        this.rjljd6i = new QChIE25g(charSequenceEszJ2B0a, this.dUI84, this.q1ORKN);
    }

    @Override // androidx.compose.ui.text.Jg4Z0Io9
    public float aXYSYCVY() {
        return this.rjljd6i.aXYSYCVY();
    }

    public final androidx.compose.ui.text.font.VI3TfJlk.AAnYcst dUI84() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.ui.text.Jg4Z0Io9
    public boolean eLbhX59K() {
        JmXmcSi jmXmcSi = this.zPJpxWz;
        if (jmXmcSi != null ? jmXmcSi.aXYSYCVY() : false) {
            return true;
        }
        return !this.qLLw0g && N1vNRFSd.eLbhX59K(this.aXYSYCVY) && ((Boolean) U080F.eszJ2B0a.eszJ2B0a().getValue()).booleanValue();
    }

    @Override // androidx.compose.ui.text.Jg4Z0Io9
    public float eszJ2B0a() {
        return this.rjljd6i.eLbhX59K();
    }

    public final QChIE25g oZ7qYn() {
        return this.rjljd6i;
    }

    public final CharSequence osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final W7Cnq5 qLLw0g() {
        return this.dUI84;
    }

    public final ZTkvew3 rjljd6i() {
        return this.aXYSYCVY;
    }

    public final int zPJpxWz() {
        return this.q1ORKN;
    }
}
