package l1vhbl;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 {
    public static final Pattern eLbhX59K = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int eszJ2B0a = -1;
    public int aXYSYCVY = -1;

    public final boolean aXYSYCVY(String str) {
        Matcher matcher = eLbhX59K.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) YcaGN.zPJpxWz(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) YcaGN.zPJpxWz(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean eLbhX59K(Metadata metadata) {
        for (int i10 = 0; i10 < metadata.zDWsfFRp(); i10++) {
            Metadata.Entry entryELbhX59K = metadata.eLbhX59K(i10);
            if (entryELbhX59K instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryELbhX59K;
                if ("iTunSMPB".equals(commentFrame.gmzPK) && aXYSYCVY(commentFrame.zYD7SXW6)) {
                    return true;
                }
            } else if (entryELbhX59K instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryELbhX59K;
                if ("com.apple.iTunes".equals(internalFrame.vo5p9AUA) && "iTunSMPB".equals(internalFrame.gmzPK) && aXYSYCVY(internalFrame.zYD7SXW6)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public boolean eszJ2B0a() {
        return (this.eszJ2B0a == -1 || this.aXYSYCVY == -1) ? false : true;
    }

    public boolean zDWsfFRp(int i10) {
        int i11 = i10 >> 12;
        int i12 = i10 & 4095;
        if (i11 <= 0 && i12 <= 0) {
            return false;
        }
        this.eszJ2B0a = i11;
        this.aXYSYCVY = i12;
        return true;
    }
}
