package com.bumptech.glide.integration.webp.decoder;

import android.util.Log;
import d14g6x.Jg4Z0Io9;
import ffhdx.Lx1jI;
import java.io.File;
import java.io.IOException;
import wjvz9nzo.MY3jR;
import wtq3v5k.Bv3FS;
import wtq3v5k.HicDZW;
import wtq3v5k.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class WebpDrawableEncoder implements Bv3FS {
    private static final String TAG = "WebpEncoder";

    @Override // wtq3v5k.Bv3FS
    public RFQ3AA8 getEncodeStrategy(HicDZW hicDZW) {
        return RFQ3AA8.SOURCE;
    }

    @Override // wtq3v5k.LNd998w
    public boolean encode(Jg4Z0Io9 jg4Z0Io9, File file, HicDZW hicDZW) throws Throwable {
        try {
            MY3jR.osx7Pl0E(((Lx1jI) jg4Z0Io9.get()).eLbhX59K(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable(TAG, 5);
            return false;
        }
    }
}
