package L0;

import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_text_common.KsLopZ;
import com.google.android.gms.internal.mlkit_vision_text_common.LIN30P;
import com.google.android.gms.internal.mlkit_vision_text_common.O4802q;
import com.google.android.gms.internal.mlkit_vision_text_common.Pajtr;
import com.google.android.gms.internal.mlkit_vision_text_common.U9qpao;
import com.google.android.gms.internal.mlkit_vision_text_common.Wk92Wgca;
import com.google.android.gms.internal.mlkit_vision_text_common.XmPz73u;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends J0.N1vNRFSd implements K0.RFQ3AA8 {
    public final K0.LNd998w vskcqLTQ;

    public VI3TfJlk(LNd998w lNd998w, Executor executor, U9qpao u9qpao, K0.LNd998w lNd998w2) {
        super(lNd998w, executor);
        this.vskcqLTQ = lNd998w2;
        Pajtr pajtr = new Pajtr();
        pajtr.ivfTYNl(lNd998w2.zDWsfFRp() ? XmPz73u.TYPE_THICK : XmPz73u.TYPE_THIN);
        LIN30P lin30p = new LIN30P();
        KsLopZ ksLopZ = new KsLopZ();
        ksLopZ.eszJ2B0a(MY3jR.eszJ2B0a(lNd998w2.osx7Pl0E()));
        lin30p.ivfTYNl(ksLopZ.eLbhX59K());
        pajtr.oZ7qYn(lin30p.osx7Pl0E());
        u9qpao.zDWsfFRp(O4802q.osx7Pl0E(pajtr, 1), Wk92Wgca.ON_DEVICE_TEXT_CREATE);
    }

    @Override // K0.RFQ3AA8
    public final Task bzHsCEa(I0.MY3jR mY3jR) {
        return super.dUI84(mY3jR);
    }

    @Override // com.google.android.gms.common.api.XbU7b
    public final Feature[] eszJ2B0a() {
        return AAnYcst.eszJ2B0a(this.vskcqLTQ);
    }
}
