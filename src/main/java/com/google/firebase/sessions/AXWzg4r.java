package com.google.firebase.sessions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum AXWzg4r implements K.XbU7b {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);

    private final int number;

    AXWzg4r(int i10) {
        this.number = i10;
    }

    @Override // K.XbU7b
    public int getNumber() {
        return this.number;
    }
}
