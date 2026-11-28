package com.paytm.android.chat.di.modules;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements X9.N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public N1vNRFSd(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static com.paytm.android.chat.managers.syncing.LNd998w eLbhX59K(MY3jR mY3jR) {
        return (com.paytm.android.chat.managers.syncing.LNd998w) X9.HicDZW.ivfTYNl(mY3jR.zDWsfFRp());
    }

    public static N1vNRFSd eszJ2B0a(MY3jR mY3jR) {
        return new N1vNRFSd(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.chat.managers.syncing.LNd998w get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
