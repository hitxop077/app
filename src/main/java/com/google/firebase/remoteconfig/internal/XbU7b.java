package com.google.firebase.remoteconfig.internal;

import p369m0.SFMiYa;
import p369m0.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b implements SFMiYa {
    public final int aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public int aXYSYCVY;
        public VI3TfJlk eLbhX59K;
        public long eszJ2B0a;

        public AAnYcst aXYSYCVY(VI3TfJlk vI3TfJlk) {
            this.eLbhX59K = vI3TfJlk;
            return this;
        }

        public AAnYcst eLbhX59K(int i10) {
            this.aXYSYCVY = i10;
            return this;
        }

        public XbU7b eszJ2B0a() {
            return new XbU7b(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public AAnYcst zDWsfFRp(long j10) {
            this.eszJ2B0a = j10;
            return this;
        }

        public AAnYcst() {
        }
    }

    public static AAnYcst aXYSYCVY() {
        return new AAnYcst();
    }

    @Override // p369m0.SFMiYa
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public XbU7b(long j10, int i10, VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = vI3TfJlk;
    }
}
