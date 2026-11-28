package ohz1s7;

import com.google.android.exoplayer2.IGWlX;
import java.util.regex.Pattern;
import p497q7.SFMiYa;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {
    public static final Pattern eszJ2B0a = Pattern.compile("^NOTE([ \t].*)?$");

    public static float aXYSYCVY(String str) {
        if (str.endsWith(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE)) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long eLbhX59K(String str) {
        String[] strArrGGesuy64 = YcaGN.gGesuy64(str, "\\.");
        long j10 = 0;
        for (String str2 : YcaGN.oG3PNj(strArrGGesuy64[0], SFMiYa.COLON)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrGGesuy64.length == 2) {
            j11 += Long.parseLong(strArrGGesuy64[1]);
        }
        return j11 * 1000;
    }

    public static boolean eszJ2B0a(ZKBAd zKBAd) {
        String strMTWLV = zKBAd.mTWLV();
        return strMTWLV != null && strMTWLV.startsWith("WEBVTT");
    }

    public static void zDWsfFRp(ZKBAd zKBAd) throws IGWlX {
        int iIvfTYNl = zKBAd.ivfTYNl();
        if (eszJ2B0a(zKBAd)) {
            return;
        }
        zKBAd.fIz14cTt(iIvfTYNl);
        String strValueOf = String.valueOf(zKBAd.mTWLV());
        throw IGWlX.createForMalformedContainer(strValueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(strValueOf) : new String("Expected WEBVTT. Got "), null);
    }
}
