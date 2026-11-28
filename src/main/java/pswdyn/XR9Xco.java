package pswdyn;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface XR9Xco {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class AAnYcst implements XR9Xco {
        public final hw7y7j.AAnYcst aXYSYCVY;
        public final List eLbhX59K;
        public final com.bumptech.glide.load.data.Lx1jI eszJ2B0a;

        public AAnYcst(InputStream inputStream, List list, hw7y7j.AAnYcst aAnYcst) {
            this.aXYSYCVY = (hw7y7j.AAnYcst) wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst);
            this.eLbhX59K = (List) wjvz9nzo.Lx1jI.zDWsfFRp(list);
            this.eszJ2B0a = new com.bumptech.glide.load.data.Lx1jI(inputStream, aAnYcst);
        }

        @Override // pswdyn.XR9Xco
        public int aXYSYCVY() {
            return com.bumptech.glide.load.MY3jR.aXYSYCVY(this.eLbhX59K, this.eszJ2B0a.eszJ2B0a(), this.aXYSYCVY);
        }

        @Override // pswdyn.XR9Xco
        public Bitmap eLbhX59K(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.eszJ2B0a.eszJ2B0a(), null, options);
        }

        @Override // pswdyn.XR9Xco
        public void eszJ2B0a() {
            this.eszJ2B0a.aXYSYCVY();
        }

        @Override // pswdyn.XR9Xco
        public ImageHeaderParser.ImageType zDWsfFRp() {
            return com.bumptech.glide.load.MY3jR.osx7Pl0E(this.eLbhX59K, this.eszJ2B0a.eszJ2B0a(), this.aXYSYCVY);
        }
    }

    int aXYSYCVY();

    Bitmap eLbhX59K(BitmapFactory.Options options);

    void eszJ2B0a();

    ImageHeaderParser.ImageType zDWsfFRp();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements XR9Xco {
        public final List aXYSYCVY;
        public final ParcelFileDescriptorRewinder eLbhX59K;
        public final hw7y7j.AAnYcst eszJ2B0a;

        public RFQ3AA8(ParcelFileDescriptor parcelFileDescriptor, List list, hw7y7j.AAnYcst aAnYcst) {
            this.eszJ2B0a = (hw7y7j.AAnYcst) wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst);
            this.aXYSYCVY = (List) wjvz9nzo.Lx1jI.zDWsfFRp(list);
            this.eLbhX59K = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // pswdyn.XR9Xco
        public int aXYSYCVY() {
            return com.bumptech.glide.load.MY3jR.eszJ2B0a(this.aXYSYCVY, this.eLbhX59K, this.eszJ2B0a);
        }

        @Override // pswdyn.XR9Xco
        public Bitmap eLbhX59K(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.eLbhX59K.eszJ2B0a().getFileDescriptor(), null, options);
        }

        @Override // pswdyn.XR9Xco
        public ImageHeaderParser.ImageType zDWsfFRp() {
            return com.bumptech.glide.load.MY3jR.ivfTYNl(this.aXYSYCVY, this.eLbhX59K, this.eszJ2B0a);
        }

        @Override // pswdyn.XR9Xco
        public void eszJ2B0a() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR implements XR9Xco {
        public final List aXYSYCVY;
        public final hw7y7j.AAnYcst eLbhX59K;
        public final ByteBuffer eszJ2B0a;

        public MY3jR(ByteBuffer byteBuffer, List list, hw7y7j.AAnYcst aAnYcst) {
            this.eszJ2B0a = byteBuffer;
            this.aXYSYCVY = list;
            this.eLbhX59K = aAnYcst;
        }

        @Override // pswdyn.XR9Xco
        public int aXYSYCVY() {
            return com.bumptech.glide.load.MY3jR.eLbhX59K(this.aXYSYCVY, wjvz9nzo.MY3jR.zDWsfFRp(this.eszJ2B0a), this.eLbhX59K);
        }

        @Override // pswdyn.XR9Xco
        public Bitmap eLbhX59K(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(ivfTYNl(), null, options);
        }

        public final InputStream ivfTYNl() {
            return wjvz9nzo.MY3jR.dUI84(wjvz9nzo.MY3jR.zDWsfFRp(this.eszJ2B0a));
        }

        @Override // pswdyn.XR9Xco
        public ImageHeaderParser.ImageType zDWsfFRp() {
            return com.bumptech.glide.load.MY3jR.dUI84(this.aXYSYCVY, wjvz9nzo.MY3jR.zDWsfFRp(this.eszJ2B0a));
        }

        @Override // pswdyn.XR9Xco
        public void eszJ2B0a() {
        }
    }
}
