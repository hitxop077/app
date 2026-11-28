package com.google.common.collect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HTDmd extends PxxW8Q1 {
    static final HTDmd INSTANCE = new HTDmd();
    private static final long serialVersionUID = 0;

    private HTDmd() {
        super(QeEV5ji.of(), 0, null);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.DuA2vx, com.google.common.collect.W7Cnq5, com.google.common.collect.Ncz6mJ
    public QeEV5ji asMap() {
        return super.asMap();
    }
}
