package com.google.android.gms.tasks;

import a4dh7ol.GU39Hcg;
import a4dh7ol.N1vNRFSd;
import a4dh7ol.RFQ3AA8;
import android.app.Activity;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Task<TResult> {
    public Task aXYSYCVY(Executor executor, N1vNRFSd n1vNRFSd) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    public Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract Task dUI84(Activity activity, OnSuccessListener onSuccessListener);

    public Task eLbhX59K(Executor executor, OnCompleteListener onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public Task eszJ2B0a(N1vNRFSd n1vNRFSd) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    public abstract Task ivfTYNl(OnFailureListener onFailureListener);

    public abstract boolean jAM6dcNA();

    public abstract boolean mTWLV();

    public abstract Task oZ7qYn(OnSuccessListener onSuccessListener);

    public abstract Task osx7Pl0E(Executor executor, OnFailureListener onFailureListener);

    public Task oyaOvpOs(Executor executor, GU39Hcg gU39Hcg) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public Task q1ORKN(Executor executor, RFQ3AA8 rfq3aa8) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public Task qLLw0g(Executor executor, RFQ3AA8 rfq3aa8) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public abstract boolean rJCQt16();

    public abstract Task rjljd6i(Executor executor, OnSuccessListener onSuccessListener);

    public Task rtsRj(GU39Hcg gU39Hcg) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public abstract Exception uTIfLNK0();

    public abstract Object uYRSwDm();

    public abstract Object yxejkub(Class cls);

    public abstract Task zDWsfFRp(Activity activity, OnFailureListener onFailureListener);

    public Task zPJpxWz(RFQ3AA8 rfq3aa8) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }
}
