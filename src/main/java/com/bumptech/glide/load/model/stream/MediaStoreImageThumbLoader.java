package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.model.AAnYcst;
import com.bumptech.glide.load.model.LNd998w;
import oil3gky.RFQ3AA8;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MediaStoreImageThumbLoader implements AAnYcst {
    public final Context eszJ2B0a;

    public MediaStoreImageThumbLoader(Context context) {
        this.eszJ2B0a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, HicDZW hicDZW) {
        if (oil3gky.AAnYcst.ivfTYNl(i10, i11)) {
            return new AAnYcst.MY3jR(new dyjja.AAnYcst(uri), RFQ3AA8.ivfTYNl(this.eszJ2B0a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return oil3gky.AAnYcst.aXYSYCVY(uri);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Factory implements W7Cnq5 {
        private final Context context;

        public Factory(Context context) {
            this.context = context;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new MediaStoreImageThumbLoader(this.context);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
