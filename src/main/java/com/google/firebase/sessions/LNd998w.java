package com.google.firebase.sessions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum LNd998w implements K.XbU7b {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);

    private final int number;

    LNd998w(int i10) {
        this.number = i10;
    }

    @Override // K.XbU7b
    public int getNumber() {
        return this.number;
    }
}
