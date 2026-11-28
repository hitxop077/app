package p269io.netty.util;

import androidx.concurrent.futures.AAnYcst;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Bv3FS implements W7Cnq5 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final AtomicReferenceFieldUpdater<Bv3FS, MY3jR[]> ATTRIBUTES_UPDATER = AtomicReferenceFieldUpdater.newUpdater(Bv3FS.class, MY3jR[].class, "attributes");
    private static final MY3jR[] EMPTY_ATTRIBUTES = new MY3jR[0];
    private volatile MY3jR[] attributes = EMPTY_ATTRIBUTES;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicReference implements N1vNRFSd {
        private static final AtomicReferenceFieldUpdater<MY3jR, Bv3FS> MAP_UPDATER = AtomicReferenceFieldUpdater.newUpdater(MY3jR.class, Bv3FS.class, "attributeMap");
        private static final long serialVersionUID = -2661411462200283011L;
        private volatile Bv3FS attributeMap;
        private final XbU7b key;

        public MY3jR(Bv3FS bv3FS, XbU7b xbU7b) {
            this.attributeMap = bv3FS;
            this.key = xbU7b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isRemoved() {
            return this.attributeMap == null;
        }

        public Object getAndRemove() {
            Bv3FS bv3FS = this.attributeMap;
            boolean z10 = bv3FS != null && AAnYcst.eszJ2B0a(MAP_UPDATER, this, bv3FS, null);
            Object andSet = getAndSet(null);
            if (z10) {
                bv3FS.osx7Pl0E(this.key, this);
            }
            return andSet;
        }

        public XbU7b key() {
            return this.key;
        }

        public void remove() {
            Bv3FS bv3FS = this.attributeMap;
            boolean z10 = bv3FS != null && AAnYcst.eszJ2B0a(MAP_UPDATER, this, bv3FS, null);
            set(null);
            if (z10) {
                bv3FS.osx7Pl0E(this.key, this);
            }
        }

        public Object setIfAbsent(Object obj) {
            Object obj2;
            do {
                obj2 = null;
                if (compareAndSet(null, obj)) {
                    break;
                }
                obj2 = get();
            } while (obj2 == null);
            return obj2;
        }
    }

    public static void eszJ2B0a(MY3jR[] mY3jRArr, int i10, MY3jR[] mY3jRArr2, MY3jR mY3jR) {
        int iOsx7Pl0E = mY3jR.key.osx7Pl0E();
        int i11 = i10 - 1;
        while (i11 >= 0) {
            MY3jR mY3jR2 = mY3jRArr[i11];
            if (mY3jR2.key.osx7Pl0E() < iOsx7Pl0E) {
                break;
            }
            mY3jRArr2[i11 + 1] = mY3jR2;
            i11--;
        }
        int i12 = i11 + 1;
        mY3jRArr2[i12] = mY3jR;
        if (i12 > 0) {
            System.arraycopy(mY3jRArr, 0, mY3jRArr2, 0, i12);
        }
    }

    public static int oZ7qYn(MY3jR[] mY3jRArr, XbU7b xbU7b) {
        int length = mY3jRArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            XbU7b xbU7b2 = mY3jRArr[i11].key;
            if (xbU7b2 == xbU7b) {
                return i11;
            }
            if (xbU7b2.osx7Pl0E() < xbU7b.osx7Pl0E()) {
                i10 = i11 + 1;
            } else {
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    @Override // p269io.netty.util.W7Cnq5
    public <T> N1vNRFSd attr(XbU7b xbU7b) {
        MY3jR[] mY3jRArr;
        MY3jR[] mY3jRArr2;
        VVpVRy.eLbhX59K(xbU7b, "key");
        MY3jR mY3jR = null;
        do {
            mY3jRArr = this.attributes;
            int iOZ7qYn = oZ7qYn(mY3jRArr, xbU7b);
            if (iOZ7qYn >= 0) {
                MY3jR mY3jR2 = mY3jRArr[iOZ7qYn];
                if (!mY3jR2.isRemoved()) {
                    return mY3jR2;
                }
                if (mY3jR == null) {
                    mY3jR = new MY3jR(this, xbU7b);
                }
                mY3jRArr2 = (MY3jR[]) Arrays.copyOf(mY3jRArr, mY3jRArr.length);
                mY3jRArr2[iOZ7qYn] = mY3jR;
            } else {
                if (mY3jR == null) {
                    mY3jR = new MY3jR(this, xbU7b);
                }
                int length = mY3jRArr.length;
                mY3jRArr2 = new MY3jR[length + 1];
                eszJ2B0a(mY3jRArr, length, mY3jRArr2, mY3jR);
            }
        } while (!AAnYcst.eszJ2B0a(ATTRIBUTES_UPDATER, this, mY3jRArr, mY3jRArr2));
        return mY3jR;
    }

    public <T> boolean hasAttr(XbU7b xbU7b) {
        VVpVRy.eLbhX59K(xbU7b, "key");
        return oZ7qYn(this.attributes, xbU7b) >= 0;
    }

    public final void osx7Pl0E(XbU7b xbU7b, MY3jR mY3jR) {
        MY3jR[] mY3jRArr;
        MY3jR[] mY3jRArr2;
        do {
            mY3jRArr = this.attributes;
            int iOZ7qYn = oZ7qYn(mY3jRArr, xbU7b);
            if (iOZ7qYn < 0 || mY3jRArr[iOZ7qYn] != mY3jR) {
                return;
            }
            int length = mY3jRArr.length;
            int i10 = length - 1;
            mY3jRArr2 = i10 == 0 ? EMPTY_ATTRIBUTES : new MY3jR[i10];
            System.arraycopy(mY3jRArr, 0, mY3jRArr2, 0, iOZ7qYn);
            int i11 = (length - iOZ7qYn) - 1;
            if (i11 > 0) {
                System.arraycopy(mY3jRArr, iOZ7qYn + 1, mY3jRArr2, iOZ7qYn, i11);
            }
        } while (!AAnYcst.eszJ2B0a(ATTRIBUTES_UPDATER, this, mY3jRArr, mY3jRArr2));
    }
}
