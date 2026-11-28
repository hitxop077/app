package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f extends Kuh1mAB7 {
    @Override // nuw20tz.Kuh1mAB7
    public void q1ORKN(androidx.camera.core.LNd998w lNd998w) {
        z4yzqcs.SFMiYa.zPJpxWz(ivfTYNl(lNd998w), new MY3jR(lNd998w), dqrdahh.MY3jR.eszJ2B0a());
    }

    @Override // nuw20tz.Kuh1mAB7
    public androidx.camera.core.LNd998w zDWsfFRp(androidx.camera.core.impl.IGmZk iGmZk) {
        return iGmZk.eLbhX59K();
    }

    @Override // nuw20tz.Kuh1mAB7
    public void osx7Pl0E() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ androidx.camera.core.LNd998w eszJ2B0a;

        public MY3jR(androidx.camera.core.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            this.eszJ2B0a.close();
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
