package p269io.reactivex.rxjava3.subjects;

import Qa.VI3TfJlk;
import androidx.camera.view.H8UuVVi;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p269io.reactivex.rxjava3.internal.util.N1vNRFSd;
import p269io.reactivex.rxjava3.internal.util.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends LNd998w {
    public boolean gmzPK;
    public final MY3jR njNibPNp;
    public final AtomicReference vo5p9AUA = new AtomicReference(zYD7SXW6);
    public static final AAnYcst[] zYD7SXW6 = new AAnYcst[0];
    public static final AAnYcst[] xINpNt2d = new AAnYcst[0];
    public static final Object[] fdmP9GD = new Object[0];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AtomicInteger implements Ra.RFQ3AA8 {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final VI3TfJlk downstream;
        Object index;
        final RFQ3AA8 state;

        public AAnYcst(VI3TfJlk vI3TfJlk, RFQ3AA8 rfq3aa8) {
            this.downstream = vI3TfJlk;
            this.state = rfq3aa8;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.state.c1pvtY(this);
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void add(Object obj);

        void addFinal(Object obj);

        boolean compareAndSet(Object obj, Object obj2);

        void replay(AAnYcst aAnYcst);
    }

    public RFQ3AA8(MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
    }

    public static RFQ3AA8 sMxPLer() {
        return new RFQ3AA8(new C1456RFQ3AA8(16));
    }

    public boolean bsO5Vo(AAnYcst aAnYcst) {
        AAnYcst[] aAnYcstArr;
        AAnYcst[] aAnYcstArr2;
        do {
            aAnYcstArr = (AAnYcst[]) this.vo5p9AUA.get();
            if (aAnYcstArr == xINpNt2d) {
                return false;
            }
            int length = aAnYcstArr.length;
            aAnYcstArr2 = new AAnYcst[length + 1];
            System.arraycopy(aAnYcstArr, 0, aAnYcstArr2, 0, length);
            aAnYcstArr2[length] = aAnYcst;
        } while (!H8UuVVi.eszJ2B0a(this.vo5p9AUA, aAnYcstArr, aAnYcstArr2));
        return true;
    }

    public void c1pvtY(AAnYcst aAnYcst) {
        AAnYcst[] aAnYcstArr;
        AAnYcst[] aAnYcstArr2;
        do {
            aAnYcstArr = (AAnYcst[]) this.vo5p9AUA.get();
            if (aAnYcstArr == xINpNt2d || aAnYcstArr == zYD7SXW6) {
                return;
            }
            int length = aAnYcstArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (aAnYcstArr[i10] == aAnYcst) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                aAnYcstArr2 = zYD7SXW6;
            } else {
                AAnYcst[] aAnYcstArr3 = new AAnYcst[length - 1];
                System.arraycopy(aAnYcstArr, 0, aAnYcstArr3, 0, i10);
                System.arraycopy(aAnYcstArr, i10 + 1, aAnYcstArr3, i10, (length - i10) - 1);
                aAnYcstArr2 = aAnYcstArr3;
            }
        } while (!H8UuVVi.eszJ2B0a(this.vo5p9AUA, aAnYcstArr, aAnYcstArr2));
    }

    public AAnYcst[] eImdmIyv(Object obj) {
        this.njNibPNp.compareAndSet(null, obj);
        return (AAnYcst[]) this.vo5p9AUA.getAndSet(xINpNt2d);
    }

    @Override // Qa.VI3TfJlk
    public void onComplete() {
        if (this.gmzPK) {
            return;
        }
        this.gmzPK = true;
        Object objComplete = W7Cnq5.complete();
        MY3jR mY3jR = this.njNibPNp;
        mY3jR.addFinal(objComplete);
        for (AAnYcst aAnYcst : eImdmIyv(objComplete)) {
            mY3jR.replay(aAnYcst);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onError(Throwable th2) {
        N1vNRFSd.eLbhX59K(th2, "onError called with a null Throwable.");
        if (this.gmzPK) {
            Za.MY3jR.mTWLV(th2);
            return;
        }
        this.gmzPK = true;
        Object objError = W7Cnq5.error(th2);
        MY3jR mY3jR = this.njNibPNp;
        mY3jR.addFinal(objError);
        for (AAnYcst aAnYcst : eImdmIyv(objError)) {
            mY3jR.replay(aAnYcst);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onNext(Object obj) {
        N1vNRFSd.eLbhX59K(obj, "onNext called with a null value.");
        if (this.gmzPK) {
            return;
        }
        MY3jR mY3jR = this.njNibPNp;
        mY3jR.add(obj);
        for (AAnYcst aAnYcst : (AAnYcst[]) this.vo5p9AUA.get()) {
            mY3jR.replay(aAnYcst);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
        if (this.gmzPK) {
            rfq3aa8.dispose();
        }
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        AAnYcst aAnYcst = new AAnYcst(vI3TfJlk, this);
        vI3TfJlk.onSubscribe(aAnYcst);
        if (bsO5Vo(aAnYcst) && aAnYcst.cancelled) {
            c1pvtY(aAnYcst);
        } else {
            this.njNibPNp.replay(aAnYcst);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.rxjava3.subjects.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1456RFQ3AA8 extends AtomicReference implements MY3jR {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;

        public C1456RFQ3AA8(int i10) {
            this.buffer = new ArrayList(i10);
        }

        @Override // io.reactivex.rxjava3.subjects.RFQ3AA8.MY3jR
        public void add(Object obj) {
            this.buffer.add(obj);
            this.size++;
        }

        @Override // io.reactivex.rxjava3.subjects.RFQ3AA8.MY3jR
        public void addFinal(Object obj) {
            this.buffer.add(obj);
            trimHead();
            this.size++;
            this.done = true;
        }

        public Object getValue() {
            int i10 = this.size;
            if (i10 == 0) {
                return null;
            }
            List<Object> list = this.buffer;
            Object obj = list.get(i10 - 1);
            if (!W7Cnq5.isComplete(obj) && !W7Cnq5.isError(obj)) {
                return obj;
            }
            if (i10 == 1) {
                return null;
            }
            return list.get(i10 - 2);
        }

        public Object[] getValues(Object[] objArr) {
            int i10 = this.size;
            if (i10 == 0) {
                if (objArr.length != 0) {
                    objArr[0] = null;
                }
                return objArr;
            }
            List<Object> list = this.buffer;
            Object obj = list.get(i10 - 1);
            if ((W7Cnq5.isComplete(obj) || W7Cnq5.isError(obj)) && (i10 = i10 - 1) == 0) {
                if (objArr.length != 0) {
                    objArr[0] = null;
                }
                return objArr;
            }
            if (objArr.length < i10) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10);
            }
            for (int i11 = 0; i11 < i10; i11++) {
                objArr[i11] = list.get(i11);
            }
            if (objArr.length > i10) {
                objArr[i10] = null;
            }
            return objArr;
        }

        @Override // io.reactivex.rxjava3.subjects.RFQ3AA8.MY3jR
        public void replay(AAnYcst aAnYcst) {
            int iIntValue;
            int i10;
            if (aAnYcst.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.buffer;
            VI3TfJlk vI3TfJlk = aAnYcst.downstream;
            Integer num = (Integer) aAnYcst.index;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                aAnYcst.index = 0;
            }
            int iAddAndGet = 1;
            while (!aAnYcst.cancelled) {
                int i11 = this.size;
                while (i11 != iIntValue) {
                    if (aAnYcst.cancelled) {
                        aAnYcst.index = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.done && (i10 = iIntValue + 1) == i11 && i10 == (i11 = this.size)) {
                        if (W7Cnq5.isComplete(obj)) {
                            vI3TfJlk.onComplete();
                        } else {
                            vI3TfJlk.onError(W7Cnq5.getError(obj));
                        }
                        aAnYcst.index = null;
                        aAnYcst.cancelled = true;
                        return;
                    }
                    vI3TfJlk.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.size) {
                    aAnYcst.index = Integer.valueOf(iIntValue);
                    iAddAndGet = aAnYcst.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            aAnYcst.index = null;
        }

        public int size() {
            int i10 = this.size;
            if (i10 == 0) {
                return 0;
            }
            int i11 = i10 - 1;
            Object obj = this.buffer.get(i11);
            return (W7Cnq5.isComplete(obj) || W7Cnq5.isError(obj)) ? i11 : i10;
        }

        public void trimHead() {
        }
    }
}
