package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import d14g6x.Jg4Z0Io9;
import hw7y7j.LNd998w;
import java.io.File;
import wtq3v5k.Bv3FS;
import wtq3v5k.HicDZW;
import wtq3v5k.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class BitmapDrawableEncoder implements Bv3FS {
    private final LNd998w bitmapPool;
    private final Bv3FS encoder;

    public BitmapDrawableEncoder(LNd998w lNd998w, Bv3FS bv3FS) {
        this.bitmapPool = lNd998w;
        this.encoder = bv3FS;
    }

    @Override // wtq3v5k.Bv3FS
    public RFQ3AA8 getEncodeStrategy(HicDZW hicDZW) {
        return this.encoder.getEncodeStrategy(hicDZW);
    }

    @Override // wtq3v5k.LNd998w
    public boolean encode(Jg4Z0Io9 jg4Z0Io9, File file, HicDZW hicDZW) {
        return this.encoder.encode(new pswdyn.LNd998w(((BitmapDrawable) jg4Z0Io9.get()).getBitmap(), this.bitmapPool), file, hicDZW);
    }
}
