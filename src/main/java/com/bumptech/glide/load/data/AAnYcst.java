package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst implements LNd998w {
    public Object gmzPK;
    public final String njNibPNp;
    public final AssetManager vo5p9AUA;

    public AAnYcst(AssetManager assetManager, String str) {
        this.vo5p9AUA = assetManager;
        this.njNibPNp = str;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public wtq3v5k.MY3jR aXYSYCVY() {
        return wtq3v5k.MY3jR.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cleanup() {
        Object obj = this.gmzPK;
        if (obj == null) {
            return;
        }
        try {
            zDWsfFRp(obj);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void eLbhX59K(com.bumptech.glide.GU39Hcg gU39Hcg, LNd998w.MY3jR mY3jR) {
        try {
            Object objIvfTYNl = ivfTYNl(this.vo5p9AUA, this.njNibPNp);
            this.gmzPK = objIvfTYNl;
            mY3jR.zDWsfFRp(objIvfTYNl);
        } catch (IOException e10) {
            Log.isLoggable("AssetPathFetcher", 3);
            mY3jR.ivfTYNl(e10);
        }
    }

    public abstract Object ivfTYNl(AssetManager assetManager, String str);

    public abstract void zDWsfFRp(Object obj);

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cancel() {
    }
}
