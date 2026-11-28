package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface RFQ3AA8 extends com.google.android.material.circularreveal.AAnYcst.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements TypeEvaluator {
        public static final TypeEvaluator aXYSYCVY = new AAnYcst();
        public final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd evaluate(float f10, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
            this.eszJ2B0a.aXYSYCVY(xthhf.MY3jR.zDWsfFRp(n1vNRFSd.eszJ2B0a, n1vNRFSd2.eszJ2B0a, f10), xthhf.MY3jR.zDWsfFRp(n1vNRFSd.aXYSYCVY, n1vNRFSd2.aXYSYCVY, f10), xthhf.MY3jR.zDWsfFRp(n1vNRFSd.eLbhX59K, n1vNRFSd2.eLbhX59K, f10));
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends Property {
        public static final Property eszJ2B0a = new LNd998w("circularRevealScrimColor");

        public LNd998w(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(RFQ3AA8 rfq3aa8, Integer num) {
            rfq3aa8.setCircularRevealScrimColor(num.intValue());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Integer get(RFQ3AA8 rfq3aa8) {
            return Integer.valueOf(rfq3aa8.getCircularRevealScrimColor());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public float aXYSYCVY;
        public float eLbhX59K;
        public float eszJ2B0a;

        public void aXYSYCVY(float f10, float f11, float f12) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
        }

        public void eLbhX59K(N1vNRFSd n1vNRFSd) {
            aXYSYCVY(n1vNRFSd.eszJ2B0a, n1vNRFSd.aXYSYCVY, n1vNRFSd.eLbhX59K);
        }

        public boolean eszJ2B0a() {
            return this.eLbhX59K == Float.MAX_VALUE;
        }

        public N1vNRFSd() {
        }

        public N1vNRFSd(float f10, float f11, float f12) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
        }

        public N1vNRFSd(N1vNRFSd n1vNRFSd) {
            this(n1vNRFSd.eszJ2B0a, n1vNRFSd.aXYSYCVY, n1vNRFSd.eLbhX59K);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0854RFQ3AA8 extends Property {
        public static final Property eszJ2B0a = new C0854RFQ3AA8("circularReveal");

        public C0854RFQ3AA8(String str) {
            super(N1vNRFSd.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd) {
            rfq3aa8.setRevealInfo(n1vNRFSd);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd get(RFQ3AA8 rfq3aa8) {
            return rfq3aa8.getRevealInfo();
        }
    }

    void eszJ2B0a();

    int getCircularRevealScrimColor();

    N1vNRFSd getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(N1vNRFSd n1vNRFSd);

    void zDWsfFRp();
}
