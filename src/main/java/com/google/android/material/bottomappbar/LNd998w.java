package com.google.android.material.bottomappbar;

import q2br1ibc.VI3TfJlk;
import q2br1ibc.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w extends W7Cnq5 implements Cloneable {
    public float fdmP9GD = -1.0f;
    public float gmzPK;
    public float njNibPNp;
    public float vo5p9AUA;
    public float xINpNt2d;
    public float zYD7SXW6;

    public LNd998w(float f10, float f11, float f12) {
        this.vo5p9AUA = f10;
        this.njNibPNp = f11;
        zPJpxWz(f12);
        this.xINpNt2d = 0.0f;
    }

    @Override // q2br1ibc.W7Cnq5
    public void aXYSYCVY(float f10, float f11, float f12, VI3TfJlk vI3TfJlk) {
        float f13;
        float f14;
        float f15 = this.gmzPK;
        if (f15 == 0.0f) {
            vI3TfJlk.uTIfLNK0(f10, 0.0f);
            return;
        }
        float f16 = ((this.vo5p9AUA * 2.0f) + f15) / 2.0f;
        float f17 = f12 * this.njNibPNp;
        float f18 = f11 + this.xINpNt2d;
        float f19 = (this.zYD7SXW6 * f12) + ((1.0f - f12) * f16);
        if (f19 / f16 >= 1.0f) {
            vI3TfJlk.uTIfLNK0(f10, 0.0f);
            return;
        }
        float f20 = this.fdmP9GD;
        float f21 = f20 * f12;
        boolean z10 = f20 == -1.0f || Math.abs((f20 * 2.0f) - f15) < 0.1f;
        if (z10) {
            f13 = f19;
            f14 = 0.0f;
        } else {
            f14 = 1.75f;
            f13 = 0.0f;
        }
        float f22 = f16 + f17;
        float f23 = f13 + f17;
        float fSqrt = (float) Math.sqrt((f22 * f22) - (f23 * f23));
        float f24 = f18 - fSqrt;
        float f25 = f18 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f23));
        float f26 = (90.0f - degrees) + f14;
        vI3TfJlk.uTIfLNK0(f24, 0.0f);
        float f27 = f24 - f17;
        float f28 = f24 + f17;
        float f29 = f17 * 2.0f;
        vI3TfJlk.eszJ2B0a(f27, 0.0f, f28, f29, 270.0f, degrees);
        if (z10) {
            vI3TfJlk.eszJ2B0a(f18 - f16, (-f16) - f13, f18 + f16, f16 - f13, 180.0f - f26, (f26 * 2.0f) - 180.0f);
        } else {
            float f30 = this.vo5p9AUA;
            float f31 = f21 * 2.0f;
            float f32 = f30 + f31;
            float f33 = f18 - f16;
            vI3TfJlk.eszJ2B0a(f33, -(f21 + f30), f32 + f33, f30 + f21, 180.0f - f26, ((f26 * 2.0f) - 180.0f) / 2.0f);
            float f34 = f18 + f16;
            float f35 = this.vo5p9AUA;
            vI3TfJlk.uTIfLNK0(f34 - ((f35 / 2.0f) + f21), f35 + f21);
            float f36 = this.vo5p9AUA;
            vI3TfJlk.eszJ2B0a(f34 - (f31 + f36), -(f21 + f36), f34, f36 + f21, 90.0f, f26 - 90.0f);
        }
        vI3TfJlk.eszJ2B0a(f25 - f17, 0.0f, f25 + f17, f29, 270.0f - degrees, degrees);
        vI3TfJlk.uTIfLNK0(f10, 0.0f);
    }

    public float eLbhX59K() {
        return this.zYD7SXW6;
    }

    public float ivfTYNl() {
        return this.vo5p9AUA;
    }

    public void jAM6dcNA(float f10) {
        this.xINpNt2d = f10;
    }

    public void mTWLV(float f10) {
        this.njNibPNp = f10;
    }

    public float oZ7qYn() {
        return this.gmzPK;
    }

    public float osx7Pl0E() {
        return this.njNibPNp;
    }

    public void rJCQt16(float f10) {
        this.gmzPK = f10;
    }

    public float rjljd6i() {
        return this.xINpNt2d;
    }

    public void uTIfLNK0(float f10) {
        this.fdmP9GD = f10;
    }

    public void uYRSwDm(float f10) {
        this.vo5p9AUA = f10;
    }

    public float zDWsfFRp() {
        return this.fdmP9GD;
    }

    public void zPJpxWz(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.zYD7SXW6 = f10;
    }
}
