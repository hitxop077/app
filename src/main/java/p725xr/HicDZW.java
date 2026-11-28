package p725xr;

import p638us.N1vNRFSd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HicDZW {
    private N1vNRFSd curve;
    private GU39Hcg params;

    public abstract N1vNRFSd createCurve();

    public abstract GU39Hcg createParameters();

    public synchronized N1vNRFSd getCurve() {
        try {
            if (this.curve == null) {
                this.curve = createCurve();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.curve;
    }

    public synchronized GU39Hcg getParameters() {
        try {
            if (this.params == null) {
                this.params = createParameters();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.params;
    }
}
