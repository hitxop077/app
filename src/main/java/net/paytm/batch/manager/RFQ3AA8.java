package net.paytm.batch.manager;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 {
    public Cq.MY3jR aXYSYCVY;
    public final HandlerThread eLbhX59K;
    public final Context eszJ2B0a;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ p782zq.AAnYcst $event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p782zq.AAnYcst aAnYcst) {
            super(0);
            this.$event = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2116invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2116invoke() {
            RFQ3AA8.this.aXYSYCVY.aXYSYCVY(this.$event);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Cq.MY3jR eszJ2B0a;

        public MY3jR(Cq.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        public static final void eLbhX59K(RFQ3AA8 batch) {
            Intrinsics.checkNotNullParameter(batch, "$batch");
            batch.aXYSYCVY.eszJ2B0a().size();
        }

        public final RFQ3AA8 aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new Dq.AAnYcst(new Bq.RFQ3AA8(new Bq.AAnYcst(context, new Aq.RFQ3AA8())));
            }
            final RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, context, null);
            rfq3aa8.ivfTYNl().post(new Runnable() { // from class: net.paytm.batch.manager.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    RFQ3AA8.MY3jR.eLbhX59K(rfq3aa8);
                }
            });
            return rfq3aa8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            Cq.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR == null) {
                return 0;
            }
            return mY3jR.hashCode();
        }

        public String toString() {
            return "Builder(baseBatchingStrategy=" + this.eszJ2B0a + ")";
        }

        public final Cq.MY3jR zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(Cq.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : mY3jR);
        }
    }

    /* JADX INFO: renamed from: net.paytm.batch.manager.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2130RFQ3AA8 extends Lambda implements Function0 {
        public C2130RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            RFQ3AA8.this.eLbhX59K.start();
            Handler handler = new Handler(RFQ3AA8.this.eLbhX59K.getLooper());
            RFQ3AA8.this.aXYSYCVY.eLbhX59K(handler);
            return handler;
        }
    }

    public /* synthetic */ RFQ3AA8(MY3jR mY3jR, Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, context);
    }

    public static final void oZ7qYn(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "$function");
        function.invoke();
        p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("post runnable");
    }

    public final void dUI84(final Function0 function0) {
        p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("post");
        ivfTYNl().post(new Runnable() { // from class: net.paytm.batch.manager.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.oZ7qYn(function0);
            }
        });
    }

    public Handler ivfTYNl() {
        return osx7Pl0E();
    }

    public final Handler osx7Pl0E() {
        return (Handler) this.zDWsfFRp.getValue();
    }

    public void zDWsfFRp(p782zq.AAnYcst event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dUI84(new AAnYcst(event));
    }

    public RFQ3AA8(MY3jR mY3jR, Context context) {
        this.eszJ2B0a = context;
        Cq.MY3jR mY3jRZDWsfFRp = mY3jR.zDWsfFRp();
        Intrinsics.checkNotNull(mY3jRZDWsfFRp);
        this.aXYSYCVY = mY3jRZDWsfFRp;
        this.eLbhX59K = new HandlerThread("BatchThreadHanlder");
        this.zDWsfFRp = LazyKt.lazy(new C2130RFQ3AA8());
    }
}
