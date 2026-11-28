package p269io.reactivex.rxjava3.internal.util;

import Qa.AXWzg4r;
import Qa.JQAVH;
import Qa.LNd998w;
import Qa.RFQ3AA8;
import Qa.VI3TfJlk;
import Za.MY3jR;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends AtomicReference {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean isTerminated() {
        return get() == N1vNRFSd.eszJ2B0a;
    }

    public Throwable terminate() {
        return N1vNRFSd.ivfTYNl(this);
    }

    public boolean tryAddThrowable(Throwable th2) {
        return N1vNRFSd.eszJ2B0a(this, th2);
    }

    public boolean tryAddThrowableOrReport(Throwable th2) {
        if (tryAddThrowable(th2)) {
            return true;
        }
        MY3jR.mTWLV(th2);
        return false;
    }

    public void tryTerminateAndReport() {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == N1vNRFSd.eszJ2B0a) {
            return;
        }
        MY3jR.mTWLV(thTerminate);
    }

    public void tryTerminateConsumer(ju.AAnYcst aAnYcst) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            aAnYcst.onComplete();
        } else if (thTerminate != N1vNRFSd.eszJ2B0a) {
            aAnYcst.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(VI3TfJlk vI3TfJlk) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            vI3TfJlk.onComplete();
        } else if (thTerminate != N1vNRFSd.eszJ2B0a) {
            vI3TfJlk.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(JQAVH jqavh) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            jqavh.onComplete();
        } else if (thTerminate != N1vNRFSd.eszJ2B0a) {
            jqavh.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(AXWzg4r aXWzg4r) {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == N1vNRFSd.eszJ2B0a) {
            return;
        }
        aXWzg4r.onError(thTerminate);
    }

    public void tryTerminateConsumer(RFQ3AA8 rfq3aa8) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            rfq3aa8.onComplete();
        } else if (thTerminate != N1vNRFSd.eszJ2B0a) {
            rfq3aa8.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(LNd998w lNd998w) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            lNd998w.onComplete();
        } else if (thTerminate != N1vNRFSd.eszJ2B0a) {
            lNd998w.onError(thTerminate);
        }
    }
}
