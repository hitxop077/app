package androidx.compose.ui.text.input;

import java.io.IOException;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public CWlPQz9u eszJ2B0a = new CWlPQz9u(androidx.compose.ui.text.N1vNRFSd.dUI84(), androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a(), (androidx.compose.ui.text.Kuh1mAB7) null, (DefaultConstructorMarker) null);
    public Bv3FS aXYSYCVY = new Bv3FS(this.eszJ2B0a.ivfTYNl(), this.eszJ2B0a.dUI84(), null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ HicDZW $failedCommand;
        final /* synthetic */ Lx1jI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(HicDZW hicDZW, Lx1jI lx1jI) {
            super(1);
            this.$failedCommand = hicDZW;
            this.this$0 = lx1jI;
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(HicDZW hicDZW) {
            return (this.$failedCommand == hicDZW ? " > " : "   ") + this.this$0.ivfTYNl(hicDZW);
        }
    }

    public final CWlPQz9u aXYSYCVY(List list) {
        HicDZW hicDZW = null;
        try {
            int size = list.size();
            int i10 = 0;
            HicDZW hicDZW2 = null;
            while (i10 < size) {
                try {
                    HicDZW hicDZW3 = (HicDZW) list.get(i10);
                    try {
                        hicDZW3.eszJ2B0a(this.aXYSYCVY);
                        i10++;
                        hicDZW2 = hicDZW3;
                    } catch (Exception e10) {
                        e = e10;
                        hicDZW = hicDZW3;
                        throw new RuntimeException(eLbhX59K(list, hicDZW), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    hicDZW = hicDZW2;
                }
            }
            androidx.compose.ui.text.LNd998w lNd998wRtsRj = this.aXYSYCVY.rtsRj();
            long jRjljd6i = this.aXYSYCVY.rjljd6i();
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7AXYSYCVY = androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY(jRjljd6i);
            kuh1mAB7AXYSYCVY.jAM6dcNA();
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7 = androidx.compose.ui.text.Kuh1mAB7.uTIfLNK0(this.eszJ2B0a.dUI84()) ? null : kuh1mAB7AXYSYCVY;
            CWlPQz9u cWlPQz9u = new CWlPQz9u(lNd998wRtsRj, kuh1mAB7 != null ? kuh1mAB7.jAM6dcNA() : androidx.compose.ui.text.ECK8f.aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.qLLw0g(jRjljd6i), androidx.compose.ui.text.Kuh1mAB7.q1ORKN(jRjljd6i)), this.aXYSYCVY.zDWsfFRp(), (DefaultConstructorMarker) null);
            this.eszJ2B0a = cWlPQz9u;
            return cWlPQz9u;
        } catch (Exception e12) {
            e = e12;
        }
    }

    public final String eLbhX59K(List list, HicDZW hicDZW) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error while applying EditCommand batch to buffer (length=" + this.aXYSYCVY.oZ7qYn() + ", composition=" + this.aXYSYCVY.zDWsfFRp() + ", selection=" + ((Object) androidx.compose.ui.text.Kuh1mAB7.rJCQt16(this.aXYSYCVY.rjljd6i())) + "):");
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        CollectionsKt___CollectionsKt.joinTo(list, sb2, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? p497q7.SFMiYa.ELLIPSIZE : null, (124 & 64) != 0 ? null : new MY3jR(hicDZW, this));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String ivfTYNl(HicDZW hicDZW) {
        if (hicDZW instanceof androidx.compose.ui.text.input.MY3jR) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CommitTextCommand(text.length=");
            androidx.compose.ui.text.input.MY3jR mY3jR = (androidx.compose.ui.text.input.MY3jR) hicDZW;
            sb2.append(mY3jR.eLbhX59K().length());
            sb2.append(", newCursorPosition=");
            sb2.append(mY3jR.aXYSYCVY());
            sb2.append(')');
            return sb2.toString();
        }
        if (hicDZW instanceof QLaNltKD) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("SetComposingTextCommand(text.length=");
            QLaNltKD qLaNltKD = (QLaNltKD) hicDZW;
            sb3.append(qLaNltKD.eLbhX59K().length());
            sb3.append(", newCursorPosition=");
            sb3.append(qLaNltKD.aXYSYCVY());
            sb3.append(')');
            return sb3.toString();
        }
        if (hicDZW instanceof O0DWnU) {
            return hicDZW.toString();
        }
        if (hicDZW instanceof W7Cnq5) {
            return hicDZW.toString();
        }
        if (hicDZW instanceof GU39Hcg) {
            return hicDZW.toString();
        }
        if (hicDZW instanceof YcaGN) {
            return hicDZW.toString();
        }
        if (hicDZW instanceof SFMiYa) {
            return hicDZW.toString();
        }
        if (hicDZW instanceof XbU7b) {
            return hicDZW.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Unknown EditCommand: ");
        String simpleName = Reflection.getOrCreateKotlinClass(hicDZW.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "{anonymous EditCommand}";
        }
        sb4.append(simpleName);
        return sb4.toString();
    }

    public final CWlPQz9u osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp(CWlPQz9u cWlPQz9u, VX4rr vX4rr) {
        boolean zAreEqual = Intrinsics.areEqual(cWlPQz9u.osx7Pl0E(), this.aXYSYCVY.zDWsfFRp());
        boolean z10 = true;
        boolean z11 = false;
        if (!Intrinsics.areEqual(this.eszJ2B0a.ivfTYNl(), cWlPQz9u.ivfTYNl())) {
            this.aXYSYCVY = new Bv3FS(cWlPQz9u.ivfTYNl(), cWlPQz9u.dUI84(), null);
        } else if (androidx.compose.ui.text.Kuh1mAB7.dUI84(this.eszJ2B0a.dUI84(), cWlPQz9u.dUI84())) {
            z10 = false;
        } else {
            this.aXYSYCVY.mTWLV(androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u.dUI84()), androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.dUI84()));
            z11 = true;
            z10 = false;
        }
        if (cWlPQz9u.osx7Pl0E() == null) {
            this.aXYSYCVY.eszJ2B0a();
        } else if (!androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(cWlPQz9u.osx7Pl0E().jAM6dcNA())) {
            this.aXYSYCVY.uYRSwDm(androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u.osx7Pl0E().jAM6dcNA()), androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.osx7Pl0E().jAM6dcNA()));
        }
        if (z10 || (!z11 && !zAreEqual)) {
            this.aXYSYCVY.eszJ2B0a();
            cWlPQz9u = CWlPQz9u.eLbhX59K(cWlPQz9u, null, 0L, null, 3, null);
        }
        CWlPQz9u cWlPQz9u2 = this.eszJ2B0a;
        this.eszJ2B0a = cWlPQz9u;
        if (vX4rr != null) {
            vX4rr.zDWsfFRp(cWlPQz9u2, cWlPQz9u);
        }
    }
}
