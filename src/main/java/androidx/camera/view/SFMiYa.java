package androidx.camera.view;

import android.content.Context;
import nuw20tz.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa extends Lx1jI {
    public androidx.lifecycle.RkdvoZ m7KrVcu;

    public SFMiYa(Context context) {
        super(context);
    }

    @Override // androidx.camera.view.Lx1jI
    public nuw20tz.Bv3FS akPTh9t() {
        UhFXwfhx uhFXwfhxQ1ORKN;
        if (this.m7KrVcu == null || this.bsO5Vo == null || (uhFXwfhxQ1ORKN = q1ORKN()) == null) {
            return null;
        }
        try {
            return this.bsO5Vo.zDWsfFRp(this.m7KrVcu, this.eszJ2B0a, uhFXwfhxQ1ORKN);
        } catch (IllegalArgumentException e10) {
            throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e10);
        }
    }

    public void pGHyP(androidx.lifecycle.RkdvoZ rkdvoZ) {
        irvr1b.LksRT6.aXYSYCVY();
        this.m7KrVcu = rkdvoZ;
        oqgjooY();
    }

    public void zgyCN88q() {
        irvr1b.LksRT6.aXYSYCVY();
        this.m7KrVcu = null;
        this.n84TFkA9 = null;
        ItX6BnZf itX6BnZf = this.bsO5Vo;
        if (itX6BnZf != null) {
            itX6BnZf.aXYSYCVY();
        }
    }
}
