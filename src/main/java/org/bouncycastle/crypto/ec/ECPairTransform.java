package org.bouncycastle.crypto.ec;

import org.bouncycastle.crypto.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public interface ECPairTransform {
    void init(JQAVH jqavh);

    ECPair transform(ECPair eCPair);
}
