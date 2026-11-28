package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O4Wup9pT implements nuw20tz.CpUzy {
    public final nuw20tz.CpUzy ivfTYNl;
    public final long zDWsfFRp;

    public O4Wup9pT(long j10, nuw20tz.CpUzy cpUzy) {
        wodoxfe.HicDZW.aXYSYCVY(j10 >= 0, "Timeout must be non-negative.");
        this.zDWsfFRp = j10;
        this.ivfTYNl = cpUzy;
    }

    @Override // nuw20tz.CpUzy
    public long eszJ2B0a() {
        return this.zDWsfFRp;
    }

    @Override // nuw20tz.CpUzy
    public nuw20tz.CpUzy.RFQ3AA8 zDWsfFRp(nuw20tz.CpUzy.AAnYcst aAnYcst) {
        nuw20tz.CpUzy.RFQ3AA8 rfq3aa8ZDWsfFRp = this.ivfTYNl.zDWsfFRp(aAnYcst);
        return (eszJ2B0a() <= 0 || aAnYcst.aXYSYCVY() < eszJ2B0a() - rfq3aa8ZDWsfFRp.aXYSYCVY()) ? rfq3aa8ZDWsfFRp : nuw20tz.CpUzy.RFQ3AA8.zDWsfFRp;
    }
}
