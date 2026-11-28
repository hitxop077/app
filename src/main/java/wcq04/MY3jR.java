package wcq04;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ArrayBlockingQueue;
import wodoxfe.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public LayoutInflater eszJ2B0a;
    public Handler.Callback zDWsfFRp = new C2316MY3jR();
    public Handler aXYSYCVY = new Handler(this.zDWsfFRp);
    public LNd998w eLbhX59K = LNd998w.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends LayoutInflater {
        public static final String[] eszJ2B0a = {"android.widget.", "android.webkit.", "android.app."};

        public AAnYcst(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new AAnYcst(context);
        }

        @Override // android.view.LayoutInflater
        public View onCreateView(String str, AttributeSet attributeSet) {
            for (String str2 : eszJ2B0a) {
                try {
                    View viewCreateView = createView(str, str2, attributeSet);
                    if (viewCreateView != null) {
                        return viewCreateView;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends Thread {
        public static final LNd998w gmzPK;
        public ArrayBlockingQueue njNibPNp = new ArrayBlockingQueue(10);
        public GU39Hcg vo5p9AUA = new GU39Hcg(10);

        static {
            LNd998w lNd998w = new LNd998w();
            gmzPK = lNd998w;
            lNd998w.start();
        }

        public static LNd998w aXYSYCVY() {
            return gmzPK;
        }

        public RFQ3AA8 eLbhX59K() {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.vo5p9AUA.acquire();
            return rfq3aa8 == null ? new RFQ3AA8() : rfq3aa8;
        }

        public void eszJ2B0a(RFQ3AA8 rfq3aa8) {
            try {
                this.njNibPNp.put(rfq3aa8);
            } catch (InterruptedException e10) {
                throw new RuntimeException("Failed to enqueue async inflate request", e10);
            }
        }

        public void ivfTYNl() {
            try {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.njNibPNp.take();
                try {
                    rfq3aa8.zDWsfFRp = rfq3aa8.eszJ2B0a.eszJ2B0a.inflate(rfq3aa8.eLbhX59K, rfq3aa8.aXYSYCVY, false);
                } catch (RuntimeException unused) {
                }
                Message.obtain(rfq3aa8.eszJ2B0a.aXYSYCVY, 0, rfq3aa8).sendToTarget();
            } catch (InterruptedException unused2) {
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                ivfTYNl();
            }
        }

        public void zDWsfFRp(RFQ3AA8 rfq3aa8) {
            rfq3aa8.ivfTYNl = null;
            rfq3aa8.eszJ2B0a = null;
            rfq3aa8.aXYSYCVY = null;
            rfq3aa8.eLbhX59K = 0;
            rfq3aa8.zDWsfFRp = null;
            this.vo5p9AUA.eszJ2B0a(rfq3aa8);
        }
    }

    /* JADX INFO: renamed from: wcq04.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2316MY3jR implements Handler.Callback {
        public C2316MY3jR() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) message.obj;
            if (rfq3aa8.zDWsfFRp == null) {
                rfq3aa8.zDWsfFRp = MY3jR.this.eszJ2B0a.inflate(rfq3aa8.eLbhX59K, rfq3aa8.aXYSYCVY, false);
            }
            rfq3aa8.ivfTYNl.pfHToxF(rfq3aa8.zDWsfFRp, rfq3aa8.eLbhX59K, rfq3aa8.aXYSYCVY);
            MY3jR.this.eLbhX59K.zDWsfFRp(rfq3aa8);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void pfHToxF(View view, int i10, ViewGroup viewGroup);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public ViewGroup aXYSYCVY;
        public int eLbhX59K;
        public MY3jR eszJ2B0a;
        public N1vNRFSd ivfTYNl;
        public View zDWsfFRp;
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = new AAnYcst(context);
    }

    public void eszJ2B0a(int i10, ViewGroup viewGroup, N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        RFQ3AA8 rfq3aa8ELbhX59K = this.eLbhX59K.eLbhX59K();
        rfq3aa8ELbhX59K.eszJ2B0a = this;
        rfq3aa8ELbhX59K.eLbhX59K = i10;
        rfq3aa8ELbhX59K.aXYSYCVY = viewGroup;
        rfq3aa8ELbhX59K.ivfTYNl = n1vNRFSd;
        this.eLbhX59K.eszJ2B0a(rfq3aa8ELbhX59K);
    }
}
