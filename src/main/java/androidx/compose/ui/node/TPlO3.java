package androidx.compose.ui.node;

import androidx.compose.ui.focus.FocusTargetNode;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TPlO3 {
    public static final androidx.collection.Qq2TyU2J eszJ2B0a = androidx.collection.O0DWnU.aXYSYCVY();

    public static final void aXYSYCVY(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, int i10, int i11) {
        if (!(rfq3aa8 instanceof VVpVRy)) {
            eLbhX59K(rfq3aa8, i10 & rfq3aa8.lRish(), i11);
            return;
        }
        VVpVRy vVpVRy = (VVpVRy) rfq3aa8;
        eLbhX59K(rfq3aa8, vVpVRy.ygu2r() & i10, i11);
        int i12 = (~vVpVRy.ygu2r()) & i10;
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = vVpVRy.aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            aXYSYCVY(rfq3aa8AJzbOa5L, i12, i11);
        }
    }

    public static final int dUI84(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.lRish() != 0) {
            return rfq3aa8.lRish();
        }
        androidx.collection.Qq2TyU2J qq2TyU2J = eszJ2B0a;
        Object objAXYSYCVY = androidx.compose.ui.AAnYcst.aXYSYCVY(rfq3aa8);
        int iEszJ2B0a = qq2TyU2J.eszJ2B0a(objAXYSYCVY);
        if (iEszJ2B0a >= 0) {
            return qq2TyU2J.eLbhX59K[iEszJ2B0a];
        }
        int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(1);
        if (rfq3aa8 instanceof PGzD6265) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(2);
        }
        if (rfq3aa8 instanceof NUIvmoc) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(4);
        }
        if (rfq3aa8 instanceof OhhnIqrf) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(8);
        }
        if (rfq3aa8 instanceof Wg91SLQ) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(16);
        }
        if (rfq3aa8 instanceof androidx.compose.ui.modifier.GU39Hcg) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(32);
        }
        if (rfq3aa8 instanceof CPitRVD) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(64);
        }
        if (rfq3aa8 instanceof IMpOqqn) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(128);
        }
        if (rfq3aa8 instanceof AXWzg4r) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(256);
        }
        if (rfq3aa8 instanceof androidx.compose.ui.layout.N1vNRFSd) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
        if (rfq3aa8 instanceof FocusTargetNode) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        }
        if (rfq3aa8 instanceof androidx.compose.ui.focus.JmXmcSi) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(EmiUtil.EMI_PLAN_REQUEST_CODE);
        }
        if (rfq3aa8 instanceof androidx.compose.ui.focus.W7Cnq5) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(4096);
        }
        if (rfq3aa8 instanceof ye1h9u.N1vNRFSd) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(8192);
        }
        if (rfq3aa8 instanceof cx9d3.MY3jR) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        }
        if (rfq3aa8 instanceof GU39Hcg) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        }
        if (rfq3aa8 instanceof CpUzy) {
            iEszJ2B0a2 |= Db8eU7XV.eszJ2B0a(262144);
        }
        qq2TyU2J.jAM6dcNA(objAXYSYCVY, iEszJ2B0a2);
        return iEszJ2B0a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void eLbhX59K(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8, int i10, int i11) {
        if (i11 != 0 || rfq3aa8.dQccS3()) {
            if ((Db8eU7XV.eszJ2B0a(2) & i10) != 0 && (rfq3aa8 instanceof PGzD6265)) {
                GMtmhHQ.aXYSYCVY((PGzD6265) rfq3aa8);
                if (i11 == 2) {
                    Lx1jI.oZ7qYn(rfq3aa8, Db8eU7XV.eszJ2B0a(2)).um2Aw();
                }
            }
            if ((Db8eU7XV.eszJ2B0a(128) & i10) != 0 && (rfq3aa8 instanceof IMpOqqn) && i11 != 2) {
                Lx1jI.uTIfLNK0(rfq3aa8).jwHWK();
            }
            if ((Db8eU7XV.eszJ2B0a(256) & i10) != 0 && (rfq3aa8 instanceof AXWzg4r) && i11 != 2) {
                Lx1jI.uTIfLNK0(rfq3aa8).r5PETn();
            }
            if ((Db8eU7XV.eszJ2B0a(4) & i10) != 0 && (rfq3aa8 instanceof NUIvmoc)) {
                O5Z56VT6.eszJ2B0a((NUIvmoc) rfq3aa8);
            }
            if ((Db8eU7XV.eszJ2B0a(8) & i10) != 0 && (rfq3aa8 instanceof OhhnIqrf)) {
                MCUSO.aXYSYCVY((OhhnIqrf) rfq3aa8);
            }
            if ((Db8eU7XV.eszJ2B0a(64) & i10) != 0 && (rfq3aa8 instanceof CPitRVD)) {
                BcXKTU.eszJ2B0a((CPitRVD) rfq3aa8);
            }
            if ((Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN) & i10) != 0 && (rfq3aa8 instanceof FocusTargetNode) && i11 != 2) {
                androidx.compose.ui.focus.Qq2TyU2J.eLbhX59K((FocusTargetNode) rfq3aa8);
            }
            if ((Db8eU7XV.eszJ2B0a(EmiUtil.EMI_PLAN_REQUEST_CODE) & i10) != 0 && (rfq3aa8 instanceof androidx.compose.ui.focus.JmXmcSi)) {
                androidx.compose.ui.focus.JmXmcSi jmXmcSi = (androidx.compose.ui.focus.JmXmcSi) rfq3aa8;
                if (qLLw0g(jmXmcSi)) {
                    if (i11 == 2) {
                        zPJpxWz(jmXmcSi);
                    } else {
                        androidx.compose.ui.focus.Jg4Z0Io9.eszJ2B0a(jmXmcSi);
                    }
                }
            }
            if ((i10 & Db8eU7XV.eszJ2B0a(4096)) == 0 || !(rfq3aa8 instanceof androidx.compose.ui.focus.W7Cnq5)) {
                return;
            }
            androidx.compose.ui.focus.GU39Hcg.aXYSYCVY((androidx.compose.ui.focus.W7Cnq5) rfq3aa8);
        }
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if (!rfq3aa8.aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("autoInvalidateInsertedNode called on unattached node");
        }
        aXYSYCVY(rfq3aa8, -1, 1);
    }

    public static final void ivfTYNl(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if (!rfq3aa8.aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("autoInvalidateUpdatedNode called on unattached node");
        }
        aXYSYCVY(rfq3aa8, -1, 0);
    }

    public static final int oZ7qYn(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if (!(rfq3aa8 instanceof VVpVRy)) {
            return dUI84(rfq3aa8);
        }
        VVpVRy vVpVRy = (VVpVRy) rfq3aa8;
        int iYgu2r = vVpVRy.ygu2r();
        for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = vVpVRy.aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
            iYgu2r |= oZ7qYn(rfq3aa8AJzbOa5L);
        }
        return iYgu2r;
    }

    public static final int osx7Pl0E(androidx.compose.ui.JQAVH.AAnYcst aAnYcst) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(1);
        if (aAnYcst instanceof androidx.compose.ui.layout.AliKj1I) {
            iEszJ2B0a |= Db8eU7XV.eszJ2B0a(2);
        }
        if (aAnYcst instanceof androidx.compose.ui.draw.JQAVH) {
            iEszJ2B0a |= Db8eU7XV.eszJ2B0a(4);
        }
        if (aAnYcst instanceof androidx.compose.ui.semantics.Bv3FS) {
            iEszJ2B0a |= Db8eU7XV.eszJ2B0a(8);
        }
        if (aAnYcst instanceof androidx.compose.ui.input.pointer.Qq2TyU2J) {
            iEszJ2B0a |= Db8eU7XV.eszJ2B0a(16);
        }
        if ((aAnYcst instanceof androidx.compose.ui.modifier.LNd998w) || (aAnYcst instanceof androidx.compose.ui.modifier.JQAVH)) {
            iEszJ2B0a |= Db8eU7XV.eszJ2B0a(32);
        }
        if (aAnYcst instanceof androidx.compose.ui.layout.ZQB7k) {
            iEszJ2B0a |= Db8eU7XV.eszJ2B0a(256);
        }
        return aAnYcst instanceof androidx.compose.ui.layout.Db8eU7XV ? iEszJ2B0a | Db8eU7XV.eszJ2B0a(64) : iEszJ2B0a;
    }

    public static final boolean qLLw0g(androidx.compose.ui.focus.JmXmcSi jmXmcSi) {
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        n1vNRFSd.zDWsfFRp();
        jmXmcSi.tLvuDX9(n1vNRFSd);
        return n1vNRFSd.eLbhX59K();
    }

    public static final boolean rjljd6i(int i10) {
        return (i10 & Db8eU7XV.eszJ2B0a(128)) != 0;
    }

    public static final void zDWsfFRp(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        if (!rfq3aa8.aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("autoInvalidateRemovedNode called on unattached node");
        }
        aXYSYCVY(rfq3aa8, -1, 2);
    }

    public static final void zPJpxWz(androidx.compose.ui.focus.JmXmcSi jmXmcSi) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN);
        if (!jmXmcSi.wtGiK9b().aaT6EaG()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = jmXmcSi.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null) {
            Lx1jI.eLbhX59K(aAnYcst, jmXmcSi.wtGiK9b());
        } else {
            aAnYcst.eLbhX59K(rfq3aa8Fxjjp3L);
        }
        while (aAnYcst.eImdmIyv()) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8DUI84 = (androidx.compose.ui.JQAVH.RFQ3AA8) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
            if ((rfq3aa8DUI84.zY0gbzI() & iEszJ2B0a) == 0) {
                Lx1jI.eLbhX59K(aAnYcst, rfq3aa8DUI84);
            } else {
                while (rfq3aa8DUI84 != null) {
                    if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0) {
                        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = null;
                        while (rfq3aa8DUI84 != null) {
                            if (rfq3aa8DUI84 instanceof FocusTargetNode) {
                                androidx.compose.ui.focus.Qq2TyU2J.eLbhX59K((FocusTargetNode) rfq3aa8DUI84);
                            } else if ((rfq3aa8DUI84.lRish() & iEszJ2B0a) != 0 && (rfq3aa8DUI84 instanceof VVpVRy)) {
                                int i10 = 0;
                                for (androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((VVpVRy) rfq3aa8DUI84).aJzbOa5L(); rfq3aa8AJzbOa5L != null; rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L()) {
                                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            rfq3aa8DUI84 = rfq3aa8AJzbOa5L;
                                        } else {
                                            if (aAnYcst2 == null) {
                                                aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                            }
                                            if (rfq3aa8DUI84 != null) {
                                                aAnYcst2.eLbhX59K(rfq3aa8DUI84);
                                                rfq3aa8DUI84 = null;
                                            }
                                            aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            rfq3aa8DUI84 = Lx1jI.dUI84(aAnYcst2);
                        }
                        break;
                    }
                    rfq3aa8DUI84 = rfq3aa8DUI84.fxjjp3L();
                }
            }
        }
    }
}
