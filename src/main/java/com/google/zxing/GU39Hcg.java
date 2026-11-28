package com.google.zxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends U080F {
    private static final GU39Hcg INSTANCE;

    static {
        GU39Hcg gU39Hcg = new GU39Hcg();
        INSTANCE = gU39Hcg;
        gU39Hcg.setStackTrace(U080F.NO_TRACE);
    }

    private GU39Hcg() {
    }

    public static GU39Hcg getFormatInstance() {
        return U080F.isStackTrace ? new GU39Hcg() : INSTANCE;
    }

    private GU39Hcg(Throwable th2) {
        super(th2);
    }

    public static GU39Hcg getFormatInstance(Throwable th2) {
        return U080F.isStackTrace ? new GU39Hcg(th2) : INSTANCE;
    }
}
