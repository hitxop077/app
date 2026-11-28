package v6dkvj;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 extends MY3jR {
    public final /* synthetic */ xfksue.MY3jR gmzPK;
    public final /* synthetic */ AtomicReference njNibPNp;
    public final /* synthetic */ a4dh7ol.HicDZW vo5p9AUA;
    public final /* synthetic */ JmXmcSi zYD7SXW6;

    public O5Z56VT6(JmXmcSi jmXmcSi, AtomicReference atomicReference, a4dh7ol.HicDZW hicDZW, xfksue.MY3jR mY3jR) {
        this.zYD7SXW6 = jmXmcSi;
        this.njNibPNp = atomicReference;
        this.vo5p9AUA = hicDZW;
        this.gmzPK = mY3jR;
    }

    @Override // v6dkvj.MY3jR, v6dkvj.W7Cnq5
    public final void pGHyP(Status status, ModuleInstallResponse moduleInstallResponse) {
        if (moduleInstallResponse != null) {
            this.njNibPNp.set(moduleInstallResponse);
        }
        jcwfs78.Jg4Z0Io9.eLbhX59K(status, null, this.vo5p9AUA);
        if (!status.zlPyDfl() || (moduleInstallResponse != null && moduleInstallResponse.yxejkub())) {
            this.zYD7SXW6.jAM6dcNA(jcwfs78.Bv3FS.eLbhX59K(this.gmzPK, xfksue.MY3jR.class.getSimpleName()), 27306);
        }
    }
}
