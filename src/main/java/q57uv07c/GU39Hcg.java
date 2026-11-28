package q57uv07c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import com.google.common.collect.UhFXwfhx;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg {
    public final int aXYSYCVY;
    public final int[] eszJ2B0a;
    public static final GU39Hcg eLbhX59K = new GU39Hcg(new int[]{2}, 8);
    public static final GU39Hcg zDWsfFRp = new GU39Hcg(new int[]{2, 5, 6}, 8);
    public static final int[] ivfTYNl = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static int[] eszJ2B0a() {
            UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
            for (int i10 : GU39Hcg.ivfTYNl) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i10).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    mY3jRBuilder.eszJ2B0a(Integer.valueOf(i10));
                }
            }
            mY3jRBuilder.eszJ2B0a(2);
            return com.google.common.primitives.LNd998w.zPJpxWz(mY3jRBuilder.ivfTYNl());
        }
    }

    public GU39Hcg(int[] iArr, int i10) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.eszJ2B0a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.eszJ2B0a = new int[0];
        }
        this.aXYSYCVY = i10;
    }

    public static boolean aXYSYCVY() {
        if (t3jmd7k.YcaGN.eszJ2B0a < 17) {
            return false;
        }
        String str = t3jmd7k.YcaGN.eLbhX59K;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    public static GU39Hcg eLbhX59K(Context context) {
        return zDWsfFRp(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public static GU39Hcg zDWsfFRp(Context context, Intent intent) {
        if (aXYSYCVY() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            return zDWsfFRp;
        }
        if (t3jmd7k.YcaGN.eszJ2B0a < 29 || !(t3jmd7k.YcaGN.pGHyP(context) || t3jmd7k.YcaGN.e13FQ6(context))) {
            return (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? eLbhX59K : new GU39Hcg(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
        }
        return new GU39Hcg(MY3jR.eszJ2B0a(), 8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Arrays.equals(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && this.aXYSYCVY == gU39Hcg.aXYSYCVY;
    }

    public int hashCode() {
        return this.aXYSYCVY + (Arrays.hashCode(this.eszJ2B0a) * 31);
    }

    public int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public boolean osx7Pl0E(int i10) {
        return Arrays.binarySearch(this.eszJ2B0a, i10) >= 0;
    }

    public String toString() {
        int i10 = this.aXYSYCVY;
        String string = Arrays.toString(this.eszJ2B0a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 67);
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(i10);
        sb2.append(", supportedEncodings=");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
