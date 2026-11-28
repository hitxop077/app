package org.bouncycastle.jcajce.provider.drbg;

import Qr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
interface IncrementalEntropySource extends AAnYcst {
    @Override // Qr.AAnYcst
    /* synthetic */ int entropySize();

    @Override // Qr.AAnYcst
    /* synthetic */ byte[] getEntropy();

    byte[] getEntropy(long j10) throws InterruptedException;

    /* synthetic */ boolean isPredictionResistant();
}
