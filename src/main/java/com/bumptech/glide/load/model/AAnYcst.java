package com.bumptech.glide.load.model;

import java.util.Collections;
import java.util.List;
import wjvz9nzo.Lx1jI;
import wtq3v5k.HicDZW;
import wtq3v5k.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class MY3jR {
        public final List aXYSYCVY;
        public final com.bumptech.glide.load.data.LNd998w eLbhX59K;
        public final XbU7b eszJ2B0a;

        public MY3jR(XbU7b xbU7b, com.bumptech.glide.load.data.LNd998w lNd998w) {
            this(xbU7b, Collections.EMPTY_LIST, lNd998w);
        }

        public MY3jR(XbU7b xbU7b, List list, com.bumptech.glide.load.data.LNd998w lNd998w) {
            this.eszJ2B0a = (XbU7b) Lx1jI.zDWsfFRp(xbU7b);
            this.aXYSYCVY = (List) Lx1jI.zDWsfFRp(list);
            this.eLbhX59K = (com.bumptech.glide.load.data.LNd998w) Lx1jI.zDWsfFRp(lNd998w);
        }
    }

    boolean aXYSYCVY(Object obj);

    MY3jR eszJ2B0a(Object obj, int i10, int i11, HicDZW hicDZW);
}
