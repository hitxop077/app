package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public static volatile RFQ3AA8 rJCQt16;
    public final Set aXYSYCVY;
    public final JQAVH dUI84;
    public final AAnYcst ivfTYNl;
    public final boolean oZ7qYn;
    public final GU39Hcg osx7Pl0E;
    public final int q1ORKN;
    public final boolean qLLw0g;
    public final boolean rjljd6i;
    public final int uTIfLNK0;
    public final N1vNRFSd uYRSwDm;
    public final int[] zPJpxWz;
    public static final Object yxejkub = new Object();
    public static final Object mTWLV = new Object();
    public final ReadWriteLock eszJ2B0a = new ReentrantReadWriteLock();
    public volatile int eLbhX59K = 3;
    public final Handler zDWsfFRp = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final RFQ3AA8 eszJ2B0a;

        public AAnYcst(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        public abstract int aXYSYCVY(CharSequence charSequence, int i10);

        public abstract void eLbhX59K();

        public abstract int eszJ2B0a(CharSequence charSequence, int i10);

        public abstract void ivfTYNl(EditorInfo editorInfo);

        public abstract CharSequence zDWsfFRp(CharSequence charSequence, int i10, int i11, int i12, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GU39Hcg {
        void eszJ2B0a(HicDZW hicDZW);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class HicDZW {
        public abstract void aXYSYCVY(androidx.emoji2.text.XbU7b xbU7b);

        public abstract void eszJ2B0a(Throwable th2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface JQAVH {
        jprnsn9.N1vNRFSd eszJ2B0a(jprnsn9.HicDZW hicDZW);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements JQAVH {
        @Override // androidx.emoji2.text.RFQ3AA8.JQAVH
        public jprnsn9.N1vNRFSd eszJ2B0a(jprnsn9.HicDZW hicDZW) {
            return new jprnsn9.JQAVH(hicDZW);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public volatile androidx.emoji2.text.LNd998w aXYSYCVY;
        public volatile androidx.emoji2.text.XbU7b eLbhX59K;

        /* JADX INFO: renamed from: androidx.emoji2.text.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0598MY3jR extends HicDZW {
            public C0598MY3jR() {
            }

            @Override // androidx.emoji2.text.RFQ3AA8.HicDZW
            public void aXYSYCVY(androidx.emoji2.text.XbU7b xbU7b) {
                MY3jR.this.osx7Pl0E(xbU7b);
            }

            @Override // androidx.emoji2.text.RFQ3AA8.HicDZW
            public void eszJ2B0a(Throwable th2) {
                MY3jR.this.eszJ2B0a.mTWLV(th2);
            }
        }

        public MY3jR(RFQ3AA8 rfq3aa8) {
            super(rfq3aa8);
        }

        @Override // androidx.emoji2.text.RFQ3AA8.AAnYcst
        public int aXYSYCVY(CharSequence charSequence, int i10) {
            return this.aXYSYCVY.eLbhX59K(charSequence, i10);
        }

        @Override // androidx.emoji2.text.RFQ3AA8.AAnYcst
        public void eLbhX59K() {
            try {
                this.eszJ2B0a.osx7Pl0E.eszJ2B0a(new C0598MY3jR());
            } catch (Throwable th2) {
                this.eszJ2B0a.mTWLV(th2);
            }
        }

        @Override // androidx.emoji2.text.RFQ3AA8.AAnYcst
        public int eszJ2B0a(CharSequence charSequence, int i10) {
            return this.aXYSYCVY.aXYSYCVY(charSequence, i10);
        }

        @Override // androidx.emoji2.text.RFQ3AA8.AAnYcst
        public void ivfTYNl(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.eLbhX59K.ivfTYNl());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.eszJ2B0a.oZ7qYn);
        }

        public void osx7Pl0E(androidx.emoji2.text.XbU7b xbU7b) {
            if (xbU7b == null) {
                this.eszJ2B0a.mTWLV(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.eLbhX59K = xbU7b;
            androidx.emoji2.text.XbU7b xbU7b2 = this.eLbhX59K;
            JQAVH jqavh = this.eszJ2B0a.dUI84;
            N1vNRFSd n1vNRFSd = this.eszJ2B0a.uYRSwDm;
            RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            this.aXYSYCVY = new androidx.emoji2.text.LNd998w(xbU7b2, jqavh, n1vNRFSd, rfq3aa8.rjljd6i, rfq3aa8.zPJpxWz, jprnsn9.LNd998w.eszJ2B0a());
            this.eszJ2B0a.rJCQt16();
        }

        @Override // androidx.emoji2.text.RFQ3AA8.AAnYcst
        public CharSequence zDWsfFRp(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.aXYSYCVY.zPJpxWz(charSequence, i10, i11, i12, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        boolean eszJ2B0a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC0599RFQ3AA8 {
        public JQAVH aXYSYCVY;
        public boolean dUI84;
        public boolean eLbhX59K;
        public final GU39Hcg eszJ2B0a;
        public int[] ivfTYNl;
        public Set osx7Pl0E;
        public boolean zDWsfFRp;
        public int oZ7qYn = -16711936;
        public int rjljd6i = 0;
        public N1vNRFSd zPJpxWz = new androidx.emoji2.text.AAnYcst();

        public AbstractC0599RFQ3AA8(GU39Hcg gU39Hcg) {
            wodoxfe.HicDZW.oZ7qYn(gU39Hcg, "metadataLoader cannot be null.");
            this.eszJ2B0a = gU39Hcg;
        }

        public AbstractC0599RFQ3AA8 aXYSYCVY(int i10) {
            this.rjljd6i = i10;
            return this;
        }

        public final GU39Hcg eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 implements Runnable {
        public final int gmzPK;
        public final List njNibPNp;
        public final Throwable vo5p9AUA;

        public W7Cnq5(XbU7b xbU7b, int i10) {
            this(Arrays.asList((XbU7b) wodoxfe.HicDZW.oZ7qYn(xbU7b, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.njNibPNp.size();
            int i10 = 0;
            if (this.gmzPK != 1) {
                while (i10 < size) {
                    ((XbU7b) this.njNibPNp.get(i10)).eszJ2B0a(this.vo5p9AUA);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((XbU7b) this.njNibPNp.get(i10)).aXYSYCVY();
                    i10++;
                }
            }
        }

        public W7Cnq5(Collection collection, int i10) {
            this(collection, i10, null);
        }

        public W7Cnq5(Collection collection, int i10, Throwable th2) {
            wodoxfe.HicDZW.oZ7qYn(collection, "initCallbacks cannot be null");
            this.njNibPNp = new ArrayList(collection);
            this.gmzPK = i10;
            this.vo5p9AUA = th2;
        }
    }

    public RFQ3AA8(AbstractC0599RFQ3AA8 abstractC0599RFQ3AA8) {
        this.oZ7qYn = abstractC0599RFQ3AA8.eLbhX59K;
        this.rjljd6i = abstractC0599RFQ3AA8.zDWsfFRp;
        this.zPJpxWz = abstractC0599RFQ3AA8.ivfTYNl;
        this.qLLw0g = abstractC0599RFQ3AA8.dUI84;
        this.q1ORKN = abstractC0599RFQ3AA8.oZ7qYn;
        this.osx7Pl0E = abstractC0599RFQ3AA8.eszJ2B0a;
        this.uTIfLNK0 = abstractC0599RFQ3AA8.rjljd6i;
        this.uYRSwDm = abstractC0599RFQ3AA8.zPJpxWz;
        androidx.collection.AAnYcst aAnYcst = new androidx.collection.AAnYcst();
        this.aXYSYCVY = aAnYcst;
        JQAVH jqavh = abstractC0599RFQ3AA8.aXYSYCVY;
        this.dUI84 = jqavh == null ? new LNd998w() : jqavh;
        Set set = abstractC0599RFQ3AA8.osx7Pl0E;
        if (set != null && !set.isEmpty()) {
            aAnYcst.addAll(abstractC0599RFQ3AA8.osx7Pl0E);
        }
        this.ivfTYNl = new MY3jR(this);
        yxejkub();
    }

    public static RFQ3AA8 eLbhX59K() {
        RFQ3AA8 rfq3aa8;
        synchronized (yxejkub) {
            rfq3aa8 = rJCQt16;
            wodoxfe.HicDZW.zPJpxWz(rfq3aa8 != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return rfq3aa8;
    }

    public static boolean oZ7qYn(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.LNd998w.zDWsfFRp(inputConnection, editable, i10, i11, z10);
    }

    public static boolean qLLw0g() {
        return rJCQt16 != null;
    }

    public static boolean rjljd6i(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.LNd998w.ivfTYNl(editable, i10, keyEvent);
    }

    public static RFQ3AA8 zPJpxWz(AbstractC0599RFQ3AA8 abstractC0599RFQ3AA8) {
        RFQ3AA8 rfq3aa8;
        RFQ3AA8 rfq3aa9 = rJCQt16;
        if (rfq3aa9 != null) {
            return rfq3aa9;
        }
        synchronized (yxejkub) {
            try {
                rfq3aa8 = rJCQt16;
                if (rfq3aa8 == null) {
                    rfq3aa8 = new RFQ3AA8(abstractC0599RFQ3AA8);
                    rJCQt16 = rfq3aa8;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rfq3aa8;
    }

    public void bsO5Vo(XbU7b xbU7b) {
        wodoxfe.HicDZW.oZ7qYn(xbU7b, "initCallback cannot be null");
        this.eszJ2B0a.writeLock().lock();
        try {
            if (this.eLbhX59K == 1 || this.eLbhX59K == 2) {
                this.zDWsfFRp.post(new W7Cnq5(xbU7b, this.eLbhX59K));
            } else {
                this.aXYSYCVY.add(xbU7b);
            }
        } finally {
            this.eszJ2B0a.writeLock().unlock();
        }
    }

    public void c1pvtY(EditorInfo editorInfo) {
        if (!uTIfLNK0() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.ivfTYNl.ivfTYNl(editorInfo);
    }

    public int dUI84() {
        this.eszJ2B0a.readLock().lock();
        try {
            return this.eLbhX59K;
        } finally {
            this.eszJ2B0a.readLock().unlock();
        }
    }

    public int ivfTYNl() {
        return this.q1ORKN;
    }

    public CharSequence jAM6dcNA(CharSequence charSequence) {
        return rtsRj(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public void mTWLV(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.eszJ2B0a.writeLock().lock();
        try {
            this.eLbhX59K = 2;
            arrayList.addAll(this.aXYSYCVY);
            this.aXYSYCVY.clear();
            this.eszJ2B0a.writeLock().unlock();
            this.zDWsfFRp.post(new W7Cnq5(arrayList, this.eLbhX59K, th2));
        } catch (Throwable th3) {
            this.eszJ2B0a.writeLock().unlock();
            throw th3;
        }
    }

    public CharSequence n84TFkA9(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        wodoxfe.HicDZW.zPJpxWz(uTIfLNK0(), "Not initialized yet");
        wodoxfe.HicDZW.ivfTYNl(i10, "start cannot be negative");
        wodoxfe.HicDZW.ivfTYNl(i11, "end cannot be negative");
        wodoxfe.HicDZW.ivfTYNl(i12, "maxEmojiCount cannot be negative");
        wodoxfe.HicDZW.aXYSYCVY(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        wodoxfe.HicDZW.aXYSYCVY(i10 <= charSequence.length(), "start should be < than charSequence length");
        wodoxfe.HicDZW.aXYSYCVY(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.oZ7qYn : false;
        } else {
            z10 = true;
        }
        return this.ivfTYNl.zDWsfFRp(charSequence, i10, i11, i12, z10);
    }

    public int osx7Pl0E(CharSequence charSequence, int i10) {
        return this.ivfTYNl.aXYSYCVY(charSequence, i10);
    }

    public CharSequence oyaOvpOs(CharSequence charSequence, int i10, int i11, int i12) {
        return n84TFkA9(charSequence, i10, i11, i12, 0);
    }

    public boolean q1ORKN() {
        return this.qLLw0g;
    }

    public void rJCQt16() {
        ArrayList arrayList = new ArrayList();
        this.eszJ2B0a.writeLock().lock();
        try {
            this.eLbhX59K = 1;
            arrayList.addAll(this.aXYSYCVY);
            this.aXYSYCVY.clear();
            this.eszJ2B0a.writeLock().unlock();
            this.zDWsfFRp.post(new W7Cnq5(arrayList, this.eLbhX59K));
        } catch (Throwable th2) {
            this.eszJ2B0a.writeLock().unlock();
            throw th2;
        }
    }

    public CharSequence rtsRj(CharSequence charSequence, int i10, int i11) {
        return oyaOvpOs(charSequence, i10, i11, IntCompanionObject.MAX_VALUE);
    }

    public void sMxPLer(XbU7b xbU7b) {
        wodoxfe.HicDZW.oZ7qYn(xbU7b, "initCallback cannot be null");
        this.eszJ2B0a.writeLock().lock();
        try {
            this.aXYSYCVY.remove(xbU7b);
        } finally {
            this.eszJ2B0a.writeLock().unlock();
        }
    }

    public final boolean uTIfLNK0() {
        return dUI84() == 1;
    }

    public void uYRSwDm() {
        wodoxfe.HicDZW.zPJpxWz(this.uTIfLNK0 == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (uTIfLNK0()) {
            return;
        }
        this.eszJ2B0a.writeLock().lock();
        try {
            if (this.eLbhX59K == 0) {
                this.eszJ2B0a.writeLock().unlock();
                return;
            }
            this.eLbhX59K = 0;
            this.eszJ2B0a.writeLock().unlock();
            this.ivfTYNl.eLbhX59K();
        } catch (Throwable th2) {
            this.eszJ2B0a.writeLock().unlock();
            throw th2;
        }
    }

    public final void yxejkub() {
        this.eszJ2B0a.writeLock().lock();
        try {
            if (this.uTIfLNK0 == 0) {
                this.eLbhX59K = 0;
            }
            this.eszJ2B0a.writeLock().unlock();
            if (dUI84() == 0) {
                this.ivfTYNl.eLbhX59K();
            }
        } catch (Throwable th2) {
            this.eszJ2B0a.writeLock().unlock();
            throw th2;
        }
    }

    public int zDWsfFRp(CharSequence charSequence, int i10) {
        return this.ivfTYNl.eszJ2B0a(charSequence, i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public void aXYSYCVY() {
        }

        public void eszJ2B0a(Throwable th2) {
        }
    }
}
