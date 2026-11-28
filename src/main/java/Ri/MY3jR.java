package Ri;

import androidx.lifecycle.N1vNRFSd;
import androidx.lifecycle.RkdvoZ;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements N1vNRFSd {
    public List gmzPK;
    public final String njNibPNp;
    public List vo5p9AUA;

    public MY3jR(String containerTempPluginProviderKey) {
        Intrinsics.checkNotNullParameter(containerTempPluginProviderKey, "containerTempPluginProviderKey");
        this.njNibPNp = containerTempPluginProviderKey;
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        this.vo5p9AUA = (List) aAnYcst.dUI84().get(containerTempPluginProviderKey);
        this.gmzPK = (List) aAnYcst.oZ7qYn().get(containerTempPluginProviderKey);
        aAnYcst.ivfTYNl(containerTempPluginProviderKey);
    }

    public final List aXYSYCVY() {
        return this.gmzPK;
    }

    public final List eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onPause(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPause(owner);
        List list = this.gmzPK;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                AAnYcst.eszJ2B0a.uYRSwDm(list);
            }
        }
        List list2 = this.vo5p9AUA;
        if (list2 != null) {
            List list3 = list2.isEmpty() ? null : list2;
            if (list3 != null) {
                AAnYcst.eszJ2B0a.q1ORKN(list3);
            }
        }
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onResume(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        List list = this.gmzPK;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                AAnYcst.eszJ2B0a.zPJpxWz(list);
            }
        }
        List list2 = this.vo5p9AUA;
        if (list2 != null) {
            List list3 = list2.isEmpty() ? null : list2;
            if (list3 != null) {
                AAnYcst.eszJ2B0a.rjljd6i(list3);
            }
        }
    }
}
