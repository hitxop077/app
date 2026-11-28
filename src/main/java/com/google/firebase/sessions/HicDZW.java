package com.google.firebase.sessions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum HicDZW implements K.XbU7b {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);

    private final int number;

    HicDZW(int i10) {
        this.number = i10;
    }

    @Override // K.XbU7b
    public int getNumber() {
        return this.number;
    }
}
