package p032at;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR implements Serializable {
    private static final long serialVersionUID = 1;
    private List<JmXmcSi> authenticationPath;
    private int index;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f601k;
    private Map<Integer, JmXmcSi> keep;
    private transient int maxIndex;
    private Map<Integer, LinkedList<JmXmcSi>> retain;
    private JmXmcSi root;
    private Stack<JmXmcSi> stack;
    private final List<RFQ3AA8> treeHashInstances;
    private final int treeHeight;
    private boolean used;
    private transient Lx1jI wotsPlus;

    public MY3jR(MY3jR mY3jR) {
        this.wotsPlus = new Lx1jI(mY3jR.wotsPlus.zDWsfFRp());
        this.treeHeight = mY3jR.treeHeight;
        this.f601k = mY3jR.f601k;
        this.root = mY3jR.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(mY3jR.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : mY3jR.retain.keySet()) {
            this.retain.put(num, (LinkedList) mY3jR.retain.get(num).clone());
        }
        Stack<JmXmcSi> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(mY3jR.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<RFQ3AA8> it2 = mY3jR.treeHashInstances.iterator();
        while (it2.hasNext()) {
            this.treeHashInstances.add(it2.next().m317clone());
        }
        this.keep = new TreeMap(mY3jR.keep);
        this.index = mY3jR.index;
        this.maxIndex = mY3jR.maxIndex;
        this.used = mY3jR.used;
    }

    private RFQ3AA8 getBDSTreeHashInstanceForUpdate() {
        RFQ3AA8 rfq3aa8 = null;
        for (RFQ3AA8 rfq3aa9 : this.treeHashInstances) {
            if (!rfq3aa9.isFinished() && rfq3aa9.isInitialized() && (rfq3aa8 == null || rfq3aa9.getHeight() < rfq3aa8.getHeight() || (rfq3aa9.getHeight() == rfq3aa8.getHeight() && rfq3aa9.getIndexLeaf() < rfq3aa8.getIndexLeaf()))) {
                rfq3aa8 = rfq3aa9;
            }
        }
        return rfq3aa8;
    }

    private void initialize(byte[] bArr, byte[] bArr2, JQAVH jqavh) {
        if (jqavh == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        HicDZW hicDZW = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).q1ORKN();
        W7Cnq5 w7Cnq5 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).qLLw0g();
        for (int i10 = 0; i10 < (1 << this.treeHeight); i10++) {
            jqavh = (JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).mTWLV(i10).uYRSwDm(jqavh.ivfTYNl()).yxejkub(jqavh.osx7Pl0E()).osx7Pl0E(jqavh.eszJ2B0a())).q1ORKN();
            Lx1jI lx1jI = this.wotsPlus;
            lx1jI.oZ7qYn(lx1jI.dUI84(bArr2, jqavh), bArr);
            SFMiYa sFMiYaIvfTYNl = this.wotsPlus.ivfTYNl(jqavh);
            hicDZW = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW.aXYSYCVY())).oZ7qYn(hicDZW.eLbhX59K())).uYRSwDm(i10).yxejkub(hicDZW.osx7Pl0E()).mTWLV(hicDZW.dUI84()).osx7Pl0E(hicDZW.eszJ2B0a())).q1ORKN();
            JmXmcSi jmXmcSiEszJ2B0a = Jg4Z0Io9.eszJ2B0a(this.wotsPlus, sFMiYaIvfTYNl, hicDZW);
            w7Cnq5 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq5.aXYSYCVY())).oZ7qYn(w7Cnq5.eLbhX59K())).uYRSwDm(i10).osx7Pl0E(w7Cnq5.eszJ2B0a())).qLLw0g();
            while (!this.stack.isEmpty() && this.stack.peek().getHeight() == jmXmcSiEszJ2B0a.getHeight()) {
                int height = i10 / (1 << jmXmcSiEszJ2B0a.getHeight());
                if (height == 1) {
                    this.authenticationPath.add(jmXmcSiEszJ2B0a);
                }
                if (height == 3 && jmXmcSiEszJ2B0a.getHeight() < this.treeHeight - this.f601k) {
                    this.treeHashInstances.get(jmXmcSiEszJ2B0a.getHeight()).setNode(jmXmcSiEszJ2B0a);
                }
                if (height >= 3 && (height & 1) == 1 && jmXmcSiEszJ2B0a.getHeight() >= this.treeHeight - this.f601k && jmXmcSiEszJ2B0a.getHeight() <= this.treeHeight - 2) {
                    if (this.retain.get(Integer.valueOf(jmXmcSiEszJ2B0a.getHeight())) == null) {
                        LinkedList<JmXmcSi> linkedList = new LinkedList<>();
                        linkedList.add(jmXmcSiEszJ2B0a);
                        this.retain.put(Integer.valueOf(jmXmcSiEszJ2B0a.getHeight()), linkedList);
                    } else {
                        this.retain.get(Integer.valueOf(jmXmcSiEszJ2B0a.getHeight())).add(jmXmcSiEszJ2B0a);
                    }
                }
                W7Cnq5 w7Cnq6 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq5.aXYSYCVY())).oZ7qYn(w7Cnq5.eLbhX59K())).uTIfLNK0(w7Cnq5.ivfTYNl()).uYRSwDm((w7Cnq5.osx7Pl0E() - 1) / 2).osx7Pl0E(w7Cnq5.eszJ2B0a())).qLLw0g();
                JmXmcSi jmXmcSiAXYSYCVY = Jg4Z0Io9.aXYSYCVY(this.wotsPlus, this.stack.pop(), jmXmcSiEszJ2B0a, w7Cnq6);
                JmXmcSi jmXmcSi = new JmXmcSi(jmXmcSiAXYSYCVY.getHeight() + 1, jmXmcSiAXYSYCVY.getValue());
                w7Cnq5 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq6.aXYSYCVY())).oZ7qYn(w7Cnq6.eLbhX59K())).uTIfLNK0(w7Cnq6.ivfTYNl() + 1).uYRSwDm(w7Cnq6.osx7Pl0E()).osx7Pl0E(w7Cnq6.eszJ2B0a())).qLLw0g();
                jmXmcSiEszJ2B0a = jmXmcSi;
            }
            this.stack.push(jmXmcSiEszJ2B0a);
        }
        this.root = this.stack.pop();
    }

    private void nextAuthenticationPath(byte[] bArr, byte[] bArr2, JQAVH jqavh) {
        List<JmXmcSi> list;
        JmXmcSi jmXmcSiRemoveFirst;
        byte[] bArr3;
        byte[] bArr4;
        if (jqavh == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.used) {
            throw new IllegalStateException("index already used");
        }
        int i10 = this.index;
        if (i10 > this.maxIndex - 1) {
            throw new IllegalStateException("index out of bounds");
        }
        int iAXYSYCVY = IMpOqqn.aXYSYCVY(i10, this.treeHeight);
        if (((this.index >> (iAXYSYCVY + 1)) & 1) == 0 && iAXYSYCVY < this.treeHeight - 1) {
            this.keep.put(Integer.valueOf(iAXYSYCVY), this.authenticationPath.get(iAXYSYCVY));
        }
        HicDZW hicDZW = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).q1ORKN();
        W7Cnq5 w7Cnq5 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).qLLw0g();
        int i11 = 0;
        if (iAXYSYCVY == 0) {
            jqavh = (JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).mTWLV(this.index).uYRSwDm(jqavh.ivfTYNl()).yxejkub(jqavh.osx7Pl0E()).osx7Pl0E(jqavh.eszJ2B0a())).q1ORKN();
            Lx1jI lx1jI = this.wotsPlus;
            lx1jI.oZ7qYn(lx1jI.dUI84(bArr2, jqavh), bArr);
            this.authenticationPath.set(0, Jg4Z0Io9.eszJ2B0a(this.wotsPlus, this.wotsPlus.ivfTYNl(jqavh), (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW.aXYSYCVY())).oZ7qYn(hicDZW.eLbhX59K())).uYRSwDm(this.index).yxejkub(hicDZW.osx7Pl0E()).mTWLV(hicDZW.dUI84()).osx7Pl0E(hicDZW.eszJ2B0a())).q1ORKN()));
        } else {
            int i12 = iAXYSYCVY - 1;
            W7Cnq5 w7Cnq6 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq5.aXYSYCVY())).oZ7qYn(w7Cnq5.eLbhX59K())).uTIfLNK0(i12).uYRSwDm(this.index >> iAXYSYCVY).osx7Pl0E(w7Cnq5.eszJ2B0a())).qLLw0g();
            Lx1jI lx1jI2 = this.wotsPlus;
            lx1jI2.oZ7qYn(lx1jI2.dUI84(bArr2, jqavh), bArr);
            JmXmcSi jmXmcSiAXYSYCVY = Jg4Z0Io9.aXYSYCVY(this.wotsPlus, this.authenticationPath.get(i12), this.keep.get(Integer.valueOf(i12)), w7Cnq6);
            this.authenticationPath.set(iAXYSYCVY, new JmXmcSi(jmXmcSiAXYSYCVY.getHeight() + 1, jmXmcSiAXYSYCVY.getValue()));
            this.keep.remove(Integer.valueOf(i12));
            for (int i13 = 0; i13 < iAXYSYCVY; i13++) {
                if (i13 < this.treeHeight - this.f601k) {
                    list = this.authenticationPath;
                    jmXmcSiRemoveFirst = this.treeHashInstances.get(i13).getTailNode();
                } else {
                    list = this.authenticationPath;
                    jmXmcSiRemoveFirst = this.retain.get(Integer.valueOf(i13)).removeFirst();
                }
                list.set(i13, jmXmcSiRemoveFirst);
            }
            int iMin = Math.min(iAXYSYCVY, this.treeHeight - this.f601k);
            for (int i14 = 0; i14 < iMin; i14++) {
                int i15 = this.index + 1 + ((1 << i14) * 3);
                if (i15 < (1 << this.treeHeight)) {
                    this.treeHashInstances.get(i14).initialize(i15);
                }
            }
        }
        JQAVH jqavh2 = jqavh;
        while (i11 < ((this.treeHeight - this.f601k) >> 1)) {
            RFQ3AA8 bDSTreeHashInstanceForUpdate = getBDSTreeHashInstanceForUpdate();
            if (bDSTreeHashInstanceForUpdate != null) {
                bArr3 = bArr;
                bArr4 = bArr2;
                bDSTreeHashInstanceForUpdate.update(this.stack, this.wotsPlus, bArr3, bArr4, jqavh2);
            } else {
                bArr3 = bArr;
                bArr4 = bArr2;
            }
            i11++;
            bArr = bArr3;
            bArr2 = bArr4;
        }
        this.index++;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readInt() : (1 << this.treeHeight) - 1;
        int i10 = this.maxIndex;
        if (i10 > (1 << this.treeHeight) - 1 || this.index > i10 + 1 || objectInputStream.available() != 0) {
            throw new IOException("inconsistent BDS data detected");
        }
    }

    private void validate() {
        if (this.authenticationPath == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.retain == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.stack == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.treeHashInstances == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.keep == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!IMpOqqn.q1ORKN(this.treeHeight, this.index)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.maxIndex);
    }

    public List<JmXmcSi> getAuthenticationPath() {
        ArrayList arrayList = new ArrayList();
        Iterator<JmXmcSi> it2 = this.authenticationPath.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public int getIndex() {
        return this.index;
    }

    public int getMaxIndex() {
        return this.maxIndex;
    }

    public MY3jR getNextState(byte[] bArr, byte[] bArr2, JQAVH jqavh) {
        return new MY3jR(this, bArr, bArr2, jqavh);
    }

    public JmXmcSi getRoot() {
        return this.root;
    }

    public int getTreeHeight() {
        return this.treeHeight;
    }

    public boolean isUsed() {
        return this.used;
    }

    public void markUsed() {
        this.used = true;
    }

    public MY3jR withMaxIndex(int i10, JmXmcSi jmXmcSi) {
        return new MY3jR(this, i10, jmXmcSi);
    }

    public MY3jR withWOTSDigest(JmXmcSi jmXmcSi) {
        return new MY3jR(this, jmXmcSi);
    }

    private MY3jR(MY3jR mY3jR, int i10, JmXmcSi jmXmcSi) {
        this.wotsPlus = new Lx1jI(new VVpVRy(jmXmcSi));
        this.treeHeight = mY3jR.treeHeight;
        this.f601k = mY3jR.f601k;
        this.root = mY3jR.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(mY3jR.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : mY3jR.retain.keySet()) {
            this.retain.put(num, (LinkedList) mY3jR.retain.get(num).clone());
        }
        Stack<JmXmcSi> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(mY3jR.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<RFQ3AA8> it2 = mY3jR.treeHashInstances.iterator();
        while (it2.hasNext()) {
            this.treeHashInstances.add(it2.next().m317clone());
        }
        this.keep = new TreeMap(mY3jR.keep);
        this.index = mY3jR.index;
        this.maxIndex = i10;
        this.used = mY3jR.used;
        validate();
    }

    private MY3jR(MY3jR mY3jR, JmXmcSi jmXmcSi) {
        this.wotsPlus = new Lx1jI(new VVpVRy(jmXmcSi));
        this.treeHeight = mY3jR.treeHeight;
        this.f601k = mY3jR.f601k;
        this.root = mY3jR.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(mY3jR.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : mY3jR.retain.keySet()) {
            this.retain.put(num, (LinkedList) mY3jR.retain.get(num).clone());
        }
        Stack<JmXmcSi> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(mY3jR.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<RFQ3AA8> it2 = mY3jR.treeHashInstances.iterator();
        while (it2.hasNext()) {
            this.treeHashInstances.add(it2.next().m317clone());
        }
        this.keep = new TreeMap(mY3jR.keep);
        this.index = mY3jR.index;
        this.maxIndex = mY3jR.maxIndex;
        this.used = mY3jR.used;
        validate();
    }

    private MY3jR(MY3jR mY3jR, byte[] bArr, byte[] bArr2, JQAVH jqavh) {
        this.wotsPlus = new Lx1jI(mY3jR.wotsPlus.zDWsfFRp());
        this.treeHeight = mY3jR.treeHeight;
        this.f601k = mY3jR.f601k;
        this.root = mY3jR.root;
        ArrayList arrayList = new ArrayList();
        this.authenticationPath = arrayList;
        arrayList.addAll(mY3jR.authenticationPath);
        this.retain = new TreeMap();
        for (Integer num : mY3jR.retain.keySet()) {
            this.retain.put(num, (LinkedList) mY3jR.retain.get(num).clone());
        }
        Stack<JmXmcSi> stack = new Stack<>();
        this.stack = stack;
        stack.addAll(mY3jR.stack);
        this.treeHashInstances = new ArrayList();
        Iterator<RFQ3AA8> it2 = mY3jR.treeHashInstances.iterator();
        while (it2.hasNext()) {
            this.treeHashInstances.add(it2.next().m317clone());
        }
        this.keep = new TreeMap(mY3jR.keep);
        this.index = mY3jR.index;
        this.maxIndex = mY3jR.maxIndex;
        this.used = false;
        nextAuthenticationPath(bArr, bArr2, jqavh);
    }

    private MY3jR(Lx1jI lx1jI, int i10, int i11, int i12) {
        this.wotsPlus = lx1jI;
        this.treeHeight = i10;
        this.maxIndex = i12;
        this.f601k = i11;
        if (i11 <= i10 && i11 >= 2) {
            int i13 = i10 - i11;
            if (i13 % 2 == 0) {
                this.authenticationPath = new ArrayList();
                this.retain = new TreeMap();
                this.stack = new Stack<>();
                this.treeHashInstances = new ArrayList();
                for (int i14 = 0; i14 < i13; i14++) {
                    this.treeHashInstances.add(new RFQ3AA8(i14));
                }
                this.keep = new TreeMap();
                this.index = 0;
                this.used = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    public MY3jR(H8UuVVi h8UuVVi, int i10, int i11) {
        this(h8UuVVi.rjljd6i(), h8UuVVi.aXYSYCVY(), h8UuVVi.eLbhX59K(), i11);
        this.maxIndex = i10;
        this.index = i11;
        this.used = true;
    }

    public MY3jR(H8UuVVi h8UuVVi, byte[] bArr, byte[] bArr2, JQAVH jqavh) {
        this(h8UuVVi.rjljd6i(), h8UuVVi.aXYSYCVY(), h8UuVVi.eLbhX59K(), (1 << h8UuVVi.aXYSYCVY()) - 1);
        initialize(bArr, bArr2, jqavh);
    }

    public MY3jR(H8UuVVi h8UuVVi, byte[] bArr, byte[] bArr2, JQAVH jqavh, int i10) {
        this(h8UuVVi.rjljd6i(), h8UuVVi.aXYSYCVY(), h8UuVVi.eLbhX59K(), (1 << h8UuVVi.aXYSYCVY()) - 1);
        initialize(bArr, bArr2, jqavh);
        while (this.index < i10) {
            nextAuthenticationPath(bArr, bArr2, jqavh);
            this.used = false;
        }
    }
}
