package P7;

import android.os.SystemClock;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class N1vNRFSd {
    public static GU39Hcg zDWsfFRp;
    public AtomicLong eszJ2B0a = new AtomicLong();
    public AtomicLong aXYSYCVY = new AtomicLong();
    public AtomicBoolean eLbhX59K = new AtomicBoolean(false);

    public static long osx7Pl0E(long[] jArr) {
        return ((jArr[1] - jArr[0]) + (jArr[2] - jArr[3])) / 2;
    }

    public void aXYSYCVY() {
        this.eszJ2B0a.set(0L);
        this.aXYSYCVY.set(0L);
        this.eLbhX59K.set(false);
    }

    public final long dUI84(byte[] bArr, int i10) {
        return (((long) q1ORKN(bArr[i10])) << 24) + (((long) q1ORKN(bArr[i10 + 1])) << 16) + (((long) q1ORKN(bArr[i10 + 2])) << 8) + ((long) q1ORKN(bArr[i10 + 3]));
    }

    public final double eLbhX59K(long j10) {
        return j10 / 65.536d;
    }

    public void eszJ2B0a(long[] jArr) {
        this.aXYSYCVY.set(qLLw0g(jArr));
        this.eszJ2B0a.set(jArr[7]);
    }

    public long ivfTYNl() {
        return this.aXYSYCVY.get();
    }

    public final long oZ7qYn(byte[] bArr, int i10) {
        return ((dUI84(bArr, i10) - 2208988800L) * 1000) + ((dUI84(bArr, i10 + 4) * 1000) / 4294967296L);
    }

    public final int q1ORKN(byte b10) {
        return b10 & UByte.MAX_VALUE;
    }

    public long qLLw0g(long[] jArr) {
        return jArr[3] + osx7Pl0E(jArr);
    }

    public synchronized long[] rjljd6i(String str, float f10, float f11, int i10, int i11) throws Exception {
        long[] jArr;
        DatagramSocket datagramSocket = null;
        try {
            try {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    byte[] bArr = new byte[48];
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, InetAddress.getByName(str), 123);
                    yxejkub(bArr);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    uYRSwDm(bArr, 40, jCurrentTimeMillis);
                    DatagramSocket datagramSocket2 = new DatagramSocket();
                    try {
                        datagramSocket2.setSoTimeout(i11);
                        datagramSocket2.send(datagramPacket);
                        jArr = new long[8];
                        datagramSocket2.receive(new DatagramPacket(bArr, 48));
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        jArr[7] = jElapsedRealtime3;
                        long jOZ7qYn = oZ7qYn(bArr, 24);
                        long jOZ7qYn2 = oZ7qYn(bArr, 32);
                        long jOZ7qYn3 = oZ7qYn(bArr, 40);
                        long j10 = jCurrentTimeMillis + (jElapsedRealtime3 - jElapsedRealtime2);
                        jArr[0] = jOZ7qYn;
                        jArr[1] = jOZ7qYn2;
                        jArr[2] = jOZ7qYn3;
                        jArr[3] = j10;
                        long jDUI84 = dUI84(bArr, 4);
                        jArr[4] = jDUI84;
                        double dELbhX59K = eLbhX59K(jDUI84);
                        if (dELbhX59K > f10) {
                            throw new RFQ3AA8("Invalid response from NTP server. %s violation. %f [actual] > %f [expected]", "root_delay", (float) dELbhX59K, f10);
                        }
                        long jDUI85 = dUI84(bArr, 8);
                        jArr[5] = jDUI85;
                        double dELbhX59K2 = eLbhX59K(jDUI85);
                        if (dELbhX59K2 > f11) {
                            throw new RFQ3AA8("Invalid response from NTP server. %s violation. %f [actual] > %f [expected]", "root_dispersion", (float) dELbhX59K2, f11);
                        }
                        byte b10 = bArr[0];
                        byte b11 = (byte) (b10 & 7);
                        if (b11 != 4 && b11 != 5) {
                            throw new RFQ3AA8("untrusted mode value for TrueTime: " + ((int) b11));
                        }
                        int i12 = bArr[1] & UByte.MAX_VALUE;
                        jArr[6] = i12;
                        if (i12 < 1 || i12 > 15) {
                            throw new RFQ3AA8("untrusted stratum value for TrueTime: " + i12);
                        }
                        if (((byte) ((b10 >> 6) & 3)) == 3) {
                            throw new RFQ3AA8("unsynchronized server responded for TrueTime");
                        }
                        double dAbs = Math.abs((j10 - jOZ7qYn) - (jOZ7qYn3 - jOZ7qYn2));
                        if (dAbs >= i10) {
                            throw new RFQ3AA8("%s too large for comfort %f [actual] >= %f [expected]", "server_response_delay", (float) dAbs, i10);
                        }
                        long jAbs = Math.abs(jOZ7qYn - System.currentTimeMillis());
                        if (jAbs >= 10000) {
                            throw new RFQ3AA8("Request was sent more than 10 seconds back " + jAbs);
                        }
                        this.eLbhX59K.set(true);
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        eszJ2B0a(jArr);
                        zDWsfFRp.eszJ2B0a(new W7Cnq5("TrueTimeApiLog", str, null, jElapsedRealtime4, i11));
                        datagramSocket2.close();
                    } catch (Exception e10) {
                        datagramSocket = datagramSocket2;
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        datagramSocket = datagramSocket2;
                        if (datagramSocket != null) {
                            datagramSocket.close();
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    throw e11;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return jArr;
    }

    public boolean uTIfLNK0() {
        return this.eLbhX59K.get();
    }

    public final void uYRSwDm(byte[] bArr, int i10, long j10) {
        long j11 = j10 / 1000;
        long j12 = j10 - (j11 * 1000);
        long j13 = j11 + 2208988800L;
        bArr[i10] = (byte) (j13 >> 24);
        bArr[i10 + 1] = (byte) (j13 >> 16);
        bArr[i10 + 2] = (byte) (j13 >> 8);
        bArr[i10 + 3] = (byte) j13;
        long j14 = (j12 * 4294967296L) / 1000;
        bArr[i10 + 4] = (byte) (j14 >> 24);
        bArr[i10 + 5] = (byte) (j14 >> 16);
        bArr[i10 + 6] = (byte) (j14 >> 8);
        bArr[i10 + 7] = (byte) new SecureRandom().nextInt(256);
    }

    public final void yxejkub(byte[] bArr) {
        bArr[0] = 27;
    }

    public long zDWsfFRp() {
        return this.eszJ2B0a.get();
    }

    public void zPJpxWz(GU39Hcg gU39Hcg) {
        zDWsfFRp = gU39Hcg;
    }
}
