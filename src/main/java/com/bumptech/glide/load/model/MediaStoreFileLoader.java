package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.GU39Hcg;
import java.io.File;
import java.io.FileNotFoundException;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MediaStoreFileLoader implements AAnYcst {
    public final Context eszJ2B0a;

    public MediaStoreFileLoader(Context context) {
        this.eszJ2B0a = context;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, HicDZW hicDZW) {
        return new AAnYcst.MY3jR(new dyjja.AAnYcst(uri), new MY3jR(this.eszJ2B0a, uri));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return oil3gky.AAnYcst.eLbhX59K(uri);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements com.bumptech.glide.load.data.LNd998w {
        public static final String[] gmzPK = {"_data"};
        public final Context njNibPNp;
        public final Uri vo5p9AUA;

        public MY3jR(Context context, Uri uri) {
            this.njNibPNp = context;
            this.vo5p9AUA = uri;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            Cursor cursorQuery = this.njNibPNp.getContentResolver().query(this.vo5p9AUA, gmzPK, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                mY3jR.zDWsfFRp(new File(string));
                return;
            }
            mY3jR.ivfTYNl(new FileNotFoundException("Failed to find file path for: " + this.vo5p9AUA));
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class Factory implements W7Cnq5 {
        private final Context context;

        public Factory(Context context) {
            this.context = context;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new MediaStoreFileLoader(this.context);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
