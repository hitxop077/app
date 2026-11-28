package okhttp3;

import Lq.AXWzg4r;
import Lq.Bv3FS;
import Lq.Gyx10a;
import Lq.Lx1jI;
import Lq.VI3TfJlk;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.RedirectTrail;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u008b\u0001\b\u0010\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0004\u0010\u001aB1\b\u0010\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u001bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u001cB\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001fJ\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lokhttp3/ConnectionPool;", "", "LLq/VI3TfJlk;", "delegate", "<init>", "(LLq/VI3TfJlk;)V", "", "maxIdleConnections", "", "keepAliveDuration", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "LKq/LNd998w;", "taskRunner", "LLq/XbU7b;", "connectionListener", "readTimeoutMillis", "writeTimeoutMillis", "socketConnectTimeoutMillis", "socketReadTimeoutMillis", "pingIntervalMillis", "", "retryOnConnectionFailure", "fastFallback", "LLq/AXWzg4r;", "routeDatabase", "(IJLjava/util/concurrent/TimeUnit;LKq/LNd998w;LLq/XbU7b;IIIIIZZLLq/AXWzg4r;)V", "(IJLjava/util/concurrent/TimeUnit;LLq/XbU7b;)V", "(IJLjava/util/concurrent/TimeUnit;)V", "()V", "idleConnectionCount", "()I", "connectionCount", "", "evictAll", "LLq/VI3TfJlk;", "getDelegate$okhttp", "()LLq/VI3TfJlk;", "getConnectionListener$okhttp", "()LLq/XbU7b;", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionPool {
    private final VI3TfJlk delegate;

    public ConnectionPool(VI3TfJlk delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Lq.HicDZW _init_$lambda$0(Kq.LNd998w lNd998w, int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11, AXWzg4r aXWzg4r, VI3TfJlk pool, Address address, Lq.W7Cnq5 user) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(user, "user");
        return new Lx1jI(new Bv3FS(new Gyx10a(lNd998w, pool, i10, i11, i12, i13, i14, z10, z11, address, aXWzg4r, user)), lNd998w);
    }

    public final int connectionCount() {
        return this.delegate.zDWsfFRp();
    }

    public final void evictAll() {
        this.delegate.ivfTYNl();
    }

    public final Lq.XbU7b getConnectionListener$okhttp() {
        return this.delegate.osx7Pl0E();
    }

    /* JADX INFO: renamed from: getDelegate$okhttp, reason: from getter */
    public final VI3TfJlk getDelegate() {
        return this.delegate;
    }

    public final int idleConnectionCount() {
        return this.delegate.dUI84();
    }

    public /* synthetic */ ConnectionPool(int i10, long j10, TimeUnit timeUnit, Kq.LNd998w lNd998w, Lq.XbU7b xbU7b, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11, AXWzg4r aXWzg4r, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 5 : i10, (i16 & 2) != 0 ? 5L : j10, (i16 & 4) != 0 ? TimeUnit.MINUTES : timeUnit, (i16 & 8) != 0 ? Kq.LNd998w.uTIfLNK0 : lNd998w, (i16 & 16) != 0 ? Lq.XbU7b.eszJ2B0a.eszJ2B0a() : xbU7b, (i16 & 32) != 0 ? 10000 : i11, (i16 & 64) != 0 ? 10000 : i12, (i16 & 128) != 0 ? 10000 : i13, (i16 & 256) != 0 ? 10000 : i14, (i16 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? i15 : ModuleDescriptor.MODULE_VERSION, (i16 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z10, (i16 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 ? z11 : true, (i16 & 4096) != 0 ? new AXWzg4r() : aXWzg4r);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectionPool(int i10, long j10, TimeUnit timeUnit, final Kq.LNd998w taskRunner, Lq.XbU7b connectionListener, final int i11, final int i12, final int i13, final int i14, final int i15, final boolean z10, final boolean z11, final AXWzg4r routeDatabase) {
        this(new VI3TfJlk(taskRunner, i10, j10, timeUnit, connectionListener, new Function3() { // from class: okhttp3.AAnYcst
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ConnectionPool._init_$lambda$0(taskRunner, i11, i12, i13, i14, i15, z10, z11, routeDatabase, (VI3TfJlk) obj, (Address) obj2, (Lq.W7Cnq5) obj3);
            }
        }));
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(connectionListener, "connectionListener");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
    }

    public /* synthetic */ ConnectionPool(int i10, long j10, TimeUnit timeUnit, Lq.XbU7b xbU7b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 5 : i10, (i11 & 2) != 0 ? 5L : j10, (i11 & 4) != 0 ? TimeUnit.MINUTES : timeUnit, (i11 & 8) != 0 ? Lq.XbU7b.eszJ2B0a.eszJ2B0a() : xbU7b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectionPool(int i10, long j10, TimeUnit timeUnit, Lq.XbU7b connectionListener) {
        this(i10, j10, timeUnit, Kq.LNd998w.uTIfLNK0, connectionListener, 0, 0, 0, 0, 0, false, false, null, 8160, null);
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(connectionListener, "connectionListener");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectionPool(int i10, long j10, TimeUnit timeUnit) {
        this(i10, j10, timeUnit, Kq.LNd998w.uTIfLNK0, Lq.XbU7b.eszJ2B0a.eszJ2B0a(), 0, 0, 0, 0, 0, false, false, null, 8160, null);
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
    }

    public ConnectionPool() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
