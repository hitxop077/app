package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZQB7k extends LksRT6 {
    public boolean gmzPK = false;
    public final VX4rr njNibPNp;
    public VX4rr vo5p9AUA;

    public ZQB7k(VX4rr vX4rr) {
        this.njNibPNp = vX4rr;
        this.vo5p9AUA = (VX4rr) vX4rr.eszJ2B0a(4, null, null);
    }

    public static final void aXYSYCVY(VX4rr vX4rr, VX4rr vX4rr2) {
        FtzTzIH2.eszJ2B0a().aXYSYCVY(vX4rr.getClass()).zDWsfFRp(vX4rr, vX4rr2);
    }

    public void eLbhX59K() {
        VX4rr vX4rr = (VX4rr) this.vo5p9AUA.eszJ2B0a(4, null, null);
        aXYSYCVY(vX4rr, this.vo5p9AUA);
        this.vo5p9AUA = vX4rr;
    }

    @Override // com.google.android.gms.internal.icing.LksRT6
    public final /* bridge */ /* synthetic */ LksRT6 eszJ2B0a(RkdvoZ rkdvoZ) {
        oZ7qYn((VX4rr) rkdvoZ);
        return this;
    }

    @Override // com.google.android.gms.internal.icing.MCUSO
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public VX4rr qLLw0g() {
        if (this.gmzPK) {
            return this.vo5p9AUA;
        }
        VX4rr vX4rr = this.vo5p9AUA;
        FtzTzIH2.eszJ2B0a().aXYSYCVY(vX4rr.getClass()).zze(vX4rr);
        this.gmzPK = true;
        return this.vo5p9AUA;
    }

    public final ZQB7k oZ7qYn(VX4rr vX4rr) {
        if (this.gmzPK) {
            eLbhX59K();
            this.gmzPK = false;
        }
        aXYSYCVY(this.vo5p9AUA, vX4rr);
        return this;
    }

    @Override // com.google.android.gms.internal.icing.LzHtV
    public final /* bridge */ /* synthetic */ HUwff osx7Pl0E() {
        return this.njNibPNp;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public final ZQB7k clone() {
        ZQB7k zQB7k = (ZQB7k) this.njNibPNp.eszJ2B0a(5, null, null);
        zQB7k.oZ7qYn(qLLw0g());
        return zQB7k;
    }
}
