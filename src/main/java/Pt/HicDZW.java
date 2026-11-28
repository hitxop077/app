package Pt;

import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class HicDZW implements Runnable {
    public static final String dNE3s = "Pt.HicDZW";
    public PipedOutputStream pz7TsV;
    public volatile boolean vskcqLTQ;
    public InputStream xINpNt2d;
    public Kt.MY3jR njNibPNp = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", dNE3s);
    public boolean vo5p9AUA = false;
    public boolean gmzPK = false;
    public final Object zYD7SXW6 = new Object();
    public Thread fdmP9GD = null;

    public HicDZW(InputStream inputStream, PipedInputStream pipedInputStream) throws IOException {
        this.xINpNt2d = inputStream;
        PipedOutputStream pipedOutputStream = new PipedOutputStream();
        this.pz7TsV = pipedOutputStream;
        pipedInputStream.connect(pipedOutputStream);
    }

    public void aXYSYCVY(String str) {
        this.njNibPNp.fine(dNE3s, "start", "855");
        synchronized (this.zYD7SXW6) {
            try {
                if (!this.vo5p9AUA) {
                    this.vo5p9AUA = true;
                    Thread thread = new Thread(this, str);
                    this.fdmP9GD = thread;
                    thread.start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eLbhX59K() {
        Thread thread;
        boolean z10 = true;
        this.gmzPK = true;
        synchronized (this.zYD7SXW6) {
            try {
                this.njNibPNp.fine(dNE3s, "stop", "850");
                if (this.vo5p9AUA) {
                    this.vo5p9AUA = false;
                    this.vskcqLTQ = false;
                    eszJ2B0a();
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10 && !Thread.currentThread().equals(this.fdmP9GD) && (thread = this.fdmP9GD) != null) {
            try {
                thread.join();
            } catch (InterruptedException unused) {
            }
        }
        this.fdmP9GD = null;
        this.njNibPNp.fine(dNE3s, "stop", "851");
    }

    public final void eszJ2B0a() {
        try {
            this.pz7TsV.close();
        } catch (IOException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.vo5p9AUA && this.xINpNt2d != null) {
            try {
                this.njNibPNp.fine(dNE3s, "run", "852");
                this.vskcqLTQ = this.xINpNt2d.available() > 0;
                LNd998w lNd998w = new LNd998w(this.xINpNt2d);
                if (!lNd998w.dUI84()) {
                    for (int i10 = 0; i10 < lNd998w.osx7Pl0E().length; i10++) {
                        this.pz7TsV.write(lNd998w.osx7Pl0E()[i10]);
                    }
                    this.pz7TsV.flush();
                } else if (!this.gmzPK) {
                    throw new IOException("Server sent a WebSocket Frame with the Stop OpCode");
                }
                this.vskcqLTQ = false;
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                eLbhX59K();
            }
        }
    }
}
