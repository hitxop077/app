package p269io.netty.channel.nio;

import java.io.IOException;
import java.net.PortUnreachableException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.List;
import p269io.netty.channel.AXWzg4r;
import p269io.netty.channel.H8UuVVi;
import p269io.netty.channel.N1vNRFSd;
import p269io.netty.channel.XbU7b;
import p269io.netty.channel.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst extends p269io.netty.channel.nio.MY3jR {
    boolean inputShutdown;

    /* JADX INFO: renamed from: io.netty.channel.nio.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C1440AAnYcst extends io.netty.channel.nio.MY3jR.RFQ3AA8 {
        public final List dUI84;

        public C1440AAnYcst() {
            super();
            this.dUI84 = new ArrayList();
        }

        @Override // io.netty.channel.nio.MY3jR.LNd998w
        public void read() {
            Throwable th2;
            boolean zCloseOnReadError;
            boolean z10;
            XbU7b xbU7bConfig = AAnYcst.this.config();
            H8UuVVi h8UuVViPipeline = AAnYcst.this.pipeline();
            ZQB7k.AAnYcst aAnYcstEszJ2B0a = AAnYcst.this.unsafe().eszJ2B0a();
            aAnYcstEszJ2B0a.ivfTYNl(xbU7bConfig);
            while (true) {
                try {
                    int iDoReadMessages = AAnYcst.this.doReadMessages(this.dUI84);
                    if (iDoReadMessages != 0) {
                        if (iDoReadMessages < 0) {
                            zCloseOnReadError = true;
                            break;
                        } else {
                            aAnYcstEszJ2B0a.zDWsfFRp(iDoReadMessages);
                            if (!AAnYcst.this.continueReading(aAnYcstEszJ2B0a)) {
                            }
                        }
                    }
                    zCloseOnReadError = false;
                    break;
                } catch (Throwable th3) {
                    th2 = th3;
                    zCloseOnReadError = false;
                }
            }
            th2 = null;
            try {
                int size = this.dUI84.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AAnYcst.this.readPending = false;
                    h8UuVViPipeline.bsO5Vo(this.dUI84.get(i10));
                }
                this.dUI84.clear();
                aAnYcstEszJ2B0a.eLbhX59K();
                h8UuVViPipeline.gA0EO();
                if (th2 != null) {
                    zCloseOnReadError = AAnYcst.this.closeOnReadError(th2);
                    h8UuVViPipeline.eTQUrp(th2);
                }
                if (zCloseOnReadError) {
                    AAnYcst aAnYcst = AAnYcst.this;
                    aAnYcst.inputShutdown = true;
                    if (aAnYcst.isOpen()) {
                        close(voidPromise());
                    }
                }
                if (z10) {
                    return;
                }
            } finally {
                if (!AAnYcst.this.readPending && !xbU7bConfig.dUI84()) {
                    z3luKc();
                }
            }
        }
    }

    public AAnYcst(N1vNRFSd n1vNRFSd, SelectableChannel selectableChannel, int i10) {
        super(n1vNRFSd, selectableChannel, i10);
    }

    public boolean closeOnReadError(Throwable th2) {
        if (!isActive()) {
            return true;
        }
        if (th2 instanceof PortUnreachableException) {
            return false;
        }
        boolean z10 = th2 instanceof IOException;
        return true;
    }

    public abstract boolean continueOnWriteError();

    public abstract boolean continueReading(ZQB7k.AAnYcst aAnYcst);

    @Override // p269io.netty.channel.nio.MY3jR, p269io.netty.channel.MY3jR
    public void doBeginRead() throws Exception {
        if (this.inputShutdown) {
            return;
        }
        super.doBeginRead();
    }

    public abstract int doReadMessages(List list);

    @Override // p269io.netty.channel.MY3jR
    public void doWrite(AXWzg4r aXWzg4r) throws Exception {
        SelectionKey selectionKey = selectionKey();
        int iInterestOps = selectionKey.interestOps();
        int iMaxMessagesPerWrite = maxMessagesPerWrite();
        loop0: while (iMaxMessagesPerWrite > 0) {
            Object objOZ7qYn = aXWzg4r.oZ7qYn();
            if (objOZ7qYn == null) {
                break;
            }
            try {
                int iOsx7Pl0E = config().osx7Pl0E() - 1;
                while (true) {
                    if (iOsx7Pl0E < 0) {
                        break loop0;
                    }
                    if (doWriteMessage(objOZ7qYn, aXWzg4r)) {
                        iMaxMessagesPerWrite--;
                        aXWzg4r.rJCQt16();
                        break;
                    }
                    iOsx7Pl0E--;
                }
            } catch (Exception e10) {
                if (!continueOnWriteError()) {
                    throw e10;
                }
                iMaxMessagesPerWrite--;
                aXWzg4r.jAM6dcNA(e10);
            }
        }
        if (aXWzg4r.yxejkub()) {
            if ((iInterestOps & 4) != 0) {
                selectionKey.interestOps(iInterestOps & (-5));
            }
        } else if ((iInterestOps & 4) == 0) {
            selectionKey.interestOps(iInterestOps | 4);
        }
    }

    public abstract boolean doWriteMessage(Object obj, AXWzg4r aXWzg4r);

    @Override // p269io.netty.channel.MY3jR
    public io.netty.channel.nio.MY3jR.RFQ3AA8 newUnsafe() {
        return new C1440AAnYcst();
    }
}
