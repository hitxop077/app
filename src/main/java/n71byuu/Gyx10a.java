package n71byuu;

import androidx.camera.core.impl.LzHtV;
import androidx.camera.core.impl.UjGBKKw;
import irvr1b.RkdvoZ;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Gyx10a extends LzHtV {
    public final String aXYSYCVY;
    public int eLbhX59K;

    public Gyx10a(UjGBKKw ujGBKKw) {
        super(ujGBKKw);
        this.aXYSYCVY = "virtual-" + ujGBKKw.ivfTYNl() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID().toString();
    }

    @Override // androidx.camera.core.impl.LzHtV, androidx.camera.core.impl.UjGBKKw
    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.LzHtV, nuw20tz.AXWzg4r
    public int q1ORKN(int i10) {
        return RkdvoZ.bsO5Vo(super.q1ORKN(i10) - this.eLbhX59K);
    }

    public void wtGiK9b(int i10) {
        this.eLbhX59K = i10;
    }

    @Override // androidx.camera.core.impl.LzHtV, nuw20tz.AXWzg4r
    public int yxejkub() {
        return q1ORKN(0);
    }
}
