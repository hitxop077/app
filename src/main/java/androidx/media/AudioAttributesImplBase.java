package androidx.media;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {
    public int eszJ2B0a = 0;
    public int aXYSYCVY = 0;
    public int eLbhX59K = 0;
    public int zDWsfFRp = -1;

    public int aXYSYCVY() {
        int i10 = this.eLbhX59K;
        int iELbhX59K = eLbhX59K();
        if (iELbhX59K == 6) {
            i10 |= 4;
        } else if (iELbhX59K == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int eLbhX59K() {
        int i10 = this.zDWsfFRp;
        return i10 != -1 ? i10 : AudioAttributesCompat.eszJ2B0a(false, this.eLbhX59K, this.eszJ2B0a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.aXYSYCVY == audioAttributesImplBase.eszJ2B0a() && this.eLbhX59K == audioAttributesImplBase.aXYSYCVY() && this.eszJ2B0a == audioAttributesImplBase.zDWsfFRp() && this.zDWsfFRp == audioAttributesImplBase.zDWsfFRp;
    }

    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.aXYSYCVY), Integer.valueOf(this.eLbhX59K), Integer.valueOf(this.eszJ2B0a), Integer.valueOf(this.zDWsfFRp)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.zDWsfFRp != -1) {
            sb2.append(" stream=");
            sb2.append(this.zDWsfFRp);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.aXYSYCVY(this.eszJ2B0a));
        sb2.append(" content=");
        sb2.append(this.aXYSYCVY);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.eLbhX59K).toUpperCase());
        return sb2.toString();
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
