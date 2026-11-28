package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.GU39Hcg;
import com.bumptech.glide.load.data.LNd998w;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QMediaStoreUriLoader implements com.bumptech.glide.load.model.AAnYcst {
    public final com.bumptech.glide.load.model.AAnYcst aXYSYCVY;
    public final com.bumptech.glide.load.model.AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public final Class zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements LNd998w {
        public static final String[] zigsCJW = {"_data"};
        public volatile boolean dNE3s;
        public final int fdmP9GD;
        public final com.bumptech.glide.load.model.AAnYcst gmzPK;
        public volatile LNd998w i2VlO;
        public final Context njNibPNp;
        public final Class pz7TsV;
        public final com.bumptech.glide.load.model.AAnYcst vo5p9AUA;
        public final HicDZW vskcqLTQ;
        public final int xINpNt2d;
        public final Uri zYD7SXW6;

        public AAnYcst(Context context, com.bumptech.glide.load.model.AAnYcst aAnYcst, com.bumptech.glide.load.model.AAnYcst aAnYcst2, Uri uri, int i10, int i11, HicDZW hicDZW, Class cls) {
            this.njNibPNp = context.getApplicationContext();
            this.vo5p9AUA = aAnYcst;
            this.gmzPK = aAnYcst2;
            this.zYD7SXW6 = uri;
            this.xINpNt2d = i10;
            this.fdmP9GD = i11;
            this.vskcqLTQ = hicDZW;
            this.pz7TsV = cls;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
            this.dNE3s = true;
            LNd998w lNd998w = this.i2VlO;
            if (lNd998w != null) {
                lNd998w.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
            LNd998w lNd998w = this.i2VlO;
            if (lNd998w != null) {
                lNd998w.cleanup();
            }
        }

        public final File dUI84(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.njNibPNp.getContentResolver().query(uri, zigsCJW, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                cursor.close();
                throw th2;
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, LNd998w.MY3jR mY3jR) {
            try {
                LNd998w lNd998wIvfTYNl = ivfTYNl();
                if (lNd998wIvfTYNl == null) {
                    mY3jR.ivfTYNl(new IllegalArgumentException("Failed to build fetcher for: " + this.zYD7SXW6));
                    return;
                }
                this.i2VlO = lNd998wIvfTYNl;
                if (this.dNE3s) {
                    cancel();
                } else {
                    lNd998wIvfTYNl.eLbhX59K(gU39Hcg, mY3jR);
                }
            } catch (FileNotFoundException e10) {
                mY3jR.ivfTYNl(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return this.pz7TsV;
        }

        public final LNd998w ivfTYNl() {
            com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jRZDWsfFRp = zDWsfFRp();
            if (mY3jRZDWsfFRp != null) {
                return mY3jRZDWsfFRp.eLbhX59K;
            }
            return null;
        }

        public final boolean osx7Pl0E() {
            return this.njNibPNp.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        public final com.bumptech.glide.load.model.AAnYcst.MY3jR zDWsfFRp() {
            if (Environment.isExternalStorageLegacy()) {
                return this.vo5p9AUA.eszJ2B0a(dUI84(this.zYD7SXW6), this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            }
            if (oil3gky.AAnYcst.eszJ2B0a(this.zYD7SXW6)) {
                return this.gmzPK.eszJ2B0a(this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            }
            return this.gmzPK.eszJ2B0a(osx7Pl0E() ? MediaStore.setRequireOriginal(this.zYD7SXW6) : this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class FileDescriptorFactory extends MY3jR {
        public FileDescriptorFactory(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class InputStreamFactory extends MY3jR {
        public InputStreamFactory(Context context) {
            super(context, InputStream.class);
        }
    }

    public QMediaStoreUriLoader(Context context, com.bumptech.glide.load.model.AAnYcst aAnYcst, com.bumptech.glide.load.model.AAnYcst aAnYcst2, Class cls) {
        this.eszJ2B0a = context.getApplicationContext();
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = aAnYcst2;
        this.zDWsfFRp = cls;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, HicDZW hicDZW) {
        return new com.bumptech.glide.load.model.AAnYcst.MY3jR(new dyjja.AAnYcst(uri), new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, uri, i10, i11, hicDZW, this.zDWsfFRp));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && oil3gky.AAnYcst.eLbhX59K(uri);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR implements W7Cnq5 {
        private final Context context;
        private final Class<Object> dataClass;

        public MY3jR(Context context, Class cls) {
            this.context = context;
            this.dataClass = cls;
        }

        @Override // wjevkne.W7Cnq5
        public final com.bumptech.glide.load.model.AAnYcst build(com.bumptech.glide.load.model.LNd998w lNd998w) {
            return new QMediaStoreUriLoader(this.context, lNd998w.zDWsfFRp(File.class, this.dataClass), lNd998w.zDWsfFRp(Uri.class, this.dataClass), this.dataClass);
        }

        @Override // wjevkne.W7Cnq5
        public final void teardown() {
        }
    }
}
