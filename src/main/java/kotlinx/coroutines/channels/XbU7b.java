package kotlinx.coroutines.channels;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.reflect.KFunction;
import p257ib.EY5bX;
import p257ib.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class XbU7b {
    public static final Bv3FS eszJ2B0a = new Bv3FS(-1, null, null, 0);
    public static final int aXYSYCVY = RNKsLmd.ivfTYNl("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
    public static final int eLbhX59K = RNKsLmd.ivfTYNl("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", ModuleDescriptor.MODULE_VERSION, 0, 0, 12, null);
    public static final EY5bX zDWsfFRp = new EY5bX("BUFFERED");
    public static final EY5bX ivfTYNl = new EY5bX("SHOULD_BUFFER");
    public static final EY5bX osx7Pl0E = new EY5bX("S_RESUMING_BY_RCV");
    public static final EY5bX dUI84 = new EY5bX("RESUMING_BY_EB");
    public static final EY5bX oZ7qYn = new EY5bX("POISONED");
    public static final EY5bX rjljd6i = new EY5bX("DONE_RCV");
    public static final EY5bX zPJpxWz = new EY5bX("INTERRUPTED_SEND");
    public static final EY5bX qLLw0g = new EY5bX("INTERRUPTED_RCV");
    public static final EY5bX q1ORKN = new EY5bX("CHANNEL_CLOSED");
    public static final EY5bX uTIfLNK0 = new EY5bX("SUSPEND");
    public static final EY5bX uYRSwDm = new EY5bX("SUSPEND_NO_WAITER");
    public static final EY5bX yxejkub = new EY5bX("FAILED");
    public static final EY5bX mTWLV = new EY5bX("NO_RECEIVE_RESULT");
    public static final EY5bX rJCQt16 = new EY5bX("CLOSE_HANDLER_CLOSED");
    public static final EY5bX jAM6dcNA = new EY5bX("CLOSE_HANDLER_INVOKED");
    public static final EY5bX rtsRj = new EY5bX("NO_CLOSE_CAUSE");

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2, XbU7b.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (Bv3FS) obj2);
        }

        public final Bv3FS invoke(long j10, Bv3FS bv3FS) {
            return XbU7b.c1pvtY(j10, bv3FS);
        }
    }

    public static final long bsO5Vo(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    public static final Bv3FS c1pvtY(long j10, Bv3FS bv3FS) {
        return new Bv3FS(j10, bv3FS, bv3FS.eImdmIyv(), 0);
    }

    public static final KFunction eImdmIyv() {
        return MY3jR.INSTANCE;
    }

    public static final long eTQUrp(int i10) {
        if (i10 != 0) {
            return i10 != Integer.MAX_VALUE ? i10 : LongCompanionObject.MAX_VALUE;
        }
        return 0L;
    }

    public static final EY5bX mK94T() {
        return q1ORKN;
    }

    public static final boolean nyeBEo(kotlinx.coroutines.SFMiYa sFMiYa, Object obj, Function3 function3) {
        Object objEgsKh = sFMiYa.egsKh(obj, null, function3);
        if (objEgsKh == null) {
            return false;
        }
        sFMiYa.eImdmIyv(objEgsKh);
        return true;
    }

    public static final long sMxPLer(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    public static /* synthetic */ boolean wtGiK9b(kotlinx.coroutines.SFMiYa sFMiYa, Object obj, Function3 function3, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function3 = null;
        }
        return nyeBEo(sFMiYa, obj, function3);
    }
}
