package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class IGmZk extends GJpNs6 implements IMpOqqn {
    public final boolean gmzPK;

    public IGmZk(IDClkQ0 iDClkQ0) {
        super(true);
        ax4dV(iDClkQ0);
        this.gmzPK = ixFdeR();
    }

    @Override // kotlinx.coroutines.GJpNs6
    public boolean cn2fu() {
        return true;
    }

    @Override // kotlinx.coroutines.IMpOqqn
    public boolean eszJ2B0a(Throwable th2) {
        return aB0u11(new AliKj1I(th2, false, 2, null));
    }

    @Override // kotlinx.coroutines.GJpNs6
    public boolean gbFHS2() {
        return this.gmzPK;
    }

    @Override // kotlinx.coroutines.IMpOqqn
    public boolean ivfTYNl() {
        return aB0u11(Unit.INSTANCE);
    }

    public final boolean ixFdeR() {
        GJpNs6 gJpNs6OyaOvpOs;
        JmXmcSi jmXmcSiAjI4U = ajI4U();
        Jg4Z0Io9 jg4Z0Io9 = jmXmcSiAjI4U instanceof Jg4Z0Io9 ? (Jg4Z0Io9) jmXmcSiAjI4U : null;
        if (jg4Z0Io9 != null && (gJpNs6OyaOvpOs = jg4Z0Io9.oyaOvpOs()) != null) {
            while (!gJpNs6OyaOvpOs.gbFHS2()) {
                JmXmcSi jmXmcSiAjI4U2 = gJpNs6OyaOvpOs.ajI4U();
                Jg4Z0Io9 jg4Z0Io10 = jmXmcSiAjI4U2 instanceof Jg4Z0Io9 ? (Jg4Z0Io9) jmXmcSiAjI4U2 : null;
                if (jg4Z0Io10 == null || (gJpNs6OyaOvpOs = jg4Z0Io10.oyaOvpOs()) == null) {
                }
            }
            return true;
        }
        return false;
    }
}
