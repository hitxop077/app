package p032at;

import java.io.Serializable;
import java.util.Stack;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;
    private int height;
    private final int initialHeight;
    private int nextIndex;
    private JmXmcSi tailNode;
    private boolean initialized = false;
    private boolean finished = false;

    public RFQ3AA8(int i10) {
        this.initialHeight = i10;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 m317clone() {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.initialHeight);
        rfq3aa8.tailNode = this.tailNode;
        rfq3aa8.height = this.height;
        rfq3aa8.nextIndex = this.nextIndex;
        rfq3aa8.initialized = this.initialized;
        rfq3aa8.finished = this.finished;
        return rfq3aa8;
    }

    public int getHeight() {
        return (!this.initialized || this.finished) ? IntCompanionObject.MAX_VALUE : this.height;
    }

    public int getIndexLeaf() {
        return this.nextIndex;
    }

    public JmXmcSi getTailNode() {
        return this.tailNode;
    }

    public void initialize(int i10) {
        this.tailNode = null;
        this.height = this.initialHeight;
        this.nextIndex = i10;
        this.initialized = true;
        this.finished = false;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setNode(JmXmcSi jmXmcSi) {
        this.tailNode = jmXmcSi;
        int height = jmXmcSi.getHeight();
        this.height = height;
        if (height == this.initialHeight) {
            this.finished = true;
        }
    }

    public void update(Stack<JmXmcSi> stack, Lx1jI lx1jI, byte[] bArr, byte[] bArr2, JQAVH jqavh) {
        if (jqavh == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.finished || !this.initialized) {
            throw new IllegalStateException("finished or not initialized");
        }
        JQAVH jqavh2 = (JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).mTWLV(this.nextIndex).uYRSwDm(jqavh.ivfTYNl()).yxejkub(jqavh.osx7Pl0E()).osx7Pl0E(jqavh.eszJ2B0a())).q1ORKN();
        HicDZW hicDZW = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(jqavh2.aXYSYCVY())).oZ7qYn(jqavh2.eLbhX59K())).uYRSwDm(this.nextIndex).q1ORKN();
        W7Cnq5 w7Cnq5 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(jqavh2.aXYSYCVY())).oZ7qYn(jqavh2.eLbhX59K())).uYRSwDm(this.nextIndex).qLLw0g();
        lx1jI.oZ7qYn(lx1jI.dUI84(bArr2, jqavh2), bArr);
        JmXmcSi jmXmcSiEszJ2B0a = Jg4Z0Io9.eszJ2B0a(lx1jI, lx1jI.ivfTYNl(jqavh2), hicDZW);
        while (!stack.isEmpty() && stack.peek().getHeight() == jmXmcSiEszJ2B0a.getHeight() && stack.peek().getHeight() != this.initialHeight) {
            W7Cnq5 w7Cnq6 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq5.aXYSYCVY())).oZ7qYn(w7Cnq5.eLbhX59K())).uTIfLNK0(w7Cnq5.ivfTYNl()).uYRSwDm((w7Cnq5.osx7Pl0E() - 1) / 2).osx7Pl0E(w7Cnq5.eszJ2B0a())).qLLw0g();
            JmXmcSi jmXmcSiAXYSYCVY = Jg4Z0Io9.aXYSYCVY(lx1jI, stack.pop(), jmXmcSiEszJ2B0a, w7Cnq6);
            JmXmcSi jmXmcSi = new JmXmcSi(jmXmcSiAXYSYCVY.getHeight() + 1, jmXmcSiAXYSYCVY.getValue());
            w7Cnq5 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq6.aXYSYCVY())).oZ7qYn(w7Cnq6.eLbhX59K())).uTIfLNK0(w7Cnq6.ivfTYNl() + 1).uYRSwDm(w7Cnq6.osx7Pl0E()).osx7Pl0E(w7Cnq6.eszJ2B0a())).qLLw0g();
            jmXmcSiEszJ2B0a = jmXmcSi;
        }
        JmXmcSi jmXmcSi2 = this.tailNode;
        if (jmXmcSi2 == null) {
            this.tailNode = jmXmcSiEszJ2B0a;
        } else if (jmXmcSi2.getHeight() == jmXmcSiEszJ2B0a.getHeight()) {
            W7Cnq5 w7Cnq7 = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq5.aXYSYCVY())).oZ7qYn(w7Cnq5.eLbhX59K())).uTIfLNK0(w7Cnq5.ivfTYNl()).uYRSwDm((w7Cnq5.osx7Pl0E() - 1) / 2).osx7Pl0E(w7Cnq5.eszJ2B0a())).qLLw0g();
            jmXmcSiEszJ2B0a = new JmXmcSi(this.tailNode.getHeight() + 1, Jg4Z0Io9.aXYSYCVY(lx1jI, this.tailNode, jmXmcSiEszJ2B0a, w7Cnq7).getValue());
            this.tailNode = jmXmcSiEszJ2B0a;
        } else {
            stack.push(jmXmcSiEszJ2B0a);
        }
        if (this.tailNode.getHeight() == this.initialHeight) {
            this.finished = true;
        } else {
            this.height = jmXmcSiEszJ2B0a.getHeight();
            this.nextIndex++;
        }
    }
}
