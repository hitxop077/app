package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.U080F;
import Qa.VI3TfJlk;
import Ta.N1vNRFSd;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg extends p269io.reactivex.rxjava3.internal.operators.observable.MY3jR {
    public final N1vNRFSd vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p269io.reactivex.rxjava3.internal.observers.MY3jR {
        public final N1vNRFSd fdmP9GD;

        public MY3jR(VI3TfJlk vI3TfJlk, N1vNRFSd n1vNRFSd) {
            super(vI3TfJlk);
            this.fdmP9GD = n1vNRFSd;
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            if (this.zYD7SXW6) {
                return;
            }
            if (this.xINpNt2d != 0) {
                this.njNibPNp.onNext(null);
                return;
            }
            try {
                Object objApply = this.fdmP9GD.apply(obj);
                Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                this.njNibPNp.onNext(objApply);
            } catch (Throwable th2) {
                zDWsfFRp(th2);
            }
        }

        @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
        public Object poll() {
            Object objPoll = this.gmzPK.poll();
            if (objPoll == null) {
                return null;
            }
            Object objApply = this.fdmP9GD.apply(objPoll);
            Objects.requireNonNull(objApply, "The mapper function returned a null value.");
            return objApply;
        }

        @Override // p269io.reactivex.rxjava3.operators.AAnYcst
        public int requestFusion(int i10) {
            return ivfTYNl(i10);
        }
    }

    public GU39Hcg(U080F u080f, N1vNRFSd n1vNRFSd) {
        super(u080f);
        this.vo5p9AUA = n1vNRFSd;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        this.njNibPNp.eszJ2B0a(new MY3jR(vI3TfJlk, this.vo5p9AUA));
    }
}
