package zy642j;

import java.util.UUID;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc implements btej7.AAnYcst {
    public static final boolean zDWsfFRp;
    public final byte[] aXYSYCVY;
    public final boolean eLbhX59K;
    public final UUID eszJ2B0a;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(YcaGN.eLbhX59K)) {
            String str = YcaGN.zDWsfFRp;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        zDWsfFRp = z10;
    }

    public NUIvmoc(UUID uuid, byte[] bArr, boolean z10) {
        this.eszJ2B0a = uuid;
        this.aXYSYCVY = bArr;
        this.eLbhX59K = z10;
    }
}
