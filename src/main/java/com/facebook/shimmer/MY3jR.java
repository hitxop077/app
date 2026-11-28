package com.facebook.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public long n84TFkA9;
    public final float[] eszJ2B0a = new float[4];
    public final int[] aXYSYCVY = new int[4];
    public final RectF eLbhX59K = new RectF();
    public int zDWsfFRp = 0;
    public int ivfTYNl = -1;
    public int osx7Pl0E = 1291845631;
    public int dUI84 = 0;
    public int oZ7qYn = 0;
    public int rjljd6i = 0;
    public float zPJpxWz = 1.0f;
    public float qLLw0g = 1.0f;
    public float q1ORKN = 0.0f;
    public float uTIfLNK0 = 0.5f;
    public float uYRSwDm = 20.0f;
    public boolean yxejkub = true;
    public boolean mTWLV = true;
    public boolean rJCQt16 = true;
    public int jAM6dcNA = -1;
    public int rtsRj = 1;
    public long oyaOvpOs = 1000;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public final MY3jR eszJ2B0a = new MY3jR();

        public static float aXYSYCVY(float f10, float f11, float f12) {
            return Math.min(f11, Math.max(f10, f12));
        }

        public AAnYcst dUI84(boolean z10) {
            this.eszJ2B0a.yxejkub = z10;
            return zDWsfFRp();
        }

        public AAnYcst eLbhX59K(TypedArray typedArray) {
            int i10 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_clip_to_children;
            if (typedArray.hasValue(i10)) {
                dUI84(typedArray.getBoolean(i10, this.eszJ2B0a.yxejkub));
            }
            int i11 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_auto_start;
            if (typedArray.hasValue(i11)) {
                ivfTYNl(typedArray.getBoolean(i11, this.eszJ2B0a.mTWLV));
            }
            int i12 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_base_alpha;
            if (typedArray.hasValue(i12)) {
                osx7Pl0E(typedArray.getFloat(i12, 0.3f));
            }
            int i13 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_highlight_alpha;
            if (typedArray.hasValue(i13)) {
                uYRSwDm(typedArray.getFloat(i13, 1.0f));
            }
            int i14 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_duration;
            if (typedArray.hasValue(i14)) {
                zPJpxWz(typedArray.getInt(i14, (int) this.eszJ2B0a.oyaOvpOs));
            }
            int i15 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_repeat_count;
            if (typedArray.hasValue(i15)) {
                mTWLV(typedArray.getInt(i15, this.eszJ2B0a.jAM6dcNA));
            }
            int i16 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_repeat_delay;
            if (typedArray.hasValue(i16)) {
                rJCQt16(typedArray.getInt(i16, (int) this.eszJ2B0a.n84TFkA9));
            }
            int i17 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_repeat_mode;
            if (typedArray.hasValue(i17)) {
                jAM6dcNA(typedArray.getInt(i17, this.eszJ2B0a.rtsRj));
            }
            int i18 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_direction;
            if (typedArray.hasValue(i18)) {
                int i19 = typedArray.getInt(i18, this.eszJ2B0a.zDWsfFRp);
                if (i19 == 1) {
                    oZ7qYn(1);
                } else if (i19 == 2) {
                    oZ7qYn(2);
                } else if (i19 != 3) {
                    oZ7qYn(0);
                } else {
                    oZ7qYn(3);
                }
            }
            int i20 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_shape;
            if (typedArray.hasValue(i20)) {
                if (typedArray.getInt(i20, this.eszJ2B0a.dUI84) != 1) {
                    rtsRj(0);
                } else {
                    rtsRj(1);
                }
            }
            int i21 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_dropoff;
            if (typedArray.hasValue(i21)) {
                rjljd6i(typedArray.getFloat(i21, this.eszJ2B0a.uTIfLNK0));
            }
            int i22 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_fixed_width;
            if (typedArray.hasValue(i22)) {
                q1ORKN(typedArray.getDimensionPixelSize(i22, this.eszJ2B0a.oZ7qYn));
            }
            int i23 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_fixed_height;
            if (typedArray.hasValue(i23)) {
                qLLw0g(typedArray.getDimensionPixelSize(i23, this.eszJ2B0a.rjljd6i));
            }
            int i24 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_intensity;
            if (typedArray.hasValue(i24)) {
                yxejkub(typedArray.getFloat(i24, this.eszJ2B0a.q1ORKN));
            }
            int i25 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_width_ratio;
            if (typedArray.hasValue(i25)) {
                n84TFkA9(typedArray.getFloat(i25, this.eszJ2B0a.zPJpxWz));
            }
            int i26 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_height_ratio;
            if (typedArray.hasValue(i26)) {
                uTIfLNK0(typedArray.getFloat(i26, this.eszJ2B0a.qLLw0g));
            }
            int i27 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_tilt;
            if (typedArray.hasValue(i27)) {
                oyaOvpOs(typedArray.getFloat(i27, this.eszJ2B0a.uYRSwDm));
            }
            return zDWsfFRp();
        }

        public MY3jR eszJ2B0a() {
            this.eszJ2B0a.aXYSYCVY();
            this.eszJ2B0a.eLbhX59K();
            return this.eszJ2B0a;
        }

        public AAnYcst ivfTYNl(boolean z10) {
            this.eszJ2B0a.mTWLV = z10;
            return zDWsfFRp();
        }

        public AAnYcst jAM6dcNA(int i10) {
            this.eszJ2B0a.rtsRj = i10;
            return zDWsfFRp();
        }

        public AAnYcst mTWLV(int i10) {
            this.eszJ2B0a.jAM6dcNA = i10;
            return zDWsfFRp();
        }

        public AAnYcst n84TFkA9(float f10) {
            if (f10 >= 0.0f) {
                this.eszJ2B0a.zPJpxWz = f10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f10);
        }

        public AAnYcst oZ7qYn(int i10) {
            this.eszJ2B0a.zDWsfFRp = i10;
            return zDWsfFRp();
        }

        public AAnYcst osx7Pl0E(float f10) {
            int iAXYSYCVY = (int) (aXYSYCVY(0.0f, 1.0f, f10) * 255.0f);
            MY3jR mY3jR = this.eszJ2B0a;
            mY3jR.osx7Pl0E = (iAXYSYCVY << 24) | (mY3jR.osx7Pl0E & 16777215);
            return zDWsfFRp();
        }

        public AAnYcst oyaOvpOs(float f10) {
            this.eszJ2B0a.uYRSwDm = f10;
            return zDWsfFRp();
        }

        public AAnYcst q1ORKN(int i10) {
            if (i10 >= 0) {
                this.eszJ2B0a.oZ7qYn = i10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given invalid width: " + i10);
        }

        public AAnYcst qLLw0g(int i10) {
            if (i10 >= 0) {
                this.eszJ2B0a.rjljd6i = i10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given invalid height: " + i10);
        }

        public AAnYcst rJCQt16(long j10) {
            if (j10 >= 0) {
                this.eszJ2B0a.n84TFkA9 = j10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j10);
        }

        public AAnYcst rjljd6i(float f10) {
            if (f10 >= 0.0f) {
                this.eszJ2B0a.uTIfLNK0 = f10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f10);
        }

        public AAnYcst rtsRj(int i10) {
            this.eszJ2B0a.dUI84 = i10;
            return zDWsfFRp();
        }

        public AAnYcst uTIfLNK0(float f10) {
            if (f10 >= 0.0f) {
                this.eszJ2B0a.qLLw0g = f10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f10);
        }

        public AAnYcst uYRSwDm(float f10) {
            int iAXYSYCVY = (int) (aXYSYCVY(0.0f, 1.0f, f10) * 255.0f);
            MY3jR mY3jR = this.eszJ2B0a;
            mY3jR.ivfTYNl = (iAXYSYCVY << 24) | (mY3jR.ivfTYNl & 16777215);
            return zDWsfFRp();
        }

        public AAnYcst yxejkub(float f10) {
            if (f10 >= 0.0f) {
                this.eszJ2B0a.q1ORKN = f10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f10);
        }

        public abstract AAnYcst zDWsfFRp();

        public AAnYcst zPJpxWz(long j10) {
            if (j10 >= 0) {
                this.eszJ2B0a.oyaOvpOs = j10;
                return zDWsfFRp();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j10);
        }
    }

    public void aXYSYCVY() {
        if (this.dUI84 != 1) {
            int[] iArr = this.aXYSYCVY;
            int i10 = this.osx7Pl0E;
            iArr[0] = i10;
            int i11 = this.ivfTYNl;
            iArr[1] = i11;
            iArr[2] = i11;
            iArr[3] = i10;
            return;
        }
        int[] iArr2 = this.aXYSYCVY;
        int i12 = this.ivfTYNl;
        iArr2[0] = i12;
        iArr2[1] = i12;
        int i13 = this.osx7Pl0E;
        iArr2[2] = i13;
        iArr2[3] = i13;
    }

    public void eLbhX59K() {
        if (this.dUI84 != 1) {
            this.eszJ2B0a[0] = Math.max(((1.0f - this.q1ORKN) - this.uTIfLNK0) / 2.0f, 0.0f);
            this.eszJ2B0a[1] = Math.max(((1.0f - this.q1ORKN) - 0.001f) / 2.0f, 0.0f);
            this.eszJ2B0a[2] = Math.min(((this.q1ORKN + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.eszJ2B0a[3] = Math.min(((this.q1ORKN + 1.0f) + this.uTIfLNK0) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.eszJ2B0a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.q1ORKN, 1.0f);
        this.eszJ2B0a[2] = Math.min(this.q1ORKN + this.uTIfLNK0, 1.0f);
        this.eszJ2B0a[3] = 1.0f;
    }

    public int eszJ2B0a(int i10) {
        int i11 = this.rjljd6i;
        return i11 > 0 ? i11 : Math.round(this.qLLw0g * i10);
    }

    public int zDWsfFRp(int i10) {
        int i11 = this.oZ7qYn;
        return i11 > 0 ? i11 : Math.round(this.zPJpxWz * i10);
    }

    /* JADX INFO: renamed from: com.facebook.shimmer.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0839MY3jR extends AAnYcst {
        public C0839MY3jR() {
            this.eszJ2B0a.rJCQt16 = true;
        }

        @Override // com.facebook.shimmer.MY3jR.AAnYcst
        /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
        public C0839MY3jR zDWsfFRp() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends AAnYcst {
        public RFQ3AA8() {
            this.eszJ2B0a.rJCQt16 = false;
        }

        @Override // com.facebook.shimmer.MY3jR.AAnYcst
        /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 eLbhX59K(TypedArray typedArray) {
            super.eLbhX59K(typedArray);
            int i10 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_base_color;
            if (typedArray.hasValue(i10)) {
                c1pvtY(typedArray.getColor(i10, this.eszJ2B0a.osx7Pl0E));
            }
            int i11 = d1ox5kto.MY3jR.ShimmerFrameLayout_shimmer_highlight_color;
            if (typedArray.hasValue(i11)) {
                eImdmIyv(typedArray.getColor(i11, this.eszJ2B0a.ivfTYNl));
            }
            return zDWsfFRp();
        }

        public RFQ3AA8 c1pvtY(int i10) {
            MY3jR mY3jR = this.eszJ2B0a;
            mY3jR.osx7Pl0E = (i10 & 16777215) | (mY3jR.osx7Pl0E & SFMiYa.QR_KEY_BLACK);
            return zDWsfFRp();
        }

        public RFQ3AA8 eImdmIyv(int i10) {
            this.eszJ2B0a.ivfTYNl = i10;
            return zDWsfFRp();
        }

        @Override // com.facebook.shimmer.MY3jR.AAnYcst
        /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 zDWsfFRp() {
            return this;
        }
    }
}
