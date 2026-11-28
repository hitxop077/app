package com.paytm.android.chat.data.models.messages;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 extends ChatMessageDataModel {
    public double gmzPK;
    public String njNibPNp;
    public SplitDataBean vo5p9AUA;
    public int zYD7SXW6 = SplitStatus.PENDING.getValue();

    public final SplitDataBean oZ7qYn() {
        return this.vo5p9AUA;
    }

    public final void rjljd6i(SplitDataBean jmXmcSi) {
        this.vo5p9AUA = jmXmcSi;
    }

    public final void uTIfLNK0(double d10) {
        this.gmzPK = d10;
    }

    public final void uYRSwDm(int i10) {
        this.zYD7SXW6 = i10;
    }

    public final void zPJpxWz(String str) {
        this.njNibPNp = str;
    }
}
