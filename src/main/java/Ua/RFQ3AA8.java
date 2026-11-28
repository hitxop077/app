package Ua;

import Qa.AXWzg4r;
import Qa.JQAVH;
import Qa.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum RFQ3AA8 implements p269io.reactivex.rxjava3.operators.MY3jR {
    INSTANCE,
    NEVER;

    public static void complete(VI3TfJlk vI3TfJlk) {
        vI3TfJlk.onSubscribe(INSTANCE);
        vI3TfJlk.onComplete();
    }

    public static void error(Throwable th2, VI3TfJlk vI3TfJlk) {
        vI3TfJlk.onSubscribe(INSTANCE);
        vI3TfJlk.onError(th2);
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean isEmpty() {
        return true;
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public Object poll() {
        return null;
    }

    @Override // p269io.reactivex.rxjava3.operators.AAnYcst
    public int requestFusion(int i10) {
        return i10 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(JQAVH jqavh) {
        jqavh.onSubscribe(INSTANCE);
        jqavh.onComplete();
    }

    public static void error(Throwable th2, Qa.RFQ3AA8 rfq3aa8) {
        rfq3aa8.onSubscribe(INSTANCE);
        rfq3aa8.onError(th2);
    }

    public static void complete(Qa.RFQ3AA8 rfq3aa8) {
        rfq3aa8.onSubscribe(INSTANCE);
        rfq3aa8.onComplete();
    }

    public static void error(Throwable th2, AXWzg4r aXWzg4r) {
        aXWzg4r.onSubscribe(INSTANCE);
        aXWzg4r.onError(th2);
    }

    public static void error(Throwable th2, JQAVH jqavh) {
        jqavh.onSubscribe(INSTANCE);
        jqavh.onError(th2);
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public void clear() {
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
    }
}
