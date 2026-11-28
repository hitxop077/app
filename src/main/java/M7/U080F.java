package M7;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.RkdvoZ;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F {
    public static final String aXYSYCVY;
    public static JQAVH dUI84;
    public static final ConcurrentHashMap eLbhX59K;
    public static final U080F eszJ2B0a = new U080F();
    public static AAnYcst ivfTYNl;
    public static int oZ7qYn;
    public static List osx7Pl0E;
    public static RFQ3AA8 q1ORKN;
    public static boolean qLLw0g;
    public static int rjljd6i;
    public static int uTIfLNK0;
    public static final Lazy uYRSwDm;
    public static final int yxejkub;
    public static IDClkQ0 zDWsfFRp;
    public static boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public JQAVH dUI84;
        public CJRCommonNetworkCall.VerticalId eLbhX59K;
        public RkdvoZ eszJ2B0a;
        public boolean ivfTYNl;
        public String oZ7qYn;
        public LNd998w osx7Pl0E;
        public int qLLw0g = -1;
        public Function1 rjljd6i;
        public boolean zDWsfFRp;
        public Function1 zPJpxWz;

        public static final void ivfTYNl() {
            RFQ3AA8 rfq3aa8 = U080F.q1ORKN;
            if (rfq3aa8 != null) {
                rfq3aa8.eszJ2B0a();
            }
        }

        public final void aXYSYCVY(AAnYcst pdsDataModel) {
            Intrinsics.checkNotNullParameter(pdsDataModel, "pdsDataModel");
            U080F u080f = U080F.eszJ2B0a;
            synchronized (u080f) {
                try {
                    u080f.yxejkub();
                    LNd998w lNd998w = this.osx7Pl0E;
                    LNd998w lNd998w2 = null;
                    if (lNd998w == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupID");
                        lNd998w = null;
                    }
                    JQAVH jqavh = this.dUI84;
                    if (jqavh == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                        jqavh = null;
                    }
                    Objects.toString(lNd998w);
                    Objects.toString(jqavh);
                    ConcurrentHashMap concurrentHashMapQLLw0g = u080f.qLLw0g();
                    JQAVH jqavh2 = this.dUI84;
                    if (jqavh2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                        jqavh2 = null;
                    }
                    PriorityQueue priorityQueue = (PriorityQueue) concurrentHashMapQLLw0g.get(jqavh2);
                    if (priorityQueue == null) {
                        priorityQueue = new PriorityQueue();
                    }
                    priorityQueue.add(new Lx1jI(pdsDataModel));
                    ConcurrentHashMap concurrentHashMapQLLw0g2 = u080f.qLLw0g();
                    JQAVH jqavh3 = this.dUI84;
                    if (jqavh3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                        jqavh3 = null;
                    }
                    concurrentHashMapQLLw0g2.put(jqavh3, priorityQueue);
                    u080f.yxejkub();
                    LNd998w lNd998w3 = this.osx7Pl0E;
                    if (lNd998w3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupID");
                    } else {
                        lNd998w2 = lNd998w3;
                    }
                    priorityQueue.size();
                    Objects.toString(lNd998w2);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final MY3jR dUI84(Function1 collect) {
            Intrinsics.checkNotNullParameter(collect, "collect");
            this.rjljd6i = collect;
            return this;
        }

        public final RkdvoZ eLbhX59K() {
            RkdvoZ rkdvoZ = this.eszJ2B0a;
            if (rkdvoZ != null) {
                return rkdvoZ;
            }
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            return null;
        }

        public final MY3jR oZ7qYn(JQAVH activeHostActivity) {
            Intrinsics.checkNotNullParameter(activeHostActivity, "activeHostActivity");
            this.dUI84 = activeHostActivity;
            return this;
        }

        public final MY3jR osx7Pl0E(Function1 collect) {
            Intrinsics.checkNotNullParameter(collect, "collect");
            this.zPJpxWz = collect;
            return this;
        }

        public final MY3jR q1ORKN(String screenName) {
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            this.aXYSYCVY = screenName;
            return this;
        }

        public final MY3jR qLLw0g(LNd998w popupName) {
            Intrinsics.checkNotNullParameter(popupName, "popupName");
            this.osx7Pl0E = popupName;
            Pair pairZDWsfFRp = HicDZW.eszJ2B0a.aXYSYCVY(U080F.eszJ2B0a.q1ORKN()).zDWsfFRp(popupName);
            this.qLLw0g = ((Number) pairZDWsfFRp.getFirst()).intValue();
            if (pairZDWsfFRp.getSecond() == VI3TfJlk.OVERRULED) {
                this.ivfTYNl = true;
                return this;
            }
            if (pairZDWsfFRp.getSecond() == VI3TfJlk.MANDATORY) {
                this.zDWsfFRp = true;
            }
            return this;
        }

        public final MY3jR rjljd6i(RkdvoZ lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            zPJpxWz(lifecycleOwner);
            return this;
        }

        public final MY3jR uTIfLNK0(String trackingId) {
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            this.oZ7qYn = trackingId;
            return this;
        }

        public final MY3jR uYRSwDm(CJRCommonNetworkCall.VerticalId verticalId) {
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            this.eLbhX59K = verticalId;
            return this;
        }

        public final IDClkQ0 zDWsfFRp() {
            String str;
            CJRCommonNetworkCall.VerticalId verticalId;
            LNd998w lNd998w;
            JQAVH jqavh;
            Function1 function1;
            Function1 function2;
            U080F u080f = U080F.eszJ2B0a;
            u080f.yxejkub();
            LNd998w lNd998w2 = this.osx7Pl0E;
            JQAVH jqavh2 = null;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupID");
                lNd998w2 = null;
            }
            JQAVH jqavh3 = this.dUI84;
            if (jqavh3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                jqavh3 = null;
            }
            u080f.q1ORKN();
            Objects.toString(lNd998w2);
            Objects.toString(jqavh3);
            String str2 = this.aXYSYCVY;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenName");
                str = null;
            } else {
                str = str2;
            }
            CJRCommonNetworkCall.VerticalId verticalId2 = this.eLbhX59K;
            if (verticalId2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
                verticalId = null;
            } else {
                verticalId = verticalId2;
            }
            boolean z10 = this.zDWsfFRp;
            boolean z11 = this.ivfTYNl;
            LNd998w lNd998w3 = this.osx7Pl0E;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupID");
                lNd998w = null;
            } else {
                lNd998w = lNd998w3;
            }
            int i10 = this.qLLw0g;
            JQAVH jqavh4 = this.dUI84;
            if (jqavh4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                jqavh = null;
            } else {
                jqavh = jqavh4;
            }
            AAnYcst aAnYcst = new AAnYcst(str, verticalId, z10, z11, lNd998w, i10, jqavh, null, 128, null);
            u080f.yxejkub();
            u080f.jAM6dcNA();
            if (u080f.zPJpxWz().osx7Pl0E(aAnYcst)) {
                if (u080f.jAM6dcNA()) {
                    u080f.yxejkub();
                    LNd998w lNd998w4 = this.osx7Pl0E;
                    if (lNd998w4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popupID");
                        lNd998w4 = null;
                    }
                    Objects.toString(lNd998w4);
                }
                Function1 function3 = this.zPJpxWz;
                if (function3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collectError");
                    function3 = null;
                }
                LNd998w lNd998w5 = this.osx7Pl0E;
                if (lNd998w5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupID");
                    lNd998w5 = null;
                }
                u080f.eImdmIyv(function3, lNd998w5);
                return null;
            }
            u080f.yxejkub();
            aXYSYCVY(aAnYcst);
            CJRCommonNetworkCall.VerticalId verticalId3 = this.eLbhX59K;
            if (verticalId3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
                verticalId3 = null;
            }
            com.paytm.utility.pds.eventflux.W7Cnq5 w7Cnq5 = new com.paytm.utility.pds.eventflux.W7Cnq5(verticalId3.toString(), eLbhX59K());
            LNd998w lNd998w6 = this.osx7Pl0E;
            if (lNd998w6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupID");
                lNd998w6 = null;
            }
            JQAVH jqavh5 = this.dUI84;
            if (jqavh5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                jqavh5 = null;
            }
            String str3 = this.aXYSYCVY;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenName");
                str3 = null;
            }
            String str4 = this.oZ7qYn;
            Function1 function4 = this.rjljd6i;
            if (function4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectSuccess");
                function1 = null;
            } else {
                function1 = function4;
            }
            Function1 function5 = this.zPJpxWz;
            if (function5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectError");
                function2 = null;
            } else {
                function2 = function5;
            }
            IDClkQ0 iDClkQ0UTIfLNK0 = w7Cnq5.uTIfLNK0(lNd998w6, jqavh5, str3, str4, function1, function2);
            if (this.ivfTYNl) {
                u080f.eTQUrp(true);
            }
            if (!this.ivfTYNl || U080F.q1ORKN == null) {
                u080f.yxejkub();
                LNd998w lNd998w7 = this.osx7Pl0E;
                if (lNd998w7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupID");
                    lNd998w7 = null;
                }
                JQAVH jqavh6 = this.dUI84;
                if (jqavh6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                } else {
                    jqavh2 = jqavh6;
                }
                Objects.toString(lNd998w7);
                Objects.toString(jqavh2);
                return iDClkQ0UTIfLNK0;
            }
            u080f.yxejkub();
            LNd998w lNd998w8 = this.osx7Pl0E;
            if (lNd998w8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupID");
                lNd998w8 = null;
            }
            JQAVH jqavh7 = this.dUI84;
            if (jqavh7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                jqavh7 = null;
            }
            Objects.toString(lNd998w8);
            Objects.toString(jqavh7);
            try {
                u080f.mK94T(true);
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    looperMyLooper = Looper.getMainLooper();
                }
                new Handler(looperMyLooper).post(new Runnable() { // from class: M7.SFMiYa
                    @Override // java.lang.Runnable
                    public final void run() {
                        U080F.MY3jR.ivfTYNl();
                    }
                });
                return iDClkQ0UTIfLNK0;
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                U080F.eszJ2B0a.yxejkub();
                LNd998w lNd998w9 = this.osx7Pl0E;
                if (lNd998w9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupID");
                    lNd998w9 = null;
                }
                JQAVH jqavh8 = this.dUI84;
                if (jqavh8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activeHostActivity");
                } else {
                    jqavh2 = jqavh8;
                }
                Objects.toString(lNd998w9);
                Objects.toString(jqavh2);
                Unit unit = Unit.INSTANCE;
                return iDClkQ0UTIfLNK0;
            }
        }

        public final void zPJpxWz(RkdvoZ rkdvoZ) {
            Intrinsics.checkNotNullParameter(rkdvoZ, "<set-?>");
            this.eszJ2B0a = rkdvoZ;
        }
    }

    static {
        String simpleName = U080F.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        aXYSYCVY = simpleName;
        eLbhX59K = new ConcurrentHashMap();
        osx7Pl0E = Collections.synchronizedList(new ArrayList());
        dUI84 = JQAVH.DEFAULTHOME;
        uTIfLNK0 = 1;
        uYRSwDm = LazyKt.lazy(new Function0() { // from class: M7.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.oyaOvpOs();
            }
        });
        yxejkub = 8;
    }

    public static final Bv3FS oyaOvpOs() {
        return new Bv3FS();
    }

    public final void bsO5Vo(JQAVH pdsHostActivity) {
        Intrinsics.checkNotNullParameter(pdsHostActivity, "pdsHostActivity");
        AAnYcst aAnYcst = ivfTYNl;
        Objects.toString(pdsHostActivity);
        Objects.toString(aAnYcst);
        if (zDWsfFRp != null) {
            AAnYcst aAnYcst2 = ivfTYNl;
            Objects.toString(aAnYcst2 != null ? aAnYcst2.eLbhX59K() : null);
            dUI84 = pdsHostActivity;
            com.paytm.utility.pds.eventflux.MY3jR mY3jR = com.paytm.utility.pds.eventflux.MY3jR.njNibPNp;
            EventType eventType = EventType.POPUP_FORCE_CLOSE_EVENT;
            AAnYcst aAnYcst3 = ivfTYNl;
            mY3jR.eszJ2B0a(eventType, new com.paytm.utility.pds.eventflux.AAnYcst(eventType, aAnYcst3 != null ? aAnYcst3.eLbhX59K() : null, uTIfLNK0, false, 8, null));
        }
    }

    public final void c1pvtY() {
        Objects.toString(osx7Pl0E);
        if (osx7Pl0E.size() > 0) {
            ivfTYNl = (AAnYcst) osx7Pl0E.get(0);
            com.paytm.utility.pds.eventflux.MY3jR mY3jR = com.paytm.utility.pds.eventflux.MY3jR.njNibPNp;
            EventType eventType = EventType.POPUP_SHOW_OR_DISCARD_EVENT;
            AAnYcst aAnYcst = ivfTYNl;
            mY3jR.eszJ2B0a(eventType, new com.paytm.utility.pds.eventflux.AAnYcst(eventType, aAnYcst != null ? aAnYcst.eLbhX59K() : null, uTIfLNK0, false, 8, null));
        }
    }

    public final JQAVH dUI84() {
        return dUI84;
    }

    public final void eImdmIyv(Function1 function1, LNd998w lNd998w) {
        Objects.toString(lNd998w);
        function1.invoke(new com.paytm.utility.pds.eventflux.HicDZW(com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_REQUEST_REJECTED_EVENT, lNd998w, null, HicDZW.eszJ2B0a.ivfTYNl(uTIfLNK0, lNd998w), 0, false, 52, null));
    }

    public final void eTQUrp(boolean z10) {
        zPJpxWz = z10;
    }

    public final void ivfTYNl() {
        JQAVH jqavh = dUI84;
        ConcurrentHashMap concurrentHashMap = eLbhX59K;
        PriorityQueue priorityQueue = (PriorityQueue) concurrentHashMap.get(jqavh);
        if (priorityQueue != null) {
            priorityQueue.size();
        }
        Objects.toString(jqavh);
        PriorityQueue priorityQueue2 = (PriorityQueue) concurrentHashMap.get(dUI84);
        if (priorityQueue2 != null) {
            priorityQueue2.clear();
        }
        JQAVH jqavh2 = dUI84;
        PriorityQueue priorityQueue3 = (PriorityQueue) concurrentHashMap.get(jqavh2);
        if (priorityQueue3 != null) {
            priorityQueue3.size();
        }
        Objects.toString(jqavh2);
        zPJpxWz = false;
        qLLw0g = false;
    }

    public final boolean jAM6dcNA() {
        return qLLw0g;
    }

    public final void mK94T(boolean z10) {
        qLLw0g = z10;
    }

    public final List mTWLV() {
        return osx7Pl0E;
    }

    public final void n84TFkA9() {
        CJRCommonNetworkCall.VerticalId verticalIdOsx7Pl0E;
        String strName;
        String strIvfTYNl;
        HicDZW.MY3jR mY3jR = HicDZW.eszJ2B0a;
        AAnYcst aAnYcst = ivfTYNl;
        String str = (aAnYcst == null || (strIvfTYNl = aAnYcst.ivfTYNl()) == null) ? "" : strIvfTYNl;
        AAnYcst aAnYcst2 = ivfTYNl;
        String str2 = (aAnYcst2 == null || (verticalIdOsx7Pl0E = aAnYcst2.osx7Pl0E()) == null || (strName = verticalIdOsx7Pl0E.name()) == null) ? "" : strName;
        AAnYcst aAnYcst3 = ivfTYNl;
        String strValueOf = String.valueOf(aAnYcst3 != null ? aAnYcst3.eLbhX59K() : null);
        AAnYcst aAnYcst4 = ivfTYNl;
        HicDZW.MY3jR.dUI84(mY3jR, "pds_popup_dismissed", aAnYcst4 != null ? aAnYcst4.eszJ2B0a() : null, str, str2, strValueOf, uTIfLNK0, rjljd6i, null, 128, null);
        IDClkQ0 iDClkQ0 = zDWsfFRp;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        zDWsfFRp = null;
        ivfTYNl = null;
        if (osx7Pl0E.size() > 0) {
            c1pvtY();
        }
    }

    public final void nyeBEo(RFQ3AA8 pdsOnDemandResultDeclareListener) {
        Intrinsics.checkNotNullParameter(pdsOnDemandResultDeclareListener, "pdsOnDemandResultDeclareListener");
        q1ORKN = pdsOnDemandResultDeclareListener;
    }

    public final int oZ7qYn() {
        return rjljd6i;
    }

    public final void osx7Pl0E() {
        AAnYcst aAnYcstOsx7Pl0E;
        AAnYcst aAnYcstOsx7Pl0E2;
        AAnYcst aAnYcstOsx7Pl0E3;
        AAnYcst aAnYcstOsx7Pl0E4;
        ConcurrentHashMap concurrentHashMap = eLbhX59K;
        PriorityQueue priorityQueue = (PriorityQueue) concurrentHashMap.get(dUI84);
        Lx1jI lx1jI = priorityQueue != null ? (Lx1jI) priorityQueue.poll() : null;
        if (lx1jI != null) {
            osx7Pl0E.add(lx1jI.osx7Pl0E());
        }
        if ((lx1jI != null && (aAnYcstOsx7Pl0E4 = lx1jI.osx7Pl0E()) != null && aAnYcstOsx7Pl0E4.oZ7qYn()) || (lx1jI != null && (aAnYcstOsx7Pl0E = lx1jI.osx7Pl0E()) != null && aAnYcstOsx7Pl0E.dUI84())) {
            PriorityQueue priorityQueue2 = (PriorityQueue) concurrentHashMap.get(dUI84);
            Lx1jI lx1jI2 = priorityQueue2 != null ? (Lx1jI) priorityQueue2.poll() : null;
            if ((lx1jI2 != null && (aAnYcstOsx7Pl0E3 = lx1jI2.osx7Pl0E()) != null && aAnYcstOsx7Pl0E3.oZ7qYn()) || (lx1jI2 != null && (aAnYcstOsx7Pl0E2 = lx1jI2.osx7Pl0E()) != null && aAnYcstOsx7Pl0E2.dUI84())) {
                osx7Pl0E.add(lx1jI2.osx7Pl0E());
            }
        }
        Objects.toString(osx7Pl0E);
        ivfTYNl = lx1jI != null ? lx1jI.osx7Pl0E() : null;
    }

    public final int q1ORKN() {
        return uTIfLNK0;
    }

    public final ConcurrentHashMap qLLw0g() {
        return eLbhX59K;
    }

    public final void rJCQt16(JQAVH pdsHostActivity) {
        Intrinsics.checkNotNullParameter(pdsHostActivity, "pdsHostActivity");
        Objects.toString(pdsHostActivity);
        dUI84 = pdsHostActivity;
        PriorityQueue priorityQueue = (PriorityQueue) eLbhX59K.get(pdsHostActivity);
        if (priorityQueue != null && !priorityQueue.isEmpty()) {
            Objects.toString(pdsHostActivity);
            ivfTYNl();
            com.paytm.utility.pds.eventflux.MY3jR mY3jR = com.paytm.utility.pds.eventflux.MY3jR.njNibPNp;
            EventType eventType = EventType.POPUP_SHOW_OR_DISCARD_EVENT;
            mY3jR.eszJ2B0a(eventType, new com.paytm.utility.pds.eventflux.AAnYcst(eventType, null, uTIfLNK0, true, 2, null));
        }
        uTIfLNK0++;
    }

    public final int rjljd6i() {
        return oZ7qYn;
    }

    public final boolean rtsRj() {
        return zPJpxWz;
    }

    public final boolean sMxPLer(JQAVH pdsHostActivity) {
        Intrinsics.checkNotNullParameter(pdsHostActivity, "pdsHostActivity");
        Objects.toString(pdsHostActivity);
        dUI84 = pdsHostActivity;
        PriorityQueue priorityQueue = (PriorityQueue) eLbhX59K.get(pdsHostActivity);
        if ((priorityQueue != null ? priorityQueue.size() : 0) <= 0) {
            rjljd6i++;
            return false;
        }
        oZ7qYn++;
        Objects.toString(pdsHostActivity);
        osx7Pl0E();
        ivfTYNl();
        c1pvtY();
        return true;
    }

    public final W7Cnq5 uTIfLNK0() {
        return (W7Cnq5) HicDZW.eszJ2B0a.eLbhX59K().get(0);
    }

    public final W7Cnq5 uYRSwDm() {
        return (W7Cnq5) HicDZW.eszJ2B0a.eLbhX59K().get(1);
    }

    public final void wtGiK9b(IDClkQ0 iDClkQ0) {
        zDWsfFRp = iDClkQ0;
    }

    public final String yxejkub() {
        return aXYSYCVY;
    }

    public final Bv3FS zPJpxWz() {
        return (Bv3FS) uYRSwDm.getValue();
    }
}
