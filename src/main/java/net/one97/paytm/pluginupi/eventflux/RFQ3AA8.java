package net.one97.paytm.pluginupi.eventflux;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static /* synthetic */ void eLbhX59K(RFQ3AA8 rfq3aa8, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        rfq3aa8.aXYSYCVY(z10, z11);
    }

    public final void aXYSYCVY(boolean z10, boolean z11) {
        eszJ2B0a();
        GU39Hcg.njNibPNp.zPJpxWz(new UpiProfileEventFluxModel(new ProfileState.BankAccountAdded(z10, z11), true, null, null, 12, null));
    }

    public final void dUI84(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        eszJ2B0a();
        GU39Hcg.njNibPNp.zPJpxWz(new UpiProfileEventFluxModel(new ProfileState.MPinChange(true), true, accRefId, null, 8, null));
    }

    public final void eszJ2B0a() {
        GU39Hcg.njNibPNp.uTIfLNK0();
    }

    public final void ivfTYNl() {
        eszJ2B0a();
        GU39Hcg.njNibPNp.zPJpxWz(new UpiProfileEventFluxModel(new ProfileState.BankAccountRemoved(true), true, null, null, 12, null));
    }

    public final void oZ7qYn(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        eszJ2B0a();
        GU39Hcg.njNibPNp.zPJpxWz(new UpiProfileEventFluxModel(new ProfileState.MPinSet(true), true, accRefId, null, 8, null));
    }

    public final void osx7Pl0E() {
        eszJ2B0a();
        GU39Hcg.njNibPNp.zPJpxWz(new UpiProfileEventFluxModel(new ProfileState.ProfileDeactivated(true), true, null, null, 12, null));
    }

    public final void rjljd6i() {
        eszJ2B0a();
        GU39Hcg.njNibPNp.zPJpxWz(new UpiProfileEventFluxModel(new ProfileState.VpaUpdated(true), true, null, null, 12, null));
    }

    public final void zDWsfFRp() {
        eszJ2B0a();
        GU39Hcg.njNibPNp.zPJpxWz(new UpiProfileEventFluxModel(new ProfileState.DefaultAccountUpdated(true), true, null, null, 12, null));
    }
}
