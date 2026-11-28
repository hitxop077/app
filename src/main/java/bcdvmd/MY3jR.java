package bcdvmd;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import zo31g.N1vNRFSd;
import zo31g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends N1vNRFSd {
    public static final Pattern eLbhX59K = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder eszJ2B0a = com.google.common.base.N1vNRFSd.eLbhX59K.newDecoder();
    public final CharsetDecoder aXYSYCVY = com.google.common.base.N1vNRFSd.aXYSYCVY.newDecoder();

    @Override // zo31g.N1vNRFSd
    public Metadata aXYSYCVY(RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer) {
        String strELbhX59K = eLbhX59K(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strELbhX59K == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = eLbhX59K.matcher(strELbhX59K);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strIvfTYNl = com.google.common.base.RFQ3AA8.ivfTYNl(strGroup);
                strIvfTYNl.getClass();
                if (strIvfTYNl.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strIvfTYNl.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }

    public final String eLbhX59K(ByteBuffer byteBuffer) {
        try {
            String string = this.eszJ2B0a.decode(byteBuffer).toString();
            this.eszJ2B0a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.eszJ2B0a.reset();
            byteBuffer.rewind();
            try {
                return this.aXYSYCVY.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.aXYSYCVY.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th2) {
            this.eszJ2B0a.reset();
            byteBuffer.rewind();
            throw th2;
        }
    }
}
