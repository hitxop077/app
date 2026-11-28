package androidx.compose.ui.semantics;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.EY5bX;
import androidx.compose.ui.node.OhhnIqrf;
import androidx.compose.ui.node.VX4rr;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.InstantKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {
    /* JADX WARN: Code duplicated, block: B:38:0x007e A[LOOP:0: B:5:0x0016->B:38:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0083 A[EDGE_INSN: B:43:0x0083->B:39:0x0083 BREAK  A[LOOP:0: B:5:0x0016->B:38:0x007e], SYNTHETIC] */
    public static final OhhnIqrf dUI84(EY5bX eY5bX) {
        VX4rr vX4rrE13FQ6 = eY5bX.e13FQ6();
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(8);
        Object obj = null;
        if ((vX4rrE13FQ6.rjljd6i() & iEszJ2B0a) != 0) {
            loop0: for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = vX4rrE13FQ6.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                if ((rfq3aa8QLLw0g.lRish() & iEszJ2B0a) == 0) {
                    if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) != 0) {
                        break;
                        break;
                    }
                } else {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8QLLw0g;
                    androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
                    while (rfq3aa8DUI84 != null) {
                        if (rfq3aa8DUI84 instanceof OhhnIqrf) {
                            if (((OhhnIqrf) rfq3aa8DUI84).bJd1xA()) {
                                obj = rfq3aa8DUI84;
                                break loop0;
                            }
                        } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                            int i10 = 0;
                            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                    } else {
                                        if (aAnYcst == null) {
                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                        }
                                        if (rfq3aa8DUI84 != null) {
                                            aAnYcst.eLbhX59K(rfq3aa8DUI84);
                                            rfq3aa8DUI84 = null;
                                        }
                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                    }
                    if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) != 0) {
                        break;
                    }
                }
            }
        }
        return (OhhnIqrf) obj;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[EDGE_INSN: B:41:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    public static final SFMiYa eszJ2B0a(EY5bX eY5bX, boolean z10) {
        VX4rr vX4rrE13FQ6 = eY5bX.e13FQ6();
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(8);
        Object obj = null;
        if ((vX4rrE13FQ6.rjljd6i() & iEszJ2B0a) != 0) {
            loop0: for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8QLLw0g = vX4rrE13FQ6.qLLw0g(); rfq3aa8QLLw0g != null; rfq3aa8QLLw0g = rfq3aa8QLLw0g.fxjjp3L()) {
                if ((rfq3aa8QLLw0g.lRish() & iEszJ2B0a) == 0) {
                    if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) != 0) {
                        break;
                        break;
                    }
                } else {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = rfq3aa8QLLw0g;
                    androidx.compose.runtime.collection.AAnYcst aAnYcst = null;
                    while (rfq3aa8DUI84 != null) {
                        if (rfq3aa8DUI84 instanceof OhhnIqrf) {
                            obj = rfq3aa8DUI84;
                            break loop0;
                        }
                        if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                            int i10 = 0;
                            for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                    } else {
                                        if (aAnYcst == null) {
                                            aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                        }
                                        if (rfq3aa8DUI84 != null) {
                                            aAnYcst.eLbhX59K(rfq3aa8DUI84);
                                            rfq3aa8DUI84 = null;
                                        }
                                        aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        rfq3aa8DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
                    }
                    if ((rfq3aa8QLLw0g.zY0gbzI() & iEszJ2B0a) != 0) {
                        break;
                    }
                }
            }
        }
        Intrinsics.checkNotNull(obj);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8WtGiK9b = ((OhhnIqrf) obj).wtGiK9b();
        JQAVH jqavhMyMyVU = eY5bX.myMyVU();
        Intrinsics.checkNotNull(jqavhMyMyVU);
        return new SFMiYa(rfq3aa8WtGiK9b, z10, eY5bX, jqavhMyMyVU);
    }

    public static final int ivfTYNl(SFMiYa sFMiYa) {
        return sFMiYa.yxejkub() + 2000000000;
    }

    public static final W7Cnq5 oZ7qYn(SFMiYa sFMiYa) {
        return (W7Cnq5) Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), Gyx10a.eszJ2B0a.eImdmIyv());
    }

    public static final EY5bX osx7Pl0E(EY5bX eY5bX, Function1 function1) {
        for (EY5bX eY5bXRCZ0V = eY5bX.rCZ0V(); eY5bXRCZ0V != null; eY5bXRCZ0V = eY5bXRCZ0V.rCZ0V()) {
            if (((Boolean) function1.invoke(eY5bXRCZ0V)).booleanValue()) {
                return eY5bXRCZ0V;
            }
        }
        return null;
    }

    public static final int rjljd6i(SFMiYa sFMiYa) {
        return sFMiYa.yxejkub() + InstantKt.NANOS_PER_SECOND;
    }
}
