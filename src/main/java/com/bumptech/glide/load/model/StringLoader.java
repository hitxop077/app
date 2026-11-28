package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class StringLoader implements AAnYcst {
    public final AAnYcst eszJ2B0a;

    public StringLoader(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public static Uri ivfTYNl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return osx7Pl0E(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? osx7Pl0E(str) : uri;
    }

    public static Uri osx7Pl0E(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(String str, int i10, int i11, HicDZW hicDZW) {
        Uri uriIvfTYNl = ivfTYNl(str);
        if (uriIvfTYNl == null || !this.eszJ2B0a.aXYSYCVY(uriIvfTYNl)) {
            return null;
        }
        return this.eszJ2B0a.eszJ2B0a(uriIvfTYNl, i10, i11, hicDZW);
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(String str) {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class AssetFileDescriptorFactory implements W7Cnq5 {
        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new StringLoader(lNd998w.zDWsfFRp(Uri.class, AssetFileDescriptor.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class FileDescriptorFactory implements W7Cnq5 {
        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new StringLoader(lNd998w.zDWsfFRp(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class StreamFactory implements W7Cnq5 {
        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new StringLoader(lNd998w.zDWsfFRp(Uri.class, InputStream.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
