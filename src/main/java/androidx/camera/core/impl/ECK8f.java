package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ECK8f implements ANdw3bYe {
    public final nuw20tz.CpUzy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ANdw3bYe {
        public final nuw20tz.CpUzy zDWsfFRp;

        public AAnYcst(long j10) {
            this.zDWsfFRp = new ECK8f(j10);
        }

        @Override // androidx.camera.core.impl.ANdw3bYe
        public nuw20tz.CpUzy aXYSYCVY(long j10) {
            return new AAnYcst(j10);
        }

        @Override // nuw20tz.CpUzy
        public long eszJ2B0a() {
            return this.zDWsfFRp.eszJ2B0a();
        }

        @Override // nuw20tz.CpUzy
        public nuw20tz.CpUzy.RFQ3AA8 zDWsfFRp(nuw20tz.CpUzy.AAnYcst aAnYcst) {
            if (this.zDWsfFRp.zDWsfFRp(aAnYcst).zDWsfFRp()) {
                return nuw20tz.CpUzy.RFQ3AA8.ivfTYNl;
            }
            Throwable thEszJ2B0a = aAnYcst.eszJ2B0a();
            if (thEszJ2B0a instanceof TPlO3.AAnYcst) {
                nuw20tz.BcXKTU.eLbhX59K("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((TPlO3.AAnYcst) thEszJ2B0a).getAvailableCameraCount() > 0) {
                    return nuw20tz.CpUzy.RFQ3AA8.dUI84;
                }
            }
            return nuw20tz.CpUzy.RFQ3AA8.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements nuw20tz.CpUzy {
        public final /* synthetic */ long zDWsfFRp;

        public MY3jR(long j10) {
            this.zDWsfFRp = j10;
        }

        @Override // nuw20tz.CpUzy
        public long eszJ2B0a() {
            return this.zDWsfFRp;
        }

        @Override // nuw20tz.CpUzy
        public nuw20tz.CpUzy.RFQ3AA8 zDWsfFRp(nuw20tz.CpUzy.AAnYcst aAnYcst) {
            return aAnYcst.ivfTYNl() == 1 ? nuw20tz.CpUzy.RFQ3AA8.zDWsfFRp : nuw20tz.CpUzy.RFQ3AA8.ivfTYNl;
        }
    }

    public ECK8f(long j10) {
        this.zDWsfFRp = new O4Wup9pT(j10, new MY3jR(j10));
    }

    @Override // androidx.camera.core.impl.ANdw3bYe
    public nuw20tz.CpUzy aXYSYCVY(long j10) {
        return new ECK8f(j10);
    }

    @Override // nuw20tz.CpUzy
    public long eszJ2B0a() {
        return this.zDWsfFRp.eszJ2B0a();
    }

    @Override // nuw20tz.CpUzy
    public nuw20tz.CpUzy.RFQ3AA8 zDWsfFRp(nuw20tz.CpUzy.AAnYcst aAnYcst) {
        return this.zDWsfFRp.zDWsfFRp(aAnYcst);
    }
}
