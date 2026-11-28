package It;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class VVpVRy implements Lx1jI {
    public static final String dUI84 = "It.VVpVRy";
    public Jt.MY3jR aXYSYCVY;
    public Timer eLbhX59K;
    public Kt.MY3jR eszJ2B0a = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", dUI84);
    public ScheduledFuture ivfTYNl;
    public String osx7Pl0E;
    public ScheduledExecutorService zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class AAnYcst extends TimerTask {
        public AAnYcst() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("MQTT Ping: " + VVpVRy.this.osx7Pl0E);
            VVpVRy.this.eszJ2B0a.fine(VVpVRy.dUI84, "PingTask.run", "660", new Object[]{Long.valueOf(System.nanoTime())});
            VVpVRy.this.aXYSYCVY.uTIfLNK0();
        }

        public /* synthetic */ AAnYcst(VVpVRy vVpVRy, AAnYcst aAnYcst) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("MQTT Ping: " + VVpVRy.this.osx7Pl0E);
            VVpVRy.this.eszJ2B0a.fine(VVpVRy.dUI84, "PingTask.run", "660", new Object[]{Long.valueOf(System.nanoTime())});
            VVpVRy.this.aXYSYCVY.uTIfLNK0();
            Thread.currentThread().setName(name);
        }

        public /* synthetic */ MY3jR(VVpVRy vVpVRy, MY3jR mY3jR) {
            this();
        }
    }

    public VVpVRy(ScheduledExecutorService scheduledExecutorService) {
        this.zDWsfFRp = scheduledExecutorService;
    }

    @Override // It.Lx1jI
    public void aXYSYCVY(long j10) {
        ScheduledExecutorService scheduledExecutorService = this.zDWsfFRp;
        AAnYcst aAnYcst = null;
        byte b10 = 0;
        if (scheduledExecutorService == null) {
            this.eLbhX59K.schedule(new AAnYcst(this, aAnYcst), j10);
        } else {
            this.ivfTYNl = scheduledExecutorService.schedule(new MY3jR(this, b10 == true ? 1 : 0), j10, TimeUnit.MILLISECONDS);
        }
    }

    @Override // It.Lx1jI
    public void eszJ2B0a(Jt.MY3jR mY3jR) {
        if (mY3jR == null) {
            throw new IllegalArgumentException("ClientComms cannot be null.");
        }
        this.aXYSYCVY = mY3jR;
        String clientId = mY3jR.rtsRj().getClientId();
        this.osx7Pl0E = clientId;
        this.eszJ2B0a.setResourceName(clientId);
    }

    @Override // It.Lx1jI
    public void start() {
        this.eszJ2B0a.fine(dUI84, "start", "659", new Object[]{this.osx7Pl0E});
        if (this.zDWsfFRp != null) {
            aXYSYCVY(this.aXYSYCVY.oyaOvpOs());
            return;
        }
        Timer timer = new Timer("MQTT Ping: " + this.osx7Pl0E);
        this.eLbhX59K = timer;
        timer.schedule(new AAnYcst(this, null), this.aXYSYCVY.oyaOvpOs());
    }

    @Override // It.Lx1jI
    public void stop() {
        this.eszJ2B0a.fine(dUI84, "stop", "661", null);
        if (this.zDWsfFRp == null) {
            Timer timer = this.eLbhX59K;
            if (timer != null) {
                timer.cancel();
                return;
            }
            return;
        }
        ScheduledFuture scheduledFuture = this.ivfTYNl;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }
}
