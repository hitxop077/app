package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS implements LNd998w {
    public Object gmzPK;
    public final Uri njNibPNp;
    public final ContentResolver vo5p9AUA;

    public Bv3FS(ContentResolver contentResolver, Uri uri) {
        this.vo5p9AUA = contentResolver;
        this.njNibPNp = uri;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public wtq3v5k.MY3jR aXYSYCVY() {
        return wtq3v5k.MY3jR.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cleanup() {
        Object obj = this.gmzPK;
        if (obj != null) {
            try {
                zDWsfFRp(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public final void eLbhX59K(com.bumptech.glide.GU39Hcg gU39Hcg, LNd998w.MY3jR mY3jR) {
        try {
            Object objIvfTYNl = ivfTYNl(this.njNibPNp, this.vo5p9AUA);
            this.gmzPK = objIvfTYNl;
            mY3jR.zDWsfFRp(objIvfTYNl);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("LocalUriFetcher", 3);
            mY3jR.ivfTYNl(e10);
        }
    }

    public abstract Object ivfTYNl(Uri uri, ContentResolver contentResolver);

    public abstract void zDWsfFRp(Object obj);

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cancel() {
    }
}
