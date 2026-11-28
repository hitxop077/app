package pdtz1zs;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BgOcqi extends Lx1jI {
    public final /* synthetic */ a4dh7ol.HicDZW njNibPNp;
    public final /* synthetic */ LNd998w vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgOcqi(LNd998w lNd998w, a4dh7ol.HicDZW hicDZW) {
        super(null);
        this.vo5p9AUA = lNd998w;
        this.njNibPNp = hicDZW;
    }

    @Override // dklu2j7.LksRT6
    public final void rtsRj(int i10) {
        this.vo5p9AUA.qLLw0g.eszJ2B0a("onError: %d", Integer.valueOf(i10));
        LNd998w.ceTXybVl(this.vo5p9AUA);
        jcwfs78.Jg4Z0Io9.eszJ2B0a(Status.pz7TsV, this.njNibPNp);
    }

    @Override // dklu2j7.LksRT6
    public final void zDWsfFRp() {
        this.vo5p9AUA.qLLw0g.eszJ2B0a("onDisconnected", new Object[0]);
        LNd998w.ceTXybVl(this.vo5p9AUA);
        jcwfs78.Jg4Z0Io9.eszJ2B0a(Status.fdmP9GD, this.njNibPNp);
    }
}
