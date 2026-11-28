package pdtz1zs;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w extends com.google.android.gms.common.api.LNd998w {
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR uTIfLNK0;
    public static final com.google.android.gms.common.api.MY3jR uYRSwDm;
    public VirtualDisplay q1ORKN;
    public final mo6arccs.AAnYcst qLLw0g;

    static {
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        uTIfLNK0 = cWlPQz9u;
        uYRSwDm = new com.google.android.gms.common.api.MY3jR("CastRemoteDisplay.API", cWlPQz9u, mo6arccs.RFQ3AA8.zDWsfFRp);
    }

    public LNd998w(Context context) {
        super(context, uYRSwDm, com.google.android.gms.common.api.MY3jR.LNd998w.yxejkub, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
        this.qLLw0g = new mo6arccs.AAnYcst("CastRemoteDisplay");
    }

    public static /* bridge */ /* synthetic */ void ceTXybVl(LNd998w lNd998w) {
        VirtualDisplay virtualDisplay = lNd998w.q1ORKN;
        if (virtualDisplay != null) {
            if (virtualDisplay.getDisplay() != null) {
                mo6arccs.AAnYcst aAnYcst = lNd998w.qLLw0g;
                int displayId = lNd998w.q1ORKN.getDisplay().getDisplayId();
                StringBuilder sb2 = new StringBuilder(38);
                sb2.append("releasing virtual display: ");
                sb2.append(displayId);
                aAnYcst.eszJ2B0a(sb2.toString(), new Object[0]);
            }
            VirtualDisplay virtualDisplay2 = lNd998w.q1ORKN;
            if (virtualDisplay2 != null) {
                virtualDisplay2.release();
                lNd998w.q1ORKN = null;
            }
        }
    }

    public Task z3luKc() {
        return oyaOvpOs(jcwfs78.JmXmcSi.eLbhX59K().ivfTYNl(8402).aXYSYCVY(new jcwfs78.Gyx10a() { // from class: pdtz1zs.YcaGN
            @Override // jcwfs78.Gyx10a
            public final void accept(Object obj, Object obj2) {
                ((dklu2j7.RkdvoZ) ((dklu2j7.XR9Xco) obj).ceTXybVl()).mnnFu(new BgOcqi(this.eszJ2B0a, (a4dh7ol.HicDZW) obj2));
            }
        }).eszJ2B0a());
    }
}
