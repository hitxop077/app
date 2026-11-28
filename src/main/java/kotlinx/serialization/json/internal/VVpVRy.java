package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy {
    public static final char[] aXYSYCVY;
    public static final byte[] eLbhX59K;
    public static final VVpVRy eszJ2B0a;

    static {
        VVpVRy vVpVRy = new VVpVRy();
        eszJ2B0a = vVpVRy;
        aXYSYCVY = new char[117];
        eLbhX59K = new byte[126];
        vVpVRy.osx7Pl0E();
        vVpVRy.ivfTYNl();
    }

    public final void aXYSYCVY(int i10, char c10) {
        if (c10 != 'u') {
            aXYSYCVY[c10] = (char) i10;
        }
    }

    public final void eLbhX59K(char c10, byte b10) {
        zDWsfFRp(c10, b10);
    }

    public final void eszJ2B0a(char c10, char c11) {
        aXYSYCVY(c10, c11);
    }

    public final void ivfTYNl() {
        for (int i10 = 0; i10 < 33; i10++) {
            zDWsfFRp(i10, ByteCompanionObject.MAX_VALUE);
        }
        zDWsfFRp(9, (byte) 3);
        zDWsfFRp(10, (byte) 3);
        zDWsfFRp(13, (byte) 3);
        zDWsfFRp(32, (byte) 3);
        eLbhX59K(',', (byte) 4);
        eLbhX59K(':', (byte) 5);
        eLbhX59K('{', (byte) 6);
        eLbhX59K('}', (byte) 7);
        eLbhX59K('[', (byte) 8);
        eLbhX59K(']', (byte) 9);
        eLbhX59K(Typography.quote, (byte) 1);
        eLbhX59K('\\', (byte) 2);
    }

    public final void osx7Pl0E() {
        for (int i10 = 0; i10 < 32; i10++) {
            aXYSYCVY(i10, 'u');
        }
        aXYSYCVY(8, 'b');
        aXYSYCVY(9, 't');
        aXYSYCVY(10, 'n');
        aXYSYCVY(12, 'f');
        aXYSYCVY(13, 'r');
        eszJ2B0a('/', '/');
        eszJ2B0a(Typography.quote, Typography.quote);
        eszJ2B0a('\\', '\\');
    }

    public final void zDWsfFRp(int i10, byte b10) {
        eLbhX59K[i10] = b10;
    }
}
