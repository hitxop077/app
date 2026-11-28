package pdtz1zs;

import com.google.android.gms.cast.CastRemoteDisplayLocalService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa implements Runnable {
    public final /* synthetic */ boolean njNibPNp;
    public final /* synthetic */ CastRemoteDisplayLocalService vo5p9AUA;

    public SFMiYa(CastRemoteDisplayLocalService castRemoteDisplayLocalService, boolean z10) {
        this.vo5p9AUA = castRemoteDisplayLocalService;
        this.njNibPNp = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.vo5p9AUA.q1ORKN(this.njNibPNp);
    }
}
