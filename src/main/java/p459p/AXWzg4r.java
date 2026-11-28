package p459p;

import a4dh7ol.HicDZW;
import com.google.android.gms.common.api.MY3jR;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.icing.AAnYcst;
import com.google.android.gms.internal.icing.XbU7b;
import f5zilcb.VVpVRy;
import jcwfs78.JmXmcSi;
import jcwfs78.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AXWzg4r extends JmXmcSi implements LNd998w {
    public HicDZW zDWsfFRp;

    public AXWzg4r() {
        super(null, false, 9004);
    }

    @Override // jcwfs78.LNd998w
    public final void aXYSYCVY(Status status) {
        VVpVRy.aXYSYCVY(!status.zlPyDfl(), "Failed result must not be success.");
        String strEgsKh = status.egsKh();
        if (strEgsKh == null) {
            strEgsKh = "";
        }
        this.zDWsfFRp.aXYSYCVY(N1vNRFSd.eszJ2B0a(status, strEgsKh));
    }

    @Override // jcwfs78.LNd998w
    public final /* bridge */ /* synthetic */ void eszJ2B0a(Object obj) {
        Status status = (Status) obj;
        if (status.zlPyDfl()) {
            this.zDWsfFRp.eLbhX59K(null);
        } else {
            this.zDWsfFRp.aXYSYCVY(N1vNRFSd.eszJ2B0a(status, "User Action indexing error, please try again."));
        }
    }

    public abstract void oZ7qYn(AAnYcst aAnYcst);

    @Override // jcwfs78.JmXmcSi
    public final /* bridge */ /* synthetic */ void zDWsfFRp(MY3jR.AAnYcst aAnYcst, HicDZW hicDZW) {
        this.zDWsfFRp = hicDZW;
        oZ7qYn((AAnYcst) ((XbU7b) aAnYcst).ceTXybVl());
    }
}
