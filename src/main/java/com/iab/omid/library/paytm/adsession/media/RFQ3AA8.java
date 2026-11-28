package com.iab.omid.library.paytm.adsession.media;

/* JADX INFO: loaded from: classes8.dex */
public enum RFQ3AA8 {
    PREROLL("preroll"),
    MIDROLL("midroll"),
    POSTROLL("postroll"),
    STANDALONE("standalone");

    private final String position;

    RFQ3AA8(String str) {
        this.position = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.position;
    }
}
