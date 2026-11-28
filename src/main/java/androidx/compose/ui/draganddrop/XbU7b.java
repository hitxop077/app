package androidx.compose.ui.draganddrop;

import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.XR9Xco;
import androidx.compose.ui.node.ANa7XE;
import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IvVqPzQ;
import androidx.compose.ui.node.Lx1jI;
import fxz8mb.NUIvmoc;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final void ivfTYNl(W7Cnq5 w7Cnq5, AAnYcst aAnYcst) {
        w7Cnq5.bYzRfh(aAnYcst);
        w7Cnq5.h50zL1N(aAnYcst);
    }

    public static final void osx7Pl0E(CpUzy cpUzy, Function1 function1) {
        if (function1.invoke(cpUzy) != ANa7XE.ContinueTraversal) {
            return;
        }
        IvVqPzQ.osx7Pl0E(cpUzy, function1);
    }

    public static final boolean zDWsfFRp(LNd998w lNd998w, long j10) {
        if (!lNd998w.wtGiK9b().aaT6EaG()) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9SMxPLer = Lx1jI.uTIfLNK0(lNd998w).sMxPLer();
        if (!jg4Z0Io9SMxPLer.oyaOvpOs()) {
            return false;
        }
        long jAXYSYCVY = jg4Z0Io9SMxPLer.aXYSYCVY();
        int iDUI84 = NUIvmoc.dUI84(jAXYSYCVY);
        int iOsx7Pl0E = NUIvmoc.osx7Pl0E(jAXYSYCVY);
        long jIvfTYNl = XR9Xco.ivfTYNl(jg4Z0Io9SMxPLer);
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(jIvfTYNl);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(jIvfTYNl);
        float f10 = iDUI84 + fUTIfLNK0;
        float f11 = iOsx7Pl0E + fUYRSwDm;
        float fUTIfLNK1 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        if (fUTIfLNK0 <= fUTIfLNK1 && fUTIfLNK1 <= f10) {
            float fUYRSwDm2 = fu36n3.W7Cnq5.uYRSwDm(j10);
            if (fUYRSwDm <= fUYRSwDm2 && fUYRSwDm2 <= f11) {
                return true;
            }
        }
        return false;
    }
}
