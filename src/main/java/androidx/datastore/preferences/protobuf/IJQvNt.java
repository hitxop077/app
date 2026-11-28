package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt extends GU39Hcg {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, IntCompanionObject.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final GU39Hcg left;
    private final int leftLength;
    private final GU39Hcg right;
    private final int totalLength;
    private final int treeDepth;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GU39Hcg.RFQ3AA8 {
        public final RFQ3AA8 njNibPNp;
        public GU39Hcg.W7Cnq5 vo5p9AUA = aXYSYCVY();

        public MY3jR() {
            this.njNibPNp = new RFQ3AA8(IJQvNt.this, null);
        }

        public final GU39Hcg.W7Cnq5 aXYSYCVY() {
            if (this.njNibPNp.hasNext()) {
                return this.njNibPNp.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA != null;
        }

        @Override // androidx.datastore.preferences.protobuf.GU39Hcg.W7Cnq5
        public byte nextByte() {
            GU39Hcg.W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            if (w7Cnq5 == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = w7Cnq5.nextByte();
            if (!this.vo5p9AUA.hasNext()) {
                this.vo5p9AUA = aXYSYCVY();
            }
            return bNextByte;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Iterator {
        public final ArrayDeque njNibPNp;
        public GU39Hcg.HicDZW vo5p9AUA;

        public /* synthetic */ RFQ3AA8(GU39Hcg gU39Hcg, MY3jR mY3jR) {
            this(gU39Hcg);
        }

        public final GU39Hcg.HicDZW aXYSYCVY() {
            GU39Hcg.HicDZW hicDZWEszJ2B0a;
            do {
                ArrayDeque arrayDeque = this.njNibPNp;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                hicDZWEszJ2B0a = eszJ2B0a(((IJQvNt) this.njNibPNp.pop()).right);
            } while (hicDZWEszJ2B0a.isEmpty());
            return hicDZWEszJ2B0a;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public GU39Hcg.HicDZW next() {
            GU39Hcg.HicDZW hicDZW = this.vo5p9AUA;
            if (hicDZW == null) {
                throw new NoSuchElementException();
            }
            this.vo5p9AUA = aXYSYCVY();
            return hicDZW;
        }

        public final GU39Hcg.HicDZW eszJ2B0a(GU39Hcg gU39Hcg) {
            while (gU39Hcg instanceof IJQvNt) {
                IJQvNt iJQvNt = (IJQvNt) gU39Hcg;
                this.njNibPNp.push(iJQvNt);
                gU39Hcg = iJQvNt.left;
            }
            return (GU39Hcg.HicDZW) gU39Hcg;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public RFQ3AA8(GU39Hcg gU39Hcg) {
            if (!(gU39Hcg instanceof IJQvNt)) {
                this.njNibPNp = null;
                this.vo5p9AUA = (GU39Hcg.HicDZW) gU39Hcg;
                return;
            }
            IJQvNt iJQvNt = (IJQvNt) gU39Hcg;
            ArrayDeque arrayDeque = new ArrayDeque(iJQvNt.getTreeDepth());
            this.njNibPNp = arrayDeque;
            arrayDeque.push(iJQvNt);
            this.vo5p9AUA = eszJ2B0a(iJQvNt.left);
        }
    }

    public /* synthetic */ IJQvNt(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2, MY3jR mY3jR) {
        this(gU39Hcg, gU39Hcg2);
    }

    public static GU39Hcg concatenate(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        if (gU39Hcg2.size() == 0) {
            return gU39Hcg;
        }
        if (gU39Hcg.size() == 0) {
            return gU39Hcg2;
        }
        int size = gU39Hcg.size() + gU39Hcg2.size();
        if (size < 128) {
            return concatenateBytes(gU39Hcg, gU39Hcg2);
        }
        if (gU39Hcg instanceof IJQvNt) {
            IJQvNt iJQvNt = (IJQvNt) gU39Hcg;
            if (iJQvNt.right.size() + gU39Hcg2.size() < 128) {
                return new IJQvNt(iJQvNt.left, concatenateBytes(iJQvNt.right, gU39Hcg2));
            }
            if (iJQvNt.left.getTreeDepth() > iJQvNt.right.getTreeDepth() && iJQvNt.getTreeDepth() > gU39Hcg2.getTreeDepth()) {
                return new IJQvNt(iJQvNt.left, new IJQvNt(iJQvNt.right, gU39Hcg2));
            }
        }
        return size >= minLength(Math.max(gU39Hcg.getTreeDepth(), gU39Hcg2.getTreeDepth()) + 1) ? new IJQvNt(gU39Hcg, gU39Hcg2) : new AAnYcst(null).aXYSYCVY(gU39Hcg, gU39Hcg2);
    }

    private static GU39Hcg concatenateBytes(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        int size = gU39Hcg.size();
        int size2 = gU39Hcg2.size();
        byte[] bArr = new byte[size + size2];
        gU39Hcg.copyTo(bArr, 0, 0, size);
        gU39Hcg2.copyTo(bArr, 0, size, size2);
        return GU39Hcg.wrap(bArr);
    }

    private boolean equalsFragments(GU39Hcg gU39Hcg) {
        MY3jR mY3jR = null;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, mY3jR);
        GU39Hcg.HicDZW hicDZW = (GU39Hcg.HicDZW) rfq3aa8.next();
        RFQ3AA8 rfq3aa9 = new RFQ3AA8(gU39Hcg, mY3jR);
        GU39Hcg.HicDZW hicDZW2 = (GU39Hcg.HicDZW) rfq3aa9.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = hicDZW.size() - i10;
            int size2 = hicDZW2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? hicDZW.equalsRange(hicDZW2, i11, iMin) : hicDZW2.equalsRange(hicDZW, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.totalLength;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i10 = 0;
                hicDZW = (GU39Hcg.HicDZW) rfq3aa8.next();
            } else {
                i10 += iMin;
                hicDZW = hicDZW;
            }
            if (iMin == size2) {
                hicDZW2 = (GU39Hcg.HicDZW) rfq3aa9.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    public static int minLength(int i10) {
        int[] iArr = minLengthByDepth;
        return i10 >= iArr.length ? IntCompanionObject.MAX_VALUE : iArr[i10];
    }

    public static IJQvNt newInstanceForTest(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        return new IJQvNt(gU39Hcg, gU39Hcg2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, null);
        while (rfq3aa8.hasNext()) {
            arrayList.add(rfq3aa8.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public byte byteAt(int i10) {
        GU39Hcg.checkIndex(i10, this.totalLength);
        return internalByteAt(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            this.left.copyToInternal(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.right.copyToInternal(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.left.copyToInternal(bArr, i10, i11, i15);
            this.right.copyToInternal(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        if (this.totalLength != gU39Hcg.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = gU39Hcg.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return equalsFragments(gU39Hcg);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public byte internalByteAt(int i10) {
        int i11 = this.leftLength;
        return i10 < i11 ? this.left.internalByteAt(i10) : this.right.internalByteAt(i10 - i11);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        GU39Hcg gU39Hcg = this.right;
        return gU39Hcg.partialIsValidUtf8(iPartialIsValidUtf8, 0, gU39Hcg.size()) == 0;
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public HicDZW newCodedInput() {
        return HicDZW.rjljd6i(asReadOnlyByteBufferList(), true);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public InputStream newInput() {
        return new LNd998w();
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public int partialHash(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialHash(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialHash(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialHash(this.left.partialHash(i10, i11, i15), 0, i12 - i15);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public int partialIsValidUtf8(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialIsValidUtf8(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialIsValidUtf8(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i10, i11, i15), 0, i12 - i15);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public int size() {
        return this.totalLength;
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public GU39Hcg substring(int i10, int i11) {
        int iCheckRange = GU39Hcg.checkRange(i10, i11, this.totalLength);
        if (iCheckRange == 0) {
            return GU39Hcg.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i12 = this.leftLength;
        if (i11 <= i12) {
            return this.left.substring(i10, i11);
        }
        return i10 >= i12 ? this.right.substring(i10 - i12, i11 - i12) : new IJQvNt(this.left.substring(i10), this.right.substring(0, i11 - this.leftLength));
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return GU39Hcg.wrap(toByteArray());
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        int i13 = this.leftLength;
        if (i12 <= i13) {
            this.left.writeToInternal(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.right.writeToInternal(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.left.writeToInternal(outputStream, i10, i14);
            this.right.writeToInternal(outputStream, 0, i11 - i14);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public void writeToReverse(W7Cnq5 w7Cnq5) throws IOException {
        this.right.writeToReverse(w7Cnq5);
        this.left.writeToReverse(w7Cnq5);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final ArrayDeque eszJ2B0a;

        public AAnYcst() {
            this.eszJ2B0a = new ArrayDeque();
        }

        public final GU39Hcg aXYSYCVY(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
            eLbhX59K(gU39Hcg);
            eLbhX59K(gU39Hcg2);
            GU39Hcg iJQvNt = (GU39Hcg) this.eszJ2B0a.pop();
            while (!this.eszJ2B0a.isEmpty()) {
                iJQvNt = new IJQvNt((GU39Hcg) this.eszJ2B0a.pop(), iJQvNt, null);
            }
            return iJQvNt;
        }

        public final void eLbhX59K(GU39Hcg gU39Hcg) {
            if (gU39Hcg.isBalanced()) {
                ivfTYNl(gU39Hcg);
                return;
            }
            if (gU39Hcg instanceof IJQvNt) {
                IJQvNt iJQvNt = (IJQvNt) gU39Hcg;
                eLbhX59K(iJQvNt.left);
                eLbhX59K(iJQvNt.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + gU39Hcg.getClass());
            }
        }

        public final void ivfTYNl(GU39Hcg gU39Hcg) {
            MY3jR mY3jR;
            int iZDWsfFRp = zDWsfFRp(gU39Hcg.size());
            int iMinLength = IJQvNt.minLength(iZDWsfFRp + 1);
            if (this.eszJ2B0a.isEmpty() || ((GU39Hcg) this.eszJ2B0a.peek()).size() >= iMinLength) {
                this.eszJ2B0a.push(gU39Hcg);
                return;
            }
            int iMinLength2 = IJQvNt.minLength(iZDWsfFRp);
            GU39Hcg iJQvNt = (GU39Hcg) this.eszJ2B0a.pop();
            while (true) {
                mY3jR = null;
                if (this.eszJ2B0a.isEmpty() || ((GU39Hcg) this.eszJ2B0a.peek()).size() >= iMinLength2) {
                    break;
                } else {
                    iJQvNt = new IJQvNt((GU39Hcg) this.eszJ2B0a.pop(), iJQvNt, mY3jR);
                }
            }
            IJQvNt iJQvNt2 = new IJQvNt(iJQvNt, gU39Hcg, mY3jR);
            while (!this.eszJ2B0a.isEmpty()) {
                if (((GU39Hcg) this.eszJ2B0a.peek()).size() >= IJQvNt.minLength(zDWsfFRp(iJQvNt2.size()) + 1)) {
                    break;
                } else {
                    iJQvNt2 = new IJQvNt((GU39Hcg) this.eszJ2B0a.pop(), iJQvNt2, mY3jR);
                }
            }
            this.eszJ2B0a.push(iJQvNt2);
        }

        public final int zDWsfFRp(int i10) {
            int iBinarySearch = Arrays.binarySearch(IJQvNt.minLengthByDepth, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }
    }

    private IJQvNt(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        this.left = gU39Hcg;
        this.right = gU39Hcg2;
        int size = gU39Hcg.size();
        this.leftLength = size;
        this.totalLength = size + gU39Hcg2.size();
        this.treeDepth = Math.max(gU39Hcg.getTreeDepth(), gU39Hcg2.getTreeDepth()) + 1;
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg, java.lang.Iterable
    public GU39Hcg.W7Cnq5 iterator() {
        return new MY3jR();
    }

    @Override // androidx.datastore.preferences.protobuf.GU39Hcg
    public void writeTo(W7Cnq5 w7Cnq5) throws IOException {
        this.left.writeTo(w7Cnq5);
        this.right.writeTo(w7Cnq5);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends InputStream {
        public int fdmP9GD;
        public int gmzPK;
        public RFQ3AA8 njNibPNp;
        public GU39Hcg.HicDZW vo5p9AUA;
        public int xINpNt2d;
        public int zYD7SXW6;

        public LNd998w() {
            osx7Pl0E();
        }

        @Override // java.io.InputStream
        public int available() {
            return ivfTYNl();
        }

        public final int dUI84(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (i12 > 0) {
                eszJ2B0a();
                if (this.vo5p9AUA == null) {
                    break;
                }
                int iMin = Math.min(this.gmzPK - this.zYD7SXW6, i12);
                if (bArr != null) {
                    this.vo5p9AUA.copyTo(bArr, this.zYD7SXW6, i10, iMin);
                    i10 += iMin;
                }
                this.zYD7SXW6 += iMin;
                i12 -= iMin;
            }
            return i11 - i12;
        }

        public final void eszJ2B0a() {
            if (this.vo5p9AUA != null) {
                int i10 = this.zYD7SXW6;
                int i11 = this.gmzPK;
                if (i10 == i11) {
                    this.xINpNt2d += i11;
                    this.zYD7SXW6 = 0;
                    if (!this.njNibPNp.hasNext()) {
                        this.vo5p9AUA = null;
                        this.gmzPK = 0;
                    } else {
                        GU39Hcg.HicDZW next = this.njNibPNp.next();
                        this.vo5p9AUA = next;
                        this.gmzPK = next.size();
                    }
                }
            }
        }

        public final int ivfTYNl() {
            return IJQvNt.this.size() - (this.xINpNt2d + this.zYD7SXW6);
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.fdmP9GD = this.xINpNt2d + this.zYD7SXW6;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        public final void osx7Pl0E() {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(IJQvNt.this, null);
            this.njNibPNp = rfq3aa8;
            GU39Hcg.HicDZW next = rfq3aa8.next();
            this.vo5p9AUA = next;
            this.gmzPK = next.size();
            this.zYD7SXW6 = 0;
            this.xINpNt2d = 0;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            int iDUI84 = dUI84(bArr, i10, i11);
            if (iDUI84 != 0) {
                return iDUI84;
            }
            if (i11 > 0 || ivfTYNl() == 0) {
                return -1;
            }
            return iDUI84;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            osx7Pl0E();
            dUI84(null, 0, this.fdmP9GD);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
            return dUI84(null, 0, (int) j10);
        }

        @Override // java.io.InputStream
        public int read() {
            eszJ2B0a();
            GU39Hcg.HicDZW hicDZW = this.vo5p9AUA;
            if (hicDZW == null) {
                return -1;
            }
            int i10 = this.zYD7SXW6;
            this.zYD7SXW6 = i10 + 1;
            return hicDZW.byteAt(i10) & UByte.MAX_VALUE;
        }
    }
}
