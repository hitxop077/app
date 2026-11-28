package ufnph8;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import d14g6x.Jg4Z0Io9;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p497q7.SFMiYa;
import wtq3v5k.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW implements Lx1jI {
    public final Lx1jI aXYSYCVY;
    public final hw7y7j.AAnYcst eLbhX59K;
    public final List eszJ2B0a;

    public HicDZW(List list, Lx1jI lx1jI, hw7y7j.AAnYcst aAnYcst) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = aAnYcst;
    }

    public static byte[] ivfTYNl(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        try {
            byte[] bArr = new byte[SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
            Log.isLoggable("StreamGifDecoder", 5);
            return null;
        }
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 aXYSYCVY(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        byte[] bArrIvfTYNl = ivfTYNl(inputStream);
        if (bArrIvfTYNl == null) {
            return null;
        }
        return this.aXYSYCVY.aXYSYCVY(ByteBuffer.wrap(bArrIvfTYNl), i10, i11, hicDZW);
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(InputStream inputStream, wtq3v5k.HicDZW hicDZW) {
        return !((Boolean) hicDZW.eLbhX59K(GU39Hcg.aXYSYCVY)).booleanValue() && com.bumptech.glide.load.MY3jR.osx7Pl0E(this.eszJ2B0a, inputStream, this.eLbhX59K) == ImageHeaderParser.ImageType.GIF;
    }
}
