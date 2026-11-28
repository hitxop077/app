package pmm4c;

import androidx.compose.runtime.ArqY6z;
import androidx.compose.runtime.CpUzy;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.MkXy0K3;
import hby71.NwCF.cGjUweLtXwkulA;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends GU39Hcg {
    public final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public final W7Cnq5 aXYSYCVY = new W7Cnq5();

    public final void eLbhX59K() {
        if (!this.aXYSYCVY.n84TFkA9()) {
            Gyx10a.rtsRj("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.aXYSYCVY.sMxPLer(this.eszJ2B0a);
    }

    public final void eszJ2B0a() {
        this.aXYSYCVY.uTIfLNK0();
        this.eszJ2B0a.uTIfLNK0();
    }

    public final boolean ivfTYNl() {
        return this.eszJ2B0a.oyaOvpOs();
    }

    public final void osx7Pl0E(Object obj, Function2 function2) {
        W7Cnq5 w7Cnq5 = this.eszJ2B0a;
        LNd998w.GMtmhHQ gMtmhHQ = LNd998w.GMtmhHQ.eLbhX59K;
        w7Cnq5.eImdmIyv(gMtmhHQ);
        W7Cnq5 w7Cnq5EszJ2B0a = W7Cnq5.RFQ3AA8.eszJ2B0a(w7Cnq5);
        W7Cnq5.RFQ3AA8.zDWsfFRp(w7Cnq5EszJ2B0a, LNd998w.AXWzg4r.eszJ2B0a(0), obj);
        int iEszJ2B0a = LNd998w.AXWzg4r.eszJ2B0a(1);
        Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        W7Cnq5.RFQ3AA8.zDWsfFRp(w7Cnq5EszJ2B0a, iEszJ2B0a, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        if (w7Cnq5.dUI84 == w7Cnq5.uYRSwDm(gMtmhHQ.aXYSYCVY()) && w7Cnq5.oZ7qYn == w7Cnq5.uYRSwDm(gMtmhHQ.zDWsfFRp())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int iAXYSYCVY = gMtmhHQ.aXYSYCVY();
        int i10 = 0;
        for (int i11 = 0; i11 < iAXYSYCVY; i11++) {
            if (((1 << i11) & w7Cnq5.dUI84) != 0) {
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(gMtmhHQ.ivfTYNl(LNd998w.Gyx10a.eszJ2B0a(i11)));
                i10++;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb3 = new StringBuilder();
        int iZDWsfFRp = gMtmhHQ.zDWsfFRp();
        int i12 = 0;
        for (int i13 = 0; i13 < iZDWsfFRp; i13++) {
            if (((1 << i13) & w7Cnq5.oZ7qYn) != 0) {
                if (i10 > 0) {
                    sb3.append(", ");
                }
                sb3.append(gMtmhHQ.osx7Pl0E(LNd998w.AXWzg4r.eszJ2B0a(i13)));
                i12++;
            }
        }
        String string2 = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        CpUzy.aXYSYCVY("Error while pushing " + gMtmhHQ + ". Not all arguments were provided. Missing " + i10 + " int arguments (" + string + ") and " + i12 + " object arguments (" + string2 + ").");
    }

    public final void zDWsfFRp(androidx.compose.runtime.XbU7b xbU7b, ArqY6z arqY6z, MkXy0K3 mkXy0K3) {
        if (!this.aXYSYCVY.oyaOvpOs()) {
            Gyx10a.rtsRj("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.eszJ2B0a.jAM6dcNA(xbU7b, arqY6z, mkXy0K3);
    }

    public final void aXYSYCVY(Function0 function0, int i10, androidx.compose.runtime.LNd998w lNd998w) {
        int i11;
        int i12;
        int i13;
        W7Cnq5 w7Cnq5 = this.eszJ2B0a;
        LNd998w.SFMiYa sFMiYa = LNd998w.SFMiYa.eLbhX59K;
        w7Cnq5.eImdmIyv(sFMiYa);
        W7Cnq5 w7Cnq5EszJ2B0a = W7Cnq5.RFQ3AA8.eszJ2B0a(w7Cnq5);
        W7Cnq5.RFQ3AA8.zDWsfFRp(w7Cnq5EszJ2B0a, LNd998w.AXWzg4r.eszJ2B0a(0), function0);
        W7Cnq5.RFQ3AA8.eLbhX59K(w7Cnq5EszJ2B0a, LNd998w.Gyx10a.eszJ2B0a(0), i10);
        W7Cnq5.RFQ3AA8.zDWsfFRp(w7Cnq5EszJ2B0a, LNd998w.AXWzg4r.eszJ2B0a(1), lNd998w);
        boolean z10 = w7Cnq5.dUI84 == w7Cnq5.uYRSwDm(sFMiYa.aXYSYCVY()) && w7Cnq5.oZ7qYn == w7Cnq5.uYRSwDm(sFMiYa.zDWsfFRp());
        String str = cGjUweLtXwkulA.ltotpLvfFqnFi;
        if (z10) {
            i11 = 0;
            i12 = 1;
        } else {
            StringBuilder sb2 = new StringBuilder();
            i11 = 0;
            i12 = 1;
            int i14 = 0;
            int i15 = 0;
            for (int iAXYSYCVY = sFMiYa.aXYSYCVY(); i15 < iAXYSYCVY; iAXYSYCVY = iAXYSYCVY) {
                if (((1 << i15) & w7Cnq5.dUI84) != 0) {
                    if (i14 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(sFMiYa.ivfTYNl(LNd998w.Gyx10a.eszJ2B0a(i15)));
                    i14++;
                }
                i15++;
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder();
            int iZDWsfFRp = sFMiYa.zDWsfFRp();
            int i16 = 0;
            int i17 = 0;
            while (i17 < iZDWsfFRp) {
                if (((1 << i17) & w7Cnq5.oZ7qYn) != 0) {
                    if (i14 > 0) {
                        sb3.append(", ");
                    }
                    i13 = i17;
                    sb3.append(sFMiYa.osx7Pl0E(LNd998w.AXWzg4r.eszJ2B0a(i13)));
                    i16++;
                } else {
                    i13 = i17;
                }
                i17 = i13 + 1;
            }
            String string2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            CpUzy.aXYSYCVY(str + sFMiYa + ". Not all arguments were provided. Missing " + i14 + " int arguments (" + string + ") and " + i16 + " object arguments (" + string2 + ").");
        }
        W7Cnq5 w7Cnq6 = this.aXYSYCVY;
        LNd998w.JmXmcSi jmXmcSi = LNd998w.JmXmcSi.eLbhX59K;
        w7Cnq6.eImdmIyv(jmXmcSi);
        W7Cnq5 w7Cnq5EszJ2B0a2 = W7Cnq5.RFQ3AA8.eszJ2B0a(w7Cnq6);
        W7Cnq5.RFQ3AA8.eLbhX59K(w7Cnq5EszJ2B0a2, LNd998w.Gyx10a.eszJ2B0a(i11), i10);
        W7Cnq5.RFQ3AA8.zDWsfFRp(w7Cnq5EszJ2B0a2, LNd998w.AXWzg4r.eszJ2B0a(i11), lNd998w);
        if (((w7Cnq6.dUI84 == w7Cnq6.uYRSwDm(jmXmcSi.aXYSYCVY()) && w7Cnq6.oZ7qYn == w7Cnq6.uYRSwDm(jmXmcSi.zDWsfFRp())) ? i12 : i11) == 0) {
            StringBuilder sb4 = new StringBuilder();
            int iAXYSYCVY2 = jmXmcSi.aXYSYCVY();
            int i18 = i11;
            int i19 = i18;
            while (i18 < iAXYSYCVY2) {
                if (((i12 << i18) & w7Cnq6.dUI84) != 0) {
                    if (i19 > 0) {
                        sb4.append(", ");
                    }
                    sb4.append(jmXmcSi.ivfTYNl(LNd998w.Gyx10a.eszJ2B0a(i18)));
                    i19++;
                }
                i18++;
            }
            String string3 = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb5 = new StringBuilder();
            int iZDWsfFRp2 = jmXmcSi.zDWsfFRp();
            int i20 = i11;
            int i21 = i20;
            while (i21 < iZDWsfFRp2) {
                if (((i12 << i21) & w7Cnq6.oZ7qYn) != 0) {
                    if (i19 > 0) {
                        sb5.append(", ");
                    }
                    sb5.append(jmXmcSi.osx7Pl0E(LNd998w.AXWzg4r.eszJ2B0a(i21)));
                    i20++;
                }
                i21++;
                w7Cnq6 = w7Cnq6;
            }
            String string4 = sb5.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "StringBuilder().apply(builderAction).toString()");
            CpUzy.aXYSYCVY(str + jmXmcSi + ". Not all arguments were provided. Missing " + i19 + " int arguments (" + string3 + ") and " + i20 + " object arguments (" + string4 + ").");
        }
    }
}
