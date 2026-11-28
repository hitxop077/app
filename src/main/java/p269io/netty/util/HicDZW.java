package p269io.netty.util;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Map;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {
    public static final Charset aXYSYCVY;
    public static final Charset[] dUI84;
    public static final Charset eLbhX59K;
    public static final Charset eszJ2B0a;
    public static final Charset ivfTYNl;
    public static final Charset osx7Pl0E;
    public static final Charset zDWsfFRp;

    static {
        Charset charsetForName = Charset.forName("UTF-16");
        eszJ2B0a = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16BE");
        aXYSYCVY = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16LE");
        eLbhX59K = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-8");
        zDWsfFRp = charsetForName4;
        Charset charsetForName5 = Charset.forName("ISO-8859-1");
        ivfTYNl = charsetForName5;
        Charset charsetForName6 = Charset.forName("US-ASCII");
        osx7Pl0E = charsetForName6;
        dUI84 = new Charset[]{charsetForName, charsetForName2, charsetForName3, charsetForName4, charsetForName5, charsetForName6};
    }

    public static CharsetEncoder aXYSYCVY(Charset charset, CodingErrorAction codingErrorAction, CodingErrorAction codingErrorAction2) {
        VVpVRy.eLbhX59K(charset, "charset");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction2);
        return charsetEncoderNewEncoder;
    }

    public static CharsetEncoder eszJ2B0a(Charset charset) {
        VVpVRy.eLbhX59K(charset, "charset");
        Map mapEszJ2B0a = W7Cnq5.ivfTYNl().eszJ2B0a();
        CharsetEncoder charsetEncoder = (CharsetEncoder) mapEszJ2B0a.get(charset);
        if (charsetEncoder != null) {
            CharsetEncoder charsetEncoderReset = charsetEncoder.reset();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            charsetEncoderReset.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
            return charsetEncoder;
        }
        CodingErrorAction codingErrorAction2 = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderAXYSYCVY = aXYSYCVY(charset, codingErrorAction2, codingErrorAction2);
        mapEszJ2B0a.put(charset, charsetEncoderAXYSYCVY);
        return charsetEncoderAXYSYCVY;
    }
}
