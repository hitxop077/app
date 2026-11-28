package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.RkdvoZ;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p4g65ppv.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements d3p77zx.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends androidx.emoji2.text.RFQ3AA8.AbstractC0599RFQ3AA8 {
        public AAnYcst(Context context) {
            super(new RFQ3AA8(context));
            aXYSYCVY(1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                VI3TfJlk.eszJ2B0a("EmojiCompat.EmojiCompatInitializer.run");
                if (androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
                    androidx.emoji2.text.RFQ3AA8.eLbhX59K().uYRSwDm();
                }
            } finally {
                VI3TfJlk.aXYSYCVY();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.lifecycle.N1vNRFSd {
        public final /* synthetic */ androidx.lifecycle.VI3TfJlk njNibPNp;

        public MY3jR(androidx.lifecycle.VI3TfJlk vI3TfJlk) {
            this.njNibPNp = vI3TfJlk;
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onResume(RkdvoZ rkdvoZ) {
            EmojiCompatInitializer.this.eLbhX59K();
            this.njNibPNp.zDWsfFRp(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements androidx.emoji2.text.RFQ3AA8.GU39Hcg {
        public final Context eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends androidx.emoji2.text.RFQ3AA8.HicDZW {
            public final /* synthetic */ ThreadPoolExecutor aXYSYCVY;
            public final /* synthetic */ androidx.emoji2.text.RFQ3AA8.HicDZW eszJ2B0a;

            public MY3jR(androidx.emoji2.text.RFQ3AA8.HicDZW hicDZW, ThreadPoolExecutor threadPoolExecutor) {
                this.eszJ2B0a = hicDZW;
                this.aXYSYCVY = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.RFQ3AA8.HicDZW
            public void aXYSYCVY(XbU7b xbU7b) {
                try {
                    this.eszJ2B0a.aXYSYCVY(xbU7b);
                } finally {
                    this.aXYSYCVY.shutdown();
                }
            }

            @Override // androidx.emoji2.text.RFQ3AA8.HicDZW
            public void eszJ2B0a(Throwable th2) {
                try {
                    this.eszJ2B0a.eszJ2B0a(th2);
                } finally {
                    this.aXYSYCVY.shutdown();
                }
            }
        }

        public RFQ3AA8(Context context) {
            this.eszJ2B0a = context.getApplicationContext();
        }

        public void eLbhX59K(androidx.emoji2.text.RFQ3AA8.HicDZW hicDZW, ThreadPoolExecutor threadPoolExecutor) {
            try {
                N1vNRFSd n1vNRFSdEszJ2B0a = androidx.emoji2.text.MY3jR.eszJ2B0a(this.eszJ2B0a);
                if (n1vNRFSdEszJ2B0a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                n1vNRFSdEszJ2B0a.eLbhX59K(threadPoolExecutor);
                n1vNRFSdEszJ2B0a.eszJ2B0a().eszJ2B0a(new MY3jR(hicDZW, threadPoolExecutor));
            } catch (Throwable th2) {
                hicDZW.eszJ2B0a(th2);
                threadPoolExecutor.shutdown();
            }
        }

        @Override // androidx.emoji2.text.RFQ3AA8.GU39Hcg
        public void eszJ2B0a(final androidx.emoji2.text.RFQ3AA8.HicDZW hicDZW) {
            final ThreadPoolExecutor threadPoolExecutorAXYSYCVY = jprnsn9.AAnYcst.aXYSYCVY("EmojiCompatInitializer");
            threadPoolExecutorAXYSYCVY.execute(new Runnable() { // from class: jprnsn9.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eLbhX59K(hicDZW, threadPoolExecutorAXYSYCVY);
                }
            });
        }
    }

    public void aXYSYCVY(Context context) {
        androidx.lifecycle.VI3TfJlk lifecycle = ((RkdvoZ) d3p77zx.MY3jR.ivfTYNl(context).osx7Pl0E(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.eszJ2B0a(new MY3jR(lifecycle));
    }

    @Override // d3p77zx.AAnYcst
    public List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    public void eLbhX59K() {
        jprnsn9.AAnYcst.eLbhX59K().postDelayed(new LNd998w(), 500L);
    }

    @Override // d3p77zx.AAnYcst
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Boolean create(Context context) {
        androidx.emoji2.text.RFQ3AA8.zPJpxWz(new AAnYcst(context));
        aXYSYCVY(context);
        return Boolean.TRUE;
    }
}
