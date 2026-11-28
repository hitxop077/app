package ay2txtgj;

import android.net.Uri;
import com.google.android.exoplayer2.OTtpwH;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw extends XbU7b {
    public final DatagramPacket dUI84;
    public final int ivfTYNl;
    public Uri oZ7qYn;
    public final byte[] osx7Pl0E;
    public boolean q1ORKN;
    public InetAddress qLLw0g;
    public DatagramSocket rjljd6i;
    public int uTIfLNK0;
    public MulticastSocket zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends U080F {
        public MY3jR(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public UjGBKKw() {
        this(2000);
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) throws MY3jR {
        Uri uri = nUIvmoc.eszJ2B0a;
        this.oZ7qYn = uri;
        String str = (String) t3jmd7k.MY3jR.ivfTYNl(uri.getHost());
        int port = this.oZ7qYn.getPort();
        rJCQt16(nUIvmoc);
        try {
            this.qLLw0g = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.qLLw0g, port);
            if (this.qLLw0g.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.zPJpxWz = multicastSocket;
                multicastSocket.joinGroup(this.qLLw0g);
                this.rjljd6i = this.zPJpxWz;
            } else {
                this.rjljd6i = new DatagramSocket(inetSocketAddress);
            }
            this.rjljd6i.setSoTimeout(this.ivfTYNl);
            this.q1ORKN = true;
            jAM6dcNA(nUIvmoc);
            return -1L;
        } catch (IOException e10) {
            throw new MY3jR(e10, 2001);
        } catch (SecurityException e11) {
            throw new MY3jR(e11, OTtpwH.ERROR_CODE_IO_NO_PERMISSION);
        }
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        this.oZ7qYn = null;
        MulticastSocket multicastSocket = this.zPJpxWz;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) t3jmd7k.MY3jR.ivfTYNl(this.qLLw0g));
            } catch (IOException unused) {
            }
            this.zPJpxWz = null;
        }
        DatagramSocket datagramSocket = this.rjljd6i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.rjljd6i = null;
        }
        this.qLLw0g = null;
        this.uTIfLNK0 = 0;
        if (this.q1ORKN) {
            this.q1ORKN = false;
            mTWLV();
        }
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        return this.oZ7qYn;
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) throws MY3jR {
        if (i11 == 0) {
            return 0;
        }
        if (this.uTIfLNK0 == 0) {
            try {
                ((DatagramSocket) t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i)).receive(this.dUI84);
                int length = this.dUI84.getLength();
                this.uTIfLNK0 = length;
                yxejkub(length);
            } catch (SocketTimeoutException e10) {
                throw new MY3jR(e10, 2002);
            } catch (IOException e11) {
                throw new MY3jR(e11, 2001);
            }
        }
        int length2 = this.dUI84.getLength();
        int i12 = this.uTIfLNK0;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.osx7Pl0E, length2 - i12, bArr, i10, iMin);
        this.uTIfLNK0 -= iMin;
        return iMin;
    }

    public UjGBKKw(int i10) {
        this(i10, 8000);
    }

    public UjGBKKw(int i10, int i11) {
        super(true);
        this.ivfTYNl = i11;
        byte[] bArr = new byte[i10];
        this.osx7Pl0E = bArr;
        this.dUI84 = new DatagramPacket(bArr, 0, i10);
    }
}
