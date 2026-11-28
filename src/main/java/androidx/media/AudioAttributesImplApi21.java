package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {
    public int aXYSYCVY;
    public AudioAttributes eszJ2B0a;

    public AudioAttributesImplApi21() {
        this.aXYSYCVY = -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.eszJ2B0a.equals(((AudioAttributesImplApi21) obj).eszJ2B0a);
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.eszJ2B0a;
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.eszJ2B0a = audioAttributes;
        this.aXYSYCVY = i10;
    }
}
