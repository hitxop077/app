package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ResourceLoader implements AAnYcst {
    public final Resources aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    public ResourceLoader(Resources resources, AAnYcst aAnYcst) {
        this.aXYSYCVY = resources;
        this.eszJ2B0a = aAnYcst;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(Integer num, int i10, int i11, HicDZW hicDZW) {
        Uri uriZDWsfFRp = zDWsfFRp(num);
        if (uriZDWsfFRp == null) {
            return null;
        }
        return this.eszJ2B0a.eszJ2B0a(uriZDWsfFRp, i10, i11, hicDZW);
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Integer num) {
        return true;
    }

    public final Uri zDWsfFRp(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.aXYSYCVY.getResourcePackageName(num.intValue()) + '/' + this.aXYSYCVY.getResourceTypeName(num.intValue()) + '/' + this.aXYSYCVY.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException unused) {
            Log.isLoggable("ResourceLoader", 5);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Deprecated
    public static class FileDescriptorFactory implements W7Cnq5 {
        private final Resources resources;

        public FileDescriptorFactory(Resources resources) {
            this.resources = resources;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new ResourceLoader(this.resources, lNd998w.zDWsfFRp(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AssetFileDescriptorFactory implements W7Cnq5 {
        private final Resources resources;

        public AssetFileDescriptorFactory(Resources resources) {
            this.resources = resources;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new ResourceLoader(this.resources, lNd998w.zDWsfFRp(Uri.class, AssetFileDescriptor.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class StreamFactory implements W7Cnq5 {
        private final Resources resources;

        public StreamFactory(Resources resources) {
            this.resources = resources;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new ResourceLoader(this.resources, lNd998w.zDWsfFRp(Uri.class, InputStream.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class UriFactory implements W7Cnq5 {
        private final Resources resources;

        public UriFactory(Resources resources) {
            this.resources = resources;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new ResourceLoader(this.resources, UnitModelLoader.eLbhX59K());
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
