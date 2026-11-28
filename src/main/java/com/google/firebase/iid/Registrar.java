package com.google.firebase.iid;

import N.JQAVH;
import O.Gyx10a;
import O.U080F;
import O.VI3TfJlk;
import R.GU39Hcg;
import a4dh7ol.Lx1jI;
import com.google.android.gms.tasks.Task;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p183g.W7Cnq5;
import p338l0.HicDZW;
import p489q.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Registrar implements ComponentRegistrar {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements P.MY3jR {
        public final FirebaseInstanceId eszJ2B0a;

        public MY3jR(FirebaseInstanceId firebaseInstanceId) {
            this.eszJ2B0a = firebaseInstanceId;
        }

        @Override // P.MY3jR
        public void aXYSYCVY(P.MY3jR.InterfaceC0151MY3jR interfaceC0151MY3jR) {
            this.eszJ2B0a.eszJ2B0a(interfaceC0151MY3jR);
        }

        @Override // P.MY3jR
        public Task eLbhX59K() {
            String strUTIfLNK0 = this.eszJ2B0a.uTIfLNK0();
            return strUTIfLNK0 != null ? Lx1jI.osx7Pl0E(strUTIfLNK0) : this.eszJ2B0a.rjljd6i().zPJpxWz(Gyx10a.eszJ2B0a);
        }

        @Override // P.MY3jR
        public String eszJ2B0a() {
            return this.eszJ2B0a.uTIfLNK0();
        }
    }

    public static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(LNd998w lNd998w) {
        return new FirebaseInstanceId((W7Cnq5) lNd998w.eszJ2B0a(W7Cnq5.class), lNd998w.dUI84(HicDZW.class), lNd998w.dUI84(JQAVH.class), (GU39Hcg) lNd998w.eszJ2B0a(GU39Hcg.class));
    }

    public static final /* synthetic */ P.MY3jR lambda$getComponents$1$Registrar(LNd998w lNd998w) {
        return new MY3jR((FirebaseInstanceId) lNd998w.eszJ2B0a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p489q.RFQ3AA8> getComponents() {
        return Arrays.asList(p489q.RFQ3AA8.eLbhX59K(FirebaseInstanceId.class).aXYSYCVY(p489q.Gyx10a.qLLw0g(W7Cnq5.class)).aXYSYCVY(p489q.Gyx10a.rjljd6i(HicDZW.class)).aXYSYCVY(p489q.Gyx10a.rjljd6i(JQAVH.class)).aXYSYCVY(p489q.Gyx10a.qLLw0g(GU39Hcg.class)).osx7Pl0E(U080F.eszJ2B0a).eLbhX59K().zDWsfFRp(), p489q.RFQ3AA8.eLbhX59K(P.MY3jR.class).aXYSYCVY(p489q.Gyx10a.qLLw0g(FirebaseInstanceId.class)).osx7Pl0E(VI3TfJlk.eszJ2B0a).zDWsfFRp(), p338l0.GU39Hcg.aXYSYCVY("fire-iid", "21.1.0"));
    }
}
