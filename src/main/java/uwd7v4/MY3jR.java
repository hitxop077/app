package uwd7v4;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final C2290MY3jR c1pvtY = new C2290MY3jR(null);
    public final int aXYSYCVY;
    public GestureDetector bsO5Vo;
    public boolean dUI84;
    public final int eLbhX59K;
    public final Context eszJ2B0a;
    public int ivfTYNl;
    public long jAM6dcNA;
    public boolean mTWLV;
    public int n84TFkA9;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public float oyaOvpOs;
    public float q1ORKN;
    public float qLLw0g;
    public float rJCQt16;
    public float rjljd6i;
    public float rtsRj;
    public boolean sMxPLer;
    public float uTIfLNK0;
    public float uYRSwDm;
    public long yxejkub;
    public final AAnYcst zDWsfFRp;
    public float zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        boolean eszJ2B0a(RFQ3AA8 rfq3aa8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends GestureDetector.SimpleOnGestureListener {
        public LNd998w() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            MY3jR.this.rtsRj = e10.getX();
            MY3jR.this.oyaOvpOs = e10.getY();
            MY3jR.this.n84TFkA9 = 1;
            return true;
        }
    }

    /* JADX INFO: renamed from: uwd7v4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2290MY3jR {
        public /* synthetic */ C2290MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2290MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final long eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public final float zDWsfFRp;

            public AAnYcst(long j10, int i10, int i11, float f10) {
                super(j10, i10, i11, null);
                this.zDWsfFRp = f10;
            }
        }

        /* JADX INFO: renamed from: uwd7v4.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2291MY3jR extends RFQ3AA8 {
            public C2291MY3jR(long j10, int i10, int i11) {
                super(j10, i10, i11, null);
            }
        }

        /* JADX INFO: renamed from: uwd7v4.MY3jR$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2292RFQ3AA8 extends RFQ3AA8 {
            public final float zDWsfFRp;

            public C2292RFQ3AA8(long j10, int i10, int i11, float f10) {
                super(j10, i10, i11, null);
                this.zDWsfFRp = f10;
            }

            public final float eszJ2B0a() {
                return this.zDWsfFRp;
            }
        }

        public /* synthetic */ RFQ3AA8(long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, i10, i11);
        }

        public RFQ3AA8(long j10, int i10, int i11) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MY3jR(Context context, AAnYcst listener) {
        this(context, 0, 0, listener, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final boolean ivfTYNl() {
        return this.n84TFkA9 != 0;
    }

    public final boolean osx7Pl0E(MotionEvent event) {
        boolean z10;
        float f10;
        float f11;
        Intrinsics.checkNotNullParameter(event, "event");
        this.yxejkub = event.getEventTime();
        int actionMasked = event.getActionMasked();
        if (this.dUI84) {
            this.bsO5Vo.onTouchEvent(event);
        }
        int pointerCount = event.getPointerCount();
        boolean z11 = (event.getButtonState() & 32) != 0;
        boolean z12 = this.n84TFkA9 == 2 && !z11;
        boolean z13 = actionMasked == 1 || actionMasked == 3 || z12;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z13) {
            if (this.mTWLV) {
                z10 = true;
                this.zDWsfFRp.eszJ2B0a(new RFQ3AA8.AAnYcst(this.yxejkub, this.ivfTYNl, this.osx7Pl0E, zDWsfFRp()));
                this.mTWLV = false;
                this.rJCQt16 = 0.0f;
                this.n84TFkA9 = 0;
            } else {
                z10 = true;
                if (ivfTYNl() && z13) {
                    this.mTWLV = false;
                    this.rJCQt16 = 0.0f;
                    this.n84TFkA9 = 0;
                }
            }
            if (z13) {
                return z10;
            }
        } else {
            z10 = true;
        }
        if (!this.mTWLV && this.oZ7qYn && !ivfTYNl() && !z13 && z11) {
            this.rtsRj = event.getX();
            this.oyaOvpOs = event.getY();
            this.n84TFkA9 = 2;
            this.rJCQt16 = 0.0f;
        }
        boolean z14 = (actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z12) ? z10 : false;
        boolean z15 = actionMasked == 6 ? z10 : false;
        int actionIndex = z15 ? event.getActionIndex() : -1;
        int i10 = z15 ? pointerCount - 1 : pointerCount;
        if (ivfTYNl()) {
            f11 = this.rtsRj;
            f10 = this.oyaOvpOs;
            this.sMxPLer = event.getY() < f10 ? z10 : false;
        } else {
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i11 = 0; i11 < pointerCount; i11++) {
                if (actionIndex != i11) {
                    x10 += event.getX(i11);
                    y10 += event.getY(i11);
                }
            }
            float f12 = i10;
            float f13 = x10 / f12;
            f10 = y10 / f12;
            f11 = f13;
        }
        float fAbs2 = 0.0f;
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (actionIndex != i12) {
                fAbs += Math.abs(event.getX(i12) - f11);
                fAbs2 += Math.abs(event.getY(i12) - f10);
            }
        }
        float f14 = i10;
        float f15 = fAbs / f14;
        float f16 = fAbs2 / f14;
        float f17 = 2;
        float f18 = f15 * f17;
        float f19 = f16 * f17;
        float fHypot = ivfTYNl() ? f19 : (float) Math.hypot(f18, f19);
        boolean z16 = this.mTWLV;
        this.ivfTYNl = MathKt.roundToInt(f11);
        this.osx7Pl0E = MathKt.roundToInt(f10);
        if (!ivfTYNl() && this.mTWLV && (fHypot < this.eLbhX59K || z14)) {
            this.zDWsfFRp.eszJ2B0a(new RFQ3AA8.AAnYcst(this.yxejkub, this.ivfTYNl, this.osx7Pl0E, zDWsfFRp()));
            this.mTWLV = false;
            this.rJCQt16 = fHypot;
        }
        if (z14) {
            this.qLLw0g = f18;
            this.uTIfLNK0 = f18;
            this.q1ORKN = f19;
            this.uYRSwDm = f19;
            this.rjljd6i = fHypot;
            this.zPJpxWz = fHypot;
            this.rJCQt16 = fHypot;
        }
        int i13 = ivfTYNl() ? this.aXYSYCVY : this.eLbhX59K;
        if (!this.mTWLV && fHypot >= i13 && (z16 || Math.abs(fHypot - this.rJCQt16) > this.aXYSYCVY)) {
            this.qLLw0g = f18;
            this.uTIfLNK0 = f18;
            this.q1ORKN = f19;
            this.uYRSwDm = f19;
            this.rjljd6i = fHypot;
            this.zPJpxWz = fHypot;
            long j10 = this.yxejkub;
            this.jAM6dcNA = j10;
            this.mTWLV = this.zDWsfFRp.eszJ2B0a(new RFQ3AA8.C2291MY3jR(j10, this.ivfTYNl, this.osx7Pl0E));
        }
        if (actionMasked == 2) {
            this.qLLw0g = f18;
            this.q1ORKN = f19;
            this.rjljd6i = fHypot;
            if (this.mTWLV ? this.zDWsfFRp.eszJ2B0a(new RFQ3AA8.C2292RFQ3AA8(this.yxejkub, this.ivfTYNl, this.osx7Pl0E, zDWsfFRp())) : z10) {
                this.uTIfLNK0 = this.qLLw0g;
                this.uYRSwDm = this.q1ORKN;
                this.zPJpxWz = this.rjljd6i;
                this.jAM6dcNA = this.yxejkub;
            }
        }
        return z10;
    }

    public final float zDWsfFRp() {
        if (!ivfTYNl()) {
            float f10 = this.zPJpxWz;
            if (f10 > 0.0f) {
                return this.rjljd6i / f10;
            }
            return 1.0f;
        }
        boolean z10 = this.sMxPLer;
        boolean z11 = (z10 && this.rjljd6i < this.zPJpxWz) || (!z10 && this.rjljd6i > this.zPJpxWz);
        float fAbs = Math.abs(1 - (this.rjljd6i / this.zPJpxWz)) * 0.5f;
        if (this.zPJpxWz <= this.aXYSYCVY) {
            return 1.0f;
        }
        return z11 ? fAbs + 1.0f : 1.0f - fAbs;
    }

    public MY3jR(Context context, int i10, int i11, AAnYcst listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = context;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = listener;
        this.dUI84 = true;
        this.oZ7qYn = true;
        this.bsO5Vo = new GestureDetector(context, new LNd998w());
    }

    public /* synthetic */ MY3jR(Context context, int i10, int i11, AAnYcst aAnYcst, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? ViewConfiguration.get(context).getScaledTouchSlop() * 2 : i10, (i12 & 4) != 0 ? 0 : i11, aAnYcst);
    }
}
