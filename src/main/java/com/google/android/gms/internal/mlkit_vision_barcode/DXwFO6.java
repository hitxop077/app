package com.google.android.gms.internal.mlkit_vision_barcode;

import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DXwFO6 extends HlXaNTZF {
    public int aXYSYCVY;
    public float dUI84;
    public float eLbhX59K;
    public int eszJ2B0a;
    public boolean ivfTYNl;
    public long oZ7qYn;
    public float osx7Pl0E;
    public float q1ORKN;
    public float qLLw0g;
    public long rjljd6i;
    public short uTIfLNK0;
    public float zDWsfFRp;
    public boolean zPJpxWz;

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF aXYSYCVY(float f10) {
        this.dUI84 = 0.8f;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 64);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF dUI84(long j10) {
        this.rjljd6i = p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 256);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF eLbhX59K(float f10) {
        this.osx7Pl0E = 0.5f;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 32);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF eszJ2B0a(boolean z10) {
        this.zPJpxWz = true;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 512);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF ivfTYNl(int i10) {
        this.aXYSYCVY = 5;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF oZ7qYn(boolean z10) {
        this.ivfTYNl = z10;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF osx7Pl0E(float f10) {
        this.eLbhX59K = 0.25f;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final H4Rr41 q1ORKN() {
        if (this.uTIfLNK0 == 4095) {
            return new QnMESw(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.uTIfLNK0 & 1) == 0) {
            sb2.append(" recentFramesToCheck");
        }
        if ((this.uTIfLNK0 & 2) == 0) {
            sb2.append(" recentFramesContainingPredictedArea");
        }
        if ((this.uTIfLNK0 & 4) == 0) {
            sb2.append(" recentFramesIou");
        }
        if ((this.uTIfLNK0 & 8) == 0) {
            sb2.append(" maxCoverage");
        }
        if ((this.uTIfLNK0 & 16) == 0) {
            sb2.append(" useConfidenceScore");
        }
        if ((this.uTIfLNK0 & 32) == 0) {
            sb2.append(" lowerConfidenceScore");
        }
        if ((this.uTIfLNK0 & 64) == 0) {
            sb2.append(" higherConfidenceScore");
        }
        if ((this.uTIfLNK0 & 128) == 0) {
            sb2.append(" zoomIntervalInMillis");
        }
        if ((this.uTIfLNK0 & 256) == 0) {
            sb2.append(" resetIntervalInMillis");
        }
        if ((this.uTIfLNK0 & 512) == 0) {
            sb2.append(" enableZoomThreshold");
        }
        if ((this.uTIfLNK0 & 1024) == 0) {
            sb2.append(" zoomInThreshold");
        }
        if ((this.uTIfLNK0 & 2048) == 0) {
            sb2.append(" zoomOutThreshold");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF qLLw0g(float f10) {
        this.q1ORKN = 0.05f;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 2048);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF rjljd6i(float f10) {
        this.qLLw0g = 0.1f;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 1024);
        return this;
    }

    public final HlXaNTZF uTIfLNK0(int i10) {
        this.eszJ2B0a = 10;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF zDWsfFRp(float f10) {
        this.zDWsfFRp = 0.8f;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HlXaNTZF
    public final HlXaNTZF zPJpxWz(long j10) {
        this.oZ7qYn = SFConstants.SF_INFO_BAR_SWITCHING_DELAY;
        this.uTIfLNK0 = (short) (this.uTIfLNK0 | 128);
        return this;
    }
}
