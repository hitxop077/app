package okhttp3;

import com.paytm.network.utils.CJRNetworkConstants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p090cr.ECK8f;
import p090cr.Kuh1mAB7;
import p090cr.RNKsLmd;
import p090cr.ZKBAd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0003'(&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u001c\u0010$\u001a\b\u0018\u00010#R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lokhttp3/MultipartReader;", "Ljava/io/Closeable;", "Lcr/W7Cnq5;", "source", "", "boundary", "<init>", "(Lcr/W7Cnq5;Ljava/lang/String;)V", "Lokhttp3/ResponseBody;", "response", "(Lokhttp3/ResponseBody;)V", "", "maxByteCount", "currentPartBytesRemaining", "(J)J", "Lokhttp3/MultipartReader$Part;", "nextPart", "()Lokhttp3/MultipartReader$Part;", "", SFMiYa.CLOSE_ACTION, "()V", "Lcr/W7Cnq5;", "Ljava/lang/String;", "()Ljava/lang/String;", "Lcr/GU39Hcg;", "dashDashBoundary", "Lcr/GU39Hcg;", "crlfDashDashBoundary", "", "partCount", "I", "", "closed", "Z", "noMoreParts", "Lokhttp3/MultipartReader$PartSource;", "currentPart", "Lokhttp3/MultipartReader$PartSource;", "Companion", "PartSource", "Part", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MultipartReader implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RNKsLmd afterBoundaryOptions;
    private final String boundary;
    private boolean closed;
    private final p090cr.GU39Hcg crlfDashDashBoundary;
    private PartSource currentPart;
    private final p090cr.GU39Hcg dashDashBoundary;
    private boolean noMoreParts;
    private int partCount;
    private final p090cr.W7Cnq5 source;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/MultipartReader$Companion;", "", "<init>", "()V", "Lcr/RNKsLmd;", "afterBoundaryOptions", "Lcr/RNKsLmd;", "getAfterBoundaryOptions", "()Lcr/RNKsLmd;", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RNKsLmd getAfterBoundaryOptions() {
            return MultipartReader.afterBoundaryOptions;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028G¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\u0003\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lokhttp3/MultipartReader$Part;", "Ljava/io/Closeable;", "Lokhttp3/Headers;", "headers", "Lcr/W7Cnq5;", ScanNPayPaymentsConstants.BODY, "<init>", "(Lokhttp3/Headers;Lcr/W7Cnq5;)V", "", SFMiYa.CLOSE_ACTION, "()V", "Lokhttp3/Headers;", "()Lokhttp3/Headers;", "Lcr/W7Cnq5;", "()Lcr/W7Cnq5;", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Part implements Closeable, AutoCloseable {
        private final p090cr.W7Cnq5 body;
        private final Headers headers;

        public Part(Headers headers, p090cr.W7Cnq5 body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            this.headers = headers;
            this.body = body;
        }

        /* JADX INFO: renamed from: body, reason: from getter */
        public final p090cr.W7Cnq5 getBody() {
            return this.body;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.body.close();
        }

        /* JADX INFO: renamed from: headers, reason: from getter */
        public final Headers getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/MultipartReader$PartSource;", "Lcr/Kuh1mAB7;", "<init>", "(Lokhttp3/MultipartReader;)V", "", SFMiYa.CLOSE_ACTION, "()V", "Lcr/N1vNRFSd;", "sink", "", "byteCount", SFMiYa.READ, "(Lcr/N1vNRFSd;J)J", "Lcr/ECK8f;", "timeout", "()Lcr/ECK8f;", "Lcr/ECK8f;", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PartSource implements Kuh1mAB7 {
        private final ECK8f timeout = new ECK8f();

        public PartSource() {
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
            if (Intrinsics.areEqual(MultipartReader.this.currentPart, this)) {
                MultipartReader.this.currentPart = null;
            }
        }

        @Override // p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long byteCount) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (!Intrinsics.areEqual(MultipartReader.this.currentPart, this)) {
                throw new IllegalStateException("closed");
            }
            ECK8f timeout = MultipartReader.this.source.getTimeout();
            ECK8f eCK8f = this.timeout;
            MultipartReader multipartReader = MultipartReader.this;
            long jRjljd6i = timeout.rjljd6i();
            timeout.oZ7qYn(ECK8f.ivfTYNl.eszJ2B0a(eCK8f.rjljd6i(), timeout.rjljd6i()), TimeUnit.NANOSECONDS);
            if (!timeout.osx7Pl0E()) {
                if (eCK8f.osx7Pl0E()) {
                    timeout.ivfTYNl(eCK8f.zDWsfFRp());
                }
                try {
                    long jCurrentPartBytesRemaining = multipartReader.currentPartBytesRemaining(byteCount);
                    return jCurrentPartBytesRemaining == 0 ? -1L : multipartReader.source.read(sink, jCurrentPartBytesRemaining);
                } finally {
                    timeout.oZ7qYn(jRjljd6i, TimeUnit.NANOSECONDS);
                    if (eCK8f.osx7Pl0E()) {
                        timeout.aXYSYCVY();
                    }
                }
            }
            long jZDWsfFRp = timeout.zDWsfFRp();
            if (eCK8f.osx7Pl0E()) {
                timeout.ivfTYNl(Math.min(timeout.zDWsfFRp(), eCK8f.zDWsfFRp()));
            }
            try {
                long jCurrentPartBytesRemaining2 = multipartReader.currentPartBytesRemaining(byteCount);
                return jCurrentPartBytesRemaining2 == 0 ? -1L : multipartReader.source.read(sink, jCurrentPartBytesRemaining2);
            } finally {
                timeout.oZ7qYn(jRjljd6i, TimeUnit.NANOSECONDS);
                if (eCK8f.osx7Pl0E()) {
                    timeout.ivfTYNl(jZDWsfFRp);
                }
            }
        }

        @Override // p090cr.Kuh1mAB7
        /* JADX INFO: renamed from: timeout, reason: from getter */
        public ECK8f getTimeout() {
            return this.timeout;
        }
    }

    static {
        RNKsLmd.MY3jR mY3jR = RNKsLmd.gmzPK;
        cr.GU39Hcg.MY3jR mY3jR2 = p090cr.GU39Hcg.Companion;
        afterBoundaryOptions = mY3jR.zDWsfFRp(mY3jR2.zDWsfFRp("\r\n"), mY3jR2.zDWsfFRp("--"), mY3jR2.zDWsfFRp(" "), mY3jR2.zDWsfFRp("\t"));
    }

    public MultipartReader(p090cr.W7Cnq5 source, String boundary) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        this.source = source;
        this.boundary = boundary;
        this.dashDashBoundary = new p090cr.N1vNRFSd().p5ixf7A("--").p5ixf7A(boundary).yeAakhkZ();
        this.crlfDashDashBoundary = new p090cr.N1vNRFSd().p5ixf7A("\r\n--").p5ixf7A(boundary).yeAakhkZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long currentPartBytesRemaining(long maxByteCount) throws EOFException {
        long jMin = Math.min(this.source.zDWsfFRp().size(), maxByteCount) + 1;
        long jEeGvX4e = this.source.eeGvX4e(this.crlfDashDashBoundary, 0L, jMin);
        if (jEeGvX4e != -1) {
            return jEeGvX4e;
        }
        if (this.source.zDWsfFRp().size() >= jMin) {
            return Math.min(jMin, maxByteCount);
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: boundary, reason: from getter */
    public final String getBoundary() {
        return this.boundary;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.currentPart = null;
        this.source.close();
    }

    public final Part nextPart() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.noMoreParts) {
            return null;
        }
        if (this.partCount == 0 && this.source.vBYu1(0L, this.dashDashBoundary)) {
            this.source.skip(this.dashDashBoundary.size());
        } else {
            while (true) {
                long jCurrentPartBytesRemaining = currentPartBytesRemaining(8192L);
                if (jCurrentPartBytesRemaining == 0) {
                    break;
                }
                this.source.skip(jCurrentPartBytesRemaining);
            }
            this.source.skip(this.crlfDashDashBoundary.size());
        }
        boolean z10 = false;
        while (true) {
            int iMpAwBV = this.source.mpAwBV(afterBoundaryOptions);
            if (iMpAwBV == -1) {
                throw new ProtocolException("unexpected characters after boundary");
            }
            if (iMpAwBV == 0) {
                this.partCount++;
                Headers headersEszJ2B0a = new Nq.MY3jR(this.source).eszJ2B0a();
                PartSource partSource = new PartSource();
                this.currentPart = partSource;
                return new Part(headersEszJ2B0a, ZKBAd.eLbhX59K(partSource));
            }
            if (iMpAwBV == 1) {
                if (z10) {
                    throw new ProtocolException("unexpected characters after boundary");
                }
                if (this.partCount == 0) {
                    throw new ProtocolException("expected at least 1 part");
                }
                this.noMoreParts = true;
                return null;
            }
            if (iMpAwBV == 2 || iMpAwBV == 3) {
                z10 = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultipartReader(ResponseBody response) throws IOException {
        String strParameter;
        Intrinsics.checkNotNullParameter(response, "response");
        p090cr.W7Cnq5 w7Cnq5 = response.get$this_asResponseBody();
        MediaType mediaType = response.get$contentType();
        if (mediaType != null && (strParameter = mediaType.parameter("boundary")) != null) {
            this(w7Cnq5, strParameter);
            return;
        }
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    }
}
