package androidx.compose.ui.window;

import android.view.View;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.O0DWnU;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.UvR31Td;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.XR9Xco;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: androidx.compose.ui.window.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0557AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ Lx1jI $dialog;
        final /* synthetic */ fxz8mb.AXWzg4r $layoutDirection;
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ JQAVH $properties;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0557AAnYcst(Lx1jI lx1jI, Function0<Unit> function0, JQAVH jqavh, fxz8mb.AXWzg4r aXWzg4r) {
            super(0);
            this.$dialog = lx1jI;
            this.$onDismissRequest = function0;
            this.$properties = jqavh;
            this.$layoutDirection = aXWzg4r;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m283invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m283invoke() {
            this.$dialog.qLLw0g(this.$onDismissRequest, this.$properties, this.$layoutDirection);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ QwG7ExJ $currentContent$delegate;

        /* JADX INFO: renamed from: androidx.compose.ui.window.AAnYcst$LNd998w$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0558AAnYcst extends Lambda implements Function2 {
            final /* synthetic */ QwG7ExJ $currentContent$delegate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0558AAnYcst(QwG7ExJ qwG7ExJ) {
                super(2);
                this.$currentContent$delegate = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-533674951, i10, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:188)");
                }
                AAnYcst.aXYSYCVY(this.$currentContent$delegate).invoke(sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((XR9Xco) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(XR9Xco xR9Xco) {
                androidx.compose.ui.semantics.AXWzg4r.zPJpxWz(xR9Xco);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(QwG7ExJ qwG7ExJ) {
            super(2);
            this.$currentContent$delegate = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(488261145, i10, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:185)");
            }
            AAnYcst.eLbhX59K(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, false, MY3jR.INSTANCE, 1, null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-533674951, true, new C0558AAnYcst(this.$currentContent$delegate), sFMiYa, 54), sFMiYa, 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Lx1jI $dialog;

        /* JADX INFO: renamed from: androidx.compose.ui.window.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0559MY3jR implements UvR31Td {
            public final /* synthetic */ Lx1jI eszJ2B0a;

            public C0559MY3jR(Lx1jI lx1jI) {
                this.eszJ2B0a = lx1jI;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.dismiss();
                this.eszJ2B0a.dUI84();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Lx1jI lx1jI) {
            super(1);
            this.$dialog = lx1jI;
        }

        @Override // kotlin.jvm.functions.Function1
        public final UvR31Td invoke(O0DWnU o0DWnU) {
            this.$dialog.show();
            return new C0559MY3jR(this.$dialog);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ JQAVH $properties;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function0<Unit> function0, JQAVH jqavh, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$onDismissRequest = function0;
            this.$properties = jqavh;
            this.$content = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            AAnYcst.eszJ2B0a(this.$onDismissRequest, this.$properties, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(androidx.compose.ui.JQAVH jqavh, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$content = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            AAnYcst.eLbhX59K(this.$modifier, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements androidx.compose.ui.layout.UvR31Td {
        public static final XbU7b eszJ2B0a = new XbU7b();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ List<CuakH3s9> $placeables;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(List<? extends CuakH3s9> list) {
                super(1);
                this.$placeables = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CuakH3s9.MY3jR mY3jR) {
                List<CuakH3s9> list = this.$placeables;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    CuakH3s9.MY3jR.uTIfLNK0(mY3jR, list.get(i10), 0, 0, 0.0f, 4, null);
                }
            }
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10) {
            Object obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((QChIE25g) list.get(i10)).pIeOLUO0(j10));
            }
            Object obj2 = null;
            int i11 = 1;
            if (!arrayList.isEmpty()) {
                obj = arrayList.get(0);
                int iYeAakhkZ = ((CuakH3s9) obj).yeAakhkZ();
                int lastIndex = CollectionsKt.getLastIndex(arrayList);
                if (1 <= lastIndex) {
                    int i12 = 1;
                    while (true) {
                        Object obj3 = arrayList.get(i12);
                        int iYeAakhkZ2 = ((CuakH3s9) obj3).yeAakhkZ();
                        if (iYeAakhkZ < iYeAakhkZ2) {
                            obj = obj3;
                            iYeAakhkZ = iYeAakhkZ2;
                        }
                        if (i12 == lastIndex) {
                            break;
                        }
                        i12++;
                    }
                }
            } else {
                obj = null;
            }
            CuakH3s9 cuakH3s9 = (CuakH3s9) obj;
            int iYeAakhkZ3 = cuakH3s9 != null ? cuakH3s9.yeAakhkZ() : fxz8mb.AAnYcst.uYRSwDm(j10);
            if (!arrayList.isEmpty()) {
                Object obj4 = arrayList.get(0);
                int iSxIF4R1 = ((CuakH3s9) obj4).sxIF4R1();
                int lastIndex2 = CollectionsKt.getLastIndex(arrayList);
                if (1 <= lastIndex2) {
                    while (true) {
                        Object obj5 = arrayList.get(i11);
                        int iSxIF4R2 = ((CuakH3s9) obj5).sxIF4R1();
                        if (iSxIF4R1 < iSxIF4R2) {
                            obj4 = obj5;
                            iSxIF4R1 = iSxIF4R2;
                        }
                        if (i11 == lastIndex2) {
                            break;
                        }
                        i11++;
                    }
                }
                obj2 = obj4;
            }
            CuakH3s9 cuakH3s10 = (CuakH3s9) obj2;
            return QLaNltKD.fJF5ikJ(qLaNltKD, iYeAakhkZ3, cuakH3s10 != null ? cuakH3s10.sxIF4R1() : fxz8mb.AAnYcst.uTIfLNK0(j10), null, new MY3jR(arrayList), 4, null);
        }
    }

    public static final Function2 aXYSYCVY(QwG7ExJ qwG7ExJ) {
        return (Function2) qwG7ExJ.getValue();
    }

    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1177876616);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1177876616, i12, -1, "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:464)");
            }
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            int i14 = ((i12 >> 3) & 14) | 384 | ((i12 << 3) & 112);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            int i15 = ((i14 << 6) & 896) | 6;
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, xbU7b, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            function2.invoke(sFMiYaMK94T, Integer.valueOf((i15 >> 6) & 14));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(jqavh, function2, i10, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:59:0x013e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146  */
    /* JADX WARN: Code duplicated, block: B:64:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:69:0x015d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017a  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void eszJ2B0a(Function0 function0, JQAVH jqavh, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        JQAVH jqavh2;
        int i13;
        View view;
        fxz8mb.LNd998w lNd998w;
        fxz8mb.AXWzg4r aXWzg4r;
        androidx.compose.runtime.O5Z56VT6 o5z56vt6ZDWsfFRp;
        QwG7ExJ qwG7ExJJAM6dcNA;
        UUID uuid;
        boolean zMTWLV;
        JQAVH jqavh3;
        fxz8mb.AXWzg4r aXWzg4r2;
        Object obj;
        Lx1jI lx1jI;
        boolean zANB31q;
        Object objSgXstV;
        boolean z10;
        boolean z11;
        boolean zMTWLV2;
        Object objSgXstV2;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2032877254);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh2 = new JQAVH(false, false, false, 7, (DefaultConstructorMarker) null);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2032877254, i12, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
                }
                view = (View) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                aXWzg4r = (fxz8mb.AXWzg4r) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
                o5z56vt6ZDWsfFRp = androidx.compose.runtime.Lx1jI.zDWsfFRp(sFMiYaMK94T, 0);
                qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function2, sFMiYaMK94T, (i12 >> 6) & 14);
                uuid = (UUID) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(new Object[0], null, null, N1vNRFSd.INSTANCE, sFMiYaMK94T, 3072, 6);
                zMTWLV = sFMiYaMK94T.mTWLV(view) | sFMiYaMK94T.mTWLV(lNd998w);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (!zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    jqavh3 = jqavh2;
                    aXWzg4r2 = aXWzg4r;
                    Lx1jI lx1jI2 = new Lx1jI(function0, jqavh3, view, aXWzg4r2, lNd998w, uuid);
                    lx1jI2.oZ7qYn(o5z56vt6ZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(488261145, true, new LNd998w(qwG7ExJJAM6dcNA)));
                    sFMiYaMK94T.z3luKc(lx1jI2);
                    obj = lx1jI2;
                } else {
                    obj = objSgXstV3;
                    aXWzg4r2 = aXWzg4r;
                    jqavh3 = jqavh2;
                }
                lx1jI = (Lx1jI) obj;
                zANB31q = sFMiYaMK94T.aNB31q(lx1jI);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(lx1jI);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                CWlPQz9u.eLbhX59K(lx1jI, (Function1) objSgXstV, sFMiYaMK94T, 0);
                boolean zANB31q2 = sFMiYaMK94T.aNB31q(lx1jI);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z12 = zANB31q2 | z10;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV2 = z12 | z11 | sFMiYaMK94T.mTWLV(aXWzg4r2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new C0557AAnYcst(lx1jI, function0, jqavh3, aXWzg4r2);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                CWlPQz9u.rjljd6i((Function0) objSgXstV2, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(function0, jqavh3, function2, i10, i11));
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(function2)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i12 & 147) == 146) {
            if (i14 != 0) {
                jqavh2 = new JQAVH(false, false, false, 7, (DefaultConstructorMarker) null);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2032877254, i12, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
            }
            view = (View) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            aXWzg4r = (fxz8mb.AXWzg4r) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
            o5z56vt6ZDWsfFRp = androidx.compose.runtime.Lx1jI.zDWsfFRp(sFMiYaMK94T, 0);
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function2, sFMiYaMK94T, (i12 >> 6) & 14);
            uuid = (UUID) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(new Object[0], null, null, N1vNRFSd.INSTANCE, sFMiYaMK94T, 3072, 6);
            zMTWLV = sFMiYaMK94T.mTWLV(view) | sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                jqavh3 = jqavh2;
                aXWzg4r2 = aXWzg4r;
                Lx1jI lx1jI3 = new Lx1jI(function0, jqavh3, view, aXWzg4r2, lNd998w, uuid);
                lx1jI3.oZ7qYn(o5z56vt6ZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(488261145, true, new LNd998w(qwG7ExJJAM6dcNA)));
                sFMiYaMK94T.z3luKc(lx1jI3);
                obj = lx1jI3;
            } else {
                jqavh3 = jqavh2;
                aXWzg4r2 = aXWzg4r;
                Lx1jI lx1jI4 = new Lx1jI(function0, jqavh3, view, aXWzg4r2, lNd998w, uuid);
                lx1jI4.oZ7qYn(o5z56vt6ZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(488261145, true, new LNd998w(qwG7ExJJAM6dcNA)));
                sFMiYaMK94T.z3luKc(lx1jI4);
                obj = lx1jI4;
            }
            lx1jI = (Lx1jI) obj;
            zANB31q = sFMiYaMK94T.aNB31q(lx1jI);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV = new MY3jR(lx1jI);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(lx1jI);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            CWlPQz9u.eLbhX59K(lx1jI, (Function1) objSgXstV, sFMiYaMK94T, 0);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(lx1jI);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z13 = zANB31q3 | z10;
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMTWLV2 = z13 | z11 | sFMiYaMK94T.mTWLV(aXWzg4r2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV2 = new C0557AAnYcst(lx1jI, function0, jqavh3, aXWzg4r2);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new C0557AAnYcst(lx1jI, function0, jqavh3, aXWzg4r2);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            CWlPQz9u.rjljd6i((Function0) objSgXstV2, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i14 != 0) {
                jqavh2 = new JQAVH(false, false, false, 7, (DefaultConstructorMarker) null);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2032877254, i12, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
            }
            view = (View) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            aXWzg4r = (fxz8mb.AXWzg4r) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
            o5z56vt6ZDWsfFRp = androidx.compose.runtime.Lx1jI.zDWsfFRp(sFMiYaMK94T, 0);
            qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function2, sFMiYaMK94T, (i12 >> 6) & 14);
            uuid = (UUID) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(new Object[0], null, null, N1vNRFSd.INSTANCE, sFMiYaMK94T, 3072, 6);
            zMTWLV = sFMiYaMK94T.mTWLV(view) | sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                jqavh3 = jqavh2;
                aXWzg4r2 = aXWzg4r;
                Lx1jI lx1jI5 = new Lx1jI(function0, jqavh3, view, aXWzg4r2, lNd998w, uuid);
                lx1jI5.oZ7qYn(o5z56vt6ZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(488261145, true, new LNd998w(qwG7ExJJAM6dcNA)));
                sFMiYaMK94T.z3luKc(lx1jI5);
                obj = lx1jI5;
            } else {
                jqavh3 = jqavh2;
                aXWzg4r2 = aXWzg4r;
                Lx1jI lx1jI6 = new Lx1jI(function0, jqavh3, view, aXWzg4r2, lNd998w, uuid);
                lx1jI6.oZ7qYn(o5z56vt6ZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(488261145, true, new LNd998w(qwG7ExJJAM6dcNA)));
                sFMiYaMK94T.z3luKc(lx1jI6);
                obj = lx1jI6;
            }
            lx1jI = (Lx1jI) obj;
            zANB31q = sFMiYaMK94T.aNB31q(lx1jI);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV = new MY3jR(lx1jI);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(lx1jI);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            CWlPQz9u.eLbhX59K(lx1jI, (Function1) objSgXstV, sFMiYaMK94T, 0);
            boolean zANB31q4 = sFMiYaMK94T.aNB31q(lx1jI);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z14 = zANB31q4 | z10;
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMTWLV2 = z14 | z11 | sFMiYaMK94T.mTWLV(aXWzg4r2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV2 = new C0557AAnYcst(lx1jI, function0, jqavh3, aXWzg4r2);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new C0557AAnYcst(lx1jI, function0, jqavh3, aXWzg4r2);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            CWlPQz9u.rjljd6i((Function0) objSgXstV2, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(function0, jqavh3, function2, i10, i11));
        }
    }
}
