package Ls;

import Er.ZKBAd;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR {
    public final XbU7b bsO5Vo;
    public final int dUI84;
    public final SecureRandom eszJ2B0a;
    public final int ivfTYNl;
    public final int jAM6dcNA;
    public final int mTWLV;
    public final int n84TFkA9;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int oyaOvpOs;
    public final int q1ORKN;
    public final int qLLw0g;
    public final int rJCQt16;
    public final int rjljd6i;
    public final int rtsRj;
    public final int uTIfLNK0;
    public final int uYRSwDm;
    public final int yxejkub;
    public final int zDWsfFRp;
    public final int zPJpxWz;
    public final ZKBAd aXYSYCVY = new ZKBAd(128);
    public final ZKBAd eLbhX59K = new ZKBAd(256);

    public MY3jR(int i10, SecureRandom secureRandom, boolean z10) {
        int i11;
        int i12;
        int i13;
        this.oZ7qYn = i10;
        if (i10 != 2) {
            if (i10 == 3) {
                this.rjljd6i = 6;
                this.zPJpxWz = 5;
                this.qLLw0g = 4;
                this.q1ORKN = 49;
                this.uTIfLNK0 = 196;
                this.uYRSwDm = 524288;
                this.yxejkub = 261888;
                this.mTWLV = 55;
                this.ivfTYNl = 640;
                this.osx7Pl0E = 128;
                this.dUI84 = 128;
                i13 = 48;
            } else {
                if (i10 != 5) {
                    throw new IllegalArgumentException("The mode " + i10 + "is not supported by Crystals Dilithium!");
                }
                this.rjljd6i = 8;
                this.zPJpxWz = 7;
                this.qLLw0g = 2;
                this.q1ORKN = 60;
                this.uTIfLNK0 = 120;
                this.uYRSwDm = 524288;
                this.yxejkub = 261888;
                this.mTWLV = 75;
                this.ivfTYNl = 640;
                this.osx7Pl0E = 128;
                this.dUI84 = 96;
                i13 = 64;
            }
            this.rJCQt16 = i13;
        } else {
            this.rjljd6i = 4;
            this.zPJpxWz = 4;
            this.qLLw0g = 2;
            this.q1ORKN = 39;
            this.uTIfLNK0 = 78;
            this.uYRSwDm = 131072;
            this.yxejkub = 95232;
            this.mTWLV = 80;
            this.ivfTYNl = 576;
            this.osx7Pl0E = 192;
            this.dUI84 = 96;
            this.rJCQt16 = 32;
        }
        this.bsO5Vo = z10 ? new XbU7b.MY3jR() : new XbU7b.AAnYcst();
        this.eszJ2B0a = secureRandom;
        int i14 = this.mTWLV;
        int i15 = this.rjljd6i;
        int i16 = i14 + i15;
        this.zDWsfFRp = i16;
        this.jAM6dcNA = (i15 * 320) + 32;
        int i17 = this.zPJpxWz;
        int i18 = this.dUI84;
        this.rtsRj = (i17 * i18) + 96 + (i18 * i15) + (i15 * 416);
        this.oyaOvpOs = this.rJCQt16 + (i17 * this.ivfTYNl) + i16;
        int i19 = this.uYRSwDm;
        if (i19 == 131072) {
            i11 = this.bsO5Vo.aXYSYCVY;
            i12 = i11 + 575;
        } else {
            if (i19 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            i11 = this.bsO5Vo.aXYSYCVY;
            i12 = i11 + 639;
        }
        this.n84TFkA9 = i12 / i11;
    }

    public int aXYSYCVY() {
        return this.zPJpxWz;
    }

    public int eLbhX59K() {
        return this.dUI84;
    }

    public int eszJ2B0a() {
        return this.rjljd6i;
    }
}
