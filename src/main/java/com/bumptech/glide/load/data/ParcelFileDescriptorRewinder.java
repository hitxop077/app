package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements N1vNRFSd {
    public final InternalRewinder eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class InternalRewinder {
        public final ParcelFileDescriptor eszJ2B0a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.eszJ2B0a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() throws IOException {
            try {
                Os.lseek(this.eszJ2B0a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.eszJ2B0a;
            } catch (ErrnoException e10) {
                throw new IOException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd.MY3jR {
        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd aXYSYCVY(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        public Class eszJ2B0a() {
            return ParcelFileDescriptor.class;
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.eszJ2B0a = new InternalRewinder(parcelFileDescriptor);
    }

    public static boolean aXYSYCVY() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.N1vNRFSd
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor eszJ2B0a() {
        return this.eszJ2B0a.rewind();
    }

    @Override // com.bumptech.glide.load.data.N1vNRFSd
    public void cleanup() {
    }
}
