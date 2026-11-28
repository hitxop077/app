package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.U080F;
import Qa.VI3TfJlk;
import Ta.AAnYcst;
import Ta.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends p269io.reactivex.rxjava3.internal.operators.observable.MY3jR {
    public final AAnYcst gmzPK;
    public final N1vNRFSd vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p269io.reactivex.rxjava3.internal.observers.MY3jR {
        public boolean dNE3s;
        public final N1vNRFSd fdmP9GD;
        public Object pz7TsV;
        public final AAnYcst vskcqLTQ;

        public MY3jR(VI3TfJlk vI3TfJlk, N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
            super(vI3TfJlk);
            this.fdmP9GD = n1vNRFSd;
            this.vskcqLTQ = aAnYcst;
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            if (this.zYD7SXW6) {
                return;
            }
            if (this.xINpNt2d != 0) {
                this.njNibPNp.onNext(obj);
                return;
            }
            try {
                Object objApply = this.fdmP9GD.apply(obj);
                if (this.dNE3s) {
                    boolean zEszJ2B0a = this.vskcqLTQ.eszJ2B0a(this.pz7TsV, objApply);
                    this.pz7TsV = objApply;
                    if (zEszJ2B0a) {
                        return;
                    }
                } else {
                    this.dNE3s = true;
                    this.pz7TsV = objApply;
                }
                this.njNibPNp.onNext(obj);
            } catch (Throwable th2) {
                zDWsfFRp(th2);
            }
        }

        @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
        public Object poll() {
            while (true) {
                Object objPoll = this.gmzPK.poll();
                if (objPoll == null) {
                    return null;
                }
                Object objApply = this.fdmP9GD.apply(objPoll);
                if (!this.dNE3s) {
                    this.dNE3s = true;
                    this.pz7TsV = objApply;
                    return objPoll;
                }
                if (!this.vskcqLTQ.eszJ2B0a(this.pz7TsV, objApply)) {
                    this.pz7TsV = objApply;
                    return objPoll;
                }
                this.pz7TsV = objApply;
            }
        }

        @Override // p269io.reactivex.rxjava3.operators.AAnYcst
        public int requestFusion(int i10) {
            return ivfTYNl(i10);
        }
    }

    public LNd998w(U080F u080f, N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        super(u080f);
        this.vo5p9AUA = n1vNRFSd;
        this.gmzPK = aAnYcst;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        this.njNibPNp.eszJ2B0a(new MY3jR(vI3TfJlk, this.vo5p9AUA, this.gmzPK));
    }
}
