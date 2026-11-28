package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: loaded from: classes8.dex */
public final class Q5YIo extends HicDZW {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, IntCompanionObject.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final HicDZW left;
    private final int leftLength;
    private final HicDZW right;
    private final int totalLength;
    private final int treeDepth;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends HicDZW.RFQ3AA8 {
        public final RFQ3AA8 njNibPNp;
        public HicDZW.W7Cnq5 vo5p9AUA = aXYSYCVY();

        public MY3jR() {
            this.njNibPNp = new RFQ3AA8(Q5YIo.this, null);
        }

        public final HicDZW.W7Cnq5 aXYSYCVY() {
            if (this.njNibPNp.hasNext()) {
                return this.njNibPNp.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA != null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.HicDZW.W7Cnq5
        public byte nextByte() {
            HicDZW.W7Cnq5 w7Cnq5 = this.vo5p9AUA;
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
        public HicDZW.AbstractC0882HicDZW vo5p9AUA;

        public /* synthetic */ RFQ3AA8(HicDZW hicDZW, MY3jR mY3jR) {
            this(hicDZW);
        }

        public final HicDZW.AbstractC0882HicDZW aXYSYCVY() {
            HicDZW.AbstractC0882HicDZW abstractC0882HicDZWEszJ2B0a;
            do {
                ArrayDeque arrayDeque = this.njNibPNp;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                abstractC0882HicDZWEszJ2B0a = eszJ2B0a(((Q5YIo) this.njNibPNp.pop()).right);
            } while (abstractC0882HicDZWEszJ2B0a.isEmpty());
            return abstractC0882HicDZWEszJ2B0a;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public HicDZW.AbstractC0882HicDZW next() {
            HicDZW.AbstractC0882HicDZW abstractC0882HicDZW = this.vo5p9AUA;
            if (abstractC0882HicDZW == null) {
                throw new NoSuchElementException();
            }
            this.vo5p9AUA = aXYSYCVY();
            return abstractC0882HicDZW;
        }

        public final HicDZW.AbstractC0882HicDZW eszJ2B0a(HicDZW hicDZW) {
            while (hicDZW instanceof Q5YIo) {
                Q5YIo q5YIo = (Q5YIo) hicDZW;
                this.njNibPNp.push(q5YIo);
                hicDZW = q5YIo.left;
            }
            return (HicDZW.AbstractC0882HicDZW) hicDZW;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public RFQ3AA8(HicDZW hicDZW) {
            if (!(hicDZW instanceof Q5YIo)) {
                this.njNibPNp = null;
                this.vo5p9AUA = (HicDZW.AbstractC0882HicDZW) hicDZW;
                return;
            }
            Q5YIo q5YIo = (Q5YIo) hicDZW;
            ArrayDeque arrayDeque = new ArrayDeque(q5YIo.getTreeDepth());
            this.njNibPNp = arrayDeque;
            arrayDeque.push(q5YIo);
            this.vo5p9AUA = eszJ2B0a(q5YIo.left);
        }
    }

    public /* synthetic */ Q5YIo(HicDZW hicDZW, HicDZW hicDZW2, MY3jR mY3jR) {
        this(hicDZW, hicDZW2);
    }

    public static HicDZW concatenate(HicDZW hicDZW, HicDZW hicDZW2) {
        if (hicDZW2.size() == 0) {
            return hicDZW;
        }
        if (hicDZW.size() == 0) {
            return hicDZW2;
        }
        int size = hicDZW.size() + hicDZW2.size();
        if (size < 128) {
            return concatenateBytes(hicDZW, hicDZW2);
        }
        if (hicDZW instanceof Q5YIo) {
            Q5YIo q5YIo = (Q5YIo) hicDZW;
            if (q5YIo.right.size() + hicDZW2.size() < 128) {
                return new Q5YIo(q5YIo.left, concatenateBytes(q5YIo.right, hicDZW2));
            }
            if (q5YIo.left.getTreeDepth() > q5YIo.right.getTreeDepth() && q5YIo.getTreeDepth() > hicDZW2.getTreeDepth()) {
                return new Q5YIo(q5YIo.left, new Q5YIo(q5YIo.right, hicDZW2));
            }
        }
        return size >= minLength(Math.max(hicDZW.getTreeDepth(), hicDZW2.getTreeDepth()) + 1) ? new Q5YIo(hicDZW, hicDZW2) : new AAnYcst(null).aXYSYCVY(hicDZW, hicDZW2);
    }

    private static HicDZW concatenateBytes(HicDZW hicDZW, HicDZW hicDZW2) {
        int size = hicDZW.size();
        int size2 = hicDZW2.size();
        byte[] bArr = new byte[size + size2];
        hicDZW.copyTo(bArr, 0, 0, size);
        hicDZW2.copyTo(bArr, 0, size, size2);
        return HicDZW.wrap(bArr);
    }

    private boolean equalsFragments(HicDZW hicDZW) {
        MY3jR mY3jR = null;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, mY3jR);
        HicDZW.AbstractC0882HicDZW abstractC0882HicDZW = (HicDZW.AbstractC0882HicDZW) rfq3aa8.next();
        RFQ3AA8 rfq3aa9 = new RFQ3AA8(hicDZW, mY3jR);
        HicDZW.AbstractC0882HicDZW abstractC0882HicDZW2 = (HicDZW.AbstractC0882HicDZW) rfq3aa9.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = abstractC0882HicDZW.size() - i10;
            int size2 = abstractC0882HicDZW2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? abstractC0882HicDZW.equalsRange(abstractC0882HicDZW2, i11, iMin) : abstractC0882HicDZW2.equalsRange(abstractC0882HicDZW, i10, iMin))) {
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
                abstractC0882HicDZW = (HicDZW.AbstractC0882HicDZW) rfq3aa8.next();
            } else {
                i10 += iMin;
                abstractC0882HicDZW = abstractC0882HicDZW;
            }
            if (iMin == size2) {
                abstractC0882HicDZW2 = (HicDZW.AbstractC0882HicDZW) rfq3aa9.next();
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

    public static Q5YIo newInstanceForTest(HicDZW hicDZW, HicDZW hicDZW2) {
        return new Q5YIo(hicDZW, hicDZW2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, null);
        while (rfq3aa8.hasNext()) {
            arrayList.add(rfq3aa8.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public byte byteAt(int i10) {
        HicDZW.checkIndex(i10, this.totalLength);
        return internalByteAt(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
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

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        if (this.totalLength != hicDZW.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = hicDZW.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return equalsFragments(hicDZW);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public byte internalByteAt(int i10) {
        int i11 = this.leftLength;
        return i10 < i11 ? this.left.internalByteAt(i10) : this.right.internalByteAt(i10 - i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        HicDZW hicDZW = this.right;
        return hicDZW.partialIsValidUtf8(iPartialIsValidUtf8, 0, hicDZW.size()) == 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public JQAVH newCodedInput() {
        return JQAVH.osx7Pl0E(new LNd998w());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public InputStream newInput() {
        return new LNd998w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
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

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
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

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public HicDZW substring(int i10, int i11) {
        int iCheckRange = HicDZW.checkRange(i10, i11, this.totalLength);
        if (iCheckRange == 0) {
            return HicDZW.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i12 = this.leftLength;
        if (i11 <= i12) {
            return this.left.substring(i10, i11);
        }
        return i10 >= i12 ? this.right.substring(i10 - i12, i11 - i12) : new Q5YIo(this.left.substring(i10), this.right.substring(0, i11 - this.leftLength));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return HicDZW.wrap(toByteArray());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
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

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void writeToReverse(GU39Hcg gU39Hcg) throws IOException {
        this.right.writeToReverse(gU39Hcg);
        this.left.writeToReverse(gU39Hcg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final ArrayDeque eszJ2B0a;

        public AAnYcst() {
            this.eszJ2B0a = new ArrayDeque();
        }

        public final HicDZW aXYSYCVY(HicDZW hicDZW, HicDZW hicDZW2) {
            eLbhX59K(hicDZW);
            eLbhX59K(hicDZW2);
            HicDZW q5YIo = (HicDZW) this.eszJ2B0a.pop();
            while (!this.eszJ2B0a.isEmpty()) {
                q5YIo = new Q5YIo((HicDZW) this.eszJ2B0a.pop(), q5YIo, null);
            }
            return q5YIo;
        }

        public final void eLbhX59K(HicDZW hicDZW) {
            if (hicDZW.isBalanced()) {
                ivfTYNl(hicDZW);
                return;
            }
            if (hicDZW instanceof Q5YIo) {
                Q5YIo q5YIo = (Q5YIo) hicDZW;
                eLbhX59K(q5YIo.left);
                eLbhX59K(q5YIo.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + hicDZW.getClass());
            }
        }

        public final void ivfTYNl(HicDZW hicDZW) {
            MY3jR mY3jR;
            int iZDWsfFRp = zDWsfFRp(hicDZW.size());
            int iMinLength = Q5YIo.minLength(iZDWsfFRp + 1);
            if (this.eszJ2B0a.isEmpty() || ((HicDZW) this.eszJ2B0a.peek()).size() >= iMinLength) {
                this.eszJ2B0a.push(hicDZW);
                return;
            }
            int iMinLength2 = Q5YIo.minLength(iZDWsfFRp);
            HicDZW q5YIo = (HicDZW) this.eszJ2B0a.pop();
            while (true) {
                mY3jR = null;
                if (this.eszJ2B0a.isEmpty() || ((HicDZW) this.eszJ2B0a.peek()).size() >= iMinLength2) {
                    break;
                } else {
                    q5YIo = new Q5YIo((HicDZW) this.eszJ2B0a.pop(), q5YIo, mY3jR);
                }
            }
            Q5YIo q5YIo2 = new Q5YIo(q5YIo, hicDZW, mY3jR);
            while (!this.eszJ2B0a.isEmpty()) {
                if (((HicDZW) this.eszJ2B0a.peek()).size() >= Q5YIo.minLength(zDWsfFRp(q5YIo2.size()) + 1)) {
                    break;
                } else {
                    q5YIo2 = new Q5YIo((HicDZW) this.eszJ2B0a.pop(), q5YIo2, mY3jR);
                }
            }
            this.eszJ2B0a.push(q5YIo2);
        }

        public final int zDWsfFRp(int i10) {
            int iBinarySearch = Arrays.binarySearch(Q5YIo.minLengthByDepth, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        public /* synthetic */ AAnYcst(MY3jR mY3jR) {
            this();
        }
    }

    private Q5YIo(HicDZW hicDZW, HicDZW hicDZW2) {
        this.left = hicDZW;
        this.right = hicDZW2;
        int size = hicDZW.size();
        this.leftLength = size;
        this.totalLength = size + hicDZW2.size();
        this.treeDepth = Math.max(hicDZW.getTreeDepth(), hicDZW2.getTreeDepth()) + 1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW, java.lang.Iterable
    public HicDZW.W7Cnq5 iterator() {
        return new MY3jR();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.HicDZW
    public void writeTo(GU39Hcg gU39Hcg) throws IOException {
        this.left.writeTo(gU39Hcg);
        this.right.writeTo(gU39Hcg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends InputStream {
        public int fdmP9GD;
        public int gmzPK;
        public RFQ3AA8 njNibPNp;
        public HicDZW.AbstractC0882HicDZW vo5p9AUA;
        public int xINpNt2d;
        public int zYD7SXW6;

        public LNd998w() {
            ivfTYNl();
        }

        @Override // java.io.InputStream
        public int available() {
            return Q5YIo.this.size() - (this.xINpNt2d + this.zYD7SXW6);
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
                        HicDZW.AbstractC0882HicDZW next = this.njNibPNp.next();
                        this.vo5p9AUA = next;
                        this.gmzPK = next.size();
                    }
                }
            }
        }

        public final void ivfTYNl() {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(Q5YIo.this, null);
            this.njNibPNp = rfq3aa8;
            HicDZW.AbstractC0882HicDZW next = rfq3aa8.next();
            this.vo5p9AUA = next;
            this.gmzPK = next.size();
            this.zYD7SXW6 = 0;
            this.xINpNt2d = 0;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.fdmP9GD = this.xINpNt2d + this.zYD7SXW6;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        public final int osx7Pl0E(byte[] bArr, int i10, int i11) {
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

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            int iOsx7Pl0E = osx7Pl0E(bArr, i10, i11);
            if (iOsx7Pl0E == 0) {
                return -1;
            }
            return iOsx7Pl0E;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            ivfTYNl();
            osx7Pl0E(null, 0, this.fdmP9GD);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
            return osx7Pl0E(null, 0, (int) j10);
        }

        @Override // java.io.InputStream
        public int read() {
            eszJ2B0a();
            HicDZW.AbstractC0882HicDZW abstractC0882HicDZW = this.vo5p9AUA;
            if (abstractC0882HicDZW == null) {
                return -1;
            }
            int i10 = this.zYD7SXW6;
            this.zYD7SXW6 = i10 + 1;
            return abstractC0882HicDZW.byteAt(i10) & UByte.MAX_VALUE;
        }
    }
}
