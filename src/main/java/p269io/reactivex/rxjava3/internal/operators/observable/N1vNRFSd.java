package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.U080F;
import Qa.VI3TfJlk;
import Ta.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends p269io.reactivex.rxjava3.internal.operators.observable.MY3jR {
    public final W7Cnq5 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p269io.reactivex.rxjava3.internal.observers.MY3jR {
        public final W7Cnq5 fdmP9GD;

        public MY3jR(VI3TfJlk vI3TfJlk, W7Cnq5 w7Cnq5) {
            super(vI3TfJlk);
            this.fdmP9GD = w7Cnq5;
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            if (this.xINpNt2d != 0) {
                this.njNibPNp.onNext(null);
                return;
            }
            try {
                if (this.fdmP9GD.test(obj)) {
                    this.njNibPNp.onNext(obj);
                }
            } catch (Throwable th2) {
                zDWsfFRp(th2);
            }
        }

        @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
        public Object poll() {
            Object objPoll;
            do {
                objPoll = this.gmzPK.poll();
                if (objPoll == null) {
                    break;
                }
            } while (!this.fdmP9GD.test(objPoll));
            return objPoll;
        }

        @Override // p269io.reactivex.rxjava3.operators.AAnYcst
        public int requestFusion(int i10) {
            return ivfTYNl(i10);
        }
    }

    public N1vNRFSd(U080F u080f, W7Cnq5 w7Cnq5) {
        super(u080f);
        this.vo5p9AUA = w7Cnq5;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        this.njNibPNp.eszJ2B0a(new MY3jR(vI3TfJlk, this.vo5p9AUA));
    }
}
