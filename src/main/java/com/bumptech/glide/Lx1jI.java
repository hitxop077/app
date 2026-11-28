package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableEncoder;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.gif.GifDrawableEncoder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import pswdyn.AXWzg4r;
import pswdyn.Gyx10a;
import pswdyn.H8UuVVi;
import pswdyn.ItX6BnZf;
import pswdyn.PGzD6265;
import pswdyn.Qq2TyU2J;
import pswdyn.RkdvoZ;
import pswdyn.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements wjvz9nzo.XbU7b.AAnYcst {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ List eLbhX59K;
        public boolean eszJ2B0a;
        public final /* synthetic */ x74g5hxs.MY3jR zDWsfFRp;

        public MY3jR(RFQ3AA8 rfq3aa8, List list, x74g5hxs.MY3jR mY3jR) {
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = list;
            this.zDWsfFRp = mY3jR;
        }

        @Override // wjvz9nzo.XbU7b.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public JQAVH get() {
            if (this.eszJ2B0a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            zsspz4.MY3jR.eLbhX59K("Glide registry");
            this.eszJ2B0a = true;
            try {
                return Lx1jI.eszJ2B0a(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            } finally {
                this.eszJ2B0a = false;
                zsspz4.MY3jR.osx7Pl0E();
            }
        }
    }

    public static void aXYSYCVY(Context context, JQAVH jqavh, hw7y7j.LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst, XbU7b xbU7b) {
        wtq3v5k.Lx1jI w7Cnq5;
        wtq3v5k.Lx1jI itX6BnZf;
        JQAVH jqavh2;
        jqavh.jAM6dcNA(new pswdyn.Bv3FS());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 27) {
            jqavh.jAM6dcNA(new AXWzg4r());
        }
        Resources resources = context.getResources();
        List listDUI84 = jqavh.dUI84();
        ufnph8.MY3jR mY3jR = new ufnph8.MY3jR(context, listDUI84, lNd998w, aAnYcst);
        wtq3v5k.Lx1jI lx1jIUTIfLNK0 = Qq2TyU2J.uTIfLNK0(lNd998w);
        Gyx10a gyx10a = new Gyx10a(jqavh.dUI84(), resources.getDisplayMetrics(), lNd998w, aAnYcst);
        if (i10 < 28 || !xbU7b.eszJ2B0a(LNd998w.AAnYcst.class)) {
            w7Cnq5 = new pswdyn.W7Cnq5(gyx10a);
            itX6BnZf = new ItX6BnZf(gyx10a, aAnYcst);
        } else {
            itX6BnZf = new H8UuVVi();
            w7Cnq5 = new pswdyn.GU39Hcg();
        }
        if (i10 >= 28) {
            jqavh.ivfTYNl("Animation", InputStream.class, Drawable.class, soch7u.GU39Hcg.osx7Pl0E(listDUI84, aAnYcst));
            jqavh.ivfTYNl("Animation", ByteBuffer.class, Drawable.class, soch7u.GU39Hcg.eszJ2B0a(listDUI84, aAnYcst));
        }
        soch7u.VVpVRy vVpVRy = new soch7u.VVpVRy(context);
        BitmapEncoder bitmapEncoder = new BitmapEncoder(aAnYcst);
        pu9bv6dy.MY3jR mY3jR2 = new pu9bv6dy.MY3jR();
        pu9bv6dy.LNd998w lNd998w2 = new pu9bv6dy.LNd998w();
        ContentResolver contentResolver = context.getContentResolver();
        jqavh.eLbhX59K(ByteBuffer.class, new wjevkne.MY3jR()).eLbhX59K(InputStream.class, new wjevkne.HicDZW(aAnYcst)).ivfTYNl("Bitmap", ByteBuffer.class, Bitmap.class, w7Cnq5).ivfTYNl("Bitmap", InputStream.class, Bitmap.class, itX6BnZf);
        if (ParcelFileDescriptorRewinder.aXYSYCVY()) {
            jqavh.ivfTYNl("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new RkdvoZ(gyx10a));
        }
        jqavh.ivfTYNl("Bitmap", AssetFileDescriptor.class, Bitmap.class, Qq2TyU2J.eLbhX59K(lNd998w));
        jqavh.ivfTYNl("Bitmap", ParcelFileDescriptor.class, Bitmap.class, lx1jIUTIfLNK0).eszJ2B0a(Bitmap.class, Bitmap.class, UnitModelLoader.Factory.getInstance()).ivfTYNl("Bitmap", Bitmap.class, Bitmap.class, new ZKBAd()).zDWsfFRp(Bitmap.class, bitmapEncoder).ivfTYNl("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new pswdyn.MY3jR(resources, w7Cnq5)).ivfTYNl("BitmapDrawable", InputStream.class, BitmapDrawable.class, new pswdyn.MY3jR(resources, itX6BnZf)).ivfTYNl("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new pswdyn.MY3jR(resources, lx1jIUTIfLNK0)).zDWsfFRp(BitmapDrawable.class, new BitmapDrawableEncoder(lNd998w, bitmapEncoder)).ivfTYNl("Animation", InputStream.class, ufnph8.RFQ3AA8.class, new ufnph8.HicDZW(listDUI84, mY3jR, aAnYcst)).ivfTYNl("Animation", ByteBuffer.class, ufnph8.RFQ3AA8.class, mY3jR).zDWsfFRp(ufnph8.RFQ3AA8.class, new GifDrawableEncoder()).eszJ2B0a(qxcom4.MY3jR.class, qxcom4.MY3jR.class, UnitModelLoader.Factory.getInstance()).ivfTYNl("Bitmap", qxcom4.MY3jR.class, Bitmap.class, new ufnph8.W7Cnq5(lNd998w)).aXYSYCVY(Uri.class, Drawable.class, vVpVRy).aXYSYCVY(Uri.class, Bitmap.class, new PGzD6265(vVpVRy, lNd998w)).rtsRj(new etf31al1.MY3jR.C1353MY3jR()).eszJ2B0a(File.class, ByteBuffer.class, new ByteBufferFileLoader.Factory()).eszJ2B0a(File.class, InputStream.class, new FileLoader.StreamFactory()).aXYSYCVY(File.class, File.class, new mf06g5jt.MY3jR()).eszJ2B0a(File.class, ParcelFileDescriptor.class, new FileLoader.FileDescriptorFactory()).eszJ2B0a(File.class, File.class, UnitModelLoader.Factory.getInstance()).rtsRj(new com.bumptech.glide.load.data.Lx1jI.MY3jR(aAnYcst));
        if (ParcelFileDescriptorRewinder.aXYSYCVY()) {
            jqavh2 = jqavh;
            jqavh2.rtsRj(new ParcelFileDescriptorRewinder.MY3jR());
        } else {
            jqavh2 = jqavh;
        }
        wjevkne.W7Cnq5 w7Cnq5DUI84 = com.bumptech.glide.load.model.MY3jR.dUI84(context);
        wjevkne.W7Cnq5 w7Cnq5ELbhX59K = com.bumptech.glide.load.model.MY3jR.eLbhX59K(context);
        wjevkne.W7Cnq5 w7Cnq5IvfTYNl = com.bumptech.glide.load.model.MY3jR.ivfTYNl(context);
        Class cls = Integer.TYPE;
        jqavh2.eszJ2B0a(cls, InputStream.class, w7Cnq5DUI84).eszJ2B0a(Integer.class, InputStream.class, w7Cnq5DUI84).eszJ2B0a(cls, AssetFileDescriptor.class, w7Cnq5ELbhX59K).eszJ2B0a(Integer.class, AssetFileDescriptor.class, w7Cnq5ELbhX59K).eszJ2B0a(cls, Drawable.class, w7Cnq5IvfTYNl).eszJ2B0a(Integer.class, Drawable.class, w7Cnq5IvfTYNl).eszJ2B0a(Uri.class, InputStream.class, com.bumptech.glide.load.model.N1vNRFSd.osx7Pl0E(context)).eszJ2B0a(Uri.class, AssetFileDescriptor.class, com.bumptech.glide.load.model.N1vNRFSd.ivfTYNl(context));
        ResourceLoader.UriFactory uriFactory = new ResourceLoader.UriFactory(resources);
        ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory = new ResourceLoader.AssetFileDescriptorFactory(resources);
        ResourceLoader.StreamFactory streamFactory = new ResourceLoader.StreamFactory(resources);
        jqavh2.eszJ2B0a(Integer.class, Uri.class, uriFactory).eszJ2B0a(cls, Uri.class, uriFactory).eszJ2B0a(Integer.class, AssetFileDescriptor.class, assetFileDescriptorFactory).eszJ2B0a(cls, AssetFileDescriptor.class, assetFileDescriptorFactory).eszJ2B0a(Integer.class, InputStream.class, streamFactory).eszJ2B0a(cls, InputStream.class, streamFactory);
        jqavh2.eszJ2B0a(String.class, InputStream.class, new DataUrlLoader.StreamFactory()).eszJ2B0a(Uri.class, InputStream.class, new DataUrlLoader.StreamFactory()).eszJ2B0a(String.class, InputStream.class, new StringLoader.StreamFactory()).eszJ2B0a(String.class, ParcelFileDescriptor.class, new StringLoader.FileDescriptorFactory()).eszJ2B0a(String.class, AssetFileDescriptor.class, new StringLoader.AssetFileDescriptorFactory()).eszJ2B0a(Uri.class, InputStream.class, new AssetUriLoader.StreamFactory(context.getAssets())).eszJ2B0a(Uri.class, AssetFileDescriptor.class, new AssetUriLoader.FileDescriptorFactory(context.getAssets())).eszJ2B0a(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.Factory(context)).eszJ2B0a(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.Factory(context));
        if (i10 >= 29) {
            jqavh2.eszJ2B0a(Uri.class, InputStream.class, new QMediaStoreUriLoader.InputStreamFactory(context));
            jqavh2.eszJ2B0a(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.FileDescriptorFactory(context));
        }
        jqavh2.eszJ2B0a(Uri.class, InputStream.class, new UriLoader.StreamFactory(contentResolver)).eszJ2B0a(Uri.class, ParcelFileDescriptor.class, new UriLoader.FileDescriptorFactory(contentResolver)).eszJ2B0a(Uri.class, AssetFileDescriptor.class, new UriLoader.AssetFileDescriptorFactory(contentResolver)).eszJ2B0a(Uri.class, InputStream.class, new UrlUriLoader.StreamFactory()).eszJ2B0a(URL.class, InputStream.class, new UrlLoader.StreamFactory()).eszJ2B0a(Uri.class, File.class, new MediaStoreFileLoader.Factory(context)).eszJ2B0a(wjevkne.AAnYcst.class, InputStream.class, new HttpGlideUrlLoader.Factory()).eszJ2B0a(byte[].class, ByteBuffer.class, new ByteArrayLoader.ByteBufferFactory()).eszJ2B0a(byte[].class, InputStream.class, new ByteArrayLoader.StreamFactory()).eszJ2B0a(Uri.class, Uri.class, UnitModelLoader.Factory.getInstance()).eszJ2B0a(Drawable.class, Drawable.class, UnitModelLoader.Factory.getInstance()).aXYSYCVY(Drawable.class, Drawable.class, new soch7u.SFMiYa()).oyaOvpOs(Bitmap.class, BitmapDrawable.class, new pu9bv6dy.AAnYcst(resources)).oyaOvpOs(Bitmap.class, byte[].class, mY3jR2).oyaOvpOs(Drawable.class, byte[].class, new pu9bv6dy.RFQ3AA8(lNd998w, mY3jR2, lNd998w2)).oyaOvpOs(ufnph8.RFQ3AA8.class, byte[].class, lNd998w2);
        wtq3v5k.Lx1jI lx1jIZDWsfFRp = Qq2TyU2J.zDWsfFRp(lNd998w);
        jqavh2.aXYSYCVY(ByteBuffer.class, Bitmap.class, lx1jIZDWsfFRp);
        jqavh2.aXYSYCVY(ByteBuffer.class, BitmapDrawable.class, new pswdyn.MY3jR(resources, lx1jIZDWsfFRp));
    }

    public static void eLbhX59K(Context context, RFQ3AA8 rfq3aa8, JQAVH jqavh, List list, x74g5hxs.MY3jR mY3jR) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            x74g5hxs.AAnYcst aAnYcst = (x74g5hxs.AAnYcst) it2.next();
            try {
                aAnYcst.aXYSYCVY(context, rfq3aa8, jqavh);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + aAnYcst.getClass().getName(), e10);
            }
        }
        if (mY3jR != null) {
            mY3jR.registerComponents(context, rfq3aa8, jqavh);
        }
    }

    public static JQAVH eszJ2B0a(RFQ3AA8 rfq3aa8, List list, x74g5hxs.MY3jR mY3jR) {
        hw7y7j.LNd998w lNd998wOsx7Pl0E = rfq3aa8.osx7Pl0E();
        hw7y7j.AAnYcst aAnYcstIvfTYNl = rfq3aa8.ivfTYNl();
        Context applicationContext = rfq3aa8.rjljd6i().getApplicationContext();
        XbU7b xbU7bDUI84 = rfq3aa8.rjljd6i().dUI84();
        JQAVH jqavh = new JQAVH();
        aXYSYCVY(applicationContext, jqavh, lNd998wOsx7Pl0E, aAnYcstIvfTYNl, xbU7bDUI84);
        eLbhX59K(applicationContext, rfq3aa8, jqavh, list, mY3jR);
        return jqavh;
    }

    public static wjvz9nzo.XbU7b.AAnYcst zDWsfFRp(RFQ3AA8 rfq3aa8, List list, x74g5hxs.MY3jR mY3jR) {
        return new MY3jR(rfq3aa8, list, mY3jR);
    }
}
