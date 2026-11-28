package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p4g65ppv.VI3TfJlk;
import sctyryv.W7Cnq5;
import wodoxfe.HicDZW;
import xg1i86h.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd extends RFQ3AA8.AbstractC0599RFQ3AA8 {
    public static final MY3jR qLLw0g = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8.GU39Hcg {
        public final sctyryv.N1vNRFSd aXYSYCVY;
        public ThreadPoolExecutor dUI84;
        public final MY3jR eLbhX59K;
        public final Context eszJ2B0a;
        public Handler ivfTYNl;
        public RFQ3AA8.HicDZW oZ7qYn;
        public Executor osx7Pl0E;
        public ContentObserver rjljd6i;
        public final Object zDWsfFRp = new Object();
        public Runnable zPJpxWz;

        public AAnYcst(Context context, sctyryv.N1vNRFSd n1vNRFSd, MY3jR mY3jR) {
            HicDZW.oZ7qYn(context, "Context cannot be null");
            HicDZW.oZ7qYn(n1vNRFSd, "FontRequest cannot be null");
            this.eszJ2B0a = context.getApplicationContext();
            this.aXYSYCVY = n1vNRFSd;
            this.eLbhX59K = mY3jR;
        }

        public final void aXYSYCVY() {
            synchronized (this.zDWsfFRp) {
                try {
                    this.oZ7qYn = null;
                    ContentObserver contentObserver = this.rjljd6i;
                    if (contentObserver != null) {
                        this.eLbhX59K.eLbhX59K(this.eszJ2B0a, contentObserver);
                        this.rjljd6i = null;
                    }
                    Handler handler = this.ivfTYNl;
                    if (handler != null) {
                        handler.removeCallbacks(this.zPJpxWz);
                    }
                    this.ivfTYNl = null;
                    ThreadPoolExecutor threadPoolExecutor = this.dUI84;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.osx7Pl0E = null;
                    this.dUI84 = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void eLbhX59K() {
            synchronized (this.zDWsfFRp) {
                try {
                    if (this.oZ7qYn == null) {
                        return;
                    }
                    try {
                        W7Cnq5.AAnYcst aAnYcstIvfTYNl = ivfTYNl();
                        int iAXYSYCVY = aAnYcstIvfTYNl.aXYSYCVY();
                        if (iAXYSYCVY == 2) {
                            synchronized (this.zDWsfFRp) {
                            }
                        }
                        if (iAXYSYCVY != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iAXYSYCVY + ")");
                        }
                        try {
                            VI3TfJlk.eszJ2B0a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceEszJ2B0a = this.eLbhX59K.eszJ2B0a(this.eszJ2B0a, aAnYcstIvfTYNl);
                            ByteBuffer byteBufferOsx7Pl0E = ItX6BnZf.osx7Pl0E(this.eszJ2B0a, null, aAnYcstIvfTYNl.ivfTYNl());
                            if (byteBufferOsx7Pl0E == null || typefaceEszJ2B0a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            XbU7b xbU7bAXYSYCVY = XbU7b.aXYSYCVY(typefaceEszJ2B0a, byteBufferOsx7Pl0E);
                            VI3TfJlk.aXYSYCVY();
                            synchronized (this.zDWsfFRp) {
                                try {
                                    RFQ3AA8.HicDZW hicDZW = this.oZ7qYn;
                                    if (hicDZW != null) {
                                        hicDZW.aXYSYCVY(xbU7bAXYSYCVY);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            aXYSYCVY();
                        } catch (Throwable th3) {
                            VI3TfJlk.aXYSYCVY();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        synchronized (this.zDWsfFRp) {
                            try {
                                RFQ3AA8.HicDZW hicDZW2 = this.oZ7qYn;
                                if (hicDZW2 != null) {
                                    hicDZW2.eszJ2B0a(th4);
                                }
                                aXYSYCVY();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }

        @Override // androidx.emoji2.text.RFQ3AA8.GU39Hcg
        public void eszJ2B0a(RFQ3AA8.HicDZW hicDZW) {
            HicDZW.oZ7qYn(hicDZW, "LoaderCallback cannot be null");
            synchronized (this.zDWsfFRp) {
                this.oZ7qYn = hicDZW;
            }
            zDWsfFRp();
        }

        public final W7Cnq5.AAnYcst ivfTYNl() {
            try {
                W7Cnq5.MY3jR mY3jRAXYSYCVY = this.eLbhX59K.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY);
                if (mY3jRAXYSYCVY.ivfTYNl() == 0) {
                    W7Cnq5.AAnYcst[] aAnYcstArrELbhX59K = mY3jRAXYSYCVY.eLbhX59K();
                    if (aAnYcstArrELbhX59K == null || aAnYcstArrELbhX59K.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return aAnYcstArrELbhX59K[0];
                }
                throw new RuntimeException("fetchFonts failed (" + mY3jRAXYSYCVY.ivfTYNl() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        public void osx7Pl0E(Executor executor) {
            synchronized (this.zDWsfFRp) {
                this.osx7Pl0E = executor;
            }
        }

        public void zDWsfFRp() {
            synchronized (this.zDWsfFRp) {
                try {
                    if (this.oZ7qYn == null) {
                        return;
                    }
                    if (this.osx7Pl0E == null) {
                        ThreadPoolExecutor threadPoolExecutorAXYSYCVY = jprnsn9.AAnYcst.aXYSYCVY("emojiCompat");
                        this.dUI84 = threadPoolExecutorAXYSYCVY;
                        this.osx7Pl0E = threadPoolExecutorAXYSYCVY;
                    }
                    this.osx7Pl0E.execute(new Runnable() { // from class: jprnsn9.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.eLbhX59K();
                        }
                    });
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public W7Cnq5.MY3jR aXYSYCVY(Context context, sctyryv.N1vNRFSd n1vNRFSd) {
            return W7Cnq5.aXYSYCVY(context, null, n1vNRFSd);
        }

        public void eLbhX59K(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }

        public Typeface eszJ2B0a(Context context, W7Cnq5.AAnYcst aAnYcst) {
            return W7Cnq5.eszJ2B0a(context, null, new W7Cnq5.AAnYcst[]{aAnYcst});
        }
    }

    public N1vNRFSd(Context context, sctyryv.N1vNRFSd n1vNRFSd) {
        super(new AAnYcst(context, n1vNRFSd, qLLw0g));
    }

    public N1vNRFSd eLbhX59K(Executor executor) {
        ((AAnYcst) eszJ2B0a()).osx7Pl0E(executor);
        return this;
    }
}
