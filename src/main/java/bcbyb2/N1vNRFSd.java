package bcbyb2;

import com.google.android.gms.internal.measurement.Rr0KE3Nx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends AAnYcst {
    public com.google.android.gms.internal.measurement.EmRtIy dUI84;
    public final /* synthetic */ ZM7caB oZ7qYn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(ZM7caB zM7caB, String str, int i10, com.google.android.gms.internal.measurement.EmRtIy emRtIy) {
        super(str, i10);
        this.oZ7qYn = zM7caB;
        this.dUI84 = emRtIy;
    }

    @Override // bcbyb2.AAnYcst
    public final int eszJ2B0a() {
        return this.dUI84.zPJpxWz();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean qLLw0g(Long l10, Long l11, com.google.android.gms.internal.measurement.C5n1dZn c5n1dZn, boolean z10) {
        byte b10 = Rr0KE3Nx.eszJ2B0a() && this.oZ7qYn.eLbhX59K().egsKh(this.eszJ2B0a, Qq2TyU2J.ajI4U);
        boolean zD3penA = this.dUI84.d3penA();
        boolean zF4bPf = this.dUI84.f4bPf();
        boolean zMyMyVU = this.dUI84.myMyVU();
        byte b11 = zD3penA || zF4bPf || zMyMyVU;
        Boolean boolZDWsfFRp = null;
        boolZDWsfFRp = null;
        boolZDWsfFRp = null;
        boolZDWsfFRp = null;
        boolZDWsfFRp = null;
        if (z10 && b11 != true) {
            this.oZ7qYn.dUI84().ceTXybVl().eLbhX59K("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.aXYSYCVY), this.dUI84.sgXstV() ? Integer.valueOf(this.dUI84.zPJpxWz()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.ZwLPSrZ zwLPSrZGA0EO = this.dUI84.gA0EO();
        boolean zF4bPf2 = zwLPSrZGA0EO.f4bPf();
        if (c5n1dZn.jNLC3lHE()) {
            if (zwLPSrZGA0EO.sgXstV()) {
                boolZDWsfFRp = AAnYcst.zDWsfFRp(AAnYcst.eLbhX59K(c5n1dZn.ydGaB1bU(), zwLPSrZGA0EO.z3luKc()), zF4bPf2);
            } else {
                this.oZ7qYn.dUI84().d3penA().aXYSYCVY("No number filter for long property. property", this.oZ7qYn.ivfTYNl().dUI84(c5n1dZn.hOK23P5()));
            }
        } else if (c5n1dZn.gOqrBax()) {
            if (zwLPSrZGA0EO.sgXstV()) {
                boolZDWsfFRp = AAnYcst.zDWsfFRp(AAnYcst.aXYSYCVY(c5n1dZn.jdF33N(), zwLPSrZGA0EO.z3luKc()), zF4bPf2);
            } else {
                this.oZ7qYn.dUI84().d3penA().aXYSYCVY("No number filter for double property. property", this.oZ7qYn.ivfTYNl().dUI84(c5n1dZn.hOK23P5()));
            }
        } else if (!c5n1dZn.wZvYQ()) {
            this.oZ7qYn.dUI84().d3penA().aXYSYCVY("User property has no value, property", this.oZ7qYn.ivfTYNl().dUI84(c5n1dZn.hOK23P5()));
        } else if (zwLPSrZGA0EO.aNB31q()) {
            boolZDWsfFRp = AAnYcst.zDWsfFRp(AAnYcst.dUI84(c5n1dZn.yiLiUsMh(), zwLPSrZGA0EO.ceTXybVl(), this.oZ7qYn.dUI84()), zF4bPf2);
        } else if (!zwLPSrZGA0EO.sgXstV()) {
            this.oZ7qYn.dUI84().d3penA().aXYSYCVY("No string or number filter defined. property", this.oZ7qYn.ivfTYNl().dUI84(c5n1dZn.hOK23P5()));
        } else if (A7mylo.baBvqf(c5n1dZn.yiLiUsMh())) {
            boolZDWsfFRp = AAnYcst.zDWsfFRp(AAnYcst.ivfTYNl(c5n1dZn.yiLiUsMh(), zwLPSrZGA0EO.z3luKc()), zF4bPf2);
        } else {
            this.oZ7qYn.dUI84().d3penA().eLbhX59K("Invalid user property value for Numeric number filter. property, value", this.oZ7qYn.ivfTYNl().dUI84(c5n1dZn.hOK23P5()), c5n1dZn.yiLiUsMh());
        }
        this.oZ7qYn.dUI84().ceTXybVl().aXYSYCVY("Property filter result", boolZDWsfFRp == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : boolZDWsfFRp);
        if (boolZDWsfFRp == null) {
            return false;
        }
        this.eLbhX59K = Boolean.TRUE;
        if (zMyMyVU && !boolZDWsfFRp.booleanValue()) {
            return true;
        }
        if (!z10 || this.dUI84.d3penA()) {
            this.zDWsfFRp = boolZDWsfFRp;
        }
        if (boolZDWsfFRp.booleanValue() && b11 != false && c5n1dZn.kOOHmYh()) {
            long jSVizei = c5n1dZn.sVizei();
            if (l10 != null) {
                jSVizei = l10.longValue();
            }
            if (b10 != false && this.dUI84.d3penA() && !this.dUI84.f4bPf() && l11 != null) {
                jSVizei = l11.longValue();
            }
            if (this.dUI84.f4bPf()) {
                this.osx7Pl0E = Long.valueOf(jSVizei);
            } else {
                this.ivfTYNl = Long.valueOf(jSVizei);
            }
        }
        return true;
    }

    @Override // bcbyb2.AAnYcst
    public final boolean rjljd6i() {
        return false;
    }

    @Override // bcbyb2.AAnYcst
    public final boolean zPJpxWz() {
        return true;
    }
}
