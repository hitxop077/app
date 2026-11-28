package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements com.bumptech.glide.load.model.AAnYcst {
    public final com.bumptech.glide.load.model.AAnYcst aXYSYCVY;
    public final Context eszJ2B0a;

    public N1vNRFSd(Context context, com.bumptech.glide.load.model.AAnYcst aAnYcst) {
        this.eszJ2B0a = context.getApplicationContext();
        this.aXYSYCVY = aAnYcst;
    }

    public static W7Cnq5 ivfTYNl(Context context) {
        return new MY3jR(context);
    }

    public static W7Cnq5 osx7Pl0E(Context context) {
        return new AAnYcst(context);
    }

    public final com.bumptech.glide.load.model.AAnYcst.MY3jR dUI84(Uri uri, int i10, int i11, HicDZW hicDZW) {
        try {
            int i12 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i12 != 0) {
                return this.aXYSYCVY.eszJ2B0a(Integer.valueOf(i12), i10, i11, hicDZW);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                uri.toString();
            }
            return null;
        } catch (NumberFormatException unused) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Objects.toString(uri);
            }
            return null;
        }
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, HicDZW hicDZW) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return dUI84(uri, i10, i11, hicDZW);
        }
        if (pathSegments.size() == 2) {
            return oZ7qYn(uri, i10, i11, hicDZW);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        uri.toString();
        return null;
    }

    public final com.bumptech.glide.load.model.AAnYcst.MY3jR oZ7qYn(Uri uri, int i10, int i11, HicDZW hicDZW) {
        List<String> pathSegments = uri.getPathSegments();
        String str = pathSegments.get(0);
        int identifier = this.eszJ2B0a.getResources().getIdentifier(pathSegments.get(1), str, this.eszJ2B0a.getPackageName());
        if (identifier != 0) {
            return this.aXYSYCVY.eszJ2B0a(Integer.valueOf(identifier), i10, i11, hicDZW);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        uri.toString();
        return null;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.eszJ2B0a.getPackageName().equals(uri.getAuthority());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements W7Cnq5 {
        public final Context eszJ2B0a;

        public AAnYcst(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(LNd998w lNd998w) {
            return new N1vNRFSd(this.eszJ2B0a, lNd998w.zDWsfFRp(Integer.class, InputStream.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements W7Cnq5 {
        public final Context eszJ2B0a;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(LNd998w lNd998w) {
            return new N1vNRFSd(this.eszJ2B0a, lNd998w.zDWsfFRp(Integer.class, AssetFileDescriptor.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
