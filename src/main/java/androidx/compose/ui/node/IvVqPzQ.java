package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IvVqPzQ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final CpUzy aXYSYCVY(CpUzy cpUzy) {
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(262144);
        if (!cpUzy.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = cpUzy.wtGiK9b().rOicYIrx();
        EY5bX eY5bXUTIfLNK0 = Lx1jI.uTIfLNK0(cpUzy);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8ROicYIrx;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof CpUzy) {
                                CpUzy cpUzy2 = (CpUzy) DUI84;
                                if (Intrinsics.areEqual(cpUzy.xAepMXB(), cpUzy2.xAepMXB()) && androidx.compose.ui.AAnYcst.eszJ2B0a(cpUzy, cpUzy2)) {
                                    return cpUzy2;
                                }
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final void eLbhX59K(JQAVH jqavh, Object obj, Function1 function1) {
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(262144);
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = jqavh.wtGiK9b().rOicYIrx();
        EY5bX eY5bXUTIfLNK0 = Lx1jI.uTIfLNK0(jqavh);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8ROicYIrx;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof CpUzy) {
                                CpUzy cpUzy = (CpUzy) DUI84;
                                if (!(Intrinsics.areEqual(obj, cpUzy.xAepMXB()) ? ((Boolean) function1.invoke(cpUzy)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((DUI84.lRish() & iEszJ2B0a) != 0) && (DUI84 instanceof VVpVRy)) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                    int i10 = 0;
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                    while (rfq3aa8AJzbOa5L != null) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i10++;
                                            aAnYcst = aAnYcst;
                                            if (i10 == 1) {
                                                DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst == 0) {
                                                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (DUI84 != 0) {
                                                    aAnYcst.eLbhX59K(DUI84);
                                                    DUI84 = 0;
                                                }
                                                aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                            }
                                        }
                                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                        DUI84 = DUI84;
                                        aAnYcst = aAnYcst;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            DUI84 = Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final CpUzy eszJ2B0a(JQAVH jqavh, Object obj) {
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(262144);
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = jqavh.wtGiK9b().rOicYIrx();
        EY5bX eY5bXUTIfLNK0 = Lx1jI.uTIfLNK0(jqavh);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8ROicYIrx;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            if (DUI84 instanceof CpUzy) {
                                CpUzy cpUzy = (CpUzy) DUI84;
                                if (Intrinsics.areEqual(obj, cpUzy.xAepMXB())) {
                                    return cpUzy;
                                }
                            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                int i10 = 0;
                                DUI84 = DUI84;
                                aAnYcst = aAnYcst;
                                while (rfq3aa8AJzbOa5L != null) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        aAnYcst = aAnYcst;
                                        if (i10 == 1) {
                                            DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst == 0) {
                                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (DUI84 != 0) {
                                                aAnYcst.eLbhX59K(DUI84);
                                                DUI84 = 0;
                                            }
                                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                }
                                if (i10 == 1) {
                                }
                            }
                            DUI84 = Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static final void ivfTYNl(JQAVH jqavh, Object obj, Function1 function1) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(262144);
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = jqavh.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            Lx1jI.eLbhX59K(aAnYcst, jqavh.wtGiK9b());
        } else {
            aAnYcst.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
            if ((rfq3aa8.zY0gbzI() & iEszJ2B0a) != 0) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L2 = rfq3aa8;
                while (true) {
                    if (rfq3aa8Fxjjp3L2 != null) {
                        if ((rfq3aa8Fxjjp3L2.lRish() & iEszJ2B0a) != 0) {
                            ?? DUI84 = rfq3aa8Fxjjp3L2;
                            ?? aAnYcst2 = 0;
                            while (DUI84 != 0) {
                                if (DUI84 instanceof CpUzy) {
                                    CpUzy cpUzy = (CpUzy) DUI84;
                                    ANa7XE aNa7XE = Intrinsics.areEqual(obj, cpUzy.xAepMXB()) ? (ANa7XE) function1.invoke(cpUzy) : ANa7XE.ContinueTraversal;
                                    if (aNa7XE != ANa7XE.CancelTraversal) {
                                        if (aNa7XE == ANa7XE.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                    int i10 = 0;
                                    DUI84 = DUI84;
                                    aAnYcst2 = aAnYcst2;
                                    while (rfq3aa8AJzbOa5L != null) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i10++;
                                            aAnYcst2 = aAnYcst2;
                                            if (i10 == 1) {
                                                DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst2 == 0) {
                                                    aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (DUI84 != 0) {
                                                    aAnYcst2.eLbhX59K(DUI84);
                                                    DUI84 = 0;
                                                }
                                                aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L);
                                            }
                                        }
                                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                        DUI84 = DUI84;
                                        aAnYcst2 = aAnYcst2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                DUI84 = Lx1jI.dUI84(aAnYcst2);
                            }
                        }
                        rfq3aa8Fxjjp3L2 = rfq3aa8Fxjjp3L2.fxjjp3L();
                    }
                }
            }
            Lx1jI.eLbhX59K(aAnYcst, rfq3aa8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void osx7Pl0E(CpUzy cpUzy, Function1 function1) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(262144);
        if (!cpUzy.wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = cpUzy.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            Lx1jI.eLbhX59K(aAnYcst, cpUzy.wtGiK9b());
        } else {
            aAnYcst.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
            if ((rfq3aa8.zY0gbzI() & iEszJ2B0a) != 0) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L2 = rfq3aa8;
                while (true) {
                    if (rfq3aa8Fxjjp3L2 != null) {
                        if ((rfq3aa8Fxjjp3L2.lRish() & iEszJ2B0a) != 0) {
                            ?? DUI84 = rfq3aa8Fxjjp3L2;
                            ?? aAnYcst2 = 0;
                            while (DUI84 != 0) {
                                if (DUI84 instanceof CpUzy) {
                                    CpUzy cpUzy2 = (CpUzy) DUI84;
                                    ANa7XE aNa7XE = (Intrinsics.areEqual(cpUzy.xAepMXB(), cpUzy2.xAepMXB()) && androidx.compose.ui.AAnYcst.eszJ2B0a(cpUzy, cpUzy2)) ? (ANa7XE) function1.invoke(cpUzy2) : ANa7XE.ContinueTraversal;
                                    if (aNa7XE != ANa7XE.CancelTraversal) {
                                        if (aNa7XE == ANa7XE.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof VVpVRy)) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                    int i10 = 0;
                                    DUI84 = DUI84;
                                    aAnYcst2 = aAnYcst2;
                                    while (rfq3aa8AJzbOa5L != null) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i10++;
                                            aAnYcst2 = aAnYcst2;
                                            if (i10 == 1) {
                                                DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst2 == 0) {
                                                    aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (DUI84 != 0) {
                                                    aAnYcst2.eLbhX59K(DUI84);
                                                    DUI84 = 0;
                                                }
                                                aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L);
                                            }
                                        }
                                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                        DUI84 = DUI84;
                                        aAnYcst2 = aAnYcst2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                DUI84 = Lx1jI.dUI84(aAnYcst2);
                            }
                        }
                        rfq3aa8Fxjjp3L2 = rfq3aa8Fxjjp3L2.fxjjp3L();
                    }
                }
            }
            Lx1jI.eLbhX59K(aAnYcst, rfq3aa8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void zDWsfFRp(CpUzy cpUzy, Function1 function1) {
        VX4rr vX4rrE13FQ6;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(262144);
        if (!cpUzy.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8ROicYIrx = cpUzy.wtGiK9b().rOicYIrx();
        EY5bX eY5bXUTIfLNK0 = Lx1jI.uTIfLNK0(cpUzy);
        while (eY5bXUTIfLNK0 != null) {
            if ((eY5bXUTIfLNK0.e13FQ6().qLLw0g().zY0gbzI() & iEszJ2B0a) != 0) {
                while (rfq3aa8ROicYIrx != null) {
                    if ((rfq3aa8ROicYIrx.lRish() & iEszJ2B0a) != 0) {
                        ?? DUI84 = rfq3aa8ROicYIrx;
                        ?? aAnYcst = 0;
                        while (DUI84 != 0) {
                            boolean zBooleanValue = true;
                            if (DUI84 instanceof CpUzy) {
                                CpUzy cpUzy2 = (CpUzy) DUI84;
                                if (Intrinsics.areEqual(cpUzy.xAepMXB(), cpUzy2.xAepMXB()) && androidx.compose.ui.AAnYcst.eszJ2B0a(cpUzy, cpUzy2)) {
                                    zBooleanValue = ((Boolean) function1.invoke(cpUzy2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((DUI84.lRish() & iEszJ2B0a) != 0) && (DUI84 instanceof VVpVRy)) {
                                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) DUI84).aJzbOa5L();
                                    int i10 = 0;
                                    DUI84 = DUI84;
                                    aAnYcst = aAnYcst;
                                    while (rfq3aa8AJzbOa5L != null) {
                                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                            i10++;
                                            aAnYcst = aAnYcst;
                                            if (i10 == 1) {
                                                DUI84 = rfq3aa8AJzbOa5L;
                                            } else {
                                                if (aAnYcst == 0) {
                                                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                                }
                                                if (DUI84 != 0) {
                                                    aAnYcst.eLbhX59K(DUI84);
                                                    DUI84 = 0;
                                                }
                                                aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                                            }
                                        }
                                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                                        DUI84 = DUI84;
                                        aAnYcst = aAnYcst;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            DUI84 = Lx1jI.dUI84(aAnYcst);
                        }
                    }
                    rfq3aa8ROicYIrx = rfq3aa8ROicYIrx.rOicYIrx();
                }
            }
            eY5bXUTIfLNK0 = eY5bXUTIfLNK0.rCZ0V();
            rfq3aa8ROicYIrx = (eY5bXUTIfLNK0 == null || (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) == null) ? null : vX4rrE13FQ6.mTWLV();
        }
    }
}
