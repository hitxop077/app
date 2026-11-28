package p585t5;

import E5.IntegrityChecks;
import F5.HicDZW;
import F5.N1vNRFSd;
import I5.VI3TfJlk;
import I5.VVpVRy;
import android.content.Context;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import p704x5.Bv3FS;
import p762z5.LNd998w;
import p762z5.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static WeakReference aXYSYCVY;
    public static VI3TfJlk dUI84;
    public static MY3jR eLbhX59K;
    public static Bv3FS oZ7qYn;
    public static HicDZW rjljd6i;
    public static IntegrityChecks zDWsfFRp;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static String ivfTYNl = "";
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: t5.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.rtsRj();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(String str, String str2, String str3, String str4, String str5);
    }

    public static /* synthetic */ void mK94T(AAnYcst aAnYcst, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        aAnYcst.eImdmIyv(str, str2, str3);
    }

    public static /* synthetic */ void nyeBEo(AAnYcst aAnYcst, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        aAnYcst.eTQUrp(str, str2, str3);
    }

    public static final QLaNltKD rtsRj() {
        return YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));
    }

    public static /* synthetic */ void sMxPLer(AAnYcst aAnYcst, Context context, String str, String str2, MY3jR mY3jR, RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        String str3 = str;
        if ((i10 & 16) != 0) {
            rfq3aa8 = LNd998w.eszJ2B0a;
        }
        aAnYcst.bsO5Vo(context, str3, str2, mY3jR, rfq3aa8);
    }

    public final void bsO5Vo(Context context, String str, String userId, MY3jR signalInterface, RFQ3AA8 configProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(signalInterface, "signalInterface");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        aXYSYCVY = new WeakReference(context);
        ivfTYNl = userId;
        eLbhX59K = signalInterface;
        Lx1jI.zDWsfFRp(oyaOvpOs(), null, null, new O5Z56VT6(str, configProvider, context, signalInterface, null), 3, null);
    }

    public final void c1pvtY(String event_label, String event_label2, String event_label3) {
        Intrinsics.checkNotNullParameter(event_label, "event_label");
        Intrinsics.checkNotNullParameter(event_label2, "event_label2");
        Intrinsics.checkNotNullParameter(event_label3, "event_label3");
        MY3jR mY3jR = eLbhX59K;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a("app_safety", event_label, event_label2, event_label3, "10.2026.09.28");
        }
    }

    public final void eImdmIyv(String event_label, String event_label2, String event_label3) {
        Intrinsics.checkNotNullParameter(event_label, "event_label");
        Intrinsics.checkNotNullParameter(event_label2, "event_label2");
        Intrinsics.checkNotNullParameter(event_label3, "event_label3");
        MY3jR mY3jR = eLbhX59K;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a("generic_event", event_label, event_label2, event_label3, "10.2026.09.28");
        }
    }

    public final void eTQUrp(String event_label, String event_label2, String event_label3) {
        Intrinsics.checkNotNullParameter(event_label, "event_label");
        Intrinsics.checkNotNullParameter(event_label2, "event_label2");
        Intrinsics.checkNotNullParameter(event_label3, "event_label3");
        MY3jR mY3jR = eLbhX59K;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a("user_safety", event_label, event_label2, event_label3, "10.2026.09.28");
        }
    }

    public final void jAM6dcNA(Context context, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lx1jI.zDWsfFRp(oyaOvpOs(), null, null, new NUIvmoc(callback, context, null), 3, null);
    }

    public final void mTWLV(List integrityAreas, p675w5.RFQ3AA8 listener) {
        Intrinsics.checkNotNullParameter(integrityAreas, "arrayList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        HicDZW hicDZW = rjljd6i;
        if (hicDZW != null) {
            String userId = ivfTYNl;
            Intrinsics.checkNotNullParameter(integrityAreas, "integrityAreas");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(userId, "userId");
            hicDZW.rjljd6i = listener;
            hicDZW.ivfTYNl(integrityAreas, userId, new N1vNRFSd(hicDZW, userId, null));
        }
    }

    public final IntegrityChecks n84TFkA9(String str, Context context, RFQ3AA8 rfq3aa8) {
        Object objM429constructorimpl;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl((IntegrityChecks) new Gson().fromJson(JQAVH.eszJ2B0a.aXYSYCVY(str), IntegrityChecks.class));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                ((LNd998w) rfq3aa8).getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                objM429constructorimpl = C5.Lx1jI.eszJ2B0a(context);
            }
            IntegrityChecks rfq3aa9 = (IntegrityChecks) objM429constructorimpl;
            if (rfq3aa9 != null) {
                return rfq3aa9;
            }
        }
        ((LNd998w) rfq3aa8).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        return C5.Lx1jI.eszJ2B0a(context);
    }

    public final QLaNltKD oyaOvpOs() {
        return (QLaNltKD) osx7Pl0E.getValue();
    }

    public final void q1ORKN(Context context, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lx1jI.zDWsfFRp(oyaOvpOs(), null, null, new SFMiYa(callback, context, null), 3, null);
    }

    public final void rJCQt16(List integrityAreas, p675w5.LNd998w listener) {
        Intrinsics.checkNotNullParameter(integrityAreas, "arrayList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        VI3TfJlk vI3TfJlk = dUI84;
        if (vI3TfJlk != null) {
            String userId = ivfTYNl;
            Intrinsics.checkNotNullParameter(integrityAreas, "integrityAreas");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(userId, "userId");
            vI3TfJlk.rjljd6i = listener;
            vI3TfJlk.ivfTYNl(integrityAreas, userId, new VVpVRy(vI3TfJlk, userId, null));
        }
    }

    public final Pair uTIfLNK0(Context context, String expectedPackageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(expectedPackageName, "expectedPackageName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(expectedPackageName, "expectedPackageName");
        String path = context.getFilesDir().getPath();
        Intrinsics.checkNotNull(path);
        if (!p616u5.MY3jR.eszJ2B0a(path, expectedPackageName)) {
            return new Pair(Boolean.FALSE, "");
        }
        eszJ2B0a.c1pvtY("appRuntime", "clonedEnv", path);
        return new Pair(Boolean.TRUE, path);
    }

    public final void uYRSwDm(List integrityAreas, p675w5.MY3jR listener) {
        Intrinsics.checkNotNullParameter(integrityAreas, "arrayList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Bv3FS bv3FS = oZ7qYn;
        if (bv3FS != null) {
            String userId = ivfTYNl;
            Intrinsics.checkNotNullParameter(integrityAreas, "integrityAreas");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(userId, "userId");
            bv3FS.rjljd6i = listener;
            bv3FS.ivfTYNl(integrityAreas, userId, new p704x5.Lx1jI(bv3FS, userId, null));
        }
    }

    public final void wtGiK9b(String config, Function0 onComplete) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Lx1jI.zDWsfFRp(oyaOvpOs(), null, null, new AXWzg4r(config, onComplete, null), 3, null);
    }

    public final void yxejkub(p675w5.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lx1jI.zDWsfFRp(oyaOvpOs(), null, null, new U080F(CollectionsKt.listOf((Object[]) new A5.LNd998w[]{A5.LNd998w.CHECK_FRIDA_PIPES, A5.LNd998w.CHECK_FRIDA_THREADS}), listener, null), 3, null);
    }
}
