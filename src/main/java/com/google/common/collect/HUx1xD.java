package com.google.common.collect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HUx1xD extends OTtpwH {
    static final HUx1xD INSTANCE = new HUx1xD();
    private static final long serialVersionUID = 0;

    private HUx1xD() {
        super(QeEV5ji.of(), 0);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.DuA2vx, com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public QeEV5ji asMap() {
        return super.asMap();
    }
}
