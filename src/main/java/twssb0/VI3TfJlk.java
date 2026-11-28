package twssb0;

import l1vhbl.LksRT6;
import t3jmd7k.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk {
    public final String aXYSYCVY;
    public final LksRT6.MY3jR eLbhX59K;
    public final boolean eszJ2B0a;
    public final byte[] ivfTYNl;
    public final int zDWsfFRp;

    public VI3TfJlk(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        t3jmd7k.MY3jR.eszJ2B0a((bArr2 == null) ^ (i10 == 0));
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
        this.zDWsfFRp = i10;
        this.ivfTYNl = bArr2;
        this.eLbhX59K = new LksRT6.MY3jR(eszJ2B0a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int eszJ2B0a(String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
                return 2;
            default:
                StringBuilder sb2 = new StringBuilder(str.length() + 68);
                sb2.append("Unsupported protection scheme type '");
                sb2.append(str);
                sb2.append("'. Assuming AES-CTR crypto mode.");
                O5Z56VT6.rjljd6i("TrackEncryptionBox", sb2.toString());
            case 2:
            case 3:
                return 1;
        }
    }
}
