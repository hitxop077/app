package L1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.jackpocket.scratchoff.ScratchoffState;
import com.jackpocket.scratchoff.paths.ScratchPathPoint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b implements View.OnTouchListener, N1vNRFSd.InterfaceC0110N1vNRFSd, W7Cnq5.AAnYcst, M1.AAnYcst {
    public boolean bBHqyf;
    public long cOkM2;
    public boolean ca3iT;
    public float dNE3s;
    public W7Cnq5 fdmP9GD;
    public boolean nhkrxQ;
    public final WeakReference njNibPNp;
    public ScratchoffState qLTwSRg;
    public int xINpNt2d;
    public N1vNRFSd zYD7SXW6;
    public int[] zigsCJW;
    public WeakReference vo5p9AUA = new WeakReference(null);
    public WeakReference gmzPK = new WeakReference(null);
    public W7Cnq5.RFQ3AA8 vskcqLTQ = W7Cnq5.RFQ3AA8.HIGH;
    public W7Cnq5.N1vNRFSd pz7TsV = new W7Cnq5.LNd998w();
    public boolean i2VlO = false;
    public Interpolator xnFvJEz = new LinearInterpolator();
    public boolean sRtu3PUY = false;
    public boolean ytgMq = false;
    public final List lw3QOa = new ArrayList();
    public final LinkedBlockingQueue kEFka3 = new LinkedBlockingQueue();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            XbU7b.this.n84TFkA9();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ RFQ3AA8 njNibPNp;
        public final /* synthetic */ float vo5p9AUA;

        public MY3jR(RFQ3AA8 rfq3aa8, float f10) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.eszJ2B0a(XbU7b.this, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(XbU7b xbU7b);

        void eszJ2B0a(XbU7b xbU7b, float f10);
    }

    public XbU7b(View view) {
        this.njNibPNp = new WeakReference(view);
        Resources resources = view.getContext().getResources();
        this.xINpNt2d = (int) resources.getDimension(L1.AAnYcst.scratch__touch_radius);
        this.dNE3s = resources.getInteger(LNd998w.scratch__threshold_completion_percent) / 100.0f;
        this.ca3iT = resources.getBoolean(L1.MY3jR.scratch__clear_on_threshold_reached_enabled);
        this.cOkM2 = resources.getInteger(LNd998w.scratch__clear_animation_duration_ms);
        this.bBHqyf = resources.getBoolean(L1.MY3jR.scratch__clear_animation_enabled);
        this.nhkrxQ = resources.getBoolean(L1.MY3jR.scratch__state_restoration_enabled);
    }

    public static XbU7b uTIfLNK0(ViewGroup viewGroup, int i10) {
        KeyEvent.Callback callbackFindViewById = viewGroup.findViewById(i10);
        if (callbackFindViewById instanceof O1.MY3jR) {
            return ((O1.MY3jR) callbackFindViewById).getScratchoffController();
        }
        return null;
    }

    @Override // L1.W7Cnq5.AAnYcst
    public void aXYSYCVY() {
        eImdmIyv(new AAnYcst());
    }

    public ScratchoffState bsO5Vo(Parcelable parcelable) {
        if (this.nhkrxQ) {
            return new ScratchoffState(parcelable, mTWLV(), this.i2VlO, uYRSwDm());
        }
        return null;
    }

    public void c1pvtY(ScratchoffState scratchoffState) {
        int[] iArrEszJ2B0a = scratchoffState.eszJ2B0a();
        int[] iArrMTWLV = mTWLV();
        if (iArrEszJ2B0a[0] == iArrMTWLV[0] && iArrEszJ2B0a[1] == iArrMTWLV[1]) {
            if (!scratchoffState.eLbhX59K()) {
                ivfTYNl(scratchoffState.aXYSYCVY());
                return;
            }
            boolean z10 = this.bBHqyf;
            this.bBHqyf = false;
            oZ7qYn();
            this.bBHqyf = z10;
        }
    }

    public XbU7b ceTXybVl(Context context, int i10) {
        return d3penA((int) ((i10 * context.getResources().getDisplayMetrics().density) + 0.5f));
    }

    public XbU7b d3penA(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("touchRadius must be greater than 0");
        }
        this.xINpNt2d = i10;
        return this;
    }

    public XbU7b dUI84() {
        View view = (View) this.njNibPNp.get();
        if (view == null) {
            throw new IllegalStateException("Cannot attach to a null View!");
        }
        this.kEFka3.clear();
        this.zYD7SXW6 = zPJpxWz().osx7Pl0E(this, view, (View) this.vo5p9AUA.get());
        this.fdmP9GD = qLLw0g();
        view.setOnTouchListener(this);
        return this;
    }

    public void eImdmIyv(Runnable runnable) {
        View viewYxejkub = yxejkub();
        if (viewYxejkub != null) {
            viewYxejkub.post(runnable);
        }
    }

    @Override // L1.W7Cnq5.AAnYcst
    public void eLbhX59K(float f10) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.gmzPK.get();
        if (rfq3aa8 == null) {
            return;
        }
        eImdmIyv(new MY3jR(rfq3aa8, f10));
    }

    public void eTQUrp() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 != null) {
            w7Cnq5.dUI84(this.zigsCJW);
        }
    }

    public XbU7b egsKh(float f10) {
        this.dNE3s = f10;
        return this;
    }

    @Override // L1.W7Cnq5.N1vNRFSd
    public List eszJ2B0a(Bitmap bitmap) {
        return this.pz7TsV.eszJ2B0a(bitmap);
    }

    public void fk0tr(Parcelable parcelable) {
        if (this.nhkrxQ && (parcelable instanceof ScratchoffState)) {
            this.qLTwSRg = (ScratchoffState) parcelable;
        }
    }

    public XbU7b gA0EO(View view) {
        this.vo5p9AUA = new WeakReference(view);
        return this;
    }

    @Override // M1.AAnYcst
    public void ivfTYNl(Collection collection) {
        osx7Pl0E(collection, this.zYD7SXW6);
        osx7Pl0E(collection, this.fdmP9GD);
        this.kEFka3.addAll(collection);
        mK94T();
    }

    public float jAM6dcNA() {
        return this.dNE3s;
    }

    public XbU7b jdF33N(boolean z10) {
        this.ca3iT = z10;
        return this;
    }

    public void mK94T() {
        View viewYxejkub = yxejkub();
        if (viewYxejkub != null) {
            viewYxejkub.postInvalidate();
        }
    }

    public int[] mTWLV() {
        int[] iArr = this.zigsCJW;
        return iArr == null ? new int[]{0, 0} : new int[]{iArr[0], iArr[1]};
    }

    public void n84TFkA9() {
        this.i2VlO = true;
        if (this.ca3iT) {
            oZ7qYn();
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.gmzPK.get();
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY(this);
        }
    }

    public void nyeBEo() {
        this.lw3QOa.clear();
    }

    public XbU7b oZ7qYn() {
        this.sRtu3PUY = false;
        rjljd6i(this.bBHqyf);
        return this;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.ytgMq) {
            return false;
        }
        Iterator it2 = this.lw3QOa.iterator();
        while (it2.hasNext()) {
            ((View.OnTouchListener) it2.next()).onTouch(view, motionEvent);
        }
        if (!this.sRtu3PUY) {
            return false;
        }
        ivfTYNl(ScratchPathPoint.eszJ2B0a(motionEvent));
        return true;
    }

    public void osx7Pl0E(Collection collection, M1.AAnYcst aAnYcst) {
        if (aAnYcst != null) {
            aAnYcst.ivfTYNl(collection);
        }
    }

    public XbU7b oyaOvpOs() {
        W7Cnq5 w7Cnq5 = this.fdmP9GD;
        if (w7Cnq5 != null) {
            w7Cnq5.zDWsfFRp();
        }
        nyeBEo();
        N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        if (n1vNRFSd != null) {
            n1vNRFSd.qLLw0g();
        }
        return this;
    }

    public void q1ORKN(Canvas canvas) {
        N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        if (n1vNRFSd != null) {
            n1vNRFSd.q1ORKN(canvas);
        }
    }

    public W7Cnq5 qLLw0g() {
        return new W7Cnq5(rtsRj(), jAM6dcNA(), rJCQt16(), this);
    }

    public W7Cnq5.RFQ3AA8 rJCQt16() {
        return this.vskcqLTQ;
    }

    public void rjljd6i(boolean z10) {
        N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        if (n1vNRFSd != null) {
            n1vNRFSd.oZ7qYn(z10);
        }
    }

    public int rtsRj() {
        return this.xINpNt2d;
    }

    public void sMxPLer() {
        ScratchoffState scratchoffState = this.qLTwSRg;
        if (scratchoffState != null && this.nhkrxQ && this.sRtu3PUY) {
            this.qLTwSRg = null;
            c1pvtY(scratchoffState);
        }
    }

    public List uYRSwDm() {
        return Arrays.asList((ScratchPathPoint[]) this.kEFka3.toArray(new ScratchPathPoint[0]));
    }

    public XbU7b wtGiK9b(boolean z10) {
        this.bBHqyf = z10;
        return this;
    }

    public View yxejkub() {
        return (View) this.njNibPNp.get();
    }

    public XbU7b z3luKc(RFQ3AA8 rfq3aa8) {
        this.gmzPK = new WeakReference(rfq3aa8);
        return this;
    }

    @Override // L1.N1vNRFSd.InterfaceC0110N1vNRFSd
    public void zDWsfFRp(int i10, int i11) {
        this.zigsCJW = new int[]{i10, i11};
        this.sRtu3PUY = true;
        this.i2VlO = false;
        eTQUrp();
        sMxPLer();
    }

    public N1vNRFSd zPJpxWz() {
        return new N1vNRFSd(this).n84TFkA9(this.cOkM2).bsO5Vo(this.xnFvJEz);
    }
}
