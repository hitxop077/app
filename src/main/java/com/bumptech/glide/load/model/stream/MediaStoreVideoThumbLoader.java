package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.model.AAnYcst;
import com.bumptech.glide.load.model.LNd998w;
import oil3gky.RFQ3AA8;
import pswdyn.Qq2TyU2J;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MediaStoreVideoThumbLoader implements AAnYcst {
    public final Context eszJ2B0a;

    public MediaStoreVideoThumbLoader(Context context) {
        this.eszJ2B0a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, HicDZW hicDZW) {
        if (oil3gky.AAnYcst.ivfTYNl(i10, i11) && ivfTYNl(hicDZW)) {
            return new AAnYcst.MY3jR(new dyjja.AAnYcst(uri), RFQ3AA8.osx7Pl0E(this.eszJ2B0a, uri));
        }
        return null;
    }

    public final boolean ivfTYNl(HicDZW hicDZW) {
        Long l10 = (Long) hicDZW.eLbhX59K(Qq2TyU2J.zDWsfFRp);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return oil3gky.AAnYcst.zDWsfFRp(uri);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Factory implements W7Cnq5 {
        private final Context context;

        public Factory(Context context) {
            this.context = context;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new MediaStoreVideoThumbLoader(this.context);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
