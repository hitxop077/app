package net.one97.paytm.scanner.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.TrafficStats;
import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkSpeedDetector {
    public static final String ivfTYNl = "NetworkSpeedDetector";
    public NetworkSpeedDetectionListener aXYSYCVY;
    public int eLbhX59K;
    public Handler eszJ2B0a;
    public double zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ double[] njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public MY3jR(double[] dArr, int i10, Context context) {
            this.njNibPNp = dArr;
            this.vo5p9AUA = i10;
            this.gmzPK = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkSpeedDetector.this.eLbhX59K < 0) {
                return;
            }
            double mobileTxBytes = TrafficStats.getMobileTxBytes();
            double d10 = mobileTxBytes - this.njNibPNp[0];
            String unused = NetworkSpeedDetector.ivfTYNl;
            String unused2 = NetworkSpeedDetector.ivfTYNl;
            int i10 = NetworkSpeedDetector.this.eLbhX59K;
            this.njNibPNp[0] = mobileTxBytes;
            if (NetworkSpeedDetector.this.eLbhX59K <= this.vo5p9AUA) {
                String unused3 = NetworkSpeedDetector.ivfTYNl;
                int i11 = NetworkSpeedDetector.this.eLbhX59K;
                NetworkSpeedDetector.this.zDWsfFRp += d10;
            }
            NetworkSpeedDetector networkSpeedDetector = NetworkSpeedDetector.this;
            int i12 = networkSpeedDetector.eLbhX59K - 1;
            networkSpeedDetector.eLbhX59K = i12;
            int i13 = this.vo5p9AUA / 2;
            if (i12 == i13) {
                String unused4 = NetworkSpeedDetector.ivfTYNl;
                NetworkSpeedDetector networkSpeedDetector2 = NetworkSpeedDetector.this;
                NetworkSpeedDetectionListener networkSpeedDetectionListener = networkSpeedDetector2.aXYSYCVY;
                if (networkSpeedDetectionListener != null) {
                    networkSpeedDetectionListener.onNetworkSpeedDetected(networkSpeedDetector2.zDWsfFRp(networkSpeedDetector2.zDWsfFRp, this.gmzPK, i13));
                }
            }
            NetworkSpeedDetector networkSpeedDetector3 = NetworkSpeedDetector.this;
            if (networkSpeedDetector3.eLbhX59K != 0) {
                networkSpeedDetector3.eszJ2B0a.postDelayed(this, 1000L);
                return;
            }
            String unused5 = NetworkSpeedDetector.ivfTYNl;
            NetworkSpeedDetectionListener networkSpeedDetectionListener2 = NetworkSpeedDetector.this.aXYSYCVY;
            if (networkSpeedDetectionListener2 != null) {
                networkSpeedDetectionListener2.onTimeout();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface NetworkSpeedDetectionListener {
        void onNetworkSpeedDetected(boolean z10);

        void onTimeout();
    }

    public void eLbhX59K(Context context, NetworkSpeedDetectionListener networkSpeedDetectionListener) {
        boolean booleanFromGTM = Ec.MY3jR.eszJ2B0a().getBooleanFromGTM(ScanPayGtmKeys.KEY_SHOULD_DETECT_NETWORK, false);
        int integerFromGTM = Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanPayGtmKeys.KEY_QR_INFO_NW_TIMEOUT);
        if (!booleanFromGTM || ivfTYNl(context)) {
            return;
        }
        this.zDWsfFRp = 0.0d;
        this.aXYSYCVY = networkSpeedDetectionListener;
        Handler handler = new Handler();
        this.eszJ2B0a = handler;
        this.eLbhX59K = integerFromGTM + 1;
        handler.postDelayed(new MY3jR(new double[1], integerFromGTM, context), 1000L);
    }

    public final boolean ivfTYNl(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1).isConnected();
    }

    public void osx7Pl0E() {
        this.aXYSYCVY = null;
    }

    public final boolean zDWsfFRp(double d10, Context context, int i10) {
        return d10 / ((double) i10) > ((double) Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanPayGtmKeys.KEY_SPEED_THRESHOLD));
    }
}
