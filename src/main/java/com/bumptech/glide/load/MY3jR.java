package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import pswdyn.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements GU39Hcg {
        public final /* synthetic */ ByteBuffer eszJ2B0a;

        public AAnYcst(ByteBuffer byteBuffer) {
            this.eszJ2B0a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.MY3jR.GU39Hcg
        public ImageHeaderParser.ImageType eszJ2B0a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.zDWsfFRp(this.eszJ2B0a);
            } finally {
                wjvz9nzo.MY3jR.zDWsfFRp(this.eszJ2B0a);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface GU39Hcg {
        ImageHeaderParser.ImageType eszJ2B0a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements W7Cnq5 {
        public final /* synthetic */ hw7y7j.AAnYcst aXYSYCVY;
        public final /* synthetic */ ByteBuffer eszJ2B0a;

        public LNd998w(ByteBuffer byteBuffer, hw7y7j.AAnYcst aAnYcst) {
            this.eszJ2B0a = byteBuffer;
            this.aXYSYCVY = aAnYcst;
        }

        @Override // com.bumptech.glide.load.MY3jR.W7Cnq5
        public int eszJ2B0a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY);
            } finally {
                wjvz9nzo.MY3jR.zDWsfFRp(this.eszJ2B0a);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0834MY3jR implements GU39Hcg {
        public final /* synthetic */ InputStream eszJ2B0a;

        public C0834MY3jR(InputStream inputStream) {
            this.eszJ2B0a = inputStream;
        }

        @Override // com.bumptech.glide.load.MY3jR.GU39Hcg
        public ImageHeaderParser.ImageType eszJ2B0a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.aXYSYCVY(this.eszJ2B0a);
            } finally {
                this.eszJ2B0a.reset();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements W7Cnq5 {
        public final /* synthetic */ hw7y7j.AAnYcst aXYSYCVY;
        public final /* synthetic */ InputStream eszJ2B0a;

        public N1vNRFSd(InputStream inputStream, hw7y7j.AAnYcst aAnYcst) {
            this.eszJ2B0a = inputStream;
            this.aXYSYCVY = aAnYcst;
        }

        @Override // com.bumptech.glide.load.MY3jR.W7Cnq5
        public int eszJ2B0a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY);
            } finally {
                this.eszJ2B0a.reset();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class RFQ3AA8 implements GU39Hcg {
        public final /* synthetic */ hw7y7j.AAnYcst aXYSYCVY;
        public final /* synthetic */ ParcelFileDescriptorRewinder eszJ2B0a;

        public RFQ3AA8(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, hw7y7j.AAnYcst aAnYcst) {
            this.eszJ2B0a = parcelFileDescriptorRewinder;
            this.aXYSYCVY = aAnYcst;
        }

        @Override // com.bumptech.glide.load.MY3jR.GU39Hcg
        public ImageHeaderParser.ImageType eszJ2B0a(ImageHeaderParser imageHeaderParser) throws Throwable {
            IMpOqqn iMpOqqn = null;
            try {
                IMpOqqn iMpOqqn2 = new IMpOqqn(new FileInputStream(this.eszJ2B0a.eszJ2B0a().getFileDescriptor()), this.aXYSYCVY);
                try {
                    ImageHeaderParser.ImageType imageTypeAXYSYCVY = imageHeaderParser.aXYSYCVY(iMpOqqn2);
                    iMpOqqn2.osx7Pl0E();
                    this.eszJ2B0a.eszJ2B0a();
                    return imageTypeAXYSYCVY;
                } catch (Throwable th2) {
                    th = th2;
                    iMpOqqn = iMpOqqn2;
                    if (iMpOqqn != null) {
                        iMpOqqn.osx7Pl0E();
                    }
                    this.eszJ2B0a.eszJ2B0a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface W7Cnq5 {
        int eszJ2B0a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class XbU7b implements W7Cnq5 {
        public final /* synthetic */ hw7y7j.AAnYcst aXYSYCVY;
        public final /* synthetic */ ParcelFileDescriptorRewinder eszJ2B0a;

        public XbU7b(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, hw7y7j.AAnYcst aAnYcst) {
            this.eszJ2B0a = parcelFileDescriptorRewinder;
            this.aXYSYCVY = aAnYcst;
        }

        @Override // com.bumptech.glide.load.MY3jR.W7Cnq5
        public int eszJ2B0a(ImageHeaderParser imageHeaderParser) throws Throwable {
            IMpOqqn iMpOqqn = null;
            try {
                IMpOqqn iMpOqqn2 = new IMpOqqn(new FileInputStream(this.eszJ2B0a.eszJ2B0a().getFileDescriptor()), this.aXYSYCVY);
                try {
                    int iEszJ2B0a = imageHeaderParser.eszJ2B0a(iMpOqqn2, this.aXYSYCVY);
                    iMpOqqn2.osx7Pl0E();
                    this.eszJ2B0a.eszJ2B0a();
                    return iEszJ2B0a;
                } catch (Throwable th2) {
                    th = th2;
                    iMpOqqn = iMpOqqn2;
                    if (iMpOqqn != null) {
                        iMpOqqn.osx7Pl0E();
                    }
                    this.eszJ2B0a.eszJ2B0a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static int aXYSYCVY(List list, InputStream inputStream, hw7y7j.AAnYcst aAnYcst) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new IMpOqqn(inputStream, aAnYcst);
        }
        inputStream.mark(5242880);
        return zDWsfFRp(list, new N1vNRFSd(inputStream, aAnYcst));
    }

    public static ImageHeaderParser.ImageType dUI84(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : oZ7qYn(list, new AAnYcst(byteBuffer));
    }

    public static int eLbhX59K(List list, ByteBuffer byteBuffer, hw7y7j.AAnYcst aAnYcst) {
        if (byteBuffer == null) {
            return -1;
        }
        return zDWsfFRp(list, new LNd998w(byteBuffer, aAnYcst));
    }

    public static int eszJ2B0a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, hw7y7j.AAnYcst aAnYcst) {
        return zDWsfFRp(list, new XbU7b(parcelFileDescriptorRewinder, aAnYcst));
    }

    public static ImageHeaderParser.ImageType ivfTYNl(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, hw7y7j.AAnYcst aAnYcst) {
        return oZ7qYn(list, new RFQ3AA8(parcelFileDescriptorRewinder, aAnYcst));
    }

    public static ImageHeaderParser.ImageType oZ7qYn(List list, GU39Hcg gU39Hcg) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ImageHeaderParser.ImageType imageTypeEszJ2B0a = gU39Hcg.eszJ2B0a((ImageHeaderParser) list.get(i10));
            if (imageTypeEszJ2B0a != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeEszJ2B0a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static ImageHeaderParser.ImageType osx7Pl0E(List list, InputStream inputStream, hw7y7j.AAnYcst aAnYcst) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new IMpOqqn(inputStream, aAnYcst);
        }
        inputStream.mark(5242880);
        return oZ7qYn(list, new C0834MY3jR(inputStream));
    }

    public static int zDWsfFRp(List list, W7Cnq5 w7Cnq5) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iEszJ2B0a = w7Cnq5.eszJ2B0a((ImageHeaderParser) list.get(i10));
            if (iEszJ2B0a != -1) {
                return iEszJ2B0a;
            }
        }
        return -1;
    }
}
