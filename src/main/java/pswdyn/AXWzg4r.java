package pswdyn;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType aXYSYCVY(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int eLbhX59K(ByteBuffer byteBuffer, hw7y7j.AAnYcst aAnYcst) {
        return eszJ2B0a(wjvz9nzo.MY3jR.dUI84(byteBuffer), aAnYcst);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int eszJ2B0a(InputStream inputStream, hw7y7j.AAnYcst aAnYcst) {
        int iUTIfLNK0 = new znre2z.MY3jR(inputStream).uTIfLNK0("Orientation", 1);
        if (iUTIfLNK0 == 0) {
            return -1;
        }
        return iUTIfLNK0;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType zDWsfFRp(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
