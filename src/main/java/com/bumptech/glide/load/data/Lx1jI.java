package com.bumptech.glide.load.data;

import java.io.InputStream;
import pswdyn.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI implements N1vNRFSd {
    public final IMpOqqn eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd.MY3jR {
        public final hw7y7j.AAnYcst eszJ2B0a;

        public MY3jR(hw7y7j.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd aXYSYCVY(InputStream inputStream) {
            return new Lx1jI(inputStream, this.eszJ2B0a);
        }

        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        public Class eszJ2B0a() {
            return InputStream.class;
        }
    }

    public Lx1jI(InputStream inputStream, hw7y7j.AAnYcst aAnYcst) {
        IMpOqqn iMpOqqn = new IMpOqqn(inputStream, aAnYcst);
        this.eszJ2B0a = iMpOqqn;
        iMpOqqn.mark(5242880);
    }

    public void aXYSYCVY() {
        this.eszJ2B0a.ivfTYNl();
    }

    @Override // com.bumptech.glide.load.data.N1vNRFSd
    public void cleanup() {
        this.eszJ2B0a.osx7Pl0E();
    }

    @Override // com.bumptech.glide.load.data.N1vNRFSd
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public InputStream eszJ2B0a() {
        this.eszJ2B0a.reset();
        return this.eszJ2B0a;
    }
}
