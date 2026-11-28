package com.paytm.android.chat.usecase.channel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public Lx1jI(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static MessagePreviewUseCaseImpl eLbhX59K(com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, p126e3.LNd998w lNd998w) {
        return new MessagePreviewUseCaseImpl(mY3jR, lNd998w);
    }

    public static Lx1jI eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new Lx1jI(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MessagePreviewUseCaseImpl get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.aXYSYCVY.get(), (p126e3.LNd998w) this.eLbhX59K.get());
    }
}
