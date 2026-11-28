package Ga;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW extends VVpVRy {
    private volatile AAnYcst addressResolver;

    public HicDZW(Ia.VVpVRy vVpVRy) {
        super(vVpVRy);
    }

    public AAnYcst asAddressResolver() {
        AAnYcst jqavh;
        AAnYcst aAnYcst = this.addressResolver;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        synchronized (this) {
            try {
                jqavh = this.addressResolver;
                if (jqavh == null) {
                    jqavh = new JQAVH(executor(), this);
                    this.addressResolver = jqavh;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jqavh;
    }
}
