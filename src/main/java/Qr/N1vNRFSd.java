package Qr;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends SecureRandom {
    private Rr.RFQ3AA8 drbg;
    private final MY3jR drbgProvider;
    private final AAnYcst entropySource;
    private final boolean predictionResistant;
    private final SecureRandom randomSource;

    public N1vNRFSd(SecureRandom secureRandom, AAnYcst aAnYcst, MY3jR mY3jR, boolean z10) {
        this.randomSource = secureRandom;
        this.entropySource = aAnYcst;
        this.drbgProvider = mY3jR;
        this.predictionResistant = z10;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i10) {
        return LNd998w.eszJ2B0a(this.entropySource, i10);
    }

    @Override // java.security.SecureRandom
    public String getAlgorithm() {
        return this.drbgProvider.getAlgorithm();
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.drbg == null) {
                    this.drbg = this.drbgProvider.eszJ2B0a(this.entropySource);
                }
                if (this.drbg.eszJ2B0a(bArr, null, this.predictionResistant) < 0) {
                    this.drbg.aXYSYCVY(null);
                    this.drbg.eszJ2B0a(bArr, null, this.predictionResistant);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void reseed(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.drbg == null) {
                    this.drbg = this.drbgProvider.eszJ2B0a(this.entropySource);
                }
                this.drbg.aXYSYCVY(bArr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void setSeed(long j10) {
        synchronized (this) {
            try {
                SecureRandom secureRandom = this.randomSource;
                if (secureRandom != null) {
                    secureRandom.setSeed(j10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.SecureRandom
    public void setSeed(byte[] bArr) {
        synchronized (this) {
            try {
                SecureRandom secureRandom = this.randomSource;
                if (secureRandom != null) {
                    secureRandom.setSeed(bArr);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
